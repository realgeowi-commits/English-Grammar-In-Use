package com.example.ui.viewmodel

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.R
import com.example.data.ai.AiQuizQuestionGenerator
import com.example.data.ai.GrammarTutorAiService
import com.example.data.ai.HybridTranslationService
import com.example.data.ai.TutorChatTurn
import com.example.data.media.LocalMediaHelper
import com.example.data.network.NetworkMonitor
import com.example.data.reminder.DailyReminderScheduler
import com.example.data.repository.HybridQuizManager
import com.example.data.repository.LearningRepository
import com.example.data.repository.PrefetchStatus
import com.example.data.repository.UnitPrefetchInfo
import com.example.data.seed.SampleDataProvider
import com.example.domain.model.AnswerEvaluator
import com.example.domain.model.AnswerRecord
import com.example.domain.model.AppearanceSettings
import com.example.domain.model.BackgroundPreset
import com.example.domain.model.BoosterType
import com.example.domain.model.CurrencyType
import com.example.domain.model.DailyRewardPackageId
import com.example.domain.model.GamificationConstants
import com.example.domain.model.GamificationEngine
import com.example.domain.model.HeartRecoveryQuestionGenerator
import com.example.domain.model.QuestionType
import com.example.domain.model.QuizAttempt
import com.example.domain.model.QuizMode
import com.example.domain.model.QuizQuestion
import com.example.domain.model.QuizQuestionMode
import com.example.domain.model.ReminderSettings
import com.example.domain.model.ShopItemId
import com.example.domain.model.SoundAnimationSettings
import com.example.domain.model.ThemeMode
import com.example.domain.model.TranslationResult
import com.example.domain.model.UnitProgress
import com.example.domain.model.UserProfileData
import com.example.domain.model.VocabSource
import com.example.domain.model.VocabularyItem
import com.example.ui.audio.QuizSoundEffects
import com.example.ui.state.ActiveQuizState
import com.example.ui.state.ActiveTranslationSheet
import com.example.ui.state.AiTranslationState
import com.example.ui.state.AppScreen
import com.example.ui.state.AppTab
import com.example.ui.state.BookSectionMode
import com.example.ui.state.HeartRecoveryQuizState
import com.example.ui.state.LessonTutorMessage
import com.example.ui.state.LessonTutorState
import com.example.ui.state.QuizRewardSummary
import com.example.ui.state.RecoveryFeedbackStatus
import com.example.ui.state.ShopClaimBanner
import com.example.ui.state.StreakCelebrationData
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.delay
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

