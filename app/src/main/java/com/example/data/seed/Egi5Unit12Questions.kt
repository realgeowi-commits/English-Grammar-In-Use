package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 12 — English Grammar in Use (Fifth Edition), hlm. 24–25 & kunci hlm. 338.
 * for and since | when ... ? and how long ... ?
 * Total: 25 soal (18 Pilihan Ganda + 7 Isian Singkat).
 */
internal object Egi5Unit12Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // 1 (MC)
        QuizQuestion(
            id = "egi5_u12_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Sally has been working here ___ six months.",
            hint = "'Six months' adalah periode/durasi waktu.",
            options = listOf("since", "for", "ago", "from"),
            correctAnswer = "for",
            explanationId = "Gunakan 'for' + periode/durasi waktu (seperti two hours, five days, six months, ages, years): \"Sally has been working here for six months.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 24",
            vocabTags = listOf("for", "six months")
        ),
        // 2 (MC)
        QuizQuestion(
            id = "egi5_u12_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Sally has been working here ___ April.",
            hint = "'April' adalah titik awal waktu.",
            options = listOf("for", "in", "since", "ago"),
            correctAnswer = "since",
            explanationId = "Gunakan 'since' + titik awal waktu (seperti 8 o'clock, Monday, April, 2001, Christmas, lunchtime): \"Sally has been working here since April.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 24",
            vocabTags = listOf("since", "April")
        ),
        // 3 (FIB)
        QuizQuestion(
            id = "egi5_u12_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "It's been raining ___ lunchtime. (for / since)",
            hint = "'Lunchtime' adalah titik awal dimulainya hujan.",
            correctAnswer = "since",
            acceptedAlternatives = listOf(),
            explanationId = "'Lunchtime' menunjukkan titik awal waktu, sehingga kata hubung yang tepat adalah 'since': \"It's been raining since lunchtime.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 25 & 338",
            vocabTags = listOf("since", "lunchtime", "raining")
        ),
        // 4 (MC)
        QuizQuestion(
            id = "egi5_u12_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I haven't seen my cousin ___ Christmas.",
            hint = "'Christmas' menandai titik waktu tertentu di masa lalu.",
            options = listOf("for", "since", "during", "in"),
            correctAnswer = "since",
            explanationId = "Karena 'Christmas' adalah titik awal waktu (bukan durasi), gunakan 'since': \"I haven't seen my cousin since Christmas.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 24",
            vocabTags = listOf("since", "Christmas")
        ),
        // 5 (MC)
        QuizQuestion(
            id = "egi5_u12_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Paul has lived in Brazil ___ ten years.",
            hint = "'Ten years' menyatakan lamanya durasi tinggal.",
            options = listOf("since", "for", "ago", "at"),
            correctAnswer = "for",
            explanationId = "'Ten years' adalah periode waktu (durasi), sehingga tepat memakai 'for': \"Paul has lived in Brazil for ten years.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 25 & 338",
            vocabTags = listOf("for", "ten years", "Brazil")
        ),
        // 6 (MC)
        QuizQuestion(
            id = "egi5_u12_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "We've been waiting ___ 20 minutes.",
            hint = "'20 minutes' adalah periode waktu.",
            options = listOf("since", "for", "from", "while"),
            correctAnswer = "for",
            explanationId = "Gunakan 'for' sebelum durasi seperti '20 minutes', 'two hours', atau 'five days': \"We've been waiting for 20 minutes.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 24",
            vocabTags = listOf("for", "20 minutes", "waiting")
        ),
        // 7 (FIB)
        QuizQuestion(
            id = "egi5_u12_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Kevin has been looking for a job ___ he left school. (for / since)",
            hint = "'He left school' adalah klausa titik awal waktu.",
            correctAnswer = "since",
            acceptedAlternatives = listOf(),
            explanationId = "Untuk klausa yang menyatakan titik awal di masa lampau ('he left school'), gunakan 'since': \"Kevin has been looking for a job since he left school.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 25 & 338",
            vocabTags = listOf("since", "left school", "looking for a job")
        ),
        // 8 (MC)
        QuizQuestion(
            id = "egi5_u12_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The weather is dry. It hasn't rained ___ a few weeks.",
            hint = "'A few weeks' adalah periode waktu.",
            options = listOf("since", "for", "ago", "at"),
            correctAnswer = "for",
            explanationId = "'A few weeks' menyatakan durasi/periode waktu, sehingga dipasangkan dengan 'for': \"It hasn't rained for a few weeks.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 25 & 338",
            vocabTags = listOf("dry", "for", "a few weeks")
        ),
        // 9 (MC)
        QuizQuestion(
            id = "egi5_u12_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I've lived here ___ all my life.",
            hint = "Ingat aturan khusus kata 'for' sebelum 'all ...'.",
            options = listOf("for", "since", "– (tanpa preposisi)", "during"),
            correctAnswer = "– (tanpa preposisi)",
            explanationId = "Kata 'for' TIDAK dipakai sebelum frasa 'all ...' (seperti 'all my life', 'all day'). Jadi bentuk yang benar adalah: \"I've lived here all my life.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 24",
            vocabTags = listOf("all my life", "omit for")
        ),
        // 10 (MC)
        QuizQuestion(
            id = "egi5_u12_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "They haven't had a holiday ___ ten years.",
            hint = "Dalam kalimat negatif, selain 'for', preposisi apa yang juga dapat digunakan?",
            options = listOf("since", "in", "from", "ago"),
            correctAnswer = "in",
            explanationId = "Pada kalimat negatif, kata 'for' boleh diganti dengan 'in': \"They haven't had a holiday in ten years.\" (= for ten years).",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 24",
            vocabTags = listOf("holiday", "in ten years", "negative")
        ),
        // 11 (FIB)
        QuizQuestion(
            id = "egi5_u12_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "___ did it start raining? — It started raining an hour ago. (When / How long)",
            hint = "Kalimat memakai Past simple ('did it start' / 'an hour ago').",
            correctAnswer = "When",
            acceptedAlternatives = listOf(),
            explanationId = "Gunakan 'When ... ?' bersama Past simple untuk menanyakan waktu kejadian dimulai: \"When did it start raining? — It started raining an hour ago / at 1 o'clock.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 24",
            vocabTags = listOf("when", "past simple", "started raining")
        ),
        // 12 (MC)
        QuizQuestion(
            id = "egi5_u12_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "___ has it been raining? — It's been raining for an hour.",
            hint = "Kalimat memakai Present perfect continuous ('has it been raining').",
            options = listOf("When", "How long", "What time", "Since when ago"),
            correctAnswer = "How long",
            explanationId = "Gunakan 'How long ... ?' bersama Present perfect untuk menanyakan durasi hingga sekarang: \"How long has it been raining? — It's been raining for an hour / since 1 o'clock.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 24",
            vocabTags = listOf("how long", "for an hour", "present perfect")
        ),
        // 13 (MC)
        QuizQuestion(
            id = "egi5_u12_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "When did you buy this jacket? — I bought it two years ___.",
            hint = "Penanda waktu lampau selesai setelah 'When ... ?'.",
            options = listOf("for", "since", "ago", "in"),
            correctAnswer = "ago",
            explanationId = "Untuk menjawab pertanyaan 'When ... ?' (Past simple), gunakan 'ago' setelah periode waktu (bukan 'for' atau 'since'): \"I bought it two years ago.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 24",
            vocabTags = listOf("when", "ago", "past simple")
        ),
        // 14 (MC)
        QuizQuestion(
            id = "egi5_u12_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "It's two years ___ I last saw Joe.",
            hint = "Pola: It's (or It's been) + periode waktu + ... + Past simple.",
            options = listOf("for", "since", "ago", "when"),
            correctAnswer = "since",
            explanationId = "Gunakan pola \"It's (or It's been) + periode waktu + since + Past simple\": \"It's two years since I last saw Joe.\" (= I haven't seen Joe for two years.).",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 24",
            vocabTags = listOf("it's two years since", "last saw")
        ),
        // 15 (FIB)
        QuizQuestion(
            id = "egi5_u12_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "It's ages ___ we went to the cinema. (for / since)",
            hint = "Pola It's ages ... + Past simple ('went').",
            correctAnswer = "since",
            acceptedAlternatives = listOf(),
            explanationId = "Setelah 'It's ages' yang diikuti Past simple ('we went'), wajib memakai 'since': \"It's ages since we went to the cinema.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 24",
            vocabTags = listOf("it's ages since", "cinema")
        ),
        // 16 (MC)
        QuizQuestion(
            id = "egi5_u12_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Mark is unwell. He has been ill ___ Sunday.",
            hint = "'Sunday' adalah titik awal waktu.",
            options = listOf("for", "since", "from", "ago"),
            correctAnswer = "since",
            explanationId = "Nama hari ('Sunday') menandai titik awal keadaan sakit, jadi gunakan 'since': \"He has been ill since Sunday.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 25 & 338",
            vocabTags = listOf("unwell", "ill", "since Sunday")
        ),
        // 17 (MC)
        QuizQuestion(
            id = "egi5_u12_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Sarah got married a year ___.",
            hint = "'got married' adalah Past simple (kejadian selesai).",
            options = listOf("for", "since", "ago", "before"),
            correctAnswer = "ago",
            explanationId = "Karena 'got married' berbentuk Past simple, pasangan waktu yang tepat adalah 'ago': \"Sarah got married a year ago.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 25 & 338",
            vocabTags = listOf("got married", "a year ago")
        ),
        // 18 (FIB)
        QuizQuestion(
            id = "egi5_u12_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I've had a headache ___ I woke up. (for / since)",
            hint = "'I woke up' adalah titik awal saat sakit kepala dimulai.",
            correctAnswer = "since",
            acceptedAlternatives = listOf(),
            explanationId = "Karena klausa 'I woke up' (saat saya bangun) adalah titik awal waktu, gunakan 'since': \"I've had a headache since I woke up.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 25 & 338",
            vocabTags = listOf("headache", "since", "woke up")
        ),
        // 19 (MC)
        QuizQuestion(
            id = "egi5_u12_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Do you go on holiday often? — No, it's five years since I last ___ a holiday.",
            hint = "Dalam pola 'It's + periode + since ...', klausa setelahnya memakai Past simple.",
            options = listOf("have", "have had", "had", "'ve been having"),
            correctAnswer = "had",
            explanationId = "Setelah pola \"It's five years since ...\", kata kerja memakai bentuk Past simple: \"No, it's five years since I last had a holiday.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 25 & 338",
            vocabTags = listOf("holiday", "it's five years since", "had")
        ),
        // 20 (MC)
        QuizQuestion(
            id = "egi5_u12_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I haven't been to a party ___ ages.",
            hint = "'Ages' berarti waktu yang sangat lama (durasi).",
            options = listOf("since", "for", "ago", "at"),
            correctAnswer = "for",
            explanationId = "'Ages' menyatakan durasi/periode waktu yang lama, sehingga memakai 'for': \"I haven't been to a party for ages.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 24",
            vocabTags = listOf("party", "for ages")
        ),
        // 21 (MC)
        QuizQuestion(
            id = "egi5_u12_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "We've been living in this city ___ 2001.",
            hint = "Tahun spesifik ('2001') adalah titik awal waktu.",
            options = listOf("for", "since", "ago", "in"),
            correctAnswer = "since",
            explanationId = "Tahun tertentu seperti '2001' menandai titik awal waktu (dimulainya suatu periode hingga sekarang), jadi gunakan 'since': \"We've been living in this city since 2001.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 24",
            vocabTags = listOf("since", "2001", "city")
        ),
        // 22 (FIB)
        QuizQuestion(
            id = "egi5_u12_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "She has been waiting at the station ___ 8 o'clock. (for / since)",
            hint = "'8 o'clock' adalah titik jam dimulainya menunggu.",
            correctAnswer = "since",
            acceptedAlternatives = listOf(),
            explanationId = "Titik jam tertentu ('8 o'clock') selalu memakai 'since': \"She has been waiting at the station since 8 o'clock.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 24",
            vocabTags = listOf("since", "8 o'clock", "station")
        ),
        // 23 (MC)
        QuizQuestion(
            id = "egi5_u12_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Which sentence is CORRECT?",
            hint = "Cek penggunaan 'for' dengan 'all my life' dan 'since' dengan durasi/titik waktu.",
            options = listOf(
                "I've lived here for all my life.",
                "They've been married ten years.",
                "Sally has been working here since six months.",
                "It's two years for I last saw Joe."
            ),
            correctAnswer = "They've been married ten years.",
            explanationId = "Pada kalimat positif, kata 'for' boleh dihilangkan: \"They've been married ten years.\" (= for ten years). Pilihan lain salah karena 'for' tidak boleh sebelum 'all my life', 'six months' memakai 'for', dan pola 'It's two years ...' memakai 'since'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 24",
            vocabTags = listOf("omit for", "married", "ten years")
        ),
        // 24 (MC)
        QuizQuestion(
            id = "egi5_u12_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "We've been friends ___ we arrived at university.",
            hint = "'We arrived at university' adalah titik awal waktu.",
            options = listOf("for", "since", "ago", "during"),
            correctAnswer = "since",
            explanationId = "Klausa 'we arrived at university' menunjukkan titik awal waktu, sehingga tepat menggunakan 'since': \"We've been friends since we arrived at university.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 24",
            vocabTags = listOf("friends", "since", "arrived")
        ),
        // 25 (FIB)
        QuizQuestion(
            id = "egi5_u12_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 12,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "___ have you been married? — For five years. (When / How long)",
            hint = "Jawaban berupa durasi 'For five years' dengan Present perfect.",
            correctAnswer = "How long",
            acceptedAlternatives = listOf(),
            explanationId = "Gunakan 'How long ... ?' dengan Present perfect ketika menanyakan durasi sampai sekarang: \"How long have you been married? — For five years.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 24",
            vocabTags = listOf("how long", "married", "for five years")
        )
    )
}
