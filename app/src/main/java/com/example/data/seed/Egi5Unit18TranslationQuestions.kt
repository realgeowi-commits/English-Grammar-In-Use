package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 18 (Bagian 2 — Terjemahan) — English Grammar in Use (Fifth Edition), hlm. 36–37 & kunci hlm. 339–340.
 * used to (do)
 * Berisi 15 Terjemahan Indonesia → Inggris + 15 Terjemahan Inggris → Indonesia = 30 soal.
 */
internal object Egi5Unit18TranslationQuestions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 15 TRANSLATE ID -> EN ---
        QuizQuestion(
            id = "egi5_u18_q31",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya dulu sering bermain tenis, tetapi sekarang saya tidak bermain terlalu sering.",
            hint = "Gunakan 'I used to play tennis a lot'.",
            correctAnswer = "I used to play tennis a lot, but I don't play very much now.",
            acceptedAlternatives = listOf(
                "I used to play tennis a lot, but I do not play very much now.",
                "I used to play tennis a lot but I don't play very much now."
            ),
            explanationId = "Kebiasaan dulu memakai 'used to play', sedangkan kebiasaan sekarang wajib Present simple ('I don't play'). Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("used to play", "tennis")
        ),
        QuizQuestion(
            id = "egi5_u18_q32",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Gedung ini sekarang adalah toko furnitur. Dulunya bioskop.",
            hint = "Gunakan 'It used to be a cinema.'.",
            correctAnswer = "This building is now a furniture shop. It used to be a cinema.",
            acceptedAlternatives = listOf(
                "This building is now a furniture store. It used to be a cinema."
            ),
            explanationId = "Keadaan masa lalu yang sudah berubah memakai 'used to be': 'It used to be a cinema.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("furniture shop", "used to be", "cinema")
        ),
        QuizQuestion(
            id = "egi5_u18_q33",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Lisa dulu punya rambut sangat panjang waktu ia masih kecil.",
            hint = "Gunakan 'Lisa used to have very long hair'.",
            correctAnswer = "Lisa used to have very long hair when she was a child.",
            acceptedAlternatives = listOf(
                "Lisa used to have very long hair when she was young."
            ),
            explanationId = "Gunakan 'used to have' untuk situasi kepemilikan/ciri di masa lalu. Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("used to have", "long hair")
        ),
        QuizQuestion(
            id = "egi5_u18_q34",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kami dulu tinggal di desa kecil, tetapi sekarang kami tinggal di kota.",
            hint = "Dulu = 'used to live'; sekarang = 'now we live' (present simple).",
            correctAnswer = "We used to live in a small village, but now we live in a city.",
            acceptedAlternatives = listOf(
                "We used to live in a small village but now we live in a city."
            ),
            explanationId = "Ingat, tidak ada bentuk present untuk 'used to'. Bagian kedua wajib memakai present simple ('now we live'). Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("village", "city", "used to live")
        ),
        QuizQuestion(
            id = "egi5_u18_q35",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dulu ada empat bioskop di kota ini. Sekarang hanya ada satu.",
            hint = "Gunakan 'There used to be four cinemas'.",
            correctAnswer = "There used to be four cinemas in the town. Now there is only one.",
            acceptedAlternatives = listOf(
                "There used to be four cinemas in this town. Now there is only one.",
                "There used to be four cinemas in the town. Now there's only one."
            ),
            explanationId = "Untuk keberadaan masa lampau gunakan 'There used to be'; untuk sekarang gunakan Present simple 'there is'. Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("there used to be", "cinemas")
        ),
        QuizQuestion(
            id = "egi5_u18_q36",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Apakah kamu dulu makan banyak permen waktu kamu masih kecil?",
            hint = "Gunakan 'Did you use to eat' (tanpa -d).",
            correctAnswer = "Did you use to eat a lot of sweets when you were a child?",
            acceptedAlternatives = listOf(
                "Did you use to eat a lot of candy when you were a child?"
            ),
            explanationId = "Kalimat tanya dengan 'did' selalu menggunakan 'use to' tanpa huruf -d. Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("did you use to", "sweets")
        ),
        QuizQuestion(
            id = "egi5_u18_q37",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya dulu tidak menyukainya.",
            hint = "Gunakan 'I didn't use to like him.'.",
            correctAnswer = "I didn't use to like him.",
            acceptedAlternatives = listOf("I did not use to like him.", "I used not to like him."),
            explanationId = "Bentuk negatif 'didn't use to' adalah yang paling umum; 'used not to' juga diterima. Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("didn't use to", "like")
        ),
        QuizQuestion(
            id = "egi5_u18_q38",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya dulu sering menonton TV.",
            hint = "Kebiasaan masa lampau: 'I used to watch TV a lot.'.",
            correctAnswer = "I used to watch TV a lot.",
            acceptedAlternatives = listOf("I used to watch television a lot."),
            explanationId = "Kebiasaan rutin di masa lampau dinyatakan dengan 'used to watch'. Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("used to watch", "TV")
        ),
        QuizQuestion(
            id = "egi5_u18_q39",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya sedang menonton TV ketika Rob menelepon.",
            hint = "Sedang terjadi pada momen lampau → past continuous ('was watching').",
            correctAnswer = "I was watching TV when Rob called.",
            acceptedAlternatives = listOf("I was watching television when Rob called."),
            explanationId = "Gunakan Past continuous ('was watching'), BUKAN 'used to watch', karena aktivitas terjadi tepat pada satu momen saat Rob menelepon. Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("was watching", "called")
        ),
        QuizQuestion(
            id = "egi5_u18_q40",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya dulu tinggal sendirian.",
            hint = "Dulu tinggal sendiri (sekarang tidak lagi) → 'used to live'.",
            correctAnswer = "I used to live alone.",
            explanationId = "'I used to live alone.' menyatakan situasi masa lampau yang kini sudah berakhir. Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("used to live", "alone")
        ),
        QuizQuestion(
            id = "egi5_u18_q41",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya terbiasa tinggal sendirian.",
            hint = "Terbiasa (dan tidak masalah dengan itu) → 'am used to living'.",
            correctAnswer = "I am used to living alone.",
            acceptedAlternatives = listOf("I'm used to living alone."),
            explanationId = "Jangan tertukar: 'I am used to living alone.' berarti sekarang sudah terbiasa (Unit 61), bukan kebiasaan lampau. Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("am used to", "living alone")
        ),
        QuizQuestion(
            id = "egi5_u18_q42",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Mereka dulu tinggal di Paris.",
            hint = "Gunakan 'They used to live in Paris.'.",
            correctAnswer = "They used to live in Paris.",
            explanationId = "Contoh latihan buku untuk situasi lampau: 'They used to live in Paris.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 37 & 339–340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 37 & 339–340",
            vocabTags = listOf("used to live", "Paris")
        ),
        QuizQuestion(
            id = "egi5_u18_q43",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Jackie dulu adalah sahabat terbaik saya.",
            hint = "Gunakan 'Jackie used to be my best friend.'.",
            correctAnswer = "Jackie used to be my best friend.",
            explanationId = "Gunakan 'used to be' untuk hubungan/status yang dulu benar tetapi sekarang berubah. Sumber: English Grammar in Use - Fifth Edition, hlm. 37 & 339–340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 37 & 339–340",
            vocabTags = listOf("used to be", "best friend")
        ),
        QuizQuestion(
            id = "egi5_u18_q44",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dulunya memakan waktu lebih dari satu jam.",
            hint = "Gunakan 'It used to take more than an hour.'.",
            correctAnswer = "It used to take more than an hour.",
            explanationId = "Rumus 'used to + infinitive' berlaku untuk verb 'take': 'It used to take more than an hour.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 37 & 339–340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 37 & 339–340",
            vocabTags = listOf("used to take", "more than an hour")
        ),
        QuizQuestion(
            id = "egi5_u18_q45",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dulu ada sebuah hotel di dekat bandara.",
            hint = "Gunakan 'There used to be a hotel near the airport.'.",
            correctAnswer = "There used to be a hotel near the airport.",
            explanationId = "Keberadaan di masa lalu menggunakan 'There used to be ...'. Sumber: English Grammar in Use - Fifth Edition, hlm. 37 & 339–340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 37 & 339–340",
            vocabTags = listOf("hotel", "airport", "used to be")
        ),

        // --- 15 TRANSLATE EN -> ID ---
        QuizQuestion(
            id = "egi5_u18_q46",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Nicola doesn't travel much these days. But she used to travel a lot.",
            hint = "'these days' = akhir-akhir ini; 'used to travel' = dulu sering bepergian.",
            correctAnswer = "Nicola tidak banyak bepergian akhir-akhir ini. Tetapi dulu ia sering bepergian.",
            acceptedAlternatives = listOf(
                "Nicola tidak sering bepergian akhir-akhir ini. Tapi dulu dia banyak bepergian.",
                "Nicola jarang bepergian akhir-akhir ini. Tetapi dulu ia banyak bepergian."
            ),
            explanationId = "'used to travel' menekankan kebiasaan masa lampau yang sekarang sudah jauh berkurang. Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("these days", "used to travel")
        ),
        QuizQuestion(
            id = "egi5_u18_q47",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I used to play tennis a lot, but I don't play very much now.",
            hint = "'used to play' = dulu sering bermain.",
            correctAnswer = "Saya dulu sering bermain tenis, tetapi sekarang saya tidak bermain terlalu sering.",
            acceptedAlternatives = listOf(
                "Saya dulu banyak bermain tenis, tapi sekarang tidak terlalu sering.",
                "Dulu saya sering main tenis, tetapi sekarang jarang."
            ),
            explanationId = "Kontras klasik Unit 18: 'used to' (dulu) vs Present simple 'don't play' (sekarang). Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("used to play", "tennis")
        ),
        QuizQuestion(
            id = "egi5_u18_q48",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "This building is now a furniture shop. It used to be a cinema.",
            hint = "'furniture shop' = toko furnitur / mebel.",
            correctAnswer = "Gedung ini sekarang adalah toko furnitur. Dulunya bioskop.",
            acceptedAlternatives = listOf(
                "Bangunan ini sekarang toko furnitur. Dulu itu adalah bioskop.",
                "Gedung ini sekarang toko mebel. Dulunya sebuah bioskop."
            ),
            explanationId = "'It used to be a cinema.' menjelaskan fungsi masa lalu gedung tersebut yang sekarang sudah berubah. Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("furniture shop", "cinema")
        ),
        QuizQuestion(
            id = "egi5_u18_q49",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Lisa used to have very long hair when she was a child.",
            hint = "'used to have' = dulu punya / dulu memiliki.",
            correctAnswer = "Lisa dulu punya rambut yang sangat panjang ketika ia masih kecil.",
            acceptedAlternatives = listOf(
                "Lisa dulu memiliki rambut sangat panjang saat masih kecil.",
                "Waktu kecil, Lisa dulu berambut sangat panjang."
            ),
            explanationId = "'used to have' dipakai untuk menggambarkan ciri fisik di masa lampau. Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("used to have", "long hair")
        ),
        QuizQuestion(
            id = "egi5_u18_q50",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "We used to live in a small village, but now we live in a city.",
            hint = "'a small village' = desa kecil.",
            correctAnswer = "Kami dulu tinggal di desa kecil, tetapi sekarang kami tinggal di kota.",
            acceptedAlternatives = listOf(
                "Kami dulu tinggal di sebuah desa kecil, tapi sekarang tinggal di kota."
            ),
            explanationId = "Perhatikan peralihan dari 'used to live' (lampau) ke 'live' (present simple untuk sekarang). Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("village", "city")
        ),
        QuizQuestion(
            id = "egi5_u18_q51",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "There used to be four cinemas in the town. Now there is only one.",
            hint = "'There used to be' = dulu ada.",
            correctAnswer = "Dulu ada empat bioskop di kota ini. Sekarang hanya ada satu.",
            acceptedAlternatives = listOf(
                "Dulunya ada empat bioskop di kota itu. Sekarang cuma ada satu.",
                "Dulu terdapat empat bioskop di kota. Sekarang hanya tinggal satu."
            ),
            explanationId = "'There used to be' menyatakan keberadaan di masa lalu yang sekarang berbeda. Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("there used to be", "only one")
        ),
        QuizQuestion(
            id = "egi5_u18_q52",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Did you use to eat a lot of sweets when you were a child?",
            hint = "'sweets' = permen / makanan manis.",
            correctAnswer = "Apakah kamu dulu makan banyak permen waktu kamu masih kecil?",
            acceptedAlternatives = listOf(
                "Apakah kamu dulu sering makan banyak permen saat kecil?",
                "Dulu waktu masih kecil, apakah kamu suka makan banyak permen?"
            ),
            explanationId = "Kalimat tanya 'Did you use to ... ?' menanyakan kebiasaan di masa lalu (tanpa -d pada 'use'). Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("did you use to", "sweets")
        ),
        QuizQuestion(
            id = "egi5_u18_q53",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I didn't use to like him.",
            hint = "'didn't use to' = dulu tidak.",
            correctAnswer = "Saya dulu tidak menyukainya.",
            acceptedAlternatives = listOf("Dulu saya tidak suka dia.", "Dulu saya tidak menyukainya."),
            explanationId = "'didn't use to like' adalah bentuk negatif lampau dari 'used to like'. Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("didn't use to")
        ),
        QuizQuestion(
            id = "egi5_u18_q54",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I used to watch TV a lot.",
            hint = "Kebiasaan masa lampau.",
            correctAnswer = "Saya dulu sering menonton TV.",
            acceptedAlternatives = listOf("Dulu saya banyak menonton TV.", "Saya dulu suka sekali menonton TV."),
            explanationId = "Menunjukkan kebiasaan rutin di masa lampau yang kini sudah tidak sering dilakukan. Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("used to watch", "TV")
        ),
        QuizQuestion(
            id = "egi5_u18_q55",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I was watching TV when Rob called.",
            hint = "Past continuous = sedang melakukan sesuatu saat itu.",
            correctAnswer = "Saya sedang menonton TV ketika Rob menelepon.",
            acceptedAlternatives = listOf("Saya sedang nonton TV waktu Rob menelepon."),
            explanationId = "Bandingkan dengan soal sebelumnya: 'was watching' berarti sedang berada di tengah aktivitas saat Rob menelepon. Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("was watching", "Rob called")
        ),
        QuizQuestion(
            id = "egi5_u18_q56",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I used to live alone.",
            hint = "Situasi masa lalu (sekarang tidak lagi).",
            correctAnswer = "Saya dulu tinggal sendirian.",
            acceptedAlternatives = listOf("Dulu saya tinggal sendiri.", "Saya dulu hidup sendiri."),
            explanationId = "'used to live' berarti dulunya tinggal sendiri, tetapi sekarang tidak lagi. Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("used to live", "alone")
        ),
        QuizQuestion(
            id = "egi5_u18_q57",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I am used to living alone.",
            hint = "'am used to + -ing' = terbiasa dengan.",
            correctAnswer = "Saya terbiasa tinggal sendirian.",
            acceptedAlternatives = listOf("Saya sudah terbiasa tinggal sendiri.", "Saya biasa tinggal sendirian."),
            explanationId = "'am used to living' berarti terbiasa tinggal sendiri dan tidak masalah dengan hal itu (lihat Unit 61). Sumber: English Grammar in Use - Fifth Edition, hlm. 36.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 36",
            vocabTags = listOf("am used to", "living alone")
        ),
        QuizQuestion(
            id = "egi5_u18_q58",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Sophie used to ride a motorbike, but last year she sold it and bought a car.",
            hint = "'sold it and bought a car' = menjualnya dan membeli mobil.",
            correctAnswer = "Sophie dulu mengendarai sepeda motor, tetapi tahun lalu ia menjualnya dan membeli mobil.",
            acceptedAlternatives = listOf(
                "Sophie dulu naik motor, tapi tahun lalu dia menjualnya dan membeli mobil.",
                "Sophie dulu mengendarai motor, tetapi tahun lalu menjualnya lalu membeli mobil."
            ),
            explanationId = "'used to ride' menunjukkan kebiasaan masa lampau sebelum tahun lalu saat ia membeli mobil. Sumber: English Grammar in Use - Fifth Edition, hlm. 37 & 339–340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 37 & 339–340",
            vocabTags = listOf("motorbike", "sold", "bought")
        ),
        QuizQuestion(
            id = "egi5_u18_q59",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Jackie used to be my best friend.",
            hint = "'my best friend' = sahabat terbaik saya.",
            correctAnswer = "Jackie dulu adalah sahabat terbaik saya.",
            acceptedAlternatives = listOf("Jackie dulu sahabat terbaikku.", "Dulu Jackie teman terbaik saya."),
            explanationId = "'used to be' menyatakan status masa lampau yang kini telah berubah. Sumber: English Grammar in Use - Fifth Edition, hlm. 37 & 339–340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 37 & 339–340",
            vocabTags = listOf("best friend", "used to be")
        ),
        QuizQuestion(
            id = "egi5_u18_q60",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 18,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "It used to take more than an hour.",
            hint = "'more than an hour' = lebih dari satu jam.",
            correctAnswer = "Dulunya memakan waktu lebih dari satu jam.",
            acceptedAlternatives = listOf(
                "Dulu butuh waktu lebih dari satu jam.",
                "Dulu memerlukan waktu lebih dari sejam."
            ),
            explanationId = "Ungkapan durasi masa lampau dengan 'used to take'. Sumber: English Grammar in Use - Fifth Edition, hlm. 37 & 339–340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 37 & 339–340",
            vocabTags = listOf("used to take", "hour")
        )
    )
}
