package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 110 (Bagian 1) — English Grammar in Use - Fifth Edition, hlm. 220–221.
 * Word order 2: adverbs with the verb
 * Berisi 15 Pilihan Ganda + 15 Isi Bagian Kosong = 30 soal.
 */
internal object Egi5Unit110Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 15 MULTIPLE CHOICE ---
        QuizQuestion(
            id = "egi5_u110_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Jika kata kerja hanya 1 kata ('drives'), adverb diletakkan SEBELUM kata kerja.",
            options = listOf(
                "Emily drives always to work.",
                "Emily always drives to work.",
                "Always Emily drives to work.",
                "Emily drives to work always."
            ),
            correctAnswer = "Emily always drives to work.",
            explanationId = "Untuk kata kerja 1 kata ('drives'), adverb tengah seperti 'always' diletakkan sebelum kata kerja: 'Emily always drives to work.' Sumber: English Grammar in Use - Fifth Edition, hlm. 220.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 220",
            vocabTags = listOf("always")
        ),
        QuizQuestion(
            id = "egi5_u110_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Dengan to be ('were'), adverb diletakkan SETELAH to be.",
            options = listOf(
                "We also were hungry.",
                "We were also hungry.",
                "We were hungry also.",
                "Also we were hungry."
            ),
            correctAnswer = "We were also hungry.",
            explanationId = "Setelah am/is/are/was/were, adverb diletakkan sesudah to be: 'We were also hungry.' Sumber: English Grammar in Use - Fifth Edition, hlm. 220.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 220",
            vocabTags = listOf("also")
        ),
        QuizQuestion(
            id = "egi5_u110_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Jika kata kerja 2 kata ('can remember'), adverb diletakkan SETELAH kata kerja bantu pertama.",
            options = listOf(
                "I never can remember her name.",
                "I can never remember her name.",
                "I can remember never her name.",
                "I can remember her name never."
            ),
            correctAnswer = "I can never remember her name.",
            explanationId = "Pada kata kerja 2 kata atau lebih, adverb diletakkan setelah kata kerja bantu pertama: 'can never remember'. Sumber: English Grammar in Use - Fifth Edition, hlm. 220.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 220",
            vocabTags = listOf("can never")
        ),
        QuizQuestion(
            id = "egi5_u110_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Pengecualian 'probably': diletakkan SEBELUM bentuk negatif ('won't').",
            options = listOf(
                "I won't probably see you.",
                "I probably won't see you.",
                "I won't see probably you.",
                "Probably I see won't you."
            ),
            correctAnswer = "I probably won't see you.",
            explanationId = "'probably' diletakkan SEBELUM bentuk negatif ('won't', 'don't', 'isn't'): 'I probably won't see you.' (BUKAN 'I won't probably'). Sumber: English Grammar in Use - Fifth Edition, hlm. 220.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 220",
            vocabTags = listOf("probably won't")
        ),
        QuizQuestion(
            id = "egi5_u110_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "'have to' diperlakukan seperti kata kerja 1 kata: adverb di depan 'have to'.",
            options = listOf(
                "I have always to phone him.",
                "I always have to phone him.",
                "I have to always phone him.",
                "I have to phone always him."
            ),
            correctAnswer = "I always have to phone him.",
            explanationId = "Adverb diletakkan sebelum 'have to': 'I always have to phone him.' Sumber: English Grammar in Use - Fifth Edition, hlm. 220.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 220",
            vocabTags = listOf("always have to")
        ),
        QuizQuestion(
            id = "egi5_u110_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Adverb 'always' diletakkan setelah auxiliary pertama 'have' ('You've').",
            options = listOf(
                "You always have been very kind.",
                "You've been always very kind.",
                "You've always been very kind.",
                "You've been very kind always."
            ),
            correctAnswer = "You've always been very kind.",
            explanationId = "Dengan kata kerja 2 kata ('have been'), letakkan 'always' setelah auxiliary pertama: 'You've always been very kind.' Sumber: English Grammar in Use - Fifth Edition, hlm. 220.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 220",
            vocabTags = listOf("always been")
        ),
        QuizQuestion(
            id = "egi5_u110_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT question:",
            hint = "Dalam pertanyaan: 'Do you + adverb + verb?'.",
            options = listOf(
                "Do still you work for the same company?",
                "Do you work still for the same company?",
                "Do you still work for the same company?",
                "Still do you work for the same company?"
            ),
            correctAnswer = "Do you still work for the same company?",
            explanationId = "Dalam kalimat tanya, 'still' diletakkan setelah subjek dan sebelum kata kerja utama: 'Do you still work ...?' Sumber: English Grammar in Use - Fifth Edition, hlm. 220.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 220",
            vocabTags = listOf("still")
        ),
        QuizQuestion(
            id = "egi5_u110_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "'all' mengikuti aturan adverb tengah: sebelum kata kerja 1 kata ('felt').",
            options = listOf(
                "We felt all ill.",
                "We all felt ill.",
                "All felt we ill.",
                "We felt ill all."
            ),
            correctAnswer = "We all felt ill.",
            explanationId = "'all' dan 'both' mengikuti aturan posisi adverb tengah: sebelum kata kerja 1 kata ('We all felt ill.'). Sumber: English Grammar in Use - Fifth Edition, hlm. 220.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 220",
            vocabTags = listOf("we all")
        ),
        QuizQuestion(
            id = "egi5_u110_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "'both' diletakkan SETELAH to be ('are').",
            options = listOf(
                "My parents both are teachers.",
                "My parents are both teachers.",
                "My parents are teachers both.",
                "Both are my parents teachers."
            ),
            correctAnswer = "My parents are both teachers.",
            explanationId = "Sama seperti adverb, 'both' diletakkan setelah to be ('am/is/are/was/were'): 'My parents are both teachers.' Sumber: English Grammar in Use - Fifth Edition, hlm. 220.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 220",
            vocabTags = listOf("are both")
        ),
        QuizQuestion(
            id = "egi5_u110_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Di akhir kalimat pendek, adverb diletakkan SEBELUM kata kerja bantu ('always is').",
            options = listOf(
                "He always says he won't be late, but he is always.",
                "He always says he won't be late, but he always is.",
                "He says always he won't be late, but he always is.",
                "He always says he won't be late, but always he is."
            ),
            correctAnswer = "He always says he won't be late, but he always is.",
            explanationId = "Ketika auxiliary ('is') berdiri sendiri di akhir klausa pendek, adverb diletakkan SEBELUM auxiliary: 'but he always is'. Sumber: English Grammar in Use - Fifth Edition, hlm. 220.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 220",
            vocabTags = listOf("he always is")
        ),
        QuizQuestion(
            id = "egi5_u110_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "'hardly ever' diletakkan sebelum kata kerja 1 kata ('gets').",
            options = listOf(
                "Steve gets hardly ever angry.",
                "Steve hardly ever gets angry.",
                "Steve gets angry hardly ever.",
                "Steve hardly gets ever angry."
            ),
            correctAnswer = "Steve hardly ever gets angry.",
            explanationId = "'hardly ever' diletakkan sebelum kata kerja 1 kata ('gets'): 'Steve hardly ever gets angry.' Sumber: English Grammar in Use - Fifth Edition, hlm. 221.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 221 & 360",
            vocabTags = listOf("hardly ever")
        ),
        QuizQuestion(
            id = "egi5_u110_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Setelah 'were' (to be), letakkan 'already'.",
            options = listOf(
                "When I arrived, my friends already were there.",
                "When I arrived, my friends were already there.",
                "When I arrived, already my friends were there.",
                "When I arrived, my friends were there already were."
            ),
            correctAnswer = "When I arrived, my friends were already there.",
            explanationId = "Adverb 'already' diletakkan setelah to be ('were'): 'my friends were already there'. Sumber: English Grammar in Use - Fifth Edition, hlm. 221.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 221 & 360",
            vocabTags = listOf("already")
        ),
        QuizQuestion(
            id = "egi5_u110_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Dengan 2 kata kerja pasif ('were born'), 'both' diletakkan setelah auxiliary pertama ('were').",
            options = listOf(
                "Mark and Amy both were born in Manchester.",
                "Mark and Amy were both born in Manchester.",
                "Mark and Amy were born both in Manchester.",
                "Both Mark and Amy born were in Manchester."
            ),
            correctAnswer = "Mark and Amy were both born in Manchester.",
            explanationId = "'both' diletakkan setelah kata kerja bantu pertama ('were'): 'were both born'. Sumber: English Grammar in Use - Fifth Edition, hlm. 221.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 221 & 360",
            vocabTags = listOf("were both born")
        ),
        QuizQuestion(
            id = "egi5_u110_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Ingat posisi 'probably' sebelum bentuk negatif ('won't').",
            options = listOf(
                "Thanks for the invitation, but I won't probably be able to come to the party.",
                "Thanks for the invitation, but I probably won't be able to come to the party.",
                "Thanks for the invitation, but I won't be probably able to come to the party.",
                "Thanks for the invitation, but I won't be able probably to come to the party."
            ),
            correctAnswer = "Thanks for the invitation, but I probably won't be able to come to the party.",
            explanationId = "'probably' selalu diletakkan sebelum bentuk negatif: 'I probably won't be able to come'. Sumber: English Grammar in Use - Fifth Edition, hlm. 221.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 221 & 360",
            vocabTags = listOf("probably won't")
        ),
        QuizQuestion(
            id = "egi5_u110_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Dengan to be ('is' / ''s'), 'hardly ever' diletakkan setelah to be.",
            options = listOf(
                "She hardly ever is at home.",
                "She's hardly ever at home.",
                "She's at home hardly ever.",
                "Hardly ever she's at home."
            ),
            correctAnswer = "She's hardly ever at home.",
            explanationId = "Adverb 'hardly ever' diletakkan setelah 'is'/'s: 'She's hardly ever at home.' Sumber: English Grammar in Use - Fifth Edition, hlm. 221.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 221 & 360",
            vocabTags = listOf("hardly ever")
        ),

        // --- 15 FILL IN THE BLANK ---
        QuizQuestion(
            id = "egi5_u110_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: I ___ a shower in the morning. (have / usually)",
            hint = "Kata kerja 1 kata → adverb sebelum verb.",
            correctAnswer = "usually have",
            explanationId = "'usually' diletakkan sebelum kata kerja 1 kata 'have': 'I usually have a shower in the morning.' Sumber: English Grammar in Use - Fifth Edition, hlm. 221.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 221 & 360",
            vocabTags = listOf("usually have")
        ),
        QuizQuestion(
            id = "egi5_u110_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: You ___ late. (always / are)",
            hint = "Setelah to be ('are'), letakkan 'always'.",
            correctAnswer = "are always",
            acceptedAlternatives = listOf("'re always"),
            explanationId = "Adverb diletakkan setelah am/is/are/was/were: 'You are always late.' Sumber: English Grammar in Use - Fifth Edition, hlm. 220.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 220",
            vocabTags = listOf("are always")
        ),
        QuizQuestion(
            id = "egi5_u110_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: I cleaned the house and ___ the dinner. (cooked / also)",
            hint = "Kata kerja 1 kata ('cooked') → adverb di depannya.",
            correctAnswer = "also cooked",
            explanationId = "'also' diletakkan sebelum kata kerja 1 kata 'cooked': 'also cooked the dinner'. Sumber: English Grammar in Use - Fifth Edition, hlm. 220.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 220",
            vocabTags = listOf("also cooked")
        ),
        QuizQuestion(
            id = "egi5_u110_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: I ___ repeat things. (have to / always)",
            hint = "Adverb diletakkan sebelum 'have to'.",
            correctAnswer = "always have to",
            explanationId = "'always' berada sebelum 'have to': 'I always have to repeat things.' Sumber: English Grammar in Use - Fifth Edition, hlm. 221.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 221 & 360",
            vocabTags = listOf("always have to")
        ),
        QuizQuestion(
            id = "egi5_u110_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: Steve ___ angry. (gets / hardly ever)",
            hint = "'hardly ever' sebelum kata kerja 1 kata 'gets'.",
            correctAnswer = "hardly ever gets",
            explanationId = "'Steve hardly ever gets angry.' mengikuti aturan adverb sebelum verb 1 kata. Sumber: English Grammar in Use - Fifth Edition, hlm. 221.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 221 & 360",
            vocabTags = listOf("hardly ever")
        ),
        QuizQuestion(
            id = "egi5_u110_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: I ___ see you tomorrow. (won't / probably)",
            hint = "'probably' diletakkan SEBELUM bentuk negatif 'won't'.",
            correctAnswer = "probably won't",
            acceptedAlternatives = listOf("probably will not"),
            explanationId = "Pengecualian 'probably': selalu sebelum bentuk negatif ('probably won't'). Sumber: English Grammar in Use - Fifth Edition, hlm. 220.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 220",
            vocabTags = listOf("probably won't")
        ),
        QuizQuestion(
            id = "egi5_u110_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: My friends ___ there when I arrived. (already / were)",
            hint = "To be ('were') dulu, baru 'already'.",
            correctAnswer = "were already",
            explanationId = "Adverb diletakkan setelah 'were': 'my friends were already there'. Sumber: English Grammar in Use - Fifth Edition, hlm. 221.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 221 & 360",
            vocabTags = listOf("were already")
        ),
        QuizQuestion(
            id = "egi5_u110_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: Mark and Amy ___ born in Manchester. (both / were)",
            hint = "Auxiliary pertama ('were') + 'both'.",
            correctAnswer = "were both",
            explanationId = "'both' diletakkan setelah kata kerja bantu pertama 'were': 'were both born'. Sumber: English Grammar in Use - Fifth Edition, hlm. 221.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 221 & 360",
            vocabTags = listOf("were both")
        ),
        QuizQuestion(
            id = "egi5_u110_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: I ___ remember her name. (never / can)",
            hint = "Auxiliary pertama ('can') + adverb ('never').",
            correctAnswer = "can never",
            explanationId = "Pada kata kerja 2 kata, adverb diletakkan setelah auxiliary pertama: 'can never remember'. Sumber: English Grammar in Use - Fifth Edition, hlm. 220.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 220",
            vocabTags = listOf("can never")
        ),
        QuizQuestion(
            id = "egi5_u110_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: My parents ___ teachers. (both / are)",
            hint = "To be ('are') dulu, baru 'both'.",
            correctAnswer = "are both",
            explanationId = "'both' diletakkan setelah to be 'are': 'My parents are both teachers.' Sumber: English Grammar in Use - Fifth Edition, hlm. 220.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 220",
            vocabTags = listOf("are both")
        ),
        QuizQuestion(
            id = "egi5_u110_q26",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: We ___ ill after the meal. (felt / all)",
            hint = "'all' sebelum kata kerja 1 kata 'felt'.",
            correctAnswer = "all felt",
            explanationId = "'all' diletakkan sebelum kata kerja 1 kata 'felt': 'We all felt ill.' Sumber: English Grammar in Use - Fifth Edition, hlm. 220.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 220",
            vocabTags = listOf("all felt")
        ),
        QuizQuestion(
            id = "egi5_u110_q27",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: He says he won't be late, but he ___. (is / always)",
            hint = "Di akhir kalimat pendek, adverb SEBELUM 'is'.",
            correctAnswer = "always is",
            explanationId = "Di akhir kalimat pendek, letakkan adverb sebelum kata kerja bantu: 'but he always is'. Sumber: English Grammar in Use - Fifth Edition, hlm. 220.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 220",
            vocabTags = listOf("always is")
        ),
        QuizQuestion(
            id = "egi5_u110_q28",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: She ___ at home in the evenings. (hardly ever / is)",
            hint = "To be ('is') + 'hardly ever'.",
            correctAnswer = "is hardly ever",
            acceptedAlternatives = listOf("'s hardly ever"),
            explanationId = "Adverb diletakkan setelah to be 'is': 'She is hardly ever at home.' Sumber: English Grammar in Use - Fifth Edition, hlm. 221.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 221 & 360",
            vocabTags = listOf("hardly ever")
        ),
        QuizQuestion(
            id = "egi5_u110_q29",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: I ___ the train this morning. (missed / almost)",
            hint = "'almost' sebelum kata kerja 1 kata 'missed'.",
            correctAnswer = "almost missed",
            explanationId = "'almost' diletakkan sebelum kata kerja 1 kata 'missed': 'I almost missed the train.' Sumber: English Grammar in Use - Fifth Edition, hlm. 220.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 220",
            vocabTags = listOf("almost")
        ),
        QuizQuestion(
            id = "egi5_u110_q30",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 110,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: We ___ go to the cinema these days. (rarely / go)",
            hint = "'rarely' sebelum kata kerja 1 kata 'go'.",
            correctAnswer = "rarely go",
            explanationId = "Adverb tengah 'rarely' diletakkan sebelum kata kerja 1 kata 'go'. Sumber: English Grammar in Use - Fifth Edition, hlm. 220.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 220",
            vocabTags = listOf("rarely")
        )
    )
}