class MainViewModel(
    private val appContext: Context,
    private val repository: LearningRepository,
    private val translationService: HybridTranslationService,
    private val tutorAiService: GrammarTutorAiService = GrammarTutorAiService()
) : ViewModel() {

    private val auth: FirebaseAuth = Firebase.auth

    private val _currentTab = MutableStateFlow(AppTab.MATERI)
    val currentTab: StateFlow<AppTab> = _currentTab.asStateFlow()

    private val _currentScreen = MutableStateFlow<AppScreen>(AppScreen.Home)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    private val _isGuestMode = MutableStateFlow(false)
    val isGuestMode: StateFlow<Boolean> = _isGuestMode.asStateFlow()

    private val _isAuthReady = MutableStateFlow(false)
    val isAuthReady: StateFlow<Boolean> = _isAuthReady.asStateFlow()

    private val _profile = MutableStateFlow(UserProfileData())
    val profile: StateFlow<UserProfileData> = _profile.asStateFlow()

    val appearance: StateFlow<AppearanceSettings> = repository.prefs.appearanceSettings
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), AppearanceSettings())

    val reminder: StateFlow<ReminderSettings> = repository.prefs.reminderSettings
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), ReminderSettings())

    val readLessonKeys: StateFlow<Set<String>> = repository.prefs.readLessonKeys
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptySet())

    val soundAnimationSettings: StateFlow<SoundAnimationSettings> = repository.prefs.soundAnimationSettings
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), SoundAnimationSettings())

    val soundEffectsEnabled: StateFlow<Boolean> = repository.prefs.soundEffectsEnabled
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), true)

    private val _lessonTutorStates = MutableStateFlow<Map<String, LessonTutorState>>(emptyMap())
    val lessonTutorStates: StateFlow<Map<String, LessonTutorState>> = _lessonTutorStates.asStateFlow()

    private var tutorRequestJobs: MutableMap<String, Job> = mutableMapOf()

    private var lastQuizRequestedCount: Int? = null
    private var lastQuizRequestedMode: QuizQuestionMode = QuizQuestionMode.ALL

    private val networkMonitor = NetworkMonitor(appContext)
    private val aiQuizGenerator = AiQuizQuestionGenerator()
    private val hybridQuizManager = HybridQuizManager(
        cachedDao = repository.cachedQuizQuestionDao,
        aiGenerator = aiQuizGenerator,
        networkMonitor = networkMonitor,
        scope = viewModelScope
    )

    val isOnline: StateFlow<Boolean> = networkMonitor.onlineFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), networkMonitor.isOnline())

    val quizPrefetchInfo: StateFlow<UnitPrefetchInfo> = hybridQuizManager.prefetchInfo

    val aiCountsByUnit: StateFlow<Map<String, Int>> = hybridQuizManager.aiCountsByUnitFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyMap())

    private val _unitProgress = MutableStateFlow<List<UnitProgress>>(emptyList())
    val unitProgress: StateFlow<List<UnitProgress>> = _unitProgress.asStateFlow()

    private val _quizAttempts = MutableStateFlow<List<QuizAttempt>>(emptyList())
    val quizAttempts: StateFlow<List<QuizAttempt>> = _quizAttempts.asStateFlow()

    private val _vocabulary = MutableStateFlow<List<VocabularyItem>>(emptyList())
    val vocabulary: StateFlow<List<VocabularyItem>> = _vocabulary.asStateFlow()

    private val _activeQuiz = MutableStateFlow<ActiveQuizState?>(null)
    val activeQuiz: StateFlow<ActiveQuizState?> = _activeQuiz.asStateFlow()

    private val _heartRecoveryState = MutableStateFlow<HeartRecoveryQuizState?>(null)
    val heartRecoveryState: StateFlow<HeartRecoveryQuizState?> = _heartRecoveryState.asStateFlow()

    private var pausedUnitQuizBeforeRecovery: ActiveQuizState? = null
    private var returnScreenBeforeRecovery: AppScreen? = null

    private val _translationSheet = MutableStateFlow<ActiveTranslationSheet?>(null)
    val translationSheet: StateFlow<ActiveTranslationSheet?> = _translationSheet.asStateFlow()

    private val _showBackgroundSheet = MutableStateFlow(false)
    val showBackgroundSheet: StateFlow<Boolean> = _showBackgroundSheet.asStateFlow()

    private val _showSoundSettingsSheet = MutableStateFlow(false)
    val showSoundSettingsSheet: StateFlow<Boolean> = _showSoundSettingsSheet.asStateFlow()

    private val _showMigrateGuestDialog = MutableStateFlow(false)
    val showMigrateGuestDialog: StateFlow<Boolean> = _showMigrateGuestDialog.asStateFlow()

    private val _showHeartDialog = MutableStateFlow(false)
    val showHeartDialog: StateFlow<Boolean> = _showHeartDialog.asStateFlow()

    private val _streakCelebration = MutableStateFlow<StreakCelebrationData?>(null)
    val streakCelebration: StateFlow<StreakCelebrationData?> = _streakCelebration.asStateFlow()

    private val _lastRewardSummary = MutableStateFlow<QuizRewardSummary?>(null)
    val lastRewardSummary: StateFlow<QuizRewardSummary?> = _lastRewardSummary.asStateFlow()

    private val _shopClaimBanner = MutableStateFlow<ShopClaimBanner?>(null)
    val shopClaimBanner: StateFlow<ShopClaimBanner?> = _shopClaimBanner.asStateFlow()

    private var shopClaimBannerJob: Job? = null
    private var shopClaimSeq: Int = 0

    private val _nowMillis = MutableStateFlow(System.currentTimeMillis())
    val nowMillis: StateFlow<Long> = _nowMillis.asStateFlow()

    private val _isSyncing = MutableStateFlow(false)
    val isSyncing: StateFlow<Boolean> = _isSyncing.asStateFlow()

    private val _syncError = MutableStateFlow<String?>(null)
    val syncError: StateFlow<String?> = _syncError.asStateFlow()

    private val _snackbar = MutableSharedFlow<String>(extraBufferCapacity = 4)
    val snackbar: SharedFlow<String> = _snackbar.asSharedFlow()

    private var dataObserveJobs: List<Job> = emptyList()
    private var localProfileJob: Job? = null

    init {
        viewModelScope.launch {
            repository.prefs.isGuestMode.collect { guest ->
                _isGuestMode.value = guest
                if (auth.currentUser == null && guest) {
                    bindLocalGuestData()
                }
                _isAuthReady.value = true
            }
        }
        // Live 1-second ticker for Heart regen countdown & Unlimited Hearts expiry
        viewModelScope.launch {
            while (true) {
                val now = System.currentTimeMillis()
                _nowMillis.value = now
                applyHeartRegenIfDue(now)
                delay(1000L)
            }
        }
        // Keep Streak Saver evening alarm synced automatically
        viewModelScope.launch {
            reminder.collect { rem ->
                if (rem.streakSaverEnabled) {
                    DailyReminderScheduler.scheduleStreakSaver(appContext, rem.streakSaverHour, rem.streakSaverMinute)
                }
            }
        }
        if (auth.currentUser != null) {
            onUserAuthenticated()
        }
    }

    private suspend fun applyHeartRegenIfDue(now: Long) {
        val current = _profile.value
        if (current.hearts >= GamificationConstants.MAX_HEARTS) return
        val regen = GamificationEngine.computeHeartRegen(
            currentHearts = current.hearts,
            lastRegenMillis = current.lastHeartRegenMillis,
            nowMillis = now
        )
        if (regen.hearts != current.hearts || regen.lastHeartRegenMillis != current.lastHeartRegenMillis) {
            val updated = current.copy(
                hearts = regen.hearts,
                lastHeartRegenMillis = regen.lastHeartRegenMillis
            )
            _profile.value = updated
            if (regen.hearts > current.hearts) {
                repository.saveGamificationState(auth.currentUser?.uid, updated)
            }
        }
    }

    private fun cancelDataJobs() {
        dataObserveJobs.forEach { it.cancel() }
        dataObserveJobs = emptyList()
        localProfileJob?.cancel()
        localProfileJob = null
    }

    private fun bindLocalGuestData() {
        cancelDataJobs()
        localProfileJob = viewModelScope.launch {
            repository.prefs.localProfile.collect { local ->
                if (auth.currentUser == null) {
                    _profile.value = local
                }
            }
        }
        dataObserveJobs = listOf(
            viewModelScope.launch {
                repository.localUnitProgress.collect { _unitProgress.value = it }
            },
            viewModelScope.launch {
                repository.localQuizAttempts.collect { _quizAttempts.value = it }
            },
            viewModelScope.launch {
                repository.localVocabulary.collect { _vocabulary.value = it }
            }
        )
    }

    fun onContinueAsGuest() {
        viewModelScope.launch {
            repository.prefs.setGuestMode(true)
            _isGuestMode.value = true
            bindLocalGuestData()
            _snackbar.emit("Masuk sebagai Tamu. Progres disimpan lokal di perangkat.")
        }
    }

    fun onUserAuthenticated() {
        val user = auth.currentUser ?: return
        val uid = user.uid
        viewModelScope.launch {
            repository.prefs.setGuestMode(false)
            _isGuestMode.value = false
            _syncError.value = null
            _isSyncing.value = true

            // Seed locally cached daily claim dates for this Google account immediately
            // so claimed buttons stay locked even while cloud sync is in flight or offline
            val cachedAccountClaims = repository.prefs.getAccountDailyClaimDates(uid)
            if (cachedAccountClaims.isNotEmpty()) {
                val cur = _profile.value
                val preMerged = GamificationEngine.mergeDailyClaimDates(
                    first = cur.dailyClaimDates,
                    second = cachedAccountClaims,
                    legacyDailyBonusDate = cur.lastDailyBonusDate
                )
                _profile.value = cur.copy(
                    uid = uid,
                    isGuest = false,
                    dailyClaimDates = preMerged,
                    lastDailyBonusDate = preMerged[DailyRewardPackageId.DAILY_BONUS.id] ?: cur.lastDailyBonusDate
                )
            }

            // Check if user had local Guest data worth offering migration
            val hadLocal = repository.hasLocalGuestData()

            // Bind remote profile
            val remoteProfileRes = repository.firestore.getOrCreateProfile(
                uid = uid,
                fallbackDisplayName = user.displayName.orEmpty(),
                fallbackEmail = user.email.orEmpty(),
                fallbackPhotoUrl = user.photoUrl?.toString().orEmpty(),
                appearance = appearance.value,
                reminder = reminder.value,
                soundAnimation = soundAnimationSettings.value
            )
            remoteProfileRes.onSuccess { p ->
                val mergedClaims = GamificationEngine.mergeDailyClaimDates(
                    first = cachedAccountClaims,
                    second = p.dailyClaimDates,
                    legacyDailyBonusDate = p.lastDailyBonusDate
                )
                val mergedProfile = p.copy(
                    dailyClaimDates = mergedClaims,
                    lastDailyBonusDate = mergedClaims[DailyRewardPackageId.DAILY_BONUS.id] ?: p.lastDailyBonusDate
                )
                _profile.value = mergedProfile
                repository.prefs.saveAccountDailyClaimDates(uid, mergedClaims)
                if (mergedClaims != p.dailyClaimDates) {
                    repository.firestore.updateGamificationState(mergedProfile)
                }
            }.onFailure { err ->
                _syncError.value = err.localizedMessage ?: "Gagal memuat profil cloud."
            }

            // Apply cloud preferences if available
            repository.firestore.readRemoteSettings(uid).onSuccess { (remoteApp, remoteRem, remoteSound) ->
                repository.prefs.updateThemeMode(remoteApp.themeMode)
                if (remoteApp.backgroundPreset != BackgroundPreset.CUSTOM_PHOTO) {
                    repository.prefs.updateBackground(remoteApp.backgroundPreset)
                }
                repository.prefs.updateScrimOpacity(remoteApp.scrimOpacity)
                repository.prefs.updateReminder(remoteRem)
                repository.prefs.updateSoundAnimationSettings(remoteSound)
            }

            // Observe cloud subcollections & profile daily claim status with two-tier Flow error unwrapping
            bindCloudData(uid)

            if (hadLocal) {
                _showMigrateGuestDialog.value = true
            }
            _isSyncing.value = false
        }
    }

    private fun bindCloudData(uid: String) {
        cancelDataJobs()
        dataObserveJobs = listOf(
            viewModelScope.launch {
                repository.firestore.observeUserDailyClaimDates(uid)
                    .catch { err -> handleStreamError(err, "status klaim harian") }
                    .collect { remoteClaims ->
                        if (remoteClaims.isEmpty()) return@collect
                        val cur = _profile.value
                        val merged = GamificationEngine.mergeDailyClaimDates(
                            first = cur.dailyClaimDates,
                            second = remoteClaims,
                            legacyDailyBonusDate = cur.lastDailyBonusDate
                        )
                        if (merged != cur.dailyClaimDates) {
                            _profile.value = cur.copy(
                                dailyClaimDates = merged,
                                lastDailyBonusDate = merged[DailyRewardPackageId.DAILY_BONUS.id]
                                    ?: cur.lastDailyBonusDate
                            )
                            repository.prefs.saveAccountDailyClaimDates(uid, merged)
                        }
                    }
            },
            viewModelScope.launch {
                repository.firestore.observeUnitProgress(uid)
                    .catch { err -> handleStreamError(err, "progres unit") }
                    .collect { list ->
                        _unitProgress.value = list
                        repository.cacheRemoteData(list, _quizAttempts.value, _vocabulary.value)
                    }
            },
            viewModelScope.launch {
                repository.firestore.observeQuizAttempts(uid)
                    .catch { err -> handleStreamError(err, "riwayat kuis") }
                    .collect { list ->
                        _quizAttempts.value = list
                        repository.cacheRemoteData(_unitProgress.value, list, _vocabulary.value)
                    }
            },
            viewModelScope.launch {
                repository.firestore.observeVocabulary(uid)
                    .catch { err -> handleStreamError(err, "Vocabulary Bank") }
                    .collect { list ->
                        _vocabulary.value = list
                        repository.cacheRemoteData(_unitProgress.value, _quizAttempts.value, list)
                    }
            }
        )
    }

    private suspend fun handleStreamError(error: Throwable, label: String) {
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) throw error
        val msg = (firestoreError ?: error).message ?: "Gagal menyinkronkan $label."
        _syncError.value = msg
    }

    fun dismissMigrateDialog() {
        _showMigrateGuestDialog.value = false
    }

    fun migrateGuestDataToCloud() {
        val uid = auth.currentUser?.uid ?: return
        _showMigrateGuestDialog.value = false
        viewModelScope.launch {
            _isSyncing.value = true
            repository.migrateLocalGuestDataToCloud(
                uid = uid,
                appearance = appearance.value,
                reminder = reminder.value,
                localProfile = _profile.value,
                soundAnimation = soundAnimationSettings.value
            )
                .onSuccess { count ->
                    _snackbar.emit("Berhasil menyinkronkan $count catatan belajar lokal ke cloud.")
                }
                .onFailure { e ->
                    _snackbar.emit("Gagal migrasi data: ${e.localizedMessage ?: "Coba lagi."}")
                }
            _isSyncing.value = false
        }
    }

    fun syncNow() {
        val uid = auth.currentUser?.uid
        if (uid == null) {
            viewModelScope.launch {
                _snackbar.emit("Tautkan akun Google untuk sinkronisasi cloud lintas perangkat.")
            }
            return
        }
        viewModelScope.launch {
            _isSyncing.value = true
            repository.migrateLocalGuestDataToCloud(
                uid = uid,
                appearance = appearance.value,
                reminder = reminder.value,
                localProfile = _profile.value,
                soundAnimation = soundAnimationSettings.value
            )
                .onSuccess {
                    _profile.value = _profile.value.copy(lastSyncedMillis = System.currentTimeMillis())
                    _snackbar.emit("Sinkronisasi data selesai.")
                }
                .onFailure { e ->
                    _snackbar.emit("Sinkronisasi gagal: ${e.localizedMessage ?: "Periksa jaringan."}")
                }
            _isSyncing.value = false
        }
    }

    fun prepareSignOut() {
        cancelDataJobs()
        shopClaimBannerJob?.cancel()
        _shopClaimBanner.value = null
        viewModelScope.launch {
            repository.prefs.setGuestMode(false)
            _isGuestMode.value = false
            _currentScreen.value = AppScreen.Home
            _currentTab.value = AppTab.MATERI
            _activeQuiz.value = null
            _profile.value = UserProfileData()
        }
    }

    // --- Navigation ---

    fun selectTab(tab: AppTab) {
        _currentTab.value = tab
        _currentScreen.value = AppScreen.Home
    }

    fun openBookUnits(bookId: String, mode: BookSectionMode) {
        _currentScreen.value = AppScreen.UnitList(bookId = bookId, mode = mode)
    }

    fun openLessonReader(bookId: String, unitNumber: Int) {
        val lesson = SampleDataProvider.getUnitsForBook(bookId)
            .firstOrNull { it.unitNumber == unitNumber }?.lessonContent
        if (lesson != null) {
            viewModelScope.launch {
                repository.prefs.markLessonRead(lessonReadKey(bookId, unitNumber))
            }
        }
        _currentScreen.value = AppScreen.LessonReader(bookId, unitNumber)
        // Proactively pre-generate 1 fresh question packet for the active unit in background while reading
        hybridQuizManager.triggerPrefetchForUnit(
            bookId = bookId,
            unitNumber = unitNumber,
            mode = lastQuizRequestedMode,
            desiredCount = (lastQuizRequestedCount ?: 10).coerceIn(5, 12)
        )
    }

    fun prefetchQuizForUnit(
        bookId: String,
        unitNumber: Int,
        mode: QuizQuestionMode = QuizQuestionMode.ALL,
        desiredCount: Int? = null
    ) {
        hybridQuizManager.triggerPrefetchForUnit(
            bookId = bookId,
            unitNumber = unitNumber,
            mode = mode,
            desiredCount = (desiredCount ?: 10).coerceIn(5, 12)
        )
    }

    suspend fun getCombinedUnitQuestions(bookId: String, unitNumber: Int): List<QuizQuestion> =
        hybridQuizManager.getCombinedUnitQuestions(bookId, unitNumber)

    fun lessonReadKey(bookId: String, unitNumber: Int): String = "${bookId}_u$unitNumber"

    fun clearPreselectQuizUnit() {
        val screen = _currentScreen.value
        if (screen is AppScreen.UnitList && screen.preselectQuizUnit != null) {
            _currentScreen.value = screen.copy(preselectQuizUnit = null)
        }
    }

    fun jumpFromLessonToQuiz(bookId: String, unitNumber: Int) {
        _currentTab.value = AppTab.KUIS
        val seedHasQuestions = SampleDataProvider.getQuestionsForUnit(bookId, unitNumber).isNotEmpty()
        val roomCount = aiCountsByUnit.value[lessonReadKey(bookId, unitNumber)] ?: 0
        val hasQuestions = seedHasQuestions || roomCount > 0 || hybridQuizManager.isOnline()
        _currentScreen.value = AppScreen.UnitList(
            bookId = bookId,
            mode = BookSectionMode.KUIS,
            preselectQuizUnit = if (hasQuestions) unitNumber else null
        )
        if (!hasQuestions) {
            showMessage("Bank soal Unit $unitNumber sedang disiapkan. Silakan pilih unit yang tersedia.")
        } else {
            prefetchQuizForUnit(bookId, unitNumber, lastQuizRequestedMode, lastQuizRequestedCount)
        }
    }

    fun openAttemptDetail(attempt: QuizAttempt) {
        _currentScreen.value = AppScreen.Result(attempt)
    }

    fun navigateBack() {
        when (val screen = _currentScreen.value) {
            is AppScreen.Result -> {
                if (screen.attempt.mode == QuizMode.UNIT_QUIZ) {
                    _currentTab.value = AppTab.KUIS
                    _currentScreen.value = AppScreen.UnitList(screen.attempt.bookId, BookSectionMode.KUIS)
                } else {
                    _currentScreen.value = AppScreen.Home
                }
            }
            is AppScreen.Quiz -> {
                val active = _activeQuiz.value
                _activeQuiz.value = null
                if (active != null && active.mode == QuizMode.UNIT_QUIZ) {
                    // Immediately discard old session and trigger fresh background pre-generation for next attempt
                    hybridQuizManager.onQuizSessionEnded(
                        bookId = active.bookId,
                        unitNumber = active.unitNumber,
                        lastMode = active.questionMode,
                        desiredCount = (lastQuizRequestedCount ?: active.questions.size).coerceIn(5, 12)
                    )
                    _currentTab.value = AppTab.KUIS
                    _currentScreen.value = AppScreen.UnitList(active.bookId, BookSectionMode.KUIS)
                } else {
                    _currentScreen.value = AppScreen.Home
                }
            }
            is AppScreen.LessonReader -> {
                _currentTab.value = AppTab.MATERI
                _currentScreen.value = AppScreen.UnitList(screen.bookId, BookSectionMode.MATERI)
            }
            is AppScreen.HeartRecoveryQuiz -> exitHeartRecoveryQuiz()
            is AppScreen.UnitList -> _currentScreen.value = AppScreen.Home
            is AppScreen.Home -> {
                if (_currentTab.value != AppTab.MATERI) _currentTab.value = AppTab.MATERI
            }
        }
    }

    // --- Appearance & Reminder ---

    fun setShowBackgroundSheet(show: Boolean) {
        _showBackgroundSheet.value = show
    }

    fun setShowSoundSettingsSheet(show: Boolean) {
        _showSoundSettingsSheet.value = show
    }

    fun updateSoundAnimationSettings(settings: SoundAnimationSettings) {
        viewModelScope.launch {
            repository.prefs.updateSoundAnimationSettings(settings)
            if (auth.currentUser != null) {
                repository.firestore.updateSoundAnimationSettings(settings)
            }
        }
    }

    fun setUiClickSoundEnabled(enabled: Boolean) {
        updateSoundAnimationSettings(soundAnimationSettings.value.copy(uiClickSoundEnabled = enabled))
    }

    fun setQuizRewardSoundEnabled(enabled: Boolean) {
        updateSoundAnimationSettings(soundAnimationSettings.value.copy(quizRewardSoundEnabled = enabled))
    }

    fun setVisualAnimationsEnabled(enabled: Boolean) {
        updateSoundAnimationSettings(soundAnimationSettings.value.copy(visualAnimationsEnabled = enabled))
    }

    fun setHapticFeedbackEnabled(enabled: Boolean) {
        updateSoundAnimationSettings(soundAnimationSettings.value.copy(hapticFeedbackEnabled = enabled))
    }

    fun toggleDarkLightMode() {
        val current = appearance.value.themeMode
        val next = if (current == ThemeMode.DARK) ThemeMode.LIGHT else ThemeMode.DARK
        setThemeMode(next)
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch {
            repository.prefs.updateThemeMode(mode)
            if (auth.currentUser != null) {
                repository.firestore.updatePreferences(
                    appearance.value.copy(themeMode = mode),
                    reminder.value
                )
            }
        }
    }

    fun setBackgroundPreset(preset: BackgroundPreset) {
        viewModelScope.launch {
            repository.prefs.updateBackground(preset)
            if (auth.currentUser != null) {
                repository.firestore.updatePreferences(
                    appearance.value.copy(backgroundPreset = preset),
                    reminder.value
                )
            }
        }
    }

    fun setCustomBackgroundFromPicker(uri: Uri) {
        viewModelScope.launch {
            val savedPath = LocalMediaHelper.copyPickedImageToInternal(appContext, uri, "custom_bg")
            if (savedPath != null) {
                repository.prefs.updateBackground(BackgroundPreset.CUSTOM_PHOTO, savedPath)
                _snackbar.emit("Background pribadi berhasil dipasang.")
            } else {
                _snackbar.emit("Gagal memuat gambar background.")
            }
        }
    }

    fun setScrimOpacity(opacity: Float) {
        viewModelScope.launch {
            repository.prefs.updateScrimOpacity(opacity)
        }
    }

    fun updateReminder(enabled: Boolean, hour: Int, minute: Int) {
        viewModelScope.launch {
            val next = reminder.value.copy(enabled = enabled, hour = hour, minute = minute)
            repository.prefs.updateReminder(next)
            if (enabled) {
                DailyReminderScheduler.scheduleDaily(appContext, hour, minute)
                _snackbar.emit(
                    String.format("Pengingat harian aktif pukul %02d:%02d.", hour, minute)
                )
            } else {
                DailyReminderScheduler.cancel(appContext)
                _snackbar.emit("Pengingat harian dinonaktifkan.")
            }
            if (auth.currentUser != null) {
                repository.firestore.updatePreferences(appearance.value, next)
            }
        }
    }

    fun updateStreakSaver(enabled: Boolean, hour: Int = 20, minute: Int = 30) {
        viewModelScope.launch {
            val next = reminder.value.copy(
                streakSaverEnabled = enabled,
                streakSaverHour = hour,
                streakSaverMinute = minute
            )
            repository.prefs.updateReminder(next)
            if (enabled) {
                DailyReminderScheduler.scheduleStreakSaver(appContext, hour, minute)
                _snackbar.emit(
                    String.format("Penyelamat Streak aktif pukul %02d:%02d.", hour, minute)
                )
            } else {
                DailyReminderScheduler.cancelStreakSaver(appContext)
                _snackbar.emit("Pengingat Penyelamat Streak dinonaktifkan.")
            }
            if (auth.currentUser != null) {
                repository.firestore.updatePreferences(appearance.value, next)
            }
        }
    }

    // --- Gamification Dialogs & Shop ---

    fun setShowHeartDialog(show: Boolean) {
        _showHeartDialog.value = show
    }

    fun dismissStreakCelebration() {
        _streakCelebration.value = null
    }

    private fun commitProfileUpdate(updated: UserProfileData, onDone: (suspend () -> Unit)? = null) {
        _profile.value = updated
        viewModelScope.launch {
            repository.saveGamificationState(auth.currentUser?.uid, updated)
            onDone?.invoke()
        }
    }

    fun claimDailyBonus() {
        claimDailyReward(DailyRewardPackageId.DAILY_BONUS)
    }

    fun claimFreeTopUpCoins() {
        claimDailyReward(DailyRewardPackageId.FREE_TOPUP_COINS)
    }

    fun claimDailyReward(packageId: DailyRewardPackageId) {
        val now = System.currentTimeMillis()
        val today = GamificationEngine.todayKey(now)
        val cur = _profile.value
        if (cur.isDailyRewardClaimed(packageId, today)) {
            val resetIn = GamificationEngine.formatDailyResetCountdown(
                GamificationEngine.millisUntilNextMidnight(now)
            )
            showMessage("${packageId.title} sudah diklaim hari ini. Reset besok pukul 00:00 ($resetIn).")
            return
        }

        val updatedClaims = GamificationEngine.mergeDailyClaimDates(
            first = cur.dailyClaimDates,
            second = mapOf(packageId.id to today),
            legacyDailyBonusDate = cur.lastDailyBonusDate
        )
        val updated = cur.copy(
            coins = cur.coins + packageId.coins,
            gems = cur.gems + packageId.gems,
            lastDailyBonusDate = updatedClaims[DailyRewardPackageId.DAILY_BONUS.id] ?: cur.lastDailyBonusDate,
            dailyClaimDates = updatedClaims
        )

        val message = if (packageId.gems > 0) {
            "Berhasil klaim +${packageId.coins} Koin & +${packageId.gems} Gems!"
        } else {
            "Berhasil klaim +${packageId.coins} Koin!"
        }

        QuizSoundEffects.playCoinReward(enabled = soundAnimationSettings.value.quizRewardSoundEnabled)
        triggerShopClaimBanner(
            message = message,
            coinsAdded = packageId.coins,
            gemsAdded = packageId.gems
        )
        commitProfileUpdate(updated) {
            _snackbar.emit(message)
        }
    }

    private fun triggerShopClaimBanner(message: String, coinsAdded: Int, gemsAdded: Int) {
        shopClaimBannerJob?.cancel()
        shopClaimSeq += 1
        _shopClaimBanner.value = ShopClaimBanner(
            message = message,
            coinsAdded = coinsAdded,
            gemsAdded = gemsAdded,
            triggerId = shopClaimSeq
        )
        shopClaimBannerJob = viewModelScope.launch {
            delay(2800L)
            _shopClaimBanner.value = null
        }
    }

    fun exchangeCoinsToGems() {
        val cur = _profile.value
        if (cur.coins < GamificationConstants.EXCHANGE_COINS_COST) {
            showMessage("Koin belum cukup (butuh ${GamificationConstants.EXCHANGE_COINS_COST} Koin).")
            return
        }
        val updated = cur.copy(
            coins = cur.coins - GamificationConstants.EXCHANGE_COINS_COST,
            gems = cur.gems + GamificationConstants.EXCHANGE_GEMS_REWARD
        )
        QuizSoundEffects.playCoinReward(enabled = soundAnimationSettings.value.quizRewardSoundEnabled)
        commitProfileUpdate(updated) {
            _snackbar.emit("Berhasil tukar ${GamificationConstants.EXCHANGE_COINS_COST} Koin menjadi ${GamificationConstants.EXCHANGE_GEMS_REWARD} Gems!")
        }
    }

    fun purchaseShopItem(item: ShopItemId, resumeQuizIfPaused: Boolean = false) {
        val cur = _profile.value
        val now = System.currentTimeMillis()
        val hasEnough = if (item.currency == CurrencyType.COINS) cur.coins >= item.price else cur.gems >= item.price
        if (!hasEnough) {
            val label = if (item.currency == CurrencyType.COINS) "Koin" else "Gems"
            showMessage("Saldo $label tidak cukup untuk membeli ${item.title}.")
            return
        }

        val updated = when (item) {
            ShopItemId.REFILL_HEARTS -> {
                if (cur.hearts >= GamificationConstants.MAX_HEARTS) {
                    showMessage("Hati kamu sudah penuh (5/5)!")
                    return
                }
                cur.copy(
                    coins = cur.coins - item.price,
                    hearts = GamificationConstants.MAX_HEARTS,
                    lastHeartRegenMillis = 0L
                )
            }
            ShopItemId.UNLIMITED_HEARTS -> {
                val base = maxOf(now, cur.unlimitedHeartsUntilMillis)
                cur.copy(
                    gems = cur.gems - item.price,
                    unlimitedHeartsUntilMillis = base + GamificationConstants.UNLIMITED_HEARTS_MS,
                    hearts = GamificationConstants.MAX_HEARTS,
                    lastHeartRegenMillis = 0L
                )
            }
            ShopItemId.STREAK_FREEZE -> {
                if (cur.streakFreezeCount >= GamificationConstants.MAX_STREAK_FREEZE) {
                    showMessage("Stok Streak Freeze sudah maksimal (${GamificationConstants.MAX_STREAK_FREEZE}).")
                    return
                }
                cur.copy(
                    gems = cur.gems - item.price,
                    streakFreezeCount = cur.streakFreezeCount + 1
                )
            }
            ShopItemId.DOUBLE_COINS -> cur.copy(
                coins = cur.coins - item.price,
                doubleCoinsCount = cur.doubleCoinsCount + 1
            )
            ShopItemId.FIFTY_FIFTY -> cur.copy(
                coins = cur.coins - item.price,
                fiftyFiftyCount = cur.fiftyFiftyCount + 1
            )
            ShopItemId.SECOND_CHANCE -> cur.copy(
                coins = cur.coins - item.price,
                secondChanceCount = cur.secondChanceCount + 1
            )
            ShopItemId.GRAMMAR_HINT -> cur.copy(
                coins = cur.coins - item.price,
                grammarHintCount = cur.grammarHintCount + 1
            )
        }

        QuizSoundEffects.playShopPurchase(enabled = soundAnimationSettings.value.quizRewardSoundEnabled)
        commitProfileUpdate(updated) {
            _snackbar.emit("${item.title} berhasil dibeli!")
        }

        if (resumeQuizIfPaused) {
            _activeQuiz.value?.let { quiz ->
                if (quiz.isPausedOutOfHearts) {
                    _activeQuiz.value = quiz.copy(isPausedOutOfHearts = false)
                }
            }
        }
    }

    fun activateQuizBooster(booster: BoosterType) {
        val state = _activeQuiz.value ?: return
        val q = state.currentQuestion ?: return
        val cur = _profile.value

        when (booster) {
            BoosterType.DOUBLE_COINS -> {
                if (cur.doubleCoinsCount <= 0) {
                    showMessage("Stok Double Coins 2x habis. Beli di tab Toko!")
                    return
                }
                if (state.doubleCoinsRemaining > 0) {
                    showMessage("Double Coins 2x sudah aktif (${state.doubleCoinsRemaining} soal tersisa).")
                    return
                }
                commitProfileUpdate(cur.copy(doubleCoinsCount = cur.doubleCoinsCount - 1))
                _activeQuiz.value = state.copy(doubleCoinsRemaining = GamificationConstants.DOUBLE_COINS_QUESTIONS)
                showMessage("⚡ Double Coins 2x aktif untuk 3 soal berikutnya!")
            }

            BoosterType.FIFTY_FIFTY -> {
                if (state.isCurrentChecked) return
                if (q.type != QuestionType.MULTIPLE_CHOICE || q.options.size < 3) {
                    showMessage("50:50 hanya berlaku untuk soal Pilihan Ganda.")
                    return
                }
                if (state.currentEliminatedOptions.isNotEmpty()) {
                    showMessage("50:50 sudah digunakan pada nomor ini.")
                    return
                }
                if (cur.fiftyFiftyCount <= 0) {
                    showMessage("Stok 50:50 habis. Beli di tab Toko!")
                    return
                }
                val wrongOptions = q.options.filterNot {
                    it.trim().equals(q.correctAnswer.trim(), ignoreCase = true)
                }.shuffled().take(2).toSet()
                val clearedSelection = if (state.currentAnswer in wrongOptions) {
                    state.userAnswers - q.id
                } else {
                    state.userAnswers
                }
                val nextSelectedOption = if (state.selectedOption in wrongOptions) null else state.selectedOption
                commitProfileUpdate(cur.copy(fiftyFiftyCount = cur.fiftyFiftyCount - 1))
                _activeQuiz.value = state.copy(
                    selectedOption = nextSelectedOption,
                    activeEliminatedOptions = wrongOptions,
                    eliminatedOptions = state.eliminatedOptions + (q.id to wrongOptions),
                    userAnswers = clearedSelection
                )
                showMessage("✂️ 2 opsi jawaban salah berhasil dihapus!")
            }

            BoosterType.SECOND_CHANCE -> {
                if (state.isCurrentChecked) return
                if (state.mode == QuizMode.VOCAB_QUIZ) {
                    showMessage("Kuis Vocabulary Bank gratis tanpa mengurangi hati!")
                    return
                }
                if (state.isSecondChanceArmedCurrent) {
                    showMessage("Perisai Second Chance sudah aktif di nomor ini.")
                    return
                }
                if (cur.secondChanceCount <= 0) {
                    showMessage("Stok Second Chance habis. Beli di tab Toko!")
                    return
                }
                commitProfileUpdate(cur.copy(secondChanceCount = cur.secondChanceCount - 1))
                _activeQuiz.value = state.copy(secondChanceArmedIds = state.secondChanceArmedIds + q.id)
                showMessage("🛡️ Second Chance aktif! Kamu aman dari kehilangan hati di soal ini.")
            }

            BoosterType.GRAMMAR_HINT -> {
                if (state.isGrammarHintRevealedCurrent) {
                    showMessage("Petunjuk rumus sudah ditampilkan di atas.")
                    return
                }
                if (cur.grammarHintCount <= 0) {
                    showMessage("Stok Grammar Hint habis. Beli di tab Toko!")
                    return
                }
                commitProfileUpdate(cur.copy(grammarHintCount = cur.grammarHintCount - 1))
                _activeQuiz.value = state.copy(revealedGrammarHintIds = state.revealedGrammarHintIds + q.id)
                showMessage("📖 Rumus grammar untuk soal ini dibuka!")
            }
        }
    }

    // --- Profile ---

    fun updateProfile(displayName: String, username: String, email: String, avatarPresetId: String) {
        viewModelScope.launch {
            val cleanName = displayName.trim().ifBlank { _profile.value.displayName }.take(80)
            val cleanUsername = username.trim().ifBlank { _profile.value.username }.take(40)
            val uid = auth.currentUser?.uid
            if (uid == null) {
                repository.prefs.updateProfileFields(
                    displayName = cleanName,
                    username = cleanUsername,
                    email = email,
                    avatarPresetId = avatarPresetId
                )
                _snackbar.emit("Profil lokal berhasil diperbarui.")
            } else {
                repository.firestore.updateProfile(
                    displayName = cleanName,
                    username = cleanUsername,
                    avatarPresetId = avatarPresetId,
                    photoUrl = _profile.value.photoUriOrUrl.takeIf { it.startsWith("http") }
                ).onSuccess {
                    _profile.value = _profile.value.copy(
                        displayName = cleanName,
                        username = cleanUsername,
                        avatarPresetId = avatarPresetId,
                        lastSyncedMillis = System.currentTimeMillis()
                    )
                    _snackbar.emit("Profil cloud berhasil diperbarui.")
                }.onFailure { e ->
                    _snackbar.emit("Gagal menyimpan profil: ${e.localizedMessage ?: "Coba lagi."}")
                }
            }
        }
    }

    fun updateProfilePhotoFromPicker(uri: Uri) {
        viewModelScope.launch {
            val savedPath = LocalMediaHelper.copyPickedImageToInternal(appContext, uri, "avatar_photo")
            if (savedPath != null) {
                repository.prefs.updateProfileFields(
                    displayName = _profile.value.displayName,
                    username = _profile.value.username,
                    customPhotoPath = savedPath
                )
                _profile.value = _profile.value.copy(photoUriOrUrl = savedPath)
                _snackbar.emit("Foto profil berhasil diperbarui.")
            } else {
                _snackbar.emit("Gagal memuat foto profil.")
            }
        }
    }

    fun toggleSoundEffects() {
        val next = !soundAnimationSettings.value.quizRewardSoundEnabled
        setQuizRewardSoundEnabled(next)
        viewModelScope.launch {
            _snackbar.emit(if (next) "Efek suara kuis & gamifikasi diaktifkan." else "Efek suara kuis & gamifikasi dibisukan.")
        }
    }

    fun askLessonTutor(bookId: String, unitNumber: Int, rawQuestion: String) {
        val question = rawQuestion.trim()
        if (question.isBlank()) return
        val unitKey = lessonReadKey(bookId, unitNumber)
        val existing = _lessonTutorStates.value[unitKey] ?: LessonTutorState(unitKey = unitKey)
        if (existing.isLoading) return

        val book = SampleDataProvider.getBookById(bookId)
        val unit = SampleDataProvider.getUnitsForBook(bookId).firstOrNull { it.unitNumber == unitNumber }
        val lesson = unit?.lessonContent

        val priorHistory = existing.messages
            .filter { !it.isError && !it.isStreaming && it.text.isNotBlank() }
            .map { TutorChatTurn(isUser = it.isUser, text = it.text) }

        val userMsgId = "tu_${UUID.randomUUID().toString().take(8)}"
        val aiMsgId = "ta_${UUID.randomUUID().toString().take(8)}"

        val initialMessages = existing.messages +
            LessonTutorMessage(id = userMsgId, isUser = true, text = question) +
            LessonTutorMessage(id = aiMsgId, isUser = false, text = "", isStreaming = true)

        updateTutorState(
            unitKey,
            LessonTutorState(
                unitKey = unitKey,
                messages = initialMessages,
                isLoading = true,
                lastError = null
            )
        )

        tutorRequestJobs[unitKey]?.cancel()
        tutorRequestJobs[unitKey] = viewModelScope.launch {
            val result = tutorAiService.askTutorStream(
                bookTitle = book.title,
                unit = unit,
                lesson = lesson,
                history = priorHistory,
                userQuestion = question,
                onPartialText = { partial ->
                    updateTutorMessage(unitKey, aiMsgId) { msg ->
                        msg.copy(text = partial, isStreaming = true, isError = false)
                    }
                }
            )
            result.onSuccess { finalText ->
                updateTutorMessage(unitKey, aiMsgId) { msg ->
                    msg.copy(text = finalText, isStreaming = false, isError = false)
                }
                val latest = _lessonTutorStates.value[unitKey] ?: return@onSuccess
                updateTutorState(unitKey, latest.copy(isLoading = false, lastError = null))
            }.onFailure { err ->
                val errorText = err.localizedMessage?.takeIf { it.isNotBlank() }
                    ?: "Gagal terhubung ke AI Tutor. Periksa koneksi internet lalu coba lagi."
                updateTutorMessage(unitKey, aiMsgId) { msg ->
                    msg.copy(
                        text = errorText,
                        isStreaming = false,
                        isError = true
                    )
                }
                val latest = _lessonTutorStates.value[unitKey] ?: return@onFailure
                updateTutorState(unitKey, latest.copy(isLoading = false, lastError = errorText))
            }
        }
    }

    fun clearLessonTutor(bookId: String, unitNumber: Int) {
        val unitKey = lessonReadKey(bookId, unitNumber)
        tutorRequestJobs.remove(unitKey)?.cancel()
        _lessonTutorStates.value = _lessonTutorStates.value - unitKey
    }

    private fun updateTutorState(unitKey: String, state: LessonTutorState) {
        _lessonTutorStates.value = _lessonTutorStates.value + (unitKey to state)
    }

    private fun updateTutorMessage(
        unitKey: String,
        messageId: String,
        transform: (LessonTutorMessage) -> LessonTutorMessage
    ) {
        val current = _lessonTutorStates.value[unitKey] ?: return
        val updatedMessages = current.messages.map { if (it.id == messageId) transform(it) else it }
        updateTutorState(unitKey, current.copy(messages = updatedMessages))
    }

    // --- Quiz Engine ---

    fun startUnitQuiz(
        bookId: String,
        unitNumber: Int,
        questionCount: Int? = null,
        questionMode: QuizQuestionMode = QuizQuestionMode.ALL
    ) {
        val cur = _profile.value
        val isUnlimited = GamificationEngine.isUnlimitedHeartsActive(cur.unlimitedHeartsUntilMillis)
        if (cur.hearts <= 0 && !isUnlimited) {
            _showHeartDialog.value = true
            showMessage("Hati kamu habis! Pulihkan hati atau latihan Vocab Bank gratis.")
            return
        }

        lastQuizRequestedCount = questionCount
        lastQuizRequestedMode = questionMode
        val book = SampleDataProvider.getBookById(bookId)
        val unitTitle = SampleDataProvider.getUnitTitle(bookId, unitNumber)

        viewModelScope.launch {
            val loaded = hybridQuizManager.loadInstantQuiz(
                bookId = bookId,
                unitNumber = unitNumber,
                requestedCount = questionCount,
                questionMode = questionMode
            )

            if (loaded.questions.isEmpty()) {
                if (!hybridQuizManager.isOnline()) {
                    _snackbar.emit("Belum ada soal mode '${questionMode.shortLabel}' untuk Unit $unitNumber secara offline.")
                } else {
                    _snackbar.emit("Bank soal Unit $unitNumber sedang disiapkan di latar belakang. Coba lagi sebentar lagi.")
                    hybridQuizManager.triggerPrefetchForUnit(
                        bookId = bookId,
                        unitNumber = unitNumber,
                        mode = questionMode,
                        desiredCount = (questionCount ?: 10).coerceIn(5, 12),
                        forceRefresh = true
                    )
                }
                return@launch
            }

            val onlineNow = hybridQuizManager.isOnline()
            val shouldTopUp = onlineNow && loaded.missingAiTopUpCount > 0
            val sourceLabel = when {
                loaded.usedOnlineAi && shouldTopUp -> "AI Segar • Melengkapi"
                loaded.usedOnlineAi -> "AI Segar"
                onlineNow && shouldTopUp -> "Instan • Menyegarkan AI"
                else -> "Offline • Acak Segar"
            }

            _lastRewardSummary.value = null
            _currentTab.value = AppTab.KUIS
            val sessionStart = System.currentTimeMillis()
            _activeQuiz.value = ActiveQuizState(
                bookId = bookId,
                bookTitle = book.title,
                unitNumber = unitNumber,
                unitTitle = unitTitle,
                mode = QuizMode.UNIT_QUIZ,
                questionMode = questionMode,
                questions = loaded.questions,
                startedAtMillis = sessionStart,
                isTopUpStreaming = shouldTopUp,
                sourceLabel = sourceLabel
            )
            _currentScreen.value = AppScreen.Quiz

            // If user picked a mode/count not fully cached yet, stream remaining fresh AI questions seamlessly
            if (shouldTopUp) {
                hybridQuizManager.streamTopUpForActiveQuiz(
                    bookId = bookId,
                    unitNumber = unitNumber,
                    questionMode = questionMode,
                    neededCount = loaded.missingAiTopUpCount,
                    existingPrompts = loaded.questions.map { it.prompt },
                    onQuestionsReady = { freshAi ->
                        mergeTopUpQuestionsIntoActiveQuiz(
                            sessionStart = sessionStart,
                            bookId = bookId,
                            unitNumber = unitNumber,
                            targetTotal = loaded.targetTotalCount,
                            freshAi = freshAi
                        )
                    }
                )
            }
        }
    }

    private fun mergeTopUpQuestionsIntoActiveQuiz(
        sessionStart: Long,
        bookId: String,
        unitNumber: Int,
        targetTotal: Int,
        freshAi: List<QuizQuestion>
    ) {
        val current = _activeQuiz.value ?: return
        if (current.startedAtMillis != sessionStart ||
            current.bookId != bookId ||
            current.unitNumber != unitNumber
        ) return

        val existingPrompts = current.questions.map { it.prompt.trim().lowercase() }.toMutableSet()
        val uniqueNew = freshAi.filter { existingPrompts.add(it.prompt.trim().lowercase()) }
        if (uniqueNew.isEmpty()) {
            _activeQuiz.value = current.copy(isTopUpStreaming = false, sourceLabel = if (current.sourceLabel.contains("AI Segar")) "AI Segar" else "Bank Soal Lokal")
            return
        }

        val updatedList = current.questions.toMutableList()
        var aiIdx = 0

        // 1. Replace upcoming un-answered, un-checked local slots with fresh AI questions
        val safeReplaceStart = (current.currentIndex + 1).coerceAtLeast(0)
        for (i in safeReplaceStart until updatedList.size) {
            if (aiIdx >= uniqueNew.size) break
            val q = updatedList[i]
            val isUnanswered = q.id !in current.checkedQuestionIds && current.userAnswers[q.id].isNullOrBlank()
            val isLocalSeed = !q.id.startsWith("ai_")
            if (isUnanswered && isLocalSeed) {
                updatedList[i] = uniqueNew[aiIdx++]
            }
        }

        // 2. Append any remaining fresh AI questions if current session is shorter than requested count
        while (aiIdx < uniqueNew.size && updatedList.size < targetTotal) {
            updatedList.add(uniqueNew[aiIdx++])
        }

        _activeQuiz.value = current.copy(
            questions = updatedList,
            isTopUpStreaming = false,
            sourceLabel = "AI Segar"
        )
    }

    fun retryUnitQuiz(bookId: String, unitNumber: Int) {
        startUnitQuiz(bookId, unitNumber, lastQuizRequestedCount, lastQuizRequestedMode)
    }

    fun startVocabularyBankQuiz() {
        val items = _vocabulary.value
        if (items.size < 2) {
            viewModelScope.launch {
                _snackbar.emit("Simpan minimal 2 kata di Vocabulary Bank untuk memulai kuis.")
            }
            return
        }
        val targetItems = items.sortedBy { if (it.mastered) 1 else 0 }.take(12)
        val distractorPool = (items.map { it.translationId } + listOf(
            "memusatkan pikiran", "meningkatkan", "kebiasaan", "keterlambatan",
            "meminta maaf", "dengan percaya diri", "akhir pekan", "berjalan cepat"
        )).distinct()

        val questions = targetItems.mapIndexed { idx, entry ->
            val useFillBlank = idx % 3 == 2
            if (useFillBlank) {
                QuizQuestion(
                    id = "vbq_${entry.id}",
                    bookId = "vocab_bank",
                    unitNumber = entry.unitNumber,
                    type = QuestionType.FILL_IN_BLANK,
                    prompt = "Ketik kata/frasa Inggris untuk arti: \"${entry.translationId}\"",
                    hint = if (entry.contextSentence.isNotBlank()) "Konteks: ${entry.contextSentence}" else "Awali dengan '${entry.wordOrPhrase.take(2)}...'",
                    correctAnswer = entry.wordOrPhrase,
                    explanationId = entry.grammarNote.ifBlank {
                        "'${entry.wordOrPhrase}' berarti '${entry.translationId}' (asal: ${entry.bookTitle}${if (entry.unitNumber > 0) " Unit ${entry.unitNumber}" else ""})."
                    },
                    bookReference = entry.bookTitle,
                    pageNumber = if (entry.unitNumber > 0) "Unit ${entry.unitNumber}" else "Vocab Bank"
                )
            } else {
                val wrongChoices = distractorPool
                    .filterNot { it.equals(entry.translationId, ignoreCase = true) }
                    .shuffled()
                    .take(3)
                QuizQuestion(
                    id = "vbq_${entry.id}",
                    bookId = "vocab_bank",
                    unitNumber = entry.unitNumber,
                    type = QuestionType.MULTIPLE_CHOICE,
                    prompt = "What is the Indonesian meaning of \"${entry.wordOrPhrase}\"?",
                    hint = entry.partOfSpeech.ifBlank { "Pilih arti paling tepat." },
                    options = (wrongChoices + entry.translationId).shuffled(),
                    correctAnswer = entry.translationId,
                    explanationId = entry.grammarNote.ifBlank {
                        "'${entry.wordOrPhrase}' berarti '${entry.translationId}'."
                    },
                    bookReference = entry.bookTitle,
                    pageNumber = if (entry.unitNumber > 0) "Unit ${entry.unitNumber}" else "Vocab Bank"
                )
            }
        }

        _activeQuiz.value = ActiveQuizState(
            bookId = "vocab_bank",
            bookTitle = "Vocabulary Bank Pribadi",
            unitNumber = 0,
            unitTitle = "Kuis Hafalan Vocabulary Bank",
            mode = QuizMode.VOCAB_QUIZ,
            questions = questions,
            startedAtMillis = System.currentTimeMillis()
        )
        _currentScreen.value = AppScreen.Quiz
    }

    // --- Quizizz-style Heart Recovery Vocabulary Practice ---

    fun startHeartRecoveryQuiz(fromPausedUnitQuiz: Boolean = false) {
        val currentUnitQuiz = _activeQuiz.value
        val hasPausedQuiz = fromPausedUnitQuiz && currentUnitQuiz != null && currentUnitQuiz.mode == QuizMode.UNIT_QUIZ
        pausedUnitQuizBeforeRecovery = if (hasPausedQuiz) currentUnitQuiz else null
        returnScreenBeforeRecovery = when {
            hasPausedQuiz -> AppScreen.UnitList(currentUnitQuiz!!.bookId, BookSectionMode.KUIS)
            _currentScreen.value is AppScreen.HeartRecoveryQuiz -> AppScreen.Home
            else -> _currentScreen.value
        }

        val vocabItems = _vocabulary.value
        val (firstQuestion, usedKeys) = HeartRecoveryQuestionGenerator.buildNextQuestion(
            userVocabulary = vocabItems,
            usedWordKeys = emptySet(),
            questionSeq = 0
        )

        _heartRecoveryState.value = HeartRecoveryQuizState(
            currentQuestion = firstQuestion,
            selectedOption = null,
            feedbackStatus = RecoveryFeedbackStatus.NONE,
            roundCorrectCount = 0,
            targetCorrectPerHeart = GamificationConstants.HEART_RECOVERY_TARGET_CORRECT,
            totalCorrectInSession = 0,
            totalAnsweredInSession = 0,
            currentCombo = 0,
            bestCombo = 0,
            heartsRecoveredInSession = 0,
            showHeartAwardOverlay = false,
            usesUserVocabBank = vocabItems.isNotEmpty(),
            userVocabWordCount = vocabItems.size,
            hasPausedUnitQuiz = hasPausedQuiz,
            questionSeq = 0,
            lastAnswerAnimTrigger = 0,
            usedWordKeys = usedKeys
        )
        _currentScreen.value = AppScreen.HeartRecoveryQuiz
    }

    fun selectHeartRecoveryOption(option: String) {
        val state = _heartRecoveryState.value ?: return
        val q = state.currentQuestion ?: return
        if (state.isAnswered || state.showHeartAwardOverlay) return

        val isCorrect = option.trim().equals(q.correctAnswer.trim(), ignoreCase = true)
        val newTotalAnswered = state.totalAnsweredInSession + 1

        if (isCorrect) {
            val newCombo = state.currentCombo + 1
            val newBestCombo = maxOf(state.bestCombo, newCombo)
            val newTotalCorrect = state.totalCorrectInSession + 1
            val newRoundCorrect = state.roundCorrectCount + 1
            val reachedTarget = newRoundCorrect >= state.targetCorrectPerHeart

            var recoveredDelta = 0
            if (reachedTarget) {
                val curProfile = _profile.value
                if (curProfile.hearts < GamificationConstants.MAX_HEARTS) {
                    val nextHearts = (curProfile.hearts + 1).coerceAtMost(GamificationConstants.MAX_HEARTS)
                    val nextAnchor = if (nextHearts >= GamificationConstants.MAX_HEARTS) {
                        0L
                    } else if (curProfile.lastHeartRegenMillis <= 0L) {
                        System.currentTimeMillis()
                    } else {
                        curProfile.lastHeartRegenMillis
                    }
                    commitProfileUpdate(
                        curProfile.copy(
                            hearts = nextHearts,
                            lastHeartRegenMillis = nextAnchor
                        )
                    )
                    recoveredDelta = 1
                }
            }

            val quizSoundOn = soundAnimationSettings.value.quizRewardSoundEnabled
            if (reachedTarget) {
                QuizSoundEffects.playStreakCelebration(enabled = quizSoundOn)
            } else if (newCombo >= 2) {
                QuizSoundEffects.playCombo(comboCount = newCombo, enabled = quizSoundOn)
            } else {
                QuizSoundEffects.playCorrect(enabled = quizSoundOn)
            }

            _heartRecoveryState.value = state.copy(
                selectedOption = option,
                feedbackStatus = RecoveryFeedbackStatus.CORRECT,
                roundCorrectCount = newRoundCorrect,
                totalCorrectInSession = newTotalCorrect,
                totalAnsweredInSession = newTotalAnswered,
                currentCombo = newCombo,
                bestCombo = newBestCombo,
                heartsRecoveredInSession = state.heartsRecoveredInSession + recoveredDelta,
                showHeartAwardOverlay = reachedTarget,
                lastAnswerAnimTrigger = state.lastAnswerAnimTrigger + 1
            )
        } else {
            // Wrong answer resets combo, NEVER costs hearts
            QuizSoundEffects.playWrong(enabled = soundAnimationSettings.value.quizRewardSoundEnabled)
            _heartRecoveryState.value = state.copy(
                selectedOption = option,
                feedbackStatus = RecoveryFeedbackStatus.WRONG,
                totalAnsweredInSession = newTotalAnswered,
                currentCombo = 0,
                lastAnswerAnimTrigger = state.lastAnswerAnimTrigger + 1
            )
        }
    }

    fun nextHeartRecoveryQuestion() {
        val state = _heartRecoveryState.value ?: return
        if (state.showHeartAwardOverlay) return
        val nextSeq = state.questionSeq + 1
        val (nextQuestion, nextUsed) = HeartRecoveryQuestionGenerator.buildNextQuestion(
            userVocabulary = _vocabulary.value,
            usedWordKeys = state.usedWordKeys,
            questionSeq = nextSeq
        )
        _heartRecoveryState.value = state.copy(
            currentQuestion = nextQuestion,
            selectedOption = null,
            feedbackStatus = RecoveryFeedbackStatus.NONE,
            questionSeq = nextSeq,
            usedWordKeys = nextUsed
        )
    }

    fun continueHeartRecoveryAfterAward() {
        val state = _heartRecoveryState.value ?: return
        val nextSeq = state.questionSeq + 1
        val (nextQuestion, nextUsed) = HeartRecoveryQuestionGenerator.buildNextQuestion(
            userVocabulary = _vocabulary.value,
            usedWordKeys = state.usedWordKeys,
            questionSeq = nextSeq
        )
        _heartRecoveryState.value = state.copy(
            currentQuestion = nextQuestion,
            selectedOption = null,
            feedbackStatus = RecoveryFeedbackStatus.NONE,
            roundCorrectCount = 0,
            showHeartAwardOverlay = false,
            questionSeq = nextSeq,
            usedWordKeys = nextUsed
        )
    }

    fun resumeUnitQuizFromRecovery() {
        val paused = pausedUnitQuizBeforeRecovery
        pausedUnitQuizBeforeRecovery = null
        returnScreenBeforeRecovery = null
        _heartRecoveryState.value = null
        if (paused != null && _profile.value.hearts > 0) {
            _activeQuiz.value = paused.copy(isPausedOutOfHearts = false)
            _currentScreen.value = AppScreen.Quiz
        } else if (paused != null) {
            _activeQuiz.value = null
            _currentScreen.value = AppScreen.UnitList(paused.bookId, BookSectionMode.KUIS)
        } else {
            _currentScreen.value = AppScreen.Home
        }
    }

    fun exitHeartRecoveryQuiz() {
        val fallbackScreen = returnScreenBeforeRecovery ?: AppScreen.Home
        val paused = pausedUnitQuizBeforeRecovery
        pausedUnitQuizBeforeRecovery = null
        returnScreenBeforeRecovery = null
        _heartRecoveryState.value = null

        // If user came from a paused Unit Quiz and recovered at least 1 heart, resume cleanly;
        // otherwise return to UnitList/Home without locking them in an empty-heart dialog.
        if (paused != null && _profile.value.hearts <= 0) {
            _activeQuiz.value = null
            _currentScreen.value = AppScreen.UnitList(paused.bookId, BookSectionMode.KUIS)
        } else if (paused != null) {
            _activeQuiz.value = paused.copy(isPausedOutOfHearts = false)
            _currentScreen.value = AppScreen.Quiz
        } else {
            _currentScreen.value = if (fallbackScreen is AppScreen.Quiz && _activeQuiz.value == null) {
                AppScreen.Home
            } else {
                fallbackScreen
            }
        }
    }

    fun selectAnswer(answer: String) {
        val state = _activeQuiz.value ?: return
        val q = state.currentQuestion ?: return
        if (state.isAnswerSubmitted) return
        val updatedState = when (q.type) {
            QuestionType.MULTIPLE_CHOICE -> state.copy(
                selectedOption = answer,
                userAnswers = state.userAnswers + (q.id to answer)
            )
            else -> state.copy(
                userTextInput = answer,
                userAnswers = state.userAnswers + (q.id to answer)
            )
        }
        _activeQuiz.value = updatedState
    }

    fun toggleHint() {
        val state = _activeQuiz.value ?: return
        _activeQuiz.value = state.copy(showHint = !state.showHint)
    }

    fun checkCurrentAnswer() {
        val state = _activeQuiz.value ?: return
        val q = state.currentQuestion ?: return
        if (state.isAnswerSubmitted) return

        val evaluation = AnswerEvaluator.evaluate(q, state.currentAnswer)
        val correct = evaluation.isCorrect
        val curProfile = _profile.value
        val now = System.currentTimeMillis()
        val isUnlimited = GamificationEngine.isUnlimitedHeartsActive(curProfile.unlimitedHeartsUntilMillis, now)

        if (correct) {
            QuizSoundEffects.playCorrect(
                enabled = soundAnimationSettings.value.quizRewardSoundEnabled,
                isTypoAccepted = evaluation.isTypoAccepted
            )
            val multiplier = if (state.doubleCoinsRemaining > 0) 2 else 1
            val coinBonus = GamificationConstants.COINS_PER_CORRECT * multiplier
            val updatedProfile = curProfile.copy(coins = curProfile.coins + coinBonus)
            commitProfileUpdate(updatedProfile)
            _activeQuiz.value = state.copy(
                isAnswerSubmitted = true,
                isCorrect = true,
                checkedQuestionIds = state.checkedQuestionIds + q.id,
                answerEvaluations = state.answerEvaluations + (q.id to evaluation),
                doubleCoinsRemaining = (state.doubleCoinsRemaining - 1).coerceAtLeast(0),
                coinsEarnedInSession = state.coinsEarnedInSession + coinBonus,
                lastAnswerCoinBonus = coinBonus,
                lastAnswerProtected = false,
                lastFeedbackTrigger = state.lastFeedbackTrigger + 1
            )
            return
        }

        // Wrong answer handling
        QuizSoundEffects.playWrong(enabled = soundAnimationSettings.value.quizRewardSoundEnabled)

        if (state.mode == QuizMode.UNIT_QUIZ) {
            // Check Second Chance shield first
            if (q.id in state.secondChanceArmedIds) {
                _activeQuiz.value = state.copy(
                    selectedOption = null,
                    userTextInput = "",
                    isAnswerSubmitted = false,
                    isCorrect = null,
                    secondChanceArmedIds = state.secondChanceArmedIds - q.id,
                    secondChanceSavedIds = state.secondChanceSavedIds + q.id,
                    userAnswers = state.userAnswers - q.id,
                    lastAnswerProtected = true,
                    lastAnswerCoinBonus = null,
                    lastFeedbackTrigger = state.lastFeedbackTrigger + 1
                )
                showMessage("🛡️ Second Chance menyelamatkanmu! Pilih jawaban lain tanpa kehilangan hati.")
                return
            }

            if (!isUnlimited) {
                val newHearts = (curProfile.hearts - 1).coerceAtLeast(0)
                val newAnchor = if (curProfile.hearts >= GamificationConstants.MAX_HEARTS || curProfile.lastHeartRegenMillis <= 0L) {
                    now
                } else {
                    curProfile.lastHeartRegenMillis
                }
                val updatedProfile = curProfile.copy(
                    hearts = newHearts,
                    lastHeartRegenMillis = newAnchor
                )
                commitProfileUpdate(updatedProfile)
                _activeQuiz.value = state.copy(
                    isAnswerSubmitted = true,
                    isCorrect = false,
                    checkedQuestionIds = state.checkedQuestionIds + q.id,
                    answerEvaluations = state.answerEvaluations + (q.id to evaluation),
                    doubleCoinsRemaining = (state.doubleCoinsRemaining - 1).coerceAtLeast(0),
                    heartLostPulse = state.heartLostPulse + 1,
                    lastAnswerCoinBonus = null,
                    lastAnswerProtected = false,
                    lastFeedbackTrigger = state.lastFeedbackTrigger + 1,
                    isPausedOutOfHearts = newHearts <= 0
                )
                return
            }
        }

        _activeQuiz.value = state.copy(
            isAnswerSubmitted = true,
            isCorrect = false,
            checkedQuestionIds = state.checkedQuestionIds + q.id,
            answerEvaluations = state.answerEvaluations + (q.id to evaluation),
            doubleCoinsRemaining = (state.doubleCoinsRemaining - 1).coerceAtLeast(0),
            lastAnswerCoinBonus = null,
            lastAnswerProtected = false,
            lastFeedbackTrigger = state.lastFeedbackTrigger + 1
        )
    }

    fun nextOrFinishQuiz() {
        val state = _activeQuiz.value ?: return
        if (!state.isLastQuestion) {
            val nextIndex = state.currentIndex + 1
            val nextQuestion = state.questions.getOrNull(nextIndex)
            val alreadyChecked = nextQuestion != null && nextQuestion.id in state.checkedQuestionIds
            val savedAnswer = if (alreadyChecked) state.userAnswers[nextQuestion.id].orEmpty() else ""
            val savedEval = if (alreadyChecked) state.answerEvaluations[nextQuestion.id] else null
            _translationSheet.value = null
            _activeQuiz.value = state.copy(
                currentIndex = nextIndex,
                selectedOption = if (alreadyChecked && nextQuestion.type == QuestionType.MULTIPLE_CHOICE) savedAnswer.ifBlank { null } else null,
                userTextInput = if (alreadyChecked && nextQuestion.type != QuestionType.MULTIPLE_CHOICE) savedAnswer else "",
                isAnswerSubmitted = alreadyChecked,
                isCorrect = if (alreadyChecked) savedEval?.isCorrect else null,
                activeEliminatedOptions = emptySet(),
                eliminatedOptions = emptyMap(),
                showHint = false,
                lastAnswerCoinBonus = null,
                lastAnswerProtected = false
            )
            return
        }
        finishQuiz(state)
    }

    fun previousQuestion() {
        val state = _activeQuiz.value ?: return
        if (state.currentIndex > 0) {
            val prevIndex = state.currentIndex - 1
            val prevQuestion = state.questions.getOrNull(prevIndex)
            val alreadyChecked = prevQuestion != null && prevQuestion.id in state.checkedQuestionIds
            val savedAnswer = if (alreadyChecked) state.userAnswers[prevQuestion.id].orEmpty() else ""
            val savedEval = if (alreadyChecked) state.answerEvaluations[prevQuestion.id] else null
            _translationSheet.value = null
            _activeQuiz.value = state.copy(
                currentIndex = prevIndex,
                selectedOption = if (alreadyChecked && prevQuestion.type == QuestionType.MULTIPLE_CHOICE) savedAnswer.ifBlank { null } else null,
                userTextInput = if (alreadyChecked && prevQuestion.type != QuestionType.MULTIPLE_CHOICE) savedAnswer else "",
                isAnswerSubmitted = alreadyChecked,
                isCorrect = if (alreadyChecked) savedEval?.isCorrect else null,
                activeEliminatedOptions = emptySet(),
                showHint = false,
                lastAnswerCoinBonus = null,
                lastAnswerProtected = false
            )
        }
    }

    private fun finishQuiz(state: ActiveQuizState) {
        val records = state.questions.map { q ->
            val userAns = state.userAnswers[q.id].orEmpty().trim()
            val evaluation = state.answerEvaluations[q.id] ?: AnswerEvaluator.evaluate(q, userAns)
            AnswerRecord(
                questionId = q.id,
                prompt = q.prompt,
                userAnswer = userAns,
                correctAnswer = q.correctAnswer,
                isCorrect = evaluation.isCorrect,
                explanation = q.explanationId,
                bookReference = q.bookReference,
                pageNumber = q.pageNumber,
                isTypoAccepted = evaluation.isTypoAccepted
            )
        }
        val correctCount = records.count { it.isCorrect }
        val total = records.size.coerceAtLeast(1)
        val scorePercent = ((correctCount * 100.0) / total).toInt().coerceIn(0, 100)
        val durationSeconds = ((System.currentTimeMillis() - state.startedAtMillis) / 1000L)
            .toInt()
            .coerceIn(1, 86400)

        val now = System.currentTimeMillis()
        val attempt = QuizAttempt(
            id = "att_${UUID.randomUUID().toString().replace("-", "").take(16)}",
            bookId = state.bookId,
            bookTitle = state.bookTitle,
            unitNumber = state.unitNumber,
            unitTitle = state.unitTitle,
            mode = state.mode,
            scorePercent = scorePercent,
            correctCount = correctCount,
            totalQuestions = total,
            durationSeconds = durationSeconds,
            answers = records,
            createdAtMillis = now
        )

        val uid = auth.currentUser?.uid
        val existingProg = _unitProgress.value.firstOrNull {
            it.bookId == state.bookId && it.unitNumber == state.unitNumber
        }

        // Compute streak update (with Streak Freeze protection & milestone Gems)
        val curProfile = _profile.value
        val streakResult = GamificationEngine.computeStreakOnQuizComplete(
            currentStreak = curProfile.streakDays,
            lastStudyDate = curProfile.lastStudyDate,
            freezeCount = curProfile.streakFreezeCount,
            activeDates = curProfile.activeStudyDates,
            frozenDates = curProfile.frozenDates,
            nowMillis = now
        )

        // Compute completion Gems & Vocabulary Bank +1 Heart recovery
        val completionGems = when {
            state.mode == QuizMode.UNIT_QUIZ && scorePercent >= 80 -> GamificationConstants.GEMS_UNIT_PASS
            state.mode == QuizMode.UNIT_QUIZ -> GamificationConstants.GEMS_UNIT_COMPLETE
            else -> GamificationConstants.GEMS_VOCAB_COMPLETE
        }
        val recoveredHeart = state.mode == QuizMode.VOCAB_QUIZ && curProfile.hearts < GamificationConstants.MAX_HEARTS
        val nextHearts = if (recoveredHeart) (curProfile.hearts + 1).coerceAtMost(GamificationConstants.MAX_HEARTS) else curProfile.hearts
        val nextRegenAnchor = if (nextHearts >= GamificationConstants.MAX_HEARTS) 0L else curProfile.lastHeartRegenMillis

        val totalGemsEarned = completionGems + streakResult.milestoneGems
        val updatedProfile = curProfile.copy(
            streakDays = streakResult.newStreak,
            lastStudyDate = streakResult.todayKey,
            streakFreezeCount = streakResult.freezeRemaining,
            activeStudyDates = streakResult.updatedActiveDates,
            frozenDates = streakResult.updatedFrozenDates,
            gems = curProfile.gems + totalGemsEarned,
            hearts = nextHearts,
            lastHeartRegenMillis = nextRegenAnchor
        )
        _profile.value = updatedProfile
        _lastRewardSummary.value = QuizRewardSummary(
            coinsEarned = state.coinsEarnedInSession,
            gemsEarned = completionGems,
            heartRecovered = recoveredHeart,
            streakMilestoneGems = streakResult.milestoneGems
        )
        val quizSoundOn = soundAnimationSettings.value.quizRewardSoundEnabled
        if (streakResult.streakIncreased) {
            QuizSoundEffects.playStreakCelebration(enabled = quizSoundOn)
            _streakCelebration.value = StreakCelebrationData(
                streakDays = streakResult.newStreak,
                milestoneGems = streakResult.milestoneGems,
                usedFreeze = streakResult.usedFreeze
            )
        } else {
            QuizSoundEffects.playQuizComplete(enabled = quizSoundOn)
        }

        viewModelScope.launch {
            repository.saveQuizResult(
                uid = uid,
                attempt = attempt,
                currentProgress = existingProg,
                currentStreakDays = curProfile.streakDays,
                lastStudyDate = curProfile.lastStudyDate
            ).onFailure { err ->
                _snackbar.emit("Hasil tersimpan lokal; sinkron cloud tertunda: ${err.localizedMessage ?: ""}")
            }

            // Persist full updated gamification state (coins, gems, hearts, streak calendar, freeze)
            repository.saveGamificationState(uid, updatedProfile)

            if (state.mode == QuizMode.VOCAB_QUIZ) {
                records.forEach { rec ->
                    val vocabId = rec.questionId.removePrefix("vbq_")
                    val vocabItem = _vocabulary.value.firstOrNull { it.id == vocabId }
                    if (vocabItem != null) {
                        repository.recordVocabQuizResult(uid, vocabItem, rec.isCorrect)
                    }
                }
            }

            _activeQuiz.value = null
            _currentScreen.value = AppScreen.Result(attempt)

            // Immediately pre-generate a brand-new question packet in the background after finishing a unit quiz
            if (state.mode == QuizMode.UNIT_QUIZ && state.unitNumber > 0) {
                hybridQuizManager.onQuizSessionEnded(
                    bookId = state.bookId,
                    unitNumber = state.unitNumber,
                    lastMode = state.questionMode,
                    desiredCount = (lastQuizRequestedCount ?: state.questions.size).coerceIn(5, 12)
                )
            }
        }
    }

    // --- Tap-to-Translate & Vocabulary Bank ---

    fun notifyTapToTranslateDisabled() {
        _translationSheet.value = null
        showMessage(appContext.getString(R.string.tap_to_translate_disabled_hint))
    }

    fun openTapToTranslate(
        query: String,
        contextSentence: String,
        isFullSentence: Boolean,
        bookId: String,
        bookTitle: String,
        unitNumber: Int
    ) {
        if (_currentScreen.value is AppScreen.Quiz) {
            val quizState = _activeQuiz.value
            if (quizState != null && !quizState.isTapToTranslateEnabled) {
                notifyTapToTranslateDisabled()
                return
            }
        }
        val cleanQuery = query.trim()
        if (cleanQuery.isBlank()) return
        val offline = if (!isFullSentence) translationService.lookupOffline(cleanQuery) else null
        val alreadySaved = _vocabulary.value.any {
            it.wordOrPhrase.equals(offline?.query ?: cleanQuery, ignoreCase = true)
        }
        _translationSheet.value = ActiveTranslationSheet(
            query = offline?.query ?: cleanQuery,
            contextSentence = contextSentence,
            isFullSentence = isFullSentence,
            bookId = bookId,
            bookTitle = bookTitle,
            unitNumber = unitNumber,
            offlineResult = offline,
            aiState = AiTranslationState.Idle,
            isSaved = alreadySaved
        )
        // Automatically fetch AI translation for full sentences or words missing from offline dict
        if (isFullSentence || offline == null) {
            requestAiTranslation()
        }
    }

    fun requestAiTranslation() {
        val sheet = _translationSheet.value ?: return
        if (sheet.aiState is AiTranslationState.Loading) return
        _translationSheet.value = sheet.copy(aiState = AiTranslationState.Loading)
        viewModelScope.launch {
            val result = translationService.translateWithAi(
                query = sheet.query,
                contextSentence = sheet.contextSentence,
                isFullSentence = sheet.isFullSentence
            )
            val current = _translationSheet.value ?: return@launch
            if (current.query != sheet.query) return@launch
            result.onSuccess { res ->
                _translationSheet.value = current.copy(aiState = AiTranslationState.Success(res))
            }.onFailure { e ->
                _translationSheet.value = current.copy(
                    aiState = AiTranslationState.Error(
                        e.localizedMessage ?: "Gagal terhubung ke terjemahan AI. Periksa koneksi internet."
                    )
                )
            }
        }
    }

    fun dismissTranslationSheet() {
        _translationSheet.value = null
    }

    fun saveCurrentTranslationToVocab() {
        val sheet = _translationSheet.value ?: return
        val chosen: TranslationResult = (sheet.aiState as? AiTranslationState.Success)?.result
            ?: sheet.offlineResult
            ?: return
        val item = VocabularyItem(
            id = "voc_${UUID.randomUUID().toString().replace("-", "").take(16)}",
            wordOrPhrase = sheet.query,
            translationId = chosen.translationId,
            contextSentence = sheet.contextSentence,
            grammarNote = chosen.grammarNote,
            partOfSpeech = chosen.partOfSpeech,
            bookId = sheet.bookId,
            bookTitle = sheet.bookTitle,
            unitNumber = sheet.unitNumber,
            source = chosen.source,
            mastered = false,
            correctStreak = 0,
            createdAtMillis = System.currentTimeMillis()
        )
        viewModelScope.launch {
            repository.saveVocabularyItem(auth.currentUser?.uid, item)
                .onSuccess {
                    _translationSheet.value = _translationSheet.value?.copy(isSaved = true)
                    _snackbar.emit("\"${sheet.query}\" disimpan ke Vocabulary Bank.")
                }
                .onFailure {
                    _snackbar.emit("Disimpan secara lokal; sinkronisasi cloud tertunda.")
                }
        }
    }

    fun addManualVocabulary(word: String, translation: String, contextSentence: String) {
        if (word.isBlank() || translation.isBlank()) return
        val item = VocabularyItem(
            id = "voc_${UUID.randomUUID().toString().replace("-", "").take(16)}",
            wordOrPhrase = word.trim(),
            translationId = translation.trim(),
            contextSentence = contextSentence.trim(),
            bookId = "manual",
            bookTitle = "Catatan Pribadi",
            unitNumber = 0,
            source = VocabSource.USER,
            createdAtMillis = System.currentTimeMillis()
        )
        viewModelScope.launch {
            repository.saveVocabularyItem(auth.currentUser?.uid, item)
            _snackbar.emit("\"${word.trim()}\" ditambahkan ke Vocabulary Bank.")
        }
    }

    fun toggleVocabularyMastered(item: VocabularyItem) {
        viewModelScope.launch {
            repository.toggleVocabularyMastered(auth.currentUser?.uid, item)
        }
    }

    fun deleteVocabulary(item: VocabularyItem) {
        viewModelScope.launch {
            repository.deleteVocabularyItem(auth.currentUser?.uid, item.id)
            _snackbar.emit("\"${item.wordOrPhrase}\" dihapus dari Vocabulary Bank.")
        }
    }

    fun showMessage(msg: String) {
        viewModelScope.launch { _snackbar.emit(msg) }
    }
}
