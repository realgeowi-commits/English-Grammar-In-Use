package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal terjemahan Indonesia ↔ Inggris Unit 3 — English Grammar in Use (Fifth Edition), hlm. 6–7.
 * Topik: Present continuous and present simple 1 (I am doing and I do).
 * Total: 30 soal (15 ID → EN + 15 EN → ID).
 */
internal object Egi5Unit3TranslationQuestions {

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
        unitNumber = 3,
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
            id = "egi5_u3_tr1", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya biasanya bekerja sampai jam 5, tetapi hari ini saya bekerja lembur.",
            hint = "Bagian 1 = kebiasaan (Present simple), Bagian 2 = sementara hari ini (Present continuous).",
            answer = "I usually work until 5, but today I'm working overtime.",
            alts = listOf("I usually work until five, but today I am working overtime", "I usually work until 5, but today I am working overtime", "I usually work until 5 o'clock, but today I'm working late", "I usually work until 5, but I'm working overtime today"),
            explanation = "Gunakan Present simple ('usually work') untuk rutinitas permanen dan Present continuous ('I'm working') untuk situasi sementara hari ini.",
            page = "hlm. 6", tags = listOf("usually", "today", "working")
        ),
        q(
            id = "egi5_u3_tr2", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Apakah dia (laki-laki) selalu datang terlambat?",
            hint = "Kebiasaan → Present simple: Does he always arrive late?",
            answer = "Does he always come late?",
            alts = listOf("Does he always arrive late", "Is he always coming late"),
            explanation = "Untuk menanyakan kebiasaan umum dengan 'always', gunakan Present simple ('Does he always come late?').",
            page = "hlm. 6", tags = listOf("always", "late")
        ),
        q(
            id = "egi5_u3_tr3", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Jangan pergi dulu. Di luar sedang hujan.",
            hint = "Sedang terjadi saat berbicara → It is raining outside.",
            answer = "Don't go yet. It's raining outside.",
            alts = listOf("Don't go yet. It is raining outside", "Do not go yet. It is raining outside", "Don't leave yet. It is raining outside", "Don't leave yet. It's raining outside"),
            explanation = "Gunakan Present continuous ('It's raining') karena hujan terjadi tepat saat kalimat diucapkan.",
            page = "hlm. 6", tags = listOf("raining", "outside")
        ),
        q(
            id = "egi5_u3_tr4", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya tinggal bersama orang tua saya sampai saya menemukan apartemen.",
            hint = "Situasi sementara → I am living with my parents until I find a flat.",
            answer = "I'm living with my parents until I find a flat.",
            alts = listOf("I am living with my parents until I find an apartment", "I'm living with my parents until I find an apartment", "I am living with my parents until I find a flat"),
            explanation = "Karena sifatnya sementara (sampai menemukan apartemen), gunakan Present continuous ('I'm living').",
            page = "hlm. 6", tags = listOf("living", "parents", "apartment")
        ),
        q(
            id = "egi5_u3_tr9", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Orang tua saya tinggal di Jakarta sepanjang hidup mereka.",
            hint = "Situasi permanen → Present simple: My parents live in Jakarta ...",
            answer = "My parents live in Jakarta all their lives.",
            alts = listOf("My parents have lived in Jakarta all their lives", "My parents live in Jakarta for all their lives"),
            explanation = "Menurut Unit 3 bagian B (hlm. 6), situasi permanen atau jangka panjang memakai Present simple ('live'), bukan continuous ('are living').",
            page = "hlm. 6", tags = listOf("parents", "live", "all their lives")
        ),
        q(
            id = "egi5_u3_tr10", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dengarkan orang-orang itu. Bahasa apa yang sedang mereka bicarakan?",
            hint = "Aksi sedang berlangsung sekarang → What language are they speaking?",
            answer = "Listen to those people. What language are they speaking?",
            alts = listOf("Listen to them. What language are they speaking"),
            explanation = "Perintah 'Listen!' menunjukkan kejadian berlangsung tepat saat berbicara, sehingga kita memakai Present continuous ('are they speaking'), bukan 'do they speak'.",
            page = "hlm. 6", tags = listOf("listen", "language", "speaking")
        ),
        q(
            id = "egi5_u3_tr11", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Permisi, apakah kamu bisa berbahasa Inggris?",
            hint = "Menanyakan kemampuan umum → Present simple: Do you speak English?",
            answer = "Excuse me, do you speak English?",
            alts = listOf("Excuse me, do you speak English"),
            explanation = "Berbeda dengan 'are you speaking' (sedang berbicara detik ini), kemampuan bahasa umum selalu ditanyakan dengan Present simple: 'Do you speak English?'.",
            page = "hlm. 6", tags = listOf("excuse me", "speak", "English")
        ),
        q(
            id = "egi5_u3_tr12", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia (laki-laki) selalu saja mengeluh!",
            hint = "Keluhan karena terlalu sering → He's always complaining!",
            answer = "He's always complaining!",
            alts = listOf("He is always complaining"),
            explanation = "Unit 3 bagian C (hlm. 6): pola 'am/is/are + always + V-ing' ('He's always complaining') dipakai untuk menyatakan sesuatu terjadi terlalu sering dan biasanya bernada mengeluh/kesal.",
            page = "hlm. 6", tags = listOf("always", "complaining")
        ),
        q(
            id = "egi5_u3_tr13", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya selalu pergi bekerja naik mobil.",
            hint = "Kebiasaan rutin netral → Present simple: I always go to work by car.",
            answer = "I always go to work by car.",
            alts = listOf("I always drive to work"),
            explanation = "Berbeda dengan pola keluhan ('I'm always doing'), pola 'I always do' dipakai untuk kebiasaan rutin yang selalu dilakukan setiap saat secara netral.",
            page = "hlm. 6", tags = listOf("always", "work", "by car")
        ),
        q(
            id = "egi5_u3_tr14", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya harus pergi sekarang. Hari sudah semakin larut.",
            hint = "'Semakin larut' (perubahan saat ini) → It's getting late.",
            answer = "I must go now. It's getting late.",
            alts = listOf("I must go now. It is getting late", "I have to go now. It's getting late", "I have to go now. It is getting late"),
            explanation = "Perubahan situasi yang sedang berlangsung saat ini ('It's getting late') menggunakan Present continuous, bukan 'It gets late'.",
            page = "hlm. 7", tags = listOf("must go", "getting late")
        ),
        q(
            id = "egi5_u3_tr15", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Cepatlah! Busnya sedang datang.",
            hint = "Kejadian mendesak sekarang → The bus is coming.",
            answer = "Hurry up! The bus is coming.",
            alts = listOf("Be quick! The bus is coming", "Hurry up, the bus is coming"),
            explanation = "Seruan 'Hurry up!' menandakan aksi yang sedang berlangsung saat berbicara, sehingga gunakan Present continuous: 'The bus is coming.'.",
            page = "hlm. 6–7", tags = listOf("hurry up", "bus", "coming")
        ),
        q(
            id = "egi5_u3_tr16", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya kehilangan kunci lagi. Saya selalu saja menghilangkannya!",
            hint = "Gunakan Present continuous dengan 'always' untuk keluhan: I'm always losing them.",
            answer = "I lost my keys again. I'm always losing them!",
            alts = listOf("I've lost my keys again. I'm always losing them", "I have lost my keys again. I am always losing them", "I lost my key again. I'm always losing it"),
            explanation = "Pola 'I'm always losing them' menekankan kejengkelan karena kehilangan kunci terlalu sering (Unit 3 bagian C, hlm. 6).",
            page = "hlm. 6", tags = listOf("lost", "keys", "always losing")
        ),
        q(
            id = "egi5_u3_tr17", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Sungai itu mengalir sangat cepat hari ini.",
            hint = "Kondisi sementara hari ini → Present continuous: is flowing.",
            answer = "The river is flowing very fast today.",
            alts = listOf("That river is flowing very fast today", "The river is flowing very quickly today"),
            explanation = "Karena ada keterangan 'today' yang menandai kondisi sementara (bukan fakta umum aliran sungai), gunakan Present continuous: 'is flowing' (hlm. 7).",
            page = "hlm. 7", tags = listOf("river", "flowing", "today")
        ),
        q(
            id = "egi5_u3_tr18", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia (perempuan) berbicara empat bahasa dengan sangat baik.",
            hint = "Kemampuan permanen → Present simple: She speaks four languages very well.",
            answer = "She speaks four languages very well.",
            alts = listOf("She speaks four languages really well"),
            explanation = "Kemampuan menguasai bahasa bersifat permanen, sehingga wajib memakai Present simple dengan akhiran '-s' untuk 'she' → 'speaks'.",
            page = "hlm. 6", tags = listOf("speaks", "languages", "very well")
        ),
        q(
            id = "egi5_u3_tr19", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya biasanya tidak pergi ke bioskop, tetapi malam ini saya pergi bersama teman-teman.",
            hint = "Kebiasaan (don't usually go) vs rencana khusus malam ini (am going).",
            answer = "I don't usually go to the cinema, but I'm going with friends this evening.",
            alts = listOf("I do not usually go to the cinema, but I am going with friends this evening", "I don't usually go to the movies, but I'm going with friends tonight", "I don't usually go to the cinema, but this evening I'm going with friends", "I don't usually go to the cinema, but I'm going tonight with friends"),
            explanation = "Unit 3 membedakan kebiasaan ('don't usually go' — Present simple) dari pengecualian/situasi sementara malam ini ('I'm going' — Present continuous).",
            page = "hlm. 6", tags = listOf("usually", "cinema", "this evening")
        ),

        // === EN -> ID (15 soal: tr5–tr8 + tr20–tr30) ===
        q(
            id = "egi5_u3_tr5", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Let's go out. It isn't raining now.",
            hint = "Bedakan antara fakta umum dan kejadian sekarang.",
            answer = "Ayo keluar. Sekarang tidak sedang hujan.",
            alts = listOf("Ayo kita keluar. Sekarang sudah tidak hujan", "Mari keluar. Sekarang tidak hujan", "Ayo keluar, sekarang tidak hujan"),
            explanation = "'It isn't raining now' menyatakan kondisi cuaca tepat saat ini.",
            page = "hlm. 6", tags = listOf("go out", "raining", "now")
        ),
        q(
            id = "egi5_u3_tr6", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "He always loses his keys!",
            hint = "'always + V-s' di sini atau keluhan kebiasaan.",
            answer = "Dia selalu menghilangkan kuncinya.",
            alts = listOf("Dia selalu kehilangan kuncinya", "Ia selalu kehilangan kuncinya"),
            explanation = "Present simple dengan 'always' menyatakan kebiasaan yang berulang setiap kali.",
            page = "hlm. 6", tags = listOf("always", "keys")
        ),
        q(
            id = "egi5_u3_tr7", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Rachel is in London at the moment. She's staying at the Park Hotel.",
            hint = "'staying' = menginap (sementara).",
            answer = "Rachel sedang di London saat ini. Dia sedang menginap di Hotel Park.",
            alts = listOf("Rachel berada di London saat ini. Dia menginap di Park Hotel", "Rachel ada di London sekarang. Dia menginap di Hotel Park", "Rachel berada di London saat ini. Dia sedang menginap di Park Hotel"),
            explanation = "'She's staying' memakai Present continuous karena menginap di hotel bersifat sementara.",
            page = "hlm. 6", tags = listOf("at the moment", "staying")
        ),
        q(
            id = "egi5_u3_tr8", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "The water is boiling. Be careful!",
            hint = "'boiling' = mendidih (sedang terjadi).",
            answer = "Airnya sedang mendidih. Hati-hati!",
            alts = listOf("Air sedang mendidih. Berhati-hatilah", "Airnya mendidih. Hati-hati"),
            explanation = "'The water is boiling' merujuk pada air tertentu yang sedang mendidih saat ini (bukan fakta umum).",
            page = "hlm. 6", tags = listOf("boiling", "careful")
        ),
        q(
            id = "egi5_u3_tr20", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "You're working hard today. — Yes, I have a lot to do.",
            hint = "'have a lot to do' = punya banyak pekerjaan/tugas.",
            answer = "Kamu sedang bekerja keras hari ini. — Ya, saya punya banyak pekerjaan.",
            alts = listOf("Kamu bekerja keras hari ini. Ya, saya punya banyak hal yang harus dilakukan", "Anda bekerja keras hari ini. Ya, saya punya banyak pekerjaan", "Kamu bekerja keras hari ini. Ya, aku punya banyak tugas"),
            explanation = "'You're working hard today' memakai Present continuous karena merujuk pada situasi sementara hari ini.",
            page = "hlm. 6", tags = listOf("working hard", "today")
        ),
        q(
            id = "egi5_u3_tr21", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "John isn't lazy. He works hard most of the time.",
            hint = "'most of the time' = hampir setiap saat / sebagian besar waktu.",
            answer = "John tidak malas. Dia bekerja keras hampir sepanjang waktu.",
            alts = listOf("John tidak malas. Dia hampir selalu bekerja keras", "John tidak malas. Ia bekerja keras sebagian besar waktu", "John bukan pemalas. Dia bekerja keras hampir setiap saat"),
            explanation = "Bandingkan dengan 'You're working hard today': 'He works hard' memakai Present simple karena menyatakan kebiasaan umum John.",
            page = "hlm. 6", tags = listOf("lazy", "works hard", "most of the time")
        ),
        q(
            id = "egi5_u3_tr22", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "She always stays at the Park Hotel when she's in New York.",
            hint = "Kebiasaan berulang setiap kali berada di New York.",
            answer = "Dia selalu menginap di Hotel Park ketika berada di New York.",
            alts = listOf("Dia selalu menginap di Park Hotel saat dia di New York", "Ia selalu menginap di Park Hotel ketika berada di New York", "Dia selalu tinggal di Hotel Park ketika ia di New York"),
            explanation = "Karena menjelaskan kebiasaan berulang setiap kali berkunjung, kalimat ini memakai Present simple ('stays'), berbeda dari 'is staying' untuk saat ini saja.",
            page = "hlm. 7", tags = listOf("always", "stays", "when")
        ),
        q(
            id = "egi5_u3_tr23", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "The River Nile flows into the Mediterranean.",
            hint = "'flows into' = mengalir ke / bermuara ke.",
            answer = "Sungai Nil mengalir ke Laut Mediterania.",
            alts = listOf("Sungai Nil bermuara ke Laut Mediterania", "Sungai Nil mengalir menuju Laut Mediterania"),
            explanation = "Fakta geografis yang permanen selalu menggunakan Present simple ('flows').",
            page = "hlm. 7", tags = listOf("River Nile", "flows", "Mediterranean")
        ),
        q(
            id = "egi5_u3_tr24", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "She's always forgetting her password!",
            hint = "Pola keluhan karena terlalu sering terjadi.",
            answer = "Dia selalu saja melupakan kata sandinya!",
            alts = listOf("Dia sering sekali lupa kata sandinya", "Dia selalu lupa password-nya", "Ia selalu saja lupa kata sandinya"),
            explanation = "Bentuk 'be + always + V-ing' ('She's always forgetting') menyatakan kejadian yang terlalu sering dan bernada kesal/mengeluh.",
            page = "hlm. 6", tags = listOf("always", "forgetting", "password")
        ),
        q(
            id = "egi5_u3_tr25", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Ben is trying to find a job, but he hasn't had any luck yet.",
            hint = "'hasn't had any luck yet' = belum beruntung.",
            answer = "Ben sedang berusaha mencari pekerjaan, tetapi dia belum beruntung.",
            alts = listOf("Ben sedang mencoba mencari kerja, tapi dia belum beruntung", "Ben sedang mencari pekerjaan, tetapi ia belum beruntung", "Ben sedang berusaha mencari kerja namun belum beruntung"),
            explanation = "'Is trying' memakai Present continuous karena usaha mencari kerja tersebut masih berlangsung di sekitar waktu sekarang.",
            page = "hlm. 7", tags = listOf("trying", "find a job", "luck")
        ),
        q(
            id = "egi5_u3_tr26", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Martina phones her mother every day.",
            hint = "'every day' menandakan kebiasaan rutin.",
            answer = "Martina menelepon ibunya setiap hari.",
            alts = listOf("Martina menelpon ibunya setiap hari", "Martina menelepon mamanya setiap hari"),
            explanation = "Rutinitas harian ('every day') dinyatakan dengan Present simple ('phones'), bukan 'is phoning'.",
            page = "hlm. 7", tags = listOf("phones", "mother", "every day")
        ),
        q(
            id = "egi5_u3_tr27", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Paul is never late. He always starts work on time.",
            hint = "'on time' = tepat waktu.",
            answer = "Paul tidak pernah terlambat. Dia selalu mulai bekerja tepat waktu.",
            alts = listOf("Paul tidak pernah telat. Dia selalu memulai pekerjaan tepat waktu", "Paul tidak pernah terlambat. Ia selalu memulai kerja tepat waktu"),
            explanation = "Kata 'always' bersama Present simple ('always starts') menggambarkan kebiasaan teratur Paul yang positif.",
            page = "hlm. 7", tags = listOf("never late", "starts work", "on time")
        ),
        q(
            id = "egi5_u3_tr28", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Stop ignoring me! You're always looking at your phone.",
            hint = "'ignoring' = mengabaikan.",
            answer = "Berhenti mengabaikanku! Kamu selalu saja melihat ponselmu.",
            alts = listOf("Berhenti mengabaikan saya! Kamu selalu saja menatap HP-mu", "Jangan abaikan aku! Kamu selalu melihat ponselmu", "Berhenti mengabaikanku! Kamu terus-menerus melihat HP-mu"),
            explanation = "Kalimat ini menggunakan 'you're always looking' untuk mengungkapkan kejengkelan karena lawan bicara terlalu sering menatap ponsel.",
            page = "hlm. 6", tags = listOf("ignoring", "always looking", "phone")
        ),
        q(
            id = "egi5_u3_tr29", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "What's that noise? Why is the baby crying?",
            hint = "'noise' = suara berisik / bunyi.",
            answer = "Suara apa itu? Mengapa bayinya menangis?",
            alts = listOf("Bunyi apa itu? Kenapa bayi itu menangis", "Suara apa itu? Mengapa bayi itu sedang menangis", "Apa suara itu? Kenapa bayinya menangis"),
            explanation = "Kejadian yang terdengar langsung saat berbicara memakai Present continuous ('is the baby crying').",
            page = "hlm. 6–7", tags = listOf("noise", "baby", "crying")
        ),
        q(
            id = "egi5_u3_tr30", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "The river flows very fast, but today it is flowing much faster than usual.",
            hint = "Bandingkan fakta umum ('flows') dengan kondisi sementara hari ini ('is flowing').",
            answer = "Sungai itu mengalir sangat cepat, tetapi hari ini alirannya jauh lebih cepat dari biasanya.",
            alts = listOf("Sungai itu mengalir sangat cepat, tapi hari ini mengalir jauh lebih cepat dari biasanya", "Sungai itu biasanya mengalir sangat cepat, tetapi hari ini jauh lebih cepat dari biasanya"),
            explanation = "Kalimat ini menunjukkan kontras inti Unit 3: 'flows' (Present simple untuk fakta umum) vs 'is flowing' (Present continuous untuk kondisi sementara hari ini).",
            page = "hlm. 7", tags = listOf("flows", "is flowing", "usual")
        )
    )
}
