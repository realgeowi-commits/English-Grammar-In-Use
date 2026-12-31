package com.example.data.repository

import com.example.data.local.AppDatabase
import com.example.data.local.PreferencesManager
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.UnitProgressEntity
import com.example.data.local.VocabularyEntity
import com.example.data.remote.FirestoreRepository
import com.example.domain.model.AnswerRecord
import com.example.domain.model.AppearanceSettings
import com.example.domain.model.DailyRewardPackageId
import com.example.domain.model.GamificationEngine
import com.example.domain.model.QuizAttempt
import com.example.domain.model.QuizMode
import com.example.domain.model.ReminderSettings
import com.example.domain.model.SoundAnimationSettings
import com.example.domain.model.UnitProgress
import com.example.domain.model.UserProfileData
import com.example.domain.model.VocabSource
import com.example.domain.model.VocabularyItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class LearningRepository(
    private val db: AppDatabase,
    val prefs: PreferencesManager,
    val firestore: FirestoreRepository
) {
    private val progressDao = db.unitProgressDao()
    private val attemptDao = db.quizAttemptDao()
    private val vocabDao = db.vocabularyDao()
    val cachedQuizQuestionDao = db.cachedQuizQuestionDao()

    val localUnitProgress: Flow<List<UnitProgress>> = progressDao.observeAll().map { list ->
        list.map { it.toDomain() }
    }

    val localQuizAttempts: Flow<List<QuizAttempt>> = attemptDao.observeAll().map { list ->
        list.map { it.toDomain() }
    }

    val localVocabulary: Flow<List<VocabularyItem>> = vocabDao.observeAll().map { list ->
        list.map { it.toDomain() }
    }

    suspend fun hasLocalGuestData(): Boolean =
        progressDao.getAllSnapshot().isNotEmpty() ||
            attemptDao.getAllSnapshot().isNotEmpty() ||
            vocabDao.getAllSnapshot().isNotEmpty()

    suspend fun saveQuizResult(
        uid: String?,
        attempt: QuizAttempt,
        currentProgress: UnitProgress?,
        currentStreakDays: Int,
        lastStudyDate: String
    ): Result<Pair<Int, String>> {
        val nowMillis = attempt.createdAtMillis
        // 1. Always persist locally for instant offline UX & Guest mode
        attemptDao.upsert(attempt.toEntity())

        var updatedProgress: UnitProgress? = null
        if (attempt.mode == QuizMode.UNIT_QUIZ && attempt.unitNumber > 0) {
            val bestScore = maxOf(currentProgress?.bestScore ?: 0, attempt.scorePercent)
            val newAttempts = (currentProgress?.attemptsCount ?: 0) + 1
            val mastered = bestScore >= 80
            updatedProgress = UnitProgress(
                bookId = attempt.bookId,
                unitNumber = attempt.unitNumber,
                bestScore = bestScore,
                lastScore = attempt.scorePercent,
                attemptsCount = newAttempts,
                totalQuestions = attempt.totalQuestions,
                mastered = mastered,
                lastAttemptMillis = nowMillis
            )
            progressDao.upsert(updatedProgress.toEntity())
        }

        // 2. Compute daily streak
        val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val today = fmt.format(Date(nowMillis))
        val yesterdayCal = Calendar.getInstance().apply {
            timeInMillis = nowMillis
            add(Calendar.DAY_OF_YEAR, -1)
        }
        val yesterday = fmt.format(yesterdayCal.time)
        val newStreak = when (lastStudyDate) {
            today -> maxOf(currentStreakDays, 1)
            yesterday -> currentStreakDays + 1
            else -> 1
        }
        prefs.updateStreak(newStreak, today)

        // 3. Mirror to Cloud Firestore when signed in
        if (!uid.isNullOrBlank()) {
            val attemptRes = firestore.saveQuizAttempt(attempt)
            if (attemptRes.isFailure) return Result.failure(attemptRes.exceptionOrNull()!!)
            if (updatedProgress != null) {
                val progRes = firestore.upsertUnitProgress(updatedProgress)
                if (progRes.isFailure) return Result.failure(progRes.exceptionOrNull()!!)
            }
            prefs.updateLastSynced(System.currentTimeMillis())
        }

        return Result.success(newStreak to today)
    }

    suspend fun saveVocabularyItem(uid: String?, item: VocabularyItem): Result<Unit> {
        vocabDao.upsert(item.toEntity())
        if (!uid.isNullOrBlank()) {
            val res = firestore.saveVocabulary(item)
            if (res.isSuccess) prefs.updateLastSynced(System.currentTimeMillis())
            return res
        }
        return Result.success(Unit)
    }

    suspend fun toggleVocabularyMastered(uid: String?, item: VocabularyItem): Result<Unit> {
        val newMastered = !item.mastered
        val newStreak = if (newMastered) maxOf(item.correctStreak, 3) else item.correctStreak
        vocabDao.updateStreak(item.id, newStreak, newMastered)
        if (!uid.isNullOrBlank()) {
            val res = firestore.updateVocabularyMastery(item.id, newMastered, newStreak)
            if (res.isSuccess) prefs.updateLastSynced(System.currentTimeMillis())
            return res
        }
        return Result.success(Unit)
    }

    suspend fun recordVocabQuizResult(uid: String?, item: VocabularyItem, isCorrect: Boolean): Result<Unit> {
        val newStreak = if (isCorrect) item.correctStreak + 1 else 0
        val newMastered = item.mastered || newStreak >= 3
        vocabDao.updateStreak(item.id, newStreak, newMastered)
        if (!uid.isNullOrBlank()) {
            return firestore.updateVocabularyMastery(item.id, newMastered, newStreak)
        }
        return Result.success(Unit)
    }

    suspend fun deleteVocabularyItem(uid: String?, id: String): Result<Unit> {
        vocabDao.deleteById(id)
        if (!uid.isNullOrBlank()) {
            val res = firestore.deleteVocabulary(id)
            if (res.isSuccess) prefs.updateLastSynced(System.currentTimeMillis())
            return res
        }
        return Result.success(Unit)
    }

    suspend fun cacheRemoteData(
        progress: List<UnitProgress>,
        attempts: List<QuizAttempt>,
        vocab: List<VocabularyItem>
    ) {
        progressDao.upsertAll(progress.map { it.toEntity() })
        attemptDao.upsertAll(attempts.map { it.toEntity() })
        vocabDao.upsertAll(vocab.map { it.toEntity() })
    }

    suspend fun saveGamificationState(uid: String?, profile: UserProfileData): Result<Unit> {
        if (uid.isNullOrBlank()) {
            prefs.saveGamificationState(profile)
            return Result.success(Unit)
        }
        prefs.saveAccountDailyClaimDates(uid, profile.dailyClaimDates)
        val res = firestore.updateGamificationState(profile)
        if (res.isSuccess) prefs.updateLastSynced(System.currentTimeMillis())
        return res
    }

    suspend fun migrateLocalGuestDataToCloud(
        uid: String,
        appearance: AppearanceSettings,
        reminder: ReminderSettings,
        localProfile: UserProfileData? = null,
        soundAnimation: SoundAnimationSettings? = null
    ): Result<Int> {
        var uploaded = 0
        val localProg = progressDao.getAllSnapshot().map { it.toDomain() }
        val localAttempts = attemptDao.getAllSnapshot().map { it.toDomain() }
        val localVocab = vocabDao.getAllSnapshot().map { it.toDomain() }

        for (p in localProg) {
            firestore.upsertUnitProgress(p).onFailure { return Result.failure(it) }
            uploaded++
        }
        for (a in localAttempts) {
            firestore.saveQuizAttempt(a).onFailure { return Result.failure(it) }
            uploaded++
        }
        for (v in localVocab) {
            firestore.saveVocabulary(v).onFailure { return Result.failure(it) }
            uploaded++
        }
        if (localProfile != null) {
            val mergedClaims = GamificationEngine.mergeDailyClaimDates(
                first = prefs.getGuestDailyClaimDates(),
                second = GamificationEngine.mergeDailyClaimDates(
                    first = prefs.getAccountDailyClaimDates(uid),
                    second = localProfile.dailyClaimDates,
                    legacyDailyBonusDate = localProfile.lastDailyBonusDate
                )
            )
            val syncedProfile = localProfile.copy(
                dailyClaimDates = mergedClaims,
                lastDailyBonusDate = mergedClaims[DailyRewardPackageId.DAILY_BONUS.id]
                    ?: localProfile.lastDailyBonusDate
            )
            prefs.saveAccountDailyClaimDates(uid, mergedClaims)
            firestore.updateGamificationState(syncedProfile)
        }
        firestore.updatePreferences(appearance, reminder, soundAnimation)
        prefs.updateLastSynced(System.currentTimeMillis())
        return Result.success(uploaded)
    }

    // --- Mappers ---

    private fun UnitProgressEntity.toDomain() = UnitProgress(
        bookId = bookId,
        unitNumber = unitNumber,
        bestScore = bestScore,
        lastScore = lastScore,
        attemptsCount = attemptsCount,
        totalQuestions = totalQuestions,
        mastered = mastered,
        lastAttemptMillis = lastAttemptMillis
    )

    private fun UnitProgress.toEntity() = UnitProgressEntity(
        docId = docId,
        bookId = bookId,
        unitNumber = unitNumber,
        bestScore = bestScore,
        lastScore = lastScore,
        attemptsCount = attemptsCount,
        totalQuestions = totalQuestions,
        mastered = mastered,
        lastAttemptMillis = lastAttemptMillis
    )

    private fun QuizAttemptEntity.toDomain() = QuizAttempt(
        id = id,
        bookId = bookId,
        bookTitle = bookTitle,
        unitNumber = unitNumber,
        unitTitle = unitTitle,
        mode = QuizMode.fromRaw(mode),
        scorePercent = scorePercent,
        correctCount = correctCount,
        totalQuestions = totalQuestions,
        durationSeconds = durationSeconds,
        answers = decodeAnswers(answersJson),
        createdAtMillis = createdAtMillis
    )

    private fun QuizAttempt.toEntity() = QuizAttemptEntity(
        id = id,
        bookId = bookId,
        bookTitle = bookTitle,
        unitNumber = unitNumber,
        unitTitle = unitTitle,
        mode = mode.name,
        scorePercent = scorePercent,
        correctCount = correctCount,
        totalQuestions = totalQuestions,
        durationSeconds = durationSeconds,
        answersJson = encodeAnswers(answers),
        createdAtMillis = createdAtMillis
    )

    private fun VocabularyEntity.toDomain() = VocabularyItem(
        id = id,
        wordOrPhrase = wordOrPhrase,
        translationId = translationId,
        contextSentence = contextSentence,
        grammarNote = grammarNote,
        partOfSpeech = partOfSpeech,
        bookId = bookId,
        bookTitle = bookTitle,
        unitNumber = unitNumber,
        source = VocabSource.fromRaw(source),
        mastered = mastered,
        correctStreak = correctStreak,
        createdAtMillis = createdAtMillis
    )

    private fun VocabularyItem.toEntity() = VocabularyEntity(
        id = id,
        wordOrPhrase = wordOrPhrase,
        translationId = translationId,
        contextSentence = contextSentence,
        grammarNote = grammarNote,
        partOfSpeech = partOfSpeech,
        bookId = bookId,
        bookTitle = bookTitle,
        unitNumber = unitNumber,
        source = source.name,
        mastered = mastered,
        correctStreak = correctStreak,
        createdAtMillis = createdAtMillis
    )

    private fun encodeAnswers(answers: List<AnswerRecord>): String {
        val arr = JSONArray()
        answers.forEach { a ->
            arr.put(JSONObject().apply {
                put("questionId", a.questionId)
                put("prompt", a.prompt)
                put("userAnswer", a.userAnswer)
                put("correctAnswer", a.correctAnswer)
                put("isCorrect", a.isCorrect)
                put("explanation", a.explanation)
                put("bookReference", a.bookReference)
                put("pageNumber", a.pageNumber)
                put("isTypoAccepted", a.isTypoAccepted)
            })
        }
        return arr.toString()
    }

    private fun decodeAnswers(json: String): List<AnswerRecord> = try {
        val arr = JSONArray(json)
        (0 until arr.length()).map { i ->
            val obj = arr.getJSONObject(i)
            AnswerRecord(
                questionId = obj.optString("questionId"),
                prompt = obj.optString("prompt"),
                userAnswer = obj.optString("userAnswer"),
                correctAnswer = obj.optString("correctAnswer"),
                isCorrect = obj.optBoolean("isCorrect"),
                explanation = obj.optString("explanation"),
                bookReference = obj.optString("bookReference"),
                pageNumber = obj.optString("pageNumber"),
                isTypoAccepted = obj.optBoolean("isTypoAccepted", false)
            )
        }
    } catch (_: Exception) {
        emptyList()
    }
}
