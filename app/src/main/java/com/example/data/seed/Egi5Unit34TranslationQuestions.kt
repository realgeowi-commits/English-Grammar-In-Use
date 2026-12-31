package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 34 (Bagian 2 — Terjemahan) — English Grammar in Use - Fifth Edition, hlm. 68–69 & kunci hlm. 343.
 * should 2
 * Berisi 15 Terjemahan Indonesia → Inggris + 15 Terjemahan Inggris → Indonesia = 30 soal.
 */
internal object Egi5Unit34TranslationQuestions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 15 TRANSLATE ID -> EN ---
        QuizQuestion(
            id = "egi5_u34_q31",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya bersikeras agar dia (laki-laki) meminta maaf.",
            hint = "Gunakan 'I insisted that he should apologise.' (atau tanpa 'should').",
            correctAnswer = "I insisted that he should apologise.",
            acceptedAlternatives = listOf(
                "I insisted that he apologise.",
                "I insisted that he should apologize.",
                "I insisted that he apologize."
            ),
            explanationId = "Setelah 'insist that...', gunakan 'should + V1' atau bentuk dasar subjunctive. Sumber: English Grammar in Use - Fifth Edition, hlm. 68.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 68",
            vocabTags = listOf("insisted", "apologise")
        ),
        QuizQuestion(
            id = "egi5_u34_q32",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dokter merekomendasikan agar semua orang makan banyak buah.",
            hint = "'Doctors recommend that everyone should eat plenty of fruit.'.",
            correctAnswer = "Doctors recommend that everyone should eat plenty of fruit.",
            acceptedAlternatives = listOf("Doctors recommend that everyone eat plenty of fruit."),
            explanationId = "Setelah 'recommend that...', gunakan 'should eat' atau 'eat'. Sumber: English Grammar in Use - Fifth Edition, hlm. 68.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 68",
            vocabTags = listOf("recommend", "plenty of fruit")
        ),
        QuizQuestion(
            id = "egi5_u34_q33",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Sangat penting agar semua orang berada di sini tepat waktu.",
            hint = "Subjunctive: 'It's essential that everyone be here on time.' (atau 'should be').",
            correctAnswer = "It's essential that everyone be here on time.",
            acceptedAlternatives = listOf(
                "It's essential that everyone should be here on time.",
                "It is essential that everyone be here on time.",
                "It is essential that everyone should be here on time."
            ),
            explanationId = "Setelah 'It's essential that...', gunakan 'should be' atau subjunctive dasar 'be'. Sumber: English Grammar in Use - Fifth Edition, hlm. 68.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 68",
            vocabTags = listOf("essential", "be here on time")
        ),
        QuizQuestion(
            id = "egi5_u34_q34",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Apa yang kamu sarankan agar kita lakukan?",
            hint = "Jangan pakai 'to' setelah 'suggest'.",
            correctAnswer = "What do you suggest we do?",
            acceptedAlternatives = listOf("What do you suggest we should do?"),
            explanationId = "Gunakan 'What do you suggest we do?' (bukan 'suggest us to do'). Sumber: English Grammar in Use - Fifth Edition, hlm. 68.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 68",
            vocabTags = listOf("suggest", "we do")
        ),
        QuizQuestion(
            id = "egi5_u34_q35",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Aneh sekali bahwa dia (laki-laki) terlambat.",
            hint = "Kata sifat perasaan + 'should': 'It's strange that he should be late.'.",
            correctAnswer = "It's strange that he should be late.",
            acceptedAlternatives = listOf("It is strange that he should be late."),
            explanationId = "'should' dipakai setelah kata sifat perasaan seperti 'strange'. Sumber: English Grammar in Use - Fifth Edition, hlm. 68.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 68",
            vocabTags = listOf("strange", "should be late")
        ),
        QuizQuestion(
            id = "egi5_u34_q36",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya terkejut bahwa dia sampai mengatakan hal seperti itu.",
            hint = "'surprised that he should say such a thing'.",
            correctAnswer = "I was surprised that he should say such a thing.",
            explanationId = "'should' dipakai setelah 'surprised' untuk menekankan rasa heran. Sumber: English Grammar in Use - Fifth Edition, hlm. 68.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 68",
            vocabTags = listOf("surprised", "such a thing")
        ),
        QuizQuestion(
            id = "egi5_u34_q37",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Seandainya situasinya berubah, kami akan menghubungi Anda.",
            hint = "Inversi formal dengan 'Should the situation change'.",
            correctAnswer = "Should the situation change, we will contact you.",
            acceptedAlternatives = listOf(
                "If the situation should change, we will contact you.",
                "Should the situation change, we'll contact you."
            ),
            explanationId = "'Should the situation change, ...' sama dengan 'If the situation should change, ...'. Sumber: English Grammar in Use - Fifth Edition, hlm. 68.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 68",
            vocabTags = listOf("Should", "situation change")
        ),
        QuizQuestion(
            id = "egi5_u34_q38",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Jangan, sebaiknya tunggu sebentar.",
            hint = "Saran dengan 'No, I should wait a bit.'.",
            correctAnswer = "No, I should wait a bit.",
            explanationId = "'I should ...' dipakai untuk memberi saran kepada lawan bicara (= kalau saya jadi kamu). Sumber: English Grammar in Use - Fifth Edition, hlm. 68.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 68",
            vocabTags = listOf("I should", "wait a bit")
        ),
        QuizQuestion(
            id = "egi5_u34_q39",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dokter menyarankan agar saya makan lebih banyak buah.",
            hint = "'The doctor recommended that I should eat more fruit.'.",
            correctAnswer = "The doctor recommended that I should eat more fruit.",
            acceptedAlternatives = listOf("The doctor recommended that I eat more fruit."),
            explanationId = "Contoh kunci hlm. 69 & 343: setelah 'recommended that', pakai 'should eat' atau 'eat'. Sumber: English Grammar in Use - Fifth Edition, hlm. 69 & 343.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 69 & 343",
            vocabTags = listOf("recommended", "more fruit")
        ),
        QuizQuestion(
            id = "egi5_u34_q40",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Apa yang kamu sarankan agar saya lakukan?",
            hint = "Gunakan 'What do you suggest I do?' (atau 'I should do').",
            correctAnswer = "What do you suggest I do?",
            acceptedAlternatives = listOf("What do you suggest I should do?"),
            explanationId = "Jangan gunakan 'to' setelah 'suggest'. Sumber: English Grammar in Use - Fifth Edition, hlm. 69 & 343.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 69 & 343",
            vocabTags = listOf("suggest", "I do")
        ),
        QuizQuestion(
            id = "egi5_u34_q41",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya sarankan kamu membaca buku ini.",
            hint = "Tanpa 'to': 'I suggest you read this book.'.",
            correctAnswer = "I suggest you read this book.",
            acceptedAlternatives = listOf(
                "I suggest that you read this book.",
                "I suggest you should read this book."
            ),
            explanationId = "Contoh kunci hlm. 69 & 343: 'I suggest you read this book.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 69 & 343.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 69 & 343",
            vocabTags = listOf("suggest", "read this book")
        ),
        QuizQuestion(
            id = "egi5_u34_q42",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Sangat penting agar pekerjaan itu diselesaikan sesegera mungkin.",
            hint = "'It's essential that the work should be done as soon as possible.'.",
            correctAnswer = "It's essential that the work should be done as soon as possible.",
            acceptedAlternatives = listOf(
                "It's essential that the work be done as soon as possible.",
                "It is essential that the work should be done as soon as possible."
            ),
            explanationId = "Bentuk pasif setelah 'It's essential that...' menggunakan 'should be done' atau 'be done'. Sumber: English Grammar in Use - Fifth Edition, hlm. 69 & 343.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 69 & 343",
            vocabTags = listOf("essential", "should be done")
        ),
        QuizQuestion(
            id = "egi5_u34_q43",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Seandainya hujan turun, bisakah kamu memasukkan jemuran ke dalam?",
            hint = "'Should it rain, can you bring the washing inside?'.",
            correctAnswer = "Should it rain, can you bring the washing inside?",
            acceptedAlternatives = listOf("If it should rain, can you bring the washing inside?"),
            explanationId = "Inversi formal 'Should it rain...' = 'If it should rain...'. Sumber: English Grammar in Use - Fifth Edition, hlm. 69 & 343.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 69 & 343",
            vocabTags = listOf("Should it rain", "washing")
        ),
        QuizQuestion(
            id = "egi5_u34_q44",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Jembatan itu perlu diperbaiki.",
            hint = "Pasif dengan 'needs to be repaired'.",
            correctAnswer = "The bridge needs to be repaired.",
            explanationId = "Kalimat pengantar contoh kunci hlm. 69 & 343. Sumber: English Grammar in Use - Fifth Edition, hlm. 69 & 343.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 69 & 343",
            vocabTags = listOf("bridge", "repaired")
        ),
        QuizQuestion(
            id = "egi5_u34_q45",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Sangat penting bagi kita untuk membuat keputusan hari ini.",
            hint = "Gunakan 'It's vital that we make a decision today.' (atau 'should make').",
            correctAnswer = "It's vital that we make a decision today.",
            acceptedAlternatives = listOf(
                "It's vital that we should make a decision today.",
                "It is vital that we make a decision today."
            ),
            explanationId = "Setelah 'It's vital that...', gunakan subjunctive 'make' atau 'should make'. Sumber: English Grammar in Use - Fifth Edition, hlm. 68.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 68",
            vocabTags = listOf("vital", "decision")
        ),

        // --- 15 TRANSLATE EN -> ID ---
        QuizQuestion(
            id = "egi5_u34_q46",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I insisted that he should apologise.",
            hint = "'insisted' = bersikeras.",
            correctAnswer = "Saya bersikeras agar dia meminta maaf.",
            acceptedAlternatives = listOf("Saya bersikeras supaya dia meminta maaf."),
            explanationId = "'should' dipakai setelah kata kerja 'insist'. Sumber: English Grammar in Use - Fifth Edition, hlm. 68.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 68",
            vocabTags = listOf("insisted", "apologise")
        ),
        QuizQuestion(
            id = "egi5_u34_q47",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I insisted that he apologise.",
            hint = "Bentuk subjunctive tanpa 'should'.",
            correctAnswer = "Saya bersikeras agar dia meminta maaf.",
            acceptedAlternatives = listOf("Aku bersikeras agar dia minta maaf."),
            explanationId = "Bentuk dasar subjunctive 'he apologise' sama artinya dengan 'he should apologise'. Sumber: English Grammar in Use - Fifth Edition, hlm. 68.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 68",
            vocabTags = listOf("subjunctive", "apologise")
        ),
        QuizQuestion(
            id = "egi5_u34_q48",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Doctors recommend that everyone should eat plenty of fruit.",
            hint = "'plenty of fruit' = banyak buah.",
            correctAnswer = "Dokter merekomendasikan agar semua orang makan banyak buah.",
            acceptedAlternatives = listOf("Para dokter menyarankan agar semua orang mengonsumsi banyak buah."),
            explanationId = "'should' sering digunakan setelah 'recommend that...'. Sumber: English Grammar in Use - Fifth Edition, hlm. 68.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 68",
            vocabTags = listOf("recommend", "plenty of fruit")
        ),
        QuizQuestion(
            id = "egi5_u34_q49",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "It's essential that everyone be here on time.",
            hint = "'essential' = sangat penting.",
            correctAnswer = "Sangat penting agar semua orang berada di sini tepat waktu.",
            acceptedAlternatives = listOf("Penting sekali agar semua orang hadir tepat waktu."),
            explanationId = "Subjunctive dasar 'be' dipakai setelah 'It's essential that...'. Sumber: English Grammar in Use - Fifth Edition, hlm. 68.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 68",
            vocabTags = listOf("essential", "on time")
        ),
        QuizQuestion(
            id = "egi5_u34_q50",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "What do you suggest we do?",
            hint = "'suggest' = menyarankan.",
            correctAnswer = "Apa yang kamu sarankan agar kita lakukan?",
            acceptedAlternatives = listOf("Menurutmu apa yang sebaiknya kita lakukan?", "Apa saranmu yang harus kita lakukan?"),
            explanationId = "Struktur tanpa 'to' setelah 'suggest'. Sumber: English Grammar in Use - Fifth Edition, hlm. 68.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 68",
            vocabTags = listOf("suggest", "we do")
        ),
        QuizQuestion(
            id = "egi5_u34_q51",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "It's strange that he should be late.",
            hint = "'strange' = aneh.",
            correctAnswer = "Aneh sekali bahwa dia terlambat.",
            acceptedAlternatives = listOf("Aneh juga dia terlambat."),
            explanationId = "'should' digunakan setelah kata sifat perasaan 'strange'. Sumber: English Grammar in Use - Fifth Edition, hlm. 68.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 68",
            vocabTags = listOf("strange", "late")
        ),
        QuizQuestion(
            id = "egi5_u34_q52",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I was surprised that he should say such a thing.",
            hint = "'such a thing' = hal seperti itu.",
            correctAnswer = "Saya terkejut bahwa dia sampai mengatakan hal seperti itu.",
            acceptedAlternatives = listOf("Saya kaget dia mengatakan hal semacam itu."),
            explanationId = "'should' dipakai setelah kata sifat perasaan 'surprised'. Sumber: English Grammar in Use - Fifth Edition, hlm. 68.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 68",
            vocabTags = listOf("surprised", "say such a thing")
        ),
        QuizQuestion(
            id = "egi5_u34_q53",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Should the situation change, we will contact you.",
            hint = "'Should ...' di awal kalimat = 'If ... should ...'.",
            correctAnswer = "Seandainya situasinya berubah, kami akan menghubungi Anda.",
            acceptedAlternatives = listOf("Jika situasinya berubah, kami akan menghubungimu."),
            explanationId = "Bentuk formal kondisi 'Should + S + V1'. Sumber: English Grammar in Use - Fifth Edition, hlm. 68.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 68",
            vocabTags = listOf("Should", "situation change")
        ),
        QuizQuestion(
            id = "egi5_u34_q54",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Shall I leave now? No, I should wait a bit.",
            hint = "'I should wait a bit' = saran 'sebaiknya tunggu sebentar'.",
            correctAnswer = "Apakah saya sebaiknya pergi sekarang? Jangan, sebaiknya tunggu sebentar.",
            acceptedAlternatives = listOf("Haruskah aku pergi sekarang? Tidak, sebaiknya tunggu sebentar."),
            explanationId = "'I should ...' dipakai untuk memberi saran kepada lawan bicara. Sumber: English Grammar in Use - Fifth Edition, hlm. 68.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 68",
            vocabTags = listOf("wait a bit", "I should")
        ),
        QuizQuestion(
            id = "egi5_u34_q55",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "The doctor recommended that I should eat more fruit.",
            hint = "'more fruit' = lebih banyak buah.",
            correctAnswer = "Dokter menyarankan agar saya makan lebih banyak buah.",
            acceptedAlternatives = listOf("Dokter merekomendasikan saya agar makan lebih banyak buah."),
            explanationId = "'should' dipakai setelah 'recommend'. Sumber: English Grammar in Use - Fifth Edition, hlm. 69 & 343.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 69 & 343",
            vocabTags = listOf("recommended", "more fruit")
        ),
        QuizQuestion(
            id = "egi5_u34_q56",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "What do you suggest I do?",
            hint = "'suggest' = menyarankan.",
            correctAnswer = "Apa yang kamu sarankan agar saya lakukan?",
            acceptedAlternatives = listOf("Apa saranmu yang harus aku lakukan?"),
            explanationId = "Jangan pakai 'to' setelah 'suggest'. Sumber: English Grammar in Use - Fifth Edition, hlm. 69 & 343.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 69 & 343",
            vocabTags = listOf("suggest", "I do")
        ),
        QuizQuestion(
            id = "egi5_u34_q57",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I suggest you read this book.",
            hint = "'read this book' = membaca buku ini.",
            correctAnswer = "Saya sarankan kamu membaca buku ini.",
            acceptedAlternatives = listOf("Aku menyarankan kamu membaca buku ini."),
            explanationId = "Contoh kunci hlm. 69 & 343. Sumber: English Grammar in Use - Fifth Edition, hlm. 69 & 343.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 69 & 343",
            vocabTags = listOf("suggest", "read this book")
        ),
        QuizQuestion(
            id = "egi5_u34_q58",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "The bridge needs to be repaired. It's essential that the work should be done as soon as possible.",
            hint = "'as soon as possible' = sesegera mungkin.",
            correctAnswer = "Jembatan itu perlu diperbaiki. Sangat penting agar pekerjaan itu diselesaikan sesegera mungkin.",
            acceptedAlternatives = listOf("Jembatan itu harus diperbaiki. Penting sekali pekerjaan itu dilakukan secepat mungkin."),
            explanationId = "Pasif dengan 'should be done' setelah 'It's essential that...'. Sumber: English Grammar in Use - Fifth Edition, hlm. 69 & 343.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 69 & 343",
            vocabTags = listOf("bridge", "essential", "should be done")
        ),
        QuizQuestion(
            id = "egi5_u34_q59",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Should it rain, can you bring the washing inside?",
            hint = "'the washing' = jemuran.",
            correctAnswer = "Seandainya hujan turun, bisakah kamu memasukkan jemuran ke dalam?",
            acceptedAlternatives = listOf("Jika hujan, bisakah kamu membawa jemuran masuk ke dalam?"),
            explanationId = "Inversi kondisi formal 'Should it rain'. Sumber: English Grammar in Use - Fifth Edition, hlm. 69 & 343.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 69 & 343",
            vocabTags = listOf("Should it rain", "washing")
        ),
        QuizQuestion(
            id = "egi5_u34_q60",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 34,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "They demanded that the manager solve the problem immediately.",
            hint = "'demanded' = menuntut, 'immediately' = segera.",
            correctAnswer = "Mereka menuntut agar manajer menyelesaikan masalah itu segera.",
            acceptedAlternatives = listOf("Mereka menuntut supaya manajer segera menyelesaikan masalah itu."),
            explanationId = "Bentuk subjunctive 'solve' tanpa '-s' setelah 'demand that...'. Sumber: English Grammar in Use - Fifth Edition, hlm. 68.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 68",
            vocabTags = listOf("demanded", "manager", "solve")
        )
    )
}
