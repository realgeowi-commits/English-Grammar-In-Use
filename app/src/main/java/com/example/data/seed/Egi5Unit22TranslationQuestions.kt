package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 22 (Bagian 2 — Terjemahan) — English Grammar in Use (Fifth Edition), hlm. 44–45 & kunci hlm. 340.
 * will and shall 2
 * Berisi 15 Terjemahan Indonesia → Inggris + 15 Terjemahan Inggris → Indonesia = 30 soal.
 */
internal object Egi5Unit22TranslationQuestions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 15 TRANSLATE ID -> EN ---
        QuizQuestion(
            id = "egi5_u22_q31",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Lisa bekerja minggu depan.",
            hint = "Rencana yang sudah diatur → 'Lisa is working next week.'.",
            correctAnswer = "Lisa is working next week.",
            acceptedAlternatives = listOf("Lisa's working next week."),
            explanationId = "Jangan gunakan 'will' untuk rencana yang sudah diatur sebelumnya; gunakan present continuous 'is working'. Sumber: English Grammar in Use - Fifth Edition, hlm. 44.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 44",
            vocabTags = listOf("is working", "next week")
        ),
        QuizQuestion(
            id = "egi5_u22_q32",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Ya, dia (perempuan) akan lulus dengan mudah.",
            hint = "Prediksi: 'Yes, she'll pass easily.'.",
            correctAnswer = "Yes, she'll pass easily.",
            acceptedAlternatives = listOf("Yes, she will pass easily."),
            explanationId = "Prediksi masa depan menggunakan 'will ('ll)': 'she'll pass easily.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 44.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 44",
            vocabTags = listOf("she'll pass", "easily")
        ),
        QuizQuestion(
            id = "egi5_u22_q33",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Ketika mereka kembali, mereka akan menemukan banyak perubahan di sini.",
            hint = "Gunakan 'When they return, they'll find a lot of changes here.'.",
            correctAnswer = "When they return, they'll find a lot of changes here.",
            acceptedAlternatives = listOf("When they return, they will find a lot of changes here."),
            explanationId = "Prediksi tentang masa depan memakai 'they'll find'. Sumber: English Grammar in Use - Fifth Edition, hlm. 44.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 44",
            vocabTags = listOf("return", "changes", "they'll find")
        ),
        QuizQuestion(
            id = "egi5_u22_q34",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya kemungkinan akan pulang larut malam ini.",
            hint = "Gunakan 'I'll probably be home late tonight.'.",
            correctAnswer = "I'll probably be home late tonight.",
            acceptedAlternatives = listOf("I will probably be home late tonight."),
            explanationId = "'will ('ll)' sering dipasangkan dengan 'probably' untuk perkiraan masa depan. Sumber: English Grammar in Use - Fifth Edition, hlm. 44.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 44",
            vocabTags = listOf("probably", "home late")
        ),
        QuizQuestion(
            id = "egi5_u22_q35",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Menurut saya ujiannya tidak akan terlalu sulit.",
            hint = "Gunakan 'I don't think the exam will be very difficult.'.",
            correctAnswer = "I don't think the exam will be very difficult.",
            acceptedAlternatives = listOf("I do not think the exam will be very difficult."),
            explanationId = "Bentuk alami untuk opini negatif tentang masa depan adalah 'I don't think ... will ...'. Sumber: English Grammar in Use - Fifth Edition, hlm. 44.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 44",
            vocabTags = listOf("I don't think", "exam", "difficult")
        ),
        QuizQuestion(
            id = "egi5_u22_q36",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya harap Kate lulus ujian mengemudi.",
            hint = "Setelah 'I hope', gunakan bentuk present simple ('passes').",
            correctAnswer = "I hope Kate passes the driving test.",
            explanationId = "Setelah 'I hope', umumnya gunakan bentuk present simple meskipun bermakna masa depan. Sumber: English Grammar in Use - Fifth Edition, hlm. 44.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 44",
            vocabTags = listOf("I hope", "passes", "driving test")
        ),
        QuizQuestion(
            id = "egi5_u22_q37",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya harap besok tidak turun hujan.",
            hint = "Gunakan 'I hope it doesn't rain tomorrow.'.",
            correctAnswer = "I hope it doesn't rain tomorrow.",
            acceptedAlternatives = listOf("I hope it does not rain tomorrow."),
            explanationId = "Setelah 'I hope', gunakan present simple negatif: 'I hope it doesn't rain tomorrow.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 44.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 44",
            vocabTags = listOf("I hope", "doesn't rain", "tomorrow")
        ),
        QuizQuestion(
            id = "egi5_u22_q38",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Jangan menelepon Amy sekarang. Dia pasti sedang sibuk.",
            hint = "Asumsi saat ini: 'Don't phone Amy now. She'll be busy.'.",
            correctAnswer = "Don't phone Amy now. She'll be busy.",
            acceptedAlternatives = listOf(
                "Don't phone Amy now. She will be busy.",
                "Don't call Amy now. She'll be busy."
            ),
            explanationId = "'will ('ll)' dapat dipakai untuk menyatakan keyakinan tentang kondisi saat ini. Sumber: English Grammar in Use - Fifth Edition, hlm. 44.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 44",
            vocabTags = listOf("phone", "She'll be busy")
        ),
        QuizQuestion(
            id = "egi5_u22_q39",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya tidak akan berada di sini besok.",
            hint = "Bisa pakai 'I shan't be here tomorrow.' atau 'I won't be here tomorrow.'.",
            correctAnswer = "I shan't be here tomorrow.",
            acceptedAlternatives = listOf(
                "I shall not be here tomorrow.",
                "I won't be here tomorrow.",
                "I will not be here tomorrow."
            ),
            explanationId = "Bentuk negatif 'shall' adalah 'shall not / shan't', hanya untuk subjek 'I' dan 'we'. Sumber: English Grammar in Use - Fifth Edition, hlm. 44.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 44",
            vocabTags = listOf("shan't", "tomorrow")
        ),
        QuizQuestion(
            id = "egi5_u22_q40",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia (perempuan) akan sangat marah.",
            hint = "Jangan pakai 'shall' — gunakan 'She will be very angry.'.",
            correctAnswer = "She will be very angry.",
            acceptedAlternatives = listOf("She'll be very angry."),
            explanationId = "Jangan menggunakan 'shall' untuk subjek 'he/she/it/you/they'. Gunakan 'will': 'She will be very angry.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 44.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 44",
            vocabTags = listOf("will", "very angry")
        ),
        QuizQuestion(
            id = "egi5_u22_q41",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Bisakah kamu menungguku? Saya tidak akan lama.",
            hint = "Gunakan 'Can you wait for me? I won't be long.'.",
            correctAnswer = "Can you wait for me? I won't be long.",
            acceptedAlternatives = listOf("Can you wait for me? I will not be long."),
            explanationId = "Contoh latihan buku: 'Can you wait for me? I won't be long.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 45 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 45 & 340",
            vocabTags = listOf("wait for me", "won't be long")
        ),
        QuizQuestion(
            id = "egi5_u22_q42",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia tidak akan tahu apa yang harus dilakukan.",
            hint = "Gunakan 'She won't know what to do.'.",
            correctAnswer = "She won't know what to do.",
            acceptedAlternatives = listOf(
                "She will not know what to do.",
                "He won't know what to do."
            ),
            explanationId = "Contoh latihan buku: prediksi negatif tentang Amanda ('She won't know what to do.'). Sumber: English Grammar in Use - Fifth Edition, hlm. 45 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 45 & 340",
            vocabTags = listOf("won't know", "what to do")
        ),
        QuizQuestion(
            id = "egi5_u22_q43",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kamu tidak akan mempercayainya.",
            hint = "Gunakan 'You won't believe it.'.",
            correctAnswer = "You won't believe it.",
            acceptedAlternatives = listOf("You will not believe it."),
            explanationId = "Contoh latihan buku: 'I've got some incredible news! You won't believe it.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 45 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 45 & 340",
            vocabTags = listOf("won't believe", "news")
        ),
        QuizQuestion(
            id = "egi5_u22_q44",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Menurutmu apakah akan turun hujan?",
            hint = "Gunakan 'Do you think it will rain?'.",
            correctAnswer = "Do you think it will rain?",
            explanationId = "Pertanyaan prediksi dengan 'Do you think' memakai 'will': 'Do you think it will rain?'. Sumber: English Grammar in Use - Fifth Edition, hlm. 45 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 45 & 340",
            vocabTags = listOf("Do you think", "will rain")
        ),
        QuizQuestion(
            id = "egi5_u22_q45",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya tidak akan pernah melupakannya.",
            hint = "Gunakan 'I'll never forget it.'.",
            correctAnswer = "I'll never forget it.",
            acceptedAlternatives = listOf("I will never forget it."),
            explanationId = "Contoh latihan buku: 'It was an amazing experience. I'll never forget it.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 45 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 45 & 340",
            vocabTags = listOf("never forget", "experience")
        ),

        // --- 15 TRANSLATE EN -> ID ---
        QuizQuestion(
            id = "egi5_u22_q46",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Lisa is working next week.",
            hint = "Rencana kerja yang sudah diatur.",
            correctAnswer = "Lisa bekerja minggu depan.",
            acceptedAlternatives = listOf("Lisa akan bekerja minggu depan."),
            explanationId = "Present continuous digunakan untuk jadwal/rencana yang sudah diatur sebelumnya — bukan 'Lisa will work'. Sumber: English Grammar in Use - Fifth Edition, hlm. 44.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 44",
            vocabTags = listOf("is working", "next week")
        ),
        QuizQuestion(
            id = "egi5_u22_q47",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Do you think Kate will pass? Yes, she'll pass easily.",
            hint = "'pass' = lulus.",
            correctAnswer = "Menurutmu apakah Kate akan lulus? Ya, dia akan lulus dengan mudah.",
            acceptedAlternatives = listOf("Apakah menurutmu Kate akan lulus? Ya, dia akan lulus dengan mudah."),
            explanationId = "Prediksi masa depan menggunakan 'will' / ''ll'. Sumber: English Grammar in Use - Fifth Edition, hlm. 44.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 44",
            vocabTags = listOf("pass easily", "prediction")
        ),
        QuizQuestion(
            id = "egi5_u22_q48",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "When they return, they'll find a lot of changes here.",
            hint = "'changes' = perubahan.",
            correctAnswer = "Ketika mereka kembali, mereka akan menemukan banyak perubahan di sini.",
            acceptedAlternatives = listOf("Saat mereka kembali, mereka akan menemukan banyak perubahan di sini."),
            explanationId = "'will' digunakan untuk memprediksi apa yang akan terjadi ketika mereka kembali nanti. Sumber: English Grammar in Use - Fifth Edition, hlm. 44.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 44",
            vocabTags = listOf("return", "changes")
        ),
        QuizQuestion(
            id = "egi5_u22_q49",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I'll probably be home late tonight.",
            hint = "'probably' = kemungkinan / mungkin.",
            correctAnswer = "Saya kemungkinan akan pulang larut malam ini.",
            acceptedAlternatives = listOf(
                "Saya mungkin akan pulang terlambat malam ini.",
                "Mungkin saya akan pulang larut malam ini."
            ),
            explanationId = "'will' sering dipasangkan dengan 'probably' untuk menyatakan perkiraan. Sumber: English Grammar in Use - Fifth Edition, hlm. 44.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 44",
            vocabTags = listOf("probably", "late tonight")
        ),
        QuizQuestion(
            id = "egi5_u22_q50",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I don't think the exam will be very difficult.",
            hint = "'very difficult' = sangat/terlalu sulit.",
            correctAnswer = "Menurut saya ujiannya tidak akan terlalu sulit.",
            acceptedAlternatives = listOf(
                "Saya rasa ujiannya tidak akan sangat sulit.",
                "Saya tidak berpikir ujiannya akan sangat sulit."
            ),
            explanationId = "Gunakan struktur 'I don't think ... will ...' untuk opini negatif tentang masa depan. Sumber: English Grammar in Use - Fifth Edition, hlm. 44.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 44",
            vocabTags = listOf("I don't think", "exam")
        ),
        QuizQuestion(
            id = "egi5_u22_q51",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I hope Kate passes the driving test.",
            hint = "'driving test' = ujian mengemudi / ujian SIM.",
            correctAnswer = "Saya harap Kate lulus ujian mengemudi.",
            acceptedAlternatives = listOf("Semoga Kate lulus ujian mengemudi."),
            explanationId = "Setelah 'I hope', umumnya memakai bentuk present simple ('passes'). Sumber: English Grammar in Use - Fifth Edition, hlm. 44.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 44",
            vocabTags = listOf("I hope", "driving test")
        ),
        QuizQuestion(
            id = "egi5_u22_q52",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I hope it doesn't rain tomorrow.",
            hint = "Harapan tentang besok.",
            correctAnswer = "Saya harap besok tidak turun hujan.",
            acceptedAlternatives = listOf(
                "Semoga besok tidak hujan.",
                "Saya berharap besok tidak turun hujan."
            ),
            explanationId = "Bentuk present negatif setelah 'I hope' untuk makna masa depan. Sumber: English Grammar in Use - Fifth Edition, hlm. 44.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 44",
            vocabTags = listOf("I hope", "rain tomorrow")
        ),
        QuizQuestion(
            id = "egi5_u22_q53",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Don't phone Amy now. She'll be busy.",
            hint = "Di sini 'll be' = pasti sedang.",
            correctAnswer = "Jangan menelepon Amy sekarang. Dia pasti sedang sibuk.",
            acceptedAlternatives = listOf("Jangan telepon Amy sekarang. Dia pasti sibuk."),
            explanationId = "'will' dipakai untuk keyakinan tentang kondisi saat ini. Sumber: English Grammar in Use - Fifth Edition, hlm. 44.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 44",
            vocabTags = listOf("phone", "She'll be busy")
        ),
        QuizQuestion(
            id = "egi5_u22_q54",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "We shall probably go to France in June.",
            hint = "'shall' dipakai dengan 'we' (agak formal).",
            correctAnswer = "Kami kemungkinan akan pergi ke Prancis pada bulan Juni.",
            acceptedAlternatives = listOf("Kami mungkin akan pergi ke Prancis di bulan Juni."),
            explanationId = "'shall' dapat digunakan dengan subjek 'I' dan 'we'. Sumber: English Grammar in Use - Fifth Edition, hlm. 44.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 44",
            vocabTags = listOf("We shall", "probably")
        ),
        QuizQuestion(
            id = "egi5_u22_q55",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I shan't be here tomorrow.",
            hint = "'shan't' = singkatan dari 'shall not'.",
            correctAnswer = "Saya tidak akan berada di sini besok.",
            acceptedAlternatives = listOf("Saya tidak akan ada di sini besok."),
            explanationId = "'shan't' adalah bentuk negatif dari 'shall' untuk subjek 'I' dan 'we'. Sumber: English Grammar in Use - Fifth Edition, hlm. 44.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 44",
            vocabTags = listOf("shan't", "tomorrow")
        ),
        QuizQuestion(
            id = "egi5_u22_q56",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Can you wait for me? I won't be long.",
            hint = "'won't be long' = tidak akan lama.",
            correctAnswer = "Bisakah kamu menungguku? Saya tidak akan lama.",
            acceptedAlternatives = listOf("Bisa tunggu saya? Saya tidak akan lama."),
            explanationId = "Contoh latihan buku untuk meyakinkan lawan bicara. Sumber: English Grammar in Use - Fifth Edition, hlm. 45 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 45 & 340",
            vocabTags = listOf("wait for me", "won't be long")
        ),
        QuizQuestion(
            id = "egi5_u22_q57",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "There's no point in asking Amanda for advice. She won't know what to do.",
            hint = "'no point in' = tidak ada gunanya.",
            correctAnswer = "Tidak ada gunanya meminta nasihat kepada Amanda. Dia tidak akan tahu apa yang harus dilakukan.",
            acceptedAlternatives = listOf("Percuma meminta nasihat Amanda. Dia tidak akan tahu harus berbuat apa."),
            explanationId = "Contoh latihan buku untuk prediksi negatif dengan 'won't'. Sumber: English Grammar in Use - Fifth Edition, hlm. 45 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 45 & 340",
            vocabTags = listOf("no point", "advice", "won't know")
        ),
        QuizQuestion(
            id = "egi5_u22_q58",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I've got some incredible news! You won't believe it.",
            hint = "'incredible news' = berita yang luar biasa.",
            correctAnswer = "Saya punya berita yang luar biasa! Kamu tidak akan mempercayainya.",
            acceptedAlternatives = listOf("Aku punya kabar luar biasa! Kamu pasti tidak percaya."),
            explanationId = "Contoh latihan buku: 'You won't believe it.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 45 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 45 & 340",
            vocabTags = listOf("incredible news", "won't believe")
        ),
        QuizQuestion(
            id = "egi5_u22_q59",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Don't worry about your exam. I'm sure you'll pass.",
            hint = "'I'm sure' = saya yakin.",
            correctAnswer = "Jangan khawatir tentang ujianmu. Saya yakin kamu akan lulus.",
            acceptedAlternatives = listOf("Jangan khawatir soal ujianmu. Aku yakin kamu akan lulus."),
            explanationId = "'will' sering dipasangkan dengan 'I'm sure' untuk memberi semangat dan prediksi positif. Sumber: English Grammar in Use - Fifth Edition, hlm. 45 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 45 & 340",
            vocabTags = listOf("Don't worry", "I'm sure", "pass")
        ),
        QuizQuestion(
            id = "egi5_u22_q60",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 22,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "It was an amazing experience. I'll never forget it.",
            hint = "'amazing experience' = pengalaman yang luar biasa.",
            correctAnswer = "Itu adalah pengalaman yang luar biasa. Saya tidak akan pernah melupakannya.",
            acceptedAlternatives = listOf("Itu pengalaman yang menakjubkan. Saya takkan pernah melupakannya."),
            explanationId = "Contoh latihan buku: 'I'll never forget it.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 45 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 45 & 340",
            vocabTags = listOf("amazing experience", "never forget")
        )
    )
}
