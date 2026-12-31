package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 11 — English Grammar in Use (Fifth Edition), hlm. 22–23 & kunci hlm. 338.
 * how long have you (been) ... ?
 * Total: 25 soal (18 Pilihan Ganda + 7 Isian Singkat).
 */
internal object Egi5Unit11Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // 1 (MC)
        QuizQuestion(
            id = "egi5_u11_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "They ___ married for 20 years.",
            hint = "Dimulai di masa lampau dan masih berlanjut hingga sekarang (jangan pakai Present simple).",
            options = listOf("are", "have been", "were", "have being"),
            correctAnswer = "have been",
            explanationId = "Untuk situasi yang dimulai di masa lampau dan masih berlanjut sampai sekarang, gunakan Present perfect (bukan 'They are married for 20 years'): \"They have been married for 20 years.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 22",
            vocabTags = listOf("married", "for 20 years")
        ),
        // 2 (MC)
        QuizQuestion(
            id = "egi5_u11_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "He ___ in hospital since Monday.",
            hint = "Keadaan berada di rumah sakit sejak Senin hingga sekarang.",
            options = listOf("is", "was", "'s been", "'s being"),
            correctAnswer = "'s been",
            explanationId = "Gunakan Present perfect untuk menyatakan keadaan yang masih berlangsung sejak waktu tertentu ('since Monday'): \"He's been in hospital since Monday.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 22",
            vocabTags = listOf("hospital", "since Monday")
        ),
        // 3 (FIB)
        QuizQuestion(
            id = "egi5_u11_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "We ___ each other for a long time. (know)",
            hint = "'Know' adalah kata kerja non-continuous → wajib Present perfect simple.",
            correctAnswer = "have known",
            acceptedAlternatives = listOf("'ve known"),
            explanationId = "Kata kerja keadaan seperti 'know', 'have', dan 'like' wajib memakai Present perfect simple: \"We've known each other for a long time.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 22",
            vocabTags = listOf("know", "each other", "for a long time")
        ),
        // 4 (MC)
        QuizQuestion(
            id = "egi5_u11_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "How long ___ they ___ their car?",
            hint = "Menanyakan durasi kepemilikan mobil → wajib simple.",
            options = listOf("do / have", "have / had", "have / been having", "are / having"),
            correctAnswer = "have / had",
            explanationId = "Untuk 'have' (kepemilikan), gunakan Present perfect simple (bukan continuous atau Present simple): \"How long have they had their car?\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 22",
            vocabTags = listOf("how long", "had", "car")
        ),
        // 5 (MC)
        QuizQuestion(
            id = "egi5_u11_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I ___ English since January.",
            hint = "Present perfect continuous lebih umum dipakai untuk pernyataan durasi aktivitas.",
            options = listOf("'ve been learning", "am learning", "learn", "learned"),
            correctAnswer = "'ve been learning",
            explanationId = "Untuk menyatakan durasi aktivitas yang masih berlangsung sejak Januari, Present perfect continuous adalah bentuk yang paling alami: \"I've been learning English since January.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 22",
            vocabTags = listOf("learning English", "since January")
        ),
        // 6 (MC)
        QuizQuestion(
            id = "egi5_u11_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Richard ___ the same job for 20 years.",
            hint = "Durasi melakukan pekerjaan yang sama selama 20 tahun.",
            options = listOf("does", "is doing", "has been doing", "has being done"),
            correctAnswer = "has been doing",
            explanationId = "Untuk aktivitas yang terus berlangsung selama 20 tahun hingga saat ini, gunakan Present perfect continuous: \"Richard has been doing the same job for 20 years.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 22",
            vocabTags = listOf("same job", "for 20 years")
        ),
        // 7 (FIB)
        QuizQuestion(
            id = "egi5_u11_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "How long ___ Jane? (you / know)",
            hint = "Gunakan Present perfect simple karena 'know' tidak dipakai dalam bentuk -ing.",
            correctAnswer = "have you known",
            acceptedAlternatives = listOf(),
            explanationId = "Dengan kata kerja non-continuous 'know', gunakan Present perfect simple: \"How long have you known Jane?\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 22",
            vocabTags = listOf("how long", "known")
        ),
        // 8 (MC)
        QuizQuestion(
            id = "egi5_u11_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I ___ these shoes for ages.",
            hint = "Menyatakan kepemilikan sepatu sejak lama → simple.",
            options = listOf("have", "'m having", "'ve been having", "'ve had"),
            correctAnswer = "'ve had",
            explanationId = "Kepemilikan yang berlanjut dari masa lampau hingga sekarang menggunakan Present perfect simple: \"I've had these shoes for ages.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 22",
            vocabTags = listOf("shoes", "for ages", "had")
        ),
        // 9 (MC)
        QuizQuestion(
            id = "egi5_u11_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I ___ always ___ in the country.",
            hint = "Dengan kata 'always', wajib memakai Present perfect simple (bukan continuous).",
            options = listOf("'ve / been living", "'ve / lived", "am / living", "do / live"),
            correctAnswer = "'ve / lived",
            explanationId = "Dengan 'live' dan 'work' kita biasanya boleh memilih continuous atau simple, TETAPI bersama kata 'always', wajib memakai Present perfect simple: \"I've always lived in the country.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 22",
            vocabTags = listOf("always", "lived", "country")
        ),
        // 10 (MC)
        QuizQuestion(
            id = "egi5_u11_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I ___ Tom since Monday.",
            hint = "Kalimat negatif dengan 'since' / 'for' memakai Present perfect simple.",
            options = listOf("haven't seen", "haven't been seeing", "don't see", "didn't see"),
            correctAnswer = "haven't seen",
            explanationId = "Pada kalimat negatif dengan 'since' atau 'for', gunakan Present perfect simple (bukan continuous): \"I haven't seen Tom since Monday.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 22",
            vocabTags = listOf("since Monday", "haven't seen")
        ),
        // 11 (FIB)
        QuizQuestion(
            id = "egi5_u11_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Sarah ___ for ages. (not / phone)",
            hint = "Kalimat negatif dengan 'for ages' wajib memakai Present perfect simple.",
            correctAnswer = "hasn't phoned",
            acceptedAlternatives = listOf("has not phoned"),
            explanationId = "Kalimat negatif dengan 'for' atau 'since' menggunakan Present perfect simple: \"Sarah hasn't phoned for ages.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 22",
            vocabTags = listOf("for ages", "hasn't phoned")
        ),
        // 12 (MC)
        QuizQuestion(
            id = "egi5_u11_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Ben is a friend of mine. I ___ him very well.",
            hint = "Fakta umum saat ini tanpa durasi 'for/since' → Present simple.",
            options = listOf("know", "'ve known", "'m knowing", "'ve been knowing"),
            correctAnswer = "know",
            explanationId = "Kalimat ini tidak menyebutkan durasi ('how long / for / since'), melainkan fakta saat ini, sehingga tepat memakai Present simple: \"I know him very well.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 23 & 338",
            vocabTags = listOf("friend", "know", "very well")
        ),
        // 13 (MC)
        QuizQuestion(
            id = "egi5_u11_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "How long ___ you ___ here?",
            hint = "Menanyakan berapa lama tinggal di tempat ini (bisa simple atau continuous).",
            options = listOf("do / live", "have / lived", "are / living", "did / live"),
            correctAnswer = "have / lived",
            explanationId = "Untuk 'live' dengan 'how long', gunakan Present perfect: \"How long have you lived here?\" (atau 'have you been living'). Jangan memakai Present simple 'do you live'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 23 & 338",
            vocabTags = listOf("how long", "lived here")
        ),
        // 14 (MC)
        QuizQuestion(
            id = "egi5_u11_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "You'll need an umbrella if you go out now. It ___.",
            hint = "Sedang hujan tepat saat ini ('now').",
            options = listOf("'s raining", "'s been raining", "rains", "has rained"),
            correctAnswer = "'s raining",
            explanationId = "Tidak ada keterangan durasi 'for/since', melainkan kondisi cuaca tepat saat ini ('now'), jadi gunakan Present continuous: \"It's raining.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 23 & 338",
            vocabTags = listOf("umbrella", "now", "raining")
        ),
        // 15 (FIB)
        QuizQuestion(
            id = "egi5_u11_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "The weather ___ awful since I arrived here. (be)",
            hint = "Gunakan Present perfect dari 'be' bersama 'since I arrived here'.",
            correctAnswer = "has been",
            acceptedAlternatives = listOf("'s been"),
            explanationId = "Dengan 'since I arrived here', gunakan Present perfect simple untuk kata kerja 'be': \"The weather has been awful since I arrived here.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 23 & 338",
            vocabTags = listOf("weather", "awful", "since")
        ),
        // 16 (MC)
        QuizQuestion(
            id = "egi5_u11_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I'm sorry I'm late. ___ you ___ long?",
            hint = "Menanyakan aktivitas menunggu yang masih berlangsung hingga saat bertemu.",
            options = listOf("Are / waiting", "Do / wait", "Have / been waiting", "Did / wait"),
            correctAnswer = "Have / been waiting",
            explanationId = "Menanyakan durasi menunggu hingga saat pembicara tiba memakai Present perfect continuous: \"Have you been waiting long?\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 23 & 338",
            vocabTags = listOf("sorry", "late", "waiting long")
        ),
        // 17 (MC)
        QuizQuestion(
            id = "egi5_u11_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I met Maria only recently. I ___ her very long.",
            hint = "Negatif dengan 'know' untuk durasi yang belum lama.",
            options = listOf("don't know", "haven't been knowing", "haven't known", "didn't know"),
            correctAnswer = "haven't known",
            explanationId = "Gunakan negatif Present perfect simple dengan 'know' dan 'very long': \"I haven't known her very long.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 23 & 338",
            vocabTags = listOf("recently", "known", "very long")
        ),
        // 18 (FIB)
        QuizQuestion(
            id = "egi5_u11_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "That's a very old bike. How long ___ it? (you / have)",
            hint = "Kepemilikan ('have') memakai Present perfect simple.",
            correctAnswer = "have you had",
            acceptedAlternatives = listOf(),
            explanationId = "'Have' untuk kepemilikan tidak boleh berbentuk -ing. Gunakan Present perfect simple: \"How long have you had it?\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 23 & 338",
            vocabTags = listOf("old bike", "how long", "had")
        ),
        // 19 (MC)
        QuizQuestion(
            id = "egi5_u11_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I'm not feeling good. I ___ ill all day.",
            hint = "Menekankan perasaan sakit yang berlangsung sepanjang hari ('all day').",
            options = listOf("feel", "am feeling", "'ve been feeling", "felt"),
            correctAnswer = "'ve been feeling",
            explanationId = "Kata kerja 'feel' dapat dipakai dalam Present perfect continuous bersama durasi 'all day': \"I've been feeling ill all day.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 23 & 338",
            vocabTags = listOf("feeling ill", "all day")
        ),
        // 20 (MC)
        QuizQuestion(
            id = "egi5_u11_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "___ you always ___ in Chicago?",
            hint = "Bersama 'always', wajib memakai Present perfect simple.",
            options = listOf("Do / live", "Have / lived", "Have / been living", "Are / living"),
            correctAnswer = "Have / lived",
            explanationId = "Dengan kata keterangan 'always', gunakan Present perfect simple (bukan continuous): \"Have you always lived in Chicago?\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 23 & 338",
            vocabTags = listOf("always", "lived", "Chicago")
        ),
        // 21 (MC)
        QuizQuestion(
            id = "egi5_u11_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Yes, I ___ always ___ to go to New York.",
            hint = "Pola 'always' + Present perfect simple dengan kata kerja 'want'.",
            options = listOf("'ve / wanted", "'ve / been wanting", "am / wanting", "always / want"),
            correctAnswer = "'ve / wanted",
            explanationId = "Bersama 'always', gunakan Present perfect simple: \"Yes, I've always wanted to go to New York.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 23 & 338",
            vocabTags = listOf("always", "wanted", "New York")
        ),
        // 22 (FIB)
        QuizQuestion(
            id = "egi5_u11_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Julia ___ in this house for a long time. (live)",
            hint = "Untuk 'live', bentuk continuous maupun simple keduanya benar.",
            correctAnswer = "has been living",
            acceptedAlternatives = listOf("'s been living", "has lived", "'s lived"),
            explanationId = "Dengan kata kerja 'live' dan 'work', baik Present perfect continuous ('has been living') maupun simple ('has lived') sama-sama benar digunakan.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 22",
            vocabTags = listOf("living", "lived", "for a long time")
        ),
        // 23 (MC)
        QuizQuestion(
            id = "egi5_u11_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Which sentence is INCORRECT?",
            hint = "Ingat: jangan pakai Present simple untuk durasi yang dimulai di masa lalu hingga kini.",
            options = listOf(
                "They have been married for 20 years.",
                "They are married for 20 years.",
                "How long have you known Jane?",
                "I've always lived in the country."
            ),
            correctAnswer = "They are married for 20 years.",
            explanationId = "Kalimat 'They are married for 20 years.' SALAH karena memakai Present simple bersama durasi 'for 20 years'. Bentuk yang benar adalah \"They have been married for 20 years.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 22",
            vocabTags = listOf("common mistake", "married", "for 20 years")
        ),
        // 24 (MC)
        QuizQuestion(
            id = "egi5_u11_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "How long ___ you ___ in your current office?",
            hint = "Pertanyaan durasi untuk 'work' (Present perfect continuous/simple).",
            options = listOf("are / working", "do / work", "have / been working", "did / work"),
            correctAnswer = "have / been working",
            explanationId = "Dengan 'how long' untuk menyatakan pekerjaan yang dimulai di masa lalu hingga sekarang, gunakan Present perfect: \"How long have you been working in your current office?\" (atau 'have you worked').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 22",
            vocabTags = listOf("how long", "working", "office")
        ),
        // 25 (FIB)
        QuizQuestion(
            id = "egi5_u11_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 11,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "We ___ each other since we were children. (not / see)",
            hint = "Kalimat negatif dengan 'since' memakai Present perfect simple.",
            correctAnswer = "haven't seen",
            acceptedAlternatives = listOf("have not seen"),
            explanationId = "Bentuk negatif dengan 'since' atau 'for' menggunakan Present perfect simple: \"We haven't seen each other since we were children.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 22",
            vocabTags = listOf("since", "haven't seen", "children")
        )
    )
}
