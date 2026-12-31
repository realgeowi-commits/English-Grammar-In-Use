package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons1To6 {

    val unit1 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 1,
        title = "Present continuous (I am doing)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 2–3",
        summaryId = "Digunakan untuk menyatakan tindakan atau kejadian yang sedang berlangsung sekarang atau di sekitar waktu berbicara dan belum selesai.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Bentuk & Rumus Dasar",
                explanationId = "Present continuous dibentuk dari to be (am / is / are) diikuti kata kerja berakhiran -ing. Gunakan 'am' untuk I, 'is' untuk he/she/it, dan 'are' untuk we/you/they.",
                formulas = listOf(
                    "(+) Subjek + am / is / are + V-ing",
                    "(−) Subjek + am / is / are + not + V-ing",
                    "(?) Am / Is / Are + Subjek + V-ing?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Sarah is in her car. She is on her way to work. She is driving to work.",
                        indonesian = "Sarah berada di mobilnya. Dia sedang dalam perjalanan ke kantor. Dia sedang menyetir ke kantor."
                    ),
                    LessonExample(
                        english = "Please don't make so much noise. I'm trying to work.",
                        indonesian = "Tolong jangan terlalu berisik. Saya sedang mencoba bekerja."
                    ),
                    LessonExample(
                        english = "Let's go out now. It isn't raining any more.",
                        indonesian = "Ayo keluar sekarang. Hari sudah tidak hujan lagi."
                    )
                ),
                noteId = "Bentuk singkat yang lazim dipakai: I'm, he's/she's/it's, we're/you're/they're, serta isn't / aren't."
            ),
            LessonSection(
                code = "B",
                heading = "Sedang Terjadi di Sekitar Waktu Sekarang",
                explanationId = "Tindakan tidak harus terjadi tepat pada detik kalimat diucapkan. Jika suatu kegiatan sudah dimulai, sedang berjalan dalam periode tertentu (hari ini, minggu ini, tahun ini), dan belum selesai, kita tetap menggunakan Present continuous.",
                formulas = listOf(
                    "I am doing something = sudah dimulai, belum selesai (now / today / this week / this year)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm reading a really good book at the moment.",
                        indonesian = "Saya sedang membaca buku yang sangat bagus saat ini."
                    ),
                    LessonExample(
                        english = "Kate wants to work in Italy, so she's learning Italian.",
                        indonesian = "Kate ingin bekerja di Italia, jadi dia sedang belajar bahasa Italia."
                    ),
                    LessonExample(
                        english = "You're working hard today. — Yes, I have a lot to do.",
                        indonesian = "Kamu bekerja keras hari ini. — Ya, saya punya banyak pekerjaan."
                    )
                ),
                noteId = "Frasa waktu yang sering menyertai: now, at the moment, today, this week, this semester, this year."
            ),
            LessonSection(
                code = "C",
                heading = "Perubahan yang Sedang Terjadi",
                explanationId = "Gunakan Present continuous untuk menggambarkan situasi atau tren yang sedang berubah, berkembang, atau meningkat dari waktu ke waktu.",
                formulas = listOf(
                    "Kata kerja umum: get, change, become, increase, rise, fall, grow, improve, begin, start"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Is your English getting better?",
                        indonesian = "Apakah bahasa Inggrismu semakin membaik?"
                    ),
                    LessonExample(
                        english = "The population of the world is increasing very fast.",
                        indonesian = "Populasi dunia sedang meningkat dengan sangat cepat."
                    ),
                    LessonExample(
                        english = "At first I didn't like my job, but I'm starting to enjoy it now.",
                        indonesian = "Awalnya saya tidak suka pekerjaan saya, tetapi sekarang saya mulai menikmatinya."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Gunakan am/is/are + V-ing untuk aktivitas yang sedang berlangsung.",
            "Cocok untuk periode sementara seperti today, this week, at the moment.",
            "Cocok juga untuk tren/perubahan (getting better, increasing, changing)."
        )
    )

    val unit2 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 2,
        title = "Present simple (I do)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 4–5",
        summaryId = "Digunakan untuk menyatakan fakta umum, kebiasaan/rutinitas, serta hal yang selalu benar.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Kapan Menggunakan Present Simple",
                explanationId = "Kita memakai Present simple untuk hal-hal yang berlaku secara umum (fakta ilmiah, kebenaran umum) atau kejadian yang terjadi berulang-ulang sebagai kebiasaan atau rutinitas.",
                formulas = listOf(
                    "(+) I / We / You / They + V1",
                    "(+) He / She / It + V1 + -s / -es"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Nurses look after patients in hospitals.",
                        indonesian = "Perawat merawat pasien di rumah sakit."
                    ),
                    LessonExample(
                        english = "The earth goes round the sun.",
                        indonesian = "Bumi mengelilingi matahari."
                    ),
                    LessonExample(
                        english = "The cafe opens at 7.30 in the morning.",
                        indonesian = "Kafe itu buka pukul 7.30 pagi."
                    )
                ),
                noteId = "Ingat akhiran -s/-es pada subjek orang ketiga tunggal (he/she/it): work → works, go → goes, teach → teaches, study → studies."
            ),
            LessonSection(
                code = "B",
                heading = "Kalimat Tanya & Negatif (do / does)",
                explanationId = "Untuk membuat pertanyaan dan kalimat negatif di Present simple, gunakan kata bantu do (untuk I/we/you/they) atau does (untuk he/she/it). Kata kerja utama kembali ke bentuk dasar (V1 tanpa -s).",
                formulas = listOf(
                    "(?) Do + I/we/you/they + V1?  |  Does + he/she/it + V1?",
                    "(−) I/we/you/they + don't + V1  |  he/she/it + doesn't + V1"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Excuse me, do you speak English?",
                        indonesian = "Permisi, apakah kamu bisa berbahasa Inggris?"
                    ),
                    LessonExample(
                        english = "Rice doesn't grow in cold climates.",
                        indonesian = "Padi tidak tumbuh di iklim dingin."
                    ),
                    LessonExample(
                        english = "Where do your parents live?",
                        indonesian = "Di mana orang tuamu tinggal?"
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Seberapa Sering Kita Melakukan Sesuatu",
                explanationId = "Present simple digunakan bersama keterangan frekuensi seperti always, usually, often, sometimes, rarely, never, atau every day.",
                formulas = listOf(
                    "Subjek + (always / usually / often / sometimes / never) + V1",
                    "I get up at 8 o'clock every morning."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Julie doesn't drink tea very often.",
                        indonesian = "Julie tidak terlalu sering minum teh."
                    ),
                    LessonExample(
                        english = "Robert usually goes away two or three times a year.",
                        indonesian = "Robert biasanya bepergian dua atau tiga kali setahun."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Kata Kerja Tindakan Bicara (I promise / I apologise)",
                explanationId = "Saat kita melakukan tindakan dengan mengucapkannya (berjanji, meminta maaf, menyarankan, setuju, bersikeras), gunakan Present simple — bukan continuous.",
                formulas = listOf(
                    "I promise / I apologise / I advise / I insist / I agree / I refuse / I suggest"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I promise I won't be late.",
                        indonesian = "Saya berjanji tidak akan terlambat."
                    ),
                    LessonExample(
                        english = "What do you suggest I do? — I suggest that you apply for the job.",
                        indonesian = "Apa yang kamu sarankan saya lakukan? — Saya sarankan kamu melamar pekerjaan itu."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Jangan lupa akhiran -s/-es untuk he, she, it pada kalimat positif.",
            "Setelah do/does/don't/doesn't, kata kerja selalu kembali ke V1.",
            "Gunakan I promise / I apologise (bukan I'm promising)."
        )
    )

    val unit3 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 3,
        title = "Present continuous and present simple 1",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 6–7",
        summaryId = "Membandingkan penggunaan I am doing (situasi sementara / sekarang) dan I do (fakta umum / kebiasaan / permanen).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Sedang Berlangsung vs Kebiasaan/Fakta",
                explanationId = "Gunakan Present continuous untuk sesuatu yang sedang terjadi di sekitar waktu bicara dan belum selesai. Gunakan Present simple untuk hal-hal yang umum atau terjadi berulang kali.",
                formulas = listOf(
                    "Continuous (I am doing) → sedang berlangsung / saat ini",
                    "Simple (I do) → umum / berulang / fakta tetap"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The water is boiling. Be careful!",
                        indonesian = "Airnya sedang mendidih. Hati-hati!"
                    ),
                    LessonExample(
                        english = "Water boils at 100 degrees Celsius.",
                        indonesian = "Air mendidih pada suhu 100 derajat Celsius."
                    ),
                    LessonExample(
                        english = "Excuse me, do you speak English? / Listen to those people. What language are they speaking?",
                        indonesian = "Permisi, apakah kamu bisa berbahasa Inggris? / Dengarkan orang-orang itu. Bahasa apa yang sedang mereka bicarakan?"
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Situasi Sementara vs Situasi Permanen",
                explanationId = "Present continuous menggambarkan keadaan yang sifatnya sementara (temporary), sedangkan Present simple menggambarkan keadaan permanen atau jangka panjang.",
                formulas = listOf(
                    "Sementara (temporary) → am / is / are + V-ing",
                    "Permanen (permanent) → V1 / V1-s"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm living with some friends until I find a place of my own.",
                        indonesian = "Saya sedang tinggal bersama beberapa teman sampai saya menemukan tempat tinggal sendiri."
                    ),
                    LessonExample(
                        english = "My parents live in London. They have lived there all their lives.",
                        indonesian = "Orang tua saya tinggal di London. Mereka telah tinggal di sana sepanjang hidup mereka."
                    ),
                    LessonExample(
                        english = "You're working hard today. / John isn't lazy. He works hard most of the time.",
                        indonesian = "Kamu bekerja keras hari ini. / John tidak malas. Dia hampir selalu bekerja keras."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Pola Khusus: I always do vs I'm always doing",
                explanationId = "'I always do something' berarti saya melakukannya setiap kali. Sedangkan 'I'm always doing something' berarti saya melakukannya terlalu sering (sering kali bernada keluhan atau kejengkelan).",
                formulas = listOf(
                    "I always do ... = setiap saat (netral)",
                    "I'm always doing ... = terlalu sering (lebih sering dari seharusnya)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I always go to work by car.",
                        indonesian = "Saya selalu pergi bekerja naik mobil."
                    ),
                    LessonExample(
                        english = "I've lost my keys again. I'm always losing them.",
                        indonesian = "Kunci saya hilang lagi. Saya kok sering sekali menghilangkannya."
                    ),
                    LessonExample(
                        english = "Paul is never satisfied. He's always complaining.",
                        indonesian = "Paul tidak pernah puas. Dia selalu saja mengeluh."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Sekarang/sementara → Present continuous (is boiling, am living).",
            "Umum/permanen → Present simple (boils, live).",
            "He's always complaining = mengeluh terlalu sering."
        )
    )

    val unit4 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 4,
        title = "Present continuous and present simple 2",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 8–9",
        summaryId = "Mengenal stative verbs (kata kerja keadaan) yang biasanya TIDAK dipakai dalam bentuk -ing, serta perbedaan makna think, see, dan be.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Kata Kerja Keadaan (Stative Verbs)",
                explanationId = "Beberapa kata kerja menyatakan keadaan pikiran, perasaan, atau kepemilikan—bukan tindakan fisik. Kata kerja ini biasanya hanya digunakan dalam Present simple, bukan continuous.",
                formulas = listOf(
                    "Perasaan/keinginan: like, want, need, prefer",
                    "Pikiran/pengetahuan: know, realise, suppose, mean, understand, believe, remember",
                    "Lainnya: belong, fit, contain, consist, seem"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm hungry. I want something to eat.",
                        indonesian = "Saya lapar. Saya ingin sesuatu untuk dimakan. (Bukan 'I'm wanting')"
                    ),
                    LessonExample(
                        english = "Do you understand what I mean?",
                        indonesian = "Apakah kamu mengerti apa yang saya maksud?"
                    ),
                    LessonExample(
                        english = "Anna doesn't seem very happy right now.",
                        indonesian = "Anna tidak terlihat terlalu bahagia sekarang."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Perbedaan Makna Kata 'think'",
                explanationId = "Ketika 'think' berarti 'memiliki pendapat / percaya', gunakan Present simple. Ketika 'think' berarti 'mempertimbangkan / sedang memikirkan', boleh gunakan Present continuous.",
                formulas = listOf(
                    "think = berpendapat → I think Mary is Canadian. (Simple)",
                    "think = mempertimbangkan → I'm thinking about what happened. (Continuous)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I think Mary is Canadian, but I'm not sure.",
                        indonesian = "Menurut saya Mary orang Kanada, tetapi saya tidak yakin."
                    ),
                    LessonExample(
                        english = "Nicky is thinking of giving up her job.",
                        indonesian = "Nicky sedang mempertimbangkan untuk berhenti dari pekerjaannya."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Perilaku Saat Ini: he is being vs he is",
                explanationId = "Gunakan 'am/is/are being' untuk menyatakan bagaimana seseorang sedang bertindak atau bersikap pada saat tertentu saja (sementara). Untuk sifat permanen, gunakan 'am/is/are' biasa.",
                formulas = listOf(
                    "He is selfish = memang sifatnya egois",
                    "He is being selfish = sedang bersikap egois saat ini (tidak seperti biasanya)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I can't understand why he's being so selfish. He isn't usually like that.",
                        indonesian = "Saya tidak mengerti mengapa dia sedang bersikap begitu egois. Dia biasanya tidak seperti itu."
                    ),
                    LessonExample(
                        english = "Sam is ill.",
                        indonesian = "Sam sedang sakit. (Bukan 'is being ill' — untuk kondisi kesehatan/perasaan tetap pakai simple)"
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Indra (see, hear, smell, taste) & look / feel",
                explanationId = "Kata kerja indra umumnya menggunakan Present simple (sering bersama can). Namun untuk 'look' (terlihat) dan 'feel' (merasa), keduanya boleh menggunakan simple atau continuous untuk kondisi saat ini.",
                formulas = listOf(
                    "Simple: Do you see that man over there?",
                    "Fleksibel: You look well today = You're looking well today."
                ),
                examples = listOf(
                    LessonExample(
                        english = "This room smells. Let's open a window.",
                        indonesian = "Ruangan ini bau. Ayo buka jendela."
                    ),
                    LessonExample(
                        english = "How do you feel now? / How are you feeling now?",
                        indonesian = "Bagaimana perasaanmu sekarang?"
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Hindari bentuk -ing pada stative verbs (know, want, understand, believe, need).",
            "I think (pendapat) ≠ I'm thinking about (mempertimbangkan).",
            "He is being selfish = bertindak egois sementara saat ini."
        )
    )

    val unit5 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 5,
        title = "Past simple (I did)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 10–11",
        summaryId = "Digunakan untuk menceritakan tindakan atau kejadian yang sudah terjadi dan selesai sepenuhnya di masa lampau.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Kata Kerja Beraturan & Tidak Beraturan",
                explanationId = "Kata kerja beraturan (regular verbs) membentuk Past simple dengan akhiran -ed. Namun banyak kata kerja umum bersifat tidak beraturan (irregular verbs) yang harus dihafalkan bentuk V2-nya.",
                formulas = listOf(
                    "Regular: work → worked, clean → cleaned, start → started, dance → danced",
                    "Irregular: write → wrote, see → saw, go → went, shut → shut"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I worked in a travel agency before. Now I work in a department store.",
                        indonesian = "Dulu saya bekerja di biro perjalanan. Sekarang saya bekerja di toserba."
                    ),
                    LessonExample(
                        english = "We saw Alice in town a few days ago.",
                        indonesian = "Kami melihat Alice di kota beberapa hari yang lalu."
                    ),
                    LessonExample(
                        english = "The police stopped me on my way home last night.",
                        indonesian = "Polisi menghentikan saya dalam perjalanan pulang tadi malam."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Kalimat Tanya & Negatif (did / didn't)",
                explanationId = "Gunakan 'did' untuk pertanyaan dan 'didn't' untuk negatif. Setelah did/didn't, kata kerja utama WAJIB kembali ke bentuk dasar (V1, bukan V2).",
                formulas = listOf(
                    "(?) Did + Subjek + V1?",
                    "(−) Subjek + didn't + V1"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Did you go out last night? — Yes, I went to the cinema, but I didn't enjoy the film much.",
                        indonesian = "Apakah kamu keluar tadi malam? — Ya, saya pergi ke bioskop, tetapi saya tidak begitu menikmati filmnya."
                    ),
                    LessonExample(
                        english = "What did you do at the weekend?",
                        indonesian = "Apa yang kamu lakukan akhir pekan lalu?"
                    )
                ),
                noteId = "Hati-hati: 'do' juga bisa menjadi kata kerja utama → What did you do? (bukan 'What did you?')."
            ),
            LessonSection(
                code = "C",
                heading = "Past Simple dari 'be' (was / were)",
                explanationId = "Untuk kata kerja 'be', bentuk lampaunya adalah was (I/he/she/it) dan were (we/you/they). Kita TIDAK memakai did/didn't bersama was/were.",
                formulas = listOf(
                    "(+) I/he/she/it + was  |  we/you/they + were",
                    "(−) wasn't / weren't   |   (?) Was/Were + Subjek ...?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I was annoyed because they were late.",
                        indonesian = "Saya kesal karena mereka terlambat."
                    ),
                    LessonExample(
                        english = "Was the weather good when you were on holiday?",
                        indonesian = "Apakah cuacanya bagus saat kamu sedang berlibur?"
                    ),
                    LessonExample(
                        english = "They weren't able to come because they were so busy.",
                        indonesian = "Mereka tidak bisa datang karena sangat sibuk."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Gunakan V2 hanya di kalimat positif Past simple.",
            "Setelah did/didn't selalu pakai V1 (contoh: I didn't go, bukan I didn't went).",
            "Untuk was/were, langsung balik posisi saat bertanya tanpa did."
        )
    )

    val unit6 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 6,
        title = "Past continuous (I was doing)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 12–13",
        summaryId = "Digunakan untuk menyatakan bahwa seseorang sedang berada di tengah-tengah suatu kegiatan pada waktu tertentu di masa lampau.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Bentuk & Rumus Past Continuous",
                explanationId = "Past continuous dibentuk dengan was/were + V-ing. Tindakan itu sudah dimulai sebelum waktu tertentu di masa lalu dan belum selesai pada saat itu.",
                formulas = listOf(
                    "(+) I/he/she/it + was + V-ing  |  we/you/they + were + V-ing",
                    "(−) Subjek + wasn't / weren't + V-ing",
                    "(?) Was / Were + Subjek + V-ing?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "This time last year I was living in Hong Kong.",
                        indonesian = "Waktu seperti ini tahun lalu, saya sedang tinggal di Hong Kong."
                    ),
                    LessonExample(
                        english = "What were you doing at 10 o'clock last night?",
                        indonesian = "Apa yang sedang kamu lakukan pukul 10 tadi malam?"
                    ),
                    LessonExample(
                        english = "I waved to Helen, but she wasn't looking.",
                        indonesian = "Saya melambaikan tangan kepada Helen, tetapi dia tidak sedang melihat."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Past Continuous vs Past Simple (Sedang vs Selesai)",
                explanationId = "'I was doing' berarti masih di tengah proses (belum selesai). 'I did' berarti tindakan itu sudah tuntas dari awal hingga akhir.",
                formulas = listOf(
                    "I was doing = sedang berlangsung di masa lalu",
                    "I did = kejadian selesai di masa lalu"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I was walking home when I met Dan.",
                        indonesian = "Saya sedang berjalan pulang ketika saya bertemu Dan."
                    ),
                    LessonExample(
                        english = "I walked home after the party last night.",
                        indonesian = "Saya berjalan pulang setelah pesta tadi malam. (Sampai rumah / tuntas)"
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Dua Kejadian: Satu Menyela yang Lain",
                explanationId = "Seringkali Past continuous dan Past simple dipakai bersamaan: kegiatan yang lebih panjang sedang berlangsung (Past continuous), lalu ada kejadian singkat yang terjadi di tengahnya (Past simple).",
                formulas = listOf(
                    "While / As + Past Continuous, Past Simple",
                    "Past Continuous + when + Past Simple"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Matt phoned while we were having dinner.",
                        indonesian = "Matt menelepon saat kami sedang makan malam."
                    ),
                    LessonExample(
                        english = "It was raining when I got up.",
                        indonesian = "Hari sedang hujan ketika saya bangun tidur."
                    ),
                    LessonExample(
                        english = "I hurt my back while I was working in the garden.",
                        indonesian = "Punggung saya cedera saat saya sedang bekerja di kebun."
                    )
                ),
                noteId = "Catatan: Beberapa kata kerja seperti know dan want tidak dipakai di Past continuous (gunakan 'We were good friends, we knew each other well')."
            )
        ),
        keyTakeaways = listOf(
            "Gunakan was/were + V-ing untuk aktivitas yang sedang berjalan di masa lalu.",
            "Kombinasi klasik: kegiatan panjang (was/were V-ing) + interupsi singkat (V2).",
            "Gunakan 'while' sebelum Past continuous dan 'when' sebelum Past simple."
        )
    )
}
