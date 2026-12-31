package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 109 (Bagian 1) — English Grammar in Use - Fifth Edition, hlm. 218–219.
 * Word order 1: verb + object; place and time
 * Berisi 15 Pilihan Ganda + 15 Isi Bagian Kosong = 30 soal.
 */
internal object Egi5Unit109Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 15 MULTIPLE CHOICE ---
        QuizQuestion(
            id = "egi5_u109_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the sentence with the CORRECT word order:",
            hint = "Verb dan object harus berdampingan (jangan sisipkan 'very much' di tengahnya).",
            options = listOf(
                "I like very much my job.",
                "I like my job very much.",
                "I very much like my job very.",
                "My job I like very much."
            ),
            correctAnswer = "I like my job very much.",
            explanationId = "Verb ('like') dan object ('my job') harus berdampingan, lalu diikuti 'very much' di belakangnya. Sumber: English Grammar in Use - Fifth Edition, hlm. 218.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 218",
            vocabTags = listOf("word order")
        ),
        QuizQuestion(
            id = "egi5_u109_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Verb + Object + Adverb ('spoke English fluently').",
            options = listOf(
                "Our guide spoke fluently English.",
                "Our guide spoke English fluently.",
                "Fluently our guide spoke English.",
                "Our guide English spoke fluently."
            ),
            correctAnswer = "Our guide spoke English fluently.",
            explanationId = "Jangan memisahkan verb 'spoke' dan object 'English' dengan adverb 'fluently'. Sumber: English Grammar in Use - Fifth Edition, hlm. 218.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 218",
            vocabTags = listOf("fluently")
        ),
        QuizQuestion(
            id = "egi5_u109_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Urutan wajib: Place (tempat) → Time (waktu).",
            options = listOf(
                "Ben walks every morning to work.",
                "Ben every morning walks to work.",
                "Ben walks to work every morning.",
                "Ben to work walks every morning."
            ),
            correctAnswer = "Ben walks to work every morning.",
            explanationId = "Keterangan tempat ('to work') harus diletakkan sebelum keterangan waktu ('every morning'). Sumber: English Grammar in Use - Fifth Edition, hlm. 218.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 218",
            vocabTags = listOf("place and time")
        ),
        QuizQuestion(
            id = "egi5_u109_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Verb + Object ('like football') + Adverb ('very much').",
            options = listOf(
                "Joe doesn't like very much football.",
                "Joe doesn't like football very much.",
                "Joe doesn't football like very much.",
                "Joe very much doesn't like football."
            ),
            correctAnswer = "Joe doesn't like football very much.",
            explanationId = "Verb ('like') dan object ('football') tetap berdampingan; 'very much' diletakkan di akhir. Sumber: English Grammar in Use - Fifth Edition, hlm. 219.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 219 & 359",
            vocabTags = listOf("very much")
        ),
        QuizQuestion(
            id = "egi5_u109_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Verb + Object ('won the race') + Adverb ('easily').",
            options = listOf(
                "Dan won easily the race.",
                "Dan won the race easily.",
                "Dan the race won easily.",
                "Easily Dan the race won."
            ),
            correctAnswer = "Dan won the race easily.",
            explanationId = "Jangan sisipkan 'easily' di antara verb 'won' dan object 'the race'. Sumber: English Grammar in Use - Fifth Edition, hlm. 219.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 219 & 359",
            vocabTags = listOf("easily")
        ),
        QuizQuestion(
            id = "egi5_u109_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Verb + Object ('ate my breakfast') + Adverb ('quickly').",
            options = listOf(
                "I ate quickly my breakfast and went out.",
                "I ate my breakfast quickly and went out.",
                "I my breakfast ate quickly and went out.",
                "I ate and went out my breakfast quickly."
            ),
            correctAnswer = "I ate my breakfast quickly and went out.",
            explanationId = "Objek 'my breakfast' harus tepat mengikuti kata kerja 'ate', diikuti 'quickly'. Sumber: English Grammar in Use - Fifth Edition, hlm. 219.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 219 & 359",
            vocabTags = listOf("quickly")
        ),
        QuizQuestion(
            id = "egi5_u109_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Verb + Object ('watches TV') + Time ('all the time').",
            options = listOf(
                "Sam watches all the time TV.",
                "Sam all the time watches TV.",
                "Sam watches TV all the time.",
                "Sam TV watches all the time."
            ),
            correctAnswer = "Sam watches TV all the time.",
            explanationId = "'watches' dan objeknya 'TV' harus berdampingan sebelum keterangan waktu 'all the time'. Sumber: English Grammar in Use - Fifth Edition, hlm. 219.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 219 & 359",
            vocabTags = listOf("all the time")
        ),
        QuizQuestion(
            id = "egi5_u109_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Verb + Object + Place + Time.",
            options = listOf(
                "Lisa left last night her umbrella in a restaurant.",
                "Lisa left her umbrella last night in a restaurant.",
                "Lisa left her umbrella in a restaurant last night.",
                "Lisa left in a restaurant her umbrella last night."
            ),
            correctAnswer = "Lisa left her umbrella in a restaurant last night.",
            explanationId = "Urutan baku: Verb ('left') + Object ('her umbrella') + Place ('in a restaurant') + Time ('last night'). Sumber: English Grammar in Use - Fifth Edition, hlm. 219.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 219 & 359",
            vocabTags = listOf("place and time")
        ),
        QuizQuestion(
            id = "egi5_u109_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Verb + Object ('teaching Italian') + Place ('in London') + Time ('for the last three years').",
            options = listOf(
                "Anna has been teaching for the last three years Italian in London.",
                "Anna has been teaching Italian for the last three years in London.",
                "Anna has been teaching Italian in London for the last three years.",
                "Anna has been teaching in London Italian for the last three years."
            ),
            correctAnswer = "Anna has been teaching Italian in London for the last three years.",
            explanationId = "Urutan lengkap: Verb + Object ('Italian') + Place ('in London') + Time ('for the last three years'). Sumber: English Grammar in Use - Fifth Edition, hlm. 219.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 219 & 359",
            vocabTags = listOf("word order")
        ),
        QuizQuestion(
            id = "egi5_u109_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Verb + Place ('lived in the same house') + Time ('for a long time').",
            options = listOf(
                "They've lived for a long time in the same house.",
                "They've lived in the same house for a long time.",
                "They've in the same house lived for a long time.",
                "They've for a long time lived in the same house."
            ),
            correctAnswer = "They've lived in the same house for a long time.",
            explanationId = "Place ('in the same house') mendahului Time ('for a long time'). Sumber: English Grammar in Use - Fifth Edition, hlm. 218.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 218",
            vocabTags = listOf("in the same house")
        ),
        QuizQuestion(
            id = "egi5_u109_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Place ('home') dulu, baru Time ('after the party').",
            options = listOf(
                "Sarah gave me after the party a lift home.",
                "Sarah gave me a lift after the party home.",
                "Sarah gave me a lift home after the party.",
                "Sarah gave after the party me a lift home."
            ),
            correctAnswer = "Sarah gave me a lift home after the party.",
            explanationId = "Urutan benar: Verb + Object ('gave me a lift') + Place ('home') + Time ('after the party'). Sumber: English Grammar in Use - Fifth Edition, hlm. 218.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 218",
            vocabTags = listOf("a lift home")
        ),
        QuizQuestion(
            id = "egi5_u109_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT question:",
            hint = "Place ('home') sebelum Time ('so late').",
            options = listOf(
                "Why did you come so late home?",
                "Why did you come home so late?",
                "Why did you home come so late?",
                "Why so late did you come home?"
            ),
            correctAnswer = "Why did you come home so late?",
            explanationId = "Tempat ('home') harus datang sebelum waktu ('so late'). Sumber: English Grammar in Use - Fifth Edition, hlm. 219.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 219 & 359",
            vocabTags = listOf("come home")
        ),
        QuizQuestion(
            id = "egi5_u109_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Verb + Object ('took the children') + Place ('to the zoo').",
            options = listOf(
                "We took to the zoo the children.",
                "We took the children to the zoo.",
                "We the children took to the zoo.",
                "We to the zoo took the children."
            ),
            correctAnswer = "We took the children to the zoo.",
            explanationId = "Verb ('took') + Object ('the children') + Place ('to the zoo'). Sumber: English Grammar in Use - Fifth Edition, hlm. 218.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 218",
            vocabTags = listOf("to the zoo")
        ),
        QuizQuestion(
            id = "egi5_u109_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Which sentence correctly places TIME at the beginning for emphasis?",
            hint = "Waktu boleh di awal kalimat: 'On Monday ...'.",
            options = listOf(
                "To Paris I'm going on Monday.",
                "On Monday I'm going to Paris.",
                "I'm going on Monday to Paris.",
                "I'm on Monday going to Paris."
            ),
            correctAnswer = "On Monday I'm going to Paris.",
            explanationId = "Keterangan waktu ('On Monday') boleh diletakkan di awal kalimat untuk penekanan, sedangkan tempat ('to Paris') tetap di belakang verb. Sumber: English Grammar in Use - Fifth Edition, hlm. 218.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 218",
            vocabTags = listOf("on Monday")
        ),
        QuizQuestion(
            id = "egi5_u109_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Verb + Object ('met a friend of mine') + Place ('on my way home').",
            options = listOf(
                "I met on my way home a friend of mine.",
                "I met a friend of mine on my way home.",
                "I on my way home met a friend of mine.",
                "A friend of mine I met on my way home."
            ),
            correctAnswer = "I met a friend of mine on my way home.",
            explanationId = "Verb ('met') dan object ('a friend of mine') harus berdampingan sebelum tempat ('on my way home'). Sumber: English Grammar in Use - Fifth Edition, hlm. 219.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 219 & 359",
            vocabTags = listOf("on my way home")
        ),

        // --- 15 FILL IN THE BLANK ---
        QuizQuestion(
            id = "egi5_u109_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: I like ___ . (very much / my job)",
            hint = "Object dulu, baru 'very much'.",
            correctAnswer = "my job very much",
            explanationId = "Verb + Object + Adverb: 'I like my job very much.' Sumber: English Grammar in Use - Fifth Edition, hlm. 218.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 218",
            vocabTags = listOf("my job very much")
        ),
        QuizQuestion(
            id = "egi5_u109_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: Our guide spoke ___ . (fluently / English)",
            hint = "Object ('English') sebelum adverb ('fluently').",
            correctAnswer = "English fluently",
            explanationId = "Jangan memisahkan verb dan object: 'spoke English fluently'. Sumber: English Grammar in Use - Fifth Edition, hlm. 218.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 218",
            vocabTags = listOf("English fluently")
        ),
        QuizQuestion(
            id = "egi5_u109_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: Ben walks ___ . (every morning / to work)",
            hint = "Place dulu, lalu Time.",
            correctAnswer = "to work every morning",
            explanationId = "Urutan wajib: Place ('to work') + Time ('every morning'). Sumber: English Grammar in Use - Fifth Edition, hlm. 218.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 218",
            vocabTags = listOf("to work every morning")
        ),
        QuizQuestion(
            id = "egi5_u109_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: Dan won ___ . (easily / the race)",
            hint = "Object ('the race') + Adverb ('easily').",
            correctAnswer = "the race easily",
            explanationId = "Verb + Object + Adverb: 'won the race easily'. Sumber: English Grammar in Use - Fifth Edition, hlm. 219.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 219 & 359",
            vocabTags = listOf("the race easily")
        ),
        QuizQuestion(
            id = "egi5_u109_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: I ate ___ and went out. (quickly / my breakfast)",
            hint = "Object ('my breakfast') dulu, lalu 'quickly'.",
            correctAnswer = "my breakfast quickly",
            explanationId = "Verb ('ate') + Object ('my breakfast') + Adverb ('quickly'). Sumber: English Grammar in Use - Fifth Edition, hlm. 219.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 219 & 359",
            vocabTags = listOf("my breakfast quickly")
        ),
        QuizQuestion(
            id = "egi5_u109_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: Sam watches ___ . (all the time / TV)",
            hint = "Object ('TV') dulu, baru 'all the time'.",
            correctAnswer = "TV all the time",
            explanationId = "Verb + Object + Time: 'watches TV all the time'. Sumber: English Grammar in Use - Fifth Edition, hlm. 219.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 219 & 359",
            vocabTags = listOf("TV all the time")
        ),
        QuizQuestion(
            id = "egi5_u109_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: We took ___ . (to the zoo / the children)",
            hint = "Object ('the children') + Place ('to the zoo').",
            correctAnswer = "the children to the zoo",
            explanationId = "Objek selalu langsung mengikuti kata kerja: 'took the children to the zoo'. Sumber: English Grammar in Use - Fifth Edition, hlm. 218.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 218",
            vocabTags = listOf("the children to the zoo")
        ),
        QuizQuestion(
            id = "egi5_u109_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: Why did you come ___ ? (so late / home)",
            hint = "Place ('home') sebelum Time ('so late').",
            correctAnswer = "home so late",
            explanationId = "Urutan Place → Time: 'come home so late'. Sumber: English Grammar in Use - Fifth Edition, hlm. 219.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 219 & 359",
            vocabTags = listOf("home so late")
        ),
        QuizQuestion(
            id = "egi5_u109_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: Lisa left her umbrella ___ . (last night / in a restaurant)",
            hint = "Place ('in a restaurant') + Time ('last night').",
            correctAnswer = "in a restaurant last night",
            explanationId = "Keterangan tempat selalu mendahului waktu di akhir kalimat: 'in a restaurant last night'. Sumber: English Grammar in Use - Fifth Edition, hlm. 219.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 219 & 359",
            vocabTags = listOf("in a restaurant last night")
        ),
        QuizQuestion(
            id = "egi5_u109_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: They've lived ___ . (for a long time / in the same house)",
            hint = "Place ('in the same house') + Time ('for a long time').",
            correctAnswer = "in the same house for a long time",
            explanationId = "Urutan Place → Time: 'in the same house for a long time'. Sumber: English Grammar in Use - Fifth Edition, hlm. 218.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 218",
            vocabTags = listOf("in the same house")
        ),
        QuizQuestion(
            id = "egi5_u109_q26",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: Sarah gave me ___ . (after the party / a lift home)",
            hint = "Object + Place ('a lift home') dulu, lalu Time ('after the party').",
            correctAnswer = "a lift home after the party",
            explanationId = "Urutan benar: 'gave me a lift home after the party'. Sumber: English Grammar in Use - Fifth Edition, hlm. 218.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 218",
            vocabTags = listOf("a lift home")
        ),
        QuizQuestion(
            id = "egi5_u109_q27",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: Joe doesn't like ___ . (very much / football)",
            hint = "Object ('football') + 'very much'.",
            correctAnswer = "football very much",
            explanationId = "Jangan sisipkan 'very much' di antara 'like' dan 'football'. Sumber: English Grammar in Use - Fifth Edition, hlm. 219.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 219 & 359",
            vocabTags = listOf("football very much")
        ),
        QuizQuestion(
            id = "egi5_u109_q28",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: I also lost ___ . (my passport)",
            hint = "Tulis objek tepat setelah 'lost'.",
            correctAnswer = "my passport",
            explanationId = "'I also lost my passport.' menjaga verb 'lost' dan object 'my passport' tetap berdampingan. Sumber: English Grammar in Use - Fifth Edition, hlm. 218.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 218",
            vocabTags = listOf("passport")
        ),
        QuizQuestion(
            id = "egi5_u109_q29",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: I met ___ . (on my way home / a friend of mine)",
            hint = "Object ('a friend of mine') dulu, lalu Place ('on my way home').",
            correctAnswer = "a friend of mine on my way home",
            explanationId = "Verb + Object + Place: 'met a friend of mine on my way home'. Sumber: English Grammar in Use - Fifth Edition, hlm. 219.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 219 & 359",
            vocabTags = listOf("a friend of mine")
        ),
        QuizQuestion(
            id = "egi5_u109_q30",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 109,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Put the words in the right order: Anna has been teaching Italian ___ . (for the last three years / in London)",
            hint = "Place ('in London') dulu, lalu Time ('for the last three years').",
            correctAnswer = "in London for the last three years",
            explanationId = "Urutan Place → Time: 'in London for the last three years'. Sumber: English Grammar in Use - Fifth Edition, hlm. 219.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 219 & 359",
            vocabTags = listOf("in London")
        )
    )
}
