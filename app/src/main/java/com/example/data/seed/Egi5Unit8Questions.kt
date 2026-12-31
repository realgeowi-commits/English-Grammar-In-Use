package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 8 — English Grammar in Use (Fifth Edition), hlm. 16–17 & kunci hlm. 337.
 * Present perfect 2 (I have done).
 * Total: 25 soal (18 Pilihan Ganda + 7 Isian Singkat).
 */
internal object Egi5Unit8Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // 1 (MC)
        QuizQuestion(
            id = "egi5_u8_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Have you ever ___ caviar?",
            hint = "Menanyakan pengalaman hidup sampai sekarang (V3 dari 'eat').",
            options = listOf("ate", "eat", "eaten", "eating"),
            correctAnswer = "eaten",
            explanationId = "Untuk membicarakan pengalaman hidup hingga sekarang, gunakan Present perfect ('Have you ever + V3'). Bentuk V3 dari 'eat' adalah 'eaten'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 16",
            vocabTags = listOf("ever", "eaten", "caviar")
        ),
        // 2 (MC)
        QuizQuestion(
            id = "egi5_u8_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "We ___ a car. We always go everywhere by bus or train.",
            hint = "Gunakan Present perfect dengan 'never' untuk menyatakan belum pernah.",
            options = listOf("'ve never had", "never have had", "'s never had", "haven't never had"),
            correctAnswer = "'ve never had",
            explanationId = "Pola 'never' dalam Present perfect diletakkan antara 'have/has' dan V3 tanpa 'not': \"We've never had a car.\" (V3 dari 'have' adalah 'had').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 16",
            vocabTags = listOf("never", "car", "had")
        ),
        // 3 (FIB)
        QuizQuestion(
            id = "egi5_u8_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "It's the most boring movie I ___. (ever / see)",
            hint = "Setelah bentuk superlative, gunakan Present perfect + ever + V3.",
            correctAnswer = "have ever seen",
            acceptedAlternatives = listOf("'ve ever seen"),
            explanationId = "Setelah bentuk superlative ('the most boring movie'), gunakan Present perfect dengan 'ever': \"It's the most boring movie I've ever seen.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 16",
            vocabTags = listOf("most boring", "movie", "ever seen")
        ),
        // 4 (MC)
        QuizQuestion(
            id = "egi5_u8_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I ___ to Canada, but I'd love to go there one day.",
            hint = "Pengalaman bepergian menggunakan 'been to'.",
            options = listOf("'ve never gone", "'ve never been", "never was", "'m never been"),
            correctAnswer = "'ve never been",
            explanationId = "Untuk menyatakan pengalaman belum pernah mengunjungi suatu tempat, gunakan 'have never been to': \"I've never been to Canada.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 16",
            vocabTags = listOf("never", "been to", "Canada")
        ),
        // 5 (MC)
        QuizQuestion(
            id = "egi5_u8_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Have you heard anything from Ben ___?",
            hint = "Keterangan waktu yang merentang dari masa lalu hingga saat bicara.",
            options = listOf("yesterday", "last week", "in 2020", "recently"),
            correctAnswer = "recently",
            explanationId = "'Recently' (akhir-akhir ini) merujuk pada periode yang berlanjut hingga saat berbicara, sehingga tepat dipasangkan dengan Present perfect: 'Have you heard anything from Ben recently?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 16",
            vocabTags = listOf("heard", "recently")
        ),
        // 6 (MC)
        QuizQuestion(
            id = "egi5_u8_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Everything is going well. There ___ any problems so far.",
            hint = "'So far' (sejauh ini) selalu cocok dengan Present perfect.",
            options = listOf("haven't been", "weren't", "aren't been", "hasn't been"),
            correctAnswer = "haven't been",
            explanationId = "Ungkapan 'so far' berarti 'hingga sekarang'. Karena kata benda 'problems' berbentuk jamak, gunakan 'There haven't been any problems so far.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 16",
            vocabTags = listOf("problems", "so far")
        ),
        // 7 (FIB)
        QuizQuestion(
            id = "egi5_u8_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I ___ four cups of coffee today. (drink)",
            hint = "Hari ini belum selesai; gunakan Present perfect (V3 dari 'drink' = 'drunk').",
            correctAnswer = "have drunk",
            acceptedAlternatives = listOf("'ve drunk"),
            explanationId = "'Today' adalah periode waktu yang belum berakhir saat berbicara, sehingga kita memakai Present perfect: \"I've drunk four cups of coffee today.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 16",
            vocabTags = listOf("cups", "coffee", "today")
        ),
        // 8 (MC)
        QuizQuestion(
            id = "egi5_u8_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I ___ Tom this morning. Have you seen him?",
            hint = "Waktu pagi hari masih berlangsung saat berbicara.",
            options = listOf("didn't see", "hasn't seen", "haven't seen", "don't see"),
            correctAnswer = "haven't seen",
            explanationId = "Ketika 'this morning' belum selesai pada saat berbicara, gunakan Present perfect: \"I haven't seen Tom this morning.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 16",
            vocabTags = listOf("this morning", "seen")
        ),
        // 9 (MC)
        QuizQuestion(
            id = "egi5_u8_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I've met a lot of people ___.",
            hint = "Pilih keterangan waktu yang mencakup periode hingga sekarang.",
            options = listOf("two days ago", "in the last few days", "last Monday", "at 9 o'clock"),
            correctAnswer = "in the last few days",
            explanationId = "Frasa 'in the last few days' (dalam beberapa hari terakhir) mencakup periode yang berlanjut hingga saat ini, sehingga tepat digunakan dengan Present perfect.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 16",
            vocabTags = listOf("met", "last few days")
        ),
        // 10 (MC)
        QuizQuestion(
            id = "egi5_u8_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "It's the first time he ___ a car.",
            hint = "Pola 'It's the first time ...' selalu diikuti Present perfect.",
            options = listOf("drives", "is driving", "drove", "has driven"),
            correctAnswer = "has driven",
            explanationId = "Setelah ungkapan 'It's the first/second/third time ...', gunakan Present perfect ('have/has + V3'): 'It's the first time he has driven a car.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 16",
            vocabTags = listOf("first time", "driven", "car")
        ),
        // 11 (FIB)
        QuizQuestion(
            id = "egi5_u8_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "This is the second time this ___. (happen)",
            hint = "Pola 'This is the second time ...' diikuti Present perfect.",
            correctAnswer = "has happened",
            acceptedAlternatives = listOf("'s happened"),
            explanationId = "Dengan pola 'This is the second time ...', gunakan Present perfect untuk subjek tunggal 'this': 'This is the second time this has happened.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 16",
            vocabTags = listOf("second time", "happened")
        ),
        // 12 (MC)
        QuizQuestion(
            id = "egi5_u8_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "It's the third time he ___ her this evening.",
            hint = "Gunakan Present perfect untuk pola 'It's the third time ...'.",
            options = listOf("'s phoned", "phoned", "phones", "is phoning"),
            correctAnswer = "'s phoned",
            explanationId = "Pola 'It's the third time ...' dipadukan dengan 'this evening' (belum berakhir) membutuhkan Present perfect: \"It's the third time he's phoned her this evening.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 16",
            vocabTags = listOf("third time", "phoned", "evening")
        ),
        // 13 (MC)
        QuizQuestion(
            id = "egi5_u8_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Have you ever ___ a horse?",
            hint = "Bentuk past participle (V3) dari 'ride' (menunggang).",
            options = listOf("rode", "rided", "ridden", "riding"),
            correctAnswer = "ridden",
            explanationId = "'Ride' adalah kata kerja tidak beraturan: ride – rode – ridden. Setelah 'Have you ever', gunakan bentuk V3: 'Have you ever ridden a horse?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 17 & 337",
            vocabTags = listOf("ever", "ridden", "horse")
        ),
        // 14 (MC)
        QuizQuestion(
            id = "egi5_u8_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Have you ever ___ to California?",
            hint = "Menanyakan apakah seseorang pernah mengunjungi suatu tempat.",
            options = listOf("went", "been", "being", "be"),
            correctAnswer = "been",
            explanationId = "Untuk menanyakan pengalaman perjalanan ke suatu tempat, gunakan 'Have you ever been to ...?': 'Have you ever been to California?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 17 & 337",
            vocabTags = listOf("ever", "been to", "California")
        ),
        // 15 (FIB)
        QuizQuestion(
            id = "egi5_u8_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "What's the most beautiful place you ___? (ever / visit)",
            hint = "Setelah superlative, gunakan Present perfect dengan 'ever'.",
            correctAnswer = "have ever visited",
            acceptedAlternatives = listOf("'ve ever visited"),
            explanationId = "Sama seperti pengalaman hidup lainnya, bentuk superlative 'the most beautiful place' diikuti oleh Present perfect + 'ever': \"you've ever visited\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 17 & 337",
            vocabTags = listOf("most beautiful", "place", "ever visited")
        ),
        // 16 (MC)
        QuizQuestion(
            id = "egi5_u8_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Is everything OK with the new system? – Yes, we ___ any problems so far.",
            hint = "Gunakan negatif Present perfect dengan subjek 'we'.",
            options = listOf("haven't had", "didn't have", "hasn't had", "haven't have"),
            correctAnswer = "haven't had",
            explanationId = "'So far' (sejauh ini) menuntut Present perfect. V3 dari 'have' adalah 'had', sehingga jawabannya: \"Yes, we haven't had any problems so far.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 17 & 337",
            vocabTags = listOf("problems", "so far", "had")
        ),
        // 17 (MC)
        QuizQuestion(
            id = "egi5_u8_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "That's a nice watch. Have you had it long? – Yes, I ___ it for a long time.",
            hint = "Gunakan Present perfect untuk kepemilikan yang berlanjut hingga sekarang.",
            options = listOf("have", "am having", "'ve had", "had"),
            correctAnswer = "'ve had",
            explanationId = "Kepemilikan yang dimulai di masa lampau dan berlanjut hingga sekarang memakai Present perfect: \"Yes, I've had it for a long time.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 17 & 337",
            vocabTags = listOf("watch", "long time", "had")
        ),
        // 18 (FIB)
        QuizQuestion(
            id = "egi5_u8_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "The lift has broken down again. It's the second time it ___ this month. (happen)",
            hint = "Pola 'It's the second time ... this month' memakai Present perfect.",
            correctAnswer = "has happened",
            acceptedAlternatives = listOf("'s happened"),
            explanationId = "Pola 'It's the second time' dan periode yang belum selesai 'this month' keduanya memerlukan Present perfect: \"It's the second time it's happened this month.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 17 & 337",
            vocabTags = listOf("second time", "happened", "this month")
        ),
        // 19 (MC)
        QuizQuestion(
            id = "egi5_u8_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Again? He ___ late every day this week.",
            hint = "'This week' belum selesai; gunakan Present perfect dari 'be'.",
            options = listOf("is", "was", "'s been", "has being"),
            correctAnswer = "'s been",
            explanationId = "'This week' adalah periode waktu yang masih berlangsung sampai saat ini. Gunakan Present perfect: \"He's been late every day this week.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 17 & 337",
            vocabTags = listOf("late", "every day", "this week")
        ),
        // 20 (MC)
        QuizQuestion(
            id = "egi5_u8_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The children are at the zoo. It's the first time they ___ a giraffe.",
            hint = "Pola 'It's the first time ...' diikuti Present perfect untuk subjek 'they'.",
            options = listOf("'ve seen", "saw", "see", "'s seen"),
            correctAnswer = "'ve seen",
            explanationId = "Setelah 'It's the first time', kita memakai Present perfect ('have + V3'). Subjek 'they' memakai \"they've seen a giraffe\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 17 & 337",
            vocabTags = listOf("first time", "seen", "giraffe")
        ),
        // 21 (MC)
        QuizQuestion(
            id = "egi5_u8_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Sarah is nervous about riding. She ___ a horse before.",
            hint = "Pengalaman pertama: gunakan 'never' + Present perfect + 'before'.",
            options = listOf("never rode", "hasn't never ridden", "'s never ridden", "'ve never ridden"),
            correctAnswer = "'s never ridden",
            explanationId = "Untuk subjek tunggal 'she', gunakan 'has never + V3' bersama 'before': \"She's never ridden a horse before.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 17 & 337",
            vocabTags = listOf("never", "ridden", "horse", "before")
        ),
        // 22 (FIB)
        QuizQuestion(
            id = "egi5_u8_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "It's not the first time Emily ___ at this hotel. (stay)",
            hint = "Bahkan dalam bentuk negatif ('not the first time'), tetap pakai Present perfect.",
            correctAnswer = "has stayed",
            acceptedAlternatives = listOf("'s stayed"),
            explanationId = "Ungkapan 'It's not the first time ...' tetap mengikuti pola Present perfect untuk subjek tunggal 'Emily': \"It's not the first time Emily has stayed at this hotel.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 17 & 337",
            vocabTags = listOf("first time", "stayed", "hotel")
        ),
        // 23 (MC)
        QuizQuestion(
            id = "egi5_u8_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "It hasn't rained ___.",
            hint = "Gunakan penanda titik awal periode yang masih berlanjut hingga sekarang.",
            options = listOf("last week", "yesterday", "since I arrived", "two weeks ago"),
            correctAnswer = "since I arrived",
            explanationId = "Frasa 'since I arrived' (sejak saya tiba) menandai awal periode yang masih berlanjut hingga saat berbicara, sehingga tepat dipakai bersama Present perfect.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 16",
            vocabTags = listOf("rained", "since", "arrived")
        ),
        // 24 (MC)
        QuizQuestion(
            id = "egi5_u8_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I've never read this book ___.",
            hint = "Kata yang sering diletakkan di akhir kalimat pengalaman hidup bersama 'never'.",
            options = listOf("before", "ago", "yesterday", "just"),
            correctAnswer = "before",
            explanationId = "'Before' sering digunakan di akhir kalimat Present perfect untuk menyatakan pengalaman hingga sebelum saat ini: \"I've never read this book before.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 16",
            vocabTags = listOf("never", "read", "before")
        ),
        // 25 (FIB)
        QuizQuestion(
            id = "egi5_u8_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 8,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Maria ___ a holiday this year. (not / have)",
            hint = "'This year' belum berakhir; gunakan negatif Present perfect untuk 'Maria'.",
            correctAnswer = "hasn't had",
            acceptedAlternatives = listOf("has not had"),
            explanationId = "Periode 'this year' masih berlangsung hingga sekarang, jadi gunakan negatif Present perfect untuk subjek tunggal 'Maria': \"Maria hasn't had a holiday this year.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 16",
            vocabTags = listOf("holiday", "this year", "had")
        )
    )
}
