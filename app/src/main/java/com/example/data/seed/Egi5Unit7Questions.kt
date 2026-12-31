package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 7 — English Grammar in Use (Fifth Edition), hlm. 14–15 & kunci hlm. 337.
 * Present perfect 1 (I have done).
 * Total: 25 soal (18 Pilihan Ganda + 7 Isian Singkat).
 */
internal object Egi5Unit7Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // 1 (MC)
        QuizQuestion(
            id = "egi5_u7_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Ow! I ___ my finger!",
            hint = "Menyampaikan kejadian terkini / informasi baru dengan Present perfect.",
            options = listOf("cutted", "'ve cut", "am cutting", "cuts"),
            correctAnswer = "'ve cut",
            explanationId = "Present perfect ('have/has + V3') sering dipakai untuk menyampaikan informasi baru atau kejadian terkini. Bentuk V3 dari 'cut' tetap 'cut', sehingga kalimatnya: \"Ow! I've cut my finger.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 14",
            vocabTags = listOf("cut", "finger", "news")
        ),
        // 2 (MC)
        QuizQuestion(
            id = "egi5_u7_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The road is closed. There ___ an accident.",
            hint = "Informasi baru yang menjelaskan kondisi jalan sekarang.",
            options = listOf("'s been", "was been", "is been", "has being"),
            correctAnswer = "'s been",
            explanationId = "Untuk berita terbaru yang hasilnya terasa sekarang (jalan ditutup), gunakan Present perfect 'There has been' (singkatan: \"There's been an accident.\").",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 14",
            vocabTags = listOf("road", "closed", "accident")
        ),
        // 3 (FIB)
        QuizQuestion(
            id = "egi5_u7_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Tom ___ his key. He doesn't have it now. (lose)",
            hint = "Rumus Present perfect untuk subjek tunggal 'Tom': has + V3.",
            correctAnswer = "has lost",
            acceptedAlternatives = listOf("'s lost"),
            explanationId = "Tindakan lampau yang memiliki hasil di masa sekarang (kuncinya belum ada sekarang) memakai Present perfect: 'Tom has lost his key.' (V3 dari 'lose' adalah 'lost').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 14",
            vocabTags = listOf("lost", "key", "now")
        ),
        // 4 (MC)
        QuizQuestion(
            id = "egi5_u7_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Sally is still here. She ___ out.",
            hint = "Negatif Present perfect: hasn't + V3.",
            options = listOf("hasn't went", "didn't gone", "haven't gone", "hasn't gone"),
            correctAnswer = "hasn't gone",
            explanationId = "Hasil di masa sekarang adalah Sally masih ada di sini. Subjek tunggal 'Sally' memakai bentuk negatif Present perfect 'hasn't' + V3 'gone'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 14",
            vocabTags = listOf("still", "here", "gone out")
        ),
        // 5 (MC)
        QuizQuestion(
            id = "egi5_u7_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "James is on holiday. He ___ to Italy.",
            hint = "Gunakan 'gone to' jika ia masih berada di sana atau dalam perjalanan.",
            options = listOf("has been", "has gone", "have gone", "has going"),
            correctAnswer = "has gone",
            explanationId = "Perbedaan 'gone (to)' vs 'been (to)': 'He has gone to Italy' artinya James sedang berada di Italia atau sedang dalam perjalanan ke sana sekarang.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 14",
            vocabTags = listOf("holiday", "gone to", "Italy")
        ),
        // 6 (FIB)
        QuizQuestion(
            id = "egi5_u7_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Amy is back home now. She ___ to Italy. (be)",
            hint = "Gunakan 'been to' karena ia sudah pergi dan kini sudah kembali.",
            correctAnswer = "has been",
            acceptedAlternatives = listOf("'s been"),
            explanationId = "'Amy has been to Italy' artinya ia sudah pernah pergi ke Italia dan sekarang sudah kembali ke rumah (berbeda dengan 'has gone to').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 14",
            vocabTags = listOf("back home", "been to", "Italy")
        ),
        // 7 (MC)
        QuizQuestion(
            id = "egi5_u7_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Are you hungry? – No, I ___ lunch.",
            hint = "Kata 'just' berarti 'baru saja', diletakkan antara have dan V3.",
            options = listOf("'ve just had", "just have had", "'ve had just", "am just having"),
            correctAnswer = "'ve just had",
            explanationId = "'Just' berarti waktu yang sangat dekat (baru saja). Posisinya berada di antara 'have/has' dan past participle (V3): \"I've just had lunch.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 14",
            vocabTags = listOf("hungry", "just", "lunch")
        ),
        // 8 (MC)
        QuizQuestion(
            id = "egi5_u7_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Don't forget to phone Paul. – I ___ him.",
            hint = "'Already' menyatakan tindakan terjadi lebih cepat dari perkiraan.",
            options = listOf("already have phoned", "'ve phoned already", "'ve already phoned", "has already phoned"),
            correctAnswer = "'ve already phoned",
            explanationId = "'Already' digunakan untuk menyatakan sesuatu sudah terjadi lebih cepat dari perkiraan, biasanya diletakkan di antara 'have/has' dan V3: \"I've already phoned him.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 14",
            vocabTags = listOf("forget", "already", "phoned")
        ),
        // 9 (MC)
        QuizQuestion(
            id = "egi5_u7_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "What time is Mark leaving? – He ___.",
            hint = "Gunakan Present perfect dengan 'already' untuk subjek tunggal 'he'.",
            options = listOf("'s left already", "'s already left", "already left has", "have already left"),
            correctAnswer = "'s already left",
            explanationId = "Mark sudah berangkat lebih cepat dari perkiraan. Untuk subjek 'he', pola yang tepat adalah \"He's already left.\" (singkatan dari 'He has already left.').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 14",
            vocabTags = listOf("leaving", "already", "left")
        ),
        // 10 (FIB)
        QuizQuestion(
            id = "egi5_u7_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "___ raining yet? (it / stop)",
            hint = "Kalimat tanya Present perfect: Has + subjek + V3 (... yet?).",
            correctAnswer = "Has it stopped",
            explanationId = "'Yet' berarti 'sampai sekarang' dan digunakan pada kalimat tanya maupun negatif Present perfect. Polanya: 'Has it stopped raining yet?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 14",
            vocabTags = listOf("stopped", "raining", "yet")
        ),
        // 11 (MC)
        QuizQuestion(
            id = "egi5_u7_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I wrote the email, but I ___ it yet.",
            hint = "'Yet' dipakai di akhir kalimat negatif Present perfect.",
            options = listOf("didn't send", "hasn't sent", "haven't send", "haven't sent"),
            correctAnswer = "haven't sent",
            explanationId = "Dengan kata 'yet' di akhir kalimat negatif, gunakan Present perfect negatif: 'I haven't sent it yet.' (V3 dari 'send' adalah 'sent').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 14",
            vocabTags = listOf("email", "sent", "yet")
        ),
        // 12 (MC)
        QuizQuestion(
            id = "egi5_u7_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Maria's English wasn't very good before. Now it is better. Her English ___.",
            hint = "Perubahan yang hasilnya terlihat sekarang memakai Present perfect.",
            options = listOf("has improved", "have improved", "is improved", "improves"),
            correctAnswer = "has improved",
            explanationId = "'Her English' (tunggal) mengalami peningkatan yang hasilnya nyata sekarang. Gunakan Present perfect: 'Her English has improved.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 15 & 337",
            vocabTags = listOf("English", "improved", "better")
        ),
        // 13 (MC)
        QuizQuestion(
            id = "egi5_u7_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I can't find my bag anywhere. My bag ___.",
            hint = "Gunakan Present perfect dari 'disappear' (menghilang).",
            options = listOf("have disappeared", "has disappeared", "disappearing", "is disappear"),
            correctAnswer = "has disappeared",
            explanationId = "Karena tasnya tidak ada sekarang, gunakan Present perfect untuk menyatakan hasil terkini: 'My bag has disappeared.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 15 & 337",
            vocabTags = listOf("bag", "disappeared", "find")
        ),
        // 14 (FIB)
        QuizQuestion(
            id = "egi5_u7_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Lisa can't walk and her leg is in plaster. She ___ her leg. (break)",
            hint = "Present perfect untuk 'she': has + V3 dari 'break'.",
            correctAnswer = "has broken",
            acceptedAlternatives = listOf("'s broken"),
            explanationId = "Bentuk past participle (V3) dari 'break' adalah 'broken'. Karena akibatnya masih dirasakan sekarang (tidak bisa berjalan), gunakan Present perfect: 'She has broken her leg.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 15 & 337",
            vocabTags = listOf("walk", "plaster", "broken", "leg")
        ),
        // 15 (MC)
        QuizQuestion(
            id = "egi5_u7_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Last week the bus fare was £1.80. Now it is £2. The bus fare ___.",
            hint = "Phrasal verb 'go up' (naik) dalam Present perfect.",
            options = listOf("has went up", "have gone up", "has gone up", "went up has"),
            correctAnswer = "has gone up",
            explanationId = "Tarif bus naik dan sekarang harganya lebih tinggi (£2). Gunakan Present perfect dengan V3 dari 'go' yaitu 'gone': 'The bus fare has gone up.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 15 & 337",
            vocabTags = listOf("bus fare", "gone up", "price")
        ),
        // 16 (MC)
        QuizQuestion(
            id = "egi5_u7_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Dan didn't have a beard before. Now he has a beard. He ___ a beard.",
            hint = "Past participle (V3) dari 'grow' adalah 'grown'.",
            options = listOf("has grow", "has grew", "have grown", "has grown"),
            correctAnswer = "has grown",
            explanationId = "Perubahan penampilan yang terlihat sekarang memakai Present perfect. V3 dari 'grow' adalah 'grown', jadi: 'Dan has grown a beard.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 15 & 337",
            vocabTags = listOf("beard", "grown", "now")
        ),
        // 17 (MC)
        QuizQuestion(
            id = "egi5_u7_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "My sweater is too small now after washing. My sweater ___.",
            hint = "V3 dari 'shrink' (menyusut) adalah 'shrunk'.",
            options = listOf("has shrunk", "has shrank", "has shrinked", "have shrunk"),
            correctAnswer = "has shrunk",
            explanationId = "'Shrink' adalah irregular verb (shrink – shrank – shrunk). Karena sweternya sekarang menjadi kecil, gunakan Present perfect: 'My sweater has shrunk.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 15 & 337",
            vocabTags = listOf("sweater", "small", "shrunk")
        ),
        // 18 (FIB)
        QuizQuestion(
            id = "egi5_u7_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Hello! I ___ to the shops. Look at all the things I bought! (just / be)",
            hint = "Gunakan 'have just been' karena ia sudah kembali dari toko.",
            correctAnswer = "have just been",
            acceptedAlternatives = listOf("'ve just been"),
            explanationId = "Karena pembicara sudah kembali sekarang sambil membawa belanjaan, gunakan 'been to' dengan 'just': \"Hello! I've just been to the shops.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 15 & 337",
            vocabTags = listOf("shops", "just been", "bought")
        ),
        // 19 (MC)
        QuizQuestion(
            id = "egi5_u7_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Where's Tom? – He ___ out. He'll be back in an hour.",
            hint = "Tom baru saja pergi keluar dan belum kembali.",
            options = listOf("has just been", "has just gone", "just has gone", "is just gone"),
            correctAnswer = "has just gone",
            explanationId = "Tom belum kembali (akan kembali satu jam lagi), sehingga kita memakai 'has gone out' dengan 'just' di tengah: 'Tom has just gone out.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 15 & 337",
            vocabTags = listOf("just", "gone out", "back")
        ),
        // 20 (MC)
        QuizQuestion(
            id = "egi5_u7_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "___ my bag anywhere? I can't find it.",
            hint = "Pertanyaan Present perfect dengan subjek 'you' dan V3 dari 'see'.",
            options = listOf("Did you seen", "Has you seen", "Have you seen", "Have you saw"),
            correctAnswer = "Have you seen",
            explanationId = "Gunakan 'Have + you + V3' untuk menanyakan kejadian relevan dengan situasi sekarang: 'Have you seen my bag anywhere?' (V3 dari 'see' adalah 'seen').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 15 & 337",
            vocabTags = listOf("seen", "bag", "anywhere")
        ),
        // 21 (FIB)
        QuizQuestion(
            id = "egi5_u7_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I can't log in because I ___ my password. (forget)",
            hint = "Present perfect dari 'forget' (V3: 'forgotten').",
            correctAnswer = "have forgotten",
            acceptedAlternatives = listOf("'ve forgotten"),
            explanationId = "Akibatnya terasa sekarang (tidak bisa masuk akun), sehingga gunakan Present perfect: \"I've forgotten my password.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 15 & 337",
            vocabTags = listOf("log in", "forgotten", "password")
        ),
        // 22 (MC)
        QuizQuestion(
            id = "egi5_u7_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I emailed Sam yesterday, but he ___.",
            hint = "Sampai saat ini Sam belum membalas email.",
            options = listOf("haven't replied", "hasn't replied", "hasn't reply", "isn't replied"),
            correctAnswer = "hasn't replied",
            explanationId = "Untuk menyatakan bahwa sampai sekarang ia belum membalas, gunakan negatif Present perfect dengan subjek 'he': 'He hasn't replied.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 15 & 337",
            vocabTags = listOf("emailed", "replied", "hasn't")
        ),
        // 23 (MC)
        QuizQuestion(
            id = "egi5_u7_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "It was raining an hour ago, and now it's sunny. The weather ___.",
            hint = "Perubahan cuaca yang terlihat saat ini memakai Present perfect.",
            options = listOf("has changed", "have changed", "is changinged", "was changed"),
            correctAnswer = "has changed",
            explanationId = "Kata 'the weather' bersifat tunggal (uncountable). Karena perubahannya terlihat saat ini, gunakan Present perfect: 'The weather has changed.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 15 & 337",
            vocabTags = listOf("weather", "changed", "sunny")
        ),
        // 24 (MC)
        QuizQuestion(
            id = "egi5_u7_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Is David going to apply for the job? – He ___ yet.",
            hint = "Gunakan negatif Present perfect dengan 'yet'.",
            options = listOf("haven't decided", "hasn't decide", "didn't decided", "hasn't decided"),
            correctAnswer = "hasn't decided",
            explanationId = "Pada kalimat negatif dengan 'yet' (sampai sekarang belum), subjek tunggal 'he' menggunakan 'hasn't decided': 'He hasn't decided yet.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 15 & 337",
            vocabTags = listOf("apply", "decided", "yet")
        ),
        // 25 (FIB)
        QuizQuestion(
            id = "egi5_u7_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 7,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "___ yet? – No, it starts next Monday. (your course / start)",
            hint = "Kalimat tanya Present perfect untuk subjek tunggal 'your course'.",
            correctAnswer = "Has your course started",
            explanationId = "Dengan kata 'yet' di akhir pertanyaan, gunakan Present perfect: 'Has your course started yet?' ('your course' tunggal → pakai 'Has').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 15 & 337",
            vocabTags = listOf("course", "started", "yet")
        )
    )
}
