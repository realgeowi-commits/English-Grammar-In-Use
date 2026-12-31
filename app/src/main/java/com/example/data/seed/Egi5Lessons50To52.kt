package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons50To52 {

    val unit50 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 50,
        title = "Questions 2 (do you know where ... ? / he asked me where ...)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 100–101 & kunci hlm. 346",
        summaryId = "Memahami cara menyusun pertanyaan tidak langsung (embedded questions) setelah ungkapan seperti 'Do you know ...?', 'Can you tell me ...?', 'I wonder ...', serta cara melaporkan pertanyaan dalam reported speech dengan urutan kata normal (subject + verb), menghapus 'do/does/did', dan menggunakan 'if/whether' untuk yes/no questions.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Pertanyaan Tidak Langsung (Embedded Questions)",
                explanationId = "Ketika sebuah pertanyaan menjadi bagian dari kalimat yang lebih panjang (setelah 'Do you know ...?', 'I don't know ...', 'Can you tell me ...?', 'Could you tell me ...?', 'I wonder ...', 'I can't remember ...'), urutan kata kembali normal seperti kalimat berita: Subject + Verb, dan hilangkan 'do/does/did'.",
                formulas = listOf(
                    "Pertanyaan langsung  →  Where has Tom gone?",
                    "Embedded question  →  Do you know where Tom has gone?   (✗ where has Tom gone)",
                    "Hilangkan do/does/did  →  What time does the film start?  →  Do you know what time the film starts?",
                    "Yes/No question  →  ... + if / whether + Subject + Verb   (✗ tanpa kata tanya)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Where has Tom gone? → Do you know where Tom has gone?",
                        indonesian = "Apakah kamu tahu ke mana Tom pergi?"
                    ),
                    LessonExample(
                        english = "What time does the film start? → Do you know what time the film starts?",
                        indonesian = "Apakah kamu tahu jam berapa filmnya dimulai?"
                    ),
                    LessonExample(
                        english = "Why did she leave early? → I wonder why she left early.",
                        indonesian = "Saya penasaran mengapa dia pulang lebih awal."
                    ),
                    LessonExample(
                        english = "Did anybody see you? → I don't know if/whether anybody saw me.",
                        indonesian = "Saya tidak tahu apakah ada seseorang yang melihat saya."
                    ),
                    LessonExample(
                        english = "I want to know what this word means.",
                        indonesian = "Saya ingin tahu apa arti kata ini."
                    ),
                    LessonExample(
                        english = "I can't remember where I parked the car.",
                        indonesian = "Saya tidak ingat di mana saya memarkir mobil."
                    ),
                    LessonExample(
                        english = "Could you tell me where the station is?",
                        indonesian = "Bisakah Anda memberi tahu saya di mana stasiun berada?"
                    ),
                    LessonExample(
                        english = "I don't know whether anyone was injured in the accident.",
                        indonesian = "Saya tidak tahu apakah ada orang yang terluka dalam kecelakaan itu."
                    )
                ),
                noteId = "Hati-hati pada present dan past simple: saat 'does' atau 'did' dihilangkan, sesuaikan kata kerja utamanya ('starts', 'means', 'left', 'parked', 'saw')."
            ),
            LessonSection(
                code = "B",
                heading = "Pertanyaan dalam Reported Speech",
                explanationId = "Dalam reported speech, urutan kata pertanyaan juga kembali normal (Subject + Verb) tanpa 'do/does/did', dan bentuk kata kerjanya mundur ke past. Jika tidak ada kata tanya (what/where/how long), gunakan 'if' atau 'whether'.",
                formulas = listOf(
                    "Wh-question  →  asked / wanted to know + Wh-word + Subject + Verb (past)",
                    "Yes/No question  →  asked + if / whether + Subject + Verb (past)",
                    "Contoh  →  'Have you been ...?'  →  asked me if/whether I'd been ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "'Where are you going?' → The police officer asked us where we were going.",
                        indonesian = "Petugas polisi bertanya kepada kami ke mana kami akan pergi."
                    ),
                    LessonExample(
                        english = "'What time do the shops close?' → Clare wanted to know what time the shops closed.",
                        indonesian = "Clare ingin tahu jam berapa toko-toko tutup."
                    ),
                    LessonExample(
                        english = "'Have you been to London before?' → They asked me if/whether I'd been to London before.",
                        indonesian = "Mereka bertanya kepada saya apakah saya pernah ke London sebelumnya."
                    ),
                    LessonExample(
                        english = "She asked me how long I'd been in London.",
                        indonesian = "Dia bertanya kepada saya sudah berapa lama saya berada di London."
                    ),
                    LessonExample(
                        english = "She asked me if/whether I liked London.",
                        indonesian = "Dia bertanya kepada saya apakah saya menyukai London."
                    )
                ),
                noteId = "Jangan pernah memakai urutan tanya di dalam reported question: katakan 'where we were going' (BUKAN 'where were we going')."
            )
        ),
        keyTakeaways = listOf(
            "Setelah 'Do you know ...?', 'I wonder ...', 'Could you tell me ...?', gunakan urutan normal Subject + Verb.",
            "Hapus 'do/does/did' lalu ubah kata kerjanya sesuai subjek dan waktu ('does start' → 'starts', 'did leave' → 'left').",
            "Gunakan 'if' atau 'whether' ketika tidak ada kata tanya (what/where/why/how).",
            "Dalam reported questions, gunakan urutan Subject + Verb dan mundurkan tense ke past ('asked us where we were going')."
        )
    )

    val unit51 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 51,
        title = "Auxiliary verbs (have/do/can etc.) | I think so / I hope so etc.",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 102–103 & kunci hlm. 346–347",
        summaryId = "Menggunakan kata kerja bantu (auxiliary verbs: have/do/can/was/will/etc.) untuk menghindari pengulangan kata, menyatakan ketertarikan atau rasa terkejut ('Have you?', 'Isn't she?'), menyetujui pernyataan dengan 'so' dan 'neither/nor', serta menggunakan 'I think so / I hope so / I'm afraid not'.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Kata Kerja Bantu untuk Menghindari Pengulangan",
                explanationId = "Kita menggunakan auxiliary verbs (am/is/was/have/has/do/does/did/can/will/etc.) agar tidak perlu mengulang seluruh kalimat kerja yang sudah disebutkan sebelumnya, termasuk untuk menjawab singkat atau menyangkal pernyataan.",
                formulas = listOf(
                    "Jawaban singkat  →  Yes, + S + auxiliary  /  No, + S + auxiliary + n't",
                    "Kontras  →  Gary wasn't working, but Laura was.",
                    "Menyangkal  →  'You didn't lock the door.'  'Yes, I did.'"
                ),
                examples = listOf(
                    LessonExample(
                        english = "'Have you locked the door?' 'Yes, I have.'",
                        indonesian = "'Sudahkah kamu mengunci pintu?' 'Ya, sudah.'"
                    ),
                    LessonExample(
                        english = "Gary wasn't working, but Laura was.",
                        indonesian = "Gary tidak sedang bekerja, tetapi Laura sedang bekerja."
                    ),
                    LessonExample(
                        english = "'Do you like onions?' 'Yes, I do.'",
                        indonesian = "'Apakah kamu suka bawang?' 'Ya, suka.'"
                    ),
                    LessonExample(
                        english = "'Does Simon live in London?' 'He did, but he doesn't any more.'",
                        indonesian = "'Apakah Simon tinggal di London?' 'Dulu ya, tetapi sekarang tidak lagi.'"
                    ),
                    LessonExample(
                        english = "'You're sitting in my place.' 'No, I'm not.'",
                        indonesian = "'Kamu duduk di tempat saya.' 'Tidak, bukan.'"
                    ),
                    LessonExample(
                        english = "'You didn't lock the door.' 'Yes, I did.'",
                        indonesian = "'Kamu tidak mengunci pintunya.' 'Tidak, saya menguncinya.'"
                    )
                ),
                noteId = "Jika kalimat sebelumnya tidak memakai auxiliary (present/past simple positif), gunakan 'do/does/did' sebagai pengganti kata kerjanya."
            ),
            LessonSection(
                code = "B",
                heading = "Have you? / Isn't she? / Did it? (Ketertarikan atau Terkejut)",
                explanationId = "Untuk menunjukkan bahwa kita tertarik, mendengarkan, atau merasa terkejut terhadap ucapan seseorang, kita menanggapi dengan 'auxiliary + subject'. Jika pernyataannya positif, tanggapan positif; jika negatif, tanggapan negatif.",
                formulas = listOf(
                    "Pernyataan positif  →  Have you?  /  Did it?  /  Are they?  (OH, benarkah?)",
                    "Pernyataan negatif  →  Isn't she?  /  Didn't you?  /  Haven't they?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "'I've just seen Steven.' 'Oh, have you?'",
                        indonesian = "'Saya baru saja melihat Steven.' 'Oh, benarkah?'"
                    ),
                    LessonExample(
                        english = "'Lisa isn't very well today.' 'Isn't she?'",
                        indonesian = "'Lisa kurang sehat hari ini.' 'Oh ya? (tidak sehat?)'"
                    ),
                    LessonExample(
                        english = "'It rained every day.' 'Did it?'",
                        indonesian = "'Hujan turun setiap hari.' 'Benarkah?'"
                    )
                ),
                noteId = "Berbeda dengan question tag (Unit 52), tanggapan terkejut/tertarik mengikuti polaritas kalimat aslinya: positif → positif, negatif → negatif."
            ),
            LessonSection(
                code = "C",
                heading = "so dan neither / nor (Urutan Verb + Subject)",
                explanationId = "Gunakan 'so + auxiliary + subject' untuk menyetujui atau menyamakan kalimat positif, dan 'neither/nor + auxiliary + subject' untuk kalimat negatif.",
                formulas = listOf(
                    "Kalimat positif  →  so + auxiliary + Subject     ('So am I.' / 'so did Paul')",
                    "Kalimat negatif  →  neither / nor + auxiliary + Subject     ('Neither can I.')"
                ),
                examples = listOf(
                    LessonExample(
                        english = "'I'm tired.' 'So am I.'",
                        indonesian = "'Saya lelah.' 'Saya juga.'"
                    ),
                    LessonExample(
                        english = "I passed the exam and so did Paul.",
                        indonesian = "Saya lulus ujian dan Paul juga."
                    ),
                    LessonExample(
                        english = "'I never read newspapers.' 'Neither do I.' (or 'Nor do I.')",
                        indonesian = "'Saya tidak pernah membaca koran.' 'Saya juga tidak.'"
                    ),
                    LessonExample(
                        english = "'I couldn't sleep last night.' 'Neither could I.'",
                        indonesian = "'Saya tidak bisa tidur tadi malam.' 'Saya juga tidak.'"
                    )
                ),
                noteId = "Perhatikan urutan kata setelah 'so/neither/nor': selalu kata kerja bantu dulu baru subjek ('So am I', BUKAN 'So I am')."
            ),
            LessonSection(
                code = "D",
                heading = "I think so / I hope so / I'm afraid so",
                explanationId = "Setelah kata kerja seperti 'think', 'hope', 'expect', 'suppose', 'guess', dan 'I'm afraid', kita bisa memakai 'so' agar tidak mengulang klausa sebelumnya.",
                formulas = listOf(
                    "Positif  →  I think so.  /  I hope so.  /  I suppose so.  /  I'm afraid so.",
                    "Negatif dengan 'think'  →  I don't think so.",
                    "Negatif dengan 'hope' / 'afraid'  →  I hope not.  /  I'm afraid not."
                ),
                examples = listOf(
                    LessonExample(
                        english = "'Is she ready?' 'I think so.' / 'I don't think so.'",
                        indonesian = "'Apakah dia sudah siap?' 'Saya rasa begitu.' / 'Saya rasa tidak.'"
                    ),
                    LessonExample(
                        english = "'Will it rain tonight?' 'I hope not.'",
                        indonesian = "'Apakah malam ini akan hujan?' 'Saya harap tidak.'"
                    ),
                    LessonExample(
                        english = "'Did you pass the test?' 'I'm afraid not.'",
                        indonesian = "'Apakah kamu lulus tes?' 'Sayangnya tidak.'"
                    ),
                    LessonExample(
                        english = "'Are they coming?' 'I hope so.'",
                        indonesian = "'Apakah mereka akan datang?' 'Saya harap begitu.'"
                    )
                ),
                noteId = "Jangan katakan 'I don't hope so' atau 'I am not afraid so'. Gunakan 'I hope not' dan 'I'm afraid not'."
            )
        ),
        keyTakeaways = listOf(
            "Gunakan auxiliary verbs (have, do, did, was, can, dll.) untuk menghindari pengulangan kata kerja.",
            "Tunjukkan rasa tertarik/terkejut dengan 'Have you?', 'Did it?', 'Isn't she?' (mengikuti positif/negatif kalimat asal).",
            "Gunakan 'so + aux + S' untuk menyamakan kalimat positif, dan 'neither/nor + aux + S' untuk kalimat negatif.",
            "Gunakan 'I think so / I don't think so', 'I hope so / I hope not', dan 'I'm afraid so / I'm afraid not'."
        )
    )

    val unit52 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 52,
        title = "Question tags (do you? isn't it? etc.)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 104–105 & kunci hlm. 347",
        summaryId = "Memahami cara membuat question tags (pertanyaan pendek di akhir kalimat seperti 'isn't it?', 'do you?', 'didn't they?'), perbedaan makna berdasarkan intonasi naik vs turun, serta aturan khusus untuk 'Let's', kalimat perintah ('will you?'), 'I'm ... aren't I?', dan subjek tak tentu.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Pola Dasar Question Tags (Positif ↔ Negatif)",
                explanationId = "Question tag adalah pertanyaan pendek di akhir kalimat berita. Aturan utamanya berkebalikan: kalimat positif memakai tag negatif, sedangkan kalimat negatif memakai tag positif.",
                formulas = listOf(
                    "Kalimat positif  →  +  tag negatif   (It's a nice day, isn't it?)",
                    "Kalimat negatif  →  +  tag positif   (You haven't got a car, have you?)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It's a nice day, isn't it?",
                        indonesian = "Hari ini cuacanya bagus, bukan?"
                    ),
                    LessonExample(
                        english = "You're coming to the party, aren't you?",
                        indonesian = "Kamu akan datang ke pesta, kan?"
                    ),
                    LessonExample(
                        english = "Karen plays the piano, doesn't she?",
                        indonesian = "Karen bermain piano, bukan?"
                    ),
                    LessonExample(
                        english = "You didn't lock the door, did you?",
                        indonesian = "Kamu tidak mengunci pintunya, kan?"
                    ),
                    LessonExample(
                        english = "Joe doesn't like onions, does he?",
                        indonesian = "Joe tidak suka bawang, bukan?"
                    ),
                    LessonExample(
                        english = "They won't be late, will they?",
                        indonesian = "Mereka tidak akan terlambat, kan?"
                    )
                ),
                noteId = "Jika kalimat berita tidak memakai kata kerja bantu (seperti 'plays', 'went'), gunakan 'do/does/did' di dalam tag-nya."
            ),
            LessonSection(
                code = "B",
                heading = "Pemilihan Auxiliary & Kata Ganti",
                explanationId = "Question tag selalu memakai kata ganti subjek (he, she, it, we, they, you, I, there) — bukan nama orang atau kata benda penuh.",
                formulas = listOf(
                    "Present simple  →  do / don't  |  does / doesn't",
                    "Past simple  →  did / didn't",
                    "Modal & perfect  →  will/won't, can/can't, have/haven't, would/wouldn't"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Sarah has met Paul, hasn't she? (NOT hasn't Sarah)",
                        indonesian = "Sarah sudah bertemu Paul, bukan?"
                    ),
                    LessonExample(
                        english = "There's a meeting today, isn't there?",
                        indonesian = "Ada rapat hari ini, bukan?"
                    ),
                    LessonExample(
                        english = "You wouldn't tell anyone, would you?",
                        indonesian = "Kamu tidak akan memberi tahu siapa pun, kan?"
                    ),
                    LessonExample(
                        english = "She's been to Paris, hasn't she? ('s = has)",
                        indonesian = "Dia pernah ke Paris, bukan?"
                    )
                ),
                noteId = "Hati-hati dengan singkatan ''s' dan ''d': 'She's tired, isn't she?' ('s = is) vs 'She's left, hasn't she?' ('s = has); 'You'd go, wouldn't you?' ('d = would)."
            ),
            LessonSection(
                code = "C",
                heading = "Arti Berdasarkan Intonasi (Turun vs Naik)",
                explanationId = "Intonasi suara pada question tag menentukan apakah pembicara hanya meminta persetujuan atau benar-benar bertanya karena belum yakin.",
                formulas = listOf(
                    "Intonasi turun (↘)  →  meminta persetujuan (bukan pertanyaan sungguhan)",
                    "Intonasi naik (↗)  →  pertanyaan sungguhan (tidak yakin / ingin informasi)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It's a nice day, isn't it? (↘) 'Yes, lovely.'",
                        indonesian = "Hari yang cerah, ya? (hanya mengajak setuju)"
                    ),
                    LessonExample(
                        english = "You haven't seen Lisa today, have you? (↗) 'No, I haven't.'",
                        indonesian = "Kamu belum melihat Lisa hari ini, kan? (benar-benar bertanya)"
                    )
                ),
                noteId = "Tag dengan kalimat negatif ('You haven't got a pen, have you?') sering dipakai saat meminta bantuan atau bertanya secara sopan."
            ),
            LessonSection(
                code = "D",
                heading = "Bentuk Khusus Question Tags",
                explanationId = "Ada beberapa bentuk question tag spesial yang wajib dihafal karena tidak mengikuti aturan polaritas biasa.",
                formulas = listOf(
                    "Ajakan (Let's ...)  →  shall we?",
                    "Perintah / larangan  →  will you?   (atau could/would you?)",
                    "Subjek 'I am' positif  →  aren't I?   (✗ amn't I)",
                    "Kata negatif (nothing / never / nobody)  →  tag POSITIF!"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Let's go for a walk, shall we?",
                        indonesian = "Ayo kita jalan-jalan, bagaimana?"
                    ),
                    LessonExample(
                        english = "Don't be late, will you?",
                        indonesian = "Jangan terlambat, ya?"
                    ),
                    LessonExample(
                        english = "I'm late, aren't I?",
                        indonesian = "Saya terlambat, kan?"
                    ),
                    LessonExample(
                        english = "Nothing happened, did it?",
                        indonesian = "Tidak terjadi apa-apa, kan?"
                    ),
                    LessonExample(
                        english = "Everybody enjoyed the party, didn't they?",
                        indonesian = "Semua orang menikmati pestanya, bukan?"
                    )
                ),
                noteId = "Kata seperti 'nobody', 'nothing', 'never', dan 'hardly' bermakna negatif, sehingga tag-nya selalu POSITIF."
            )
        ),
        keyTakeaways = listOf(
            "Kalimat positif + tag negatif; kalimat negatif + tag positif ('It's nice, isn't it?', 'You didn't lock it, did you?').",
            "Gunakan kata kerja bantu yang sama (atau do/does/did) + kata ganti subjek (he/she/it/they/there).",
            "Intonasi turun (↘) meminta persetujuan; intonasi naik (↗) menanyakan hal yang belum pasti.",
            "Hafalkan bentuk khusus: 'Let's ..., shall we?', 'Don't ..., will you?', 'I'm ..., aren't I?', serta tag positif untuk 'nothing/never/nobody'."
        )
    )
}
