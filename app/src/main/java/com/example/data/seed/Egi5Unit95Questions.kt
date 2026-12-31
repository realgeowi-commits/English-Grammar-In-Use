package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 95 (Bagian 1) — English Grammar in Use - Fifth Edition, hlm. 190–191.
 * Relative clauses 4: extra information clauses (1)
 * Berisi 15 Pilihan Ganda + 15 Isi Bagian Kosong = 30 soal.
 */
internal object Egi5Unit95Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 15 MULTIPLE CHOICE ---
        QuizQuestion(
            id = "egi5_u95_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "My sister, ___ speaks Japanese fluently, works in Kyoto.",
            hint = "Klausa informasi tambahan (dengan koma) untuk orang.",
            options = listOf("who", "that", "which", "what"),
            correctAnswer = "who",
            explanationId = "Pada klausa informasi tambahan (Tipe 2, diapit koma), gunakan 'who' untuk orang. JANGAN memakai 'that'. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("extra information clause", "who")
        ),
        QuizQuestion(
            id = "egi5_u95_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "We stayed at the Grand Hotel, ___ overlooks the bay.",
            hint = "Klausa informasi tambahan (dengan koma) untuk tempat/benda.",
            options = listOf("which", "that", "who", "what"),
            correctAnswer = "which",
            explanationId = "Pada Tipe 2 (dengan koma), gunakan 'which' untuk benda/tempat (bukan 'that'). Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("extra information clause", "which")
        ),
        QuizQuestion(
            id = "egi5_u95_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Which sentence is CORRECT?",
            hint = "JANGAN memakai 'that' dalam klausa informasi tambahan (dengan koma).",
            options = listOf(
                "Sara, who is a talented painter, held an exhibition.",
                "Sara, that is a talented painter, held an exhibition.",
                "Sara who is a talented painter, held an exhibition.",
                "Sara, which is a talented painter, held an exhibition."
            ),
            correctAnswer = "Sara, who is a talented painter, held an exhibition.",
            explanationId = "Klausa tambahan selalu diapit dua koma dan memakai 'who' (orang), bukan 'that' atau 'which'. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("who", "comma")
        ),
        QuizQuestion(
            id = "egi5_u95_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Which sentence is CORRECT?",
            hint = "Pada Tipe 2 (dengan koma), 'which' TIDAK boleh memakai 'that' dan TIDAK boleh dihilangkan.",
            options = listOf(
                "His bicycle, which he bought last month, was stolen.",
                "His bicycle, that he bought last month, was stolen.",
                "His bicycle, he bought last month, was stolen.",
                "His bicycle, who he bought last month, was stolen."
            ),
            correctAnswer = "His bicycle, which he bought last month, was stolen.",
            explanationId = "Dalam klausa informasi tambahan, 'which' wajib ditulis dan tidak boleh diganti dengan 'that'. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("which", "cannot omit")
        ),
        QuizQuestion(
            id = "egi5_u95_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Oliver told me about his new job, ___ he really enjoys.",
            hint = "Klausa tambahan dengan koma merujuk pada 'his new job'.",
            options = listOf("which", "that", "who", "what"),
            correctAnswer = "which",
            explanationId = "Gunakan 'which' (bukan 'that') setelah koma untuk benda/pekerjaan. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("which")
        ),
        QuizQuestion(
            id = "egi5_u95_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Daniel, ___ mother runs a bakery, gave us fresh croissants.",
            hint = "Kepemilikan dalam klausa informasi tambahan.",
            options = listOf("whose", "who", "which", "that"),
            correctAnswer = "whose",
            explanationId = "'Whose' digunakan untuk kepemilikan (= his mother) dalam klausa tambahan dengan koma. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("whose")
        ),
        QuizQuestion(
            id = "egi5_u95_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "We flew to Lisbon, ___ we spent five sunny days.",
            hint = "Tempat dalam klausa informasi tambahan.",
            options = listOf("where", "that", "whose", "who"),
            correctAnswer = "where",
            explanationId = "Gunakan 'where' untuk lokasi tempat terjadinya aktivitas setelah koma. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("where")
        ),
        QuizQuestion(
            id = "egi5_u95_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Mr Chen, ___ taught us physics, has retired.",
            hint = "Klausa tambahan dengan koma untuk orang.",
            options = listOf("who", "that", "which", "where"),
            correctAnswer = "who",
            explanationId = "Setelah nama orang dan koma, gunakan 'who' (bukan 'that'). Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("who")
        ),
        QuizQuestion(
            id = "egi5_u95_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "This camera, ___ cost a fortune, takes sharp photos.",
            hint = "Benda + koma → which (BUKAN that).",
            options = listOf("which", "that", "who", "whose"),
            correctAnswer = "which",
            explanationId = "Pada klausa informasi tambahan untuk benda, gunakan 'which' dan jangan memakai 'that'. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("which")
        ),
        QuizQuestion(
            id = "egi5_u95_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "In which sentence is the relative clause an EXTRA INFORMATION (Type 2) clause?",
            hint = "Selalu diapit tanda koma (,).",
            options = listOf(
                "My brother, who lives in Perth, is a surgeon.",
                "The woman who lives next door is a surgeon.",
                "The train that stops at Brighton leaves at noon.",
                "The book I lent you is on the desk."
            ),
            correctAnswer = "My brother, who lives in Perth, is a surgeon.",
            explanationId = "Klausa Tipe 2 memberikan info tambahan karena pendengar sudah tahu siapa yang dibicarakan, ditandai tanda koma. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("type 2 clause")
        ),
        QuizQuestion(
            id = "egi5_u95_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Can we leave out 'which' in 'This novel, which I lent you, is great.'?",
            hint = "Ingat aturan Tipe 2 (dengan koma).",
            options = listOf(
                "No, you cannot leave it out in extra information clauses.",
                "Yes, because it is the object.",
                "Yes, if you replace it with 'that'.",
                "Yes, if you remove the commas."
            ),
            correctAnswer = "No, you cannot leave it out in extra information clauses.",
            explanationId = "Pada Tipe 2 (extra information clauses, dengan koma), 'who/which' TIDAK boleh dihilangkan walaupun berfungsi sebagai objek. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("cannot omit")
        ),
        QuizQuestion(
            id = "egi5_u95_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Hannah, ___ we invited to dinner, brought homemade cake.",
            hint = "Objek orang dalam klausa tambahan (boleh 'who' atau 'whom').",
            options = listOf("whom", "that", "which", "what"),
            correctAnswer = "whom",
            explanationId = "Dalam klausa Tipe 2 sebagai objek orang, kita boleh memakai 'whom' atau 'who' (bukan 'that' atau 'which'). Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("whom", "who")
        ),
        QuizQuestion(
            id = "egi5_u95_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The Eiffel Tower, ___ was built in 1889, stands in Paris.",
            hint = "Nama bangunan terkenal + koma → info tambahan.",
            options = listOf("which", "that", "who", "where"),
            correctAnswer = "which",
            explanationId = "Gunakan 'which' karena 'The Eiffel Tower' adalah subjek bangunan/benda dalam klausa tambahan. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("which")
        ),
        QuizQuestion(
            id = "egi5_u95_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "We visited Kyoto, ___ many ancient temples are preserved.",
            hint = "Di kota itu banyak kuil kuno (= in which).",
            options = listOf("where", "which", "that", "whose"),
            correctAnswer = "where",
            explanationId = "Gunakan 'where' untuk lokasi tempat terjadinya sesuatu setelah koma. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("where")
        ),
        QuizQuestion(
            id = "egi5_u95_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Our manager, ___ car is electric, charges it at the office.",
            hint = "Kepemilikan (= his/her car) setelah koma.",
            options = listOf("whose", "who", "which", "that"),
            correctAnswer = "whose",
            explanationId = "Gunakan 'whose' untuk kepemilikan dalam klausa informasi tambahan. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("whose")
        ),

        // --- 15 FILL IN THE BLANK ---
        QuizQuestion(
            id = "egi5_u95_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "My brother, ___ lives in Perth, is a surgeon.",
            hint = "Klausa informasi tambahan untuk orang (jangan pakai 'that').",
            correctAnswer = "who",
            explanationId = "Pakai 'who' (bukan 'that') dalam klausa tambahan untuk orang. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("who")
        ),
        QuizQuestion(
            id = "egi5_u95_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "We stayed at the Grand Hotel, ___ overlooks the bay.",
            hint = "Klausa informasi tambahan untuk benda/bangunan (jangan pakai 'that').",
            correctAnswer = "which",
            explanationId = "Pakai 'which' (bukan 'that') dalam klausa tambahan untuk benda. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("which")
        ),
        QuizQuestion(
            id = "egi5_u95_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "His bicycle, ___ he bought last month, was stolen.",
            hint = "Wajib ditulis untuk benda (jangan pakai 'that').",
            correctAnswer = "which",
            explanationId = "'Which' tidak boleh dihilangkan dan tidak boleh diganti 'that' dalam Tipe 2. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("which")
        ),
        QuizQuestion(
            id = "egi5_u95_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Daniel, ___ mother runs a bakery, gave us fresh croissants.",
            hint = "Kepemilikan setelah koma.",
            correctAnswer = "whose",
            explanationId = "Gunakan 'whose' untuk kepemilikan dalam klausa tambahan. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("whose")
        ),
        QuizQuestion(
            id = "egi5_u95_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "We flew to Lisbon, ___ we spent five sunny days.",
            hint = "Tempat dalam klausa tambahan.",
            correctAnswer = "where",
            explanationId = "Gunakan 'where' setelah koma untuk lokasi tempat aktivitas terjadi. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("where")
        ),
        QuizQuestion(
            id = "egi5_u95_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Oliver told me about his new job, ___ he really enjoys.",
            hint = "Merujuk benda/pekerjaan setelah koma.",
            correctAnswer = "which",
            explanationId = "Gunakan 'which' (bukan 'that') untuk klausa tambahan. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("which")
        ),
        QuizQuestion(
            id = "egi5_u95_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Mr Chen, ___ taught us physics, has retired.",
            hint = "Orang setelah koma.",
            correctAnswer = "who",
            explanationId = "Gunakan 'who' (bukan 'that') setelah koma untuk orang. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("who")
        ),
        QuizQuestion(
            id = "egi5_u95_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "This camera, ___ cost a fortune, takes sharp photos.",
            hint = "Benda setelah koma.",
            correctAnswer = "which",
            explanationId = "Gunakan 'which' untuk klausa tambahan benda. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("which")
        ),
        QuizQuestion(
            id = "egi5_u95_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "My aunt, ___ lives in Melbourne, is visiting us next month.",
            hint = "Orang setelah koma.",
            correctAnswer = "who",
            explanationId = "Klausa informasi tambahan untuk orang memakai 'who'. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("who")
        ),
        QuizQuestion(
            id = "egi5_u95_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Our office, ___ is on the fifth floor, has great sunlight.",
            hint = "Subjek benda setelah koma.",
            correctAnswer = "which",
            explanationId = "Karena langsung diikuti kata kerja 'is', gunakan 'which' (bukan 'where' atau 'that'). Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("which")
        ),
        QuizQuestion(
            id = "egi5_u95_q26",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Clara, ___ dog won first place, was overjoyed.",
            hint = "Kepemilikan (= her dog).",
            correctAnswer = "whose",
            explanationId = "Gunakan 'whose' untuk kepemilikan setelah koma. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("whose")
        ),
        QuizQuestion(
            id = "egi5_u95_q27",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "We spent a week in Bali, ___ we learned how to surf.",
            hint = "Lokasi dalam klausa tambahan.",
            correctAnswer = "where",
            explanationId = "Gunakan 'where' setelah koma untuk tempat berlangsungnya kegiatan. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("where")
        ),
        QuizQuestion(
            id = "egi5_u95_q28",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "The museum, ___ opened in 1995, welcomes thousands of visitors.",
            hint = "Benda setelah koma (bukan 'that').",
            correctAnswer = "which",
            explanationId = "Gunakan 'which' untuk klausa informasi tambahan pada benda/bangunan. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("which")
        ),
        QuizQuestion(
            id = "egi5_u95_q29",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Dr Patel, ___ I spoke to yesterday, recommended this book.",
            hint = "Orang setelah koma (boleh 'who' atau 'whom').",
            correctAnswer = "who",
            acceptedAlternatives = listOf("whom"),
            explanationId = "Pada Tipe 2 untuk objek orang, gunakan 'who' atau 'whom' (tidak boleh dihilangkan dan bukan 'that'). Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("who", "whom")
        ),
        QuizQuestion(
            id = "egi5_u95_q30",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 95,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "His old watch, ___ still works accurately, belonged to his father.",
            hint = "Benda setelah koma.",
            correctAnswer = "which",
            explanationId = "Gunakan 'which' (bukan 'that') pada klausa tambahan untuk benda. Sumber: English Grammar in Use - Fifth Edition, hlm. 190.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 190",
            vocabTags = listOf("which")
        )
    )
}
