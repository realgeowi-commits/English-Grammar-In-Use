package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 20 (Bagian 2 — Terjemahan) — English Grammar in Use (Fifth Edition), hlm. 40–41 & kunci hlm. 340.
 * I'm going to (do)
 * Berisi 15 Terjemahan Indonesia → Inggris + 15 Terjemahan Inggris → Indonesia = 30 soal.
 */
internal object Egi5Unit20TranslationQuestions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 15 TRANSLATE ID -> EN ---
        QuizQuestion(
            id = "egi5_u20_q31",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia akan membeli mobil baru.",
            hint = "Sudah memutuskan dan berniat → 'She's going to buy ...'.",
            correctAnswer = "She's going to buy a new car.",
            acceptedAlternatives = listOf("She is going to buy a new car."),
            explanationId = "Gunakan 'going to' untuk menyatakan niat atau keputusan yang sudah dibuat. Sumber: English Grammar in Use - Fifth Edition, hlm. 40.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 40",
            vocabTags = listOf("going to buy", "new car")
        ),
        QuizQuestion(
            id = "egi5_u20_q32",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Keju ini baunya mengerikan. Saya tidak akan memakannya.",
            hint = "Gunakan 'I'm not going to eat it.'.",
            correctAnswer = "This cheese smells horrible. I'm not going to eat it.",
            acceptedAlternatives = listOf(
                "This cheese smells horrible. I am not going to eat it.",
                "This cheese smells terrible. I'm not going to eat it."
            ),
            explanationId = "Bentuk negatif 'going to' menunjukkan keputusan untuk tidak melakukan sesuatu. Sumber: English Grammar in Use - Fifth Edition, hlm. 40.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 40",
            vocabTags = listOf("cheese", "smells horrible", "not going to eat")
        ),
        QuizQuestion(
            id = "egi5_u20_q33",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya berangkat minggu depan. Saya sudah memesan penerbangan saya.",
            hint = "Sudah diatur pasti → present continuous ('I'm leaving ...').",
            correctAnswer = "I'm leaving next week. I've booked my flight.",
            acceptedAlternatives = listOf(
                "I am leaving next week. I have booked my flight.",
                "I'm leaving next week. I have booked my flight."
            ),
            explanationId = "Karena tiket sudah dipesan, gunakan 'I'm leaving' (rencana sudah diatur pasti). Sumber: English Grammar in Use - Fifth Edition, hlm. 40.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 40",
            vocabTags = listOf("leaving", "booked my flight")
        ),
        QuizQuestion(
            id = "egi5_u20_q34",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Ya, saya tahu. Saya akan membersihkannya.",
            hint = "Niat pribadi → 'I'm going to clean them.'.",
            correctAnswer = "Yes, I know. I'm going to clean them.",
            acceptedAlternatives = listOf(
                "Yes, I know. I am going to clean them.",
                "Yes, I know. I'm going to clean it."
            ),
            explanationId = "Niat yang sudah diputuskan memakai 'I'm going to clean ...'. Sumber: English Grammar in Use - Fifth Edition, hlm. 40.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 40",
            vocabTags = listOf("going to clean", "intention")
        ),
        QuizQuestion(
            id = "egi5_u20_q35",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Lihat awan hitam itu! Akan segera hujan.",
            hint = "Prediksi dari bukti sekarang → 'It's going to rain.'.",
            correctAnswer = "Look at those black clouds! It's going to rain.",
            acceptedAlternatives = listOf(
                "Look at those black clouds! It is going to rain.",
                "Look at those dark clouds! It's going to rain."
            ),
            explanationId = "Gunakan 'going to' untuk memprediksi sesuatu dari tanda yang terlihat sekarang. Sumber: English Grammar in Use - Fifth Edition, hlm. 40.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 40",
            vocabTags = listOf("black clouds", "going to rain")
        ),
        QuizQuestion(
            id = "egi5_u20_q36",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia akan menabrak dinding itu.",
            hint = "Prediksi kejadian segera → 'He is going to walk into the wall.'.",
            correctAnswer = "He is going to walk into the wall.",
            acceptedAlternatives = listOf("He's going to walk into the wall."),
            explanationId = "Prediksi dari situasi yang terlihat saat ini memakai 'going to'. Sumber: English Grammar in Use - Fifth Edition, hlm. 40.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 40",
            vocabTags = listOf("walk into the wall", "prediction")
        ),
        QuizQuestion(
            id = "egi5_u20_q37",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kami tadinya akan bepergian naik kereta, tetapi kemudian kami memutuskan menyetir saja.",
            hint = "Niat masa lalu yang batal → 'We were going to travel by train, ...'.",
            correctAnswer = "We were going to travel by train, but then we decided to drive instead.",
            acceptedAlternatives = listOf("We were going to travel by train, but we decided to drive instead."),
            explanationId = "Gunakan 'were going to' untuk rencana masa lalu yang akhirnya batal. Sumber: English Grammar in Use - Fifth Edition, hlm. 40.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 40",
            vocabTags = listOf("were going to travel", "instead")
        ),
        QuizQuestion(
            id = "egi5_u20_q38",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya kira tadi akan hujan, tetapi ternyata tidak.",
            hint = "Gunakan 'I thought it was going to rain, but it didn't.'.",
            correctAnswer = "I thought it was going to rain, but it didn't.",
            acceptedAlternatives = listOf("I thought it was going to rain, but it did not."),
            explanationId = "'was going to' digunakan untuk perkiraan masa lalu yang tidak terwujud. Sumber: English Grammar in Use - Fifth Edition, hlm. 40.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 40",
            vocabTags = listOf("thought", "was going to rain")
        ),
        QuizQuestion(
            id = "egi5_u20_q39",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Apa yang akan kamu pakai?",
            hint = "Kalimat tanya 'going to' → 'What are you going to wear?'.",
            correctAnswer = "What are you going to wear?",
            explanationId = "Contoh latihan buku untuk menanyakan niat pakaian: 'What are you going to wear?'. Sumber: English Grammar in Use - Fifth Edition, hlm. 41 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 41 & 340",
            vocabTags = listOf("going to wear")
        ),
        QuizQuestion(
            id = "egi5_u20_q40",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya tidak akan menerimanya.",
            hint = "Negatif 'going to' → 'I'm not going to accept it.'.",
            correctAnswer = "I'm not going to accept it.",
            acceptedAlternatives = listOf("I am not going to accept it."),
            explanationId = "Contoh latihan buku: keputusan menolak memakai 'I'm not going to accept it.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 41 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 41 & 340",
            vocabTags = listOf("not going to accept")
        ),
        QuizQuestion(
            id = "egi5_u20_q41",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia akan terlambat.",
            hint = "Prediksi → 'He's going to be late.'.",
            correctAnswer = "He's going to be late.",
            acceptedAlternatives = listOf(
                "He is going to be late.",
                "She's going to be late.",
                "She is going to be late."
            ),
            explanationId = "Contoh latihan buku untuk prediksi terlambat: 'He's going to be late.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 41 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 41 & 340",
            vocabTags = listOf("going to be late")
        ),
        QuizQuestion(
            id = "egi5_u20_q42",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Perahunya akan tenggelam.",
            hint = "Prediksi → 'The boat is going to sink.'.",
            correctAnswer = "The boat is going to sink.",
            acceptedAlternatives = listOf("The boat's going to sink."),
            explanationId = "Prediksi dari tanda nyata saat ini: 'The boat is going to sink.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 41 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 41 & 340",
            vocabTags = listOf("boat", "sink")
        ),
        QuizQuestion(
            id = "egi5_u20_q43",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Mereka akan kehabisan bensin.",
            hint = "Kehabisan bensin = 'run out of petrol'.",
            correctAnswer = "They're going to run out of petrol.",
            acceptedAlternatives = listOf(
                "They are going to run out of petrol.",
                "They're going to run out of gas."
            ),
            explanationId = "Contoh latihan buku: prediksi kehabisan bahan bakar memakai 'going to'. Sumber: English Grammar in Use - Fifth Edition, hlm. 41 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 41 & 340",
            vocabTags = listOf("run out of petrol")
        ),
        QuizQuestion(
            id = "egi5_u20_q44",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya tadinya mau menelepon Jane, tetapi saya mengiriminya email saja.",
            hint = "Gunakan 'I was going to phone Jane, ...'.",
            correctAnswer = "I was going to phone Jane, but I sent her an email instead.",
            acceptedAlternatives = listOf("I was going to call Jane, but I sent her an email instead."),
            explanationId = "Contoh latihan buku untuk niat masa lalu yang batal/diganti. Sumber: English Grammar in Use - Fifth Edition, hlm. 41 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 41 & 340",
            vocabTags = listOf("was going to phone", "email", "instead")
        ),
        QuizQuestion(
            id = "egi5_u20_q45",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Sepatumu kotor.",
            hint = "Kalimat pemicu dari dialog Poin B.",
            correctAnswer = "Your shoes are dirty.",
            explanationId = "Dialog pengantar Poin B untuk membandingkan niat ('I'm going to clean them') dengan rencana pasti. Sumber: English Grammar in Use - Fifth Edition, hlm. 40.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 40",
            vocabTags = listOf("shoes", "dirty")
        ),

        // --- 15 TRANSLATE EN -> ID ---
        QuizQuestion(
            id = "egi5_u20_q46",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "She's going to buy a new car.",
            hint = "Menyatakan keputusan/niat.",
            correctAnswer = "Dia akan membeli mobil baru.",
            acceptedAlternatives = listOf(
                "Dia berencana membeli mobil baru.",
                "Dia berniat membeli mobil baru."
            ),
            explanationId = "'going to' menunjukkan bahwa ia sudah memutuskan dan berniat melakukannya. Sumber: English Grammar in Use - Fifth Edition, hlm. 40.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 40",
            vocabTags = listOf("buy", "new car")
        ),
        QuizQuestion(
            id = "egi5_u20_q47",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "This cheese smells horrible. I'm not going to eat it.",
            hint = "'smells horrible' = baunya tidak enak sekali / mengerikan.",
            correctAnswer = "Keju ini baunya mengerikan. Saya tidak akan memakannya.",
            acceptedAlternatives = listOf(
                "Keju ini baunya tidak enak sekali. Saya tidak akan memakannya.",
                "Keju ini baunya buruk sekali. Aku tidak mau memakannya."
            ),
            explanationId = "Negatif 'going to' menyatakan niat untuk tidak melakukan sesuatu. Sumber: English Grammar in Use - Fifth Edition, hlm. 40.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 40",
            vocabTags = listOf("cheese", "horrible")
        ),
        QuizQuestion(
            id = "egi5_u20_q48",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I'm leaving next week. I've booked my flight.",
            hint = "'booked my flight' = sudah memesan penerbangan.",
            correctAnswer = "Saya berangkat minggu depan. Saya sudah memesan penerbangan saya.",
            acceptedAlternatives = listOf(
                "Saya akan berangkat minggu depan. Saya sudah memesan tiket pesawat saya."
            ),
            explanationId = "Rencana yang sudah diatur pasti (booking selesai) memakai present continuous. Sumber: English Grammar in Use - Fifth Edition, hlm. 40.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 40",
            vocabTags = listOf("leaving", "booked", "flight")
        ),
        QuizQuestion(
            id = "egi5_u20_q49",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Yes, I know. I'm going to clean them.",
            hint = "'clean them' = membersihkannya.",
            correctAnswer = "Ya, saya tahu. Saya akan membersihkannya.",
            acceptedAlternatives = listOf("Ya, aku tahu. Aku mau membersihkannya."),
            explanationId = "Contoh niat pribadi dengan 'going to' (belum tentu sudah diatur waktunya). Sumber: English Grammar in Use - Fifth Edition, hlm. 40.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 40",
            vocabTags = listOf("clean", "intention")
        ),
        QuizQuestion(
            id = "egi5_u20_q50",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Look at those black clouds! It's going to rain.",
            hint = "'black clouds' = awan hitam.",
            correctAnswer = "Lihat awan hitam itu! Sebentar lagi akan hujan.",
            acceptedAlternatives = listOf(
                "Lihat awan-awan hitam itu! Akan hujan.",
                "Lihat awan hitam itu! Pasti akan hujan."
            ),
            explanationId = "Prediksi masa depan berdasarkan tanda yang terlihat sekarang memakai 'going to'. Sumber: English Grammar in Use - Fifth Edition, hlm. 40.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 40",
            vocabTags = listOf("black clouds", "rain")
        ),
        QuizQuestion(
            id = "egi5_u20_q51",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "He is going to walk into the wall.",
            hint = "'walk into the wall' = menabrak dinding.",
            correctAnswer = "Dia akan menabrak dinding.",
            acceptedAlternatives = listOf("Dia akan berjalan menabrak tembok."),
            explanationId = "Prediksi dari situasi yang sedang terlihat sekarang memakai 'going to'. Sumber: English Grammar in Use - Fifth Edition, hlm. 40.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 40",
            vocabTags = listOf("walk into", "wall")
        ),
        QuizQuestion(
            id = "egi5_u20_q52",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "We were going to travel by train, but then we decided to drive instead.",
            hint = "'were going to' = tadinya akan / berniat.",
            correctAnswer = "Kami tadinya akan bepergian naik kereta, tetapi kemudian kami memutuskan menyetir saja.",
            acceptedAlternatives = listOf(
                "Kami berniat bepergian dengan kereta, tetapi lalu kami memutuskan mengemudi saja."
            ),
            explanationId = "'were going to' menunjukkan niat masa lalu yang akhirnya batal. Sumber: English Grammar in Use - Fifth Edition, hlm. 40.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 40",
            vocabTags = listOf("travel by train", "instead")
        ),
        QuizQuestion(
            id = "egi5_u20_q53",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I thought it was going to rain, but it didn't.",
            hint = "'I thought' = saya kira.",
            correctAnswer = "Saya kira tadinya akan hujan, tetapi ternyata tidak.",
            acceptedAlternatives = listOf("Saya pikir akan hujan, tetapi tidak."),
            explanationId = "'was going to' menyatakan prediksi masa lalu yang tidak terjadi. Sumber: English Grammar in Use - Fifth Edition, hlm. 40.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 40",
            vocabTags = listOf("thought", "rain")
        ),
        QuizQuestion(
            id = "egi5_u20_q54",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "What are you going to wear?",
            hint = "'wear' = mengenakan / memakai pakaian.",
            correctAnswer = "Apa yang akan kamu pakai?",
            acceptedAlternatives = listOf(
                "Apa yang akan kamu kenakan?",
                "Kamu mau pakai apa?"
            ),
            explanationId = "Contoh latihan buku untuk menanyakan rencana/niat pakaian. Sumber: English Grammar in Use - Fifth Edition, hlm. 41 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 41 & 340",
            vocabTags = listOf("wear")
        ),
        QuizQuestion(
            id = "egi5_u20_q55",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I'm not going to accept it.",
            hint = "'accept' = menerima.",
            correctAnswer = "Saya tidak akan menerimanya.",
            acceptedAlternatives = listOf("Aku tidak mau menerimanya."),
            explanationId = "Negatif 'going to' menyatakan penolakan atau keputusan untuk tidak menerima. Sumber: English Grammar in Use - Fifth Edition, hlm. 41 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 41 & 340",
            vocabTags = listOf("accept")
        ),
        QuizQuestion(
            id = "egi5_u20_q56",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "He's going to be late.",
            hint = "Prediksi keterlambatan.",
            correctAnswer = "Dia akan terlambat.",
            acceptedAlternatives = listOf("Ia akan terlambat."),
            explanationId = "Prediksi dari situasi yang terlihat saat berbicara. Sumber: English Grammar in Use - Fifth Edition, hlm. 41 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 41 & 340",
            vocabTags = listOf("late")
        ),
        QuizQuestion(
            id = "egi5_u20_q57",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "The boat is going to sink.",
            hint = "'sink' = tenggelam.",
            correctAnswer = "Perahunya akan tenggelam.",
            acceptedAlternatives = listOf("Perahu itu akan tenggelam."),
            explanationId = "Prediksi kuat berdasarkan bukti fisik yang terlihat. Sumber: English Grammar in Use - Fifth Edition, hlm. 41 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 41 & 340",
            vocabTags = listOf("boat", "sink")
        ),
        QuizQuestion(
            id = "egi5_u20_q58",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "They're going to run out of petrol.",
            hint = "'run out of' = kehabisan.",
            correctAnswer = "Mereka akan kehabisan bensin.",
            acceptedAlternatives = listOf("Mereka bakal kehabisan bahan bakar."),
            explanationId = "Contoh latihan buku untuk prediksi kehabisan bensin. Sumber: English Grammar in Use - Fifth Edition, hlm. 41 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 41 & 340",
            vocabTags = listOf("run out of", "petrol")
        ),
        QuizQuestion(
            id = "egi5_u20_q59",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I was going to phone Jane, but I sent her an email instead.",
            hint = "'instead' = sebagai gantinya / saja.",
            correctAnswer = "Saya tadinya mau menelepon Jane, tetapi saya mengiriminya email saja.",
            acceptedAlternatives = listOf(
                "Saya berniat menelepon Jane, tetapi akhirnya saya mengirim email kepadanya."
            ),
            explanationId = "'was going to' dipakai untuk niat masa lalu yang akhirnya diganti tindakan lain. Sumber: English Grammar in Use - Fifth Edition, hlm. 41 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 41 & 340",
            vocabTags = listOf("phone", "email", "instead")
        ),
        QuizQuestion(
            id = "egi5_u20_q60",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 20,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Your shoes are dirty.",
            hint = "'dirty' = kotor.",
            correctAnswer = "Sepatumu kotor.",
            acceptedAlternatives = listOf("Sepatu Anda kotor."),
            explanationId = "Pernyataan situasi yang memicu respons niat 'I'm going to clean them.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 40.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 40",
            vocabTags = listOf("shoes", "dirty")
        )
    )
}
