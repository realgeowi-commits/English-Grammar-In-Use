package com.example.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Bookmarks
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.credentials.CredentialManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.firebase.signOutGoogle
import com.example.data.seed.SampleDataProvider
import com.example.domain.model.DailyRewardPackageId
import com.example.domain.model.GamificationEngine
import com.example.domain.model.ShopItemId
import com.example.domain.model.ThemeMode
import com.example.ui.audio.LocalFeedbackController
import com.example.ui.audio.ProvideAppFeedback
import com.example.ui.components.HeartDetailDialog
import com.example.ui.components.SoundAnimationSettingsSheet
import com.example.ui.components.StreakCelebrationDialog
import com.example.ui.components.StudyBackgroundLayer
import com.example.ui.components.TranslationPopoverSheet
import com.example.ui.screens.AnimatedSplashScreen
import com.example.ui.screens.BackgroundPickerSheet
import com.example.ui.screens.BooksHomeScreen
import com.example.ui.screens.HeartRecoveryQuizScreen
import com.example.ui.screens.LessonReaderScreen
import com.example.ui.screens.ProfileSettingsScreen
import com.example.ui.screens.ProgressTrackerScreen
import com.example.ui.screens.QuizResultScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.ShopScreen
import com.example.ui.screens.UnitListScreen
import com.example.ui.screens.VocabBankScreen
import com.example.ui.screens.WelcomeAuthScreen
import com.example.ui.state.AppScreen
import com.example.ui.state.AppTab
import com.example.ui.state.BookSectionMode
import com.example.ui.theme.EnglishGrammarTheme
import com.example.ui.viewmodel.MainViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

