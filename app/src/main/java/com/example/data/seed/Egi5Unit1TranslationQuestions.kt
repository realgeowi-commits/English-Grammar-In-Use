package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal terjemahan Indonesia ↔ Inggris Unit 1 — English Grammar in Use (Fifth Edition), hlm. 2–3.
 * Topik: Present continuous (I am doing).
 * Total: 30 soal (15 ID → EN + 15 EN → ID).
 */
internal object Egi5Unit1TranslationQuestions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    private fun q(
        id: String,
        type: QuestionType,
        prompt: String,
        hint: String,
        answer: String,
        alts: List<String> = emptyList(),
        explanation: String,
        page: String,
        tags: List<String> = emptyList()
    ) = QuizQuestion(
        id = id,
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 1,
        type = type,
        prompt = prompt,
        hint = hint,
        correctAnswer = answer,
        acceptedAlternatives = alts,
        explanationId = explanation,
        bookReference = BOOK_REF,
        pageNumber = page,
        vocabTags = tags
    )

    val questions: List<QuizQuestion> = listOf(
        // === ID -> EN (15 soal: tr1–tr4 + tr9–tr19) ===
        q(
            id = "egi5_u1_tr1", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya sedang belajar bahasa Inggris sekarang.",
            hint = "Gunakan Present continuous: I am + V-ing + now.",
            answer = "I am studying English now.",
            alts = listOf("I'm studying English now", "I am learning English now", "I'm learning English now"),
            explanation = "Untuk tindakan yang sedang berlangsung sekarang, gunakan Present continuous: I am / I'm + V-ing ('studying' atau 'learning').",
            page = "hlm. 2", tags = listOf("studying", "English", "now")
        ),
        q(
            id = "egi5_u1_tr2", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia (perempuan) sedang menyetir ke kantor.",
            hint = "Rumus: She + is + driving + to work.",
            answer = "She is driving to work.",
            alts = listOf("She's driving to work", "She is driving to the office", "She's driving to the office"),
            explanation = "Subjek tunggal 'She' berpasangan dengan 'is' + verb-ing ('driving', huruf 'e' dihilangkan).",
            page = "hlm. 2", tags = listOf("driving", "work")
        ),
        q(
            id = "egi5_u1_tr3", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Hujan sudah tidak turun lagi sekarang.",
            hint = "Bentuk negatif Present continuous: It isn't raining any more.",
            answer = "It isn't raining any more.",
            alts = listOf("It is not raining any more", "It isn't raining anymore", "It is not raining anymore", "It isn't raining now", "It is not raining now"),
            explanation = "Bentuk negatif Present continuous untuk cuaca menggunakan subjek 'It' + 'isn't' / 'is not' + 'raining'.",
            page = "hlm. 2", tags = listOf("raining", "any more")
        ),
        q(
            id = "egi5_u1_tr4", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Mengapa kamu menangis?",
            hint = "Kalimat tanya: Why + are + you + V-ing?",
            answer = "Why are you crying?",
            alts = listOf("Why are you crying"),
            explanation = "Urutan kalimat tanya Present continuous: kata tanya (Why) + am/is/are (are) + subjek (you) + V-ing (crying).",
            page = "hlm. 3", tags = listOf("crying", "why")
        ),
        q(
            id = "egi5_u1_tr9", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Mereka sedang menunggu bus di depan stasiun.",
            hint = "Subjek jamak: They + are + waiting for + the bus + ...",
            answer = "They are waiting for the bus in front of the station.",
            alts = listOf("They're waiting for the bus in front of the station", "They are waiting for the bus outside the station", "They're waiting for the bus outside the station"),
            explanation = "Rumus positif Present continuous untuk subjek jamak adalah 'They + are + V-ing'. Kata kerja 'wait' memerlukan preposisi 'for' sebelum objek ('waiting for the bus').",
            page = "hlm. 2", tags = listOf("waiting", "bus", "station")
        ),
        q(
            id = "egi5_u1_tr10", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya sedang tidak mendengarkan radio sekarang.",
            hint = "Negatif Present continuous: I + am not + listening to + the radio.",
            answer = "I am not listening to the radio now.",
            alts = listOf("I'm not listening to the radio now", "I am not listening to the radio", "I'm not listening to the radio", "I am not listening to the radio right now", "I'm not listening to the radio right now"),
            explanation = "Bentuk negatif Present continuous untuk 'I' menggunakan 'am not' (atau \"'m not\") + V-ing. Jangan lupa preposisi 'to' setelah 'listen' → 'listening to the radio'.",
            page = "hlm. 2–3", tags = listOf("listening", "radio", "now")
        ),
        q(
            id = "egi5_u1_tr11", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia (laki-laki) sedang belajar bahasa Jepang karena ingin bekerja di Tokyo.",
            hint = "Aktivitas yang sedang berjalan di sekitar waktu sekarang: He is learning Japanese because ...",
            answer = "He is learning Japanese because he wants to work in Tokyo.",
            alts = listOf("He's learning Japanese because he wants to work in Tokyo", "He is studying Japanese because he wants to work in Tokyo", "He's studying Japanese because he wants to work in Tokyo"),
            explanation = "Menurut Unit 1 bagian B (hlm. 2), Present continuous dipakai untuk kegiatan yang sudah dimulai dan sedang berlangsung di sekitar waktu sekarang (walaupun tidak dilakukan detik ini): 'He is learning Japanese'.",
            page = "hlm. 2", tags = listOf("learning", "Japanese", "work", "Tokyo")
        ),
        q(
            id = "egi5_u1_tr12", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Apakah kamu sedang bekerja hari ini?",
            hint = "Kalimat tanya Present continuous: Are + you + working + today?",
            answer = "Are you working today?",
            alts = listOf("Are you working today"),
            explanation = "Dengan keterangan waktu sekitar sekarang ('today'), gunakan pertanyaan Present continuous: Are + subjek (you) + V-ing (working) → 'Are you working today?'.",
            page = "hlm. 2–3", tags = listOf("working", "today")
        ),
        q(
            id = "egi5_u1_tr13", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Cuaca sedang berubah dengan cepat.",
            hint = "Tren/perubahan yang sedang terjadi: The weather is changing fast.",
            answer = "The weather is changing fast.",
            alts = listOf("The weather is changing quickly", "The weather's changing fast", "The weather's changing quickly", "The weather is changing very fast"),
            explanation = "Unit 1 bagian C (hlm. 2) menjelaskan bahwa kata kerja perubahan seperti 'change', 'get', dan 'increase' memakai Present continuous. Kata kerja 'change' menghapus huruf 'e' menjadi 'changing'.",
            page = "hlm. 2", tags = listOf("weather", "changing", "fast")
        ),
        q(
            id = "egi5_u1_tr14", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Anak-anak itu sedang berlari di taman.",
            hint = "Ejaan bentuk -ing dari 'run' menggandakan huruf 'n': running.",
            answer = "The children are running in the park.",
            alts = listOf("Those children are running in the park", "The kids are running in the park", "Those kids are running in the park"),
            explanation = "Subjek jamak 'the children' memakai 'are'. Kata kerja satu suku kata berpola konsonan-vokal-konsonan seperti 'run' menggandakan konsonan akhir sebelum '-ing' → 'running'.",
            page = "hlm. 2–3", tags = listOf("children", "running", "park")
        ),
        q(
            id = "egi5_u1_tr15", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Apa yang sedang mereka bicarakan?",
            hint = "Pola tanya Wh-: What + are + they + talking about?",
            answer = "What are they talking about?",
            alts = listOf("What are they discussing"),
            explanation = "Rumus kalimat tanya Present continuous: kata tanya (What) + am/is/are (are) + subjek (they) + V-ing (talking about). Letakkan 'are' sebelum subjek 'they'.",
            page = "hlm. 3", tags = listOf("talking about", "what")
        ),
        q(
            id = "egi5_u1_tr16", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya mulai menikmati pekerjaan baru saya sekarang.",
            hint = "Perubahan yang baru mulai terjadi: I'm starting to enjoy ...",
            answer = "I'm starting to enjoy my new job now.",
            alts = listOf("I am starting to enjoy my new job now", "I am beginning to enjoy my new job now", "I'm beginning to enjoy my new job now", "I'm starting to enjoy my new job"),
            explanation = "Menurut Unit 1 bagian C (hlm. 2), gunakan Present continuous dengan 'start' atau 'begin' untuk menggambarkan perubahan yang mulai terjadi saat ini: 'I am starting to enjoy my new job now.'.",
            page = "hlm. 2", tags = listOf("starting", "enjoy", "new job")
        ),
        q(
            id = "egi5_u1_tr17", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia (perempuan) sedang bersembunyi di balik pohon.",
            hint = "Ejaan 'hide' → 'hiding' (hapus huruf 'e').",
            answer = "She is hiding behind a tree.",
            alts = listOf("She's hiding behind a tree", "She is hiding behind the tree", "She's hiding behind the tree"),
            explanation = "Subjek 'She' berpasangan dengan 'is'. Kata kerja 'hide' yang berakhiran '-e' tak berbunyi menghapus huruf 'e' sebelum ditambah '-ing' → 'hiding'.",
            page = "hlm. 3", tags = listOf("hiding", "behind", "tree")
        ),
        q(
            id = "egi5_u1_tr18", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia (laki-laki) sedang tidak memakai jaketnya hari ini.",
            hint = "Negatif Present continuous: He isn't wearing his jacket today.",
            answer = "He isn't wearing his jacket today.",
            alts = listOf("He is not wearing his jacket today", "He's not wearing his jacket today"),
            explanation = "Untuk kondisi sementara hari ini ('today'), gunakan negatif Present continuous: subjek 'He' + 'isn't' (atau 'is not') + 'wearing' (memakai pakaian).",
            page = "hlm. 2–3", tags = listOf("wearing", "jacket", "today")
        ),
        q(
            id = "egi5_u1_tr19", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Harga makanan sedang naik sangat cepat tahun ini.",
            hint = "Subjek jamak 'food prices' atau tunggal 'the price of food' + rise/increase.",
            answer = "Food prices are rising very fast this year.",
            alts = listOf("The price of food is rising very fast this year", "Food prices are increasing very fast this year", "The price of food is increasing very fast this year", "Food prices are going up very fast this year"),
            explanation = "Tren atau perubahan harga selama periode 'this year' dinyatakan dengan Present continuous ('are rising' untuk subjek jamak 'food prices', atau 'is rising' untuk tunggal 'the price of food').",
            page = "hlm. 2", tags = listOf("food prices", "rising", "this year")
        ),

        // === EN -> ID (15 soal: tr5–tr8 + tr20–tr30) ===
        q(
            id = "egi5_u1_tr5", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Please don't make so much noise. I'm trying to work.",
            hint = "Terjemahkan secara alami dalam bahasa Indonesia.",
            answer = "Tolong jangan terlalu berisik. Saya sedang mencoba bekerja.",
            alts = listOf("Tolong jangan berisik. Saya sedang mencoba bekerja", "Jangan terlalu berisik. Aku sedang mencoba bekerja", "Tolong jangan membuat terlalu banyak kebisingan. Saya sedang mencoba bekerja", "Jangan berisik, saya sedang mencoba bekerja"),
            explanation = "'I'm trying to work' menunjukkan aksi yang sedang berlangsung saat pembicara berbicara → 'Saya sedang mencoba bekerja'.",
            page = "hlm. 2", tags = listOf("noise", "trying", "work")
        ),
        q(
            id = "egi5_u1_tr6", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "The population of the world is increasing very fast.",
            hint = "Perhatikan makna 'population' dan 'increasing'.",
            answer = "Populasi dunia sedang meningkat sangat cepat.",
            alts = listOf("Jumlah penduduk dunia sedang meningkat sangat cepat", "Populasi dunia meningkat dengan sangat cepat", "Penduduk dunia sedang bertambah sangat cepat", "Populasi dunia bertambah sangat cepat"),
            explanation = "'Is increasing' menyatakan perubahan atau tren yang sedang berlangsung di masa sekarang → 'sedang meningkat'.",
            page = "hlm. 2", tags = listOf("population", "world", "increasing")
        ),
        q(
            id = "egi5_u1_tr7", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Is your English getting better?",
            hint = "'getting better' berarti menjadi lebih baik / membaik.",
            answer = "Apakah bahasa Inggrismu semakin membaik?",
            alts = listOf("Apakah bahasa Inggrismu menjadi lebih baik", "Apakah bahasa Inggris kamu membaik", "Apakah bahasa Inggris Anda semakin baik", "Apakah bahasa Inggris kamu semakin membaik"),
            explanation = "Pertanyaan 'Is ... getting better?' menanyakan perkembangan/perubahan yang sedang berlangsung.",
            page = "hlm. 2", tags = listOf("English", "getting better")
        ),
        q(
            id = "egi5_u1_tr8", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I'm reading a really good book at the moment.",
            hint = "'at the moment' = saat ini.",
            answer = "Saya sedang membaca buku yang sangat bagus saat ini.",
            alts = listOf("Aku sedang membaca buku yang sangat bagus saat ini", "Saya sedang membaca sebuah buku yang sangat bagus sekarang", "Saya sedang membaca buku yang bagus sekali saat ini"),
            explanation = "Frasa 'at the moment' menegaskan proses yang sedang berjalan di sekitar waktu sekarang.",
            page = "hlm. 2", tags = listOf("reading", "book", "at the moment")
        ),
        q(
            id = "egi5_u1_tr20", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "You're working hard today.",
            hint = "'working hard' = bekerja keras.",
            answer = "Kamu sedang bekerja keras hari ini.",
            alts = listOf("Kamu bekerja keras hari ini", "Anda sedang bekerja keras hari ini", "Anda bekerja keras hari ini"),
            explanation = "Present continuous dengan 'today' menggambarkan aktivitas yang sedang dilakukan dalam periode hari ini (belum selesai).",
            page = "hlm. 2", tags = listOf("working hard", "today")
        ),
        q(
            id = "egi5_u1_tr21", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "The company I work for isn't doing so well this year.",
            hint = "'isn't doing so well' = tidak berjalan begitu baik / kurang baik.",
            answer = "Perusahaan tempat saya bekerja tidak berjalan begitu baik tahun ini.",
            alts = listOf("Perusahaan tempat aku bekerja kurang baik tahun ini", "Perusahaan tempat saya bekerja sedang tidak berjalan baik tahun ini", "Perusahaan tempat saya bekerja tidak terlalu baik tahun ini"),
            explanation = "Frasa 'this year' menunjukkan periode sekitar waktu sekarang, sehingga 'isn't doing so well' menyatakan kondisi sementara perusahaan tahun ini.",
            page = "hlm. 2", tags = listOf("company", "not doing well", "this year")
        ),
        q(
            id = "egi5_u1_tr22", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Look! Somebody is waving at us across the street.",
            hint = "'waving' = melambaikan tangan, 'across the street' = di seberang jalan.",
            answer = "Lihat! Seseorang sedang melambaikan tangan kepada kita di seberang jalan.",
            alts = listOf("Lihat! Seseorang melambaikan tangan ke arah kita di seberang jalan", "Lihat, seseorang sedang melambai kepada kami di seberang jalan", "Lihat! Ada seseorang yang melambaikan tangan ke kita di seberang jalan"),
            explanation = "Perintah 'Look!' menandakan aksi yang sedang terjadi saat berbicara. Bentuk 'is waving' (dari 'wave') berarti 'sedang melambaikan tangan'.",
            page = "hlm. 3", tags = listOf("somebody", "waving", "across the street")
        ),
        q(
            id = "egi5_u1_tr23", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "What is she studying at university?",
            hint = "'studying' = sedang mempelajari / berkuliah jurusan.",
            answer = "Apa yang sedang dia pelajari di universitas?",
            alts = listOf("Dia sedang belajar apa di universitas", "Apa yang sedang dia pelajari di kampus", "Apa yang dipelajarinya di universitas", "Apa yang dia pelajari di universitas"),
            explanation = "Pola pertanyaan Present continuous 'What is she studying?' menanyakan bidang studi yang sedang ia tempuh di sekitar masa sekarang.",
            page = "hlm. 3", tags = listOf("studying", "university")
        ),
        q(
            id = "egi5_u1_tr24", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "They aren't speaking to one another right now.",
            hint = "'one another' = satu sama lain / saling.",
            answer = "Mereka sedang tidak berbicara satu sama lain sekarang.",
            alts = listOf("Mereka tidak sedang berbicara satu sama lain saat ini", "Mereka tidak saling berbicara sekarang", "Mereka sedang tidak saling berbicara saat ini"),
            explanation = "Bentuk negatif 'aren't speaking' menyatakan situasi sementara akibat suatu masalah di masa sekarang ('right now').",
            page = "hlm. 3", tags = listOf("speaking", "one another", "right now")
        ),
        q(
            id = "egi5_u1_tr25", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "He is tying his shoelace before the race.",
            hint = "'tying' berasal dari 'tie' (mengikat).",
            answer = "Dia sedang mengikat tali sepatunya sebelum lomba.",
            alts = listOf("Dia sedang mengikat tali sepatunya sebelum perlombaan", "Ia sedang mengikat tali sepatu sebelum lomba", "Dia mengikat tali sepatunya sebelum balapan"),
            explanation = "Kata kerja 'tie' berubah ejaannya menjadi 'tying' (akhiran '-ie' → '-ying') dalam Present continuous yang berarti 'sedang mengikat'.",
            page = "hlm. 3", tags = listOf("tying", "shoelace", "race")
        ),
        q(
            id = "egi5_u1_tr26", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Are you enjoying your new course?",
            hint = "'course' = kursus, 'enjoying' = menikmati.",
            answer = "Apakah kamu menikmati kursus barumu?",
            alts = listOf("Apakah kamu sedang menikmati kursus barumu", "Apakah Anda menikmati kursus baru Anda", "Apa kamu menikmati kursus barumu"),
            explanation = "Pertanyaan 'Are you enjoying ...?' memakai Present continuous karena menanyakan pengalaman yang masih berlangsung selama kursus berjalan.",
            page = "hlm. 3", tags = listOf("enjoying", "new course")
        ),
        q(
            id = "egi5_u1_tr27", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Emma is having a great time on holiday in Bali.",
            hint = "'having a great time' = bersenang-senang / menikmati waktu.",
            answer = "Emma sedang bersenang-senang saat berlibur di Bali.",
            alts = listOf("Emma sedang menikmati liburan yang menyenangkan di Bali", "Emma bersenang-senang selama liburan di Bali", "Emma sedang sangat menikmati waktunya berlibur di Bali"),
            explanation = "Frasa 'have a great time' menyatakan pengalaman/kegiatan yang sedang dijalani, sehingga tepat dipakai dalam Present continuous ('is having').",
            page = "hlm. 3", tags = listOf("having a great time", "holiday")
        ),
        q(
            id = "egi5_u1_tr28", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "What are you doing these days?",
            hint = "'these days' = akhir-akhir ini.",
            answer = "Apa yang sedang kamu lakukan akhir-akhir ini?",
            alts = listOf("Apa kegiatanmu akhir-akhir ini", "Apa yang Anda lakukan akhir-akhir ini", "Kamu sedang sibuk apa akhir-akhir ini"),
            explanation = "Ungkapan waktu 'these days' (akhir-akhir ini) sering dipadukan dengan Present continuous untuk menanyakan kesibukan periode sekarang.",
            page = "hlm. 3", tags = listOf("doing", "these days")
        ),
        q(
            id = "egi5_u1_tr29", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "The cost of living is rising every month.",
            hint = "'cost of living' = biaya hidup, 'rising' = meningkat / naik.",
            answer = "Biaya hidup sedang naik setiap bulan.",
            alts = listOf("Biaya hidup meningkat setiap bulan", "Biaya hidup terus naik setiap bulan", "Biaya hidup naik setiap bulan"),
            explanation = "Unit 1 bagian C (hlm. 2) menyatakan bahwa perubahan yang sedang berlangsung seperti kenaikan biaya hidup ('is rising') menggunakan Present continuous.",
            page = "hlm. 2", tags = listOf("cost of living", "rising")
        ),
        q(
            id = "egi5_u1_tr30", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Be careful! Those pedestrians are crossing the road.",
            hint = "'pedestrians' = pejalan kaki, 'crossing' = menyeberang.",
            answer = "Hati-hati! Para pejalan kaki itu sedang menyeberangi jalan.",
            alts = listOf("Hati-hati! Pejalan kaki itu sedang menyeberang jalan", "Berhati-hatilah! Orang-orang itu sedang menyeberangi jalan", "Hati-hati! Para pejalan kaki itu sedang menyeberang jalan"),
            explanation = "Seruan 'Be careful!' menegaskan aksi sedang terjadi tepat sekarang. Subjek jamak 'those pedestrians' berpasangan dengan 'are crossing' ('sedang menyeberangi').",
            page = "hlm. 3", tags = listOf("careful", "pedestrians", "crossing")
        )
    )
}
