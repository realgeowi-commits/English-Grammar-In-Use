package com.example.data.remote

import android.content.Context
import com.example.R
import com.example.data.firebase.OperationType
import com.example.data.firebase.handleFirestoreError
import com.example.domain.model.AnswerRecord
import com.example.domain.model.AppearanceSettings
import com.example.domain.model.AvatarPreset
import com.example.domain.model.BackgroundPreset
import com.example.domain.model.DailyRewardPackageId
import com.example.domain.model.GamificationEngine
import com.example.domain.model.QuizAttempt
import com.example.domain.model.QuizMode
import com.example.domain.model.ReminderSettings
import com.example.domain.model.SoundAnimationSettings
import com.example.domain.model.ThemeMode
import com.example.domain.model.UnitProgress
import com.example.domain.model.UserProfileData
import com.example.domain.model.VocabSource
import com.example.domain.model.VocabularyItem
import com.google.firebase.Firebase
import com.google.firebase.Timestamp
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class FirestoreRepository(private val db: FirebaseFirestore) {

    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private val auth = Firebase.auth

    private fun requireUserId(): String =
        auth.currentUser?.uid?.takeIf { it.isNotBlank() }
            ?: throw IllegalStateException("Pengguna belum masuk dengan Google.")

    private fun DocumentSnapshot.longField(key: String, default: Long = 0L): Long =
        (get(key) as? Number)?.toLong() ?: default

    private fun DocumentSnapshot.intField(key: String, default: Int = 0): Int =
        (get(key) as? Number)?.toInt() ?: default

    private fun DocumentSnapshot.doubleField(key: String, default: Double = 0.0): Double =
        (get(key) as? Number)?.toDouble() ?: default

    private fun DocumentSnapshot.millisField(key: String): Long =
        getTimestamp(key, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)?.toDate()?.time
            ?: System.currentTimeMillis()

    // --- Profile ---

    suspend fun getOrCreateProfile(
        uid: String,
        fallbackDisplayName: String,
        fallbackEmail: String,
        fallbackPhotoUrl: String,
        appearance: AppearanceSettings,
        reminder: ReminderSettings,
        soundAnimation: SoundAnimationSettings = SoundAnimationSettings()
    ): Result<UserProfileData> {
        val docPath = "users/$uid"
        return try {
            val docRef = db.collection("users").document(uid)
            val snapshot = docRef.get().await()
            if (snapshot.exists()) {
                Result.success(snapshot.toUserProfile(uid))
            } else {
                val safeName = fallbackDisplayName.trim().ifBlank { "Pelajar English" }.take(80)
                val safeUsername = (fallbackEmail.substringBefore("@").ifBlank { safeName })
                    .lowercase()
                    .replace(Regex("[^a-z0-9_]+"), "_")
                    .trim('_')
                    .ifBlank { "pelajar" }
                    .take(40)
                val payload = mutableMapOf<String, Any>(
                    "userId" to uid,
                    "displayName" to safeName,
                    "username" to safeUsername,
                    "avatarPresetId" to AvatarPreset.OWL.id,
                    "streakDays" to 0L,
                    "lastStudyDate" to "",
                    "hearts" to 5L,
                    "lastHeartRegenMillis" to 0L,
                    "unlimitedHeartsUntilMillis" to 0L,
                    "coins" to 120L,
                    "gems" to 15L,
                    "streakFreezeCount" to 0L,
                    "doubleCoinsCount" to 1L,
                    "fiftyFiftyCount" to 1L,
                    "secondChanceCount" to 1L,
                    "grammarHintCount" to 1L,
                    "activeStudyDates" to emptyList<String>(),
                    "frozenDates" to emptyList<String>(),
                    "lastDailyBonusDate" to "",
                    "dailyClaimDates" to emptyMap<String, String>(),
                    "themeMode" to appearance.themeMode.name,
                    "backgroundPreset" to appearance.backgroundPreset.id,
                    "scrimOpacity" to appearance.scrimOpacity.toDouble(),
                    "reminderEnabled" to reminder.enabled,
                    "reminderHour" to reminder.hour.toLong(),
                    "reminderMinute" to reminder.minute.toLong(),
                    "streakSaverEnabled" to reminder.streakSaverEnabled,
                    "streakSaverHour" to reminder.streakSaverHour.toLong(),
                    "streakSaverMinute" to reminder.streakSaverMinute.toLong(),
                    "uiClickSoundEnabled" to soundAnimation.uiClickSoundEnabled,
                    "quizRewardSoundEnabled" to soundAnimation.quizRewardSoundEnabled,
                    "visualAnimationsEnabled" to soundAnimation.visualAnimationsEnabled,
                    "hapticFeedbackEnabled" to soundAnimation.hapticFeedbackEnabled,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                if (fallbackEmail.isNotBlank()) {
                    payload["email"] = fallbackEmail.take(120)
                }
                if (fallbackPhotoUrl.isNotBlank()) {
                    payload["photoUrl"] = fallbackPhotoUrl.take(500)
                }
                docRef.set(payload).await()
                Result.success(
                    UserProfileData(
                        uid = uid,
                        isGuest = false,
                        displayName = safeName,
                        username = safeUsername,
                        email = fallbackEmail.take(120),
                        avatarPresetId = AvatarPreset.OWL.id,
                        photoUriOrUrl = fallbackPhotoUrl.take(500),
                        lastSyncedMillis = System.currentTimeMillis()
                    )
                )
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    private fun DocumentSnapshot.stringListField(key: String): List<String> =
        (get(key) as? List<*>)?.filterIsInstance<String>()?.distinct().orEmpty()

    private fun DocumentSnapshot.dailyClaimDatesField(): Map<String, String> {
        val raw = get("dailyClaimDates") as? Map<*, *>
        val extracted = buildMap {
            raw?.forEach { (k, v) ->
                val ks = k as? String
                val vs = v as? String
                if (!ks.isNullOrBlank() && !vs.isNullOrBlank()) {
                    put(ks, vs)
                }
            }
        }
        return GamificationEngine.mergeDailyClaimDates(
            first = extracted,
            second = emptyMap(),
            legacyDailyBonusDate = getString("lastDailyBonusDate").orEmpty()
        )
    }

    private fun DocumentSnapshot.toUserProfile(uid: String): UserProfileData {
        val mergedClaims = dailyClaimDatesField()
        val legacyDailyBonus = getString("lastDailyBonusDate").orEmpty()
        return UserProfileData(
            uid = uid,
            isGuest = false,
            displayName = getString("displayName") ?: "Pelajar English",
            username = getString("username") ?: "pelajar",
            email = getString("email").orEmpty(),
            avatarPresetId = getString("avatarPresetId") ?: AvatarPreset.OWL.id,
            photoUriOrUrl = getString("photoUrl").orEmpty(),
            streakDays = intField("streakDays"),
            lastStudyDate = getString("lastStudyDate").orEmpty(),
            lastSyncedMillis = millisField("updatedAt"),
            hearts = intField("hearts", 5).coerceIn(0, 5),
            lastHeartRegenMillis = longField("lastHeartRegenMillis", 0L).coerceAtLeast(0L),
            unlimitedHeartsUntilMillis = longField("unlimitedHeartsUntilMillis", 0L).coerceAtLeast(0L),
            coins = intField("coins", 120).coerceAtLeast(0),
            gems = intField("gems", 15).coerceAtLeast(0),
            streakFreezeCount = intField("streakFreezeCount", 0).coerceIn(0, 2),
            doubleCoinsCount = intField("doubleCoinsCount", 1).coerceAtLeast(0),
            fiftyFiftyCount = intField("fiftyFiftyCount", 1).coerceAtLeast(0),
            secondChanceCount = intField("secondChanceCount", 1).coerceAtLeast(0),
            grammarHintCount = intField("grammarHintCount", 1).coerceAtLeast(0),
            activeStudyDates = stringListField("activeStudyDates"),
            frozenDates = stringListField("frozenDates"),
            lastDailyBonusDate = mergedClaims[DailyRewardPackageId.DAILY_BONUS.id] ?: legacyDailyBonus,
            dailyClaimDates = mergedClaims
        )
    }

    fun observeUserDailyClaimDates(uid: String): Flow<Map<String, String>> = flow {
        require(uid.isNotBlank()) { "UID tidak boleh kosong" }
        val path = "users/$uid"
        emitAll(
            db.collection("users").document(uid)
                .snapshots()
                .map { snapshot ->
                    if (snapshot.exists()) snapshot.dailyClaimDatesField() else emptyMap()
                }
                .catch { error ->
                    logIfActiveUser(uid, error, OperationType.GET, path)
                    throw error
                }
        )
    }

    suspend fun updateGamificationState(profile: UserProfileData): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val uid = requireUserId()
            docPath = "users/$uid"
            val safeClaimDates = GamificationEngine.mergeDailyClaimDates(
                first = profile.dailyClaimDates,
                second = emptyMap(),
                legacyDailyBonusDate = profile.lastDailyBonusDate
            )
            val dailyBonusDate = safeClaimDates[DailyRewardPackageId.DAILY_BONUS.id]
                ?: profile.lastDailyBonusDate.take(20)
            val updates = mapOf<String, Any>(
                "streakDays" to profile.streakDays.coerceIn(0, 10000).toLong(),
                "lastStudyDate" to profile.lastStudyDate.take(20),
                "hearts" to profile.hearts.coerceIn(0, 5).toLong(),
                "lastHeartRegenMillis" to profile.lastHeartRegenMillis.coerceAtLeast(0L),
                "unlimitedHeartsUntilMillis" to profile.unlimitedHeartsUntilMillis.coerceAtLeast(0L),
                "coins" to profile.coins.coerceIn(0, 10000000).toLong(),
                "gems" to profile.gems.coerceIn(0, 1000000).toLong(),
                "streakFreezeCount" to profile.streakFreezeCount.coerceIn(0, 2).toLong(),
                "doubleCoinsCount" to profile.doubleCoinsCount.coerceIn(0, 999).toLong(),
                "fiftyFiftyCount" to profile.fiftyFiftyCount.coerceIn(0, 999).toLong(),
                "secondChanceCount" to profile.secondChanceCount.coerceIn(0, 999).toLong(),
                "grammarHintCount" to profile.grammarHintCount.coerceIn(0, 999).toLong(),
                "activeStudyDates" to profile.activeStudyDates.distinct().takeLast(60),
                "frozenDates" to profile.frozenDates.distinct().takeLast(30),
                "lastDailyBonusDate" to dailyBonusDate.take(20),
                "dailyClaimDates" to safeClaimDates,
                "updatedAt" to FieldValue.serverTimestamp()
            )
            db.collection("users").document(uid).update(updates).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun updateProfile(
        displayName: String,
        username: String,
        avatarPresetId: String,
        photoUrl: String?,
        streakDays: Int? = null,
        lastStudyDate: String? = null
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val uid = requireUserId()
            docPath = "users/$uid"
            val updates = mutableMapOf<String, Any>(
                "displayName" to displayName.trim().ifBlank { "Pelajar" }.take(80),
                "username" to username.trim().ifBlank { "pelajar" }.take(40),
                "avatarPresetId" to avatarPresetId.ifBlank { AvatarPreset.OWL.id }.take(40),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (photoUrl != null && !photoUrl.startsWith("/") && photoUrl.length <= 500) {
                updates["photoUrl"] = photoUrl
            }
            if (streakDays != null) updates["streakDays"] = streakDays.coerceIn(0, 10000).toLong()
            if (lastStudyDate != null) updates["lastStudyDate"] = lastStudyDate.take(20)
            db.collection("users").document(uid).update(updates).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun updatePreferences(
        appearance: AppearanceSettings,
        reminder: ReminderSettings,
        soundAnimation: SoundAnimationSettings? = null
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val uid = requireUserId()
            docPath = "users/$uid"
            val updates = mutableMapOf<String, Any>(
                "themeMode" to appearance.themeMode.name,
                "backgroundPreset" to appearance.backgroundPreset.id.take(40),
                "scrimOpacity" to appearance.scrimOpacity.toDouble().coerceIn(0.0, 1.0),
                "reminderEnabled" to reminder.enabled,
                "reminderHour" to reminder.hour.coerceIn(0, 23).toLong(),
                "reminderMinute" to reminder.minute.coerceIn(0, 59).toLong(),
                "streakSaverEnabled" to reminder.streakSaverEnabled,
                "streakSaverHour" to reminder.streakSaverHour.coerceIn(0, 23).toLong(),
                "streakSaverMinute" to reminder.streakSaverMinute.coerceIn(0, 59).toLong(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (soundAnimation != null) {
                updates["uiClickSoundEnabled"] = soundAnimation.uiClickSoundEnabled
                updates["quizRewardSoundEnabled"] = soundAnimation.quizRewardSoundEnabled
                updates["visualAnimationsEnabled"] = soundAnimation.visualAnimationsEnabled
                updates["hapticFeedbackEnabled"] = soundAnimation.hapticFeedbackEnabled
            }
            db.collection("users").document(uid).update(updates).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun updateSoundAnimationSettings(settings: SoundAnimationSettings): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val uid = requireUserId()
            docPath = "users/$uid"
            val updates = mapOf<String, Any>(
                "uiClickSoundEnabled" to settings.uiClickSoundEnabled,
                "quizRewardSoundEnabled" to settings.quizRewardSoundEnabled,
                "visualAnimationsEnabled" to settings.visualAnimationsEnabled,
                "hapticFeedbackEnabled" to settings.hapticFeedbackEnabled,
                "updatedAt" to FieldValue.serverTimestamp()
            )
            db.collection("users").document(uid).update(updates).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun readRemoteSettings(uid: String): Result<Triple<AppearanceSettings, ReminderSettings, SoundAnimationSettings>> {
        val docPath = "users/$uid"
        return try {
            val doc = db.collection("users").document(uid).get().await()
            val appearance = AppearanceSettings(
                themeMode = ThemeMode.fromRaw(doc.getString("themeMode")),
                backgroundPreset = BackgroundPreset.fromId(doc.getString("backgroundPreset")),
                scrimOpacity = doc.doubleField("scrimOpacity", 0.72).toFloat().coerceIn(0.25f, 0.95f)
            )
            val reminder = ReminderSettings(
                enabled = doc.getBoolean("reminderEnabled") ?: false,
                hour = doc.intField("reminderHour", 19).coerceIn(0, 23),
                minute = doc.intField("reminderMinute", 30).coerceIn(0, 59),
                streakSaverEnabled = doc.getBoolean("streakSaverEnabled") ?: true,
                streakSaverHour = doc.intField("streakSaverHour", 20).coerceIn(0, 23),
                streakSaverMinute = doc.intField("streakSaverMinute", 30).coerceIn(0, 59)
            )
            val soundAnimation = SoundAnimationSettings(
                uiClickSoundEnabled = doc.getBoolean("uiClickSoundEnabled") ?: true,
                quizRewardSoundEnabled = doc.getBoolean("quizRewardSoundEnabled") ?: true,
                visualAnimationsEnabled = doc.getBoolean("visualAnimationsEnabled") ?: true,
                hapticFeedbackEnabled = doc.getBoolean("hapticFeedbackEnabled") ?: true
            )
            Result.success(Triple(appearance, reminder, soundAnimation))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.GET, docPath)
            Result.failure(e)
        }
    }

    // --- Unit Progress ---

    fun observeUnitProgress(uid: String): Flow<List<UnitProgress>> = flow {
        require(uid.isNotBlank()) { "UID tidak boleh kosong" }
        val path = "users/$uid/unitProgress"
        emitAll(
            db.collection("users").document(uid).collection("unitProgress")
                .snapshots()
                .map { snapshot ->
                    snapshot.documents.map { doc ->
                        UnitProgress(
                            bookId = doc.getString("bookId").orEmpty(),
                            unitNumber = doc.intField("unitNumber"),
                            bestScore = doc.intField("bestScore"),
                            lastScore = doc.intField("lastScore"),
                            attemptsCount = doc.intField("attemptsCount"),
                            totalQuestions = doc.intField("totalQuestions"),
                            mastered = doc.getBoolean("mastered") ?: false,
                            lastAttemptMillis = doc.millisField("lastAttemptAt")
                        )
                    }
                }
                .catch { error ->
                    logIfActiveUser(uid, error, OperationType.LIST, path)
                    throw error
                }
        )
    }

    suspend fun upsertUnitProgress(progress: UnitProgress): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/unitProgress/${progress.docId}"
        return try {
            val uid = requireUserId()
            val safeId = progress.docId.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(128)
            val docRef = db.collection("users").document(uid).collection("unitProgress").document(safeId)
            docPath = docRef.path
            val existing = docRef.get().await()
            if (existing.exists()) {
                val updates = mapOf<String, Any>(
                    "bestScore" to maxOf(existing.intField("bestScore"), progress.bestScore).coerceIn(0, 100).toLong(),
                    "lastScore" to progress.lastScore.coerceIn(0, 100).toLong(),
                    "attemptsCount" to maxOf(existing.intField("attemptsCount") + 1, progress.attemptsCount).toLong(),
                    "totalQuestions" to progress.totalQuestions.coerceIn(0, 500).toLong(),
                    "mastered" to (existing.getBoolean("mastered") == true || progress.mastered),
                    "lastAttemptAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.update(updates).await()
            } else {
                val payload = mapOf<String, Any>(
                    "bookId" to progress.bookId.take(50),
                    "unitNumber" to progress.unitNumber.coerceIn(1, 500).toLong(),
                    "bestScore" to progress.bestScore.coerceIn(0, 100).toLong(),
                    "lastScore" to progress.lastScore.coerceIn(0, 100).toLong(),
                    "attemptsCount" to progress.attemptsCount.coerceIn(0, 10000).toLong(),
                    "totalQuestions" to progress.totalQuestions.coerceIn(0, 500).toLong(),
                    "mastered" to progress.mastered,
                    "lastAttemptAt" to FieldValue.serverTimestamp(),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    // --- Quiz Attempts ---

    fun observeQuizAttempts(uid: String): Flow<List<QuizAttempt>> = flow {
        require(uid.isNotBlank()) { "UID tidak boleh kosong" }
        val path = "users/$uid/quizAttempts"
        emitAll(
            db.collection("users").document(uid).collection("quizAttempts")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { snapshot ->
                    snapshot.documents.map { doc ->
                        val rawAnswers = doc.get("answers") as? List<*> ?: emptyList<Any>()
                        val answers = rawAnswers.mapNotNull { entry ->
                            val map = entry as? Map<*, *> ?: return@mapNotNull null
                            AnswerRecord(
                                questionId = map["questionId"] as? String ?: "",
                                prompt = map["prompt"] as? String ?: "",
                                userAnswer = map["userAnswer"] as? String ?: "",
                                correctAnswer = map["correctAnswer"] as? String ?: "",
                                isCorrect = map["correct"] as? Boolean ?: false,
                                explanation = map["explanation"] as? String ?: "",
                                bookReference = map["bookReference"] as? String ?: "",
                                pageNumber = map["pageNumber"] as? String ?: ""
                            )
                        }
                        QuizAttempt(
                            id = doc.id,
                            bookId = doc.getString("bookId").orEmpty(),
                            bookTitle = doc.getString("bookTitle").orEmpty(),
                            unitNumber = doc.intField("unitNumber"),
                            unitTitle = doc.getString("unitTitle").orEmpty(),
                            mode = QuizMode.fromRaw(doc.getString("mode")),
                            scorePercent = doc.intField("scorePercent"),
                            correctCount = doc.intField("correctCount"),
                            totalQuestions = doc.intField("totalQuestions", 1),
                            durationSeconds = doc.intField("durationSeconds"),
                            answers = answers,
                            createdAtMillis = doc.millisField("createdAt")
                        )
                    }
                }
                .catch { error ->
                    logIfActiveUser(uid, error, OperationType.LIST, path)
                    throw error
                }
        )
    }

    suspend fun saveQuizAttempt(attempt: QuizAttempt): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/quizAttempts/${attempt.id}"
        return try {
            val uid = requireUserId()
            val safeId = attempt.id.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(128)
            val docRef = db.collection("users").document(uid).collection("quizAttempts").document(safeId)
            docPath = docRef.path
            val answersPayload = attempt.answers.take(100).map { rec ->
                mapOf(
                    "questionId" to rec.questionId.take(100),
                    "prompt" to rec.prompt.take(500),
                    "userAnswer" to rec.userAnswer.take(300),
                    "correctAnswer" to rec.correctAnswer.take(300),
                    "correct" to rec.isCorrect,
                    "explanation" to rec.explanation.take(700),
                    "bookReference" to rec.bookReference.take(120),
                    "pageNumber" to rec.pageNumber.take(40)
                )
            }
            val payload = mapOf<String, Any>(
                "bookId" to attempt.bookId.take(50),
                "bookTitle" to attempt.bookTitle.ifBlank { "English Grammar Learn" }.take(120),
                "unitNumber" to attempt.unitNumber.coerceIn(0, 500).toLong(),
                "unitTitle" to attempt.unitTitle.ifBlank { "Latihan" }.take(120),
                "mode" to attempt.mode.name,
                "scorePercent" to attempt.scorePercent.coerceIn(0, 100).toLong(),
                "correctCount" to attempt.correctCount.coerceIn(0, 500).toLong(),
                "totalQuestions" to attempt.totalQuestions.coerceIn(1, 500).toLong(),
                "durationSeconds" to attempt.durationSeconds.coerceIn(0, 86400).toLong(),
                "answers" to answersPayload,
                "createdAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    // --- Vocabulary Bank ---

    fun observeVocabulary(uid: String): Flow<List<VocabularyItem>> = flow {
        require(uid.isNotBlank()) { "UID tidak boleh kosong" }
        val path = "users/$uid/vocabulary"
        emitAll(
            db.collection("users").document(uid).collection("vocabulary")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { snapshot ->
                    snapshot.documents.map { doc ->
                        VocabularyItem(
                            id = doc.id,
                            wordOrPhrase = doc.getString("wordOrPhrase").orEmpty(),
                            translationId = doc.getString("translationId").orEmpty(),
                            contextSentence = doc.getString("contextSentence").orEmpty(),
                            grammarNote = doc.getString("grammarNote").orEmpty(),
                            partOfSpeech = doc.getString("partOfSpeech").orEmpty(),
                            bookId = doc.getString("bookId").orEmpty(),
                            bookTitle = doc.getString("bookTitle").orEmpty(),
                            unitNumber = doc.intField("unitNumber"),
                            source = VocabSource.fromRaw(doc.getString("source")),
                            mastered = doc.getBoolean("mastered") ?: false,
                            correctStreak = doc.intField("correctStreak"),
                            createdAtMillis = doc.millisField("createdAt")
                        )
                    }
                }
                .catch { error ->
                    logIfActiveUser(uid, error, OperationType.LIST, path)
                    throw error
                }
        )
    }

    suspend fun saveVocabulary(item: VocabularyItem): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/vocabulary/${item.id}"
        return try {
            val uid = requireUserId()
            val safeId = item.id.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(128)
            val docRef = db.collection("users").document(uid).collection("vocabulary").document(safeId)
            docPath = docRef.path
            val payload = mutableMapOf<String, Any>(
                "wordOrPhrase" to item.wordOrPhrase.trim().ifBlank { "word" }.take(200),
                "translationId" to item.translationId.trim().ifBlank { "-" }.take(400),
                "contextSentence" to item.contextSentence.trim().take(600),
                "bookId" to item.bookId.ifBlank { "general" }.take(50),
                "bookTitle" to item.bookTitle.ifBlank { "Vocabulary Bank" }.take(120),
                "unitNumber" to item.unitNumber.coerceIn(0, 500).toLong(),
                "source" to item.source.name,
                "mastered" to item.mastered,
                "correctStreak" to item.correctStreak.coerceIn(0, 1000).toLong(),
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (item.grammarNote.isNotBlank()) payload["grammarNote"] = item.grammarNote.take(600)
            if (item.partOfSpeech.isNotBlank()) payload["partOfSpeech"] = item.partOfSpeech.take(40)
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun updateVocabularyMastery(id: String, mastered: Boolean, streak: Int): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/vocabulary/$id"
        return try {
            val uid = requireUserId()
            val safeId = id.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(128)
            val docRef = db.collection("users").document(uid).collection("vocabulary").document(safeId)
            docPath = docRef.path
            docRef.update(
                mapOf(
                    "mastered" to mastered,
                    "correctStreak" to streak.coerceIn(0, 1000).toLong(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteVocabulary(id: String): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/vocabulary/$id"
        return try {
            val uid = requireUserId()
            val safeId = id.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(128)
            val docRef = db.collection("users").document(uid).collection("vocabulary").document(safeId)
            docPath = docRef.path
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    private fun logIfActiveUser(uid: String, error: Throwable, op: OperationType, path: String) {
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) return
        val exceptionToLog = firestoreError ?: (error as? Exception)
        if (exceptionToLog != null && auth.currentUser?.uid == uid) {
            handleFirestoreError(exceptionToLog, op, path)
        }
    }
}
