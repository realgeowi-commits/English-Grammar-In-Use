package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 16 — English Grammar in Use (Fifth Edition), hlm. 32–33 & kunci hlm. 339.
 * Past perfect continuous (I had been doing)
 * Total: 25 soal (12 Pilihan Ganda, 6 Isian Kosong, 4 Terjemahan ID→EN, 3 Terjemahan EN→ID).
 */
internal object Egi5Unit16Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 12 MULTIPLE CHOICE ---
        // 1 (MC)
        QuizQuestion(
            id = "egi5_u16_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Yesterday morning I got up and looked out of the window. The sun was shining, but the ground was very wet. It ___.",
            hint = "Hujan tidak sedang turun saat itu, tetapi bekasnya terlihat jelas (tanah basah).",
            options = listOf("was raining", "has been raining", "had been raining", "rained"),
            correctAnswer = "had been raining",
            explanationId = "Gunakan Past perfect continuous ('had been raining') untuk menjelaskan aktivitas yang berlangsung dan baru berhenti sebelum titik waktu di masa lampau.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 32",
            vocabTags = listOf("ground", "wet", "had been raining")
        ),
        // 2 (MC)
        QuizQuestion(
            id = "egi5_u16_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "When the boys came into the house, their clothes were dirty and their hair was untidy. They ___.",
            hint = "Bekas aktivitas berkelanjutan sebelum mereka masuk rumah.",
            options = listOf("were fighting", "have been fighting", "'d been fighting", "fight"),
            correctAnswer = "'d been fighting",
            explanationId = "Pakaian kotor dan rambut berantakan adalah akibat dari aktivitas berkelanjutan sebelumnya di masa lampau → gunakan 'They'd been fighting.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 32",
            vocabTags = listOf("untidy", "had been fighting")
        ),
        // 3 (MC)
        QuizQuestion(
            id = "egi5_u16_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I was very tired when I got home. I ___ hard all day.",
            hint = "Aktivitas berlangsung sepanjang hari sebelum saya sampai di rumah.",
            options = listOf("have been working", "had been working", "am working", "worked been"),
            correctAnswer = "had been working",
            explanationId = "Gunakan Past perfect continuous ('had been working') untuk menyatakan durasi kerja keras yang berlangsung sebelum tiba di rumah ('got home').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 32",
            vocabTags = listOf("tired", "had been working", "all day")
        ),
        // 4 (MC)
        QuizQuestion(
            id = "egi5_u16_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "At last the bus came. I ___ for 20 minutes.",
            hint = "Menunggu selama 20 menit SEBELUM busnya datang di masa lalu.",
            options = listOf("'ve been waiting", "'d been waiting", "was waiting", "am waiting"),
            correctAnswer = "'d been waiting",
            explanationId = "Bandingkan: sebelum sekarang = 'I've been waiting'; sebelum bus datang (masa lampau) = 'I'd been waiting for 20 minutes.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 32",
            vocabTags = listOf("at last", "had been waiting")
        ),
        // 5 (MC)
        QuizQuestion(
            id = "egi5_u16_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "James was out of breath. He ___.",
            hint = "Keadaan terengah-engah di masa lampau ('was').",
            options = listOf("has been running", "had been running", "is running", "runs"),
            correctAnswer = "had been running",
            explanationId = "Karena 'was out of breath' berada di masa lampau, gunakan Past perfect continuous ('had been running'), bukan 'has been running'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 32",
            vocabTags = listOf("out of breath", "had been running")
        ),
        // 6 (MC)
        QuizQuestion(
            id = "egi5_u16_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "It ___ when we went out. The sun was shining. But it had been raining, so the ground was wet.",
            hint = "Menggambarkan cuaca yang TIDAK sedang terjadi tepat saat kami keluar.",
            options = listOf("hadn't been raining", "wasn't raining", "isn't raining", "hasn't rained"),
            correctAnswer = "wasn't raining",
            explanationId = "Past continuous ('wasn't raining') menyatakan sesuatu yang sedang (tidak) berlangsung tepat pada saat kami keluar rumah.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 32",
            vocabTags = listOf("wasn't raining", "sun was shining")
        ),
        // 7 (MC)
        QuizQuestion(
            id = "egi5_u16_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "We were good friends. We ___ each other for years.",
            hint = "'know' adalah stative verb (tidak lazim memakai bentuk continuous).",
            options = listOf("had been knowing", "had known", "have known", "were knowing"),
            correctAnswer = "had known",
            explanationId = "Kata kerja keadaan seperti 'know' TIDAK dipakai dalam bentuk continuous. Gunakan Past perfect simple: 'We had known each other for years.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 32",
            vocabTags = listOf("stative verb", "had known")
        ),
        // 8 (MC)
        QuizQuestion(
            id = "egi5_u16_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "When I went to Madrid a few years ago, I stayed with a friend of mine. She ___ there very long, but she knew the city very well.",
            hint = "Bentuk negatif Past perfect continuous dari 'live'.",
            options = listOf("hasn't been living", "hadn't been living", "wasn't living", "didn't live"),
            correctAnswer = "hadn't been living",
            explanationId = "Menyatakan durasi tinggal sebelum saya berkunjung ke Madrid → gunakan Past perfect continuous negatif: 'hadn't been living'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 32",
            vocabTags = listOf("hadn't been living", "Madrid")
        ),
        // 9 (MC)
        QuizQuestion(
            id = "egi5_u16_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "We ___ tennis for about half an hour when it started to rain heavily.",
            hint = "Aktivitas berlangsung 30 menit sebelum hujan deras turun.",
            options = listOf("'ve been playing", "'d been playing", "were playing", "are playing"),
            correctAnswer = "'d been playing",
            explanationId = "Ada durasi 'for about half an hour' sebelum kejadian lampau 'started to rain' → gunakan Past perfect continuous ('We'd been playing').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 32",
            vocabTags = listOf("tennis", "had been playing")
        ),
        // 10 (MC)
        QuizQuestion(
            id = "egi5_u16_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I hope the bus comes soon. I ___ for 20 minutes.",
            hint = "Lihat konteks 'I hope ... comes soon' (masa SEKARANG).",
            options = listOf("'d been waiting", "'ve been waiting", "was waiting", "had waited"),
            correctAnswer = "'ve been waiting",
            explanationId = "Karena penutur masih menunggu sampai SEKARANG ('I hope the bus comes soon'), gunakan Present perfect continuous ('I've been waiting').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 32",
            vocabTags = listOf("hope", "have been waiting")
        ),
        // 11 (MC)
        QuizQuestion(
            id = "egi5_u16_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Katherine was lying on the sofa. She was tired because she ___ hard.",
            hint = "Penyebab rasa lelah yang sudah berlangsung sebelumnya.",
            options = listOf("was working", "had been working", "has been working", "is working"),
            correctAnswer = "had been working",
            explanationId = "Katherine berbaring ('was lying') karena sebelumnya telah bekerja keras → gunakan Past perfect continuous ('had been working').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 32",
            vocabTags = listOf("sofa", "tired", "had been working")
        ),
        // 12 (MC)
        QuizQuestion(
            id = "egi5_u16_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I was sad when the shop closed. I ___ going there.",
            hint = "'like' adalah kata kerja keadaan (stative verb).",
            options = listOf("had always been liking", "had always liked", "have always liked", "was always liking"),
            correctAnswer = "had always liked",
            explanationId = "Sama seperti 'know', kata kerja 'like' tidak digunakan dalam bentuk continuous. Gunakan Past perfect simple: 'had always liked'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 32",
            vocabTags = listOf("stative verb", "had always liked")
        ),

        // --- 6 FILL IN THE BLANK ---
        // 13 (FIB)
        QuizQuestion(
            id = "egi5_u16_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "He was very tired. He ___ for two hours. (run)",
            hint = "Past perfect continuous: had been + Verb-ing.",
            correctAnswer = "had been running",
            acceptedAlternatives = listOf("'d been running"),
            explanationId = "Rumus Past perfect continuous adalah had been + Verb-ing: 'had been running' (huruf 'n' digandakan).",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 33 & 339",
            vocabTags = listOf("running", "two hours")
        ),
        // 14 (FIB)
        QuizQuestion(
            id = "egi5_u16_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "When I arrived, everybody was sitting round the table with their mouths full. They ___. (eat)",
            hint = "Gunakan rumus Past perfect continuous: had been + Verb-ing.",
            correctAnswer = "had been eating",
            acceptedAlternatives = listOf("'d been eating", "were eating"),
            explanationId = "Di sini keduanya dapat menjelaskan situasi tersebut, namun fokus pada aktivitas yang sudah berlangsung sebelum saya tiba memakai Past perfect continuous: 'had been eating'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 33 & 339",
            vocabTags = listOf("mouths full", "had been eating")
        ),
        // 15 (FIB)
        QuizQuestion(
            id = "egi5_u16_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Ken gave up smoking two years ago. He ___ for 30 years. (smoke)",
            hint = "Aktivitas selama 30 tahun sebelum ia berhenti dua tahun lalu.",
            correctAnswer = "had been smoking",
            acceptedAlternatives = listOf("'d been smoking"),
            explanationId = "Aktivitas merokok berlangsung selama 30 tahun sebelum titik masa lalu ('gave up smoking') → gunakan 'had been smoking'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 33 & 339",
            vocabTags = listOf("gave up", "had been smoking")
        ),
        // 16 (FIB)
        QuizQuestion(
            id = "egi5_u16_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "It was very noisy next door. Our neighbours ___ a party. (have)",
            hint = "Past perfect continuous dari 'have a party'.",
            correctAnswer = "had been having",
            acceptedAlternatives = listOf("'d been having", "were having"),
            explanationId = "Dengan 'have' bermakna mengadakan acara ('have a party'), bentuk continuous boleh dipakai: 'had been having a party'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 33 & 339",
            vocabTags = listOf("noisy", "neighbours", "had been having")
        ),
        // 17 (FIB)
        QuizQuestion(
            id = "egi5_u16_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I was disappointed when I had to cancel my holiday. I ___ forward to it. (look)",
            hint = "Past perfect continuous dari 'look forward to'.",
            correctAnswer = "had been looking",
            acceptedAlternatives = listOf("'d been looking"),
            explanationId = "Menantikan liburan berlangsung terus-menerus sebelum pembatalan ('had to cancel') → gunakan 'had been looking forward to it'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 33 & 339",
            vocabTags = listOf("disappointed", "look forward to")
        ),
        // 18 (FIB)
        QuizQuestion(
            id = "egi5_u16_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Sarah and I were good friends. We ___ each other for ten years. (know)",
            hint = "Hati-hati! 'know' adalah stative verb.",
            correctAnswer = "had known",
            acceptedAlternatives = listOf("'d known"),
            explanationId = "Karena 'know' adalah kata kerja keadaan (stative verb), gunakan Past perfect simple ('had known'), BUKAN 'had been knowing'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 32",
            vocabTags = listOf("stative verb", "had known")
        ),

        // --- 4 TRANSLATE ID -> EN ---
        // 19 (ID->EN)
        QuizQuestion(
            id = "egi5_u16_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya sangat lelah ketika sampai di rumah. Saya sudah bekerja keras seharian.",
            hint = "Gunakan 'I'd been working hard all day.'.",
            correctAnswer = "I was very tired when I got home. I'd been working hard all day.",
            acceptedAlternatives = listOf(
                "I was very tired when I got home. I had been working hard all day",
                "I was very tired when I arrived home. I had been working hard all day",
                "I was very tired when I arrived home. I'd been working hard all day"
            ),
            explanationId = "Kalimat kedua menjelaskan sebab kelelahan di masa lampau dengan durasi 'all day', sehingga tepat memakai Past perfect continuous ('I'd been working hard all day').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 32",
            vocabTags = listOf("tired", "got home", "working hard")
        ),
        // 20 (ID->EN)
        QuizQuestion(
            id = "egi5_u16_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Akhirnya busnya datang. Saya sudah menunggu selama 20 menit.",
            hint = "Gunakan 'At last the bus came.' + 'I'd been waiting for 20 minutes.'.",
            correctAnswer = "At last the bus came. I'd been waiting for 20 minutes.",
            acceptedAlternatives = listOf(
                "At last the bus came. I had been waiting for 20 minutes",
                "Finally the bus came. I had been waiting for 20 minutes",
                "Finally the bus came. I'd been waiting for 20 minutes"
            ),
            explanationId = "Menunggu 20 menit berlangsung sebelum bus datang di masa lalu → wajib memakai Past perfect continuous ('I'd been waiting').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 32",
            vocabTags = listOf("at last", "waiting", "20 minutes")
        ),
        // 21 (ID->EN)
        QuizQuestion(
            id = "egi5_u16_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "James terengah-engah saat itu. Dia habis berlari.",
            hint = "Gunakan Past simple ('was out of breath') + Past perfect continuous ('had been running').",
            correctAnswer = "James was out of breath. He had been running.",
            acceptedAlternatives = listOf(
                "James was out of breath. He'd been running",
                "James was out of breath then. He had been running",
                "James was out of breath at that time. He'd been running"
            ),
            explanationId = "Karena 'was out of breath' merujuk masa lampau, gunakan Past perfect continuous ('He had been running') untuk menjelaskan penyebabnya.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 32",
            vocabTags = listOf("out of breath", "had been running")
        ),
        // 22 (ID->EN)
        QuizQuestion(
            id = "egi5_u16_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kami sudah saling mengenal selama bertahun-tahun.",
            hint = "Ingat! 'know' adalah stative verb → gunakan 'had known' (bukan 'had been knowing').",
            correctAnswer = "We had known each other for years.",
            acceptedAlternatives = listOf(
                "We'd known each other for years",
                "We have known each other for years",
                "We've known each other for years"
            ),
            explanationId = "Untuk konteks masa lampau (Unit 16), karena 'know' adalah stative verb maka gunakan Past perfect simple: 'We had known each other for years.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 32",
            vocabTags = listOf("known", "each other", "for years")
        ),

        // --- 3 TRANSLATE EN -> ID ---
        // 23 (EN->ID)
        QuizQuestion(
            id = "egi5_u16_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "The sun was shining, but the ground was very wet. It had been raining.",
            hint = "'the ground was very wet' = tanahnya sangat basah.",
            correctAnswer = "Matahari bersinar, tetapi tanahnya sangat basah. Sebelumnya hujan turun.",
            acceptedAlternatives = listOf(
                "Matahari sedang bersinar, tapi tanah sangat basah. Sebelumnya telah hujan",
                "Matahari bersinar tetapi tanah sangat basah. Tadi hujan turun"
            ),
            explanationId = "'It had been raining' menunjukkan hujan baru saja berhenti sebelum matahari bersinar.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 32",
            vocabTags = listOf("shining", "ground", "wet")
        ),
        // 24 (EN->ID)
        QuizQuestion(
            id = "egi5_u16_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "She hadn't been living there very long, but she knew the city very well.",
            hint = "'hadn't been living' = belum lama tinggal.",
            correctAnswer = "Dia belum lama tinggal di sana, tetapi dia sangat mengenal kota itu.",
            acceptedAlternatives = listOf(
                "Ia belum tinggal terlalu lama di sana, tapi ia mengenal kota itu dengan sangat baik",
                "Dia belum terlalu lama tinggal di sana, tetapi sangat tahu kota itu"
            ),
            explanationId = "Past perfect continuous negatif 'hadn't been living' menerangkan durasi tinggal sebelum kunjungan di masa lalu.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 32",
            vocabTags = listOf("hadn't been living", "knew")
        ),
        // 25 (EN->ID)
        QuizQuestion(
            id = "egi5_u16_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 16,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Katherine was lying on the sofa. She was tired because she'd been working hard.",
            hint = "'was lying on the sofa' = sedang berbaring di sofa.",
            correctAnswer = "Katherine sedang berbaring di sofa. Dia lelah karena dia sudah bekerja keras.",
            acceptedAlternatives = listOf(
                "Katherine berbaring di sofa. Ia lelah karena telah bekerja keras",
                "Katherine sedang rebahan di sofa. Dia capek karena habis bekerja keras"
            ),
            explanationId = "'Was lying' menggambarkan posisi saat itu (Past continuous), sedangkan 'she'd been working hard' menjelaskan sebab sebelumnya (Past perfect continuous).",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 32",
            vocabTags = listOf("lying", "sofa", "working hard")
        )
    )
}
