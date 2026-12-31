package com.example.data.repository

import android.util.Log
import com.example.data.ai.AiQuizQuestionGenerator
import com.example.data.local.CachedQuizQuestionDao
import com.example.data.local.CachedQuizQuestionEntity
import com.example.data.network.NetworkMonitor
import com.example.data.seed.SampleDataProvider
import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion
import com.example.domain.model.QuizQuestionMode
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import org.json.JSONArray
import kotlin.random.Random

private const val TAG = "HybridQuizManager"
private const val DEFAULT_PREFETCH_COUNT = 10
private const val MAX_ROOM_QUESTIONS_PER_UNIT = 120

enum class PrefetchStatus {
    IDLE,
    PREPARING,
    READY,
    OFFLINE
}

data class UnitPrefetchInfo(
    val unitKey: String = "",
    val mode: QuizQuestionMode = QuizQuestionMode.ALL,
    val status: PrefetchStatus = PrefetchStatus.IDLE,
    val readyAiCount: Int = 0,
    val extraOfflineCount: Int = 0
)

data class InstantQuizLoadResult(
    val questions: List<QuizQuestion>,
    val usedOnlineAi: Boolean,
    val readyAiUsedCount: Int,
    val missingAiTopUpCount: Int,
    val targetTotalCount: Int
)

/**
 * Coordinates proactive single-unit background pre-generation (Firebase AI Logic / Gemini),
 * permanent offline question caching in Room, and time-seeded shuffled offline fallback.
 */
