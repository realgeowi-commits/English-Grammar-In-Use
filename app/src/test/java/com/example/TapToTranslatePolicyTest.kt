package com.example

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizMode
import com.example.domain.model.QuizQuestion
import com.example.domain.model.QuizQuestionMode
import com.example.ui.state.ActiveQuizState
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TapToTranslatePolicyTest {

    private fun makeQuestion(type: QuestionType): QuizQuestion = QuizQuestion(
        id = "q_${type.name}",
        bookId = "egi5",
        unitNumber = 1,
        type = type,
        prompt = "Sample prompt",
        options = listOf("A", "B", "C", "D"),
        correctAnswer = "Sample answer",
        explanationId = "Penjelasan singkat",
        bookReference = "English Grammar in Use",
        pageNumber = "p. 2"
    )

    private fun makeState(
        questionType: QuestionType,
        questionMode: QuizQuestionMode,
        isSubmitted: Boolean
    ): ActiveQuizState = ActiveQuizState(
        bookId = "egi5",
        bookTitle = "English Grammar in Use",
        unitNumber = 1,
        unitTitle = "Present Continuous",
        mode = QuizMode.UNIT_QUIZ,
        questionMode = questionMode,
        questions = listOf(makeQuestion(questionType)),
        currentIndex = 0,
        isAnswerSubmitted = isSubmitted
    )

    @Test
    fun translationModes_disabledBeforeSubmit() {
        assertFalse(makeState(QuestionType.TRANSLATE_ID_TO_EN, QuizQuestionMode.TRANSLATE_ID_TO_EN, false).isTapToTranslateEnabled)
        assertFalse(makeState(QuestionType.TRANSLATE_EN_TO_ID, QuizQuestionMode.TRANSLATE_EN_TO_ID, false).isTapToTranslateEnabled)
        // Mixed (Campuran) mode must also disable when encountering a translation question
        assertFalse(makeState(QuestionType.TRANSLATE_ID_TO_EN, QuizQuestionMode.ALL, false).isTapToTranslateEnabled)
        assertFalse(makeState(QuestionType.TRANSLATE_EN_TO_ID, QuizQuestionMode.ALL, false).isTapToTranslateEnabled)
    }

    @Test
    fun translationModes_enabledAfterSubmit() {
        assertTrue(makeState(QuestionType.TRANSLATE_ID_TO_EN, QuizQuestionMode.TRANSLATE_ID_TO_EN, true).isTapToTranslateEnabled)
        assertTrue(makeState(QuestionType.TRANSLATE_EN_TO_ID, QuizQuestionMode.TRANSLATE_EN_TO_ID, true).isTapToTranslateEnabled)
        assertTrue(makeState(QuestionType.TRANSLATE_ID_TO_EN, QuizQuestionMode.ALL, true).isTapToTranslateEnabled)
        assertTrue(makeState(QuestionType.TRANSLATE_EN_TO_ID, QuizQuestionMode.ALL, true).isTapToTranslateEnabled)
    }

    @Test
    fun multipleChoiceAndFillInBlank_alwaysEnabled() {
        assertTrue(makeState(QuestionType.MULTIPLE_CHOICE, QuizQuestionMode.MULTIPLE_CHOICE, false).isTapToTranslateEnabled)
        assertTrue(makeState(QuestionType.MULTIPLE_CHOICE, QuizQuestionMode.MULTIPLE_CHOICE, true).isTapToTranslateEnabled)
        assertTrue(makeState(QuestionType.MULTIPLE_CHOICE, QuizQuestionMode.ALL, false).isTapToTranslateEnabled)

        assertTrue(makeState(QuestionType.FILL_IN_BLANK, QuizQuestionMode.FILL_IN_BLANK, false).isTapToTranslateEnabled)
        assertTrue(makeState(QuestionType.FILL_IN_BLANK, QuizQuestionMode.FILL_IN_BLANK, true).isTapToTranslateEnabled)
        assertTrue(makeState(QuestionType.FILL_IN_BLANK, QuizQuestionMode.ALL, false).isTapToTranslateEnabled)
    }

    @Test
    fun isTranslationMode_flagsOnlyTranslationTypes() {
        assertTrue(QuestionType.TRANSLATE_ID_TO_EN.isTranslationMode)
        assertTrue(QuestionType.TRANSLATE_EN_TO_ID.isTranslationMode)
        assertFalse(QuestionType.MULTIPLE_CHOICE.isTranslationMode)
        assertFalse(QuestionType.FILL_IN_BLANK.isTranslationMode)
    }
}
