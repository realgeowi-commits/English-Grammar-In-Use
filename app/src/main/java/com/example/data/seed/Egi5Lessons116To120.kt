package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons116To120 {

    val unit116 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 116,
        title = "as (as I walked ... / as I was ... etc.)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 232–233 & kunci hlm. 361",
        summaryId = "Memahami dua makna utama kata hubung 'as': pertama untuk dua kejadian yang berlangsung bersamaan (dibandingkan dengan 'when'), dan kedua untuk menyatakan alasan (= karena / because / since).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "as (= pada saat yang bersamaan dengan)",
                explanationId = "Gunakan 'as' ketika dua hal terjadi pada saat yang bersamaan ('sambil' / 'sewaktu' / 'ketika'). Gunakan 'just as' untuk dua aksi yang terjadi tepat di detik yang sama. Kita juga memakai 'as' ketika satu situasi berkembang secara bertahap seiring waktu (As the day went on...).",
                formulas = listOf(
                    "as + Subject + Verb,  Subject + Verb   (dua kejadian bersamaan)",
                    "just as + Subject + Verb  →  tepat pada saat ...",
                    "Perubahan bertahap        →  As the day went on, the weather got worse."
                ),
                examples = listOf(
                    LessonExample(
                        english = "We all waved goodbye to Liz as she drove away.",
                        indonesian = "Kami semua melambaikan tangan perpisahan kepada Liz saat dia menyetir pergi."
                    ),
                    LessonExample(
                        english = "Kate slipped as she was getting off the bus.",
                        indonesian = "Kate terpeleset ketika dia sedang turun dari bus."
                    ),
                    LessonExample(
                        english = "Just as I sat down, the doorbell rang.",
                        indonesian = "Tepat saat saya duduk, bel pintu berbunyi."
                    ),
                    LessonExample(
                        english = "As the day went on, the weather got worse.",
                        indonesian = "Seiring berjalannya hari, cuacanya semakin memburuk."
                    ),
                    LessonExample(
                        english = "I burnt myself as I was taking a hot dish out of the oven.",
                        indonesian = "Saya terbakar saat sedang mengeluarkan piring panas dari oven."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Perbandingan: as vs when",
                explanationId = "Gunakan 'as' HANYA jika dua kejadian terjadi bersamaan. Jika satu kejadian terjadi SETELAH kejadian lainnya, gunakan 'when' (BUKAN 'as'). Untuk membicarakan periode hidup atau masa tertentu (seperti 'ketika masih kecil' atau 'saat di London'), juga gunakan 'when' (bukan 'as').",
                formulas = listOf(
                    "Bersamaan (as / when)     →  As I drove home, I listened to music.",
                    "Berurutan (hanya when)    →  ✓  When I got home, I had something to eat.   ✗  As I got home...",
                    "Periode hidup (hanya when)→  ✓  When I was a child / when I was in London."
                ),
                examples = listOf(
                    LessonExample(
                        english = "As I drove home, I listened to music.",
                        indonesian = "Sambil menyetir pulang, saya mendengarkan musik."
                    ),
                    LessonExample(
                        english = "When I got home, I had something to eat.",
                        indonesian = "Ketika saya sampai di rumah, saya makan sesuatu."
                    ),
                    LessonExample(
                        english = "Julia got married when she was 22.",
                        indonesian = "Julia menikah ketika dia berusia 22 tahun."
                    ),
                    LessonExample(
                        english = "I lost my phone when I was in London.",
                        indonesian = "Saya kehilangan ponsel saya saat saya berada di London."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "as (= karena / because / since)",
                explanationId = "'as' juga berarti 'karena', mirip dengan 'since' atau 'because', terutama ketika alasannya diletakkan di awal kalimat atau sudah jelas dari konteks.",
                formulas = listOf(
                    "As + alasan,  hasil",
                    "hasil  as + alasan"
                ),
                examples = listOf(
                    LessonExample(
                        english = "As I was hungry, I decided to find somewhere to eat.",
                        indonesian = "Karena saya lapar, saya memutuskan untuk mencari tempat makan."
                    ),
                    LessonExample(
                        english = "As it's late and we're tired, let's get a taxi home.",
                        indonesian = "Karena sudah larut dan kami lelah, mari kita naik taksi pulang."
                    ),
                    LessonExample(
                        english = "As today is a public holiday, all government offices are shut.",
                        indonesian = "Karena hari ini hari libur nasional, semua kantor pemerintah tutup."
                    ),
                    LessonExample(
                        english = "We can walk to the hotel as it isn't far from here.",
                        indonesian = "Kita bisa berjalan kaki ke hotel karena tidak jauh dari sini."
                    )
                ),
                noteId = "Hati-hati: jangan gunakan 'as' untuk periode usia/tempat tinggal ('when I was a child', 'when I was in London')."
            )
        ),
        keyTakeaways = listOf(
            "'as' = bersamaan dengan (just as = tepat saat) dan juga untuk perubahan bertahap.",
            "Gunakan 'when' (BUKAN 'as') jika satu kejadian mengikuti kejadian lain atau untuk periode hidup/usia.",
            "'as' juga berarti 'karena' (mirip 'because' dan 'since')."
        )
    )

    val unit117 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 117,
        title = "like and as",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 234–235 & kunci hlm. 361",
        summaryId = "Membedakan penggunaan 'like' (sebagai preposisi + noun/pronoun/-ing dan contoh 'such as'), 'as' (sebagai kata hubung + subject + verb dan ungkapan tetap), serta perbedaan penting 'as + noun' (peran nyata) vs 'like + noun' (perumpamaan).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "like sebagai Preposisi (= mirip / seperti / misalnya)",
                explanationId = "Gunakan 'like' (BUKAN 'as') sebelum kata benda (noun), kata ganti (pronoun), atau bentuk -ing untuk membandingkan kemiripan. 'like' juga dapat berarti 'seperti / misalnya' (sama dengan 'such as').",
                formulas = listOf(
                    "✓  like + noun / pronoun / -ing   ✗  as + noun (untuk kemiripan)",
                    "like / such as + contoh  →  water sports, like / such as surfing"
                ),
                examples = listOf(
                    LessonExample(
                        english = "What a beautiful house! It's like a palace.",
                        indonesian = "Betapa indahnya rumah itu! Rumahnya seperti istana."
                    ),
                    LessonExample(
                        english = "It's like walking on ice.",
                        indonesian = "Rasanya seperti berjalan di atas es."
                    ),
                    LessonExample(
                        english = "I hate weather like this.",
                        indonesian = "Saya benci cuaca seperti ini."
                    ),
                    LessonExample(
                        english = "I enjoy water sports, like / such as surfing.",
                        indonesian = "Saya suka olahraga air, seperti selancar."
                    ),
                    LessonExample(
                        english = "Do you think James looks like his father?",
                        indonesian = "Apakah menurutmu James mirip ayahnya?"
                    ),
                    LessonExample(
                        english = "Talking to you is like talking to the wall.",
                        indonesian = "Berbicara denganmu seperti berbicara dengan tembok."
                    ),
                    LessonExample(
                        english = "She swims like a fish.",
                        indonesian = "Dia berenang seperti ikan."
                    ),
                    LessonExample(
                        english = "This tea is awful. It tastes like water.",
                        indonesian = "Teh ini tidak enak sekali. Rasanya seperti air putih."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "as sebagai Kata Hubung (+ Subject + Verb)",
                explanationId = "Gunakan 'as' sebelum klausa lengkap (subject + verb) untuk menyatakan 'sebagaimana' atau 'sesuai dengan cara'. Dalam percakapan sehari-hari, 'like' juga sering dipakai sebelum klausa, tetapi wajib memakai 'like' jika diikuti 'this / that' ('like this').",
                formulas = listOf(
                    "as + Subject + Verb  (I left everything as it was.)",
                    "Wajib:  ✓  like this / like that    ✗  as this"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I left everything as it was.",
                        indonesian = "Saya meninggalkan semuanya sebagaimana adanya."
                    ),
                    LessonExample(
                        english = "You should have done it as I showed you. (atau: like I showed you)",
                        indonesian = "Kamu seharusnya melakukannya seperti yang saya tunjukkan."
                    ),
                    LessonExample(
                        english = "You should have done it like this.",
                        indonesian = "Kamu seharusnya melakukannya seperti ini."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Ungkapan Tetap dengan 'as'",
                explanationId = "Beberapa ungkapan umum dalam bahasa Inggris selalu menggunakan 'as' (bukan 'like'): as usual, as always, the same as, as you know, as I said, dan as she expected.",
                formulas = listOf(
                    "as usual  |  as always  |  the same as",
                    "as you know  |  as I said  |  as she expected"
                ),
                examples = listOf(
                    LessonExample(
                        english = "As usual, you're late.",
                        indonesian = "Seperti biasa, kamu terlambat."
                    ),
                    LessonExample(
                        english = "Your bag is the same as mine.",
                        indonesian = "Tasmu sama dengan tasku."
                    ),
                    LessonExample(
                        english = "As you know, it's Tom's birthday tomorrow.",
                        indonesian = "Seperti yang kamu tahu, besok ulang tahun Tom."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Perbedaan: as + noun (Peran Nyata) vs like + noun (Perumpamaan)",
                explanationId = "Gunakan 'as + noun' untuk menyatakan profesi, fungsi, atau peran yang SEBENARNYA. Gunakan 'like + noun' hanya untuk perumpamaan atau kemiripan (bukan peran nyata).",
                formulas = listOf(
                    "as + noun    →  pekerjaan / peran / fungsi nyata",
                    "like + noun  →  mirip / seolah-olah seperti (perumpamaan)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "As a taxi driver, I spend most of my working life in a car.",
                        indonesian = "Sebagai seorang sopir taksi, saya menghabiskan sebagian besar waktu kerja saya di mobil. (Memang sopir taksi.)"
                    ),
                    LessonExample(
                        english = "Everyone in the family wants me to drive them. I'm like a taxi driver.",
                        indonesian = "Semua orang di keluarga ingin saya mengantar mereka. Saya seperti sopir taksi. (Hanya perumpamaan.)"
                    ),
                    LessonExample(
                        english = "Hannah has been working as a waitress for the last two months.",
                        indonesian = "Hannah telah bekerja sebagai pelayan selama dua bulan terakhir."
                    ),
                    LessonExample(
                        english = "Right now I'm working in a shop. It's OK as a temporary job.",
                        indonesian = "Sekarang saya bekerja di toko. Itu cukup baik sebagai pekerjaan sementara."
                    )
                ),
                noteId = "Ingat: 'work as a waitress' (peran nyata), 'swim like a fish' (perumpamaan), 'the same as' (ungkapan tetap)."
            )
        ),
        keyTakeaways = listOf(
            "Gunakan 'like' + noun / pronoun / -ing untuk kemiripan (like a palace, like walking on ice) dan untuk memberi contoh (such as).",
            "Gunakan 'as' + subject + verb (as I showed you) serta ungkapan tetap (as usual, the same as, as you know).",
            "Bedakan peran nyata ('as a taxi driver') vs perumpamaan ('like a taxi driver')."
        )
    )

    val unit118 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 118,
        title = "like / as if",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 236–237 & kunci hlm. 361–362",
        summaryId = "Memahami penggunaan like, as if, dan as though (+ subject + verb) untuk menyatakan 'seolah-olah / kelihatannya', perbandingan dengan 'look + adjective', serta aturan bentuk lampau (were / was) untuk situasi sekarang yang tidak nyata.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "like / as if / as though + Subject + Verb (= kelihatannya / seolah-olah)",
                explanationId = "Kita menggunakan 'like', 'as if', atau 'as though' diikuti klausa (subject + verb) untuk menggambarkan bagaimana sesuatu terlihat, terdengar, atau terasa ('kelihatannya ...' / 'seolah-olah ...').",
                formulas = listOf(
                    "look / sound / feel + like / as if / as though + Subject + Verb",
                    "He ran like / as if / as though he was running for his life."
                ),
                examples = listOf(
                    LessonExample(
                        english = "That house looks like it's going to fall down. / That house looks as if it's going to fall down.",
                        indonesian = "Rumah itu kelihatannya akan roboh."
                    ),
                    LessonExample(
                        english = "It sounds like they're having a party. / It sounds as if they're having a party.",
                        indonesian = "Kedengarannya seperti mereka sedang berpesta."
                    ),
                    LessonExample(
                        english = "He ran like he was running for his life. / He ran as if he was running for his life.",
                        indonesian = "Dia berlari seolah-olah sedang berlari menyelamatkan nyawanya."
                    ),
                    LessonExample(
                        english = "You look as if you've seen a ghost.",
                        indonesian = "Kamu kelihatan seperti habis melihat hantu."
                    ),
                    LessonExample(
                        english = "It looks like it's going to rain.",
                        indonesian = "Kelihatannya akan turun hujan."
                    ),
                    LessonExample(
                        english = "It sounds like they're having an argument.",
                        indonesian = "Kedengarannya mereka sedang bertengkar."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Perbandingan: look + adjective vs look like / as if + subject + verb",
                explanationId = "Jika diikuti langsung oleh kata sifat (adjective), cukup gunakan 'look / sound / feel + adjective'. Jika diikuti klausa lengkap (subject + verb), gunakan 'look like / as if / as though + subject + verb'.",
                formulas = listOf(
                    "Adjective       →  You look tired.",
                    "Subject + Verb  →  You look like / as if you haven't slept."
                ),
                examples = listOf(
                    LessonExample(
                        english = "You look tired.",
                        indonesian = "Kamu kelihatan lelah."
                    ),
                    LessonExample(
                        english = "You look like / as if you haven't slept.",
                        indonesian = "Kamu kelihatan seperti belum tidur."
                    ),
                    LessonExample(
                        english = "Mark looks very tired. He looks as if he needs a good rest.",
                        indonesian = "Mark kelihatan sangat lelah. Dia kelihatan seperti butuh istirahat yang cukup."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "as if / as though + Past untuk Situasi Sekarang yang Tidak Nyata",
                explanationId = "Untuk membicarakan situasi sekarang yang TIDAK nyata atau hanya khayalan/kesan palsu, kita menggunakan 'as if / as though + past simple' (gunakan 'were' atau 'was' untuk subjek I/he/she/it). JANGAN gunakan 'like' dalam struktur tidak nyata ini.",
                formulas = listOf(
                    "✓  as if / as though + Past Simple (were / was / knew)   →  tidak nyata",
                    "✗  like + he knew everything   ✓  as if he knew everything",
                    "He talks as if he knew everything.  (kenyataannya: dia tidak tahu segalanya)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "He talks as if he knew everything.",
                        indonesian = "Dia berbicara seolah-olah dia tahu segalanya."
                    ),
                    LessonExample(
                        english = "They treat me as if I were/was their own son.",
                        indonesian = "Mereka memperlakukan saya seolah-olah saya adalah putra mereka sendiri."
                    ),
                    LessonExample(
                        english = "Andy is a terrible driver. He drives as if he were the only driver on the road.",
                        indonesian = "Andy pengemudi yang buruk. Dia menyetir seolah-olah dia satu-satunya pengemudi di jalan."
                    ),
                    LessonExample(
                        english = "Please don't talk to me as if I were/was a child.",
                        indonesian = "Tolong jangan berbicara kepada saya seolah-olah saya anak kecil."
                    )
                ),
                noteId = "'were' lebih formal dan sangat umum setelah 'as if / as though' untuk situasi yang tidak nyata (I were, he were)."
            )
        ),
        keyTakeaways = listOf(
            "Gunakan 'like / as if / as though + subject + verb' untuk kesan ('kelihatannya / kedengarannya / seolah-olah').",
            "Gunakan 'look + adjective' tanpa 'like/as if' jika hanya diikuti kata sifat (You look tired).",
            "Untuk situasi sekarang yang tidak nyata, pakai 'as if / as though + past (were/was)' dan JANGAN pakai 'like'."
        )
    )

    val unit119 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 119,
        title = "during / for / while",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 238–239 & kunci hlm. 362",
        summaryId = "Membedakan secara tepat penggunaan 'during + noun' (kapan terjadi selama suatu periode), 'for + duration' (berapa lama durasinya), dan 'while + subject + verb' (ketika / sementara dua kejadian berlangsung), termasuk aturan present simple untuk masa depan setelah 'while'.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "during + Noun vs for + Durasi Waktu",
                explanationId = "Gunakan 'during + noun' untuk menyatakan KAPAN sesuatu terjadi dalam suatu periode atau acara (during the movie, during our holiday). Gunakan 'for + periode waktu' untuk menyatakan BERAPA LAMA sesuatu berlangsung (for two hours, for three days). Jangan pernah memakai 'during two hours'.",
                formulas = listOf(
                    "during + noun (acara/periode)  →  during the movie / during our holiday",
                    "for + durasi (berapa lama)     →  for two hours / for three days",
                    "✗  during two hours    ✓  for two hours",
                    "Boleh 'in' atau 'during' untuk: the morning, the night, the summer"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I fell asleep during the movie.",
                        indonesian = "Saya tertidur selama film berlangsung."
                    ),
                    LessonExample(
                        english = "We met some nice people during our holiday.",
                        indonesian = "Kami bertemu beberapa orang yang baik selama liburan kami."
                    ),
                    LessonExample(
                        english = "We watched TV for two hours last night.",
                        indonesian = "Kami menonton TV selama dua jam tadi malam."
                    ),
                    LessonExample(
                        english = "It rained for three days without stopping.",
                        indonesian = "Hujan turun selama tiga hari tanpa berhenti."
                    ),
                    LessonExample(
                        english = "I met Sue during the interval.",
                        indonesian = "Saya bertemu Sue saat jeda istirahat."
                    ),
                    LessonExample(
                        english = "We were stuck in a traffic jam for two hours.",
                        indonesian = "Kami terjebak macet selama dua jam."
                    ),
                    LessonExample(
                        english = "I learnt a lot during the course.",
                        indonesian = "Saya belajar banyak selama kursus berlangsung."
                    ),
                    LessonExample(
                        english = "Nobody knows how many people were killed during the war.",
                        indonesian = "Tidak ada yang tahu berapa banyak orang yang tewas selama perang."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "during + Noun vs while + Subject + Verb",
                explanationId = "Perbedaannya berdasarkan struktur sesudahnya: 'during' selalu diikuti kata benda (noun), sedangkan 'while' diikuti klausa lengkap (subject + verb).",
                formulas = listOf(
                    "during + noun            →  during the movie",
                    "while + Subject + Verb   →  while I was watching TV",
                    "Masa depan:  ✓  while I'm there    ✗  while I will be there"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I fell asleep while I was watching TV.",
                        indonesian = "Saya tertidur saat saya sedang menonton TV."
                    ),
                    LessonExample(
                        english = "I met Mike while I was shopping.",
                        indonesian = "Saya bertemu Mike ketika saya sedang berbelanja."
                    ),
                    LessonExample(
                        english = "My phone rang while we were having dinner.",
                        indonesian = "Ponsel saya berdering saat kami sedang makan malam."
                    ),
                    LessonExample(
                        english = "I hope the weather will be good while I'm there.",
                        indonesian = "Saya harap cuacanya bagus selama saya berada di sana."
                    )
                ),
                noteId = "Ingat: setelah 'while' untuk membicarakan masa depan, wajib memakai present simple ('while I'm there'), bukan 'will'."
            )
        ),
        keyTakeaways = listOf(
            "'during' + noun (menjawab 'kapan?'), 'for' + durasi (menjawab 'berapa lama?'). Jangan pakai 'during two hours'.",
            "'during' diikuti noun (during the movie), sedangkan 'while' diikuti subject + verb (while I was watching TV).",
            "Setelah 'while' untuk masa depan, gunakan present simple (BUKAN 'will')."
        )
    )

    val unit120 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 120,
        title = "by and until / by the time ...",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 240–241 & kunci hlm. 362",
        summaryId = "Membedakan secara tepat 'by' (= paling lambat pada batas waktu) vs 'until / till' (= berlangsung terus sampai batas waktu), serta menguasai pola 'by the time + present/past' dan frasa 'by now / by then / by that time'.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "by (= paling lambat) vs until / till (= terus berlangsung sampai)",
                explanationId = "Gunakan 'by + waktu' untuk menyatakan suatu tindakan terjadi PALING LAMBAT pada waktu tertentu (tidak lebih lambat dari batas itu). Gunakan 'until / till' untuk menyatakan suatu situasi terus berlanjut SAMPAI batas waktu tertentu.",
                formulas = listOf(
                    "by + waktu        →  paling lambat / sebelum batas waktu (by Monday, by 5 o'clock, by now)",
                    "until/till + waktu→  terus berlangsung sampai batas waktu (until Monday, until it stops)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I sent the documents today, so they should arrive by Monday.",
                        indonesian = "Saya mengirim dokumennya hari ini, jadi seharusnya sampai paling lambat hari Senin."
                    ),
                    LessonExample(
                        english = "We have to be home by 5 o'clock.",
                        indonesian = "Kami harus sudah ada di rumah paling lambat jam 5."
                    ),
                    LessonExample(
                        english = "Where's Sarah? She should be here by now.",
                        indonesian = "Di mana Sarah? Dia seharusnya sudah ada di sini sekarang."
                    ),
                    LessonExample(
                        english = "Let's wait until it stops raining.",
                        indonesian = "Mari kita tunggu sampai hujannya berhenti."
                    ),
                    LessonExample(
                        english = "I stayed in bed until half past ten.",
                        indonesian = "Saya tetap di tempat tidur sampai jam setengah sebelas."
                    ),
                    LessonExample(
                        english = "Steve has gone away. He'll be away until Monday.",
                        indonesian = "Steve sedang pergi. Dia akan pergi sampai hari Senin."
                    ),
                    LessonExample(
                        english = "Joe will be back by Monday.",
                        indonesian = "Joe akan kembali paling lambat hari Senin."
                    ),
                    LessonExample(
                        english = "Don't pay the bill today. Wait until tomorrow.",
                        indonesian = "Jangan bayar tagihannya hari ini. Tunggu sampai besok."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "by the time ... (Masa Depan & Masa Lampau)",
                explanationId = "Pola 'by the time + subject + verb' berarti 'pada saat ... nanti / sudah'. Untuk masa depan, gunakan 'by the time + present simple' (dan klausa utama biasanya 'will have + V3'). Untuk masa lampau, gunakan 'by the time + past simple' (dan klausa utama biasanya 'had + V3').",
                formulas = listOf(
                    "Masa depan  →  By the time + Present Simple,  S + will (already) have + V3",
                    "Masa lampau →  By the time + Past Simple,     S + had (already) + V3"
                ),
                examples = listOf(
                    LessonExample(
                        english = "By the time we get to the cinema, the film will already have started.",
                        indonesian = "Pada saat kita sampai di bioskop, filmnya pasti sudah mulai."
                    ),
                    LessonExample(
                        english = "By the time she arrived, most of the other guests had left.",
                        indonesian = "Pada saat dia tiba, sebagian besar tamu lain sudah pergi."
                    ),
                    LessonExample(
                        english = "By the time I got to the station, my train had already left.",
                        indonesian = "Pada saat saya tiba di stasiun, kereta saya sudah berangkat."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "by then / by that time",
                explanationId = "Untuk merujuk kembali pada waktu yang baru saja disebutkan tanpa mengulang klausa panjang, gunakan 'by then' atau 'by that time' (= pada saat itu).",
                formulas = listOf(
                    "by then  =  by that time  (= paling lambat pada saat itu)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Karen finally got to the party at midnight, but by then most of the other guests had left.",
                        indonesian = "Karen akhirnya tiba di pesta tengah malam, tetapi pada saat itu sebagian besar tamu lain sudah pulang."
                    ),
                    LessonExample(
                        english = "'Will you still be in the office at 6.30?' 'No, I'll have gone home by then.'",
                        indonesian = "'Apakah kamu masih di kantor jam 6.30?' 'Tidak, saya pasti sudah pulang pada saat itu.'"
                    )
                ),
                noteId = "Bandingkan: 'be away until Monday' (pergi terus sampai Senin) vs 'be back by Monday' (kembali paling lambat Senin)."
            )
        ),
        keyTakeaways = listOf(
            "'by' = paling lambat pada batas waktu (by Monday, by 5 o'clock, by now); 'until / till' = terus berlangsung sampai batas waktu.",
            "Gunakan 'by the time + present simple' + 'will have V3' untuk masa depan, dan 'by the time + past simple' + 'had V3' untuk masa lampau.",
            "Gunakan 'by then' / 'by that time' untuk merujuk kembali ke waktu yang baru disebutkan."
        )
    )
}