@Composable
fun AppRoot(viewModel: MainViewModel) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    var firebaseUser by remember { mutableStateOf(Firebase.auth.currentUser) }
    DisposableEffect(Unit) {
        val listener = FirebaseAuth.AuthStateListener { auth -> firebaseUser = auth.currentUser }
        Firebase.auth.addAuthStateListener(listener)
        onDispose { Firebase.auth.removeAuthStateListener(listener) }
    }

    val isAuthReady by viewModel.isAuthReady.collectAsStateWithLifecycle()
    val isGuestMode by viewModel.isGuestMode.collectAsStateWithLifecycle()
    val appearance by viewModel.appearance.collectAsStateWithLifecycle()
    val reminder by viewModel.reminder.collectAsStateWithLifecycle()
    val profile by viewModel.profile.collectAsStateWithLifecycle()
    val currentTab by viewModel.currentTab.collectAsStateWithLifecycle()
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val unitProgress by viewModel.unitProgress.collectAsStateWithLifecycle()
    val readLessonKeys by viewModel.readLessonKeys.collectAsStateWithLifecycle()
    val soundAnimationSettings by viewModel.soundAnimationSettings.collectAsStateWithLifecycle()
    val soundEffectsEnabled by viewModel.soundEffectsEnabled.collectAsStateWithLifecycle()
    val lessonTutorStates by viewModel.lessonTutorStates.collectAsStateWithLifecycle()
    val attempts by viewModel.quizAttempts.collectAsStateWithLifecycle()
    val vocabItems by viewModel.vocabulary.collectAsStateWithLifecycle()
    val activeQuiz by viewModel.activeQuiz.collectAsStateWithLifecycle()
    val heartRecoveryState by viewModel.heartRecoveryState.collectAsStateWithLifecycle()
    val translationSheet by viewModel.translationSheet.collectAsStateWithLifecycle()
    val showBackgroundSheet by viewModel.showBackgroundSheet.collectAsStateWithLifecycle()
    val showSoundSettingsSheet by viewModel.showSoundSettingsSheet.collectAsStateWithLifecycle()
    val showMigrateDialog by viewModel.showMigrateGuestDialog.collectAsStateWithLifecycle()
    val showHeartDialog by viewModel.showHeartDialog.collectAsStateWithLifecycle()
    val streakCelebration by viewModel.streakCelebration.collectAsStateWithLifecycle()
    val lastRewardSummary by viewModel.lastRewardSummary.collectAsStateWithLifecycle()
    val shopClaimBanner by viewModel.shopClaimBanner.collectAsStateWithLifecycle()
    val nowMillis by viewModel.nowMillis.collectAsStateWithLifecycle()
    val isSyncing by viewModel.isSyncing.collectAsStateWithLifecycle()
    val quizPrefetchInfo by viewModel.quizPrefetchInfo.collectAsStateWithLifecycle()
    val aiCountsByUnit by viewModel.aiCountsByUnit.collectAsStateWithLifecycle()
    val isOnline by viewModel.isOnline.collectAsStateWithLifecycle()

    val isUnlimitedHearts = GamificationEngine.isUnlimitedHeartsActive(profile.unlimitedHeartsUntilMillis, nowMillis)
    val unlimitedRemainingMillis = (profile.unlimitedHeartsUntilMillis - nowMillis).coerceAtLeast(0L)
    val heartRegenState = GamificationEngine.computeHeartRegen(profile.hearts, profile.lastHeartRegenMillis, nowMillis)
    val todayKey = GamificationEngine.todayKey(nowMillis)
    val dailyBonusClaimed = profile.isDailyRewardClaimed(DailyRewardPackageId.DAILY_BONUS, todayKey)
    val freeTopUpClaimed = profile.isDailyRewardClaimed(DailyRewardPackageId.FREE_TOPUP_COINS, todayKey)
    val nextDailyResetInMillis = GamificationEngine.millisUntilNextMidnight(nowMillis)

    val isDarkTheme = when (appearance.themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(Unit) {
        viewModel.snackbar.collect { msg ->
            snackbarHostState.showSnackbar(msg)
        }
    }

    var showSplash by rememberSaveable { mutableStateOf(true) }

    EnglishGrammarTheme(darkTheme = isDarkTheme) {
        ProvideAppFeedback(settings = soundAnimationSettings) {
            val feedback = LocalFeedbackController.current
            Box(modifier = Modifier.fillMaxSize()) {
            when {
                !isAuthReady -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        if (!showSplash) {
                            CircularProgressIndicator()
                        }
                    }
                }

                firebaseUser == null && !isGuestMode -> {
                    WelcomeAuthScreen(
                        onGoogleAuthSuccess = {
                            firebaseUser = Firebase.auth.currentUser
                            viewModel.onUserAuthenticated()
                        },
                        onContinueAsGuest = { viewModel.onContinueAsGuest() }
                    )
                }

                else -> {
                    StudyBackgroundLayer(settings = appearance, isDarkTheme = isDarkTheme) {
                        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                            val useRail = maxWidth >= 700.dp
                            val showBottomChrome = currentScreen is AppScreen.Home

                            Scaffold(
                                containerColor = Color.Transparent,
                                contentWindowInsets = WindowInsets.safeDrawing,
                                snackbarHost = { SnackbarHost(snackbarHostState) },
                                bottomBar = {
                                    if (!useRail && showBottomChrome) {
                                        NavigationBar(
                                            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
                                            windowInsets = WindowInsets.navigationBars
                                        ) {
                                            AppTab.entries.forEach { tab ->
                                                val selected = currentTab == tab
                                                NavigationBarItem(
                                                    selected = selected,
                                                    onClick = {
                                                        feedback.navTab()
                                                        viewModel.selectTab(tab)
                                                    },
                                                    icon = { Icon(tabIcon(tab, selected), contentDescription = tab.label) },
                                                    label = {
                                                        Text(
                                                            text = tab.label,
                                                            fontSize = 10.sp,
                                                            maxLines = 1,
                                                            softWrap = false,
                                                            overflow = TextOverflow.Ellipsis
                                                        )
                                                    },
                                                    modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}")
                                                )
                                            }
                                        }
                                    }
                                }
                            ) { innerPadding ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(innerPadding)
                                ) {
                                    if (useRail && showBottomChrome) {
                                        NavigationRail(
                                            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f),
                                            modifier = Modifier.fillMaxHeight()
                                        ) {
                                            AppTab.entries.forEach { tab ->
                                                val selected = currentTab == tab
                                                NavigationRailItem(
                                                    selected = selected,
                                                    onClick = {
                                                        feedback.navTab()
                                                        viewModel.selectTab(tab)
                                                    },
                                                    icon = { Icon(tabIcon(tab, selected), contentDescription = tab.label) },
                                                    label = { Text(tab.label) },
                                                    modifier = Modifier.testTag("rail_tab_${tab.name.lowercase()}")
                                                )
                                            }
                                        }
                                    }

                                    Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                                        when (val screen = currentScreen) {
                                            is AppScreen.Home -> {
                                                when (currentTab) {
                                                    AppTab.MATERI -> BooksHomeScreen(
                                                        mode = BookSectionMode.MATERI,
                                                        profile = profile,
                                                        isUnlimitedHearts = isUnlimitedHearts,
                                                        isDarkTheme = isDarkTheme,
                                                        unitProgress = unitProgress,
                                                        readLessonKeys = readLessonKeys,
                                                        vocabCount = vocabItems.size,
                                                        onToggleTheme = { viewModel.toggleDarkLightMode() },
                                                        onOpenBackgroundSheet = { viewModel.setShowBackgroundSheet(true) },
                                                        onOpenSoundSettings = { viewModel.setShowSoundSettingsSheet(true) },
                                                        onSelectBook = { bookId -> viewModel.openBookUnits(bookId, BookSectionMode.MATERI) },
                                                        onStartVocabQuiz = { viewModel.startVocabularyBankQuiz() },
                                                        onOpenProfile = { viewModel.selectTab(AppTab.PROFILE) },
                                                        onOpenProgress = { viewModel.selectTab(AppTab.PROGRESS) },
                                                        onOpenShop = { viewModel.selectTab(AppTab.SHOP) },
                                                        onOpenHeartDialog = { viewModel.setShowHeartDialog(true) },
                                                        onContinueLearning = { bookId, unitNumber ->
                                                            val hasLesson = com.example.data.seed.SampleDataProvider
                                                                .getUnitsForBook(bookId)
                                                                .firstOrNull { it.unitNumber == unitNumber }
                                                                ?.lessonContent != null
                                                            if (hasLesson) {
                                                                viewModel.openLessonReader(bookId, unitNumber)
                                                            } else {
                                                                viewModel.openBookUnits(bookId, BookSectionMode.MATERI)
                                                            }
                                                        }
                                                    )

                                                    AppTab.KUIS -> BooksHomeScreen(
                                                        mode = BookSectionMode.KUIS,
                                                        profile = profile,
                                                        isUnlimitedHearts = isUnlimitedHearts,
                                                        isDarkTheme = isDarkTheme,
                                                        unitProgress = unitProgress,
                                                        readLessonKeys = readLessonKeys,
                                                        vocabCount = vocabItems.size,
                                                        onToggleTheme = { viewModel.toggleDarkLightMode() },
                                                        onOpenBackgroundSheet = { viewModel.setShowBackgroundSheet(true) },
                                                        onOpenSoundSettings = { viewModel.setShowSoundSettingsSheet(true) },
                                                        onSelectBook = { bookId -> viewModel.openBookUnits(bookId, BookSectionMode.KUIS) },
                                                        onStartVocabQuiz = { viewModel.startVocabularyBankQuiz() },
                                                        onOpenProfile = { viewModel.selectTab(AppTab.PROFILE) },
                                                        onOpenProgress = { viewModel.selectTab(AppTab.PROGRESS) },
                                                        onOpenShop = { viewModel.selectTab(AppTab.SHOP) },
                                                        onOpenHeartDialog = { viewModel.setShowHeartDialog(true) },
                                                        onContinueLearning = { bookId, unitNumber ->
                                                            viewModel.jumpFromLessonToQuiz(bookId, unitNumber)
                                                        }
                                                    )

                                                AppTab.VOCAB -> VocabBankScreen(
                                                    items = vocabItems,
                                                    onOpenSoundSettings = { viewModel.setShowSoundSettingsSheet(true) },
                                                    onToggleMastered = { viewModel.toggleVocabularyMastered(it) },
                                                    onDelete = { viewModel.deleteVocabulary(it) },
                                                    onAddManual = { w, t, c -> viewModel.addManualVocabulary(w, t, c) },
                                                    onStartVocabQuiz = { viewModel.startVocabularyBankQuiz() },
                                                    onShowMessage = { viewModel.showMessage(it) }
                                                )

                                                AppTab.SHOP -> ShopScreen(
                                                    profile = profile,
                                                    isUnlimitedHearts = isUnlimitedHearts,
                                                    unlimitedRemainingMillis = unlimitedRemainingMillis,
                                                    nextRegenInMillis = heartRegenState.nextRegenInMillis,
                                                    dailyBonusClaimed = dailyBonusClaimed,
                                                    freeTopUpClaimed = freeTopUpClaimed,
                                                    nextDailyResetInMillis = nextDailyResetInMillis,
                                                    claimBanner = shopClaimBanner,
                                                    onOpenSoundSettings = { viewModel.setShowSoundSettingsSheet(true) },
                                                    onClaimDailyBonus = { viewModel.claimDailyBonus() },
                                                    onFreeTopUpCoins = { viewModel.claimFreeTopUpCoins() },
                                                    onExchangeCoinsToGems = { viewModel.exchangeCoinsToGems() },
                                                    onBuyItem = { viewModel.purchaseShopItem(it) }
                                                )

                                                AppTab.PROGRESS -> ProgressTrackerScreen(
                                                    streakDays = profile.streakDays,
                                                    lastStudyDate = profile.lastStudyDate,
                                                    streakFreezeCount = profile.streakFreezeCount,
                                                    activeStudyDates = profile.activeStudyDates,
                                                    frozenDates = profile.frozenDates,
                                                    unitProgress = unitProgress,
                                                    attempts = attempts,
                                                    reminder = reminder,
                                                    onOpenSoundSettings = { viewModel.setShowSoundSettingsSheet(true) },
                                                    onUpdateReminder = { en, h, m -> viewModel.updateReminder(en, h, m) },
                                                    onUpdateStreakSaver = { en, h, m -> viewModel.updateStreakSaver(en, h, m) },
                                                    onOpenAttempt = { viewModel.openAttemptDetail(it) },
                                                    onShowMessage = { viewModel.showMessage(it) }
                                                )

                                                AppTab.PROFILE -> ProfileSettingsScreen(
                                                    profile = profile,
                                                    appearance = appearance,
                                                    soundAnimation = soundAnimationSettings,
                                                    isDarkTheme = isDarkTheme,
                                                    isSyncing = isSyncing,
                                                    masteredUnitsCount = unitProgress.count { it.mastered },
                                                    totalAttempts = attempts.size,
                                                    vocabCount = vocabItems.size,
                                                    onUpdateProfile = { n, u, e, a -> viewModel.updateProfile(n, u, e, a) },
                                                    onPickPhoto = { uri -> viewModel.updateProfilePhotoFromPicker(uri) },
                                                    onToggleDarkMode = { viewModel.toggleDarkLightMode() },
                                                    onOpenBackgroundSheet = { viewModel.setShowBackgroundSheet(true) },
                                                    onToggleUiClickSound = { viewModel.setUiClickSoundEnabled(it) },
                                                    onToggleQuizRewardSound = { viewModel.setQuizRewardSoundEnabled(it) },
                                                    onToggleVisualAnimations = { viewModel.setVisualAnimationsEnabled(it) },
                                                    onToggleHapticFeedback = { viewModel.setHapticFeedbackEnabled(it) },
                                                    onSyncNow = { viewModel.syncNow() },
                                                    onLinkGoogleSuccess = {
                                                        firebaseUser = Firebase.auth.currentUser
                                                        viewModel.onUserAuthenticated()
                                                    },
                                                    onSignOut = {
                                                        viewModel.prepareSignOut()
                                                        if (Firebase.auth.currentUser != null) {
                                                            signOutGoogle(credentialManager, scope) {
                                                                firebaseUser = null
                                                            }
                                                        }
                                                    },
                                                    onShowMessage = { viewModel.showMessage(it) }
                                                )
                                            }
                                        }

                                        is AppScreen.UnitList -> UnitListScreen(
                                            bookId = screen.bookId,
                                            mode = screen.mode,
                                            preselectQuizUnit = screen.preselectQuizUnit,
                                            unitProgress = unitProgress,
                                            readLessonKeys = readLessonKeys,
                                            currentHearts = profile.hearts,
                                            isUnlimitedHearts = isUnlimitedHearts,
                                            isOnline = isOnline,
                                            prefetchInfo = quizPrefetchInfo,
                                            aiCountsByUnit = aiCountsByUnit,
                                            onPrefetchUnit = { unitNum, qMode, count ->
                                                viewModel.prefetchQuizForUnit(screen.bookId, unitNum, qMode, count)
                                            },
                                            loadCombinedQuestions = { unitNum ->
                                                viewModel.getCombinedUnitQuestions(screen.bookId, unitNum)
                                            },
                                            onBack = { viewModel.navigateBack() },
                                            onOpenSoundSettings = { viewModel.setShowSoundSettingsSheet(true) },
                                            onOpenLesson = { unitNum -> viewModel.openLessonReader(screen.bookId, unitNum) },
                                            onStartQuizWithCount = { unitNum, count, qMode ->
                                                viewModel.startUnitQuiz(screen.bookId, unitNum, count, qMode)
                                            },
                                            onClearPreselectQuizUnit = { viewModel.clearPreselectQuizUnit() },
                                            onShowMessage = { viewModel.showMessage(it) }
                                        )

                                        is AppScreen.LessonReader -> {
                                            val book = remember(screen.bookId) { SampleDataProvider.getBookById(screen.bookId) }
                                            val unitKey = viewModel.lessonReadKey(screen.bookId, screen.unitNumber)
                                            val tutorState = lessonTutorStates[unitKey]
                                                ?: com.example.ui.state.LessonTutorState(unitKey = unitKey)
                                            LessonReaderScreen(
                                                bookId = screen.bookId,
                                                unitNumber = screen.unitNumber,
                                                tutorState = tutorState,
                                                onBack = { viewModel.navigateBack() },
                                                onOpenSoundSettings = { viewModel.setShowSoundSettingsSheet(true) },
                                                onJumpToQuiz = {
                                                    viewModel.jumpFromLessonToQuiz(screen.bookId, screen.unitNumber)
                                                },
                                                onAskTutor = { question ->
                                                    viewModel.askLessonTutor(screen.bookId, screen.unitNumber, question)
                                                },
                                                onClearTutor = {
                                                    viewModel.clearLessonTutor(screen.bookId, screen.unitNumber)
                                                },
                                                onWordTap = { word, sentence ->
                                                    viewModel.openTapToTranslate(
                                                        query = word,
                                                        contextSentence = sentence,
                                                        isFullSentence = false,
                                                        bookId = screen.bookId,
                                                        bookTitle = book.title,
                                                        unitNumber = screen.unitNumber
                                                    )
                                                },
                                                onTranslateSentence = { sentence ->
                                                    viewModel.openTapToTranslate(
                                                        query = sentence,
                                                        contextSentence = sentence,
                                                        isFullSentence = true,
                                                        bookId = screen.bookId,
                                                        bookTitle = book.title,
                                                        unitNumber = screen.unitNumber
                                                    )
                                                }
                                            )
                                        }

                                        is AppScreen.Quiz -> {
                                            activeQuiz?.let { quizState ->
                                                QuizScreen(
                                                    state = quizState,
                                                    profile = profile,
                                                    isUnlimitedHearts = isUnlimitedHearts,
                                                    nextRegenInMillis = heartRegenState.nextRegenInMillis,
                                                    soundEffectsEnabled = soundEffectsEnabled,
                                                    onToggleSoundEffects = { viewModel.toggleSoundEffects() },
                                                    onOpenSoundSettings = { viewModel.setShowSoundSettingsSheet(true) },
                                                    onBack = { viewModel.navigateBack() },
                                                    onOpenHeartDialog = { viewModel.setShowHeartDialog(true) },
                                                    onOpenBackgroundSheet = { viewModel.setShowBackgroundSheet(true) },
                                                    onSelectAnswer = { viewModel.selectAnswer(it) },
                                                    onToggleHint = { viewModel.toggleHint() },
                                                    onActivateBooster = { viewModel.activateQuizBooster(it) },
                                                    onRefillHeartsInQuiz = {
                                                        viewModel.purchaseShopItem(ShopItemId.REFILL_HEARTS, resumeQuizIfPaused = true)
                                                    },
                                                    onBuyUnlimitedInQuiz = {
                                                        viewModel.purchaseShopItem(ShopItemId.UNLIMITED_HEARTS, resumeQuizIfPaused = true)
                                                    },
                                                    onPracticeVocabFromQuiz = {
                                                        viewModel.startHeartRecoveryQuiz(fromPausedUnitQuiz = true)
                                                    },
                                                    onCheckAnswer = { viewModel.checkCurrentAnswer() },
                                                    onNextOrFinish = { viewModel.nextOrFinishQuiz() },
                                                    onPrevious = { viewModel.previousQuestion() },
                                                    onWordTap = { word, sentence ->
                                                        viewModel.openTapToTranslate(
                                                            query = word,
                                                            contextSentence = sentence,
                                                            isFullSentence = false,
                                                            bookId = quizState.bookId,
                                                            bookTitle = quizState.bookTitle,
                                                            unitNumber = quizState.unitNumber
                                                        )
                                                    },
                                                    onTranslateSentence = { sentence ->
                                                        viewModel.openTapToTranslate(
                                                            query = sentence,
                                                            contextSentence = sentence,
                                                            isFullSentence = true,
                                                            bookId = quizState.bookId,
                                                            bookTitle = quizState.bookTitle,
                                                            unitNumber = quizState.unitNumber
                                                        )
                                                    },
                                                    onTranslationDisabledTap = {
                                                        viewModel.notifyTapToTranslateDisabled()
                                                    }
                                                )
                                            }
                                        }

                                        is AppScreen.HeartRecoveryQuiz -> {
                                            heartRecoveryState?.let { recState ->
                                                HeartRecoveryQuizScreen(
                                                    state = recState,
                                                    currentHearts = profile.hearts,
                                                    onOpenSoundSettings = { viewModel.setShowSoundSettingsSheet(true) },
                                                    onSelectOption = { viewModel.selectHeartRecoveryOption(it) },
                                                    onNextQuestion = { viewModel.nextHeartRecoveryQuestion() },
                                                    onContinueAfterAward = { viewModel.continueHeartRecoveryAfterAward() },
                                                    onResumeUnitQuiz = { viewModel.resumeUnitQuizFromRecovery() },
                                                    onExit = { viewModel.exitHeartRecoveryQuiz() }
                                                )
                                            }
                                        }

                                        is AppScreen.Result -> QuizResultScreen(
                                            attempt = screen.attempt,
                                            rewardSummary = lastRewardSummary,
                                            onBack = { viewModel.navigateBack() },
                                            onRetryUnit = if (screen.attempt.unitNumber > 0) {
                                                { viewModel.retryUnitQuiz(screen.attempt.bookId, screen.attempt.unitNumber) }
                                            } else {
                                                { viewModel.startVocabularyBankQuiz() }
                                            },
                                            onWordTap = { word, sentence ->
                                                viewModel.openTapToTranslate(
                                                    query = word,
                                                    contextSentence = sentence,
                                                    isFullSentence = false,
                                                    bookId = screen.attempt.bookId,
                                                    bookTitle = screen.attempt.bookTitle,
                                                    unitNumber = screen.attempt.unitNumber
                                                )
                                            },
                                            onTranslateSentence = { sentence ->
                                                viewModel.openTapToTranslate(
                                                    query = sentence,
                                                    contextSentence = sentence,
                                                    isFullSentence = true,
                                                    bookId = screen.attempt.bookId,
                                                    bookTitle = screen.attempt.bookTitle,
                                                    unitNumber = screen.attempt.unitNumber
                                                )
                                            },
                                            onShowMessage = { viewModel.showMessage(it) }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Global Tap-to-Translate Bottom Sheet
        translationSheet?.let { sheet ->
            TranslationPopoverSheet(
                sheet = sheet,
                onDismiss = { viewModel.dismissTranslationSheet() },
                onRequestAi = { viewModel.requestAiTranslation() },
                onSaveToVocab = { viewModel.saveCurrentTranslationToVocab() }
            )
        }

            // Global Sound & Animation Settings Sheet
            if (showSoundSettingsSheet) {
                SoundAnimationSettingsSheet(
                    settings = soundAnimationSettings,
                    onToggleUiClick = { viewModel.setUiClickSoundEnabled(it) },
                    onToggleQuizReward = { viewModel.setQuizRewardSoundEnabled(it) },
                    onToggleVisualAnimations = { viewModel.setVisualAnimationsEnabled(it) },
                    onToggleHaptics = { viewModel.setHapticFeedbackEnabled(it) },
                    onDismiss = { viewModel.setShowSoundSettingsSheet(false) }
                )
            }

            // Global Background & Theme Sheet
            if (showBackgroundSheet) {
                BackgroundPickerSheet(
                    settings = appearance,
                    onDismiss = { viewModel.setShowBackgroundSheet(false) },
                    onThemeModeChange = { viewModel.setThemeMode(it) },
                    onPresetSelected = { viewModel.setBackgroundPreset(it) },
                    onCustomPhotoPicked = { uri -> viewModel.setCustomBackgroundFromPicker(uri) },
                    onScrimChange = { viewModel.setScrimOpacity(it) }
                )
            }

            // Guest-to-Cloud migration dialog when linking Google account
            if (showMigrateDialog) {
                AlertDialog(
                    onDismissRequest = { viewModel.dismissMigrateDialog() },
                    title = { Text("Pindahkan Progres Mode Tamu?") },
                    text = {
                        Text("Kami menemukan riwayat belajar atau Vocabulary Bank lokal di perangkat ini. Ingin menyinkronkannya ke akun Google Anda?")
                    },
                    confirmButton = {
                        Button(onClick = {
                            feedback.click()
                            viewModel.migrateGuestDataToCloud()
                        }) {
                            Text("Ya, Sinkronkan")
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = {
                            feedback.click()
                            viewModel.dismissMigrateDialog()
                        }) {
                            Text("Nanti Saja")
                        }
                    }
                )
            }
            // Heart Detail Dialog (with live 30-min regen countdown)
            if (showHeartDialog) {
                HeartDetailDialog(
                    profile = profile,
                    isUnlimited = isUnlimitedHearts,
                    unlimitedRemainingMillis = unlimitedRemainingMillis,
                    nextRegenInMillis = heartRegenState.nextRegenInMillis,
                    onDismiss = { viewModel.setShowHeartDialog(false) },
                    onStartVocabPractice = {
                        if (!isUnlimitedHearts && profile.hearts < com.example.domain.model.GamificationConstants.MAX_HEARTS) {
                            val isPausedUnit = activeQuiz?.mode == com.example.domain.model.QuizMode.UNIT_QUIZ && currentScreen is AppScreen.Quiz
                            viewModel.startHeartRecoveryQuiz(fromPausedUnitQuiz = isPausedUnit)
                        } else {
                            viewModel.startVocabularyBankQuiz()
                        }
                    },
                    onRefillWithCoins = { viewModel.purchaseShopItem(ShopItemId.REFILL_HEARTS) },
                    onOpenShop = { viewModel.selectTab(AppTab.SHOP) }
                )
            }

            // Streak Celebration Dialog
            streakCelebration?.let { celebration ->
                StreakCelebrationDialog(
                    data = celebration,
                    onDismiss = { viewModel.dismissStreakCelebration() }
                )
            }

            if (showSplash) {
                AnimatedSplashScreen(
                    isAuthReady = isAuthReady,
                    isDarkTheme = isDarkTheme,
                    onExitComplete = { showSplash = false }
                )
            }
            }
        }
    }
}

private fun tabIcon(tab: AppTab, selected: Boolean) = when (tab) {
    AppTab.MATERI -> if (selected) Icons.Rounded.MenuBook else Icons.Outlined.MenuBook
    AppTab.KUIS -> if (selected) Icons.Rounded.Quiz else Icons.Outlined.Quiz
    AppTab.VOCAB -> if (selected) Icons.Rounded.Bookmarks else Icons.Outlined.Bookmarks
    AppTab.SHOP -> if (selected) Icons.Rounded.Storefront else Icons.Outlined.Storefront
    AppTab.PROGRESS -> if (selected) Icons.Rounded.BarChart else Icons.Outlined.BarChart
    AppTab.PROFILE -> if (selected) Icons.Rounded.Person else Icons.Outlined.Person
}
