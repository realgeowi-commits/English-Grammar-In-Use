package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 17 (Bagian 2 — Terjemahan) — English Grammar in Use (Fifth Edition), hlm. 34–35 & kunci hlm. 339.
 * have and have got
 * Berisi 15 Terjemahan Indonesia → Inggris + 15 Terjemahan Inggris → Indonesia = 30 soal.
 */
internal object Egi5Unit17TranslationQuestions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 15 TRANSLATE ID -> EN ---
        QuizQuestion(
            id = "egi5_u17_q31",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Mereka punya mobil baru.",
            hint = "Gunakan 'have' atau ''ve got'.",
            correctAnswer = "They have a new car.",
            acceptedAlternatives = listOf("They've got a new car.", "They have got a new car.", "They have a new car"),
            explanationId = "Kepemilikan di present dapat memakai 'have' atau 'have got' tanpa perbedaan makna. Sumber: English Grammar in Use - Fifth Edition, hlm. 34.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 34",
            vocabTags = listOf("have", "new car")
        ),
        QuizQuestion(
            id = "egi5_u17_q32",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Lisa punya dua saudara laki-laki.",
            hint = "Subjek 'Lisa' → 'has' atau 'has got'.",
            correctAnswer = "Lisa has two brothers.",
            acceptedAlternatives = listOf("Lisa has got two brothers.", "Lisa's got two brothers."),
            explanationId = "Untuk hubungan keluarga dengan subjek tunggal 'Lisa', gunakan 'has' atau 'has got'. Sumber: English Grammar in Use - Fifth Edition, hlm. 34.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 34",
            vocabTags = listOf("has got", "brothers")
        ),
        QuizQuestion(
            id = "egi5_u17_q33",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya sakit kepala.",
            hint = "Gunakan 'I have a headache.' atau 'I've got a headache.'.",
            correctAnswer = "I have a headache.",
            acceptedAlternatives = listOf("I've got a headache.", "I have got a headache."),
            explanationId = "Untuk kondisi penyakit ringan seperti sakit kepala, gunakan 'have' atau 'have got' (bukan 'I'm having'). Sumber: English Grammar in Use - Fifth Edition, hlm. 34.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 34",
            vocabTags = listOf("headache", "have got")
        ),
        QuizQuestion(
            id = "egi5_u17_q34",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Lisa punya rambut panjang waktu dia masih kecil.",
            hint = "Masa lampau → gunakan 'had' (tanpa got).",
            correctAnswer = "Lisa had long hair when she was a child.",
            acceptedAlternatives = listOf("Lisa had long hair when she was young."),
            explanationId = "Kepemilikan/ciri di masa lampau memakai 'had' tanpa 'got'. Sumber: English Grammar in Use - Fifth Edition, hlm. 34.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 34",
            vocabTags = listOf("had", "long hair")
        ),
        QuizQuestion(
            id = "egi5_u17_q35",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Apakah kamu punya pertanyaan?",
            hint = "Gunakan 'Do you have ... ?' atau 'Have you got ... ?'.",
            correctAnswer = "Do you have any questions?",
            acceptedAlternatives = listOf("Have you got any questions?", "Have you any questions?"),
            explanationId = "Dalam kalimat tanya present, gunakan 'Do you have any questions?' atau 'Have you got any questions?'. Sumber: English Grammar in Use - Fifth Edition, hlm. 34.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 34",
            vocabTags = listOf("do you have", "questions")
        ),
        QuizQuestion(
            id = "egi5_u17_q36",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya tidak punya pertanyaan.",
            hint = "Gunakan 'I don't have' atau 'I haven't got'.",
            correctAnswer = "I don't have any questions.",
            acceptedAlternatives = listOf("I haven't got any questions.", "I do not have any questions."),
            explanationId = "Kalimat negatif present untuk kepemilikan: 'I don't have any questions.' atau 'I haven't got any questions.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 34.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 34",
            vocabTags = listOf("don't have", "haven't got")
        ),
        QuizQuestion(
            id = "egi5_u17_q37",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya tidak membawa ponsel saya, jadi saya tidak bisa meneleponmu.",
            hint = "Past simple negatif: 'I didn't have my phone'.",
            correctAnswer = "I didn't have my phone, so I couldn't call you.",
            acceptedAlternatives = listOf(
                "I did not have my phone, so I could not call you.",
                "I didn't have my phone so I couldn't call you"
            ),
            explanationId = "Untuk masa lampau negatif gunakan 'didn't have' (bukan 'hadn't got'). Sumber: English Grammar in Use - Fifth Edition, hlm. 34.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 34",
            vocabTags = listOf("didn't have", "phone")
        ),
        QuizQuestion(
            id = "egi5_u17_q38",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia tidak bisa masuk ke rumah. Dia tidak punya kunci.",
            hint = "Past simple negatif: 'She didn't have a key.'.",
            correctAnswer = "She couldn't get into the house. She didn't have a key.",
            acceptedAlternatives = listOf(
                "She could not get into the house. She did not have a key.",
                "She couldn't enter the house. She didn't have a key."
            ),
            explanationId = "Kejadian masa lampau 'couldn't get into' diikuti oleh 'She didn't have a key.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 35 & 339.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 35 & 339",
            vocabTags = listOf("key", "didn't have")
        ),
        QuizQuestion(
            id = "egi5_u17_q39",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Jack tidak punya mobil.",
            hint = "Gunakan 'doesn't have' atau 'hasn't got'.",
            correctAnswer = "Jack doesn't have a car.",
            acceptedAlternatives = listOf("Jack hasn't got a car.", "Jack does not have a car."),
            explanationId = "Untuk subjek orang ketiga tunggal 'Jack', kedua bentuk 'doesn't have' dan 'hasn't got' benar. Sumber: English Grammar in Use - Fifth Edition, hlm. 35 & 339.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 35 & 339",
            vocabTags = listOf("doesn't have", "hasn't got")
        ),
        QuizQuestion(
            id = "egi5_u17_q40",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kadang-kadang saya makan roti lapis untuk makan siang saya.",
            hint = "Tindakan makan memakai 'have' (BUKAN 'have got').",
            correctAnswer = "Sometimes I have a sandwich for my lunch.",
            acceptedAlternatives = listOf("Sometimes I have a sandwich for lunch."),
            explanationId = "Untuk makna makan, wajib memakai 'have' saja (tanpa 'got'). Sumber: English Grammar in Use - Fifth Edition, hlm. 34.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 34",
            vocabTags = listOf("sandwich", "lunch", "have")
        ),
        QuizQuestion(
            id = "egi5_u17_q41",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kami sedang menikmati waktu yang sangat menyenangkan.",
            hint = "Ungkapan pengalaman 'have a great time' dalam bentuk continuous.",
            correctAnswer = "We're having a great time.",
            acceptedAlternatives = listOf("We are having a great time.", "We're having a good time.", "We are having a good time."),
            explanationId = "Untuk pengalaman seperti 'have a great time', bentuk continuous boleh dipakai. Sumber: English Grammar in Use - Fifth Edition, hlm. 34.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 34",
            vocabTags = listOf("great time", "continuous")
        ),
        QuizQuestion(
            id = "egi5_u17_q42",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya biasanya tidak sarapan besar.",
            hint = "Gunakan 'I don't usually have a big breakfast.'.",
            correctAnswer = "I don't usually have a big breakfast.",
            acceptedAlternatives = listOf("I do not usually have a big breakfast."),
            explanationId = "Kalimat negatif kebiasaan makan selalu memakai 'don't have' (tanpa got). Sumber: English Grammar in Use - Fifth Edition, hlm. 34.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 34",
            vocabTags = listOf("breakfast", "don't have")
        ),
        QuizQuestion(
            id = "egi5_u17_q43",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Seberapa sering kamu mandi?",
            hint = "Gunakan 'How often do you have a shower?'.",
            correctAnswer = "How often do you have a shower?",
            acceptedAlternatives = listOf("How often do you take a shower?"),
            explanationId = "Pertanyaan kebiasaan mandi memakai 'do' + 'have a shower' (bukan 'have you got'). Sumber: English Grammar in Use - Fifth Edition, hlm. 35 & 339.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 35 & 339",
            vocabTags = listOf("shower", "how often")
        ),
        QuizQuestion(
            id = "egi5_u17_q44",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Bisakah kamu melihatnya sebentar untuk saya?",
            hint = "Gunakan ungkapan 'have a look at it'.",
            correctAnswer = "Can you have a look at it for me?",
            acceptedAlternatives = listOf("Could you have a look at it for me?"),
            explanationId = "'Have a look at something' adalah ungkapan tindakan tetap yang memakai 'have' (tanpa got). Sumber: English Grammar in Use - Fifth Edition, hlm. 35 & 339.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 35 & 339",
            vocabTags = listOf("have a look")
        ),
        QuizQuestion(
            id = "egi5_u17_q45",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya sedang mandi ketika lampu tiba-tiba padam.",
            hint = "Gunakan past continuous 'I was having a shower'.",
            correctAnswer = "I was having a shower when the light went out suddenly.",
            acceptedAlternatives = listOf("I was having a shower when the lights went out suddenly."),
            explanationId = "Karena 'have a shower' adalah tindakan, gunakan past continuous 'was having a shower' ketika aktivitas lain memotongnya. Sumber: English Grammar in Use - Fifth Edition, hlm. 35 & 339.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 35 & 339",
            vocabTags = listOf("was having", "shower")
        ),

        // --- 15 TRANSLATE EN -> ID ---
        QuizQuestion(
            id = "egi5_u17_q46",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "They've got a new car.",
            hint = "'have got' = mempunyai / punya.",
            correctAnswer = "Mereka punya mobil baru.",
            acceptedAlternatives = listOf("Mereka mempunyai mobil baru.", "Mereka memiliki mobil baru."),
            explanationId = "'They've got' sama artinya dengan 'They have' untuk menyatakan kepemilikan. Sumber: English Grammar in Use - Fifth Edition, hlm. 34.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 34",
            vocabTags = listOf("have got", "new car")
        ),
        QuizQuestion(
            id = "egi5_u17_q47",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "We're enjoying our holiday. We've got a nice room in the hotel.",
            hint = "'a nice room' = kamar yang bagus.",
            correctAnswer = "Kami sedang menikmati liburan kami. Kami punya kamar yang bagus di hotel.",
            acceptedAlternatives = listOf(
                "Kami menikmati liburan kami. Kami memiliki kamar yang bagus di hotel.",
                "Kami sedang menikmati liburan. Kami punya kamar yang nyaman di hotel."
            ),
            explanationId = "Perhatikan kontras: 'enjoying' boleh continuous, tetapi 'have got' (kepemilikan kamar) tidak memakai bentuk continuous. Sumber: English Grammar in Use - Fifth Edition, hlm. 34.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 34",
            vocabTags = listOf("holiday", "nice room")
        ),
        QuizQuestion(
            id = "egi5_u17_q48",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Did you have a car when you were living in Paris?",
            hint = "Pertanyaan kepemilikan di masa lalu.",
            correctAnswer = "Apakah kamu punya mobil saat kamu tinggal di Paris?",
            acceptedAlternatives = listOf(
                "Apakah kamu memiliki mobil ketika kamu tinggal di Paris?",
                "Apakah kamu punya mobil waktu tinggal di Paris?"
            ),
            explanationId = "'Did you have' dipakai untuk menanyakan kepemilikan pada masa lampau. Sumber: English Grammar in Use - Fifth Edition, hlm. 34.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 34",
            vocabTags = listOf("did you have", "Paris")
        ),
        QuizQuestion(
            id = "egi5_u17_q49",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Lisa had long hair, didn't she?",
            hint = "Akhiran ', didn't she?' = bukan / ya kan?",
            correctAnswer = "Lisa dulu punya rambut panjang, bukan?",
            acceptedAlternatives = listOf(
                "Lisa mempunyai rambut panjang, bukan?",
                "Lisa dulu berambut panjang, kan?"
            ),
            explanationId = "Question tag 'didn't she?' digunakan setelah past simple 'had'. Sumber: English Grammar in Use - Fifth Edition, hlm. 34.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 34",
            vocabTags = listOf("had", "question tag")
        ),
        QuizQuestion(
            id = "egi5_u17_q50",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "They don't have any money.",
            hint = "Kalimat negatif kepemilikan.",
            correctAnswer = "Mereka tidak punya uang.",
            acceptedAlternatives = listOf("Mereka tidak memiliki uang.", "Mereka tidak mempunyai uang."),
            explanationId = "'They don't have any money.' sama artinya dengan 'They haven't got any money.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 35 & 339.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 35 & 339",
            vocabTags = listOf("don't have", "money")
        ),
        QuizQuestion(
            id = "egi5_u17_q51",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "We got wet in the rain yesterday. We didn't have an umbrella.",
            hint = "'got wet' = kehujanan / basah kuyup.",
            correctAnswer = "Kami basah kehujanan kemarin. Kami tidak punya payung.",
            acceptedAlternatives = listOf(
                "Kami kehujanan kemarin. Kami tidak membawa payung.",
                "Kami basah terkena hujan kemarin. Kami tidak memiliki payung."
            ),
            explanationId = "Karena 'yesterday', kalimat negatif kepemilikan memakai 'didn't have'. Sumber: English Grammar in Use - Fifth Edition, hlm. 35 & 339.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 35 & 339",
            vocabTags = listOf("umbrella", "got wet")
        ),
        QuizQuestion(
            id = "egi5_u17_q52",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I haven't got the remote control.",
            hint = "'haven't got' = tidak memegang / tidak punya.",
            correctAnswer = "Saya tidak punya remote control-nya.",
            acceptedAlternatives = listOf(
                "Remote control-nya tidak ada pada saya.",
                "Saya tidak memegang remote control."
            ),
            explanationId = "'I haven't got it.' setara dengan 'I don't have it.' untuk kepemilikan saat ini. Sumber: English Grammar in Use - Fifth Edition, hlm. 35 & 339.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 35 & 339",
            vocabTags = listOf("haven't got", "remote control")
        ),
        QuizQuestion(
            id = "egi5_u17_q53",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Are you feeling OK? No, I've got a cold.",
            hint = "'a cold' = flu / pilek.",
            correctAnswer = "Apakah kamu merasa baik-baik saja? Tidak, saya sedang pilek.",
            acceptedAlternatives = listOf(
                "Apakah kamu baik-baik saja? Tidak, saya kena flu.",
                "Kamu merasa sehat? Tidak, saya sakit flu."
            ),
            explanationId = "'I've got a cold' sama artinya dengan 'I have a cold' untuk kondisi kesehatan saat ini. Sumber: English Grammar in Use - Fifth Edition, hlm. 35 & 339.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 35 & 339",
            vocabTags = listOf("cold", "feeling OK")
        ),
        QuizQuestion(
            id = "egi5_u17_q54",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "'Where's Mark?' 'He's having a shower.'",
            hint = "'having a shower' = sedang mandi.",
            correctAnswer = "'Di mana Mark?' 'Dia sedang mandi.'",
            acceptedAlternatives = listOf("Di mana Mark? Dia sedang mandi.", "Di mana Mark? Ia sedang mandi."),
            explanationId = "Untuk tindakan seperti mandi ('have a shower'), bentuk continuous 'is having' dipakai untuk aksi yang sedang berlangsung sekarang. Sumber: English Grammar in Use - Fifth Edition, hlm. 34.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 34",
            vocabTags = listOf("having a shower")
        ),
        QuizQuestion(
            id = "egi5_u17_q55",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I've got some sandwiches. Would you like one?",
            hint = "Di sini 'have got' berarti memiliki, bukan sedang makan.",
            correctAnswer = "Saya punya beberapa roti lapis. Mau satu?",
            acceptedAlternatives = listOf(
                "Saya punya beberapa sandwich. Apakah kamu mau satu?",
                "Saya memiliki beberapa roti lapis. Mau satu?"
            ),
            explanationId = "Bandingkan: 'I've got some sandwiches' (= saya punya) vs 'I have a sandwich for lunch' (= saya makan). Sumber: English Grammar in Use - Fifth Edition, hlm. 34.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 34",
            vocabTags = listOf("sandwiches", "have got")
        ),
        QuizQuestion(
            id = "egi5_u17_q56",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Did you have trouble finding somewhere to stay?",
            hint = "'have trouble' = mengalami kesulitan.",
            correctAnswer = "Apakah kamu kesulitan menemukan tempat menginap?",
            acceptedAlternatives = listOf(
                "Apakah kamu mengalami kesulitan mencari tempat untuk menginap?",
                "Apa kamu susah menemukan tempat menginap?"
            ),
            explanationId = "'Have trouble + -ing' adalah ungkapan pengalaman sehingga kalimat tanyanya memakai 'Did you have ... ?'. Sumber: English Grammar in Use - Fifth Edition, hlm. 34.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 34",
            vocabTags = listOf("trouble", "somewhere to stay")
        ),
        QuizQuestion(
            id = "egi5_u17_q57",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "David starts work at 8 o'clock and has a break at 10.30.",
            hint = "'has a break' = beristirahat.",
            correctAnswer = "David mulai bekerja pukul 8 dan beristirahat pukul 10.30.",
            acceptedAlternatives = listOf(
                "David mulai kerja jam 8 dan istirahat jam 10.30.",
                "David mulai bekerja jam 8 dan mengambil istirahat pukul 10.30."
            ),
            explanationId = "'Have a break' adalah ungkapan tindakan sehingga wajib memakai 'has' (bukan 'has got'). Sumber: English Grammar in Use - Fifth Edition, hlm. 35 & 339.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 35 & 339",
            vocabTags = listOf("break", "starts work")
        ),
        QuizQuestion(
            id = "egi5_u17_q58",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "We had a party last week.",
            hint = "'had a party' = mengadakan pesta.",
            correctAnswer = "Kami mengadakan pesta minggu lalu.",
            acceptedAlternatives = listOf("Kami berpesta minggu lalu.", "Kami membuat pesta minggu lalu."),
            explanationId = "'Have a party' di masa lampau ditulis 'had a party' tanpa 'got'. Sumber: English Grammar in Use - Fifth Edition, hlm. 35 & 339.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 35 & 339",
            vocabTags = listOf("party", "last week")
        ),
        QuizQuestion(
            id = "egi5_u17_q59",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Did you have trouble finding the book you wanted?",
            hint = "'the book you wanted' = buku yang kamu inginkan.",
            correctAnswer = "Apakah kamu kesulitan menemukan buku yang kamu inginkan?",
            acceptedAlternatives = listOf(
                "Apakah kamu mengalami kesulitan mencari buku yang kamu mau?",
                "Apa kamu kesusahan menemukan buku yang kamu cari?"
            ),
            explanationId = "'Have trouble' memakai 'did' pada pertanyaan masa lampau. Sumber: English Grammar in Use - Fifth Edition, hlm. 35 & 339.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 35 & 339",
            vocabTags = listOf("trouble", "book")
        ),
        QuizQuestion(
            id = "egi5_u17_q60",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 17,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Suzanne had a baby a few weeks ago.",
            hint = "'have a baby' = melahirkan bayi.",
            correctAnswer = "Suzanne melahirkan bayi beberapa minggu yang lalu.",
            acceptedAlternatives = listOf(
                "Suzanne melahirkan seorang bayi beberapa minggu lalu.",
                "Suzanne baru melahirkan beberapa minggu yang lalu."
            ),
            explanationId = "'Have a baby' adalah ungkapan khusus yang berarti 'melahirkan', dan tidak boleh memakai 'have got'. Sumber: English Grammar in Use - Fifth Edition, hlm. 35 & 339.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 35 & 339",
            vocabTags = listOf("have a baby", "a few weeks ago")
        )
    )
}