class HybridQuizManager(
    private val cachedDao: CachedQuizQuestionDao,
    private val aiGenerator: AiQuizQuestionGenerator,
    private val networkMonitor: NetworkMonitor,
    private val scope: CoroutineScope
) {
    private val mutex = Mutex()

    // In-memory fresh pre-generated packet queue: max 1 active packet per unit key
    private val preGeneratedQueue = mutableMapOf<String, CachedPacket>()
    private val lastSessionIdsByUnit = mutableMapOf<String, Set<String>>()

    private var activePrefetchJob: Job? = null
    private var activePrefetchUnitKey: String? = null
    private var activePrefetchMode: QuizQuestionMode? = null

    private var activeTopUpJob: Job? = null

    private val _prefetchInfo = MutableStateFlow(UnitPrefetchInfo())
    val prefetchInfo: StateFlow<UnitPrefetchInfo> = _prefetchInfo.asStateFlow()

    val aiCountsByUnitFlow: Flow<Map<String, Int>> = cachedDao.observeCountsByUnit().map { rows ->
        rows.associate { unitKey(it.bookId, it.unitNumber) to it.count }
    }

    private data class CachedPacket(
        val bookId: String,
        val unitNumber: Int,
        val mode: QuizQuestionMode,
        val questions: List<QuizQuestion>,
        val createdAtMillis: Long = System.currentTimeMillis()
    )

    fun unitKey(bookId: String, unitNumber: Int): String = "${bookId}_u$unitNumber"

    fun isOnline(): Boolean = networkMonitor.isOnline()

    /**
     * Triggers proactive background pre-generation for the SINGLE active unit the user opened
     * (either in Tab Materi LessonReader or Tab Kuis QuizQuestionCountSheet).
     * Cancels any idle prefetch for a different unit to protect battery, RAM, and API quota.
     */
    fun triggerPrefetchForUnit(
        bookId: String,
        unitNumber: Int,
        mode: QuizQuestionMode = QuizQuestionMode.ALL,
        desiredCount: Int = DEFAULT_PREFETCH_COUNT,
        forceRefresh: Boolean = false
    ) {
        val key = unitKey(bookId, unitNumber)
        val safeTarget = desiredCount.coerceIn(5, 12)

        if (!networkMonitor.isOnline()) {
            scope.launch(Dispatchers.IO) {
                val roomCount = cachedDao.countForUnit(bookId, unitNumber)
                _prefetchInfo.value = UnitPrefetchInfo(
                    unitKey = key,
                    mode = mode,
                    status = PrefetchStatus.OFFLINE,
                    readyAiCount = 0,
                    extraOfflineCount = roomCount
                )
            }
            return
        }

        // Skip redundant network call if same unit & mode already has a ready packet and not forcing refresh
        val existingPacket = preGeneratedQueue[key]
        if (!forceRefresh && existingPacket != null && existingPacket.mode == mode && existingPacket.questions.isNotEmpty()) {
            scope.launch(Dispatchers.IO) {
                val roomCount = cachedDao.countForUnit(bookId, unitNumber)
                _prefetchInfo.value = UnitPrefetchInfo(
                    unitKey = key,
                    mode = mode,
                    status = PrefetchStatus.READY,
                    readyAiCount = existingPacket.questions.size,
                    extraOfflineCount = roomCount
                )
            }
            return
        }

        // Skip duplicate in-flight job for exact same unit & mode
        if (!forceRefresh &&
            activePrefetchJob?.isActive == true &&
            activePrefetchUnitKey == key &&
            activePrefetchMode == mode
        ) {
            return
        }

        // Cancel any previous unit's background prefetch job (strictly 1 unit at a time!)
        if (activePrefetchJob?.isActive == true) {
            activePrefetchJob?.cancel()
        }

        // Keep only the active unit's packet in memory to stay lightweight
        if (preGeneratedQueue.size > 1) {
            val keep = preGeneratedQueue[key]
            preGeneratedQueue.clear()
            if (keep != null) preGeneratedQueue[key] = keep
        }

        activePrefetchUnitKey = key
        activePrefetchMode = mode
        _prefetchInfo.value = UnitPrefetchInfo(
            unitKey = key,
            mode = mode,
            status = PrefetchStatus.PREPARING,
            readyAiCount = existingPacket?.questions?.count { mode.matches(it.type) } ?: 0
        )

        activePrefetchJob = scope.launch(Dispatchers.IO) {
            try {
                if (!networkMonitor.isOnline()) {
                    val roomCount = cachedDao.countForUnit(bookId, unitNumber)
                    _prefetchInfo.value = UnitPrefetchInfo(
                        unitKey = key,
                        mode = mode,
                        status = PrefetchStatus.OFFLINE,
                        readyAiCount = 0,
                        extraOfflineCount = roomCount
                    )
                    return@launch
                }

                // Avoid repeating prompts from recent local bank or previous session
                val avoidPrompts = buildAvoidPrompts(bookId, unitNumber, key)
                val result = aiGenerator.generateQuestions(
                    bookId = bookId,
                    unitNumber = unitNumber,
                    questionMode = mode,
                    count = safeTarget,
                    avoidPrompts = avoidPrompts,
                    preferFastModel = false
                )

                result.onSuccess { freshList ->
                    val shuffledFresh = freshList.map { shuffleOptions(it, timeRandom()) }
                    // Permanently save to Room as offline backup bank
                    persistToRoom(bookId, unitNumber, shuffledFresh)
                    val totalRoomCount = cachedDao.countForUnit(bookId, unitNumber)

                    mutex.withLock {
                        preGeneratedQueue.clear()
                        preGeneratedQueue[key] = CachedPacket(
                            bookId = bookId,
                            unitNumber = unitNumber,
                            mode = mode,
                            questions = shuffledFresh
                        )
                    }
                    _prefetchInfo.value = UnitPrefetchInfo(
                        unitKey = key,
                        mode = mode,
                        status = PrefetchStatus.READY,
                        readyAiCount = shuffledFresh.size,
                        extraOfflineCount = totalRoomCount
                    )
                    Log.d(TAG, "Prefetched ${shuffledFresh.size} fresh AI questions for $key ($mode)")
                }.onFailure { err ->
                    // Silently fall back to offline bank — never disturb the learner with background errors
                    Log.w(TAG, "Silent fallback after prefetch failure for $key: ${err.message}")
                    val roomCount = cachedDao.countForUnit(bookId, unitNumber)
                    _prefetchInfo.value = UnitPrefetchInfo(
                        unitKey = key,
                        mode = mode,
                        status = if (networkMonitor.isOnline()) PrefetchStatus.IDLE else PrefetchStatus.OFFLINE,
                        readyAiCount = preGeneratedQueue[key]?.questions?.size ?: 0,
                        extraOfflineCount = roomCount
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.w(TAG, "Unexpected silent error during prefetch for $key", e)
            }
        }
    }

    /**
     * Immediately prepares a quiz session with 0-second blocking wait.
     * - Online: Serves pre-generated AI questions first, tops up from Room + seed immediately,
     *   and reports missingAiTopUpCount if the caller should stream more fresh AI questions in parallel.
     * - Offline: Loads Room + seed questions, filters by mode, avoids previous session IDs,
     *   and performs a time-seeded fresh random shuffle on both order and MC option positions.
     */
    suspend fun loadInstantQuiz(
        bookId: String,
        unitNumber: Int,
        requestedCount: Int?,
        questionMode: QuizQuestionMode
    ): InstantQuizLoadResult {
        val key = unitKey(bookId, unitNumber)
        val rng = timeRandom()
        val isOnlineNow = networkMonitor.isOnline()
        val previousIds = lastSessionIdsByUnit[key].orEmpty()

        // 1. Load permanent offline pool (Room AI cache + built-in seed questions)
        val roomQuestions = cachedDao.getForUnit(bookId, unitNumber).map { it.toDomain() }
        val seedQuestions = SampleDataProvider.getQuestionsForUnit(bookId, unitNumber)
        val combinedOfflineAll = deduplicateByPrompt(seedQuestions + roomQuestions)
        val combinedOfflineFiltered = combinedOfflineAll.filter { questionMode.matches(it.type) }

        val targetCount = when {
            requestedCount != null && requestedCount > 0 -> requestedCount
            combinedOfflineFiltered.isNotEmpty() -> combinedOfflineFiltered.size
            else -> DEFAULT_PREFETCH_COUNT
        }

        // 2. If ONLINE, check pre-generated fresh AI packet queue first (0-second instant load!)
        if (isOnlineNow) {
            val freshAiPool: List<QuizQuestion> = mutex.withLock {
                val packet = preGeneratedQueue[key]
                if (packet != null) {
                    val matching = packet.questions.filter { questionMode.matches(it.type) }
                    if (matching.isNotEmpty()) {
                        // Consume matched questions immediately so next quiz gets fresh questions
                        val remaining = packet.questions.filterNot { questionMode.matches(it.type) }
                        if (remaining.isEmpty()) {
                            preGeneratedQueue.remove(key)
                        } else {
                            preGeneratedQueue[key] = packet.copy(questions = remaining)
                        }
                        matching
                    } else {
                        emptyList()
                    }
                } else {
                    emptyList()
                }
            }

            if (freshAiPool.isNotEmpty()) {
                val shuffledAi = freshAiPool.shuffled(rng).map { shuffleOptions(it, rng) }
                val takeAi = shuffledAi.take(targetCount)
                val neededMore = (targetCount - takeAi.size).coerceAtLeast(0)

                val fillerOffline = pickFreshNonRepeating(
                    pool = combinedOfflineFiltered.filterNot { q -> takeAi.any { it.prompt.equals(q.prompt, ignoreCase = true) } },
                    previousIds = previousIds,
                    count = neededMore,
                    rng = rng
                )

                val sessionList = (takeAi + fillerOffline).shuffled(rng)
                lastSessionIdsByUnit[key] = sessionList.map { it.id }.toSet()

                return InstantQuizLoadResult(
                    questions = sessionList,
                    usedOnlineAi = true,
                    readyAiUsedCount = takeAi.size,
                    missingAiTopUpCount = if (takeAi.size < targetCount && neededMore > 0) neededMore.coerceAtMost(10) else 0,
                    targetTotalCount = targetCount
                )
            }

            // No pre-generated packet finished yet for this unit/mode:
            // Show local questions IMMEDIATELY (0s wait) and signal background fast streaming top-up!
            val immediateLocal = pickFreshNonRepeating(
                pool = combinedOfflineFiltered,
                previousIds = previousIds,
                count = targetCount,
                rng = rng
            )
            lastSessionIdsByUnit[key] = immediateLocal.map { it.id }.toSet()

            return InstantQuizLoadResult(
                questions = immediateLocal,
                usedOnlineAi = false,
                readyAiUsedCount = 0,
                missingAiTopUpCount = targetCount.coerceAtMost(10),
                targetTotalCount = targetCount
            )
        }

        // 3. OFFLINE mode: Fresh time-seeded shuffle from Room + built-in seed, avoiding previous IDs
        val offlineSession = pickFreshNonRepeating(
            pool = combinedOfflineFiltered,
            previousIds = previousIds,
            count = targetCount.coerceAtMost(combinedOfflineFiltered.size),
            rng = rng
        )
        lastSessionIdsByUnit[key] = offlineSession.map { it.id }.toSet()

        return InstantQuizLoadResult(
            questions = offlineSession,
            usedOnlineAi = false,
            readyAiUsedCount = 0,
            missingAiTopUpCount = 0,
            targetTotalCount = offlineSession.size
        )
    }

    /**
     * Streams additional fresh AI questions in the background while the user is already playing
     * the ready questions, persisting them permanently into Room and delivering them via callback.
     */
    fun streamTopUpForActiveQuiz(
        bookId: String,
        unitNumber: Int,
        questionMode: QuizQuestionMode,
        neededCount: Int,
        existingPrompts: List<String>,
        onQuestionsReady: (List<QuizQuestion>) -> Unit
    ) {
        if (!networkMonitor.isOnline() || neededCount <= 0) return
        activeTopUpJob?.cancel()
        val key = unitKey(bookId, unitNumber)

        activeTopUpJob = scope.launch(Dispatchers.IO) {
            try {
                val res = aiGenerator.generateQuestions(
                    bookId = bookId,
                    unitNumber = unitNumber,
                    questionMode = questionMode,
                    count = neededCount.coerceIn(1, 10),
                    avoidPrompts = existingPrompts,
                    preferFastModel = true
                )
                res.onSuccess { generated ->
                    val shuffled = generated.map { shuffleOptions(it, timeRandom()) }
                    persistToRoom(bookId, unitNumber, shuffled)
                    onQuestionsReady(shuffled)
                    Log.d(TAG, "Streamed ${shuffled.size} top-up AI questions for active quiz $key")
                }.onFailure { err ->
                    Log.w(TAG, "Silent top-up fallback for $key: ${err.message}")
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.w(TAG, "Unexpected top-up error for $key", e)
            }
        }
    }

    /**
     * Called immediately when user exits or completes a quiz session.
     * Cancels any active top-up, discards the used packet cache, and immediately kicks off
     * a brand-new background pre-generation for that unit if online.
     */
    fun onQuizSessionEnded(
        bookId: String,
        unitNumber: Int,
        lastMode: QuizQuestionMode,
        desiredCount: Int = DEFAULT_PREFETCH_COUNT
    ) {
        activeTopUpJob?.cancel()
        activeTopUpJob = null
        val key = unitKey(bookId, unitNumber)
        scope.launch {
            mutex.withLock {
                preGeneratedQueue.remove(key)
            }
            if (networkMonitor.isOnline()) {
                triggerPrefetchForUnit(
                    bookId = bookId,
                    unitNumber = unitNumber,
                    mode = lastMode,
                    desiredCount = desiredCount,
                    forceRefresh = true
                )
            } else {
                val roomCount = cachedDao.countForUnit(bookId, unitNumber)
                _prefetchInfo.value = UnitPrefetchInfo(
                    unitKey = key,
                    mode = lastMode,
                    status = PrefetchStatus.OFFLINE,
                    readyAiCount = 0,
                    extraOfflineCount = roomCount
                )
            }
        }
    }

    /**
     * Returns combined total offline question count (built-in seed + Room AI backup bank) for UI counts.
     */
    suspend fun getCombinedUnitQuestions(bookId: String, unitNumber: Int): List<QuizQuestion> {
        val roomQuestions = cachedDao.getForUnit(bookId, unitNumber).map { it.toDomain() }
        val seedQuestions = SampleDataProvider.getQuestionsForUnit(bookId, unitNumber)
        return deduplicateByPrompt(seedQuestions + roomQuestions)
    }

    private suspend fun buildAvoidPrompts(bookId: String, unitNumber: Int, key: String): List<String> {
        val prevIds = lastSessionIdsByUnit[key].orEmpty()
        val roomPrompts = cachedDao.getForUnit(bookId, unitNumber)
            .filter { it.id in prevIds }
            .map { it.prompt }
        val seedPrompts = SampleDataProvider.getQuestionsForUnit(bookId, unitNumber)
            .filter { it.id in prevIds }
            .map { it.prompt }
        return (roomPrompts + seedPrompts).distinct().takeLast(12)
    }

    private suspend fun persistToRoom(bookId: String, unitNumber: Int, questions: List<QuizQuestion>) {
        if (questions.isEmpty()) return
        val entities = questions.map { it.toEntity() }
        cachedDao.insertAll(entities)
        cachedDao.trimOldForUnit(bookId, unitNumber, MAX_ROOM_QUESTIONS_PER_UNIT)
    }

    private fun pickFreshNonRepeating(
        pool: List<QuizQuestion>,
        previousIds: Set<String>,
        count: Int,
        rng: Random
    ): List<QuizQuestion> {
        if (pool.isEmpty() || count <= 0) return emptyList()
        val unseen = pool.filterNot { it.id in previousIds }.shuffled(rng)
        val seen = pool.filter { it.id in previousIds }.shuffled(rng)
        // Prioritize unseen questions first, only recycle previous IDs if pool is smaller than requested count
        return (unseen + seen).take(count).map { shuffleOptions(it, rng) }
    }

    private fun shuffleOptions(question: QuizQuestion, rng: Random): QuizQuestion {
        return if (question.type == QuestionType.MULTIPLE_CHOICE && question.options.size >= 2) {
            question.copy(options = question.options.shuffled(rng))
        } else {
            question
        }
    }

    private fun deduplicateByPrompt(questions: List<QuizQuestion>): List<QuizQuestion> {
        val seen = mutableSetOf<String>()
        return questions.filter { q -> seen.add(q.prompt.trim().lowercase()) }
    }

    private fun timeRandom(): Random = Random(System.nanoTime() xor System.currentTimeMillis())

    // --- Mappers ---

    private fun QuizQuestion.toEntity() = CachedQuizQuestionEntity(
        id = id,
        bookId = bookId,
        unitNumber = unitNumber,
        type = type.name,
        prompt = prompt,
        hint = hint,
        optionsJson = JSONArray(options).toString(),
        correctAnswer = correctAnswer,
        acceptedAlternativesJson = JSONArray(acceptedAlternatives).toString(),
        explanationId = explanationId,
        bookReference = bookReference,
        pageNumber = pageNumber,
        vocabTagsJson = JSONArray(vocabTags).toString(),
        source = "AI_GEMINI",
        createdAtMillis = System.currentTimeMillis()
    )

    private fun CachedQuizQuestionEntity.toDomain() = QuizQuestion(
        id = id,
        bookId = bookId,
        unitNumber = unitNumber,
        type = QuestionType.entries.firstOrNull { it.name == type } ?: QuestionType.MULTIPLE_CHOICE,
        prompt = prompt,
        hint = hint,
        options = decodeStringList(optionsJson),
        correctAnswer = correctAnswer,
        acceptedAlternatives = decodeStringList(acceptedAlternativesJson),
        explanationId = explanationId,
        bookReference = bookReference,
        pageNumber = pageNumber,
        vocabTags = decodeStringList(vocabTagsJson)
    )

    private fun decodeStringList(raw: String): List<String> = try {
        val arr = JSONArray(raw)
        (0 until arr.length()).mapNotNull { arr.optString(it).takeIf { s -> s.isNotBlank() } }
    } catch (_: Exception) {
        emptyList()
    }
}
