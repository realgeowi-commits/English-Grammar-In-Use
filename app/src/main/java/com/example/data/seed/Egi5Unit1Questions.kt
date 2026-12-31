package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 1 — English Grammar in Use (Fifth Edition), hlm. 2–3 & kunci hlm. 336.
 * Total: 30 soal (15 Pilihan Ganda + 15 Isian Singkat).
 */
internal object Egi5Unit1Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // 1 (MC)
        QuizQuestion(
            id = "egi5_u1_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Please don't make so much noise. I ___ to work.",
            hint = "Tindakan sedang berlangsung tepat saat kalimat diucapkan.",
            options = listOf("try", "am trying", "tried", "tries"),
            correctAnswer = "am trying",
            explanationId = "Gunakan Present continuous (am/is/are + -ing) untuk tindakan yang sedang berlangsung sekarang pada saat berbicara dan belum selesai. Subjek 'I' berpasangan dengan 'am' + 'trying'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 2",
            vocabTags = listOf("noise", "trying", "work")
        ),
        // 2 (FIB)
        QuizQuestion(
            id = "egi5_u1_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Let's go out now. It ___ any more.",
            hint = "Bentuk negatif Present continuous dari 'rain' untuk subjek 'it'.",
            correctAnswer = "isn't raining",
            acceptedAlternatives = listOf("is not raining"),
            explanationId = "Kata 'now' dan 'any more' menunjukkan situasi saat ini yang sudah berhenti terjadi. Bentuk negatif Present continuous untuk subjek 'it' adalah 'isn't raining' (atau 'is not raining').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 2",
            vocabTags = listOf("go out", "raining", "any more")
        ),
        // 3 (MC)
        QuizQuestion(
            id = "egi5_u1_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Sarah is in her car right now. She ___ to work.",
            hint = "Kegiatan sedang dilakukan saat ini dan belum selesai.",
            options = listOf("drives", "is driving", "drive", "drove"),
            correctAnswer = "is driving",
            explanationId = "Karena Sarah sedang berada di dalam mobil sekarang, gunakan Present continuous: 'is driving'. Rumus untuk subjek tunggal he/she/it adalah 'is' + verb-ing.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 2",
            vocabTags = listOf("car", "driving", "work")
        ),
        // 4 (MC)
        QuizQuestion(
            id = "egi5_u1_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Kate wants to work in Italy, so she ___ Italian.",
            hint = "Tindakan dalam proses sekitar waktu sekarang, belum tentu detik ini.",
            options = listOf("learns", "is learning", "learned", "learn"),
            correctAnswer = "is learning",
            explanationId = "Present continuous juga dipakai untuk aktivitas yang sudah dimulai dan sedang dalam proses di sekitar waktu sekarang (walaupun Kate tidak sedang belajar tepat pada detik kita berbicara).",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 2",
            vocabTags = listOf("wants", "learning", "Italy")
        ),
        // 5 (FIB)
        QuizQuestion(
            id = "egi5_u1_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "The population of the world ___ very fast.",
            hint = "Perubahan yang sudah mulai terjadi. Kata kerja: 'increase'.",
            correctAnswer = "is increasing",
            acceptedAlternatives = listOf("'s increasing"),
            explanationId = "Gunakan Present continuous untuk membicarakan perubahan atau tren yang sedang terjadi, sering kali dengan kata kerja seperti 'increase', 'get', 'change', 'grow', dan 'improve'. Subjek 'the population' (tunggal) memakai 'is increasing'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 2",
            vocabTags = listOf("population", "world", "increasing")
        ),
        // 6 (FIB)
        QuizQuestion(
            id = "egi5_u1_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "You can turn off the radio. I ___ to it. (not / listen)",
            hint = "Bentuk negatif Present continuous untuk subjek 'I'.",
            correctAnswer = "am not listening",
            acceptedAlternatives = listOf("'m not listening"),
            explanationId = "Untuk menyatakan bahwa seseorang sedang tidak melakukan sesuatu saat ini dengan subjek 'I', gunakan rumus: I + am not + V-ing → 'I am not listening' (atau bentuk singkat \"I'm not listening\"). Jangan gunakan \"don't listen\" karena konteksnya terjadi sekarang.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 3 & 336",
            vocabTags = listOf("turn off", "radio", "listening")
        ),
        // 7 (MC)
        QuizQuestion(
            id = "egi5_u1_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I ___ a really good book at the moment. It's about a young astronaut.",
            hint = "Sedang dalam proses membaca di periode waktu sekarang.",
            options = listOf("read", "'m reading", "reads", "was read"),
            correctAnswer = "'m reading",
            explanationId = "Frasa 'at the moment' menandakan aktivitas yang sedang berlangsung dalam periode sekitar sekarang, meskipun pembicara tidak sedang membuka buku tersebut tepat saat berbicara. Jadi gunakan Present continuous: \"I'm reading\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 2",
            vocabTags = listOf("book", "at the moment", "reading")
        ),
        // 8 (FIB)
        QuizQuestion(
            id = "egi5_u1_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "You ___ hard today. – Yes, I have a lot to do.",
            hint = "Dengan keterangan waktu 'today', pakai bentuk singkat atau penuh dari 'are working'.",
            correctAnswer = "are working",
            acceptedAlternatives = listOf("'re working"),
            explanationId = "Present continuous sering digunakan dengan keterangan waktu sekitar sekarang seperti 'today', 'this week', dan 'this year'. Subjek 'you' berpasangan dengan 'are working' (\"You're working\").",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 2",
            vocabTags = listOf("working", "hard", "today")
        ),
        // 9 (MC)
        QuizQuestion(
            id = "egi5_u1_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The company I work for ___ so well this year.",
            hint = "Keterangan waktu 'this year' menunjukkan situasi sementara tahun ini.",
            options = listOf("isn't doing", "doesn't do", "aren't doing", "don't do"),
            correctAnswer = "isn't doing",
            explanationId = "Untuk periode sekitar sekarang seperti 'this year', gunakan Present continuous. Subjek 'the company' adalah kata benda tunggal, sehingga bentuk negatifnya adalah 'isn't doing'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 2",
            vocabTags = listOf("company", "this year", "doing")
        ),
        // 10 (MC)
        QuizQuestion(
            id = "egi5_u1_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "___ your English getting better?",
            hint = "Kalimat tanya Present continuous untuk perubahan yang sedang terjadi.",
            options = listOf("Does", "Do", "Is", "Are"),
            correctAnswer = "Is",
            explanationId = "Kata kerja 'getting' (perubahan yang mulai terjadi) membentuk pertanyaan Present continuous dengan 'am/is/are' di awal kalimat. Karena 'your English' tunggal, gunakan 'Is': 'Is your English getting better?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 2",
            vocabTags = listOf("English", "getting", "better")
        ),
        // 11 (MC)
        QuizQuestion(
            id = "egi5_u1_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Look at that girl with the camera! She ___ a picture.",
            hint = "Perhatikan tindakan yang sedang terlihat berlangsung.",
            options = listOf("takes", "is taking", "take", "took"),
            correctAnswer = "is taking",
            explanationId = "Kalimat perintah 'Look at...' menandakan aksi yang sedang terjadi saat itu juga. Ejaan bentuk -ing dari 'take' menghilangkan huruf 'e' menjadi 'taking' → 'is taking'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 3 & 336",
            vocabTags = listOf("camera", "taking", "picture")
        ),
        // 12 (FIB)
        QuizQuestion(
            id = "egi5_u1_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "He can't walk quickly right now because he ___ a shoelace.",
            hint = "Present continuous dari kata kerja 'tie' (perhatikan perubahan ejaan ie → y + ing).",
            correctAnswer = "is tying",
            acceptedAlternatives = listOf("'s tying"),
            explanationId = "Kata kerja yang berakhiran '-ie' seperti 'tie' berubah menjadi '-ying' saat ditambah -ing ('tying'). Subjek 'he' memakai 'is' → 'is tying a shoelace'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 3 & 336",
            vocabTags = listOf("tying", "shoelace", "quickly")
        ),
        // 13 (MC)
        QuizQuestion(
            id = "egi5_u1_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Be careful! Those pedestrians ___ the road right now.",
            hint = "Subjek jamak sedang melakukan aksi saat ini.",
            options = listOf("is crossing", "are crossing", "cross", "crossed"),
            correctAnswer = "are crossing",
            explanationId = "Subjek 'those pedestrians' berbentuk jamak, sehingga pasangan 'be' yang benar dalam Present continuous adalah 'are': 'are crossing the road'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 3 & 336",
            vocabTags = listOf("careful", "crossing", "road")
        ),
        // 14 (MC)
        QuizQuestion(
            id = "egi5_u1_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "He looks confused. He ___ his head.",
            hint = "Tindakan yang sedang berlangsung sekarang. Kata kerja: 'scratch'.",
            options = listOf("scratches", "is scratching", "are scratching", "scratching"),
            correctAnswer = "is scratching",
            explanationId = "Dalam Present continuous, kata kerja 'be' wajib ada sebelum V-ing. Karena subjeknya 'he', bentuk yang tepat adalah 'is scratching' (menggaruk kepalanya).",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 3 & 336",
            vocabTags = listOf("confused", "scratching", "head")
        ),
        // 15 (FIB)
        QuizQuestion(
            id = "egi5_u1_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Where's Mia? Oh, look! She ___ behind a tree. (hide)",
            hint = "Ejaan bentuk -ing dari kata kerja 'hide' (hapus huruf 'e' di akhir).",
            correctAnswer = "is hiding",
            acceptedAlternatives = listOf("'s hiding"),
            explanationId = "Kalimat 'Oh, look!' menandakan aksi yang sedang berlangsung saat berbicara. Kata kerja 'hide' berakhiran huruf '-e' yang tidak dibunyikan, sehingga huruf 'e' dihilangkan sebelum menambah '-ing' → 'hiding' (bukan 'hidding'). Subjek 'she' berpasangan dengan 'is' → 'is hiding'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 3 & 336",
            vocabTags = listOf("hiding", "behind", "tree")
        ),
        // 16 (FIB)
        QuizQuestion(
            id = "egi5_u1_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Look across the street! They ___ to somebody.",
            hint = "Subjek 'they' + Present continuous dari kata kerja 'wave'.",
            correctAnswer = "are waving",
            acceptedAlternatives = listOf("'re waving"),
            explanationId = "Subjek jamak 'they' selalu berpasangan dengan 'are'. Kata kerja 'wave' kehilangan huruf 'e' sebelum '-ing' menjadi 'waving' → 'are waving to somebody'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 3 & 336",
            vocabTags = listOf("street", "waving", "somebody")
        ),
        // 17 (MC)
        QuizQuestion(
            id = "egi5_u1_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Oh no, there's a big crowd outside. What ___?",
            hint = "Pertanyaan mengenai kejadian yang sedang berlangsung sekarang.",
            options = listOf("happens", "'s happening", "happen", "did happen"),
            correctAnswer = "'s happening",
            explanationId = "Untuk menanyakan apa yang sedang terjadi saat ini, gunakan 'What is happening?' atau bentuk singkatnya \"What's happening?\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 3 & 336",
            vocabTags = listOf("crowd", "outside", "happening")
        ),
        // 18 (MC)
        QuizQuestion(
            id = "egi5_u1_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "You look so sad. Why ___?",
            hint = "Urutan kata tanya Present continuous: Why + be + subject + V-ing.",
            options = listOf("you are crying", "are you crying", "do you crying", "is you crying"),
            correctAnswer = "are you crying",
            explanationId = "Pada kalimat tanya Present continuous, posisi 'am/is/are' diletakkan sebelum subjek: 'Why are you crying?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 3 & 336",
            vocabTags = listOf("sad", "why", "crying")
        ),
        // 19 (MC)
        QuizQuestion(
            id = "egi5_u1_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "___ she working today? – No, it's her day off.",
            hint = "Bentuk tanya Present continuous untuk subjek 'she'.",
            options = listOf("Does", "Do", "Is", "Are"),
            correctAnswer = "Is",
            explanationId = "Karena kata kerja utamanya sudah berbentuk '-ing' ('working') dan subjeknya 'she', gunakan auxiliary 'Is': 'Is she working today?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 3 & 336",
            vocabTags = listOf("working", "today", "day off")
        ),
        // 20 (MC)
        QuizQuestion(
            id = "egi5_u1_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Hi, Mark! Long time no see. What are you doing ___?",
            hint = "Keterangan waktu untuk menanyakan kesibukan sekitar masa sekarang.",
            options = listOf("yesterday", "these days", "every year", "last night"),
            correctAnswer = "these days",
            explanationId = "Ungkapan 'these days' (akhir-akhir ini) sering dipadukan dengan Present continuous untuk menanyakan kegiatan yang sedang berlangsung di periode sekarang.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 3 & 336",
            vocabTags = listOf("long time", "doing", "these days")
        ),
        // 21 (FIB)
        QuizQuestion(
            id = "egi5_u1_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Your daughter is at university now. What ___ at the moment? (she / study)",
            hint = "Tulis kalimat tanya Present continuous: auxiliary + subjek + V-ing.",
            correctAnswer = "is she studying",
            acceptedAlternatives = listOf("'s she studying"),
            explanationId = "Kalimat tanya Present continuous lengkapnya adalah 'What is she studying?'. Rumusnya: kata tanya + am/is/are + subjek + verb-ing ('is she studying').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 3 & 336",
            vocabTags = listOf("university", "studying", "daughter")
        ),
        // 22 (FIB)
        QuizQuestion(
            id = "egi5_u1_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I hear you started a new course. Are you ___ it? (enjoy)",
            hint = "Setelah 'are you', ubah kata kerja 'enjoy' menjadi bentuk -ing.",
            correctAnswer = "enjoying",
            explanationId = "Dalam pola pertanyaan Present continuous 'Are you + V-ing?', kata kerja 'enjoy' tidak berubah huruf 'y'-nya saat ditambah '-ing' → 'enjoying'. Kalimat lengkapnya: 'Are you enjoying it?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 3 & 336",
            vocabTags = listOf("course", "enjoying", "started")
        ),
        // 23 (MC)
        QuizQuestion(
            id = "egi5_u1_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Emma is on holiday in Bali and she ___ a great time.",
            hint = "Menyatakan pengalaman menyenangkan yang sedang berlangsung.",
            options = listOf("has", "is having", "have", "having"),
            correctAnswer = "is having",
            explanationId = "Frasa 'have a great time' (bersenang-senang) menyatakan tindakan/pengalaman, sehingga sangat wajar digunakan dalam Present continuous: \"She's having a great time.\"",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 3 & 336",
            vocabTags = listOf("holiday", "having", "great time")
        ),
        // 24 (MC)
        QuizQuestion(
            id = "egi5_u1_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Paul and Sarah have had an argument and now they ___ to one another.",
            hint = "Situasi sementara yang sedang terjadi akibat pertengkaran.",
            options = listOf("don't speak", "aren't speaking", "isn't speaking", "didn't speak"),
            correctAnswer = "aren't speaking",
            explanationId = "Kata 'now' dan konteks pertengkaran baru saja menunjukkan situasi sementara saat ini. Subjek 'they' memakai bentuk negatif Present continuous: 'aren't speaking'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 3 & 336",
            vocabTags = listOf("argument", "speaking", "one another")
        ),
        // 25 (FIB)
        QuizQuestion(
            id = "egi5_u1_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "It was sunny ten minutes ago, but now dark clouds are coming. The weather ___.",
            hint = "Perubahan yang sedang terjadi sekarang. Kata kerja: 'change'.",
            correctAnswer = "is changing",
            acceptedAlternatives = listOf("'s changing"),
            explanationId = "Untuk perubahan yang sudah mulai terjadi sekarang, gunakan Present continuous dengan kata kerja seperti 'change': 'The weather is changing' (\"The weather's changing\").",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 2 & 336",
            vocabTags = listOf("sunny", "clouds", "weather", "changing")
        ),
        // 26 (FIB)
        QuizQuestion(
            id = "egi5_u1_q26",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "The children are quiet right now. They ___ on the floor reading stories. (sit)",
            hint = "Perhatikan aturan penggandaan huruf konsonan akhir pada kata 'sit' sebelum menambah -ing.",
            correctAnswer = "are sitting",
            acceptedAlternatives = listOf("'re sitting"),
            explanationId = "Subjek jamak 'they' berpasangan dengan 'are' dalam Present continuous. Untuk kata kerja satu suku kata berpola konsonan-vokal-konsonan seperti 'sit', konsonan akhir digandakan sebelum ditambah '-ing' → 'sitting' ('are sitting').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 2–3",
            vocabTags = listOf("children", "sitting", "floor", "stories")
        ),
        // 27 (FIB)
        QuizQuestion(
            id = "egi5_u1_q27",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "At first I didn't like my job, but I ___ to enjoy it now. (start)",
            hint = "Perubahan perasaan yang mulai terjadi sekarang. Gunakan subjek 'I' + am + V-ing.",
            correctAnswer = "am starting",
            acceptedAlternatives = listOf("'m starting"),
            explanationId = "Present continuous dipakai untuk perubahan yang baru mulai terjadi di masa sekarang dengan kata kerja seperti 'start', 'begin', 'get', 'change', 'increase', dan 'improve'. Subjek 'I' memakai 'am starting' (atau \"I'm starting\").",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 2",
            vocabTags = listOf("job", "starting", "enjoy", "now")
        ),
        // 28 (FIB)
        QuizQuestion(
            id = "egi5_u1_q28",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "My neighbours ___ a new garage this week, so it's quite noisy. (build)",
            hint = "Kegiatan yang sedang berlangsung di periode 'this week' dengan subjek jamak.",
            correctAnswer = "are building",
            acceptedAlternatives = listOf("'re building"),
            explanationId = "Keterangan waktu 'this week' merujuk pada periode sekitar sekarang, sehingga gunakan Present continuous. Karena 'my neighbours' (tetangga-tetangga) berbentuk jamak, gunakan 'are building'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 2",
            vocabTags = listOf("neighbours", "building", "garage", "this week")
        ),
        // 29 (FIB)
        QuizQuestion(
            id = "egi5_u1_q29",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "You're wearing your coat and carrying a bag. Where ___? (you / go)",
            hint = "Urutan kalimat tanya Present continuous: auxiliary + subjek + V-ing.",
            correctAnswer = "are you going",
            explanationId = "Pada kalimat tanya Present continuous dengan kata tanya 'Where', letakkan 'am/is/are' sebelum subjek lalu ikuti V-ing: 'Where are you going?'. Rumus: Wh-word + am/is/are + subjek + V-ing.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 3",
            vocabTags = listOf("coat", "carrying", "bag", "going")
        ),
        // 30 (FIB)
        QuizQuestion(
            id = "egi5_u1_q30",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 1,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Tom isn't hungry at the moment, so he ___ his lunch. (not / eat)",
            hint = "Bentuk negatif Present continuous untuk subjek tunggal 'he'.",
            correctAnswer = "isn't eating",
            acceptedAlternatives = listOf("is not eating"),
            explanationId = "Frasa 'at the moment' menunjukkan kondisi saat ini. Bentuk negatif Present continuous untuk subjek tunggal 'he' adalah 'isn't' (atau 'is not') diikuti V-ing: 'he isn't eating his lunch'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 2–3",
            vocabTags = listOf("hungry", "at the moment", "eating", "lunch")
        )
    )
}
