package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons19To20 {

    val unit19 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 19,
        title = "Present tenses (I am doing / I do) for the future",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 38–39 & kunci hlm. 340",
        summaryId = "Menggunakan Present Continuous (I am doing) untuk rencana masa depan yang sudah diputuskan dan diatur sebelumnya serta aksi sesaat sebelum berangkat (go/come/leave), dan Present Simple (I do) untuk jadwal tetap seperti transportasi, bioskop, atau jadwal kerja/kuliah.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Present Continuous (I am doing) untuk Rencana yang Sudah Diatur",
                explanationId = "Gunakan present continuous (am/is/are + V-ing) untuk rencana atau janji masa depan yang SUDAH diputuskan dan diatur sebelumnya (biasanya melibatkan waktu, tempat, atau pihak lain). Jangan gunakan 'will' untuk rencana yang sudah diatur. Present continuous juga dipakai untuk tindakan sesaat sebelum mulai dengan kata kerja seperti go, come, leave.",
                formulas = listOf(
                    "Rencana yang sudah diatur  →  S + am / is / are + V-ing + (waktu masa depan)",
                    "Pertanyaan  →  What are you doing tonight / on Saturday evening?",
                    "✗ What will you do tonight?  →  ✓ What are you doing tonight?",
                    "Aksi sesaat sebelum mulai (go/come/leave)  →  I'm going to bed now."
                ),
                examples = listOf(
                    LessonExample(
                        english = "He is playing tennis on Monday afternoon.",
                        indonesian = "Dia akan bermain tenis pada Senin sore. (Sudah dijadwalkan/diatur sebelumnya.)"
                    ),
                    LessonExample(
                        english = "What are you doing on Saturday evening? I'm going to the cinema.",
                        indonesian = "Apa yang akan kamu lakukan Sabtu malam? Saya akan pergi ke bioskop."
                    ),
                    LessonExample(
                        english = "What are you doing tonight? (bukan What will you do tonight?)",
                        indonesian = "Apa rencanamu malam ini?"
                    ),
                    LessonExample(
                        english = "I'm tired. I'm going to bed now. Goodnight.",
                        indonesian = "Saya lelah. Saya mau tidur sekarang. Selamat malam."
                    ),
                    LessonExample(
                        english = "Where are you going? / Steve isn't playing football on Saturday.",
                        indonesian = "Ke mana kamu akan pergi? / Steve tidak jadi bermain sepak bola hari Sabtu."
                    )
                ),
                noteId = "Contoh latihan hlm. 39 & 340: 'Where are you going?' • 'Steve isn't playing football on Saturday.' — gunakan present continuous karena kedua situasi mengacu pada rencana yang sudah diputuskan."
            ),
            LessonSection(
                code = "B",
                heading = "Present Simple (I do) untuk Jadwal Tetap",
                explanationId = "Gunakan present simple (V1 / V-s/es) ketika berbicara tentang jadwal resmi atau tetap (timetables/programmes) seperti kereta, pesawat, bus, film di bioskop, kuliah, atau jadwal mulai kerja. Untuk rencana pribadi orang, tetap gunakan present continuous — bukan present simple.",
                formulas = listOf(
                    "Jadwal tetap  →  S + V1 (s/es) + (at + jam / on + hari)",
                    "Tanya jadwal  →  What time does + subjek + V1 ... ?",
                    "Bandingkan: My train leaves at 11.30. (jadwal)  vs  I'm meeting Ann at 11.30. (rencana pribadi)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "My train leaves at 11.30.",
                        indonesian = "Kereta saya berangkat pukul 11.30."
                    ),
                    LessonExample(
                        english = "What time does the film start tonight?",
                        indonesian = "Jam berapa filmnya mulai malam ini?"
                    ),
                    LessonExample(
                        english = "I start my new job on Monday.",
                        indonesian = "Saya mulai pekerjaan baru saya hari Senin."
                    ),
                    LessonExample(
                        english = "When does this term end? It starts four weeks after that.",
                        indonesian = "Kapan semester ini berakhir? Semester berikutnya mulai empat minggu setelah itu."
                    ),
                    LessonExample(
                        english = "My train leaves at 9.35 and arrives at 12.47.",
                        indonesian = "Kereta saya berangkat pukul 9.35 dan tiba pukul 12.47."
                    )
                ),
                noteId = "Contoh latihan hlm. 39 & 340: 'What time does it start?' • 'When does this term end?' • 'My train leaves at 9.35 and arrives at 12.47.' — semuanya adalah jadwal tetap."
            )
        ),
        keyTakeaways = listOf(
            "Gunakan present continuous (I am doing) untuk rencana pribadi yang sudah diputuskan dan diatur sebelumnya.",
            "Jangan pakai 'will' untuk menanyakan/menyatakan rencana yang sudah diatur ('What are you doing tonight?').",
            "Gunakan present continuous untuk aksi sesaat sebelum mulai dengan kata kerja go/come/leave ('I'm going to bed now.').",
            "Gunakan present simple (I do) untuk jadwal tetap seperti kereta, film, semester kuliah, dan jadwal mulai kerja."
        )
    )

    val unit20 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 20,
        title = "I'm going to (do)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 40–41 & kunci hlm. 340",
        summaryId = "Menggunakan 'am/is/are going to + V1' untuk niat/keputusan yang sudah dibuat sebelumnya dan prediksi berdasarkan tanda yang terlihat sekarang; membedakannya dari present continuous (I am doing); serta memakai 'was/were going to' untuk niat masa lalu yang batal/tidak jadi.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "I am going to (do) = Sudah Memutuskan & Berniat",
                explanationId = "Ketika kita berkata 'I am going to do something', artinya kita SUDAH memutuskan dan berniat untuk melakukannya (sebelum saat berbicara).",
                formulas = listOf(
                    "(+) S + am / is / are + going to + V1",
                    "(−) S + am not / isn't / aren't + going to + V1",
                    "(?) Am / Is / Are + S + going to + V1 ... ?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "She's going to buy a new car.",
                        indonesian = "Dia akan (sudah berniat) membeli mobil baru."
                    ),
                    LessonExample(
                        english = "This cheese smells horrible. I'm not going to eat it.",
                        indonesian = "Keju ini baunya tidak enak sekali. Saya tidak akan memakannya."
                    ),
                    LessonExample(
                        english = "What are you going to wear to the wedding?",
                        indonesian = "Apa yang akan kamu kenakan ke pesta pernikahan?"
                    ),
                    LessonExample(
                        english = "The salary is too low. I'm not going to accept it.",
                        indonesian = "Gajinya terlalu rendah. Saya tidak akan menerimanya."
                    )
                ),
                noteId = "Contoh latihan hlm. 41 & 340: 'What are you going to wear?' • 'I'm not going to accept it.' — keduanya menyatakan niat/keputusan."
            ),
            LessonSection(
                code = "B",
                heading = "Perbandingan: I am doing vs I am going to do",
                explanationId = "Gunakan 'I am doing' (present continuous) ketika rencana sudah DIATUR dengan pasti bersama pihak lain (tiket sudah dipesan, jadwal sudah dikunci). Gunakan 'I am going to do' ketika Anda sudah berniat/memutuskan, tetapi belum tentu sudah mengaturnya.",
                formulas = listOf(
                    "I am doing  →  sudah diatur / fix dengan pihak lain (tiket, janji temu, booking)",
                    "I am going to do  →  sudah berniat / memutuskan (belum tentu sudah diatur)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm leaving next week. I've booked my flight.",
                        indonesian = "Saya berangkat minggu depan. Saya sudah memesan penerbangan saya. (sudah diatur)"
                    ),
                    LessonExample(
                        english = "'Your shoes are dirty.' 'Yes, I know. I'm going to clean them.'",
                        indonesian = "'Sepatumu kotor.' 'Ya, saya tahu. Saya akan membersihkannya.' (sudah berniat)"
                    ),
                    LessonExample(
                        english = "I'm meeting Sarah at 5 o'clock. (sudah janjian dengan Sarah)",
                        indonesian = "Saya akan bertemu Sarah pukul 5."
                    ),
                    LessonExample(
                        english = "I'm going to watch a film later. (baru niat pribadi)",
                        indonesian = "Saya berencana menonton film nanti."
                    )
                ),
                noteId = "Dalam banyak situasi percakapan, kedua bentuk terasa mirip, tetapi jika ada bukti pengaturan pasti (tiket/booking/janji), 'I am doing' lebih alami."
            ),
            LessonSection(
                code = "C",
                heading = "Memprediksi Masa Depan Berdasarkan Tanda Sekarang",
                explanationId = "Kita juga memakai 'going to' ketika situasi atau tanda yang terlihat SEKARANG membuat kita yakin sesuatu akan terjadi dalam waktu dekat.",
                formulas = listOf(
                    "Prediksi dari bukti sekarang  →  S + am / is / are + going to + V1"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Look at those black clouds! It's going to rain.",
                        indonesian = "Lihat awan hitam itu! Sebentar lagi akan hujan."
                    ),
                    LessonExample(
                        english = "He isn't looking where he's going. He is going to walk into the wall.",
                        indonesian = "Dia tidak melihat jalan di depannya. Dia akan menabrak dinding."
                    ),
                    LessonExample(
                        english = "He's going to be late. / The boat is going to sink.",
                        indonesian = "Dia akan terlambat. / Perahunya akan tenggelam."
                    ),
                    LessonExample(
                        english = "They're going to run out of petrol.",
                        indonesian = "Mereka akan kehabisan bensin."
                    )
                ),
                noteId = "Contoh latihan hlm. 41 & 340: 'He's going to be late.' • 'The boat is going to sink.' • 'They're going to run out of petrol.' — semuanya diprediksi dari situasi yang terlihat saat ini."
            ),
            LessonSection(
                code = "D",
                heading = "was / were going to = Niat Masa Lalu yang Batal",
                explanationId = "Gunakan 'was / were going to + V1' untuk mengatakan bahwa seseorang berniat melakukan sesuatu di masa lalu, tetapi akhirnya TIDAK jadi atau batal melakukannya.",
                formulas = listOf(
                    "Niat masa lalu yang batal  →  S + was / were + going to + V1, but ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "We were going to travel by train, but then we decided to drive instead.",
                        indonesian = "Kami tadinya akan bepergian naik kereta, tetapi kemudian kami memutuskan menyetir saja."
                    ),
                    LessonExample(
                        english = "I thought it was going to rain, but it didn't.",
                        indonesian = "Saya kira tadinya akan hujan, tetapi ternyata tidak."
                    ),
                    LessonExample(
                        english = "I was going to phone Jane, but I sent her an email instead.",
                        indonesian = "Saya tadinya mau menelepon Jane, tetapi akhirnya saya mengiriminya email saja."
                    )
                ),
                noteId = "Contoh latihan hlm. 41 & 340: 'I was going to phone Jane, but I sent her an email instead.' — sangat sering dipakai bersama 'but ... instead' atau 'but I forgot'."
            )
        ),
        keyTakeaways = listOf(
            "I am going to do = sudah memutuskan dan berniat melakukannya (She's going to buy a new car.).",
            "Gunakan 'I am doing' jika sudah diatur pasti (booking/janji); gunakan 'I am going to do' untuk niat yang belum tentu diatur.",
            "Gunakan 'going to' untuk memprediksi kejadian yang tandanya jelas terlihat sekarang (Look at those black clouds! It's going to rain.).",
            "Gunakan 'was/were going to' untuk rencana/niat di masa lalu yang akhirnya batal atau tidak terjadi."
        )
    )
}
