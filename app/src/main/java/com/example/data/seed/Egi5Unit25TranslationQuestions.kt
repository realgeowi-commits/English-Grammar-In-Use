package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 25 (Bagian 2 — Terjemahan) — English Grammar in Use (Fifth Edition), hlm. 50–51 & kunci hlm. 341.
 * when I do and when I've done / if and when
 * Berisi 15 Terjemahan Indonesia → Inggris + 15 Terjemahan Inggris → Indonesia = 30 soal.
 */
internal object Egi5Unit25TranslationQuestions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 15 TRANSLATE ID -> EN ---
        QuizQuestion(
            id = "egi5_u25_q31",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kami akan keluar ketika hujannya berhenti.",
            hint = "Setelah 'when', gunakan present simple: 'stops raining'.",
            correctAnswer = "We'll go out when it stops raining.",
            acceptedAlternatives = listOf("We will go out when it stops raining."),
            explanationId = "Setelah 'when', jangan gunakan 'will'; gunakan present simple. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("when", "stops raining")
        ),
        QuizQuestion(
            id = "egi5_u25_q32",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya akan meneleponmu segera setelah saya sampai di rumah.",
            hint = "Gunakan 'I'll phone you as soon as I get home.'.",
            correctAnswer = "I'll phone you as soon as I get home.",
            acceptedAlternatives = listOf(
                "I will phone you as soon as I get home.",
                "I'll call you as soon as I get home."
            ),
            explanationId = "Gunakan present simple setelah 'as soon as'. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("as soon as", "get home")
        ),
        QuizQuestion(
            id = "egi5_u25_q33",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Tunggu di sini sampai saya kembali.",
            hint = "Gunakan 'Wait here until I come back.'.",
            correctAnswer = "Wait here until I come back.",
            explanationId = "Setelah 'until', gunakan present simple ('come back'). Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("until", "come back")
        ),
        QuizQuestion(
            id = "egi5_u25_q34",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya akan menemuimu sebelum kamu berangkat.",
            hint = "Gunakan 'I'll see you before you leave.'.",
            correctAnswer = "I'll see you before you leave.",
            acceptedAlternatives = listOf("I will see you before you leave."),
            explanationId = "Gunakan present simple setelah 'before'. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("before", "leave")
        ),
        QuizQuestion(
            id = "egi5_u25_q35",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Bolehkah saya meminjam buku itu setelah kamu selesai membacanya?",
            hint = "Gunakan present perfect: 'when you've finished it?'.",
            correctAnswer = "Can I borrow that book when you've finished it?",
            acceptedAlternatives = listOf("Can I borrow that book when you have finished it?"),
            explanationId = "Present perfect menegaskan kegiatan pertama selesai dulu sebelum kegiatan kedua. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("borrow", "when you've finished")
        ),
        QuizQuestion(
            id = "egi5_u25_q36",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Tunggu sampai dia (laki-laki) pergi.",
            hint = "Gunakan 'Wait until he has gone.'.",
            correctAnswer = "Wait until he has gone.",
            acceptedAlternatives = listOf("Wait until he's gone.", "Wait until he goes."),
            explanationId = "Present perfect setelah 'until' menekankan tindakan pergi sudah selesai dulu. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("until", "has gone")
        ),
        QuizQuestion(
            id = "egi5_u25_q37",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Setelah saya selesai menelepon Kate, kita bisa makan malam.",
            hint = "Gunakan 'When I've phoned Kate, we can have dinner.'.",
            correctAnswer = "When I've phoned Kate, we can have dinner.",
            acceptedAlternatives = listOf(
                "When I have phoned Kate, we can have dinner.",
                "When I've called Kate, we can have dinner."
            ),
            explanationId = "Gunakan present perfect untuk menegaskan menelepon selesai dulu sebelum makan malam. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("phoned", "have dinner")
        ),
        QuizQuestion(
            id = "egi5_u25_q38",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Ketika saya menelepon Kate, saya akan menanyakan soal pestanya.",
            hint = "Terjadi bersamaan → 'When I phone Kate, I'll ask her about the party.'.",
            correctAnswer = "When I phone Kate, I'll ask her about the party.",
            acceptedAlternatives = listOf(
                "When I call Kate, I'll ask her about the party.",
                "When I phone Kate, I will ask her about the party."
            ),
            explanationId = "Gunakan present simple ('When I phone') karena kedua tindakan terjadi bersamaan. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("phone Kate", "party")
        ),
        QuizQuestion(
            id = "egi5_u25_q39",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kita akan basah kuyup jika kita keluar.",
            hint = "Gunakan 'We'll get wet if we go out.'.",
            correctAnswer = "We'll get wet if we go out.",
            acceptedAlternatives = listOf("We will get wet if we go out."),
            explanationId = "Setelah 'if', gunakan present simple ('go out'), bukan 'will go'. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("get wet", "if we go out")
        ),
        QuizQuestion(
            id = "egi5_u25_q40",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya akan marah jika hal itu terjadi lagi.",
            hint = "Gunakan 'I'll be angry if it happens again.'.",
            correctAnswer = "I'll be angry if it happens again.",
            acceptedAlternatives = listOf("I will be angry if it happens again."),
            explanationId = "Setelah 'if', gunakan present simple ('happens'). Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("angry", "happens again")
        ),
        QuizQuestion(
            id = "egi5_u25_q41",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Jika kita tidak bergegas, kita akan terlambat.",
            hint = "Gunakan 'If we don't hurry, we'll be late.'.",
            correctAnswer = "If we don't hurry, we'll be late.",
            acceptedAlternatives = listOf("If we do not hurry, we will be late."),
            explanationId = "Gunakan present simple negatif setelah 'if'. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("don't hurry", "late")
        ),
        QuizQuestion(
            id = "egi5_u25_q42",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Ketika saya keluar, saya akan membeli roti. (pasti keluar)",
            hint = "Pasti terjadi → 'When I go out, I'll get some bread.'.",
            correctAnswer = "When I go out, I'll get some bread.",
            acceptedAlternatives = listOf(
                "When I go out, I will get some bread.",
                "When I go out, I'll buy some bread."
            ),
            explanationId = "Gunakan 'when' untuk tindakan yang pasti terjadi. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("when", "bread")
        ),
        QuizQuestion(
            id = "egi5_u25_q43",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Jika saya keluar, saya akan membeli roti. (belum pasti)",
            hint = "Mungkin terjadi → 'If I go out, I'll get some bread.'.",
            correctAnswer = "If I go out, I'll get some bread.",
            acceptedAlternatives = listOf(
                "If I go out, I will get some bread.",
                "If I go out, I'll buy some bread."
            ),
            explanationId = "Gunakan 'if' untuk tindakan yang belum pasti/mungkin terjadi. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("if", "bread")
        ),
        QuizQuestion(
            id = "egi5_u25_q44",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Jika nanti sore turun hujan, saya tidak akan keluar.",
            hint = "Gunakan 'If it's raining this evening, I won't go out.'.",
            correctAnswer = "If it's raining this evening, I won't go out.",
            acceptedAlternatives = listOf("If it rains this evening, I won't go out."),
            explanationId = "Gunakan 'if' karena hujan adalah kemungkinan, bukan kepastian. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("if", "raining", "this evening")
        ),
        QuizQuestion(
            id = "egi5_u25_q45",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Jangan khawatir jika saya terlambat malam ini.",
            hint = "Gunakan 'Don't worry if I'm late tonight.'.",
            correctAnswer = "Don't worry if I'm late tonight.",
            acceptedAlternatives = listOf("Do not worry if I am late tonight."),
            explanationId = "Gunakan 'if' untuk kemungkinan keterlambatan. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("Don't worry", "late tonight")
        ),

        // --- 15 TRANSLATE EN -> ID ---
        QuizQuestion(
            id = "egi5_u25_q46",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "We'll go out when it stops raining.",
            hint = "'stops raining' = hujannya berhenti.",
            correctAnswer = "Kami akan keluar ketika hujannya berhenti.",
            acceptedAlternatives = listOf("Kita akan keluar saat hujan berhenti."),
            explanationId = "Present simple digunakan setelah 'when' untuk makna masa depan. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("when", "stops raining")
        ),
        QuizQuestion(
            id = "egi5_u25_q47",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I'll phone you as soon as I get home.",
            hint = "'as soon as' = segera setelah.",
            correctAnswer = "Saya akan meneleponmu segera setelah saya sampai di rumah.",
            acceptedAlternatives = listOf("Aku akan meneleponmu begitu sampai di rumah."),
            explanationId = "'as soon as' diikuti present simple untuk masa depan. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("as soon as", "get home")
        ),
        QuizQuestion(
            id = "egi5_u25_q48",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Wait here until I come back.",
            hint = "'until' = sampai / hingga.",
            correctAnswer = "Tunggu di sini sampai saya kembali.",
            acceptedAlternatives = listOf("Tunggu di sini hingga saya kembali."),
            explanationId = "'until' diikuti present simple. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("until", "come back")
        ),
        QuizQuestion(
            id = "egi5_u25_q49",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I'll see you before you leave.",
            hint = "'before you leave' = sebelum kamu berangkat.",
            correctAnswer = "Saya akan menemuimu sebelum kamu berangkat.",
            acceptedAlternatives = listOf("Saya akan bertemu denganmu sebelum kamu pergi."),
            explanationId = "'before' diikuti present simple meskipun bermakna masa depan. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("before", "leave")
        ),
        QuizQuestion(
            id = "egi5_u25_q50",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Can I borrow that book when you've finished it?",
            hint = "'borrow' = meminjam.",
            correctAnswer = "Bolehkah saya meminjam buku itu setelah kamu selesai membacanya?",
            acceptedAlternatives = listOf("Bisa saya pinjam buku itu kalau kamu sudah selesai?"),
            explanationId = "Present perfect menekankan kegiatan membaca selesai dulu. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("borrow", "finished")
        ),
        QuizQuestion(
            id = "egi5_u25_q51",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Don't say anything while Ian is here. Wait until he has gone.",
            hint = "'while' = selama / selagi.",
            correctAnswer = "Jangan katakan apa-apa selama Ian di sini. Tunggu sampai dia pergi.",
            acceptedAlternatives = listOf("Jangan bilang apa-apa selagi Ian ada di sini. Tunggu sampai dia pergi."),
            explanationId = "'until he has gone' menggunakan present perfect untuk urutan waktu yang jelas. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("while", "has gone")
        ),
        QuizQuestion(
            id = "egi5_u25_q52",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "When I've phoned Kate, we can have dinner.",
            hint = "Menelepon dulu sampai selesai, baru makan malam.",
            correctAnswer = "Setelah saya selesai menelepon Kate, kita bisa makan malam.",
            acceptedAlternatives = listOf("Begitu saya selesai menelepon Kate, kita bisa makan malam."),
            explanationId = "Present perfect menegaskan tindakan pertama selesai sebelum makan malam. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("phoned", "have dinner")
        ),
        QuizQuestion(
            id = "egi5_u25_q53",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "When I phone Kate, I'll ask her about the party.",
            hint = "Menanyakan saat sedang menelepon.",
            correctAnswer = "Ketika saya menelepon Kate, saya akan menanyakan soal pestanya.",
            acceptedAlternatives = listOf("Saat saya menelepon Kate, saya akan bertanya tentang pestanya."),
            explanationId = "Present simple digunakan karena dua tindakan terjadi bersamaan. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("phone Kate", "party")
        ),
        QuizQuestion(
            id = "egi5_u25_q54",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "It's raining hard. We'll get wet if we go out.",
            hint = "'raining hard' = hujan deras.",
            correctAnswer = "Hujannya deras. Kita akan basah kuyup jika kita keluar.",
            acceptedAlternatives = listOf("Hujan turun deras. Kami akan kebasahan kalau keluar."),
            explanationId = "Setelah 'if', gunakan present simple ('go out'). Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("raining hard", "get wet")
        ),
        QuizQuestion(
            id = "egi5_u25_q55",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I'll be angry if it happens again.",
            hint = "'happens again' = terjadi lagi.",
            correctAnswer = "Saya akan marah jika hal itu terjadi lagi.",
            acceptedAlternatives = listOf("Aku akan marah kalau itu terjadi lagi."),
            explanationId = "Present simple setelah 'if' untuk kemungkinan di masa depan. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("angry", "happens again")
        ),
        QuizQuestion(
            id = "egi5_u25_q56",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Hurry up! If we don't hurry, we'll be late.",
            hint = "'hurry up' = cepat / bergegas.",
            correctAnswer = "Cepat! Jika kita tidak bergegas, kita akan terlambat.",
            acceptedAlternatives = listOf("Cepatlah! Kalau kita tidak cepat, kita akan telat."),
            explanationId = "Gunakan present simple negatif setelah 'if'. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("hurry up", "be late")
        ),
        QuizQuestion(
            id = "egi5_u25_q57",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I'm going out later. When I go out, I'll get some bread.",
            hint = "Pasti keluar nanti ('when').",
            correctAnswer = "Saya akan keluar nanti. Ketika saya keluar, saya akan membeli roti.",
            acceptedAlternatives = listOf("Saya akan pergi keluar nanti. Saat keluar, saya akan beli roti."),
            explanationId = "'when' dipakai karena pembicara yakin akan keluar nanti. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("when", "bread")
        ),
        QuizQuestion(
            id = "egi5_u25_q58",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I might go out later. If I go out, I'll get some bread.",
            hint = "Mungkin keluar nanti ('if').",
            correctAnswer = "Saya mungkin akan keluar nanti. Jika saya keluar, saya akan membeli roti.",
            acceptedAlternatives = listOf("Saya mungkin keluar nanti. Kalau saya keluar, saya akan beli roti."),
            explanationId = "'if' dipakai karena pembicara belum pasti akan keluar. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("if", "might go out")
        ),
        QuizQuestion(
            id = "egi5_u25_q59",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "If it's raining this evening, I won't go out.",
            hint = "Kemungkinan hujan nanti sore.",
            correctAnswer = "Jika nanti sore turun hujan, saya tidak akan keluar.",
            acceptedAlternatives = listOf("Kalau nanti malam hujan, saya tidak akan keluar."),
            explanationId = "'if' digunakan untuk hal yang mungkin terjadi (hujan). Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("raining", "this evening")
        ),
        QuizQuestion(
            id = "egi5_u25_q60",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 25,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Don't worry if I'm late tonight.",
            hint = "Kemungkinan terlambat malam ini.",
            correctAnswer = "Jangan khawatir jika saya terlambat malam ini.",
            acceptedAlternatives = listOf("Jangan khawatir kalau saya pulang terlambat malam ini."),
            explanationId = "'if' dipakai karena keterlambatan belum pasti terjadi. Sumber: English Grammar in Use - Fifth Edition, hlm. 50.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 50",
            vocabTags = listOf("don't worry", "late tonight")
        )
    )
}
