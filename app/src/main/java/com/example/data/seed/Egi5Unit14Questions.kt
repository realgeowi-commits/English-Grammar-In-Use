package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 14 — English Grammar in Use (Fifth Edition), hlm. 28–29 & kunci hlm. 338–339.
 * Present perfect and past 2 (I have done and I did)
 * Total: 25 soal (12 Pilihan Ganda, 6 Isian Kosong, 4 Terjemahan ID→EN, 3 Terjemahan EN→ID).
 */
internal object Egi5Unit14Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 12 MULTIPLE CHOICE ---
        // 1 (MC)
        QuizQuestion(
            id = "egi5_u14_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "It ___ very cold yesterday.",
            hint = "'yesterday' adalah waktu lampau yang sudah selesai.",
            options = listOf("has been", "was", "is", "has"),
            correctAnswer = "was",
            explanationId = "JANGAN pakai Present perfect dengan 'yesterday'. Gunakan Past simple: 'It was very cold yesterday.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 28",
            vocabTags = listOf("yesterday", "was", "cold")
        ),
        // 2 (MC)
        QuizQuestion(
            id = "egi5_u14_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Paul and Lucy ___ ten minutes ago.",
            hint = "Frasa '... ago' selalu berpasangan dengan Past simple.",
            options = listOf("have arrived", "arrived", "arrive", "are arriving"),
            correctAnswer = "arrived",
            explanationId = "Keterangan waktu 'ten minutes ago' menunjukkan waktu lampau yang sudah selesai, sehingga WAJIB memakai Past simple ('arrived').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 28",
            vocabTags = listOf("ago", "arrived")
        ),
        // 3 (MC)
        QuizQuestion(
            id = "egi5_u14_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "What time ___ work?",
            hint = "Pertanyaan 'What time ... ?' selalu memakai Past simple.",
            options = listOf("have you finished", "did you finish", "do you finish", "finished you"),
            correctAnswer = "did you finish",
            explanationId = "Untuk menanyakan waktu spesifik dengan 'When ... ?' atau 'What time ... ?', selalu gunakan Past simple: 'What time did you finish work?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 28",
            vocabTags = listOf("what time", "did you finish")
        ),
        // 4 (MC)
        QuizQuestion(
            id = "egi5_u14_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I ___ a new car last week.",
            hint = "'last week' adalah waktu yang sudah selesai.",
            options = listOf("have bought", "bought", "buy", "am buying"),
            correctAnswer = "bought",
            explanationId = "Karena ada keterangan 'last week' (minggu lalu sudah berakhir), gunakan Past simple ('bought').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 29 & 338–339",
            vocabTags = listOf("last week", "bought")
        ),
        // 5 (MC)
        QuizQuestion(
            id = "egi5_u14_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Where ___ yesterday evening?",
            hint = "'yesterday evening' adalah waktu lampau yang sudah berakhir.",
            options = listOf("have you been", "were you", "are you", "did you be"),
            correctAnswer = "were you",
            explanationId = "Gunakan Past simple ('were you') dengan keterangan waktu selesai 'yesterday evening'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 29 & 338–339",
            vocabTags = listOf("yesterday evening", "were you")
        ),
        // 6 (MC)
        QuizQuestion(
            id = "egi5_u14_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Maria left school ___.",
            hint = "Tahun lampau spesifik memakai 'in 1999' bersama Past simple.",
            options = listOf("since 1999", "in 1999", "for 1999", "recently"),
            correctAnswer = "in 1999",
            explanationId = "Kata kerja Past simple 'left' cocok dengan waktu selesai 'in 1999', bukan 'since 1999' atau 'recently'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 29 & 338–339",
            vocabTags = listOf("left school", "in 1999")
        ),
        // 7 (MC)
        QuizQuestion(
            id = "egi5_u14_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I ___ a lot of work today.",
            hint = "'today' adalah periode yang belum berakhir sampai sekarang.",
            options = listOf("did", "have done", "am done", "do"),
            correctAnswer = "have done",
            explanationId = "Periode 'today' masih berlangsung hingga saat ini, sehingga gunakan Present perfect ('have done').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 28",
            vocabTags = listOf("today", "have done")
        ),
        // 8 (MC)
        QuizQuestion(
            id = "egi5_u14_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "It ___ this week.",
            hint = "'this week' adalah periode waktu yang masih berjalan.",
            options = listOf("didn't rain", "hasn't rained", "doesn't rain", "wasn't rain"),
            correctAnswer = "hasn't rained",
            explanationId = "Karena 'this week' belum berakhir, gunakan Present perfect ('hasn't rained'). Bandingkan dengan 'It didn't rain last week.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 28",
            vocabTags = listOf("this week", "hasn't rained")
        ),
        // 9 (MC)
        QuizQuestion(
            id = "egi5_u14_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "(Now it is 3 pm.) ___ Anna this morning?",
            hint = "Sekarang sudah sore, artinya 'this morning' sudah selesai.",
            options = listOf("Have you seen", "Did you see", "Are you seeing", "Do you see"),
            correctAnswer = "Did you see",
            explanationId = "Karena sekarang sudah jam 3 sore, waktu 'this morning' sudah selesai. Jadi gunakan Past simple ('Did you see Anna this morning?').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 28",
            vocabTags = listOf("this morning", "did you see")
        ),
        // 10 (MC)
        QuizQuestion(
            id = "egi5_u14_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Emily ___ a lot of money this year.",
            hint = "'this year' belum berakhir.",
            options = listOf("earned", "has earned", "was earning", "earns"),
            correctAnswer = "has earned",
            explanationId = "Gunakan Present perfect ('has earned') untuk periode yang belum berakhir seperti 'this year'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 29 & 338–339",
            vocabTags = listOf("this year", "has earned")
        ),
        // 11 (MC)
        QuizQuestion(
            id = "egi5_u14_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Edward ___ in a bank for 15 years. Then he gave it up. Now he works as a gardener.",
            hint = "Pekerjaan di bank sudah berakhir.",
            options = listOf("has worked", "worked", "has been working", "works"),
            correctAnswer = "worked",
            explanationId = "Meski memakai 'for 15 years', Edward sudah berhenti dari bank itu sehingga periode tersebut sudah selesai → wajib Past simple ('worked').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 29 & 338–339",
            vocabTags = listOf("worked", "for 15 years", "gave it up")
        ),
        // 12 (MC)
        QuizQuestion(
            id = "egi5_u14_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "My grandfather died before I was born. I ___ him.",
            hint = "Kesempatan bertemu kakek sudah tidak ada lagi (sudah berakhir).",
            options = listOf("have never met", "never met", "don't meet", "haven't met"),
            correctAnswer = "never met",
            explanationId = "Karena kakek sudah meninggal sebelum saya lahir, gunakan Past simple ('never met'), bukan 'have never met'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 29 & 338–339",
            vocabTags = listOf("died", "before I was born", "never met")
        ),

        // --- 6 FILL IN THE BLANK ---
        // 13 (FIB)
        QuizQuestion(
            id = "egi5_u14_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "When ___ this bridge built? (be)",
            hint = "Pertanyaan 'When ... ?' dalam kalimat pasif → Past simple.",
            correctAnswer = "was",
            acceptedAlternatives = listOf(),
            explanationId = "Pertanyaan dengan 'When ... ?' selalu memakai Past simple. Subjeknya tunggal ('this bridge'), jadi gunakan 'was'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 29 & 338–339",
            vocabTags = listOf("when", "was", "bridge built")
        ),
        // 14 (FIB)
        QuizQuestion(
            id = "egi5_u14_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "The weather ___ cold recently. (be)",
            hint = "'recently' menunjukkan waktu hingga sekarang → Present perfect.",
            correctAnswer = "has been",
            acceptedAlternatives = listOf("'s been"),
            explanationId = "'Recently' merujuk pada periode akhir-akhir ini sampai sekarang, sehingga gunakan Present perfect: 'has been'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 29 & 338–339",
            vocabTags = listOf("recently", "has been")
        ),
        // 15 (FIB)
        QuizQuestion(
            id = "egi5_u14_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I ___ any fruit yesterday. (not / eat)",
            hint = "'yesterday' adalah waktu selesai → Past simple negatif.",
            correctAnswer = "didn't eat",
            acceptedAlternatives = listOf("did not eat"),
            explanationId = "Dengan 'yesterday', wajib menggunakan Past simple negatif: 'didn't eat'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 29 & 338–339",
            vocabTags = listOf("yesterday", "didn't eat")
        ),
        // 16 (FIB)
        QuizQuestion(
            id = "egi5_u14_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I ___ any fruit today. (not / eat)",
            hint = "'today' masih berjalan → Present perfect negatif.",
            correctAnswer = "haven't eaten",
            acceptedAlternatives = listOf("have not eaten"),
            explanationId = "Karena hari ini ('today') belum selesai, gunakan Present perfect negatif: 'haven't eaten'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 29 & 338–339",
            vocabTags = listOf("today", "haven't eaten")
        ),
        // 17 (FIB)
        QuizQuestion(
            id = "egi5_u14_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Jack lives in Los Angeles. He ___ there for seven years. (live)",
            hint = "Jack masih tinggal di Los Angeles sampai sekarang.",
            correctAnswer = "has lived",
            acceptedAlternatives = listOf("'s lived", "has been living"),
            explanationId = "Karena Jack masih tinggal di Los Angeles hingga kini, gunakan Present perfect: 'has lived' (atau 'has been living').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 28",
            vocabTags = listOf("has lived", "for seven years")
        ),
        // 18 (FIB)
        QuizQuestion(
            id = "egi5_u14_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I ___ here from 2010 to 2014. (work)",
            hint = "Rentang waktu 'from 2010 to 2014' sudah selesai.",
            correctAnswer = "worked",
            acceptedAlternatives = listOf(),
            explanationId = "Rentang tahun 'from 2010 to 2014' sudah berakhir di masa lalu, sehingga wajib memakai Past simple ('worked').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 28",
            vocabTags = listOf("worked", "from 2010 to 2014")
        ),

        // --- 4 TRANSLATE ID -> EN ---
        // 19 (ID->EN)
        QuizQuestion(
            id = "egi5_u14_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Apakah kamu makan banyak permen waktu masih kecil?",
            hint = "'when you were a child' = waktu sudah selesai → Past simple.",
            correctAnswer = "Did you eat a lot of sweets when you were a child?",
            acceptedAlternatives = listOf(
                "Did you eat lots of sweets when you were a child",
                "Did you eat a lot of candy when you were a child"
            ),
            explanationId = "Klausa 'when you were a child' menunjukkan masa lampau yang sudah selesai, sehingga gunakan Past simple ('Did you eat ...').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 28",
            vocabTags = listOf("sweets", "when you were a child")
        ),
        // 20 (ID->EN)
        QuizQuestion(
            id = "egi5_u14_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kapan teman-temanmu tiba?",
            hint = "Pertanyaan 'When ... ?' wajib menggunakan Past simple.",
            correctAnswer = "When did your friends arrive?",
            acceptedAlternatives = listOf("When did your friend arrive"),
            explanationId = "Semua pertanyaan yang dimulai dengan 'When ... ?' untuk kejadian lampau memakai Past simple: 'When did your friends arrive?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 28",
            vocabTags = listOf("when", "arrive")
        ),
        // 21 (ID->EN)
        QuizQuestion(
            id = "egi5_u14_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Tom kehilangan kuncinya kemarin.",
            hint = "Ada kata 'yesterday' → wajib Past simple.",
            correctAnswer = "Tom lost his key yesterday.",
            acceptedAlternatives = listOf("Tom lost his keys yesterday"),
            explanationId = "Bandingkan: tanpa waktu spesifik = 'Tom has lost his key', namun dengan 'yesterday' WAJIB Past simple = 'Tom lost his key yesterday.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 28",
            vocabTags = listOf("lost", "yesterday")
        ),
        // 22 (ID->EN)
        QuizQuestion(
            id = "egi5_u14_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Di sini sangat hangat sejak kami tiba.",
            hint = "Periode sejak tiba hingga sekarang → Present perfect ('It's been ...').",
            correctAnswer = "It has been very warm here since we arrived.",
            acceptedAlternatives = listOf(
                "It's been very warm here since we arrived"
            ),
            explanationId = "Periode 'since we arrived' masih berlanjut hingga sekarang, jadi klausa utamanya memakai Present perfect ('It's been very warm here').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 29 & 338–339",
            vocabTags = listOf("warm", "since we arrived")
        ),

        // --- 3 TRANSLATE EN -> ID ---
        // 23 (EN->ID)
        QuizQuestion(
            id = "egi5_u14_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "There was a bus drivers' strike last week, so there were no buses.",
            hint = "'strike' = mogok kerja.",
            correctAnswer = "Ada mogok kerja sopir bus minggu lalu, jadi tidak ada bus.",
            acceptedAlternatives = listOf(
                "Terjadi pemogokan sopir bus minggu lalu sehingga tidak ada bus",
                "Minggu lalu ada mogok sopir bus, jadi tidak ada bus",
                "Ada pemogokan pengemudi bus minggu lalu jadi tidak ada bus"
            ),
            explanationId = "Karena terjadi 'last week' (sudah selesai), kedua klausa menggunakan Past simple ('was' dan 'were').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 29 & 338–339",
            vocabTags = listOf("strike", "last week")
        ),
        // 24 (EN->ID)
        QuizQuestion(
            id = "egi5_u14_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Jack lived in New York for ten years. Now he lives in Los Angeles.",
            hint = "'lived' menunjukkan masa tinggal yang sudah berakhir.",
            correctAnswer = "Jack tinggal di New York selama sepuluh tahun. Sekarang dia tinggal di Los Angeles.",
            acceptedAlternatives = listOf(
                "Jack dulu tinggal di New York selama sepuluh tahun. Sekarang ia tinggal di Los Angeles",
                "Jack pernah tinggal di New York selama 10 tahun. Sekarang dia tinggal di Los Angeles"
            ),
            explanationId = "Past simple 'lived' dipakai karena Jack tidak lagi tinggal di New York sekarang.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 28",
            vocabTags = listOf("lived", "for ten years")
        ),
        // 25 (EN->ID)
        QuizQuestion(
            id = "egi5_u14_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 14,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "She didn't earn so much last year.",
            hint = "'earn' = menghasilkan (uang/gaji).",
            correctAnswer = "Dia tidak menghasilkan sebanyak itu tahun lalu.",
            acceptedAlternatives = listOf(
                "Ia tidak menghasilkan banyak uang tahun lalu",
                "Dia tidak mendapat penghasilan sebanyak itu tahun lalu",
                "Ia tidak memperoleh sebanyak itu tahun lalu"
            ),
            explanationId = "Dengan 'last year' yang sudah selesai, kalimat memakai Past simple negatif ('didn't earn').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 29 & 338–339",
            vocabTags = listOf("earn", "last year")
        )
    )
}
