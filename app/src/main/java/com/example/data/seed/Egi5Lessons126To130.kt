package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons126To130 {

    val unit126 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 126,
        title = "to, at, in and into",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 252–253 & kunci hlm. 363",
        summaryId = "Memahami perbedaan preposisi arah/pergerakan 'to' vs posisi diam 'in/at', perbedaan 'get to' vs 'arrive in/at' (bukan 'arrive to'), penggunaan 'home' tanpa preposisi untuk pergerakan, serta 'into' / 'out of' dibandingkan 'get on' / 'get off'.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "to (arah tujuan pergerakan) vs in / at (posisi diam)",
                explanationId = "Gunakan 'to' untuk menyatakan arah atau tujuan pergerakan (go, come, return, travel, welcome, trip, on my way, dll.). Sebaliknya, gunakan 'in' atau 'at' ketika membicarakan posisi diam di suatu tempat.",
                formulas = listOf(
                    "Gerakan / arah (to)   →  go to China, go back to Italy, return to London, go to work, go to a party, be taken to hospital, Welcome to ..., a trip to Paris, on my way to ...",
                    "Posisi diam (in / at) →  live in France, see you at the party, leave luggage at the station",
                    "Pengalaman berkunjung →  I've been to Italy four times. / Have you ever been to Canada?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "They are going to France. / They live in France.",
                        indonesian = "Mereka akan pergi ke Prancis. / Mereka tinggal di Prancis."
                    ),
                    LessonExample(
                        english = "Can you come to the party? / I'll see you at the party.",
                        indonesian = "Bisakah kamu datang ke pesta? / Sampai jumpa di pesta."
                    ),
                    LessonExample(
                        english = "We left our luggage at the station.",
                        indonesian = "Kami meninggalkan barang bawaan kami di stasiun."
                    ),
                    LessonExample(
                        english = "Have you ever been to Canada?",
                        indonesian = "Apakah kamu pernah pergi ke Kanada?"
                    ),
                    LessonExample(
                        english = "Welcome to the hotel. / Welcome to our country!",
                        indonesian = "Selamat datang di hotel. / Selamat datang di negara kami!"
                    ),
                    LessonExample(
                        english = "Marcel has just returned to France after two years in Brazil.",
                        indonesian = "Marcel baru saja kembali ke Prancis setelah dua tahun di Brasil."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "get to vs arrive in / arrive at",
                explanationId = "Gunakan 'get to' untuk semua jenis tujuan (kota, negara, gedung, acara). Untuk kata kerja 'arrive', JANGAN gunakan 'to' — gunakan 'arrive in' untuk kota/negara, dan 'arrive at' untuk bangunan, stasiun, bandara, atau acara.",
                formulas = listOf(
                    "get to + tempat / acara          →  get to the hotel, get to the party",
                    "arrive in + kota / negara        →  arrive in Madrid, arrive in Spain, arrived in Barcelona",
                    "arrive at + bangunan / acara     →  arrive at the hotel, arrive at the airport, arrive at work",
                    "✗  arrive to ...                 (SALAH)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "They arrived in Barcelona a few days ago.",
                        indonesian = "Mereka tiba di Barcelona beberapa hari yang lalu."
                    ),
                    LessonExample(
                        english = "What time do you usually arrive at work?",
                        indonesian = "Jam berapa kamu biasanya tiba di tempat kerja?"
                    ),
                    LessonExample(
                        english = "What time did you get to the hotel?",
                        indonesian = "Jam berapa kamu sampai di hotel?"
                    )
                ),
                noteId = "Hati-hati: jangan pernah menulis 'arrive to Barcelona' atau 'arrive to work'."
            ),
            LessonSection(
                code = "C",
                heading = "home tanpa preposisi untuk pergerakan",
                explanationId = "Jangan gunakan 'to' sebelum 'home' pada kalimat pergerakan atau kedatangan.",
                formulas = listOf(
                    "✓  go home / come home / get home / arrive home / on the way home",
                    "✗  go to home / arrive to home"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm tired. Let's go home.",
                        indonesian = "Saya lelah. Mari kita pulang."
                    ),
                    LessonExample(
                        english = "I met an old friend on the way home.",
                        indonesian = "Saya bertemu teman lama dalam perjalanan pulang."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "into vs out of (dan get on / get off)",
                explanationId = "Gunakan 'into' untuk gerakan masuk ke dalam suatu ruang, air, atau mobil; lawannya adalah 'out of' (keluar dari). Untuk bus, kereta, dan pesawat, gunakan 'get on' (naik) dan 'get off' (turun).",
                formulas = listOf(
                    "Masuk / keluar ruang & mobil   →  go into the room, get into / in the car, get out of the car",
                    "Naik / turun bus, kereta, pesawat  →  get on the bus / train / plane   |   get off the bus / train / plane"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The Amazon flows into the Atlantic Ocean.",
                        indonesian = "Sungai Amazon bermuara ke Samudra Atlantik."
                    ),
                    LessonExample(
                        english = "I got on the bus.",
                        indonesian = "Saya naik ke bus."
                    ),
                    LessonExample(
                        english = "I got out of my car.",
                        indonesian = "Saya keluar dari mobil saya."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "to = arah tujuan pergerakan; in/at = posisi diam; been to = pernah berkunjung.",
            "get to + semua tempat; arrive in + kota/negara; arrive at + bangunan/acara (JANGAN arrive to).",
            "home tanpa preposisi untuk pergerakan (go home, get home, arrive home).",
            "into ↔ out of (ruang/mobil); get on ↔ get off (bus/kereta/pesawat)."
        )
    )

    val unit127 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 127,
        title = "in/on/at (other uses)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 254–255 & kunci hlm. 363",
        summaryId = "Berbagai ungkapan penting lainnya dengan 'in' (cuaca, bahasa, mata uang/satuan, emosi/pendapat), 'on' (media, terbakar, sengaja, perjalanan/liburan/mogok/diet), serta 'at' (usia, kecepatan, suhu, ketinggian).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Ungkapan dengan in",
                explanationId = "Gunakan 'in' untuk kondisi cuaca/cahaya (in the rain, in the sun, in the shade, in the dark, in bad weather, in fog), bahasa, mata uang, satuan ukur, serta beberapa frasa perasaan dan pendapat.",
                formulas = listOf(
                    "Cuaca / cahaya    →  in the rain, in the sun, in the shade, in the dark, in bad weather, in fog",
                    "Bahasa / satuan   →  in English, in Russian, in several languages, in dollars, in kilometres",
                    "Perasaan / opini  →  (be/fall) in love (with somebody), in a (good/bad) mood, in (my) opinion"
                ),
                examples = listOf(
                    LessonExample(
                        english = "They fell in love almost immediately.",
                        indonesian = "Mereka jatuh cinta hampir seketika."
                    ),
                    LessonExample(
                        english = "In my opinion the movie wasn't very good.",
                        indonesian = "Menurut pendapat saya film itu tidak terlalu bagus."
                    ),
                    LessonExample(
                        english = "The museum guidebook is available in several languages.",
                        indonesian = "Buku panduan museum tersedia dalam beberapa bahasa."
                    ),
                    LessonExample(
                        english = "We waited outside in the rain.",
                        indonesian = "Kami menunggu di luar di tengah hujan."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Ungkapan dengan on (media, kondisi, & sikap)",
                explanationId = "Gunakan 'on' untuk media/komunikasi (TV, radio, telepon), sesuatu yang terbakar (on fire), kesengajaan (on purpose), serta makna 'secara keseluruhan' (on the whole).",
                formulas = listOf(
                    "Media / komunikasi  →  on TV / on television, on the radio, on the phone",
                    "Kondisi / sikap     →  on fire, on purpose (= sengaja), on the whole (= secara keseluruhan)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "He spends most of his time talking on the phone.",
                        indonesian = "Dia menghabiskan sebagian besar waktunya berbicara di telepon."
                    ),
                    LessonExample(
                        english = "I didn't do it on purpose.",
                        indonesian = "Saya tidak melakukannya dengan sengaja."
                    ),
                    LessonExample(
                        english = "On the whole, I enjoyed the trip.",
                        indonesian = "Secara keseluruhan, saya menikmati perjalanannya."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Ungkapan dengan on (perjalanan, kerja, mogok, diet)",
                explanationId = "Gunakan 'on' untuk status perjalanan atau kondisi tertentu seperti liburan, perjalanan bisnis, pemogokan, dan sedang diet. Bandingkan dengan 'go somewhere for a holiday'.",
                formulas = listOf(
                    "on holiday / on vacation   |   on a trip / on a tour / on a cruise",
                    "on business   |   on strike   |   on a diet",
                    "Bandingkan:  be/go on holiday   vs   go somewhere for a holiday"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Workers at the company have gone on strike.",
                        indonesian = "Para pekerja di perusahaan itu melakukan mogok kerja."
                    ),
                    LessonExample(
                        english = "I'm going on business to Tokyo next week.",
                        indonesian = "Saya akan pergi dinas ke Tokyo minggu depan."
                    ),
                    LessonExample(
                        english = "We went to Spain for a holiday.",
                        indonesian = "Kami pergi ke Spanyol untuk berlibur."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "at untuk usia, kecepatan, suhu, dan ketinggian",
                explanationId = "Gunakan 'at' untuk menyatakan angka tingkat pada usia, kecepatan, suhu, dan ketinggian.",
                formulas = listOf(
                    "Usia       →  at the age of 16 / at 16",
                    "Kecepatan  →  at 120 miles an hour",
                    "Suhu       →  at 100 degrees Celsius",
                    "Ketinggian →  at an altitude of 9,000 metres"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Water boils at 100 degrees Celsius.",
                        indonesian = "Air mendidih pada suhu 100 derajat Celsius."
                    ),
                    LessonExample(
                        english = "David got married at 19.",
                        indonesian = "David menikah pada usia 19 tahun."
                    ),
                    LessonExample(
                        english = "The plane was flying at an altitude of 9,000 metres.",
                        indonesian = "Pesawat itu terbang pada ketinggian 9.000 meter."
                    )
                ),
                noteId = "Ingat: 'on purpose' (= sengaja) berlawanan dengan 'by accident / by mistake / by chance' (Unit 128)."
            )
        ),
        keyTakeaways = listOf(
            "in: cuaca/cahaya (in the rain/dark/shade), bahasa/satuan (in English/dollars), in love, in a mood, in my opinion.",
            "on: on TV/the radio/the phone, on fire, on purpose, on the whole, on holiday/business/strike/a diet.",
            "at: usia (at 19), kecepatan (at 120 miles an hour), suhu (at 100 degrees Celsius), ketinggian (at an altitude of ...)."
        )
    )

    val unit128 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 128,
        title = "by",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 256–257 & kunci hlm. 364",
        summaryId = "Beragam fungsi preposisi 'by': ketidaksengajaan (by mistake/accident/chance), moda transportasi & cara (by car/bus/card vs in my car/on the bus/on foot), pelaku dalam kalimat pasif & pencipta karya (by vs with), posisi di sebelah (next to), serta selisih jumlah/ukuran.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "by mistake / by accident / by chance",
                explanationId = "Gunakan 'by' tanpa 'a' atau 'the' untuk menyatakan sesuatu terjadi secara tidak sengaja atau kebetulan. Lawannya adalah 'on purpose' (sengaja).",
                formulas = listOf(
                    "by mistake / by accident / by chance   (tanpa a/the)",
                    "Lawan:  on purpose (= dengan sengaja)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I took your umbrella by mistake.",
                        indonesian = "Saya mengambil payungmu secara tidak sengaja."
                    ),
                    LessonExample(
                        english = "Some things happen by chance.",
                        indonesian = "Beberapa hal terjadi secara kebetulan."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "by untuk transportasi & cara (vs in/on/with)",
                explanationId = "Gunakan 'by' untuk moda transportasi secara umum (tanpa kata penentu) dan cara melakukan sesuatu (by post, by card, by cheque, by hand). Pengecualian penting: 'pay cash / in cash' dan 'on foot'. JANGAN pakai 'by' bila ada kata penentu seperti 'my', 'the', 'a', atau nama pemilik ('Sarah's').",
                formulas = listOf(
                    "✓  by car / train / plane / boat / ship / bus / bike / post / card / cheque / hand",
                    "Pengecualian:  pay cash / pay in cash   |   on foot (berjalan kaki)",
                    "✗  by my car / by the bus   →   ✓  in my car / in a taxi / on the train / on the bus / on my bike"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Jess usually goes to work by bus. I saw Jane this morning. She was on the bus.",
                        indonesian = "Jess biasanya pergi kerja naik bus. Saya melihat Jane pagi ini. Dia sedang berada di dalam bus."
                    ),
                    LessonExample(
                        english = "Did you come here in Sarah's car or yours?",
                        indonesian = "Apakah kamu datang ke sini naik mobil Sarah atau mobilmu?"
                    ),
                    LessonExample(
                        english = "He goes everywhere by bike or on foot.",
                        indonesian = "Dia pergi ke mana-mana dengan sepeda atau berjalan kaki."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "by dalam kalimat pasif & pencipta karya (by vs with)",
                explanationId = "Gunakan 'by' untuk menyebutkan pelaku dalam kalimat pasif atau pencipta karya seni/sastra. Bandingkan 'by' (pelaku/aktor) dengan 'with' (alat yang digunakan).",
                formulas = listOf(
                    "Pelaku / pencipta  →  bitten by a dog, a play by Shakespeare, a painting by Rembrandt",
                    "by (pelaku) vs with (alat)  →  opened by somebody with a key"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The door must have been opened by somebody with a key.",
                        indonesian = "Pintu itu pasti telah dibuka oleh seseorang menggunakan kunci."
                    ),
                    LessonExample(
                        english = "We managed to put the fire out with a fire extinguisher.",
                        indonesian = "Kami berhasil memadamkan api dengan alat pemadam kebakaran."
                    ),
                    LessonExample(
                        english = "Have you read any plays by Shakespeare?",
                        indonesian = "Apakah kamu pernah membaca karya drama Shakespeare?"
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "by (= di sebelah / next to)",
                explanationId = "'by' juga berarti 'di sebelah' atau 'di dekat' (sama dengan 'beside' atau 'next to').",
                formulas = listOf(
                    "by = beside / next to   →   by the door, sit by me"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The light switch is by the door.",
                        indonesian = "Sakelar lampu berada di sebelah pintu."
                    ),
                    LessonExample(
                        english = "Come and sit by me.",
                        indonesian = "Kemarilah dan duduk di sebelahku."
                    )
                )
            ),
            LessonSection(
                code = "E",
                heading = "by untuk selisih jumlah / ukuran",
                explanationId = "Gunakan 'by' setelah kata kerja seperti increase, win, lose, dll. untuk menunjukkan besarnya selisih jumlah, persentase, suara, atau jarak.",
                formulas = listOf(
                    "increase / win / drop + by + selisih  →  by ten per cent, by five metres, by two votes"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Clare's salary has increased by ten per cent.",
                        indonesian = "Gaji Clare telah naik sebesar sepuluh persen."
                    ),
                    LessonExample(
                        english = "Carl won the race by five metres.",
                        indonesian = "Carl memenangkan lomba lari itu dengan selisih lima meter."
                    ),
                    LessonExample(
                        english = "Helen won the election by two votes.",
                        indonesian = "Helen memenangkan pemilihan dengan selisih dua suara."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "by mistake, by accident, by chance (tanpa a/the); lawannya on purpose.",
            "by car/bus/train/bike/card/cheque/hand — tetapi pay in cash, on foot, in my car, on the bus.",
            "by = pelaku/pencipta (kalimat pasif); with = alat yang dipakai.",
            "by = di sebelah (next to) dan menyatakan selisih jumlah/ukuran (by ten per cent, by two votes)."
        )
    )

    val unit129 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 129,
        title = "Noun + preposition (reason for, cause of etc.)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 258–259 & kunci hlm. 364",
        summaryId = "Daftar pasangan kata benda (noun) dengan preposisi yang tepat: 'for', 'of', 'in', 'to', 'with', dan 'between' beserta contoh-contoh paling sering dipakai.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Noun + for",
                explanationId = "Gunakan 'for' setelah kata benda seperti demand, need, excuse, dan reason. Ingat: jangan menulis 'reason of'.",
                formulas = listOf(
                    "a demand for   |   a need for   |   an excuse for   |   a reason for",
                    "✗  reason of   →   ✓  reason for"
                ),
                examples = listOf(
                    LessonExample(
                        english = "There was no demand for its product.",
                        indonesian = "Tidak ada permintaan untuk produknya."
                    ),
                    LessonExample(
                        english = "Nobody knew the reason for the delay.",
                        indonesian = "Tidak ada yang tahu alasan keterlambatan itu."
                    ),
                    LessonExample(
                        english = "There has been a great demand for tickets.",
                        indonesian = "Ada permintaan yang besar untuk tiket."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Noun + of",
                explanationId = "Gunakan 'of' setelah cause, picture/photo/map/plan/drawing, serta advantage/disadvantage. Catatan: untuk struktur 'there is an advantage ... doing something', gunakan 'in' atau 'to'.",
                formulas = listOf(
                    "a cause of   |   a picture / photo / map / plan / drawing of",
                    "an advantage / disadvantage of   (tapi: there is an advantage in / to doing something)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "What was the cause of the explosion?",
                        indonesian = "Apa penyebab ledakan itu?"
                    ),
                    LessonExample(
                        english = "The cause of the explosion is unknown.",
                        indonesian = "Penyebab ledakan itu tidak diketahui."
                    ),
                    LessonExample(
                        english = "The advantage of living alone is that you can do what you like.",
                        indonesian = "Keuntungan tinggal sendiri adalah kamu bisa melakukan apa yang kamu suka."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Noun + in",
                explanationId = "Kata benda yang menyatakan kenaikan atau penurunan diikuti oleh preposisi 'in'.",
                formulas = listOf(
                    "an increase in   |   a decrease in   |   a rise in   |   a fall in"
                ),
                examples = listOf(
                    LessonExample(
                        english = "There has been an increase in the number of road accidents.",
                        indonesian = "Terjadi peningkatan jumlah kecelakaan lalu lintas."
                    ),
                    LessonExample(
                        english = "There has been a big increase in the cost of living.",
                        indonesian = "Terjadi kenaikan besar pada biaya hidup."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Noun + to",
                explanationId = "Gunakan 'to' setelah kata benda berikut: damage, invitation, solution, key, answer, reply, reaction, dan attitude (boleh juga 'towards').",
                formulas = listOf(
                    "damage to   |   an invitation to   |   a solution to   |   a key to",
                    "an answer to   |   a reply to   |   a reaction to   |   an attitude to / towards"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I can't think of an answer to your question.",
                        indonesian = "Saya tidak bisa memikirkan jawaban untuk pertanyaanmu."
                    ),
                    LessonExample(
                        english = "Thank you for the invitation to your birthday party.",
                        indonesian = "Terima kasih atas undangan ke pesta ulang tahunmu."
                    ),
                    LessonExample(
                        english = "We need to find a solution to the problem.",
                        indonesian = "Kita perlu menemukan solusi untuk masalah itu."
                    )
                )
            ),
            LessonSection(
                code = "E",
                heading = "Noun + with vs between",
                explanationId = "Gunakan 'with' untuk membicarakan hubungan/kontak dengan satu pihak, dan 'between' ketika membandingkan atau menghubungkan dua hal atau dua pihak.",
                formulas = listOf(
                    "1 pihak  →  a relationship / connection / contact with somebody",
                    "2 pihak  →  a relationship / connection / difference between A and B"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Sue has a good relationship with her brother.",
                        indonesian = "Sue memiliki hubungan yang baik dengan saudara laki-lakinya."
                    ),
                    LessonExample(
                        english = "What is the difference between your job and mine?",
                        indonesian = "Apa perbedaan antara pekerjaanmu dan pekerjaanku?"
                    ),
                    LessonExample(
                        english = "There is no connection between the two crimes.",
                        indonesian = "Tidak ada hubungan antara kedua kejahatan itu."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "for: demand, need, excuse, reason (BUKAN reason of).",
            "of: cause, picture/photo/map/plan/drawing, advantage/disadvantage.",
            "in: increase, decrease, rise, fall.",
            "to: damage, invitation, solution, key, answer, reply, reaction, attitude (to/towards).",
            "with (1 pihak) vs between (2 pihak) untuk relationship, connection, contact, difference."
        )
    )

    val unit130 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 130,
        title = "Adjective + preposition 1",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 260–261 & kunci hlm. 364",
        summaryId = "Pasangan kata sifat (adjective) + preposisi untuk menilai perilaku seseorang ('of' vs 'to'), mengungkapkan emosi dan reaksi ('about', 'with ... for', 'at/by', 'with/by'), serta 'fed up/bored with', 'tired of', dan 'sorry about/for'.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Perilaku seseorang: of vs to",
                explanationId = "Gunakan 'of somebody (to do something)' untuk mengomentari tindakan seseorang. Gunakan 'to somebody' untuk menggambarkan cara seseorang bersikap terhadap orang lain.",
                formulas = listOf(
                    "nice / kind / good / generous / polite / honest / stupid / silly / careless  +  OF somebody (to do sth)",
                    "(be) nice / kind / good / generous / polite / rude / friendly / unfriendly / cruel  +  TO somebody"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It was very nice of you to help me.",
                        indonesian = "Sangat baik darimu mau membantuku."
                    ),
                    LessonExample(
                        english = "That was generous of her.",
                        indonesian = "Dia sungguh murah hati."
                    ),
                    LessonExample(
                        english = "It was careless of you to leave the car unlocked.",
                        indonesian = "Kamu ceroboh sekali meninggalkan mobil dalam keadaan tidak terkunci."
                    ),
                    LessonExample(
                        english = "They have always been very nice to me.",
                        indonesian = "Mereka selalu bersikap sangat baik kepada saya."
                    ),
                    LessonExample(
                        english = "Why are you always so rude to people?",
                        indonesian = "Mengapa kamu selalu begitu kasar kepada orang-orang?"
                    ),
                    LessonExample(
                        english = "Why were you so unfriendly to Lucy?",
                        indonesian = "Mengapa kamu begitu tidak ramah kepada Lucy?"
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Emosi & reaksi: about vs with ... for",
                explanationId = "Gunakan 'about' untuk hal/situasi yang memicu emosi (marah, kesal, cemas, gugup, bersemangat). Gunakan 'with somebody FOR doing something' ketika marah atau kesal kepada seseorang karena tindakannya. Untuk kepuasan gunakan 'with something'.",
                formulas = listOf(
                    "angry / annoyed / furious / upset  +  ABOUT something",
                    "angry / annoyed / furious / upset  +  WITH somebody  +  FOR doing something",
                    "excited / worried / nervous / happy  +  ABOUT something",
                    "pleased / satisfied / happy / delighted / disappointed  +  WITH something"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Are you annoyed with me for being late?",
                        indonesian = "Apakah kamu kesal kepadaku karena aku terlambat?"
                    ),
                    LessonExample(
                        english = "Are you nervous about the exam?",
                        indonesian = "Apakah kamu gugup menghadapi ujiannya?"
                    ),
                    LessonExample(
                        english = "Why are you angry with me?",
                        indonesian = "Mengapa kamu marah kepadaku?"
                    ),
                    LessonExample(
                        english = "Our neighbours were furious with us for making so much noise.",
                        indonesian = "Tetangga kami sangat marah kepada kami karena membuat begitu banyak kebisingan."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Terkejut & terkesan: at/by vs with/by",
                explanationId = "Untuk perasaan terkejut atau kaget gunakan 'at' atau 'by'. Untuk perasaan terkesan gunakan 'with' atau 'by'.",
                formulas = listOf(
                    "surprised / shocked / amazed / astonished / upset  +  AT / BY something",
                    "impressed  +  WITH / BY somebody / something"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I wasn't impressed with/by the service.",
                        indonesian = "Saya tidak terkesan dengan pelayanannya."
                    ),
                    LessonExample(
                        english = "Everybody was shocked at/by the news.",
                        indonesian = "Semua orang terkejut dengan berita itu."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "fed up / bored with, tired of, & sorry about / for",
                explanationId = "Perhatikan pasangan tetap: 'fed up / bored with', tetapi 'tired of'. Untuk 'sorry', gunakan 'about' untuk situasi, 'for/about' untuk tindakan sendiri, dan 'feel/be sorry for somebody' untuk rasa kasihan.",
                formulas = listOf(
                    "fed up / bored  +  WITH something   |   tired  +  OF something",
                    "sorry ABOUT + situasi",
                    "sorry FOR / ABOUT + tindakan sendiri (I'm sorry for shouting at you)",
                    "feel / be sorry FOR somebody (= merasa kasihan)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm tired of doing the same thing every day.",
                        indonesian = "Saya lelah/bosan melakukan hal yang sama setiap hari."
                    ),
                    LessonExample(
                        english = "I'm sorry for shouting at you.",
                        indonesian = "Saya minta maaf karena telah membentakmu."
                    ),
                    LessonExample(
                        english = "I feel sorry for Mark.",
                        indonesian = "Saya merasa kasihan kepada Mark."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "OF somebody (to do sth) untuk menilai tindakan; TO somebody untuk sikap terhadap orang lain.",
            "angry/annoyed/furious ABOUT something, tetapi WITH somebody FOR doing something.",
            "excited/worried/nervous ABOUT; pleased/satisfied/delighted/disappointed WITH.",
            "surprised/shocked/amazed AT/BY; impressed WITH/BY; fed up/bored WITH; tired OF.",
            "sorry ABOUT (situasi), sorry FOR/ABOUT (tindakan sendiri), feel sorry FOR (kasihan)."
        )
    )
}
