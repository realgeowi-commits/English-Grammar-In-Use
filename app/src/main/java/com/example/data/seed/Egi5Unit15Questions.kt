package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 15 — English Grammar in Use (Fifth Edition), hlm. 30–31 & kunci hlm. 339.
 * Past perfect (I had done)
 * Total: 25 soal (12 Pilihan Ganda, 6 Isian Kosong, 4 Terjemahan ID→EN, 3 Terjemahan EN→ID).
 */
internal object Egi5Unit15Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 12 MULTIPLE CHOICE ---
        // 1 (MC)
        QuizQuestion(
            id = "egi5_u15_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Sarah arrived at the party at 11 o'clock. Paul left at 10.30. So when Sarah arrived at the party, Paul ___ home.",
            hint = "Paul pulang lebih dulu sebelum Sarah tiba.",
            options = listOf("went", "has already gone", "had already gone", "was going"),
            correctAnswer = "had already gone",
            explanationId = "Kejadian yang sudah selesai sebelum titik waktu lain di masa lampau ('arrived') menggunakan Past perfect: 'had already gone home'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 30",
            vocabTags = listOf("had already gone", "arrived")
        ),
        // 2 (MC)
        QuizQuestion(
            id = "egi5_u15_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "When we got home last night, we found that somebody ___ into the flat.",
            hint = "Pembobolan terjadi sebelum kami sampai di rumah.",
            options = listOf("broke", "has broken", "had broken", "was breaking"),
            correctAnswer = "had broken",
            explanationId = "Aksi membobol terjadi lebih awal dari saat kami pulang ('got home'), sehingga wajib memakai Past perfect ('had broken into').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 30",
            vocabTags = listOf("broken into", "flat")
        ),
        // 3 (MC)
        QuizQuestion(
            id = "egi5_u15_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Karen didn't come to the cinema with us. She ___ the movie already.",
            hint = "Karen menonton film itu lebih dulu sebelum kami mengajaknya.",
            options = listOf("has seen", "saw", "had seen", "sees"),
            correctAnswer = "had seen",
            explanationId = "Gunakan Past perfect ('had seen' / 'd seen') karena ia sudah menontonnya sebelum momen masa lalu 'didn't come'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 30",
            vocabTags = listOf("cinema", "had seen")
        ),
        // 4 (MC)
        QuizQuestion(
            id = "egi5_u15_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The people sitting next to me on the plane were nervous. They ___ before.",
            hint = "Belum pernah terbang sebelum pengalaman penerbangan itu.",
            options = listOf("haven't flown", "didn't fly", "hadn't flown", "weren't flying"),
            correctAnswer = "hadn't flown",
            explanationId = "Untuk pengalaman yang belum pernah terjadi sebelum titik waktu di masa lalu ('were nervous'), gunakan Past perfect negatif: 'hadn't flown before'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 30",
            vocabTags = listOf("nervous", "hadn't flown")
        ),
        // 5 (MC)
        QuizQuestion(
            id = "egi5_u15_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I wasn't sure who she was. I ___ her before, but I couldn't remember where.",
            hint = "Konteksnya berada di masa lampau ('wasn't', 'couldn't').",
            options = listOf("'ve seen", "'d seen", "saw", "am seeing"),
            correctAnswer = "'d seen",
            explanationId = "Bandingkan: sekarang = 'I've seen her before'; masa lampau = 'I'd seen her before' (I had seen her before).",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 30",
            vocabTags = listOf("I'd seen", "before")
        ),
        // 6 (MC)
        QuizQuestion(
            id = "egi5_u15_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The house was dirty. They ___ it for weeks.",
            hint = "Rumahnya kotor pada masa lalu ('was dirty').",
            options = listOf("haven't cleaned", "hadn't cleaned", "didn't clean", "don't clean"),
            correctAnswer = "hadn't cleaned",
            explanationId = "Karena kondisi 'was dirty' berada di masa lampau, gunakan Past perfect negatif ('hadn't cleaned it for weeks').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 30",
            vocabTags = listOf("dirty", "hadn't cleaned")
        ),
        // 7 (MC)
        QuizQuestion(
            id = "egi5_u15_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "A: Was Tom there when you arrived?  B: Yes, but he ___ soon afterwards.",
            hint = "Tom masih ada saat kamu tiba, lalu pergi setelahnya.",
            options = listOf("had already left", "left", "has left", "had been"),
            correctAnswer = "left",
            explanationId = "Karena Tom pergi SETELAH kamu tiba ('Yes, but ... soon afterwards'), gunakan Past simple ('left'), bukan Past perfect.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 30",
            vocabTags = listOf("soon afterwards", "left")
        ),
        // 8 (MC)
        QuizQuestion(
            id = "egi5_u15_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Kate had just got home when I phoned. She ___ at her mother's house.",
            hint = "Kate baru pulang dari rumah ibunya sebelum saya menelepon.",
            options = listOf("was", "had been", "has been", "is"),
            correctAnswer = "had been",
            explanationId = "Keberadaan Kate di rumah ibunya sudah berakhir sebelum saya menelepon ('had just got home'), jadi gunakan Past perfect ('She'd been at her mother's house').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 30",
            vocabTags = listOf("had been", "just got home")
        ),
        // 9 (MC)
        QuizQuestion(
            id = "egi5_u15_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "There was a picture lying on the floor. It ___ off the wall.",
            hint = "Fotonya jatuh lebih dulu sebelum terlihat tergeletak di lantai.",
            options = listOf("fell", "has fallen", "had fallen", "was falling"),
            correctAnswer = "had fallen",
            explanationId = "Karena aksi jatuh terjadi lebih awal daripada saat kami melihat foto di lantai ('was lying'), gunakan Past perfect ('had fallen off the wall').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 31 & 339",
            vocabTags = listOf("picture", "had fallen")
        ),
        // 10 (MC)
        QuizQuestion(
            id = "egi5_u15_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "We were driving along the road when we saw a car which ___ down, so we stopped to help.",
            hint = "Mobilnya sudah mogok sebelum kami melihatnya.",
            options = listOf("broke", "has broken", "had broken", "was breaking"),
            correctAnswer = "had broken",
            explanationId = "Mobil tersebut mogok lebih awal sebelum kami melihatnya di jalan, sehingga tepat memakai Past perfect ('had broken down').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 31 & 339",
            vocabTags = listOf("saw a car", "had broken down")
        ),
        // 11 (MC)
        QuizQuestion(
            id = "egi5_u15_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I went to Laura's house this morning and rang her doorbell, but there was no answer. She ___ out.",
            hint = "Laura pergi keluar sebelum saya datang membunyikan bel.",
            options = listOf("went", "has gone", "had gone", "goes"),
            correctAnswer = "had gone",
            explanationId = "Karena Laura sudah keluar rumah lebih dulu sebelum saya membunyikan bel ('rang'), gunakan Past perfect ('She'd gone out').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 31 & 339",
            vocabTags = listOf("doorbell", "had gone out")
        ),
        // 12 (MC)
        QuizQuestion(
            id = "egi5_u15_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The house is dirty now. They ___ it for weeks.",
            hint = "Perhatikan kata kerja 'is' (masa SEKARANG).",
            options = listOf("hadn't cleaned", "haven't cleaned", "didn't clean", "won't clean"),
            correctAnswer = "haven't cleaned",
            explanationId = "Karena situasinya terjadi SEKARANG ('is dirty now'), gunakan Present perfect negatif ('haven't cleaned'), bukan Past perfect.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 30",
            vocabTags = listOf("dirty", "haven't cleaned")
        ),

        // --- 6 FILL IN THE BLANK ---
        // 13 (FIB)
        QuizQuestion(
            id = "egi5_u15_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "When I went back to my hometown after ten years, it ___ a lot. (change)",
            hint = "Perubahan terjadi sebelum saya kembali → Past perfect.",
            correctAnswer = "had changed",
            acceptedAlternatives = listOf("'d changed"),
            explanationId = "Perubahan kota terjadi lebih dulu sebelum momen kembali di masa lalu ('went back'), jadi gunakan 'had changed'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 31 & 339",
            vocabTags = listOf("had changed", "hometown")
        ),
        // 14 (FIB)
        QuizQuestion(
            id = "egi5_u15_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "He sang a very nice song. I ___ it before. (not / hear)",
            hint = "Past perfect negatif dari 'hear'.",
            correctAnswer = "hadn't heard",
            acceptedAlternatives = listOf("had not heard"),
            explanationId = "Belum pernah mendengar lagu itu sebelum ia menyanyikannya → gunakan Past perfect negatif: 'hadn't heard'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 31 & 339",
            vocabTags = listOf("hadn't heard", "before")
        ),
        // 15 (FIB)
        QuizQuestion(
            id = "egi5_u15_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "She couldn't come with us because she ___ to do something else. (arrange)",
            hint = "Ia sudah mengatur jadwal lain lebih dulu → Past perfect.",
            correctAnswer = "had arranged",
            acceptedAlternatives = listOf("'d arranged"),
            explanationId = "Mengatur rencana lain terjadi sebelum penolakannya ('couldn't come'), sehingga memakai Past perfect: 'had arranged'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 31 & 339",
            vocabTags = listOf("had arranged", "something else")
        ),
        // 16 (FIB)
        QuizQuestion(
            id = "egi5_u15_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "We were late for the cinema. The film ___ before we arrived. (already / start)",
            hint = "Past perfect dengan 'already': had + already + V3.",
            correctAnswer = "had already started",
            acceptedAlternatives = listOf("'d already started", "had started"),
            explanationId = "Film sudah mulai lebih dulu sebelum kami tiba terlambat → gunakan Past perfect: 'The film had already started.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 31 & 339",
            vocabTags = listOf("film", "had already started")
        ),
        // 17 (FIB)
        QuizQuestion(
            id = "egi5_u15_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "We went to a new restaurant last night. We ___ there before. (not / be)",
            hint = "Past perfect negatif dari 'be'.",
            correctAnswer = "hadn't been",
            acceptedAlternatives = listOf("had not been"),
            explanationId = "Belum pernah ke restoran itu sebelum tadi malam → gunakan Past perfect negatif: 'We hadn't been there before.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 31 & 339",
            vocabTags = listOf("hadn't been", "before")
        ),
        // 18 (FIB)
        QuizQuestion(
            id = "egi5_u15_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "They weren't hungry. They ___ just had lunch. (have — tulis auxiliary saja)",
            hint = "Bentuk lampau dari 'have' untuk Past perfect.",
            correctAnswer = "had",
            acceptedAlternatives = listOf("'d"),
            explanationId = "Auxiliary untuk semua subjek pada Past perfect adalah 'had': 'They'd just had lunch.' (They had just had lunch).",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 31 & 339",
            vocabTags = listOf("had just had", "lunch")
        ),

        // --- 4 TRANSLATE ID -> EN ---
        // 19 (ID->EN)
        QuizQuestion(
            id = "egi5_u15_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Ketika kami tiba di pesta, Paul sudah pulang.",
            hint = "Past simple ('arrived') + Past perfect ('had already gone home').",
            correctAnswer = "When we arrived at the party, Paul had already gone home.",
            acceptedAlternatives = listOf(
                "When we arrived at the party, Paul'd already gone home",
                "When we got to the party, Paul had already gone home"
            ),
            explanationId = "Kejadian yang terjadi lebih dulu (Paul pulang) wajib memakai Past perfect ('had already gone home'), sedangkan saat kami tiba memakai Past simple ('arrived').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 30",
            vocabTags = listOf("arrived", "had already gone")
        ),
        // 20 (ID->EN)
        QuizQuestion(
            id = "egi5_u15_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia sudah menonton film itu sebelumnya.",
            hint = "Gunakan Past perfect dengan 'already' ('had already seen').",
            correctAnswer = "She had already seen the movie.",
            acceptedAlternatives = listOf(
                "She'd already seen the movie",
                "She had already seen the film",
                "He had already seen the movie",
                "He'd already seen the movie",
                "He had already seen the film"
            ),
            explanationId = "Gunakan rumus Past perfect: subjek + had ('d) + already + V3 ('seen').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 30",
            vocabTags = listOf("already seen", "movie")
        ),
        // 21 (ID->EN)
        QuizQuestion(
            id = "egi5_u15_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Rumah itu kotor. Mereka belum membersihkannya selama berminggu-minggu.",
            hint = "Kalimat lampau 'The house was dirty.' + Past perfect negatif ('hadn't cleaned').",
            correctAnswer = "The house was dirty. They hadn't cleaned it for weeks.",
            acceptedAlternatives = listOf(
                "The house was dirty. They had not cleaned it for weeks"
            ),
            explanationId = "Karena kondisi 'was dirty' di masa lampau, kalimat kedua memakai Past perfect negatif ('hadn't cleaned it for weeks').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 30",
            vocabTags = listOf("dirty", "hadn't cleaned", "for weeks")
        ),
        // 22 (ID->EN)
        QuizQuestion(
            id = "egi5_u15_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Ia telah mengirim banyak email kepadanya, tetapi ia tidak pernah membalasnya.",
            hint = "Gunakan 'He'd sent' dan 'she'd never replied'.",
            correctAnswer = "He'd sent her lots of emails, but she'd never replied to them.",
            acceptedAlternatives = listOf(
                "He had sent her lots of emails, but she had never replied to them",
                "He had sent her a lot of emails, but she had never replied to them",
                "He'd sent her a lot of emails, but she'd never replied to them"
            ),
            explanationId = "Kedua tindakan tersebut terjadi lebih awal sebelum ia menerima telepon kejutan di masa lampau, sehingga keduanya memakai Past perfect.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 31 & 339",
            vocabTags = listOf("had sent", "never replied")
        ),

        // --- 3 TRANSLATE EN -> ID ---
        // 23 (EN->ID)
        QuizQuestion(
            id = "egi5_u15_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Was Tom there when you arrived? — No, he'd already left.",
            hint = "'he'd already left' = he had already left.",
            correctAnswer = "Apakah Tom ada di sana saat kamu tiba? — Tidak, dia sudah pergi.",
            acceptedAlternatives = listOf(
                "Apakah Tom ada di sana ketika kamu tiba? Tidak, ia sudah pergi lebih dulu",
                "Apa Tom ada waktu kamu datang? Tidak, dia sudah berangkat"
            ),
            explanationId = "Past perfect 'he'd already left' menegaskan bahwa kepergian Tom terjadi sebelum waktu kedatanganmu.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 30",
            vocabTags = listOf("arrived", "already left")
        ),
        // 24 (EN->ID)
        QuizQuestion(
            id = "egi5_u15_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Kate wasn't at home when I phoned. She was at her mother's house.",
            hint = "'was at her mother's house' = sedang berada di rumah ibunya saat itu.",
            correctAnswer = "Kate tidak ada di rumah saat saya menelepon. Dia sedang di rumah ibunya.",
            acceptedAlternatives = listOf(
                "Kate tidak di rumah ketika saya menelepon. Ia berada di rumah ibunya",
                "Kate sedang tidak di rumah waktu aku menelepon. Dia ada di rumah ibunya"
            ),
            explanationId = "Penggunaan Past simple 'She was' menunjukkan posisi Kate tepat pada saat telepon terjadi (berbeda dengan 'She'd been' yang berarti ia sudah kembali).",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 30",
            vocabTags = listOf("wasn't at home", "phoned")
        ),
        // 25 (EN->ID)
        QuizQuestion(
            id = "egi5_u15_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 15,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Yesterday James got a phone call from Amy. He was surprised.",
            hint = "'got a phone call' = mendapat telepon.",
            correctAnswer = "Kemarin James mendapat telepon dari Amy. Dia merasa terkejut.",
            acceptedAlternatives = listOf(
                "Kemarin James menerima telepon dari Amy. Ia terkejut",
                "Kemarin James ditelepon Amy. Dia kaget"
            ),
            explanationId = "Kalimat ini menetapkan titik waktu masa lampau ('got', 'was surprised') sebelum cerita mundur menggunakan Past perfect ('He'd sent...').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 31 & 339",
            vocabTags = listOf("phone call", "surprised")
        )
    )
}
