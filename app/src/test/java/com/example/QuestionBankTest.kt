package com.example

import com.example.data.seed.SampleDataProvider
import com.example.domain.model.AnswerEvaluator
import com.example.domain.model.QuestionType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class QuestionBankTest {

    @Test
    fun egi5Units1To4_haveExactly15QuestionsPerModeAndValidMetadata() {
        val expectedPages = mapOf(
            1 to listOf("2", "3"),
            2 to listOf("4", "5"),
            3 to listOf("6", "7"),
            4 to listOf("8", "9")
        )

        for (unit in 1..4) {
            val questions = SampleDataProvider.getQuestionsForUnit(SampleDataProvider.BOOK_EGI5, unit)
            assertEquals("Unit $unit total questions", 60, questions.size)

            val uniqueIds = questions.map { it.id }.toSet()
            assertEquals("Unit $unit unique IDs", 60, uniqueIds.size)

            val byType = questions.groupingBy { it.type }.eachCount()
            assertEquals("Unit $unit MC count", 15, byType[QuestionType.MULTIPLE_CHOICE] ?: 0)
            assertEquals("Unit $unit FIB count", 15, byType[QuestionType.FILL_IN_BLANK] ?: 0)
            assertEquals("Unit $unit ID->EN count", 15, byType[QuestionType.TRANSLATE_ID_TO_EN] ?: 0)
            assertEquals("Unit $unit EN->ID count", 15, byType[QuestionType.TRANSLATE_EN_TO_ID] ?: 0)

            val pages = expectedPages.getValue(unit)
            for (q in questions) {
                assertTrue("Blank explanation in ${q.id}", q.explanationId.isNotBlank())
                assertEquals("Book ref in ${q.id}", "English Grammar in Use - Fifth Edition", q.bookReference)
                assertTrue(
                    "Unexpected page '${q.pageNumber}' in ${q.id}",
                    pages.any { q.pageNumber.contains(it) }
                )
                if (q.type == QuestionType.MULTIPLE_CHOICE) {
                    assertEquals("Option count in ${q.id}", 4, q.options.size)
                    assertTrue("Correct answer missing from options in ${q.id}", q.correctAnswer in q.options)
                }
                val eval = AnswerEvaluator.evaluate(q, q.correctAnswer)
                assertTrue("AnswerEvaluator rejected correctAnswer for ${q.id}", eval.isCorrect)
            }
        }
    }

    @Test
    fun egi5Units17And18_haveExactly15QuestionsPerModeAndValidMetadata() {
        val expectedPages = mapOf(
            17 to listOf("34", "35", "339"),
            18 to listOf("36", "37", "339", "340")
        )

        for (unit in listOf(17, 18)) {
            val questions = SampleDataProvider.getQuestionsForUnit(SampleDataProvider.BOOK_EGI5, unit)
            assertEquals("Unit $unit total questions", 60, questions.size)

            val uniqueIds = questions.map { it.id }.toSet()
            assertEquals("Unit $unit unique IDs", 60, uniqueIds.size)

            val byType = questions.groupingBy { it.type }.eachCount()
            assertEquals("Unit $unit MC count", 15, byType[QuestionType.MULTIPLE_CHOICE] ?: 0)
            assertEquals("Unit $unit FIB count", 15, byType[QuestionType.FILL_IN_BLANK] ?: 0)
            assertEquals("Unit $unit ID->EN count", 15, byType[QuestionType.TRANSLATE_ID_TO_EN] ?: 0)
            assertEquals("Unit $unit EN->ID count", 15, byType[QuestionType.TRANSLATE_EN_TO_ID] ?: 0)

            val pages = expectedPages.getValue(unit)
            for (q in questions) {
                assertTrue("Blank explanation in ${q.id}", q.explanationId.isNotBlank())
                assertEquals("Book ref in ${q.id}", "English Grammar in Use - Fifth Edition", q.bookReference)
                assertTrue(
                    "Unexpected page '${q.pageNumber}' in ${q.id}",
                    pages.any { q.pageNumber.contains(it) }
                )
                if (q.type == QuestionType.MULTIPLE_CHOICE) {
                    assertEquals("Option count in ${q.id}", 4, q.options.size)
                    assertTrue("Correct answer missing from options in ${q.id}", q.correctAnswer in q.options)
                }
                val eval = AnswerEvaluator.evaluate(q, q.correctAnswer)
                assertTrue("AnswerEvaluator rejected correctAnswer for ${q.id}", eval.isCorrect)
            }
        }
    }

    @Test
    fun egi5Unit21_hasExactly15QuestionsPerModeAndValidMetadata() {
        val expectedPages = listOf("42", "43", "340")
        val questions = SampleDataProvider.getQuestionsForUnit(SampleDataProvider.BOOK_EGI5, 21)
        assertEquals("Unit 21 total questions", 60, questions.size)

        val uniqueIds = questions.map { it.id }.toSet()
        assertEquals("Unit 21 unique IDs", 60, uniqueIds.size)

        val byType = questions.groupingBy { it.type }.eachCount()
        assertEquals("Unit 21 MC count", 15, byType[QuestionType.MULTIPLE_CHOICE] ?: 0)
        assertEquals("Unit 21 FIB count", 15, byType[QuestionType.FILL_IN_BLANK] ?: 0)
        assertEquals("Unit 21 ID->EN count", 15, byType[QuestionType.TRANSLATE_ID_TO_EN] ?: 0)
        assertEquals("Unit 21 EN->ID count", 15, byType[QuestionType.TRANSLATE_EN_TO_ID] ?: 0)

        for (q in questions) {
            assertTrue("Blank explanation in ${q.id}", q.explanationId.isNotBlank())
            assertEquals("Book ref in ${q.id}", "English Grammar in Use - Fifth Edition", q.bookReference)
            assertTrue(
                "Unexpected page '${q.pageNumber}' in ${q.id}",
                expectedPages.any { q.pageNumber.contains(it) }
            )
            if (q.type == QuestionType.MULTIPLE_CHOICE) {
                assertEquals("Option count in ${q.id}", 4, q.options.size)
                assertTrue("Correct answer missing from options in ${q.id}", q.correctAnswer in q.options)
            }
            val eval = AnswerEvaluator.evaluate(q, q.correctAnswer)
            assertTrue("AnswerEvaluator rejected correctAnswer for ${q.id}", eval.isCorrect)
        }
    }

    @Test
    fun egi5Units22And23_haveExactly15QuestionsPerModeAndValidMetadata() {
        val expectedPages = mapOf(
            22 to listOf("44", "45", "340"),
            23 to listOf("46", "47", "340")
        )

        for (unit in listOf(22, 23)) {
            val questions = SampleDataProvider.getQuestionsForUnit(SampleDataProvider.BOOK_EGI5, unit)
            assertEquals("Unit $unit total questions", 60, questions.size)

            val uniqueIds = questions.map { it.id }.toSet()
            assertEquals("Unit $unit unique IDs", 60, uniqueIds.size)

            val byType = questions.groupingBy { it.type }.eachCount()
            assertEquals("Unit $unit MC count", 15, byType[QuestionType.MULTIPLE_CHOICE] ?: 0)
            assertEquals("Unit $unit FIB count", 15, byType[QuestionType.FILL_IN_BLANK] ?: 0)
            assertEquals("Unit $unit ID->EN count", 15, byType[QuestionType.TRANSLATE_ID_TO_EN] ?: 0)
            assertEquals("Unit $unit EN->ID count", 15, byType[QuestionType.TRANSLATE_EN_TO_ID] ?: 0)

            val pages = expectedPages.getValue(unit)
            for (q in questions) {
                assertTrue("Blank explanation in ${q.id}", q.explanationId.isNotBlank())
                assertEquals("Book ref in ${q.id}", "English Grammar in Use - Fifth Edition", q.bookReference)
                assertTrue(
                    "Unexpected page '${q.pageNumber}' in ${q.id}",
                    pages.any { q.pageNumber.contains(it) }
                )
                if (q.type == QuestionType.MULTIPLE_CHOICE) {
                    assertEquals("Option count in ${q.id}", 4, q.options.size)
                    assertTrue("Correct answer missing from options in ${q.id}", q.correctAnswer in q.options)
                }
                val eval = AnswerEvaluator.evaluate(q, q.correctAnswer)
                assertTrue("AnswerEvaluator rejected correctAnswer for ${q.id}", eval.isCorrect)
            }
        }
    }

    @Test
    fun egi5Units24To26_haveExactly15QuestionsPerModeAndValidMetadata() {
        val expectedPages = mapOf(
            24 to listOf("48", "49", "340", "341"),
            25 to listOf("50", "51", "341"),
            26 to listOf("52", "53", "341")
        )

        for (unit in 24..26) {
            val questions = SampleDataProvider.getQuestionsForUnit(SampleDataProvider.BOOK_EGI5, unit)
            assertEquals("Unit $unit total questions", 60, questions.size)

            val uniqueIds = questions.map { it.id }.toSet()
            assertEquals("Unit $unit unique IDs", 60, uniqueIds.size)

            val byType = questions.groupingBy { it.type }.eachCount()
            assertEquals("Unit $unit MC count", 15, byType[QuestionType.MULTIPLE_CHOICE] ?: 0)
            assertEquals("Unit $unit FIB count", 15, byType[QuestionType.FILL_IN_BLANK] ?: 0)
            assertEquals("Unit $unit ID->EN count", 15, byType[QuestionType.TRANSLATE_ID_TO_EN] ?: 0)
            assertEquals("Unit $unit EN->ID count", 15, byType[QuestionType.TRANSLATE_EN_TO_ID] ?: 0)

            val pages = expectedPages.getValue(unit)
            for (q in questions) {
                assertTrue("Blank explanation in ${q.id}", q.explanationId.isNotBlank())
                assertEquals("Book ref in ${q.id}", "English Grammar in Use - Fifth Edition", q.bookReference)
                assertTrue(
                    "Unexpected page '${q.pageNumber}' in ${q.id}",
                    pages.any { q.pageNumber.contains(it) }
                )
                if (q.type == QuestionType.MULTIPLE_CHOICE) {
                    assertEquals("Option count in ${q.id}", 4, q.options.size)
                    assertTrue("Correct answer missing from options in ${q.id}", q.correctAnswer in q.options)
                }
                val eval = AnswerEvaluator.evaluate(q, q.correctAnswer)
                assertTrue("AnswerEvaluator rejected correctAnswer for ${q.id}", eval.isCorrect)
            }
        }
    }

    @Test
    fun egi5TotalQuestionCountMatchesBookDescription() {
        val total = (1..26).sumOf { unit ->
            SampleDataProvider.getQuestionsForUnit(SampleDataProvider.BOOK_EGI5, unit).size
        }
        assertEquals(1084, total)
    }

    @Test
    fun egi5Units71To80_haveExactly15QuestionsPerModeAndLessons() {
        val expectedPages = mapOf(
            71 to listOf("142", "143", "351"),
            72 to listOf("144", "145", "351"),
            73 to listOf("146", "147", "351"),
            74 to listOf("148", "149", "351", "352"),
            75 to listOf("150", "151", "352"),
            76 to listOf("152", "153", "352"),
            77 to listOf("154", "155", "352"),
            78 to listOf("156", "157", "352"),
            79 to listOf("158", "159", "353"),
            80 to listOf("160", "161", "353")
        )

        val units = SampleDataProvider.getUnitsForBook(SampleDataProvider.BOOK_EGI5)
        for (unit in 71..80) {
            val unitObj = units.first { it.unitNumber == unit }
            assertTrue("Missing lesson for Unit $unit", unitObj.lessonContent != null)

            val questions = SampleDataProvider.getQuestionsForUnit(SampleDataProvider.BOOK_EGI5, unit)
            assertEquals("Unit $unit total questions", 60, questions.size)

            val uniqueIds = questions.map { it.id }.toSet()
            assertEquals("Unit $unit unique IDs", 60, uniqueIds.size)

            val byType = questions.groupingBy { it.type }.eachCount()
            assertEquals("Unit $unit MC count", 15, byType[QuestionType.MULTIPLE_CHOICE] ?: 0)
            assertEquals("Unit $unit FIB count", 15, byType[QuestionType.FILL_IN_BLANK] ?: 0)
            assertEquals("Unit $unit ID->EN count", 15, byType[QuestionType.TRANSLATE_ID_TO_EN] ?: 0)
            assertEquals("Unit $unit EN->ID count", 15, byType[QuestionType.TRANSLATE_EN_TO_ID] ?: 0)

            val pages = expectedPages.getValue(unit)
            for (q in questions) {
                assertTrue("Blank explanation in ${q.id}", q.explanationId.isNotBlank())
                assertEquals("Book ref in ${q.id}", "English Grammar in Use - Fifth Edition", q.bookReference)
                assertTrue(
                    "Unexpected page '${q.pageNumber}' in ${q.id}",
                    pages.any { q.pageNumber.contains(it) }
                )
                if (q.type == QuestionType.MULTIPLE_CHOICE) {
                    assertEquals("Option count in ${q.id}", 4, q.options.size)
                    assertTrue("Correct answer missing from options in ${q.id}", q.correctAnswer in q.options)
                }
                val eval = AnswerEvaluator.evaluate(q, q.correctAnswer)
                assertTrue("AnswerEvaluator rejected correctAnswer for ${q.id}", eval.isCorrect)
            }
        }

        val allEgi5Total = (1..145).sumOf { unit ->
            SampleDataProvider.getQuestionsForUnit(SampleDataProvider.BOOK_EGI5, unit).size
        }
        assertEquals(5284, allEgi5Total)
    }

    @Test
    fun egi5Units106To110_haveExactly15QuestionsPerModeAndLessons() {
        val expectedPages = mapOf(
            106 to listOf("212", "213", "359"),
            107 to listOf("214", "215", "359"),
            108 to listOf("216", "217", "359"),
            109 to listOf("218", "219", "359"),
            110 to listOf("220", "221", "360")
        )

        val units = SampleDataProvider.getUnitsForBook(SampleDataProvider.BOOK_EGI5)
        for (unit in 106..110) {
            val unitObj = units.first { it.unitNumber == unit }
            val lesson = unitObj.lessonContent
            assertTrue("Missing lesson for Unit $unit", lesson != null)
            assertTrue("Lesson sections empty for Unit $unit", lesson!!.sections.isNotEmpty())
            assertTrue("Lesson keyTakeaways empty for Unit $unit", lesson.keyTakeaways.isNotEmpty())

            val questions = SampleDataProvider.getQuestionsForUnit(SampleDataProvider.BOOK_EGI5, unit)
            assertEquals("Unit $unit total questions", 60, questions.size)

            val uniqueIds = questions.map { it.id }.toSet()
            assertEquals("Unit $unit unique IDs", 60, uniqueIds.size)

            val byType = questions.groupingBy { it.type }.eachCount()
            assertEquals("Unit $unit MC count", 15, byType[QuestionType.MULTIPLE_CHOICE] ?: 0)
            assertEquals("Unit $unit FIB count", 15, byType[QuestionType.FILL_IN_BLANK] ?: 0)
            assertEquals("Unit $unit ID->EN count", 15, byType[QuestionType.TRANSLATE_ID_TO_EN] ?: 0)
            assertEquals("Unit $unit EN->ID count", 15, byType[QuestionType.TRANSLATE_EN_TO_ID] ?: 0)

            val pages = expectedPages.getValue(unit)
            for (q in questions) {
                assertTrue("Blank explanation in ${q.id}", q.explanationId.isNotBlank())
                assertEquals("Book ref in ${q.id}", "English Grammar in Use - Fifth Edition", q.bookReference)
                assertTrue(
                    "Unexpected page '${q.pageNumber}' in ${q.id}",
                    pages.any { q.pageNumber.contains(it) }
                )
                if (q.type == QuestionType.MULTIPLE_CHOICE) {
                    assertEquals("Option count in ${q.id}", 4, q.options.size)
                    assertEquals("Duplicate options in ${q.id}", 4, q.options.toSet().size)
                    assertTrue("Correct answer missing from options in ${q.id}", q.correctAnswer in q.options)
                }
                val eval = AnswerEvaluator.evaluate(q, q.correctAnswer)
                assertTrue("AnswerEvaluator rejected correctAnswer for ${q.id}", eval.isCorrect)
            }
        }
    }

    @Test
    fun egi5Units81To85_haveExactly15QuestionsPerModeAndLessons() {
        val expectedPages = mapOf(
            81 to listOf("162", "163", "353"),
            82 to listOf("164", "165", "353"),
            83 to listOf("166", "167", "353", "354"),
            84 to listOf("168", "169", "354"),
            85 to listOf("170", "171", "354")
        )

        val units = SampleDataProvider.getUnitsForBook(SampleDataProvider.BOOK_EGI5)
        for (unit in 81..85) {
            val unitObj = units.first { it.unitNumber == unit }
            val lesson = unitObj.lessonContent
            assertTrue("Missing lesson for Unit $unit", lesson != null)
            assertTrue("Lesson sections empty for Unit $unit", lesson!!.sections.isNotEmpty())
            assertTrue("Lesson keyTakeaways empty for Unit $unit", lesson.keyTakeaways.isNotEmpty())

            val questions = SampleDataProvider.getQuestionsForUnit(SampleDataProvider.BOOK_EGI5, unit)
            assertEquals("Unit $unit total questions", 60, questions.size)

            val uniqueIds = questions.map { it.id }.toSet()
            assertEquals("Unit $unit unique IDs", 60, uniqueIds.size)

            val byType = questions.groupingBy { it.type }.eachCount()
            assertEquals("Unit $unit MC count", 15, byType[QuestionType.MULTIPLE_CHOICE] ?: 0)
            assertEquals("Unit $unit FIB count", 15, byType[QuestionType.FILL_IN_BLANK] ?: 0)
            assertEquals("Unit $unit ID->EN count", 15, byType[QuestionType.TRANSLATE_ID_TO_EN] ?: 0)
            assertEquals("Unit $unit EN->ID count", 15, byType[QuestionType.TRANSLATE_EN_TO_ID] ?: 0)

            val pages = expectedPages.getValue(unit)
            for (q in questions) {
                assertTrue("Blank explanation in ${q.id}", q.explanationId.isNotBlank())
                assertEquals("Book ref in ${q.id}", "English Grammar in Use - Fifth Edition", q.bookReference)
                assertTrue(
                    "Unexpected page '${q.pageNumber}' in ${q.id}",
                    pages.any { q.pageNumber.contains(it) }
                )
                if (q.type == QuestionType.MULTIPLE_CHOICE) {
                    assertEquals("Option count in ${q.id}", 4, q.options.size)
                    assertEquals("Duplicate options in ${q.id}", 4, q.options.toSet().size)
                    assertTrue("Correct answer missing from options in ${q.id}", q.correctAnswer in q.options)
                }
                val eval = AnswerEvaluator.evaluate(q, q.correctAnswer)
                assertTrue("AnswerEvaluator rejected correctAnswer for ${q.id}", eval.isCorrect)
            }
        }
    }

    @Test
    fun egi5Units141To145_haveExactly15QuestionsPerModeAndLessons() {
        val expectedPages = mapOf(
            141 to listOf("282", "283", "366"),
            142 to listOf("284", "285", "367"),
            143 to listOf("286", "287", "367"),
            144 to listOf("288", "289", "367"),
            145 to listOf("290", "291", "367")
        )

        val units = SampleDataProvider.getUnitsForBook(SampleDataProvider.BOOK_EGI5)
        for (unit in 141..145) {
            val unitObj = units.first { it.unitNumber == unit }
            val lesson = unitObj.lessonContent
            assertTrue("Missing lesson for Unit $unit", lesson != null)
            assertTrue("Lesson sections empty for Unit $unit", lesson!!.sections.isNotEmpty())
            assertTrue("Lesson keyTakeaways empty for Unit $unit", lesson.keyTakeaways.isNotEmpty())

            val questions = SampleDataProvider.getQuestionsForUnit(SampleDataProvider.BOOK_EGI5, unit)
            assertEquals("Unit $unit total questions", 60, questions.size)

            val uniqueIds = questions.map { it.id }.toSet()
            assertEquals("Unit $unit unique IDs", 60, uniqueIds.size)

            val byType = questions.groupingBy { it.type }.eachCount()
            assertEquals("Unit $unit MC count", 15, byType[QuestionType.MULTIPLE_CHOICE] ?: 0)
            assertEquals("Unit $unit FIB count", 15, byType[QuestionType.FILL_IN_BLANK] ?: 0)
            assertEquals("Unit $unit ID->EN count", 15, byType[QuestionType.TRANSLATE_ID_TO_EN] ?: 0)
            assertEquals("Unit $unit EN->ID count", 15, byType[QuestionType.TRANSLATE_EN_TO_ID] ?: 0)

            val pages = expectedPages.getValue(unit)
            for (q in questions) {
                assertTrue("Blank explanation in ${q.id}", q.explanationId.isNotBlank())
                assertEquals("Book ref in ${q.id}", "English Grammar in Use - Fifth Edition", q.bookReference)
                assertTrue(
                    "Unexpected page '${q.pageNumber}' in ${q.id}",
                    pages.any { q.pageNumber.contains(it) }
                )
                if (q.type == QuestionType.MULTIPLE_CHOICE) {
                    assertEquals("Option count in ${q.id}", 4, q.options.size)
                    assertEquals("Duplicate options in ${q.id}", 4, q.options.toSet().size)
                    assertTrue("Correct answer missing from options in ${q.id}", q.correctAnswer in q.options)
                }
                val eval = AnswerEvaluator.evaluate(q, q.correctAnswer)
                assertTrue("AnswerEvaluator rejected correctAnswer for ${q.id}", eval.isCorrect)
            }
        }
    }

    @Test
    fun egi5Units86To90_haveExactly15QuestionsPerModeAndLessons() {
        val expectedPages = mapOf(
            86 to listOf("172", "173", "354"),
            87 to listOf("174", "175", "354", "355"),
            88 to listOf("176", "177", "355"),
            89 to listOf("178", "179", "355"),
            90 to listOf("180", "181", "355")
        )

        val units = SampleDataProvider.getUnitsForBook(SampleDataProvider.BOOK_EGI5)
        for (unit in 86..90) {
            val unitObj = units.first { it.unitNumber == unit }
            val lesson = unitObj.lessonContent
            assertTrue("Missing lesson for Unit $unit", lesson != null)
            assertTrue("Lesson sections empty for Unit $unit", lesson!!.sections.isNotEmpty())
            assertTrue("Lesson keyTakeaways empty for Unit $unit", lesson.keyTakeaways.isNotEmpty())

            val questions = SampleDataProvider.getQuestionsForUnit(SampleDataProvider.BOOK_EGI5, unit)
            assertEquals("Unit $unit total questions", 60, questions.size)

            val uniqueIds = questions.map { it.id }.toSet()
            assertEquals("Unit $unit unique IDs", 60, uniqueIds.size)

            val byType = questions.groupingBy { it.type }.eachCount()
            assertEquals("Unit $unit MC count", 15, byType[QuestionType.MULTIPLE_CHOICE] ?: 0)
            assertEquals("Unit $unit FIB count", 15, byType[QuestionType.FILL_IN_BLANK] ?: 0)
            assertEquals("Unit $unit ID->EN count", 15, byType[QuestionType.TRANSLATE_ID_TO_EN] ?: 0)
            assertEquals("Unit $unit EN->ID count", 15, byType[QuestionType.TRANSLATE_EN_TO_ID] ?: 0)

            val pages = expectedPages.getValue(unit)
            for (q in questions) {
                assertTrue("Blank explanation in ${q.id}", q.explanationId.isNotBlank())
                assertEquals("Book ref in ${q.id}", "English Grammar in Use - Fifth Edition", q.bookReference)
                assertTrue(
                    "Unexpected page '${q.pageNumber}' in ${q.id}",
                    pages.any { q.pageNumber.contains(it) }
                )
                if (q.type == QuestionType.MULTIPLE_CHOICE) {
                    assertEquals("Option count in ${q.id}", 4, q.options.size)
                    assertEquals("Duplicate options in ${q.id}", 4, q.options.toSet().size)
                    assertTrue("Correct answer missing from options in ${q.id}", q.correctAnswer in q.options)
                }
                val eval = AnswerEvaluator.evaluate(q, q.correctAnswer)
                assertTrue("AnswerEvaluator rejected correctAnswer for ${q.id}", eval.isCorrect)
            }
        }
    }
}
