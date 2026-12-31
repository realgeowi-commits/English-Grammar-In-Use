package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 27 (Bagian 2 — Terjemahan) — English Grammar in Use - Fifth Edition, hlm. 54–55 & kunci hlm. 341.
 * could (do) and could have (done)
 * Berisi 15 Terjemahan Indonesia → Inggris + 15 Terjemahan Inggris → Indonesia = 30 soal.
 */
internal object Egi5Unit27TranslationQuestions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 15 TRANSLATE ID -> EN ---
        QuizQuestion(
            id = "egi5_u27_q31",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kita bisa pergi ke bioskop.",
            hint = "Saran dengan 'could' + 'go to the cinema'.",
            correctAnswer = "We could go to the cinema.",
            explanationId = "Gunakan 'could + V1' untuk memberikan saran tindakan yang mungkin dilakukan sekarang atau nanti. Sumber: English Grammar in Use - Fifth Edition, hlm. 54.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 54",
            vocabTags = listOf("could go", "cinema")
        ),
        QuizQuestion(
            id = "egi5_u27_q32",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Ketika kamu pergi ke Paris bulan depan, kamu bisa menginap di rumah Sarah.",
            hint = "Gunakan 'stay with Sarah' dengan modal saran masa depan.",
            correctAnswer = "When you go to Paris next month, you could stay with Sarah.",
            explanationId = "'could' dipakai untuk opsi/saran di masa depan ('next month'). Sumber: English Grammar in Use - Fifth Edition, hlm. 54.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 54",
            vocabTags = listOf("could stay", "Paris", "next month")
        ),
        QuizQuestion(
            id = "egi5_u27_q33",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya sangat lelah, rasanya saya bisa tidur selama seminggu.",
            hint = "Kondisi sekarang ('I'm so tired') + 'could sleep'.",
            correctAnswer = "I'm so tired, I could sleep for a week.",
            acceptedAlternatives = listOf(
                "I am so tired, I could sleep for a week.",
                "I'm so tired. I could sleep for a week."
            ),
            explanationId = "Gunakan 'could + V1' untuk ungkapan yang tidak realistis atau berlebihan di masa sekarang. Sumber: English Grammar in Use - Fifth Edition, hlm. 54.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 54",
            vocabTags = listOf("so tired", "could sleep", "week")
        ),
        QuizQuestion(
            id = "egi5_u27_q34",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Cerita itu bisa saja benar, tetapi saya tidak yakin demikian.",
            hint = "Gunakan 'The story could be true, but I don't think...'.",
            correctAnswer = "The story could be true, but I don't think it is.",
            acceptedAlternatives = listOf("The story could be true, but I do not think it is."),
            explanationId = "'could be' menyatakan kemungkinan saat ini yang belum pasti kebenarannya. Sumber: English Grammar in Use - Fifth Edition, hlm. 54.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 54",
            vocabTags = listOf("story", "could be true")
        ),
        QuizQuestion(
            id = "egi5_u27_q35",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia bisa tiba di sini kapan saja.",
            hint = "Subjek 'She', frasa waktu 'at any time'.",
            correctAnswer = "She could get here at any time.",
            acceptedAlternatives = listOf("She could arrive here at any time."),
            explanationId = "Gunakan 'could + V1' untuk kemungkinan kedatangan kapan saja dari sekarang. Sumber: English Grammar in Use - Fifth Edition, hlm. 54.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 54",
            vocabTags = listOf("could get here", "any time")
        ),
        QuizQuestion(
            id = "egi5_u27_q36",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya tadi sangat lelah, rasanya saya bisa saja tidur selama seminggu.",
            hint = "Kondisi lampau ('I was so tired') → pakai 'could have slept'.",
            correctAnswer = "I was so tired, I could have slept for a week.",
            acceptedAlternatives = listOf("I was so tired, I could've slept for a week."),
            explanationId = "Karena mengacu ke masa lalu ('I was'), gunakan 'could have + V3' ('slept'). Sumber: English Grammar in Use - Fifth Edition, hlm. 54.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 54",
            vocabTags = listOf("was so tired", "could have slept")
        ),
        QuizQuestion(
            id = "egi5_u27_q37",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Mengapa kamu menginap di hotel? Kamu tadinya bisa menginap di rumahku.",
            hint = "'stay at a hotel' dan 'could have stayed with me'.",
            correctAnswer = "Why did you stay at a hotel? You could have stayed with me.",
            acceptedAlternatives = listOf("Why did you stay at a hotel? You could've stayed with me."),
            explanationId = "Gunakan 'could have + V3' untuk kesempatan di masa lalu yang tidak diambil. Sumber: English Grammar in Use - Fifth Edition, hlm. 54.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 54",
            vocabTags = listOf("stay at a hotel", "could have stayed")
        ),
        QuizQuestion(
            id = "egi5_u27_q38",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "David beruntung. Dia bisa saja melukai dirinya sendiri saat jatuh.",
            hint = "'lucky', 'hurt himself', 'when he fell'.",
            correctAnswer = "David was lucky. He could have hurt himself when he fell.",
            acceptedAlternatives = listOf("David was lucky. He could've hurt himself when he fell."),
            explanationId = "Untuk hal buruk yang mungkin terjadi di masa lalu tetapi untungnya tidak terjadi, gunakan 'could have hurt'. Sumber: English Grammar in Use - Fifth Edition, hlm. 54.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 54",
            vocabTags = listOf("lucky", "could have hurt", "fell")
        ),
        QuizQuestion(
            id = "egi5_u27_q39",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya tidak mungkin bisa tinggal di kota besar.",
            hint = "Tidak sanggup/tidak mungkin saat ini → 'couldn't live'.",
            correctAnswer = "I couldn't live in a big city.",
            acceptedAlternatives = listOf("I could not live in a big city."),
            explanationId = "Gunakan 'couldn't + V1' untuk menyatakan sesuatu yang tidak mungkin dilakukan sekarang. Sumber: English Grammar in Use - Fifth Edition, hlm. 55.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 55",
            vocabTags = listOf("couldn't live", "big city")
        ),
        QuizQuestion(
            id = "egi5_u27_q40",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Liburan kami sangat menyenangkan. Tidak mungkin bisa lebih baik lagi.",
            hint = "'a really good holiday' dan 'couldn't have been better'.",
            correctAnswer = "We had a really good holiday. It couldn't have been better.",
            acceptedAlternatives = listOf("We had a really good holiday. It could not have been better."),
            explanationId = "Untuk menyatakan masa lalu yang sempurna/tidak mungkin lebih baik lagi, gunakan 'couldn't have been better'. Sumber: English Grammar in Use - Fifth Edition, hlm. 55.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 55",
            vocabTags = listOf("holiday", "couldn't have been better")
        ),
        QuizQuestion(
            id = "egi5_u27_q41",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Mengapa kamu tinggal di rumah saja? Kamu tadinya bisa ikut keluar bersama kami.",
            hint = "'stay at home' dan 'come out with us'.",
            correctAnswer = "Why did you stay at home? You could have come out with us.",
            acceptedAlternatives = listOf("Why did you stay at home? You could've come out with us."),
            explanationId = "Gunakan 'could have come out' untuk kemungkinan di masa lalu yang tidak dilakukan. Sumber: English Grammar in Use - Fifth Edition, hlm. 55 & 341.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 55 & 341",
            vocabTags = listOf("stay at home", "could have come out")
        ),
        QuizQuestion(
            id = "egi5_u27_q42",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Keadaannya tidak terlalu buruk. Tadinya bisa saja lebih parah.",
            hint = "'It wasn't so bad.' + modal perfect dari 'be worse'.",
            correctAnswer = "It wasn't so bad. It could have been worse.",
            acceptedAlternatives = listOf(
                "It was not so bad. It could have been worse.",
                "It wasn't so bad. It could've been worse."
            ),
            explanationId = "Gunakan 'could have been worse' untuk menyatakan keadaan masa lalu yang sebenarnya bisa lebih buruk. Sumber: English Grammar in Use - Fifth Edition, hlm. 55 & 341.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 55 & 341",
            vocabTags = listOf("wasn't so bad", "could have been worse")
        ),
        QuizQuestion(
            id = "egi5_u27_q43",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Mengapa kamu berjalan kaki? Kamu tadinya bisa naik taksi.",
            hint = "'walk' dan 'take a taxi' dalam bentuk lampau modal.",
            correctAnswer = "Why did you walk? You could have taken a taxi.",
            acceptedAlternatives = listOf("Why did you walk? You could've taken a taxi."),
            explanationId = "Peluang masa lalu yang terlewat: 'You could have taken a taxi.'. V3 dari 'take' adalah 'taken'. Sumber: English Grammar in Use - Fifth Edition, hlm. 55 & 341.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 55 & 341",
            vocabTags = listOf("walk", "could have taken", "taxi")
        ),
        QuizQuestion(
            id = "egi5_u27_q44",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya tidak mungkin memakai topi itu. Orang-orang akan menertawakan saya.",
            hint = "'wear that hat' dan 'laugh at me'.",
            correctAnswer = "I couldn't wear that hat. People would laugh at me.",
            acceptedAlternatives = listOf("I could not wear that hat. People would laugh at me."),
            explanationId = "'couldn't wear' dipakai untuk hal yang tidak mungkin Anda lakukan sekarang/dalam situasi pengandaian. Sumber: English Grammar in Use - Fifth Edition, hlm. 55 & 341.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 55 & 341",
            vocabTags = listOf("couldn't wear", "hat", "laugh at me")
        ),
        QuizQuestion(
            id = "egi5_u27_q45",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia tidak mungkin belajar lebih keras lagi.",
            hint = "Subjek 'He', bentuk negatif lampau 'couldn't have' + 'studied harder'.",
            correctAnswer = "He couldn't have studied harder.",
            acceptedAlternatives = listOf("He could not have studied harder."),
            explanationId = "Untuk menyatakan seseorang di masa lalu tidak mungkin berusaha lebih keras lagi, gunakan 'couldn't have studied harder'. Sumber: English Grammar in Use - Fifth Edition, hlm. 55 & 341.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 55 & 341",
            vocabTags = listOf("couldn't have studied", "harder")
        ),

        // --- 15 TRANSLATE EN -> ID ---
        QuizQuestion(
            id = "egi5_u27_q46",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "We could go to the cinema.",
            hint = "'could' di sini berfungsi sebagai saran untuk nanti malam.",
            correctAnswer = "Kita bisa pergi ke bioskop.",
            acceptedAlternatives = listOf("Kami bisa pergi ke bioskop.", "Kita dapat pergi ke bioskop."),
            explanationId = "'could go' menyatakan saran/opsi yang mungkin dilakukan sekarang atau masa depan. Sumber: English Grammar in Use - Fifth Edition, hlm. 54.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 54",
            vocabTags = listOf("could go", "cinema")
        ),
        QuizQuestion(
            id = "egi5_u27_q47",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "What shall we do tonight?",
            hint = "'tonight' = malam ini.",
            correctAnswer = "Apa yang akan kita lakukan malam ini?",
            acceptedAlternatives = listOf("Apa yang harus kita lakukan malam ini?", "Mau melakukan apa kita malam ini?"),
            explanationId = "Kalimat tanya ini sering memicu saran memakai 'could' ('We could go to the cinema.'). Sumber: English Grammar in Use - Fifth Edition, hlm. 54.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 54",
            vocabTags = listOf("shall", "tonight")
        ),
        QuizQuestion(
            id = "egi5_u27_q48",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I'm so tired, I could sleep for a week.",
            hint = "Ungkapan hiperbola saat sekarang.",
            correctAnswer = "Saya sangat lelah, rasanya saya bisa tidur selama seminggu.",
            acceptedAlternatives = listOf(
                "Saya sangat lelah, saya bisa tidur selama seminggu.",
                "Aku sangat lelah, rasanya aku bisa tidur selama seminggu."
            ),
            explanationId = "'could sleep' dipakai untuk menggambarkan perasaan sangat lelah saat ini secara tidak realistis/berlebihan. Sumber: English Grammar in Use - Fifth Edition, hlm. 54.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 54",
            vocabTags = listOf("tired", "could sleep", "week")
        ),
        QuizQuestion(
            id = "egi5_u27_q49",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "The story could be true, but I don't think it is.",
            hint = "'could be true' = bisa saja benar.",
            correctAnswer = "Cerita itu bisa saja benar, tetapi saya tidak yakin demikian.",
            acceptedAlternatives = listOf(
                "Cerita itu mungkin benar, tetapi saya tidak berpikir begitu.",
                "Cerita itu bisa saja benar, tapi aku rasa tidak."
            ),
            explanationId = "'could be true' menunjukkan kemungkinan sekarang yang masih diragukan pembicara. Sumber: English Grammar in Use - Fifth Edition, hlm. 54.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 54",
            vocabTags = listOf("story", "could be true")
        ),
        QuizQuestion(
            id = "egi5_u27_q50",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "She could get here at any time.",
            hint = "'at any time' = kapan saja.",
            correctAnswer = "Dia bisa tiba di sini kapan saja.",
            acceptedAlternatives = listOf("Dia bisa sampai di sini kapan saja.", "Dia mungkin tiba di sini kapan saja."),
            explanationId = "'could get here' menyatakan kemungkinan kedatangan di masa dekat. Sumber: English Grammar in Use - Fifth Edition, hlm. 54.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 54",
            vocabTags = listOf("could get here", "any time")
        ),
        QuizQuestion(
            id = "egi5_u27_q51",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I was so tired, I could have slept for a week.",
            hint = "Kalimat ini menceritakan masa lampau ('was' dan 'could have slept').",
            correctAnswer = "Saya tadi sangat lelah, rasanya saya bisa saja tidur selama seminggu.",
            acceptedAlternatives = listOf(
                "Saya sangat lelah, saya bisa saja tidur selama seminggu.",
                "Aku tadi sangat capek, rasanya aku bisa saja tidur seminggu."
            ),
            explanationId = "'could have slept' adalah bentuk masa lampau dari ungkapan hiperbola 'could sleep'. Sumber: English Grammar in Use - Fifth Edition, hlm. 54.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 54",
            vocabTags = listOf("could have slept", "tired")
        ),
        QuizQuestion(
            id = "egi5_u27_q52",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Why did you stay at a hotel? You could have stayed with me.",
            hint = "'could have stayed' = tadinya bisa menginap.",
            correctAnswer = "Mengapa kamu menginap di hotel? Kamu tadinya bisa menginap di rumahku.",
            acceptedAlternatives = listOf(
                "Mengapa kamu menginap di hotel? Kamu seharusnya bisa menginap denganku.",
                "Kenapa kamu tinggal di hotel? Kamu bisa saja menginap denganku."
            ),
            explanationId = "'could have stayed' menyatakan kesempatan di masa lalu yang tidak diambil. Sumber: English Grammar in Use - Fifth Edition, hlm. 54.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 54",
            vocabTags = listOf("hotel", "could have stayed")
        ),
        QuizQuestion(
            id = "egi5_u27_q53",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "David was lucky. He could have hurt himself when he fell.",
            hint = "'hurt himself' = melukai dirinya sendiri.",
            correctAnswer = "David beruntung. Dia bisa saja melukai dirinya sendiri saat jatuh.",
            acceptedAlternatives = listOf("David beruntung. Dia bisa saja melukai dirinya sendiri ketika dia jatuh."),
            explanationId = "'could have hurt' menunjukkan bahaya di masa lalu yang untungnya tidak terjadi. Sumber: English Grammar in Use - Fifth Edition, hlm. 54.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 54",
            vocabTags = listOf("lucky", "hurt himself", "fell")
        ),
        QuizQuestion(
            id = "egi5_u27_q54",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I couldn't live in a big city.",
            hint = "'couldn't' = tidak mungkin bisa (sekarang).",
            correctAnswer = "Saya tidak mungkin bisa tinggal di kota besar.",
            acceptedAlternatives = listOf("Saya tidak bisa tinggal di kota besar.", "Aku tidak mungkin tinggal di kota besar."),
            explanationId = "'couldn't live' menyatakan ketidakmungkinan atau ketidaksanggupan di masa sekarang. Sumber: English Grammar in Use - Fifth Edition, hlm. 55.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 55",
            vocabTags = listOf("couldn't live", "big city")
        ),
        QuizQuestion(
            id = "egi5_u27_q55",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "We had a really good holiday. It couldn't have been better.",
            hint = "'couldn't have been better' = tidak mungkin bisa lebih baik lagi.",
            correctAnswer = "Liburan kami sangat menyenangkan. Tidak mungkin bisa lebih baik lagi.",
            acceptedAlternatives = listOf("Kami mengalami liburan yang sangat menyenangkan. Itu tidak mungkin lebih baik lagi."),
            explanationId = "'couldn't have been better' menegaskan bahwa liburan masa lalu itu sudah sebaik mungkin. Sumber: English Grammar in Use - Fifth Edition, hlm. 55.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 55",
            vocabTags = listOf("holiday", "couldn't have been better")
        ),
        QuizQuestion(
            id = "egi5_u27_q56",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Why did you stay at home? You could have come out with us.",
            hint = "'come out with us' = ikut keluar bersama kami.",
            correctAnswer = "Mengapa kamu tinggal di rumah saja? Kamu tadinya bisa ikut keluar bersama kami.",
            acceptedAlternatives = listOf("Kenapa kamu di rumah saja? Kamu bisa saja ikut keluar bersama kami."),
            explanationId = "'could have come out' menyatakan pilihan di masa lalu yang tidak dilakukan. Sumber: English Grammar in Use - Fifth Edition, hlm. 55 & 341.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 55 & 341",
            vocabTags = listOf("stay at home", "come out")
        ),
        QuizQuestion(
            id = "egi5_u27_q57",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "It wasn't so bad. It could have been worse.",
            hint = "'worse' = lebih buruk / lebih parah.",
            correctAnswer = "Keadaannya tidak terlalu buruk. Tadinya bisa saja lebih parah.",
            acceptedAlternatives = listOf("Itu tidak terlalu buruk. Tadinya bisa saja lebih buruk."),
            explanationId = "'could have been worse' menyatakan kemungkinan buruk di masa lalu yang tidak terjadi. Sumber: English Grammar in Use - Fifth Edition, hlm. 55 & 341.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 55 & 341",
            vocabTags = listOf("wasn't so bad", "worse")
        ),
        QuizQuestion(
            id = "egi5_u27_q58",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Why did you walk? You could have taken a taxi.",
            hint = "'taken a taxi' = naik taksi.",
            correctAnswer = "Mengapa kamu berjalan kaki? Kamu tadinya bisa naik taksi.",
            acceptedAlternatives = listOf("Kenapa kamu jalan kaki? Kamu bisa saja naik taksi."),
            explanationId = "'could have taken' menyatakan alternatif masa lalu yang tidak digunakan. Sumber: English Grammar in Use - Fifth Edition, hlm. 55 & 341.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 55 & 341",
            vocabTags = listOf("walk", "taxi")
        ),
        QuizQuestion(
            id = "egi5_u27_q59",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I couldn't wear that hat. People would laugh at me.",
            hint = "'laugh at me' = menertawakan saya.",
            correctAnswer = "Saya tidak mungkin memakai topi itu. Orang-orang akan menertawakan saya.",
            acceptedAlternatives = listOf("Aku tidak mungkin memakai topi itu. Orang-orang akan menertawakanku."),
            explanationId = "'couldn't wear' menyatakan ketidakmungkinan saat ini/dalam situasi pengandaian. Sumber: English Grammar in Use - Fifth Edition, hlm. 55 & 341.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 55 & 341",
            vocabTags = listOf("hat", "laugh at me")
        ),
        QuizQuestion(
            id = "egi5_u27_q60",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 27,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Jack prepared for the exam as well as he could. He couldn't have studied harder.",
            hint = "'as well as he could' = sebaik mungkin.",
            correctAnswer = "Jack mempersiapkan ujian sebaik mungkin. Dia tidak mungkin belajar lebih keras lagi.",
            acceptedAlternatives = listOf("Jack bersiap untuk ujian sebaik yang dia bisa. Dia tidak mungkin belajar lebih keras."),
            explanationId = "'couldn't have studied harder' menegaskan usaha maksimal di masa lampau. Sumber: English Grammar in Use - Fifth Edition, hlm. 55 & 341.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 55 & 341",
            vocabTags = listOf("prepared", "exam", "studied harder")
        )
    )
}
