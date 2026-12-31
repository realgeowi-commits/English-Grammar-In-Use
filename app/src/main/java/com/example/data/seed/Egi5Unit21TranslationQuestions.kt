package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 21 (Bagian 2 — Terjemahan) — English Grammar in Use (Fifth Edition), hlm. 42–43 & kunci hlm. 340.
 * will and shall 1
 * Berisi 15 Terjemahan Indonesia → Inggris + 15 Terjemahan Inggris → Indonesia = 30 soal.
 */
internal object Egi5Unit21TranslationQuestions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 15 TRANSLATE ID -> EN ---
        QuizQuestion(
            id = "egi5_u21_q31",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Oh, saya membiarkan pintunya terbuka. Saya akan pergi dan menutupnya.",
            hint = "Keputusan spontan → gunakan 'I'll go and shut it.'.",
            correctAnswer = "Oh, I left the door open. I'll go and shut it.",
            acceptedAlternatives = listOf(
                "Oh, I left the door open. I will go and shut it.",
                "Oh, I left the door open. I'll go and close it."
            ),
            explanationId = "Keputusan spontan yang baru dibuat saat berbicara selalu menggunakan 'I'll (= I will)'. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("I'll", "door", "shut")
        ),
        QuizQuestion(
            id = "egi5_u21_q32",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya rasa saya akan makan sesuatu.",
            hint = "Gunakan 'I think I'll have something to eat.'.",
            correctAnswer = "I think I'll have something to eat.",
            acceptedAlternatives = listOf(
                "I think I will have something to eat.",
                "I think I'll eat something."
            ),
            explanationId = "Ungkapan 'I think I'll ...' dipakai untuk menyampaikan keputusan spontan saat berbicara. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("I think I'll", "something to eat")
        ),
        QuizQuestion(
            id = "egi5_u21_q33",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya tidak akan tinggal lama.",
            hint = "Negatif 'will' → 'I won't stay long.'.",
            correctAnswer = "I won't stay long.",
            acceptedAlternatives = listOf("I will not stay long."),
            explanationId = "Bentuk negatif 'will not' disingkat menjadi 'won't': 'I won't stay long.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("won't", "stay long")
        ),
        QuizQuestion(
            id = "egi5_u21_q34",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya akan membantumu dengan itu.",
            hint = "Menawarkan bantuan: 'I'll help you with it.'.",
            correctAnswer = "I'll help you with it.",
            acceptedAlternatives = listOf("I will help you with it."),
            explanationId = "Gunakan 'I'll' untuk menawarkan bantuan secara spontan kepada orang lain. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("offer", "I'll help")
        ),
        QuizQuestion(
            id = "egi5_u21_q35",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Tentu, saya akan memberikannya kepadanya.",
            hint = "Menyetujui permintaan: 'Sure, I'll give it to him.'.",
            correctAnswer = "Sure, I'll give it to him.",
            acceptedAlternatives = listOf(
                "Sure, I will give it to him.",
                "Sure, I'll give it to her."
            ),
            explanationId = "Untuk menyetujui permintaan seseorang, gunakan 'I'll': 'Sure, I'll give it to him.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("agree", "sure", "I'll give")
        ),
        QuizQuestion(
            id = "egi5_u21_q36",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya akan membayarmu kembali hari Jumat.",
            hint = "Berjanji: 'I'll pay you back on Friday.'.",
            correctAnswer = "I'll pay you back on Friday.",
            acceptedAlternatives = listOf("I will pay you back on Friday."),
            explanationId = "Janji untuk mengembalikan uang memakai 'I'll pay you back'. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("promise", "pay you back", "Friday")
        ),
        QuizQuestion(
            id = "egi5_u21_q37",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya tidak akan memberi tahu siapa pun.",
            hint = "Janji negatif: 'I won't tell anyone.'.",
            correctAnswer = "I won't tell anyone.",
            acceptedAlternatives = listOf(
                "I will not tell anyone.",
                "I won't tell anybody."
            ),
            explanationId = "Janji negatif menggunakan 'won't': 'I won't tell anyone.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("won't tell", "anyone")
        ),
        QuizQuestion(
            id = "egi5_u21_q38",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia tidak mau mendengarkan.",
            hint = "Penolakan seseorang: 'She won't listen.'.",
            correctAnswer = "She won't listen.",
            acceptedAlternatives = listOf(
                "She will not listen.",
                "He won't listen.",
                "He will not listen."
            ),
            explanationId = "'won't' dapat bermakna menolak melakukan sesuatu: 'She won't listen.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("won't listen", "refusal")
        ),
        QuizQuestion(
            id = "egi5_u21_q39",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Mobilnya tidak mau menyala.",
            hint = "Mesin yang tidak mau berfungsi → 'won't start'.",
            correctAnswer = "The car won't start.",
            acceptedAlternatives = listOf("The car will not start."),
            explanationId = "Gunakan 'won't' untuk benda/mesin yang 'menolak' menyala: 'The car won't start.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("car", "won't start")
        ),
        QuizQuestion(
            id = "egi5_u21_q40",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Tolong kecilkan musiknya?",
            hint = "Meminta tolong sopan: 'Will you please turn the music down?'.",
            correctAnswer = "Will you please turn the music down?",
            acceptedAlternatives = listOf(
                "Will you please turn down the music?",
                "Will you turn the music down, please?"
            ),
            explanationId = "Gunakan 'Will you please ... ?' untuk meminta tolong kepada seseorang. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("Will you please", "turn down", "music")
        ),
        QuizQuestion(
            id = "egi5_u21_q41",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya akan pergi berlibur Sabtu depan.",
            hint = "Sudah diatur sebelumnya → gunakan present continuous ('I'm going ...'), bukan 'I'll go'!",
            correctAnswer = "I'm going on holiday next Saturday.",
            acceptedAlternatives = listOf(
                "I am going on holiday next Saturday.",
                "I'm going on vacation next Saturday."
            ),
            explanationId = "Jangan memakai 'will' untuk rencana yang sudah diatur sebelumnya; gunakan present continuous 'I'm going'. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("holiday", "next Saturday", "arrangement")
        ),
        QuizQuestion(
            id = "egi5_u21_q42",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Perlukah saya membuka jendelanya?",
            hint = "Menawarkan diri dalam pertanyaan → 'Shall I open the window?'.",
            correctAnswer = "Shall I open the window?",
            explanationId = "Gunakan 'Shall I ... ?' untuk menawarkan diri melakukan sesuatu bagi lawan bicara. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("Shall I", "window")
        ),
        QuizQuestion(
            id = "egi5_u21_q43",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Apa yang harus saya lakukan?",
            hint = "Meminta saran → 'What shall I do?'.",
            correctAnswer = "What shall I do?",
            explanationId = "Gunakan 'What shall I do?' untuk meminta saran tentang tindakan yang sebaiknya dilakukan. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("What shall I do", "advice")
        ),
        QuizQuestion(
            id = "egi5_u21_q44",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Ke mana kita sebaiknya pergi berlibur?",
            hint = "Gunakan 'Where shall we go on holiday?'.",
            correctAnswer = "Where shall we go on holiday?",
            acceptedAlternatives = listOf("Where shall we go on vacation?"),
            explanationId = "Untuk meminta saran atau berdiskusi rencana bersama ('we'), gunakan 'shall we'. Sumber: English Grammar in Use - Fifth Edition, hlm. 43 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 43 & 340",
            vocabTags = listOf("shall we", "holiday")
        ),
        QuizQuestion(
            id = "egi5_u21_q45",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Jam berapa kita sebaiknya bertemu?",
            hint = "Gunakan 'What time shall we meet?'.",
            correctAnswer = "What time shall we meet?",
            explanationId = "Pertanyaan usulan waktu bertemu memakai 'What time shall we meet?'. Sumber: English Grammar in Use - Fifth Edition, hlm. 43 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 43 & 340",
            vocabTags = listOf("What time", "shall we meet")
        ),

        // --- 15 TRANSLATE EN -> ID ---
        QuizQuestion(
            id = "egi5_u21_q46",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Oh, I left the door open. I'll go and shut it.",
            hint = "'shut it' = menutupnya.",
            correctAnswer = "Oh, saya membiarkan pintunya terbuka. Saya akan pergi dan menutupnya.",
            acceptedAlternatives = listOf(
                "Oh, saya lupa menutup pintunya. Saya akan pergi menutupnya.",
                "Oh, pintunya saya biarkan terbuka. Saya akan pergi dan menutupnya."
            ),
            explanationId = "'I'll go and shut it' adalah keputusan spontan yang muncul tepat saat berbicara. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("left the door open", "shut")
        ),
        QuizQuestion(
            id = "egi5_u21_q47",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I think I'll take a taxi.",
            hint = "'take a taxi' = naik taksi / memesan taksi.",
            correctAnswer = "Saya rasa saya akan naik taksi.",
            acceptedAlternatives = listOf(
                "Sepertinya saya akan naik taksi.",
                "Saya pikir saya akan naik taksi."
            ),
            explanationId = "Contoh latihan buku untuk keputusan spontan dengan 'I think I'll ...'. Sumber: English Grammar in Use - Fifth Edition, hlm. 43 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 43 & 340",
            vocabTags = listOf("I think I'll", "taxi")
        ),
        QuizQuestion(
            id = "egi5_u21_q48",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I'll turn on the heating then.",
            hint = "'heating' = pemanas ruangan.",
            correctAnswer = "Kalau begitu saya akan menyalakan pemanasnya.",
            acceptedAlternatives = listOf(
                "Saya akan menyalakan pemanas ruangan kalau begitu.",
                "Biar saya nyalakan pemanasnya kalau begitu."
            ),
            explanationId = "'I'll' digunakan untuk merespons situasi saat berbicara dan menawarkan tindakan langsung. Sumber: English Grammar in Use - Fifth Edition, hlm. 43 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 43 & 340",
            vocabTags = listOf("turn on", "heating")
        ),
        QuizQuestion(
            id = "egi5_u21_q49",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I think I'll close it.",
            hint = "'close it' = menutupnya.",
            correctAnswer = "Saya rasa saya akan menutupnya.",
            acceptedAlternatives = listOf(
                "Sepertinya saya akan menutupnya.",
                "Saya pikir saya akan menutupnya."
            ),
            explanationId = "Contoh latihan buku: keputusan spontan menutup jendela/pintu memakai 'I think I'll close it.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 43 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 43 & 340",
            vocabTags = listOf("close it", "I think I'll")
        ),
        QuizQuestion(
            id = "egi5_u21_q50",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I won't stay long.",
            hint = "'stay long' = tinggal lama / berlama-lama.",
            correctAnswer = "Saya tidak akan tinggal lama.",
            acceptedAlternatives = listOf(
                "Saya tidak akan berlama-lama.",
                "Aku tidak akan tinggal lama."
            ),
            explanationId = "'won't' adalah singkatan negatif dari 'will not'. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("won't", "stay long")
        ),
        QuizQuestion(
            id = "egi5_u21_q51",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I'll help you with it.",
            hint = "Ungkapan menawarkan bantuan.",
            correctAnswer = "Saya akan membantumu dengan itu.",
            acceptedAlternatives = listOf(
                "Biar saya bantu dengan itu.",
                "Saya akan membantumu membawanya."
            ),
            explanationId = "Gunakan 'I'll' saat menawarkan bantuan secara langsung. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("help", "offer")
        ),
        QuizQuestion(
            id = "egi5_u21_q52",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I'll pay you back on Friday.",
            hint = "'pay you back' = membayarmu kembali / mengembalikan uangmu.",
            correctAnswer = "Saya akan membayarmu kembali hari Jumat.",
            acceptedAlternatives = listOf(
                "Saya akan mengembalikan uangmu pada hari Jumat.",
                "Aku akan membayarmu kembali pada hari Jumat."
            ),
            explanationId = "'I'll' sering dipakai untuk menyatakan janji. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("pay back", "Friday")
        ),
        QuizQuestion(
            id = "egi5_u21_q53",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "OK, I won't forget.",
            hint = "'forget' = lupa.",
            correctAnswer = "Baik, saya tidak akan lupa.",
            acceptedAlternatives = listOf(
                "OK, saya tidak akan lupa.",
                "Oke, aku tidak akan lupa."
            ),
            explanationId = "Contoh latihan buku untuk janji negatif: 'OK, I won't forget.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 43 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 43 & 340",
            vocabTags = listOf("won't forget", "promise")
        ),
        QuizQuestion(
            id = "egi5_u21_q54",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "She won't listen.",
            hint = "Di sini 'won't' berarti 'tidak mau'.",
            correctAnswer = "Dia tidak mau mendengarkan.",
            acceptedAlternatives = listOf(
                "Dia menolak untuk mendengarkan.",
                "Ia tidak mau mendengarkan."
            ),
            explanationId = "'won't' dapat mengekspresikan penolakan dari seseorang. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("won't listen", "refusal")
        ),
        QuizQuestion(
            id = "egi5_u21_q55",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "The car won't start.",
            hint = "'won't start' = tidak mau menyala / mogok.",
            correctAnswer = "Mobilnya tidak mau menyala.",
            acceptedAlternatives = listOf(
                "Mobil itu tidak mau menyala.",
                "Mobilnya tidak bisa distarter."
            ),
            explanationId = "Untuk kendaraan atau mesin yang menolak berfungsi, gunakan 'won't'. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("car", "won't start")
        ),
        QuizQuestion(
            id = "egi5_u21_q56",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Will you please turn the music down?",
            hint = "'turn ... down' = mengecilkan volume.",
            correctAnswer = "Tolong kecilkan volume musiknya?",
            acceptedAlternatives = listOf(
                "Bisakah kamu mengecilkan musiknya?",
                "Maukah kamu tolong mengecilkan musiknya?"
            ),
            explanationId = "'Will you please ... ?' adalah ungkapan sopan untuk meminta tolong kepada seseorang. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("turn down", "music", "request")
        ),
        QuizQuestion(
            id = "egi5_u21_q57",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I'm playing tennis tomorrow morning.",
            hint = "Rencana yang sudah diatur sebelumnya.",
            correctAnswer = "Saya akan bermain tenis besok pagi.",
            acceptedAlternatives = listOf(
                "Besok pagi saya bermain tenis.",
                "Aku akan main tenis besok pagi."
            ),
            explanationId = "Present continuous digunakan karena sudah direncanakan/diatur sebelumnya — bukan 'I'll play'. Sumber: English Grammar in Use - Fifth Edition, hlm. 43 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 43 & 340",
            vocabTags = listOf("playing tennis", "tomorrow morning")
        ),
        QuizQuestion(
            id = "egi5_u21_q58",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Shall I open the window?",
            hint = "'Shall I ... ?' = perlukah saya / mau saya ... ?",
            correctAnswer = "Perlukah saya membuka jendelanya?",
            acceptedAlternatives = listOf(
                "Mau saya bukakan jendelanya?",
                "Apakah saya perlu membuka jendelanya?"
            ),
            explanationId = "'Shall I ... ?' dipakai dalam pertanyaan untuk menawarkan diri melakukan sesuatu. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("Shall I", "window")
        ),
        QuizQuestion(
            id = "egi5_u21_q59",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Where shall we have lunch?",
            hint = "'shall we' = sebaiknya kita / di mana kita akan.",
            correctAnswer = "Di mana kita sebaiknya makan siang?",
            acceptedAlternatives = listOf(
                "Di mana kita akan makan siang?",
                "Makan siang di mana ya kita?"
            ),
            explanationId = "'Where shall we ... ?' digunakan untuk meminta saran atau mengajak bersama. Sumber: English Grammar in Use - Fifth Edition, hlm. 42.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 42",
            vocabTags = listOf("shall we", "lunch")
        ),
        QuizQuestion(
            id = "egi5_u21_q60",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 21,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "What time shall we meet?",
            hint = "Mengajak/meminta saran waktu bertemu.",
            correctAnswer = "Jam berapa kita sebaiknya bertemu?",
            acceptedAlternatives = listOf(
                "Jam berapa kita akan bertemu?",
                "Pukul berapa kita sebaiknya bertemu?"
            ),
            explanationId = "Contoh latihan buku: 'What time shall we meet?' untuk meminta kesepakatan waktu bertemu. Sumber: English Grammar in Use - Fifth Edition, hlm. 43 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 43 & 340",
            vocabTags = listOf("What time", "shall we meet")
        )
    )
}
