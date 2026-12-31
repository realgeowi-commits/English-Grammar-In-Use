package com.example.ui.state

import com.example.domain.model.AnswerEvaluation
import com.example.domain.model.QuizAttempt
import com.example.domain.model.QuizMode
import com.example.domain.model.QuizQuestion
import com.example.domain.model.QuizQuestionMode
import com.example.domain.model.TranslationResult

enum class BookSectionMode {
    MATERI,
    KUIS
}

enum class AppTab(val label: String) {
    MATERI("Materi"),
    KUIS("Kuis"),
    VOCAB("Vocab"),
    SHOP("Toko"),
    PROGRESS("Progres"),
    PROFILE("Profil")
}

sealed interface AppScreen {
    data object Home : AppScreen
    data class UnitList(
        val bookId: String,
        val mode: BookSectionMode,
        val preselectQuizUnit: Int? = null
    ) : AppScreen
    data class LessonReader(val bookId: String, val unitNumber: Int) : AppScreen
    data object Quiz : AppScreen
    data object HeartRecoveryQuiz : AppScreen
    data class Result(val attempt: QuizAttempt) : AppScreen
}

sealed interface AiTranslationState {
    data object Idle : AiTranslationState
    data object Loading : AiTranslationState
    data class Success(val result: TranslationResult) : AiTranslationState
    data class Error(val message: String) : AiTranslationState
}

data class ActiveTranslationSheet(
    val query: String,
    val contextSentence: String,
    val isFullSentence: Boolean,
    val bookId: String,
    val bookTitle: String,
    val unitNumber: Int,
    val offlineResult: TranslationResult? = null,
    val aiState: AiTranslationState = AiTranslationState.Idle,
    val isSaved: Boolean = false
)

data class StreakCelebrationData(
    val streakDays: Int,
    val milestoneGems: Int = 0,
    val usedFreeze: Boolean = false
)

data class QuizRewardSummary(
    val coinsEarned: Int = 0,
    val gemsEarned: Int = 0,
    val heartRecovered: Boolean = false,
    val streakMilestoneGems: Int = 0
)

data class ShopClaimBanner(
    val message: String,
    val coinsAdded: Int,
    val gemsAdded: Int = 0,
    val triggerId: Int = 0
)

data class LessonTutorMessage(
    val id: String,
    val isUser: Boolean,
    val text: String,
    val isStreaming: Boolean = false,
    val isError: Boolean = false
)

data class LessonTutorState(
    val unitKey: String,
    val messages: List<LessonTutorMessage> = emptyList(),
    val isLoading: Boolean = false,
    val lastError: String? = null
)

data class ActiveQuizState(
    val bookId: String,
    val bookTitle: String,
    val unitNumber: Int,
    val unitTitle: String,
    val mode: QuizMode,
    val questionMode: QuizQuestionMode = QuizQuestionMode.ALL,
    val questions: List<QuizQuestion>,
    val currentIndex: Int = 0,
    val selectedOption: String? = null,
    val userTextInput: String = "",
    val isAnswerSubmitted: Boolean = false,
    val isCorrect: Boolean? = null,
    val activeEliminatedOptions: Set<String> = emptySet(),
    val userAnswers: Map<String, String> = emptyMap(),
    val checkedQuestionIds: Set<String> = emptySet(),
    val answerEvaluations: Map<String, AnswerEvaluation> = emptyMap(),
    val showHint: Boolean = false,
    val startedAtMillis: Long = System.currentTimeMillis(),
    // Gamification booster states
    val doubleCoinsRemaining: Int = 0,
    val eliminatedOptions: Map<String, Set<String>> = emptyMap(),
    val secondChanceArmedIds: Set<String> = emptySet(),
    val secondChanceSavedIds: Set<String> = emptySet(),
    val revealedGrammarHintIds: Set<String> = emptySet(),
    val coinsEarnedInSession: Int = 0,
    val lastAnswerCoinBonus: Int? = null,
    val lastAnswerProtected: Boolean = false,
    val lastFeedbackTrigger: Int = 0,
    val heartLostPulse: Int = 0,
    val isPausedOutOfHearts: Boolean = false,
    val isTopUpStreaming: Boolean = false,
    val sourceLabel: String = ""
) {
    val currentQuestion: QuizQuestion? get() = questions.getOrNull(currentIndex)
    val currentAnswer: String
        get() {
            val q = currentQuestion ?: return ""
            return when (q.type) {
                com.example.domain.model.QuestionType.MULTIPLE_CHOICE -> selectedOption.orEmpty()
                else -> userTextInput
            }
        }
    val isCurrentChecked: Boolean get() = isAnswerSubmitted
    val isTapToTranslateEnabled: Boolean
        get() {
            val q = currentQuestion ?: return true
            return isAnswerSubmitted || !q.type.isTranslationMode
        }
    val currentEvaluation: AnswerEvaluation?
        get() = if (isAnswerSubmitted) currentQuestion?.let { answerEvaluations[it.id] } else null
    val isLastQuestion: Boolean get() = currentIndex >= questions.lastIndex
    val isSecondChanceArmedCurrent: Boolean get() = currentQuestion?.let { it.id in secondChanceArmedIds } ?: false
    val isGrammarHintRevealedCurrent: Boolean get() = currentQuestion?.let { it.id in revealedGrammarHintIds } ?: false
    val currentEliminatedOptions: Set<String> get() = activeEliminatedOptions
}

data class HeartRecoveryQuestion(
    val id: String,
    val sourceWord: String,
    val promptWord: String,
    val isEnglishToIndonesian: Boolean,
    val partOfSpeech: String,
    val contextHint: String,
    val grammarNote: String,
    val options: List<String>,
    val correctAnswer: String,
    val fromUserVocabBank: Boolean
)

enum class RecoveryFeedbackStatus {
    NONE,
    CORRECT,
    WRONG
}

data class HeartRecoveryQuizState(
    val currentQuestion: HeartRecoveryQuestion? = null,
    val selectedOption: String? = null,
    val feedbackStatus: RecoveryFeedbackStatus = RecoveryFeedbackStatus.NONE,
    val roundCorrectCount: Int = 0,
    val targetCorrectPerHeart: Int = 4,
    val totalCorrectInSession: Int = 0,
    val totalAnsweredInSession: Int = 0,
    val currentCombo: Int = 0,
    val bestCombo: Int = 0,
    val heartsRecoveredInSession: Int = 0,
    val showHeartAwardOverlay: Boolean = false,
    val usesUserVocabBank: Boolean = false,
    val userVocabWordCount: Int = 0,
    val hasPausedUnitQuiz: Boolean = false,
    val questionSeq: Int = 0,
    val lastAnswerAnimTrigger: Int = 0,
    val usedWordKeys: Set<String> = emptySet()
) {
    val isAnswered: Boolean get() = feedbackStatus != RecoveryFeedbackStatus.NONE
}
