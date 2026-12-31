package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lesson21 {

    val unit21 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 21,
        title = "will and shall 1",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 42–43",
        summaryId = "Menggunakan will ('ll) / won't untuk keputusan spontan saat berbicara, menawarkan bantuan, menyetujui, berjanji, menolak, dan meminta tolong; menghindari will untuk rencana yang sudah diatur; serta memakai Shall I/we ... ? untuk menawarkan diri atau meminta saran.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "I'll (= I will) untuk Keputusan Spontan saat Berbicara",
                explanationId = "Gunakan I'll (= I will) ketika Anda BARU saja memutuskan untuk melakukan sesuatu tepat pada saat berbicara. Sebelum saat itu, Anda belum merencanakannya. Bentuk negatifnya adalah I won't (= I will not).",
                formulas = listOf(
                    "(+) S + will ('ll) + infinitive  →  I'll go / I'll have / I'll take",
                    "(−) S + will not (won't) + infinitive  →  I won't stay long",
                    "Sering diawali ungkapan: I think I'll ...  /  I don't think I'll ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Oh, I left the door open. I'll go and shut it.",
                        indonesian = "Oh, saya membiarkan pintunya terbuka. Saya akan pergi dan menutupnya."
                    ),
                    LessonExample(
                        english = "I think I'll have something to eat.",
                        indonesian = "Saya rasa saya akan makan sesuatu."
                    ),
                    LessonExample(
                        english = "I don't think I'll go out tonight. I'm too tired.",
                        indonesian = "Sepertinya saya tidak akan keluar malam ini. Saya terlalu lelah."
                    ),
                    LessonExample(
                        english = "I won't stay long.",
                        indonesian = "Saya tidak akan tinggal lama."
                    )
                ),
                noteId = "Contoh latihan hlm. 43 & 340: 'I think I'll take a taxi.' • 'I'll turn on the heating then.' • 'I think I'll close it.'"
            ),
            LessonSection(
                code = "B",
                heading = "Menawarkan Bantuan, Menyetujui, Berjanji, Menolak, dan Meminta Tolong",
                explanationId = "Kita sering memakai I'll untuk menawarkan bantuan, menyetujui permintaan, dan berjanji. Bentuk won't juga dipakai untuk menyatakan penolakan (baik oleh orang maupun benda/mesin yang tidak mau berfungsi). Untuk meminta tolong dengan sopan, gunakan Will you ... ?.",
                formulas = listOf(
                    "Menawarkan: I'll help you ...   |   Menyetujui: Sure, I'll ...",
                    "Berjanji: I'll pay you back ...   /   I won't tell anyone.",
                    "Menolak: S + won't + V1  (She won't listen. / The car won't start.)",
                    "Meminta tolong: Will you (please) + V1 ... ?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "That bag looks heavy. I'll help you with it.",
                        indonesian = "Tas itu kelihatannya berat. Biar saya bantu membawanya."
                    ),
                    LessonExample(
                        english = "'Can you give Tim this book?' 'Sure, I'll give it to him when I see him this afternoon.'",
                        indonesian = "'Bisakah kamu memberikan buku ini kepada Tim?' 'Tentu, saya akan memberikannya saat bertemu dia siang ini.'"
                    ),
                    LessonExample(
                        english = "Thanks for lending me the money. I'll pay you back on Friday.",
                        indonesian = "Terima kasih sudah meminjamkan uangnya. Saya akan mengembalikannya hari Jumat."
                    ),
                    LessonExample(
                        english = "I won't tell anyone what happened. I promise.",
                        indonesian = "Saya tidak akan memberi tahu siapa pun apa yang terjadi. Saya janji."
                    ),
                    LessonExample(
                        english = "I've tried to give her advice, but she won't listen.",
                        indonesian = "Saya sudah mencoba memberinya nasihat, tetapi dia tidak mau mendengarkan."
                    ),
                    LessonExample(
                        english = "The car won't start. (= the car 'refuses' to start)",
                        indonesian = "Mobilnya tidak mau menyala."
                    ),
                    LessonExample(
                        english = "Will you please turn the music down? It's too loud.",
                        indonesian = "Tolong kecilkan volume musiknya? Terlalu keras."
                    )
                ),
                noteId = "Contoh latihan hlm. 43 & 340: 'OK, I won't forget.' (janji untuk tidak lupa)."
            ),
            LessonSection(
                code = "C",
                heading = "Jangan Pakai will untuk Rencana yang Sudah Diatur Sebelumnya",
                explanationId = "Untuk hal yang SUDAH Anda putuskan dan atur sebelum saat berbicara, JANGAN memakai will. Gunakan present continuous (I am doing — Unit 19) atau going to (Unit 20).",
                formulas = listOf(
                    "✗ I'll go on holiday next Saturday.  →  ✓ I'm going on holiday next Saturday.",
                    "✗ I'll play tennis tomorrow morning.  →  ✓ I'm playing tennis tomorrow morning."
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm going on holiday next Saturday. (bukan I'll go)",
                        indonesian = "Saya akan pergi berlibur hari Sabtu depan. (Sudah direncanakan sebelumnya.)"
                    ),
                    LessonExample(
                        english = "I'm playing tennis tomorrow morning.",
                        indonesian = "Saya akan bermain tenis besok pagi. (Sudah diatur sebelumnya.)"
                    ),
                    LessonExample(
                        english = "Are you working tomorrow? (bukan Will you work)",
                        indonesian = "Apakah kamu bekerja besok?"
                    )
                ),
                noteId = "Bandingkan: keputusan spontan sekarang → 'I'll ...'; rencana yang sudah diatur jauh-jauh hari → 'I'm doing ...' (contoh hlm. 43 & 340: 'I'm playing tennis tomorrow morning.')."
            ),
            LessonSection(
                code = "D",
                heading = "Shall I ... ? dan Shall we ... ?",
                explanationId = "Dalam kalimat tanya dengan subjek I dan we, kita menggunakan shall (bukan will) untuk menawarkan diri melakukan sesuatu atau meminta saran/masukan tentang apa yang sebaiknya dilakukan.",
                formulas = listOf(
                    "Menawarkan diri: Shall I + V1 ... ?",
                    "Meminta saran: What/Where/When + shall I / shall we + V1 ... ?",
                    "Mengajak/mengusulkan: Shall we + V1 ... ?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Shall I open the window? (= Do you want me to open it?)",
                        indonesian = "Perlukah saya membuka jendelanya?"
                    ),
                    LessonExample(
                        english = "I've got no money. What shall I do?",
                        indonesian = "Saya tidak punya uang. Apa yang harus saya lakukan?"
                    ),
                    LessonExample(
                        english = "Where shall we have lunch?",
                        indonesian = "Di mana kita sebaiknya makan siang?"
                    ),
                    LessonExample(
                        english = "Where shall we go on holiday?",
                        indonesian = "Ke mana kita akan/sebaiknya pergi berlibur?"
                    ),
                    LessonExample(
                        english = "What time shall we meet?",
                        indonesian = "Jam berapa kita sebaiknya bertemu?"
                    )
                ),
                noteId = "Ingat: 'shall' terutama dipakai dalam pertanyaan dengan 'I' dan 'we'. Dalam pernyataan biasa modern, gunakan 'I will / I'll' dan 'we will / we'll'. Contoh latihan hlm. 43 & 340: 'Where shall we go on holiday?' • 'What time shall we meet?'"
            )
        ),
        keyTakeaways = listOf(
            "Gunakan I'll (= I will) untuk keputusan spontan tepat saat berbicara, bukan rencana lama.",
            "Gunakan I'll / I won't untuk menawarkan bantuan, menyetujui, berjanji, serta won't untuk penolakan (termasuk mesin: the car won't start).",
            "Gunakan Will you ... ? untuk meminta tolong kepada seseorang.",
            "Jangan pakai will untuk jadwal/rencana yang sudah diatur sebelumnya — gunakan present continuous (I'm going / I'm playing).",
            "Gunakan Shall I ... ? / Shall we ... ? dalam pertanyaan untuk menawarkan diri, mengajak, atau meminta saran."
        )
    )
}
