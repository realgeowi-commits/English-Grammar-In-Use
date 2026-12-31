package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 9 — English Grammar in Use (Fifth Edition), hlm. 18–19 & kunci hlm. 337–338.
 * Present perfect continuous (I have been doing).
 * Total: 25 soal (18 Pilihan Ganda + 7 Isian Singkat).
 */
internal object Egi5Unit9Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // 1 (MC)
        QuizQuestion(
            id = "egi5_u9_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The ground is wet. It ___.",
            hint = "Aktivitas baru saja berhenti dan buktinya masih terlihat sekarang.",
            options = listOf("has rained", "is raining", "'s been raining", "was raining"),
            correctAnswer = "'s been raining",
            explanationId = "Gunakan Present perfect continuous (has/have + been + -ing) untuk aktivitas yang baru saja berhenti dan dampaknya masih terlihat sekarang (tanah basah): \"It's been raining.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 18",
            vocabTags = listOf("ground", "wet", "raining")
        ),
        // 2 (MC)
        QuizQuestion(
            id = "egi5_u9_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Why are you out of breath? ___ you ___?",
            hint = "Menanyakan aktivitas fisik yang baru saja berhenti dan efeknya terasa sekarang.",
            options = listOf("Have / been running", "Are / running", "Do / run", "Did / been running"),
            correctAnswer = "Have / been running",
            explanationId = "Ketika efek suatu aktivitas masih terlihat sekarang (kehabisan napas), gunakan pertanyaan Present perfect continuous: \"Have you been running?\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 18",
            vocabTags = listOf("out of breath", "running")
        ),
        // 3 (FIB)
        QuizQuestion(
            id = "egi5_u9_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Paul is very tired. He ___ hard. (work)",
            hint = "Gunakan rumus has + been + -ing untuk subjek tunggal 'He'.",
            correctAnswer = "has been working",
            acceptedAlternatives = listOf("'s been working"),
            explanationId = "Paul kelelahan sekarang sebagai akibat dari aktivitas yang baru selesai atau berlangsung terus: \"He's been working hard.\" (has + been + working).",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 18",
            vocabTags = listOf("tired", "working hard")
        ),
        // 4 (MC)
        QuizQuestion(
            id = "egi5_u9_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "How long ___ you ___ English?",
            hint = "Menanyakan durasi aktivitas yang dimulai di masa lampau hingga sekarang.",
            options = listOf("are / learning", "have / been learning", "do / learn", "did / learn"),
            correctAnswer = "have / been learning",
            explanationId = "Dengan kata tanya 'how long' untuk aktivitas yang masih berlanjut hingga sekarang, gunakan Present perfect continuous: \"How long have you been learning English?\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 18",
            vocabTags = listOf("how long", "learning", "English")
        ),
        // 5 (MC)
        QuizQuestion(
            id = "egi5_u9_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Ben is watching TV. He ___ TV all day.",
            hint = "Dimulai sejak pagi dan masih berlangsung sampai sekarang ('all day').",
            options = listOf("watches", "is watching", "has been watching", "watched"),
            correctAnswer = "has been watching",
            explanationId = "Aktivitas menonton TV masih berlangsung sepanjang hari hingga saat ini ('all day'), sehingga dipakai Present perfect continuous: \"He's been watching TV all day.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 18",
            vocabTags = listOf("watching TV", "all day")
        ),
        // 6 (MC)
        QuizQuestion(
            id = "egi5_u9_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Chris ___ well recently.",
            hint = "Bentuk negatif Present perfect continuous untuk subjek tunggal 'Chris'.",
            options = listOf("hasn't been feeling", "haven't been feeling", "isn't feeling been", "didn't feel been"),
            correctAnswer = "hasn't been feeling",
            explanationId = "Dengan 'recently' (akhir-akhir ini) untuk kondisi yang berlanjut sampai sekarang, gunakan negatif Present perfect continuous: \"Chris hasn't been feeling well recently.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 18",
            vocabTags = listOf("feeling well", "recently")
        ),
        // 7 (FIB)
        QuizQuestion(
            id = "egi5_u9_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Silvia is a very good tennis player. She ___ since she was eight. (play)",
            hint = "Tindakan berulang dalam periode waktu sejak usia 8 tahun hingga sekarang.",
            correctAnswer = "has been playing",
            acceptedAlternatives = listOf("'s been playing"),
            explanationId = "Present perfect continuous juga digunakan untuk tindakan berulang dalam suatu periode hingga sekarang: \"She's been playing since she was eight.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 18",
            vocabTags = listOf("tennis player", "since", "playing")
        ),
        // 8 (MC)
        QuizQuestion(
            id = "egi5_u9_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Every morning they meet in the same cafe. They ___ there for years.",
            hint = "Kebiasaan berulang dalam periode 'for years' hingga saat ini.",
            options = listOf("are going", "have been going", "go", "went"),
            correctAnswer = "have been going",
            explanationId = "Untuk tindakan berulang yang dimulai bertahun-tahun lalu dan terus berlangsung hingga sekarang, gunakan Present perfect continuous: \"They've been going there for years.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 18",
            vocabTags = listOf("cafe", "for years", "going")
        ),
        // 9 (MC)
        QuizQuestion(
            id = "egi5_u9_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Don't disturb me now. I ___.",
            hint = "Sedang berlangsung tepat pada saat berbicara (bukan durasi dari tadi).",
            options = listOf("'ve been working", "'m working", "worked", "have worked"),
            correctAnswer = "'m working",
            explanationId = "Perbandingan 'I am doing' vs 'I have been doing': karena ada penanda 'now' (sekarang juga), gunakan Present continuous: \"Don't disturb me now. I'm working.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 18",
            vocabTags = listOf("disturb", "now", "working")
        ),
        // 10 (MC)
        QuizQuestion(
            id = "egi5_u9_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I ___ hard. Now I'm going to have a break.",
            hint = "Baru saja selesai melakukan aktivitas yang sudah berlangsung dari tadi.",
            options = listOf("'m working", "work", "'ve been working", "was working"),
            correctAnswer = "'ve been working",
            explanationId = "Berbeda dengan 'I am working' (masih bekerja sekarang), kalimat ini menandakan pekerjaan berat baru selesai dan sekarang akan istirahat: \"I've been working hard.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 18",
            vocabTags = listOf("working hard", "have a break")
        ),
        // 11 (FIB)
        QuizQuestion(
            id = "egi5_u9_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Maria ___ English for two years. (learn)",
            hint = "Dimulai dua tahun lalu dan masih belajar sampai sekarang.",
            correctAnswer = "has been learning",
            acceptedAlternatives = listOf("'s been learning"),
            explanationId = "Gunakan Present perfect continuous untuk aktivitas yang dimulai di masa lampau dan berlanjut hingga sekarang dengan 'for two years': \"Maria has been learning English for two years.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 19 & 337–338",
            vocabTags = listOf("learning", "English", "for two years")
        ),
        // 12 (MC)
        QuizQuestion(
            id = "egi5_u9_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Hi, Kate. Your hair is wet. ___ you ___?",
            hint = "Aktivitas baru saja selesai dengan bukti rambut masih basah.",
            options = listOf("Have / been swimming", "Are / swimming", "Did / swim", "Do / swim"),
            correctAnswer = "Have / been swimming",
            explanationId = "Karena rambut Kate terlihat basah sekarang (dampak aktivitas yang baru selesai), gunakan: \"Hi, Kate. Have you been swimming?\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 19 & 337–338",
            vocabTags = listOf("wet hair", "swimming")
        ),
        // 13 (MC)
        QuizQuestion(
            id = "egi5_u9_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I'm sorry I'm late, Ben. ___ you ___ long?",
            hint = "Menanyakan sudah berapa lama Ben menunggu hingga saat ini.",
            options = listOf("Are / waiting", "Do / wait", "Have / been waiting", "Did / wait"),
            correctAnswer = "Have / been waiting",
            explanationId = "Menanyakan aktivitas menunggu yang dimulai sebelumnya hingga saat pembicara tiba memakai Present perfect continuous: \"Have you been waiting long?\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 19 & 337–338",
            vocabTags = listOf("late", "waiting long")
        ),
        // 14 (MC)
        QuizQuestion(
            id = "egi5_u9_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Why are you so dirty? What ___ you ___?",
            hint = "Menanyakan aktivitas yang baru selesai dan meninggalkan efek kotor.",
            options = listOf("have / been doing", "are / doing", "do / do", "have / doing"),
            correctAnswer = "have / been doing",
            explanationId = "Efek aktivitas masih terlihat sekarang (badan/pakaian kotor), sehingga pertanyaannya memakai Present perfect continuous: \"What have you been doing?\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 19 & 337–338",
            vocabTags = listOf("dirty", "doing")
        ),
        // 15 (FIB)
        QuizQuestion(
            id = "egi5_u9_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Hi, Tom. I ___ for you. Where have you been? (look)",
            hint = "Aktivitas mencari yang berlangsung dari tadi hingga bertemu sekarang.",
            correctAnswer = "have been looking",
            acceptedAlternatives = listOf("'ve been looking"),
            explanationId = "Pembicara mencari Tom dari tadi hingga akhirnya bertemu sekarang, jadi digunakan Present perfect continuous: \"I've been looking for you.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 19 & 337–338",
            vocabTags = listOf("looking for", "where have you been")
        ),
        // 16 (MC)
        QuizQuestion(
            id = "egi5_u9_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Why ___ you ___ at me like that? Stop it!",
            hint = "Aksi menatap itu sedang terjadi tepat saat ini.",
            options = listOf("have / been looking", "are / looking", "did / look", "have / looked"),
            correctAnswer = "are / looking",
            explanationId = "Perhatikan perbandingan dengan Present continuous: seseorang sedang menatap saat ini dan diminta berhenti sekarang ('Stop it!'), jadi pakai: \"Why are you looking at me like that?\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 19 & 337–338",
            vocabTags = listOf("looking at", "stop it")
        ),
        // 17 (MC)
        QuizQuestion(
            id = "egi5_u9_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Rachel is a teacher. She ___ for ten years.",
            hint = "Profesi yang dimulai 10 tahun lalu dan masih berlangsung.",
            options = listOf("is teaching", "teaches", "has been teaching", "taught"),
            correctAnswer = "has been teaching",
            explanationId = "Dengan durasi 'for ten years' untuk pekerjaan yang masih dilakukan hingga saat ini, gunakan Present perfect continuous: \"She's been teaching for ten years.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 19 & 337–338",
            vocabTags = listOf("teacher", "teaching", "ten years")
        ),
        // 18 (FIB)
        QuizQuestion(
            id = "egi5_u9_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "How long ___ here? (you / work)",
            hint = "Susun pertanyaan Present perfect continuous untuk subjek 'you'.",
            correctAnswer = "have you been working",
            acceptedAlternatives = listOf(),
            explanationId = "Untuk menanyakan lamanya seseorang bekerja di suatu tempat hingga sekarang, gunakan: \"How long have you been working here?\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 19 & 337–338",
            vocabTags = listOf("how long", "working here")
        ),
        // 19 (MC)
        QuizQuestion(
            id = "egi5_u9_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "It's dangerous to use your phone when you ___.",
            hint = "Mengacu pada aktivitas yang sedang dilakukan saat itu (bukan durasi dari lampau).",
            options = listOf("'ve been driving", "'re driving", "have driven", "been driving"),
            correctAnswer = "'re driving",
            explanationId = "Kalimat ini menjelaskan bahaya memakai ponsel tepat saat sedang mengemudi, sehingga menggunakan Present continuous: \"when you're driving\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 19 & 337–338",
            vocabTags = listOf("dangerous", "phone", "driving")
        ),
        // 20 (MC)
        QuizQuestion(
            id = "egi5_u9_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Laura ___ in South America for the last three months.",
            hint = "Periode tiga bulan terakhir hingga sekarang.",
            options = listOf("is travelling", "travels", "has been travelling", "travelled"),
            correctAnswer = "has been travelling",
            explanationId = "Frasa 'for the last three months' menunjukkan aktivitas perjalanan yang berlangsung hingga sekarang: \"Laura has been travelling in South America for the last three months.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 19 & 337–338",
            vocabTags = listOf("travelling", "South America", "three months")
        ),
        // 21 (MC)
        QuizQuestion(
            id = "egi5_u9_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "She is sitting on the sofa with a remote. She ___ TV.",
            hint = "Tampak baru menonton cukup lama hingga sekarang (contoh gambar buku hlm. 19).",
            options = listOf("'s been watching", "watches", "was watched", "been watching"),
            correctAnswer = "'s been watching",
            explanationId = "Mengacu pada latihan bergambar Unit 9 (hlm. 19): \"She's been watching TV.\" menjelaskan aktivitas yang baru berlangsung/masih berlanjut sampai saat ini.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 19 & 337–338",
            vocabTags = listOf("watching TV", "sofa")
        ),
        // 22 (FIB)
        QuizQuestion(
            id = "egi5_u9_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "They look exhausted with rackets in their hands. They ___ tennis. (play)",
            hint = "Gunakan Present perfect continuous untuk subjek 'They'.",
            correctAnswer = "have been playing",
            acceptedAlternatives = listOf("'ve been playing"),
            explanationId = "Bukti kelelahan dan raket di tangan menunjukkan aktivitas yang baru saja berhenti: \"They've been playing tennis.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 19 & 337–338",
            vocabTags = listOf("exhausted", "rackets", "playing tennis")
        ),
        // 23 (MC)
        QuizQuestion(
            id = "egi5_u9_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "We are soaked! We ___ in the rain for half an hour.",
            hint = "Tindakan berjalan di hujan selama setengah jam yang berakibat basah kuyup.",
            options = listOf("walk", "are walking", "'ve been walking", "were walking"),
            correctAnswer = "'ve been walking",
            explanationId = "Durasi 'for half an hour' dan dampak yang masih terasa sekarang (basah kuyup) memakai Present perfect continuous: \"We've been walking in the rain for half an hour.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 18",
            vocabTags = listOf("soaked", "walking", "half an hour")
        ),
        // 24 (MC)
        QuizQuestion(
            id = "egi5_u9_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Which sentence correctly uses Present perfect continuous?",
            hint = "Periksa rumus lengkap: have/has + been + verb-ing.",
            options = listOf(
                "He's been working all morning.",
                "He been working all morning.",
                "He's been work all morning.",
                "He's working since morning."
            ),
            correctAnswer = "He's been working all morning.",
            explanationId = "Rumus wajib Present perfect continuous adalah 'have/has + been + -ing'. Kalimat \"He's been working all morning.\" memiliki struktur lengkap dan tepat.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 18",
            vocabTags = listOf("structure", "been working", "all morning")
        ),
        // 25 (FIB)
        QuizQuestion(
            id = "egi5_u9_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 9,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "He is sweating heavily after his jog. He ___. (run)",
            hint = "Aktivitas lari yang baru saja berhenti (subjek tunggal 'He').",
            correctAnswer = "has been running",
            acceptedAlternatives = listOf("'s been running"),
            explanationId = "Keringat yang masih mengucur menunjukkan dampak aktivitas yang baru selesai: \"He's been running.\" (perhatikan penggandaan huruf 'n' pada 'running').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 19 & 337–338",
            vocabTags = listOf("sweating", "running")
        )
    )
}
