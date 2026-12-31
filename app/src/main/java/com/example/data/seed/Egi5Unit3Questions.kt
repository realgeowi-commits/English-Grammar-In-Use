package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 3 — English Grammar in Use (Fifth Edition), hlm. 6–7 & kunci hlm. 336.
 * Present continuous and present simple 1 (I am doing and I do).
 * Total: 30 soal (15 Pilihan Ganda + 15 Isian Singkat).
 */
internal object Egi5Unit3Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // 1 (MC)
        QuizQuestion(
            id = "egi5_u3_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The water ___. Be careful! Don't touch the kettle.",
            hint = "Sedang terjadi tepat saat berbicara (sementara).",
            options = listOf("boils", "is boiling", "boil", "are boiling"),
            correctAnswer = "is boiling",
            explanationId = "Gunakan Present continuous ('is boiling') untuk kejadian yang sedang berlangsung saat berbicara. Bandingkan dengan fakta umum di Present simple: 'Water boils at 100 degrees Celsius.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 6",
            vocabTags = listOf("water", "boiling", "careful", "kettle")
        ),
        // 2 (FIB)
        QuizQuestion(
            id = "egi5_u3_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Water ___ at 100 degrees Celsius.",
            hint = "Fakta ilmiah permanen. Kata kerja: 'boil'.",
            correctAnswer = "boils",
            explanationId = "Karena kalimat ini menyatakan kebenaran umum/fakta ilmiah yang selalu berlaku, gunakan Present simple: 'Water boils at 100 degrees Celsius.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 6",
            vocabTags = listOf("water", "boils", "degrees", "Celsius")
        ),
        // 3 (MC)
        QuizQuestion(
            id = "egi5_u3_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Listen to those people. What language ___?",
            hint = "Tindakan yang sedang berlangsung sekarang.",
            options = listOf("do they speak", "are they speaking", "they are speaking", "does they speak"),
            correctAnswer = "are they speaking",
            explanationId = "Kata 'Listen!' menunjukkan bahwa pembicara meminta kita mendengarkan kejadian yang sedang berlangsung saat ini, jadi gunakan Present continuous: 'What language are they speaking?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 6",
            vocabTags = listOf("listen", "language", "speaking")
        ),
        // 4 (MC)
        QuizQuestion(
            id = "egi5_u3_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Excuse me, ___ English?",
            hint = "Menanyakan kemampuan/fakta umum tentang seseorang.",
            options = listOf("are you speaking", "do you speak", "does you speak", "you speak"),
            correctAnswer = "do you speak",
            explanationId = "Untuk menanyakan kemampuan berbicara bahasa secara umum (bukan hanya detik ini), gunakan Present simple: 'Excuse me, do you speak English?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 6",
            vocabTags = listOf("excuse me", "speak", "English")
        ),
        // 5 (FIB)
        QuizQuestion(
            id = "egi5_u3_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I ___ with some friends until I find a place of my own.",
            hint = "Situasi sementara. Kata kerja: 'live' dalam bentuk Present continuous.",
            correctAnswer = "am living",
            acceptedAlternatives = listOf("'m living"),
            explanationId = "Gunakan Present continuous untuk situasi sementara: 'I'm living with some friends until I find a place of my own.'. Frasa 'until I find...' menegaskan bahwa ini bukan permanen.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 6",
            vocabTags = listOf("living", "friends", "until", "place")
        ),
        // 6 (FIB)
        QuizQuestion(
            id = "egi5_u3_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "My parents ___ in London. They have lived there all their lives. (live)",
            hint = "Situasi permanen sepanjang hidup menggunakan Present simple.",
            correctAnswer = "live",
            explanationId = "Gunakan Present simple untuk situasi permanen atau jangka panjang. Karena orang tuanya telah tinggal di London sepanjang hidup mereka ('all their lives') dan subjek 'my parents' jamak, gunakan bentuk dasar 'live' (bukan 'are living').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 6",
            vocabTags = listOf("parents", "live", "London", "all their lives")
        ),
        // 7 (MC)
        QuizQuestion(
            id = "egi5_u3_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I always ___ to work by car.",
            hint = "Kebiasaan yang selalu dilakukan setiap saat (bukan keluhan).",
            options = listOf("am going", "go", "goes", "going"),
            correctAnswer = "go",
            explanationId = "'I always do' berarti saya melakukannya setiap saat sebagai kebiasaan rutin. Gunakan Present simple: 'I always go to work by car.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 6",
            vocabTags = listOf("always", "work", "by car")
        ),
        // 8 (MC)
        QuizQuestion(
            id = "egi5_u3_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I've lost my keys again. I ___ them!",
            hint = "Terlalu sering terjadi / bernada mengeluh (I'm always doing).",
            options = listOf("always lose", "'m always losing", "always loses", "losing always"),
            correctAnswer = "'m always losing",
            explanationId = "Pola 'I'm always doing...' dipakai saat sesuatu terjadi terlalu sering atau lebih sering dari biasanya, dan sering bernada mengeluh: \"I'm always losing them.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 6",
            vocabTags = listOf("lost", "keys", "again", "always losing")
        ),
        // 9 (MC)
        QuizQuestion(
            id = "egi5_u3_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "He is never satisfied. He ___!",
            hint = "Kebiasaan yang terlalu sering dilakukan dan mengganggu/dikeluhkan.",
            options = listOf("always complains", "'s always complaining", "always complain", "is complain always"),
            correctAnswer = "'s always complaining",
            explanationId = "Karena pembicara merasa kesal/mengeluh bahwa ia terlalu sering mengeluh, gunakan Present continuous dengan 'always': \"He's always complaining.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 6",
            vocabTags = listOf("satisfied", "complaining", "always")
        ),
        // 10 (FIB)
        QuizQuestion(
            id = "egi5_u3_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Stop ignoring me! You ___ at your phone. (always / look)",
            hint = "Pola keluhan karena terlalu sering melihat ponsel.",
            correctAnswer = "are always looking",
            acceptedAlternatives = listOf("'re always looking"),
            explanationId = "Untuk mengungkapkan kejengkelan karena seseorang terlalu sering melakukan sesuatu, gunakan 'you are always + V-ing': \"You're always looking at your phone.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 6",
            vocabTags = listOf("ignoring", "always", "looking", "phone")
        ),
        // 11 (MC)
        QuizQuestion(
            id = "egi5_u3_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Ben ___ to find a job, but he hasn't had any luck yet.",
            hint = "Sedang dalam proses mencari pekerjaan sekitar waktu sekarang.",
            options = listOf("tries", "is trying", "try", "are trying"),
            correctAnswer = "is trying",
            explanationId = "Usaha mencari kerja yang masih berlangsung saat ini (belum selesai/belum berhasil) menggunakan Present continuous: 'Ben is trying to find a job'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 7 & 336",
            vocabTags = listOf("trying", "find", "job", "luck")
        ),
        // 12 (FIB)
        QuizQuestion(
            id = "egi5_u3_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Martina ___ her mother every day. (phone)",
            hint = "Keterangan waktu 'every day' menandakan kebiasaan rutin (Present simple).",
            correctAnswer = "phones",
            explanationId = "Frasa 'every day' menunjukkan rutinitas yang terjadi berulang kali, sehingga wajib memakai Present simple (bukan continuous). Subjek tunggal 'Martina' (she) membutuhkan akhiran -s → 'phones'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 7 & 336",
            vocabTags = listOf("phones", "mother", "every day")
        ),
        // 13 (MC)
        QuizQuestion(
            id = "egi5_u3_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Those two students are whispering in the corner. What ___ about?",
            hint = "Pertanyaan tentang percakapan yang sedang berlangsung.",
            options = listOf("do they talk", "are they talking", "they talk", "is they talking"),
            correctAnswer = "are they talking",
            explanationId = "Karena percakapan sedang terjadi saat kita melihat mereka, gunakan Present continuous: 'What are they talking about?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 7 & 336",
            vocabTags = listOf("whispering", "corner", "talking about")
        ),
        // 14 (FIB)
        QuizQuestion(
            id = "egi5_u3_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I must go now. It ___ late.",
            hint = "Perubahan yang sedang terjadi sekarang. Kata kerja: 'get'.",
            correctAnswer = "is getting",
            acceptedAlternatives = listOf("'s getting"),
            explanationId = "Perubahan situasi yang sedang berlangsung saat ini ('semakin larut') menggunakan Present continuous: \"It's getting late.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 7 & 336",
            vocabTags = listOf("must", "go now", "getting late")
        ),
        // 15 (MC)
        QuizQuestion(
            id = "egi5_u3_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "'Come on! It's time to leave.' – 'OK, I ___.'",
            hint = "Tindakan yang langsung dilakukan saat itu juga.",
            options = listOf("come", "'m coming", "comes", "do come"),
            correctAnswer = "'m coming",
            explanationId = "Respons spontan bahwa pembicara sedang bersiap/berjalan datang saat ini memakai Present continuous: \"OK, I'm coming.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 7 & 336",
            vocabTags = listOf("come on", "leave", "coming")
        ),
        // 16 (FIB)
        QuizQuestion(
            id = "egi5_u3_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Paul is never late. He always ___ work on time. (start)",
            hint = "Kebiasaan teratur setiap hari (pola 'always do', bukan keluhan).",
            correctAnswer = "starts",
            explanationId = "Kalimat ini menjelaskan kebiasaan positif Paul yang selalu tepat waktu setiap hari ('always do' = netral setiap saat). Gunakan Present simple dengan akhiran -s untuk subjek 'he' → 'starts'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 7 & 336",
            vocabTags = listOf("never late", "always", "starts", "on time")
        ),
        // 17 (MC)
        QuizQuestion(
            id = "egi5_u3_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The River Nile ___ into the Mediterranean.",
            hint = "Fakta geografis yang permanen.",
            options = listOf("is flowing", "flows", "flow", "are flowing"),
            correctAnswer = "flows",
            explanationId = "Arah aliran Sungai Nil adalah fakta alam permanen, sehingga harus menggunakan Present simple: 'The River Nile flows into the Mediterranean.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 7 & 336",
            vocabTags = listOf("River Nile", "flows", "Mediterranean")
        ),
        // 18 (FIB)
        QuizQuestion(
            id = "egi5_u3_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "The river ___ very fast today – much faster than usual.",
            hint = "Kondisi sementara hari ini. Kata kerja: 'flow'.",
            correctAnswer = "is flowing",
            acceptedAlternatives = listOf("'s flowing"),
            explanationId = "Karena kalimat menyebut 'today' dan membandingkannya dengan kondisi biasa ('much faster than usual'), ini adalah kondisi sementara → gunakan Present continuous: 'is flowing'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 7 & 336",
            vocabTags = listOf("river", "flowing", "today", "usual")
        ),
        // 19 (MC)
        QuizQuestion(
            id = "egi5_u3_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Rachel is in New York right now. She ___ at the Park Hotel.",
            hint = "Tempat menginap sementara saat berada di New York sekarang.",
            options = listOf("stays", "is staying", "stay", "are staying"),
            correctAnswer = "is staying",
            explanationId = "Menginap di hotel selama perjalanan berlangsung sekarang adalah situasi sementara, sehingga gunakan Present continuous: \"She's staying at the Park Hotel.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 7 & 336",
            vocabTags = listOf("right now", "staying", "hotel")
        ),
        // 20 (MC)
        QuizQuestion(
            id = "egi5_u3_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "She always ___ at the Park Hotel when she's in New York.",
            hint = "Kebiasaan berulang setiap kali berkunjung ke New York.",
            options = listOf("is staying", "stays", "stay", "staying"),
            correctAnswer = "stays",
            explanationId = "Kalimat ini menjelaskan kebiasaan berulang setiap kali ia pergi ke New York ('always ... when she's in New York'), jadi gunakan Present simple: 'stays'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 7 & 336",
            vocabTags = listOf("always", "stays", "when")
        ),
        // 21 (MC)
        QuizQuestion(
            id = "egi5_u3_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Which sentence expresses annoyance that something happens TOO often?",
            hint = "Cari pola 'be + always + V-ing'.",
            options = listOf(
                "I always lock the front door before bed.",
                "She's always forgetting her password!",
                "We always eat dinner together at seven.",
                "He always checks his email in the morning."
            ),
            correctAnswer = "She's always forgetting her password!",
            explanationId = "Bentuk 'be + always + V-ing' ('She's always forgetting') dipakai untuk mengungkapkan bahwa suatu kejadian terjadi terlalu sering dan biasanya bernada mengeluh atau kesal.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 6",
            vocabTags = listOf("always", "forgetting", "password")
        ),
        // 22 (FIB)
        QuizQuestion(
            id = "egi5_u3_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "What's that noise? Why ___? (the baby / cry)",
            hint = "Tulis bentuk tanya Present continuous: auxiliary + subjek + V-ing.",
            correctAnswer = "is the baby crying",
            acceptedAlternatives = listOf("'s the baby crying"),
            explanationId = "Suara yang terdengar sekarang menunjukkan kejadian sedang berlangsung: 'Why is the baby crying?'. Gunakan Present continuous karena merujuk pada detik ini.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 6–7",
            vocabTags = listOf("noise", "baby", "crying")
        ),
        // 23 (MC)
        QuizQuestion(
            id = "egi5_u3_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I don't usually go to the cinema, but I ___ this evening with friends.",
            hint = "Bandingkan kebiasaan ('usually') dengan rencana/situasi spesifik malam ini.",
            options = listOf("go", "am going", "goes", "do go"),
            correctAnswer = "am going",
            explanationId = "Bagian pertama memakai Present simple ('don't usually go') untuk kebiasaan, sedangkan bagian kedua memakai Present continuous ('am going') untuk pengecualian/rencana khusus malam ini.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 6",
            vocabTags = listOf("usually", "cinema", "this evening")
        ),
        // 24 (MC)
        QuizQuestion(
            id = "egi5_u3_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Hurry up! The bus ___. I don't want to miss it.",
            hint = "Bus sedang datang mendekat saat berbicara.",
            options = listOf("comes", "is coming", "come", "do come"),
            correctAnswer = "is coming",
            explanationId = "Ungkapan 'Hurry up!' menandakan kejadian yang mendesak dan sedang berlangsung saat ini: 'The bus is coming.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 6–7",
            vocabTags = listOf("hurry up", "bus", "coming", "miss")
        ),
        // 25 (FIB)
        QuizQuestion(
            id = "egi5_u3_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Julia is very good at languages. She ___ four languages very well. (speak)",
            hint = "Kemampuan permanen, bukan sedang berbicara detik ini.",
            correctAnswer = "speaks",
            explanationId = "Kemampuan permanen menguasai bahasa memakai Present simple, bukan continuous. Karena subjeknya 'she', gunakan 'speaks'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 6",
            vocabTags = listOf("languages", "speaks", "very well")
        ),
        // 26 (FIB)
        QuizQuestion(
            id = "egi5_u3_q26",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "John works hard most of the time, but today he's tired so he ___ very fast. (not / work)",
            hint = "Kondisi sementara hari ini (negatif Present continuous untuk 'he').",
            correctAnswer = "isn't working",
            acceptedAlternatives = listOf("is not working"),
            explanationId = "Bagian pertama memakai Present simple ('works hard') untuk kebiasaan umum, sedangkan bagian kedua menyebut pengecualian sementara 'today'. Gunakan negatif Present continuous: 'isn't working' (atau 'is not working').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 6",
            vocabTags = listOf("works hard", "today", "tired", "working")
        ),
        // 27 (FIB)
        QuizQuestion(
            id = "egi5_u3_q27",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "My uncle ___ a taxi for a living. He has done it for twenty years. (drive)",
            hint = "Profesi permanen menggunakan Present simple.",
            correctAnswer = "drives",
            explanationId = "Pekerjaan atau situasi permanen ('for twenty years') memakai Present simple, bukan continuous. Subjek tunggal 'my uncle' (he) menambahkan akhiran -s pada 'drive' → 'drives'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 6",
            vocabTags = listOf("uncle", "drives", "taxi", "twenty years")
        ),
        // 28 (FIB)
        QuizQuestion(
            id = "egi5_u3_q28",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I can't stand living with him. He ___ dirty dishes in the sink! (always / leave)",
            hint = "Pola keluhan karena terjadi terlalu sering: is + always + V-ing.",
            correctAnswer = "is always leaving",
            acceptedAlternatives = listOf("'s always leaving"),
            explanationId = "Kalimat 'I can't stand...' mengungkapkan rasa kesal terhadap kebiasaan yang terlalu sering dilakukan. Gunakan pola 'be + always + V-ing' → 'is always leaving' (atau \"'s always leaving\").",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 6",
            vocabTags = listOf("always", "leaving", "dirty dishes", "sink")
        ),
        // 29 (FIB)
        QuizQuestion(
            id = "egi5_u3_q29",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Please speak quietly. The students ___ to a listening test right now. (listen)",
            hint = "Kegiatan yang sedang berlangsung detik ini (subjek jamak 'the students').",
            correctAnswer = "are listening",
            acceptedAlternatives = listOf("'re listening"),
            explanationId = "Permintaan 'Please speak quietly' dan frasa 'right now' menandakan aksi sedang berlangsung saat berbicara. Subjek jamak 'the students' memakai Present continuous: 'are listening'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 6–7",
            vocabTags = listOf("quietly", "students", "listening", "right now")
        ),
        // 30 (FIB)
        QuizQuestion(
            id = "egi5_u3_q30",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 3,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I ___ to the office by train, except this week because the line is closed. (usually / go)",
            hint = "Kebiasaan rutin memakai Present simple dengan posisi adverb 'usually' sebelum kata kerja.",
            correctAnswer = "usually go",
            explanationId = "Rutinitas umum menggunakan Present simple, berbeda dengan pengecualian sementara 'this week'. Keterangan frekuensi 'usually' diletakkan sebelum kata kerja utama 'go': 'I usually go to the office by train'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 6–7",
            vocabTags = listOf("usually", "office", "train", "except")
        )
    )
}
