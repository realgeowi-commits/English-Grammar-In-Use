package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons7To12 {

    val unit7 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 7,
        title = "Present perfect 1 (I have done)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 14–15",
        summaryId = "Menghubungkan kejadian masa lalu dengan situasi sekarang — sesuatu yang baru saja terjadi atau hasilnya masih terasa sekarang.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Rumus Present Perfect (have/has + V3)",
                explanationId = "Present perfect dibentuk dengan have/has + past participle (V3). V3 berakhiran -ed untuk regular verbs, dan bentuk ketiga untuk irregular verbs (lost, done, written, gone, been).",
                formulas = listOf(
                    "(+) I/we/you/they + have ('ve) + V3  |  he/she/it + has ('s) + V3",
                    "(−) Subjek + haven't / hasn't + V3",
                    "(?) Have / Has + Subjek + V3?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Tom has lost his key. (= He doesn't have it now.)",
                        indonesian = "Tom telah kehilangan kuncinya. (Artinya: sekarang dia tidak punya kuncinya.)"
                    ),
                    LessonExample(
                        english = "He told me his name, but I've forgotten it.",
                        indonesian = "Dia memberi tahu saya namanya, tetapi saya sudah lupa."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Informasi Baru & Hubungan ke Sekarang",
                explanationId = "Saat menggunakan Present perfect, selalu ada hubungan dengan masa kini (now). Tindakan di masa lalu itu menimbulkan hasil yang relevan sekarang.",
                formulas = listOf(
                    "I've lost my key → hasilnya sekarang kunci itu hilang",
                    "I've repaired the washing machine → sekarang sudah berfungsi lagi"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Ow! I've cut my finger.",
                        indonesian = "Aduh! Jari saya teriris. (Sekarang jarinya berdarah/luka.)"
                    ),
                    LessonExample(
                        english = "The road is closed. There's been an accident.",
                        indonesian = "Jalannya ditutup. Telah terjadi kecelakaan."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Perbedaan 'gone to' vs 'been to'",
                explanationId = "Jika seseorang 'has gone to' suatu tempat, berarti dia masih berada di sana atau sedang dalam perjalanan ke sana. Jika 'has been to', berarti dia pernah ke sana dan sekarang sudah kembali.",
                formulas = listOf(
                    "has gone to = pergi dan belum kembali",
                    "has been to = pernah pergi dan sudah kembali"
                ),
                examples = listOf(
                    LessonExample(
                        english = "James is on holiday. He has gone to Italy.",
                        indonesian = "James sedang berlibur. Dia pergi ke Italia (sekarang masih di sana)."
                    ),
                    LessonExample(
                        english = "Jane is back home now. She has been to Italy.",
                        indonesian = "Jane sudah pulang sekarang. Dia baru saja dari Italia."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Kata Kunci: just, already, yet",
                explanationId = "Ketiga kata ini sangat sering berpasangan dengan Present perfect untuk menegaskan waktu kejadian yang berkaitan dengan sekarang.",
                formulas = listOf(
                    "just = baru saja (di antara have dan V3)",
                    "already = sudah / lebih cepat dari dugaan",
                    "yet = belum / sudah? (dipakai di kalimat negatif & tanya, di akhir kalimat)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Are you hungry? — No, I've just had lunch.",
                        indonesian = "Apakah kamu lapar? — Tidak, saya baru saja makan siang."
                    ),
                    LessonExample(
                        english = "Don't forget to pay your electricity bill. — I've already paid it.",
                        indonesian = "Jangan lupa bayar tagihan listrikmu. — Saya sudah membayarnya."
                    ),
                    LessonExample(
                        english = "Has it stopped raining yet?",
                        indonesian = "Apakah hujannya sudah berhenti?"
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Present perfect = have/has + V3 dan selalu terhubung dengan situasi sekarang.",
            "gone to = masih di sana; been to = sudah pulang kembali.",
            "just & already di tengah; yet di akhir kalimat tanya/negatif."
        )
    )

    val unit8 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 8,
        title = "Present perfect 2 (I have done)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 16–17",
        summaryId = "Membahas pengalaman hidup (ever/never) serta kejadian dalam periode waktu yang belum berakhir (today, this week, so far).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Pengalaman Hidup: ever dan never",
                explanationId = "Kita menggunakan Present perfect ketika membicarakan periode waktu yang berlangsung dari masa lalu hingga saat ini — misalnya seluruh pengalaman hidup seseorang. Gunakan 'ever' untuk pertanyaan dan 'never' untuk pengalaman yang belum pernah terjadi.",
                formulas = listOf(
                    "(?) Have you ever + V3 ...?",
                    "(−) I have never + V3 ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Have you ever eaten caviar?",
                        indonesian = "Apakah kamu pernah makan kaviar?"
                    ),
                    LessonExample(
                        english = "We've never had a car.",
                        indonesian = "Kami belum pernah memiliki mobil."
                    ),
                    LessonExample(
                        english = "I think I've seen that film before.",
                        indonesian = "Sepertinya saya pernah menonton film itu sebelumnya."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Periode Waktu yang Belum Selesai",
                explanationId = "Gunakan Present perfect dengan ungkapan waktu yang masih berlanjut sampai sekarang, seperti today, this evening, this year, recently, in the last few days, so far, atau since breakfast.",
                formulas = listOf(
                    "Waktu belum selesai: today, this week, this morning (jika masih pagi), so far, recently"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I've drunk four cups of coffee today.",
                        indonesian = "Saya sudah minum empat cangkir kopi hari ini."
                    ),
                    LessonExample(
                        english = "Have you seen any good films recently?",
                        indonesian = "Apakah kamu menonton film bagus belakangan ini?"
                    ),
                    LessonExample(
                        english = "Everything is going well. There haven't been any problems so far.",
                        indonesian = "Semuanya berjalan lancar. Sejauh ini belum ada masalah."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Pola: It's the first time ... has done",
                explanationId = "Ketika menyebutkan sesuatu terjadi untuk pertama kali, kedua kali, dst. hingga saat ini, selalu gunakan Present perfect setelah frasa 'It's the first time'.",
                formulas = listOf(
                    "It's the (first / second / third) time + Subjek + have/has + V3"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Don is having a driving lesson. It's his first one. It's the first time he has driven a car.",
                        indonesian = "Don sedang mengikuti pelajaran menyetir. Ini yang pertama. Ini pertama kalinya dia menyetir mobil."
                    ),
                    LessonExample(
                        english = "Sarah has lost her passport again. This is the second time this has happened.",
                        indonesian = "Sarah kehilangan paspornya lagi. Ini kedua kalinya hal ini terjadi."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Gunakan ever (pernah?) dan never (tidak pernah) bersama have/has + V3.",
            "today / this week / so far / recently adalah sinyal waktu Present perfect.",
            "Setelah 'It's the first time...', gunakan Present perfect (bukan Present simple)."
        )
    )

    val unit9 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 9,
        title = "Present perfect continuous (I have been doing)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 18–19",
        summaryId = "Digunakan untuk menekankan aktivitas yang dimulai di masa lalu dan masih berlangsung terus atau baru saja berhenti dengan bukti yang tampak sekarang.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Rumus & Bukti di Masa Sekarang",
                explanationId = "Present perfect continuous menekankan proses atau berlangsungnya aktivitas yang baru saja berhenti atau masih terjadi. Seringkali kita melihat buktinya sekarang (misalnya terengah-engah, tanah basah, tangan kotor).",
                formulas = listOf(
                    "(+) Subjek + have / has + been + V-ing",
                    "(−) Subjek + haven't / hasn't + been + V-ing",
                    "(?) Have / Has + Subjek + been + V-ing?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "You're out of breath. Have you been running?",
                        indonesian = "Napasmu terengah-engah. Apakah kamu baru saja berlari?"
                    ),
                    LessonExample(
                        english = "Why are your clothes so dirty? What have you been doing?",
                        indonesian = "Mengapa bajumu begitu kotor? Apa yang sedang kamu lakukan tadi?"
                    ),
                    LessonExample(
                        english = "It has been raining for two hours.",
                        indonesian = "Sudah turun hujan selama dua jam."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Menanyakan Durasi (How long have you been ...?)",
                explanationId = "Gunakan Present perfect continuous untuk aktivitas yang dimulai di masa lalu dan masih berlangsung hingga sekarang, terutama dengan pertanyaan 'How long...?' atau kata for/since.",
                formulas = listOf(
                    "How long have you been + V-ing?",
                    "I've been learning English for three years."
                ),
                examples = listOf(
                    LessonExample(
                        english = "How long have you been studying English?",
                        indonesian = "Sudah berapa lama kamu belajar bahasa Inggris?"
                    ),
                    LessonExample(
                        english = "Tim is still watching TV. He's been watching TV all day.",
                        indonesian = "Tim masih menonton TV. Dia sudah menonton TV seharian."
                    ),
                    LessonExample(
                        english = "Where have you been? I've been looking for you for the last half hour.",
                        indonesian = "Dari mana saja kamu? Saya sudah mencarimu selama setengah jam terakhir."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Perbandingan: am doing vs have been doing",
                explanationId = "'I am doing' hanya menyatakan kegiatan yang sedang berlangsung sekarang. 'I have been doing' menekankan bahwa kegiatan itu sudah berjalan beberapa lama sampai sekarang.",
                formulas = listOf(
                    "Now: Don't disturb me. I'm working.",
                    "Duration until now: I've been working hard. Now I'm going to have a break."
                ),
                examples = listOf(
                    LessonExample(
                        english = "We need an umbrella. It's raining.",
                        indonesian = "Kita butuh payung. Sedang hujan."
                    ),
                    LessonExample(
                        english = "The ground is wet. It's been raining.",
                        indonesian = "Tanahnya basah. Tadi/baru saja hujan."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Rumus: have/has + been + V-ing.",
            "Cocok untuk aktivitas berdurasi (for/since/all day/how long) yang masih berlangsung.",
            "Juga menjelaskan bukti fisik yang tampak sekarang (out of breath, wet ground)."
        )
    )

    val unit10 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 10,
        title = "Present perfect continuous and simple",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 20–21",
        summaryId = "Memahami kapan memilih I have been doing (fokus aktivitas & durasi) vs I have done (fokus hasil akhir & jumlah selesai).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Fokus Aktivitas vs Fokus Hasil",
                explanationId = "Gunakan Present perfect continuous bila kita peduli pada aktivitas itu sendiri (tidak penting sudah selesai atau belum). Gunakan Present perfect simple bila kita peduli pada hasil akhir atau fakta bahwa tindakan sudah selesai.",
                formulas = listOf(
                    "Aktivitas / proses → have/has been + V-ing",
                    "Hasil / selesai → have/has + V3"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Kate's clothes are covered in paint. She has been painting the ceiling.",
                        indonesian = "Baju Kate penuh cat. Dia sedang mengecat langit-langit. (Fokus: aktivitas mengecat)"
                    ),
                    LessonExample(
                        english = "The ceiling was white. Now it is blue. She has painted the ceiling.",
                        indonesian = "Langit-langit tadinya putih. Sekarang biru. Dia sudah selesai mengecatnya. (Fokus: hasil selesai)"
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Berapa Lama (how long) vs Berapa Banyak (how many)",
                explanationId = "Gunakan continuous untuk menjawab 'berapa lama' aktivitas berjalan (how long). Gunakan simple untuk menyatakan 'berapa banyak' atau 'berapa kali' sesuatu telah dicapai.",
                formulas = listOf(
                    "How long ...? → Present perfect continuous (I have been reading for 2 hours)",
                    "How much / How many / How many times ...? → Present perfect simple (I have read 50 pages)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Lisa is writing emails. She's been writing emails all morning.",
                        indonesian = "Lisa sedang menulis email. Dia sudah menulis email sepanjang pagi."
                    ),
                    LessonExample(
                        english = "She's written ten emails this morning.",
                        indonesian = "Dia sudah menulis sepuluh email pagi ini."
                    ),
                    LessonExample(
                        english = "They've been playing tennis since 2 o'clock. / They've played tennis three times this week.",
                        indonesian = "Mereka sudah bermain tenis sejak pukul 2. / Mereka sudah bermain tenis tiga kali minggu ini."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Stative Verbs Tetap Memakai Simple",
                explanationId = "Kata kerja keadaan seperti know, like, believe, have (memiliki) tidak digunakan dalam bentuk continuous. Jadi walau ada 'how long', tetap gunakan Present perfect simple.",
                formulas = listOf(
                    "How long have you known Jane? (BUKAN 'have you been knowing')"
                ),
                examples = listOf(
                    LessonExample(
                        english = "How long have you known Jane?",
                        indonesian = "Sudah berapa lama kamu mengenal Jane?"
                    ),
                    LessonExample(
                        english = "I've had a pain in my stomach all day.",
                        indonesian = "Perut saya terasa sakit sepanjang hari."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Menekankan proses & durasi (how long) → have/has been + V-ing.",
            "Menekankan hasil, jumlah, atau berapa kali → have/has + V3.",
            "Stative verbs (know, like, have) selalu memakai Present perfect simple."
        )
    )

    val unit11 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 11,
        title = "how long have you (been) ... ?",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 22–23",
        summaryId = "Gunakan Present perfect (bukan Present simple/continuous) saat menanyakan atau menyatakan durasi dari masa lalu hingga sekarang.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Jangan Gunakan Present Simple untuk Durasi!",
                explanationId = "Kesalahan paling umum adalah memakai 'I know' atau 'are you married?' bersama 'how long'. Karena dimulai di masa lalu dan masih berlanjut sekarang, WAJIB gunakan Present perfect (have/has).",
                formulas = listOf(
                    "Salah: How long are you married?  |  Benar: How long have you been married?",
                    "Salah: I know him for 5 years.   |  Benar: I have known him for 5 years."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Dan and Kate are married. They have been married for five years.",
                        indonesian = "Dan dan Kate sudah menikah. Mereka telah menikah selama lima tahun."
                    ),
                    LessonExample(
                        english = "Do you know Lisa? — Yes, I've known her for a long time.",
                        indonesian = "Apakah kamu kenal Lisa? — Ya, saya sudah mengenalnya sejak lama."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Memilih Continuous atau Simple dengan How Long",
                explanationId = "Gunakan Present perfect continuous untuk sebagian besar kata kerja aksi (rain, learn, wait, play). Gunakan Present perfect simple untuk stative verbs (know, like, believe, have).",
                formulas = listOf(
                    "Aksi: How long have you been learning English?",
                    "Keadaan (stative): How long have you known her?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "How long has it been raining?",
                        indonesian = "Sudah berapa lama hujan turun?"
                    ),
                    LessonExample(
                        english = "I've been waiting for the bus for twenty minutes.",
                        indonesian = "Saya sudah menunggu bus selama dua puluh menit."
                    )
                ),
                noteId = "Untuk 'live' dan 'work', kamu boleh memakai salah satu (both OK): 'I've lived here for ten years' = 'I've been living here for ten years'. Namun bersama 'always', wajib pakai simple: 'I've always lived here'."
            ),
            LessonSection(
                code = "C",
                heading = "Bentuk Negatif dengan Durasi",
                explanationId = "Saat menyatakan sudah berapa lama sesuatu TIDAK terjadi sampai sekarang, gunakan Present perfect simple negatif (haven't/hasn't + V3).",
                formulas = listOf(
                    "I haven't + V3 + for/since ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "I haven't seen Tom since Monday.",
                        indonesian = "Saya belum bertemu Tom sejak hari Senin."
                    ),
                    LessonExample(
                        english = "Sue hasn't phoned for ages.",
                        indonesian = "Sue sudah lama sekali tidak menelepon."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Untuk durasi sampai sekarang, selalu gunakan have/has (bukan is/are/do).",
            "live & work boleh simple atau continuous; bersama 'always' wajib simple.",
            "Untuk 'sudah lama tidak...', pakai haven't/hasn't + V3."
        )
    )

    val unit12 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 12,
        title = "for and since / when ... ? and how long ... ?",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 24–25",
        summaryId = "Membedakan penggunaan for (lama waktu) vs since (titik mulai waktu), serta when ... ? (Past simple) vs how long ... ? (Present perfect).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "for (Durasi) vs since (Titik Awal)",
                explanationId = "Gunakan 'for' untuk menyatakan lamanya periode waktu (berapa lama). Gunakan 'since' untuk menyatakan titik waktu mulainya suatu peristiwa (sejak kapan).",
                formulas = listOf(
                    "for + periode waktu: two hours, 20 minutes, five days, a long time, six months, ages",
                    "since + titik waktu: 8 o'clock, Monday, 12 May, April, 2001, Christmas, I arrived"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We've been waiting for two hours.",
                        indonesian = "Kami sudah menunggu selama dua jam."
                    ),
                    LessonExample(
                        english = "We've been waiting since 8 o'clock.",
                        indonesian = "Kami sudah menunggu sejak pukul 8."
                    ),
                    LessonExample(
                        english = "Sally has been working here since April. (= for six months)",
                        indonesian = "Sally sudah bekerja di sini sejak April. (= selama enam bulan)"
                    )
                ),
                noteId = "Hati-hati: gunakan 'all day / all my life' TANPA 'for' (contoh: 'I've lived here all my life', bukan 'for all my life')."
            ),
            LessonSection(
                code = "B",
                heading = "when ... ? vs how long ... ?",
                explanationId = "Pertanyaan 'When ...?' menanyakan titik waktu kejadian di masa lalu, jadi gunakan Past simple (did / started). Pertanyaan 'How long ...?' menanyakan durasi sampai sekarang, jadi gunakan Present perfect.",
                formulas = listOf(
                    "When + did + S + V1?  →  Past simple (started, arrived, met)",
                    "How long + have/has + S + (been) ...?  →  Present perfect"
                ),
                examples = listOf(
                    LessonExample(
                        english = "When did it start raining? — It started raining an hour ago.",
                        indonesian = "Kapan mulainya hujan? — Mulai hujan satu jam yang lalu."
                    ),
                    LessonExample(
                        english = "How long has it been raining? — It's been raining for an hour.",
                        indonesian = "Sudah berapa lama hujan turun? — Sudah hujan selama satu jam."
                    ),
                    LessonExample(
                        english = "When did Joe and Carol first meet? — They first met a long time ago.",
                        indonesian = "Kapan Joe dan Carol pertama kali bertemu? — Mereka pertama bertemu sudah lama sekali."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Pola Waktu: It's ... since something happened",
                explanationId = "Kita juga bisa menggunakan pola 'It's (lama waktu) since...' atau 'It's been (lama waktu) since...' diikuti Past simple untuk menyebut berapa lama sejak terakhir kali sesuatu terjadi.",
                formulas = listOf(
                    "It's / It's been + periode waktu + since + Past simple"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It's two years since I last saw Joe.",
                        indonesian = "Sudah dua tahun sejak terakhir kali saya bertemu Joe."
                    ),
                    LessonExample(
                        english = "How long is it since Mrs Hill died?",
                        indonesian = "Sudah berapa lama sejak Bu Hill meninggal?"
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "for = selama (durasi: 2 hours, 3 days, ages).",
            "since = sejak (titik mulai: Monday, 2020, 8 o'clock).",
            "When did ...? pakai Past simple; How long have ...? pakai Present perfect."
        )
    )
}
