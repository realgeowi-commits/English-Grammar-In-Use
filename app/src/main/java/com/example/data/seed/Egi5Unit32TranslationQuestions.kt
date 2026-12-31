package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 32 (Bagian 2 — Terjemahan) — English Grammar in Use - Fifth Edition, hlm. 64–65 & kunci hlm. 342.
 * must | mustn't | needn't
 * Berisi 15 Terjemahan Indonesia → Inggris + 15 Terjemahan Inggris → Indonesia = 30 soal.
 */
internal object Egi5Unit32TranslationQuestions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 15 TRANSLATE ID -> EN ---
        QuizQuestion(
            id = "egi5_u32_q31",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kita punya banyak waktu. Kita tidak perlu terburu-buru.",
            hint = "'plenty of time' dan 'needn't hurry' (tanpa 'to').",
            correctAnswer = "We have plenty of time. We needn't hurry.",
            acceptedAlternatives = listOf(
                "We have plenty of time. We don't need to hurry.",
                "We have plenty of time. We need not hurry."
            ),
            explanationId = "'needn't + V1' (tanpa 'to') sama dengan 'don't need to + V1'. Sumber: English Grammar in Use - Fifth Edition, hlm. 64.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 64",
            vocabTags = listOf("plenty of time", "needn't hurry")
        ),
        QuizQuestion(
            id = "egi5_u32_q32",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kamu tidak perlu memberi tahu Steve. Saya bisa memberitahunya sendiri.",
            hint = "'needn't tell Steve' + 'I can tell him myself'.",
            correctAnswer = "You needn't tell Steve. I can tell him myself.",
            acceptedAlternatives = listOf(
                "You don't need to tell Steve. I can tell him myself.",
                "You need not tell Steve. I can tell him myself."
            ),
            explanationId = "'needn't tell' berarti tidak perlu (berbeda dengan 'mustn't tell' = jangan/dilarang). Sumber: English Grammar in Use - Fifth Edition, hlm. 64.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 64",
            vocabTags = listOf("needn't tell", "myself")
        ),
        QuizQuestion(
            id = "egi5_u32_q33",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kamu tidak boleh memberi tahu Steve.",
            hint = "Larangan keras → 'mustn't tell Steve'.",
            correctAnswer = "You mustn't tell Steve.",
            acceptedAlternatives = listOf("You must not tell Steve."),
            explanationId = "'mustn't' berarti dilarang atau jangan lakukan. Sumber: English Grammar in Use - Fifth Edition, hlm. 64.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 64",
            vocabTags = listOf("mustn't tell", "Steve")
        ),
        QuizQuestion(
            id = "egi5_u32_q34",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Mereka sebenarnya tidak perlu memesan meja.",
            hint = "Sudah terlanjur memesan tapi sia-sia → 'needn't have reserved a table'.",
            correctAnswer = "They needn't have reserved a table.",
            acceptedAlternatives = listOf("They need not have reserved a table."),
            explanationId = "Gunakan 'needn't have + V3' untuk hal yang sudah dilakukan tetapi tidak perlu. Sumber: English Grammar in Use - Fifth Edition, hlm. 64.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 64",
            vocabTags = listOf("needn't have reserved", "table")
        ),
        QuizQuestion(
            id = "egi5_u32_q35",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Semuanya baik-baik saja. Kamu sebenarnya tidak perlu khawatir.",
            hint = "'Everything was OK.' + 'needn't have worried'.",
            correctAnswer = "Everything was OK. You needn't have worried.",
            acceptedAlternatives = listOf(
                "Everything was okay. You needn't have worried.",
                "Everything was OK. You need not have worried."
            ),
            explanationId = "'needn't have worried' = sudah terlanjur khawatir padahal tidak perlu. Sumber: English Grammar in Use - Fifth Edition, hlm. 64.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 64",
            vocabTags = listOf("everything was OK", "needn't have worried")
        ),
        QuizQuestion(
            id = "egi5_u32_q36",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia (laki-laki) tidak perlu bangun pagi, jadi dia memang tidak bangun pagi.",
            hint = "'didn't need to get up early, so he didn't'.",
            correctAnswer = "He didn't need to get up early, so he didn't.",
            acceptedAlternatives = listOf(
                "He didn't have to get up early, so he didn't.",
                "He did not need to get up early, so he didn't."
            ),
            explanationId = "Karena tidak dilakukan ('so he didn't'), gunakan 'didn't need to' / 'didn't have to'. Sumber: English Grammar in Use - Fifth Edition, hlm. 64.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 64",
            vocabTags = listOf("didn't need to", "get up early")
        ),
        QuizQuestion(
            id = "egi5_u32_q37",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Mengapa kamu tergesa-gesa? Kamu sebenarnya tidak perlu tergesa-gesa.",
            hint = "'Why did you rush?' + 'needn't have rushed'.",
            correctAnswer = "Why did you rush? You needn't have rushed.",
            acceptedAlternatives = listOf("Why did you rush? You need not have rushed."),
            explanationId = "Sudah terlanjur dilakukan tapi tidak perlu → 'needn't have rushed'. Sumber: English Grammar in Use - Fifth Edition, hlm. 65 & 342.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 65 & 342",
            vocabTags = listOf("rush", "needn't have rushed")
        ),
        QuizQuestion(
            id = "egi5_u32_q38",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kamu tadinya bisa santai saja.",
            hint = "Ungkapan 'could have taken your time'.",
            correctAnswer = "You could have taken your time.",
            acceptedAlternatives = listOf("You could've taken your time."),
            explanationId = "Kalimat lanjutan dari 'You needn't have rushed.' (kunci buku hlm. 65 & 342). Sumber: English Grammar in Use - Fifth Edition, hlm. 65 & 342.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 65 & 342",
            vocabTags = listOf("could have taken your time")
        ),
        QuizQuestion(
            id = "egi5_u32_q39",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Mereka sebenarnya tidak perlu menginap di hotel. Mereka tadinya bisa menginap bersama kami.",
            hint = "'needn't have stayed at a hotel' + 'could have stayed with us'.",
            correctAnswer = "They needn't have stayed at a hotel. They could have stayed with us.",
            acceptedAlternatives = listOf("They need not have stayed at a hotel. They could've stayed with us."),
            explanationId = "Kombinasi 'needn't have done' dan 'could have done' (hlm. 65 & 342). Sumber: English Grammar in Use - Fifth Edition, hlm. 65 & 342.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 65 & 342",
            vocabTags = listOf("needn't have stayed", "hotel", "could have stayed")
        ),
        QuizQuestion(
            id = "egi5_u32_q40",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kamu tidak perlu berteriak. Saya bisa mendengarmu dengan sangat jelas.",
            hint = "'needn't shout' + 'I can hear you perfectly'.",
            correctAnswer = "You needn't shout. I can hear you perfectly.",
            acceptedAlternatives = listOf(
                "You don't need to shout. I can hear you perfectly.",
                "You need not shout. I can hear you perfectly."
            ),
            explanationId = "Gunakan 'needn't + V1' (tanpa 'to'): 'You needn't shout.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 65 & 342.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 65 & 342",
            vocabTags = listOf("needn't shout", "perfectly")
        ),
        QuizQuestion(
            id = "egi5_u32_q41",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya tidak perlu keluar, jadi saya tinggal di rumah.",
            hint = "'didn't need to go out, so I stayed at home'.",
            correctAnswer = "I didn't need to go out, so I stayed at home.",
            acceptedAlternatives = listOf(
                "I didn't have to go out, so I stayed at home.",
                "I did not need to go out, so I stayed at home."
            ),
            explanationId = "Karena memang tidak dilakukan ('so I stayed at home'), gunakan 'didn't need to' / 'didn't have to'. Sumber: English Grammar in Use - Fifth Edition, hlm. 65 & 342.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 65 & 342",
            vocabTags = listOf("didn't need to go out", "stayed at home")
        ),
        QuizQuestion(
            id = "egi5_u32_q42",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia (laki-laki) tidak perlu terburu-buru.",
            hint = "Pakai 'doesn't need to hurry' atau 'needn't hurry'.",
            correctAnswer = "He doesn't need to hurry.",
            acceptedAlternatives = listOf("He needn't hurry.", "He does not need to hurry."),
            explanationId = "'He doesn't need to hurry.' setara dengan 'He needn't hurry.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 64.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 64",
            vocabTags = listOf("doesn't need to", "hurry")
        ),
        QuizQuestion(
            id = "egi5_u32_q43",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya sebenarnya tidak perlu membeli begitu banyak makanan.",
            hint = "Sudah terlanjur membeli → 'needn't have bought so much food'.",
            correctAnswer = "I needn't have bought so much food.",
            acceptedAlternatives = listOf("I need not have bought so much food."),
            explanationId = "Gunakan 'needn't have + V3' ('bought') untuk tindakan lampau yang sia-sia. Sumber: English Grammar in Use - Fifth Edition, hlm. 64.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 64",
            vocabTags = listOf("needn't have bought", "food")
        ),
        QuizQuestion(
            id = "egi5_u32_q44",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia (perempuan) sebenarnya tidak perlu membawa payung.",
            hint = "Sudah terlanjur membawa → 'needn't have brought an umbrella'.",
            correctAnswer = "She needn't have brought an umbrella.",
            acceptedAlternatives = listOf("She need not have brought an umbrella."),
            explanationId = "'needn't have brought' menunjukkan payung dibawa padahal tidak hujan. Sumber: English Grammar in Use - Fifth Edition, hlm. 64.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 64",
            vocabTags = listOf("needn't have brought", "umbrella")
        ),
        QuizQuestion(
            id = "egi5_u32_q45",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kita tidak boleh lupa mengunci pintu.",
            hint = "Larangan keras → 'mustn't forget to lock the door'.",
            correctAnswer = "We mustn't forget to lock the door.",
            acceptedAlternatives = listOf("We must not forget to lock the door."),
            explanationId = "Gunakan 'mustn't' untuk hal yang tidak boleh/jangan dilakukan. Sumber: English Grammar in Use - Fifth Edition, hlm. 64.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 64",
            vocabTags = listOf("mustn't forget", "lock the door")
        ),

        // --- 15 TRANSLATE EN -> ID ---
        QuizQuestion(
            id = "egi5_u32_q46",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "We have plenty of time. We needn't hurry.",
            hint = "'plenty of time' = banyak waktu, 'needn't' = tidak perlu.",
            correctAnswer = "Kita punya banyak waktu. Kita tidak perlu terburu-buru.",
            acceptedAlternatives = listOf("Kami punya banyak waktu. Kami tidak perlu terburu-buru."),
            explanationId = "'needn't + V1' berarti tidak perlu dilakukan. Sumber: English Grammar in Use - Fifth Edition, hlm. 64.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 64",
            vocabTags = listOf("plenty of time", "needn't hurry")
        ),
        QuizQuestion(
            id = "egi5_u32_q47",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "You needn't tell Steve. I can tell him myself.",
            hint = "'needn't tell' = tidak perlu memberi tahu.",
            correctAnswer = "Kamu tidak perlu memberi tahu Steve. Saya bisa memberitahunya sendiri.",
            acceptedAlternatives = listOf("Anda tidak perlu memberi tahu Steve. Saya bisa mengatakannya sendiri."),
            explanationId = "'needn't' berarti tidak perlu (bukan dilarang). Sumber: English Grammar in Use - Fifth Edition, hlm. 64.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 64",
            vocabTags = listOf("needn't tell", "myself")
        ),
        QuizQuestion(
            id = "egi5_u32_q48",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "You mustn't tell Steve.",
            hint = "'mustn't' = dilarang / jangan.",
            correctAnswer = "Kamu tidak boleh memberi tahu Steve.",
            acceptedAlternatives = listOf("Jangan beri tahu Steve.", "Kamu dilarang memberi tahu Steve."),
            explanationId = "'mustn't' menyatakan larangan keras. Sumber: English Grammar in Use - Fifth Edition, hlm. 64.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 64",
            vocabTags = listOf("mustn't tell")
        ),
        QuizQuestion(
            id = "egi5_u32_q49",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Paul and Sarah reserved a table, but the restaurant was empty. They needn't have reserved a table.",
            hint = "'reserved' = memesan, 'needn't have reserved' = sebenarnya tidak perlu memesan.",
            correctAnswer = "Paul dan Sarah memesan meja, tetapi restorannya kosong. Mereka sebenarnya tidak perlu memesan meja.",
            acceptedAlternatives = listOf("Paul dan Sarah memesan meja, tapi restorannya sepi. Mereka sebenarnya tidak perlu memesannya."),
            explanationId = "'needn't have + V3' menyatakan hal lampau yang sudah dilakukan tapi sia-sia. Sumber: English Grammar in Use - Fifth Edition, hlm. 64.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 64",
            vocabTags = listOf("reserved", "empty", "needn't have reserved")
        ),
        QuizQuestion(
            id = "egi5_u32_q50",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Everything was OK. You needn't have worried.",
            hint = "'needn't have worried' = sebenarnya tidak perlu khawatir.",
            correctAnswer = "Semuanya baik-baik saja. Kamu sebenarnya tidak perlu khawatir.",
            acceptedAlternatives = listOf("Semuanya baik-baik saja. Kamu tidak perlu khawatir tadi."),
            explanationId = "'needn't have worried' dipakai karena khawatirnya sudah terlanjur terjadi padahal tidak perlu. Sumber: English Grammar in Use - Fifth Edition, hlm. 64.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 64",
            vocabTags = listOf("OK", "needn't have worried")
        ),
        QuizQuestion(
            id = "egi5_u32_q51",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "He didn't need to get up early, so he didn't.",
            hint = "'didn't need to' = tidak perlu (dan memang tidak dilakukan).",
            correctAnswer = "Dia tidak perlu bangun pagi, jadi dia memang tidak bangun pagi.",
            acceptedAlternatives = listOf("Dia tidak perlu bangun awal, jadi dia tidak melakukannya."),
            explanationId = "Berbeda dari 'needn't have done', di sini tindakannya memang tidak dilakukan. Sumber: English Grammar in Use - Fifth Edition, hlm. 64.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 64",
            vocabTags = listOf("didn't need to", "get up early")
        ),
        QuizQuestion(
            id = "egi5_u32_q52",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Why did you rush? You needn't have rushed. You could have taken your time.",
            hint = "'rush' = tergesa-gesa, 'taken your time' = santai saja.",
            correctAnswer = "Mengapa kamu tergesa-gesa? Kamu sebenarnya tidak perlu tergesa-gesa. Kamu tadinya bisa santai saja.",
            acceptedAlternatives = listOf("Kenapa kamu buru-buru? Kamu tidak perlu buru-buru. Kamu bisa saja santai."),
            explanationId = "'needn't have rushed' diikuti alternatif 'could have taken your time'. Sumber: English Grammar in Use - Fifth Edition, hlm. 65 & 342.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 65 & 342",
            vocabTags = listOf("rush", "taken your time")
        ),
        QuizQuestion(
            id = "egi5_u32_q53",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Why did they stay at a hotel? They needn't have stayed at a hotel. They could have stayed with us.",
            hint = "'needn't have stayed' = sebenarnya tidak perlu menginap.",
            correctAnswer = "Mengapa mereka menginap di hotel? Mereka sebenarnya tidak perlu menginap di hotel. Mereka tadinya bisa menginap bersama kami.",
            acceptedAlternatives = listOf("Kenapa mereka tinggal di hotel? Mereka sebenarnya tidak perlu di hotel. Mereka bisa saja menginap dengan kami."),
            explanationId = "'needn't have stayed' menunjukkan pilihan hotel itu sebenarnya tidak perlu. Sumber: English Grammar in Use - Fifth Edition, hlm. 65 & 342.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 65 & 342",
            vocabTags = listOf("hotel", "needn't have stayed")
        ),
        QuizQuestion(
            id = "egi5_u32_q54",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "You needn't shout. I can hear you perfectly.",
            hint = "'shout' = berteriak, 'perfectly' = sangat jelas.",
            correctAnswer = "Kamu tidak perlu berteriak. Saya bisa mendengarmu dengan sangat jelas.",
            acceptedAlternatives = listOf("Anda tidak perlu berteriak. Saya bisa mendengar Anda dengan jelas."),
            explanationId = "'needn't shout' berarti tidak perlu berteriak sekarang. Sumber: English Grammar in Use - Fifth Edition, hlm. 65 & 342.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 65 & 342",
            vocabTags = listOf("shout", "perfectly")
        ),
        QuizQuestion(
            id = "egi5_u32_q55",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I didn't need to go out, so I stayed at home.",
            hint = "'go out' = keluar, 'stayed at home' = tinggal di rumah.",
            correctAnswer = "Saya tidak perlu keluar, jadi saya tinggal di rumah.",
            acceptedAlternatives = listOf("Aku tidak perlu keluar rumah, jadi aku di rumah saja."),
            explanationId = "'didn't need to' dipakai saat tindakan memang tidak perlu dan tidak dilakukan. Sumber: English Grammar in Use - Fifth Edition, hlm. 65 & 342.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 65 & 342",
            vocabTags = listOf("didn't need to", "stayed at home")
        ),
        QuizQuestion(
            id = "egi5_u32_q56",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "He doesn't need to hurry.",
            hint = "'doesn't need to' = 'needn't' = tidak perlu.",
            correctAnswer = "Dia tidak perlu terburu-buru.",
            acceptedAlternatives = listOf("Dia (laki-laki) tidak perlu buru-buru."),
            explanationId = "'doesn't need to' adalah padanan 'needn't'. Sumber: English Grammar in Use - Fifth Edition, hlm. 64.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 64",
            vocabTags = listOf("doesn't need to", "hurry")
        ),
        QuizQuestion(
            id = "egi5_u32_q57",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "You needn't wash those tomatoes. They've already been washed.",
            hint = "'already been washed' = sudah dicuci.",
            correctAnswer = "Kamu tidak perlu mencuci tomat-tomat itu. Semuanya sudah dicuci.",
            acceptedAlternatives = listOf("Kamu tidak perlu mencuci tomat itu. Sudah dicuci."),
            explanationId = "'needn't wash' menyatakan tindakan itu tidak diperlukan. Sumber: English Grammar in Use - Fifth Edition, hlm. 64.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 64",
            vocabTags = listOf("wash", "tomatoes")
        ),
        QuizQuestion(
            id = "egi5_u32_q58",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I needn't have bought so much food.",
            hint = "'needn't have bought' = sebenarnya tidak perlu membeli.",
            correctAnswer = "Saya sebenarnya tidak perlu membeli begitu banyak makanan.",
            acceptedAlternatives = listOf("Aku seharusnya tidak perlu membeli makanan sebanyak itu."),
            explanationId = "'needn't have bought' menyatakan makanan sudah terlanjur dibeli tapi berlebihan/sia-sia. Sumber: English Grammar in Use - Fifth Edition, hlm. 64.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 64",
            vocabTags = listOf("needn't have bought", "food")
        ),
        QuizQuestion(
            id = "egi5_u32_q59",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "It started raining, so I didn't have to water the garden.",
            hint = "'water the garden' = menyiram kebun.",
            correctAnswer = "Hujan mulai turun, jadi saya tidak perlu menyiram kebun.",
            acceptedAlternatives = listOf("Mulai hujan, jadi aku tidak harus menyiram taman."),
            explanationId = "'didn't have to' bermakna mirip 'didn't need to'. Sumber: English Grammar in Use - Fifth Edition, hlm. 64.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 64",
            vocabTags = listOf("raining", "didn't have to", "garden")
        ),
        QuizQuestion(
            id = "egi5_u32_q60",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 32,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "We mustn't forget to lock the door.",
            hint = "'lock the door' = mengunci pintu.",
            correctAnswer = "Kita tidak boleh lupa mengunci pintu.",
            acceptedAlternatives = listOf("Kami jangan sampai lupa mengunci pintu."),
            explanationId = "'mustn't' berarti larangan / jangan dilakukan. Sumber: English Grammar in Use - Fifth Edition, hlm. 64.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 64",
            vocabTags = listOf("mustn't", "lock the door")
        )
    )
}
