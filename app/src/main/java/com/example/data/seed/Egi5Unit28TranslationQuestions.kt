package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 28 (Bagian 2 — Terjemahan) — English Grammar in Use - Fifth Edition, hlm. 56–57 & kunci hlm. 341.
 * must and can't
 * Berisi 15 Terjemahan Indonesia → Inggris + 15 Terjemahan Inggris → Indonesia = 30 soal.
 */
internal object Egi5Unit28TranslationQuestions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 15 TRANSLATE ID -> EN ---
        QuizQuestion(
            id = "egi5_u28_q31",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kamu pasti lelah.",
            hint = "Kesimpulan yakin benar saat ini dengan 'must be'.",
            correctAnswer = "You must be tired.",
            explanationId = "Gunakan 'must be' ketika Anda yakin sesuatu benar berdasarkan bukti saat ini. Sumber: English Grammar in Use - Fifth Edition, hlm. 56.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 56",
            vocabTags = listOf("must be", "tired")
        ),
        QuizQuestion(
            id = "egi5_u28_q32",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kamu pasti bercanda.",
            hint = "Bentuk continuous setelah 'must': 'be joking'.",
            correctAnswer = "You must be joking.",
            explanationId = "'You must be joking.' dipakai saat yakin lawan bicara sedang bercanda. Sumber: English Grammar in Use - Fifth Edition, hlm. 56.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 56",
            vocabTags = listOf("must be joking")
        ),
        QuizQuestion(
            id = "egi5_u28_q33",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kamu baru saja makan siang. Kamu tidak mungkin sudah lapar lagi.",
            hint = "'just had lunch' dan 'can't be hungry already'.",
            correctAnswer = "You've just had lunch. You can't be hungry already.",
            acceptedAlternatives = listOf(
                "You have just had lunch. You can't be hungry already.",
                "You've just had lunch. You cannot be hungry already."
            ),
            explanationId = "Gunakan 'can't' (bukan 'mustn't') untuk yakin sesuatu tidak mungkin benar. Sumber: English Grammar in Use - Fifth Edition, hlm. 56.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 56",
            vocabTags = listOf("just had lunch", "can't be hungry")
        ),
        QuizQuestion(
            id = "egi5_u28_q34",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Mereka tidak mungkin mengenal banyak orang.",
            hint = "Subjek 'They', gunakan 'can't know'.",
            correctAnswer = "They can't know many people.",
            acceptedAlternatives = listOf("They cannot know many people."),
            explanationId = "'can't know' dipakai untuk kesimpulan logis negatif saat ini. Sumber: English Grammar in Use - Fifth Edition, hlm. 56.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 56",
            vocabTags = listOf("can't know", "many people")
        ),
        QuizQuestion(
            id = "egi5_u28_q35",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Tidak ada siapa-siapa di rumah. Mereka pasti sudah pergi keluar.",
            hint = "'There's nobody at home.' + 'must have gone out'.",
            correctAnswer = "There's nobody at home. They must have gone out.",
            acceptedAlternatives = listOf(
                "There is nobody at home. They must have gone out.",
                "There's nobody at home. They must've gone out."
            ),
            explanationId = "Untuk kesimpulan logis positif masa lampau, gunakan 'must have gone out'. Sumber: English Grammar in Use - Fifth Edition, hlm. 56.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 56",
            vocabTags = listOf("nobody at home", "must have gone out")
        ),
        QuizQuestion(
            id = "egi5_u28_q36",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya pasti menjatuhkannya di suatu tempat.",
            hint = "Modal perfect dari 'drop' + 'somewhere'.",
            correctAnswer = "I must have dropped it somewhere.",
            acceptedAlternatives = listOf("I must've dropped it somewhere."),
            explanationId = "Gunakan 'must have + V3' ('dropped') untuk kesimpulan kejadian lampau. Sumber: English Grammar in Use - Fifth Edition, hlm. 56.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 56",
            vocabTags = listOf("must have dropped", "somewhere")
        ),
        QuizQuestion(
            id = "egi5_u28_q37",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia tidak mungkin sudah menerima pesan saya.",
            hint = "Subjek 'She', gunakan 'can't have got' (atau 'couldn't have got').",
            correctAnswer = "She can't have got my message.",
            acceptedAlternatives = listOf(
                "She couldn't have got my message.",
                "She can't have received my message.",
                "She couldn't have received my message.",
                "She cannot have got my message."
            ),
            explanationId = "Gunakan 'can't have + V3' atau 'couldn't have + V3' untuk ketidakmungkinan di masa lampau. Sumber: English Grammar in Use - Fifth Edition, hlm. 56.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 56",
            vocabTags = listOf("can't have got", "message")
        ),
        QuizQuestion(
            id = "egi5_u28_q38",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia tidak mungkin sedang memperhatikan arah jalannya.",
            hint = "Bentuk negatif lampau continuous: 'can't have been looking where he was going'.",
            correctAnswer = "He can't have been looking where he was going.",
            acceptedAlternatives = listOf(
                "He couldn't have been looking where he was going.",
                "He cannot have been looking where he was going."
            ),
            explanationId = "Untuk menyimpulkan sesuatu tidak mungkin sedang berlangsung di masa lalu, gunakan 'can't have been + V-ing'. Sumber: English Grammar in Use - Fifth Edition, hlm. 56.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 56",
            vocabTags = listOf("can't have been looking", "where he was going")
        ),
        QuizQuestion(
            id = "egi5_u28_q39",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Restoran itu pasti sangat bagus. Tempatnya selalu penuh.",
            hint = "'That restaurant must be ... It's always full.'",
            correctAnswer = "That restaurant must be very good. It's always full.",
            acceptedAlternatives = listOf("That restaurant must be very good. It is always full."),
            explanationId = "Kesimpulan positif saat ini memakai 'must be'. Sumber: English Grammar in Use - Fifth Edition, hlm. 57 & 341.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 57 & 341",
            vocabTags = listOf("restaurant", "must be", "always full")
        ),
        QuizQuestion(
            id = "egi5_u28_q40",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Tagihan ini tidak mungkin benar. Jumlahnya terlalu tinggi.",
            hint = "'This bill', gunakan 'can't be correct' dan 'much too high'.",
            correctAnswer = "This bill can't be correct. It's much too high.",
            acceptedAlternatives = listOf(
                "This bill cannot be correct. It's much too high.",
                "This bill can't be correct. It is much too high."
            ),
            explanationId = "Gunakan 'can't be' untuk menyatakan yakin sesuatu tidak mungkin benar. Sumber: English Grammar in Use - Fifth Edition, hlm. 57 & 341.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 57 & 341",
            vocabTags = listOf("bill", "can't be correct", "too high")
        ),
        QuizQuestion(
            id = "egi5_u28_q41",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Jaket itu pasti sangat mahal.",
            hint = "Konteks sudah dibeli di masa lalu → 'must have been'.",
            correctAnswer = "It must have been very expensive.",
            acceptedAlternatives = listOf(
                "The jacket must have been very expensive.",
                "That jacket must have been very expensive.",
                "It must've been very expensive."
            ),
            explanationId = "Untuk menyimpulkan harga barang yang sudah dibeli (lampau), gunakan 'must have been'. Sumber: English Grammar in Use - Fifth Edition, hlm. 57 & 341.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 57 & 341",
            vocabTags = listOf("must have been", "expensive")
        ),
        QuizQuestion(
            id = "egi5_u28_q42",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Pasti tidak mudah baginya.",
            hint = "Subjek 'It', masa lalu negatif 'can't have been' + 'easy for her'.",
            correctAnswer = "It can't have been easy for her.",
            acceptedAlternatives = listOf(
                "It couldn't have been easy for her.",
                "It cannot have been easy for her."
            ),
            explanationId = "Gunakan 'can't have been' atau 'couldn't have been' untuk situasi masa lalu yang pasti tidak mudah. Sumber: English Grammar in Use - Fifth Edition, hlm. 57 & 341.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 57 & 341",
            vocabTags = listOf("can't have been", "easy for her")
        ),
        QuizQuestion(
            id = "egi5_u28_q43",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Pengemudi itu tidak mungkin melihat lampu merah.",
            hint = "'The driver', 'the red light', bentuk lampau negatif 'can't have seen'.",
            correctAnswer = "The driver can't have seen the red light.",
            acceptedAlternatives = listOf(
                "The driver couldn't have seen the red light.",
                "The driver cannot have seen the red light."
            ),
            explanationId = "Kesimpulan negatif masa lampau memakai 'can't have + V3' (V3 dari 'see' adalah 'seen'). Sumber: English Grammar in Use - Fifth Edition, hlm. 57 & 341.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 57 & 341",
            vocabTags = listOf("driver", "can't have seen", "red light")
        ),
        QuizQuestion(
            id = "egi5_u28_q44",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kamu sudah bepergian seharian. Kamu pasti lelah.",
            hint = "'You've been travelling all day.' + 'must be tired'.",
            correctAnswer = "You've been travelling all day. You must be tired.",
            acceptedAlternatives = listOf(
                "You have been travelling all day. You must be tired.",
                "You've been traveling all day. You must be tired."
            ),
            explanationId = "Gunakan 'must be' untuk kesimpulan logis positif saat ini berdasarkan aktivitas yang baru selesai/lama berlangsung. Sumber: English Grammar in Use - Fifth Edition, hlm. 56.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 56",
            vocabTags = listOf("travelling all day", "must be tired")
        ),
        QuizQuestion(
            id = "egi5_u28_q45",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya kehilangan salah satu sarung tangan saya. Saya pasti menjatuhkannya di suatu tempat.",
            hint = "'I lost one of my gloves.' + 'must have dropped'.",
            correctAnswer = "I lost one of my gloves. I must have dropped it somewhere.",
            acceptedAlternatives = listOf("I lost one of my gloves. I must've dropped it somewhere."),
            explanationId = "Kesimpulan logis positif masa lampau memakai 'must have + V3'. Sumber: English Grammar in Use - Fifth Edition, hlm. 56.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 56",
            vocabTags = listOf("lost", "gloves", "must have dropped")
        ),

        // --- 15 TRANSLATE EN -> ID ---
        QuizQuestion(
            id = "egi5_u28_q46",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "You've been travelling all day. You must be tired.",
            hint = "'must be' = pasti (yakin benar).",
            correctAnswer = "Kamu sudah bepergian seharian. Kamu pasti lelah.",
            acceptedAlternatives = listOf("Anda sudah bepergian seharian. Anda pasti lelah."),
            explanationId = "'must be' dipakai saat yakin sesuatu benar berdasarkan bukti saat ini. Sumber: English Grammar in Use - Fifth Edition, hlm. 56.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 56",
            vocabTags = listOf("travelling", "must be tired")
        ),
        QuizQuestion(
            id = "egi5_u28_q47",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "You must be joking.",
            hint = "'joking' = bercanda.",
            correctAnswer = "Kamu pasti bercanda.",
            acceptedAlternatives = listOf("Anda pasti bercanda.", "Kamu pasti sedang bercanda."),
            explanationId = "'must be joking' adalah bentuk continuous dari kesimpulan logis positif. Sumber: English Grammar in Use - Fifth Edition, hlm. 56.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 56",
            vocabTags = listOf("must be joking")
        ),
        QuizQuestion(
            id = "egi5_u28_q48",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "You've just had lunch. You can't be hungry already.",
            hint = "'can't be' = tidak mungkin.",
            correctAnswer = "Kamu baru saja makan siang. Kamu tidak mungkin sudah lapar lagi.",
            acceptedAlternatives = listOf("Kamu baru saja makan siang. Kamu tidak mungkin sudah lapar."),
            explanationId = "'can't be' dipakai untuk menyatakan keyakinan bahwa sesuatu itu tidak mungkin benar. Sumber: English Grammar in Use - Fifth Edition, hlm. 56.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 56",
            vocabTags = listOf("lunch", "can't be hungry")
        ),
        QuizQuestion(
            id = "egi5_u28_q49",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "They can't know many people.",
            hint = "'can't know' = tidak mungkin mengenal.",
            correctAnswer = "Mereka tidak mungkin mengenal banyak orang.",
            acceptedAlternatives = listOf("Mereka tidak mungkin kenal banyak orang."),
            explanationId = "'can't + V1' adalah bentuk negatif dari kepastian 'must' saat ini. Sumber: English Grammar in Use - Fifth Edition, hlm. 56.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 56",
            vocabTags = listOf("can't know", "people")
        ),
        QuizQuestion(
            id = "egi5_u28_q50",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "There's nobody at home. They must have gone out.",
            hint = "'must have gone out' = pasti sudah pergi keluar.",
            correctAnswer = "Tidak ada siapa-siapa di rumah. Mereka pasti sudah pergi keluar.",
            acceptedAlternatives = listOf("Tidak ada orang di rumah. Mereka pasti sudah keluar."),
            explanationId = "'must have + V3' dipakai untuk menyimpulkan kejadian yang sudah terjadi di masa lampau. Sumber: English Grammar in Use - Fifth Edition, hlm. 56.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 56",
            vocabTags = listOf("nobody", "must have gone out")
        ),
        QuizQuestion(
            id = "egi5_u28_q51",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I lost one of my gloves. I must have dropped it somewhere.",
            hint = "'gloves' = sarung tangan, 'dropped' = menjatuhkan.",
            correctAnswer = "Saya kehilangan salah satu sarung tangan saya. Saya pasti menjatuhkannya di suatu tempat.",
            acceptedAlternatives = listOf("Aku kehilangan salah satu sarung tanganku. Aku pasti menjatuhkannya di suatu tempat."),
            explanationId = "'must have dropped' menunjukkan kesimpulan logis positif atas kejadian masa lalu. Sumber: English Grammar in Use - Fifth Edition, hlm. 56.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 56",
            vocabTags = listOf("gloves", "dropped", "somewhere")
        ),
        QuizQuestion(
            id = "egi5_u28_q52",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Sarah hasn't contacted me. She can't have got my message.",
            hint = "'can't have got' = tidak mungkin sudah menerima.",
            correctAnswer = "Sarah belum menghubungi saya. Dia tidak mungkin sudah menerima pesan saya.",
            acceptedAlternatives = listOf("Sarah belum menghubungiku. Dia tidak mungkin menerima pesanku."),
            explanationId = "'can't have got' dipakai untuk menyimpulkan bahwa sesuatu mustahil terjadi di masa lalu. Sumber: English Grammar in Use - Fifth Edition, hlm. 56.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 56",
            vocabTags = listOf("contacted", "can't have got", "message")
        ),
        QuizQuestion(
            id = "egi5_u28_q53",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Max walked into a wall. He can't have been looking where he was going.",
            hint = "'walked into a wall' = menabrak tembok.",
            correctAnswer = "Max menabrak tembok. Dia tidak mungkin sedang memperhatikan arah jalannya.",
            acceptedAlternatives = listOf("Max menabrak dinding. Dia tidak mungkin melihat ke mana dia berjalan."),
            explanationId = "'can't have been + V-ing' menyimpulkan aktivitas yang tidak mungkin sedang berlangsung saat kejadian itu. Sumber: English Grammar in Use - Fifth Edition, hlm. 56.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 56",
            vocabTags = listOf("wall", "can't have been looking")
        ),
        QuizQuestion(
            id = "egi5_u28_q54",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "That restaurant must be very good. It's always full.",
            hint = "'always full' = selalu penuh.",
            correctAnswer = "Restoran itu pasti sangat enak. Tempatnya selalu penuh.",
            acceptedAlternatives = listOf("Restoran itu pasti sangat bagus. Selalu penuh."),
            explanationId = "'must be' menyimpulkan kualitas restoran berdasarkan bukti keramaiannya. Sumber: English Grammar in Use - Fifth Edition, hlm. 57 & 341.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 57 & 341",
            vocabTags = listOf("restaurant", "must be", "full")
        ),
        QuizQuestion(
            id = "egi5_u28_q55",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "This bill can't be correct. It's much too high.",
            hint = "'bill' = tagihan, 'much too high' = terlalu tinggi.",
            correctAnswer = "Tagihan ini tidak mungkin benar. Jumlahnya terlalu tinggi.",
            acceptedAlternatives = listOf("Tagihan ini tidak mungkin betul. Itu jauh terlalu tinggi."),
            explanationId = "'can't be' dipakai untuk menyatakan ketidakmungkinan saat ini. Sumber: English Grammar in Use - Fifth Edition, hlm. 57 & 341.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 57 & 341",
            vocabTags = listOf("bill", "correct", "too high")
        ),
        QuizQuestion(
            id = "egi5_u28_q56",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "The jacket you bought is very good quality. It must have been very expensive.",
            hint = "'good quality' = kualitas bagus, 'must have been' = pasti (lampau).",
            correctAnswer = "Jaket yang kamu beli kualitasnya sangat bagus. Pasti sangat mahal.",
            acceptedAlternatives = listOf("Jaket yang kamu beli berkualitas sangat baik. Itu pasti sangat mahal."),
            explanationId = "'must have been' menyimpulkan harga di masa lalu saat jaket itu dibeli. Sumber: English Grammar in Use - Fifth Edition, hlm. 57 & 341.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 57 & 341",
            vocabTags = listOf("jacket", "quality", "expensive")
        ),
        QuizQuestion(
            id = "egi5_u28_q57",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Amy was in a very difficult situation when she lost her job. It can't have been easy for her.",
            hint = "'difficult situation' = situasi sulit, 'can't have been easy' = pasti tidak mudah.",
            correctAnswer = "Amy berada dalam situasi sangat sulit saat kehilangan pekerjaannya. Pasti tidak mudah baginya.",
            acceptedAlternatives = listOf("Amy berada dalam situasi yang sangat sulit ketika dia kehilangan pekerjaannya. Itu tidak mungkin mudah baginya."),
            explanationId = "'can't have been' menunjukkan ketidakmungkinan bahwa keadaan masa lalu itu terasa mudah. Sumber: English Grammar in Use - Fifth Edition, hlm. 57 & 341.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 57 & 341",
            vocabTags = listOf("difficult situation", "lost her job", "easy")
        ),
        QuizQuestion(
            id = "egi5_u28_q58",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "The driver can't have seen the red light.",
            hint = "'red light' = lampu merah.",
            correctAnswer = "Pengemudi itu tidak mungkin melihat lampu merah.",
            acceptedAlternatives = listOf("Sopir itu tidak mungkin melihat lampu merah."),
            explanationId = "'can't have seen' menyimpulkan secara logis bahwa pengemudi mustahil melihat lampu merah. Sumber: English Grammar in Use - Fifth Edition, hlm. 57 & 341.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 57 & 341",
            vocabTags = listOf("driver", "red light")
        ),
        QuizQuestion(
            id = "egi5_u28_q59",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "They haven't lived here for very long.",
            hint = "'for very long' = cukup lama / sangat lama.",
            correctAnswer = "Mereka belum lama tinggal di sini.",
            acceptedAlternatives = listOf("Mereka belum tinggal di sini terlalu lama."),
            explanationId = "Kalimat ini menjadi alasan/bukti logis untuk kesimpulan 'They can't know many people.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 56.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 56",
            vocabTags = listOf("lived here", "very long")
        ),
        QuizQuestion(
            id = "egi5_u28_q60",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 28,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "It must have been raining last night.",
            hint = "Bentuk lampau continuous dengan 'must have been'.",
            correctAnswer = "Tadi malam pasti sedang turun hujan.",
            acceptedAlternatives = listOf("Pasti hujan tadi malam.", "Semalam pasti turun hujan."),
            explanationId = "'must have been + V-ing' menyimpulkan kegiatan yang pasti sedang berlangsung di masa lalu. Sumber: English Grammar in Use - Fifth Edition, hlm. 56.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 56",
            vocabTags = listOf("must have been raining", "last night")
        )
    )
}
