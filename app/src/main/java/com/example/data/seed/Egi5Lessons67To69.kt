package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons67To69 {

    val unit67 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 67,
        title = "see somebody do and see somebody doing",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 134–135 & kunci hlm. 350",
        summaryId = "Membedakan secara jelas makna kata kerja persepsi (see, hear, watch, feel, smell) yang diikuti objek + V1 (tindakan utuh dari awal hingga selesai) dibandingkan objek + verb-ing (tindakan sedang berlangsung di tengah jalan).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "see / hear somebody DO (Tindakan Utuh)",
                explanationId = "Gunakan pola 'see / hear / watch + somebody + V1 (tanpa to)' ketika kamu melihat atau mendengar KESELURUHAN tindakan dari awal sampai selesai.",
                formulas = listOf(
                    "see / hear / watch + somebody + V1   →   melihat/mendengar aksi utuh (awal → selesai)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I saw Tom get into his car and drive off.",
                        indonesian = "Saya melihat Tom masuk ke mobilnya dan pergi."
                    ),
                    LessonExample(
                        english = "He jumped over the wall and ran away. → I saw him jump over the wall and run away.",
                        indonesian = "Saya melihat dia melompati tembok dan melarikan diri."
                    ),
                    LessonExample(
                        english = "Tom doesn't have the keys. I saw him give them to Lisa.",
                        indonesian = "Tom tidak membawa kuncinya. Saya melihatnya memberikannya kepada Lisa."
                    ),
                    LessonExample(
                        english = "We heard a car stop outside our house, and then it drove off again.",
                        indonesian = "Kami mendengar sebuah mobil berhenti di luar rumah kami, lalu pergi lagi."
                    ),
                    LessonExample(
                        english = "Everybody heard the bomb explode.",
                        indonesian = "Semua orang mendengar bom itu meledak."
                    ),
                    LessonExample(
                        english = "I heard somebody slam a door in the middle of the night.",
                        indonesian = "Saya mendengar seseorang membanting pintu di tengah malam."
                    )
                ),
                noteId = "Aksi singkat atau tuntas (get into, jump, give, stop, explode, slam) hampir selalu memakai bentuk V1 tanpa 'to'."
            ),
            LessonSection(
                code = "B",
                heading = "see / hear / smell somebody DOING (Sedang Berlangsung)",
                explanationId = "Gunakan pola 'see / hear / smell / feel + somebody/something + verb-ing' ketika kamu menangkap suatu tindakan yang SEDANG berlangsung di tengah jalan (kamu tidak harus melihat awal atau akhirnya).",
                formulas = listOf(
                    "see / hear / watch / feel / smell + somebody/something + V-ing   →   aksi sedang berlangsung"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I saw Kate waiting for a bus.",
                        indonesian = "Saya melihat Kate sedang menunggu bus."
                    ),
                    LessonExample(
                        english = "Listen to the birds singing!",
                        indonesian = "Dengarkan burung-burung yang sedang bernyanyi!"
                    ),
                    LessonExample(
                        english = "Can you smell something burning?",
                        indonesian = "Bisakah kamu mencium sesuatu yang sedang terbakar?"
                    ),
                    LessonExample(
                        english = "We could smell something burning.",
                        indonesian = "Kami bisa mencium bau sesuatu yang terbakar."
                    ),
                    LessonExample(
                        english = "Listen. Can you hear a baby crying?",
                        indonesian = "Dengar. Bisakah kamu mendengar bayi yang sedang menangis?"
                    )
                ),
                noteId = "Setelah 'smell' dan 'find' (misalnya 'smell something burning'), kita hanya memakai bentuk -ing, bukan V1."
            ),
            LessonSection(
                code = "C",
                heading = "Perbandingan Cepat DO vs DOING",
                explanationId = "Terkadang kedua bentuk bisa dipakai, namun fokus maknanya berbeda: V1 menekankan peristiwa secara keseluruhan/fakta selesai, sedangkan -ing menekankan proses yang sedang terjadi saat itu.",
                formulas = listOf(
                    "I saw him cross the road.     →   dari satu sisi sampai seberang (selesai)",
                    "I saw him crossing the road.  →   saat dia sedang berada di tengah jalan"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I watched the children play in the park.",
                        indonesian = "Saya menonton anak-anak bermain di taman (sepanjang waktu bermain)."
                    ),
                    LessonExample(
                        english = "As I walked past the park, I saw the children playing.",
                        indonesian = "Saat saya berjalan melewati taman, saya melihat anak-anak sedang bermain."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "see/hear somebody DO (V1 tanpa to) = melihat/mendengar aksi utuh dari awal sampai selesai.",
            "see/hear somebody DOING (V-ing) = melihat/mendengar aksi sedang berlangsung di tengah jalan.",
            "Setelah 'smell' selalu gunakan -ing (smell something burning)."
        )
    )

    val unit68 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 68,
        title = "-ing clauses (He hurt his knee playing football.)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 136–137 & kunci hlm. 350",
        summaryId = "Menggunakan klausa -ing secara ringkas dan alami untuk dua hal yang terjadi bersamaan, tindakan yang terjadi di tengah aktivitas lain, urutan kejadian dengan Having (done) / After -ing, serta menjelaskan alasan di awal kalimat.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Dua Hal Bersamaan atau Terjadi Selama Aksi Lain",
                explanationId = "Ketika dua tindakan dilakukan oleh orang yang sama secara bersamaan, kita dapat menggabungkannya dengan klausa -ing. Jika satu hal terjadi di tengah aktivitas yang lebih panjang, klausa -ing dapat didahului 'while' atau 'when' (opsional).",
                formulas = listOf(
                    "S + V + ... + V-ing   →   dua aktivitas bersamaan",
                    "(while / when) + V-ing   →   terjadi selama aktivitas lain"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Kate is in the kitchen making coffee.",
                        indonesian = "Kate ada di dapur sedang membuat kopi."
                    ),
                    LessonExample(
                        english = "A man ran out of the house shouting.",
                        indonesian = "Seorang pria berlari keluar rumah sambil berteriak."
                    ),
                    LessonExample(
                        english = "Joe hurt his knee (while) playing football.",
                        indonesian = "Joe mencederai lututnya saat bermain sepak bola."
                    ),
                    LessonExample(
                        english = "Be careful (when) crossing the road.",
                        indonesian = "Berhati-hatilah saat menyeberang jalan."
                    ),
                    LessonExample(
                        english = "Amy was sitting in an armchair reading a book.",
                        indonesian = "Amy sedang duduk di kursi berlengan sambil membaca buku."
                    ),
                    LessonExample(
                        english = "Laura had an accident driving to work.",
                        indonesian = "Laura mengalami kecelakaan saat menyetir ke kantor."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Having (done) dan After -ing (Urutan Kejadian)",
                explanationId = "Ketika satu tindakan SELESAI lebih dulu sebelum tindakan kedua terjadi, gunakan 'Having + V3, ...' atau 'After + V-ing, ...' yang dipisahkan dengan koma.",
                formulas = listOf(
                    "Having + V3, + subjek + klausa utama",
                    "After + V-ing, + subjek + klausa utama"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Having found a hotel, we looked for somewhere to eat.",
                        indonesian = "Setelah menemukan hotel, kami mencari tempat untuk makan."
                    ),
                    LessonExample(
                        english = "Having finished her work, she went home.",
                        indonesian = "Setelah menyelesaikan pekerjaannya, dia pulang."
                    ),
                    LessonExample(
                        english = "After finishing her work, she went home.",
                        indonesian = "Setelah menyelesaikan pekerjaannya, dia pulang."
                    ),
                    LessonExample(
                        english = "Having bought our tickets, we went into the theatre.",
                        indonesian = "Setelah membeli tiket kami, kami masuk ke teater."
                    ),
                    LessonExample(
                        english = "Having spent nearly all our money, we couldn't afford to stay at a hotel.",
                        indonesian = "Karena/setelah menghabiskan hampir semua uang kami, kami tidak mampu menginap di hotel."
                    )
                ),
                noteId = "Jangan lupa tanda koma setelah klausa 'Having ...' atau 'After ...' di awal kalimat."
            ),
            LessonSection(
                code = "C",
                heading = "Klausa -ing di Awal Kalimat untuk Alasan (because)",
                explanationId = "Klausa -ing (termasuk bentuk negatif 'Not + -ing' dan 'Having + V3') juga sering diletakkan di awal kalimat dengan koma untuk menggantikan 'because ...'.",
                formulas = listOf(
                    "V-ing / Being ... , + S + V   (= because S + V)",
                    "Not + V-ing ... , + S + V      (= because S + didn't/doesn't ...)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Feeling tired, I went to bed early.",
                        indonesian = "Karena merasa lelah, saya tidur lebih awal."
                    ),
                    LessonExample(
                        english = "Being unemployed, he doesn't have much money.",
                        indonesian = "Karena menganggur, dia tidak punya banyak uang."
                    ),
                    LessonExample(
                        english = "Not having a car, she finds it difficult to get around.",
                        indonesian = "Karena tidak punya mobil, dia merasa kesulitan bepergian."
                    ),
                    LessonExample(
                        english = "Having seen the film twice, I didn't want to see it again.",
                        indonesian = "Karena sudah menonton film itu dua kali, saya tidak ingin menontonnya lagi."
                    ),
                    LessonExample(
                        english = "Thinking they might be hungry, I offered them something to eat.",
                        indonesian = "Mengira mereka mungkin lapar, saya menawari mereka sesuatu untuk dimakan."
                    ),
                    LessonExample(
                        english = "Not having a phone, I had no way of contacting anyone.",
                        indonesian = "Karena tidak punya telepon, saya tidak punya cara untuk menghubungi siapa pun."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Gunakan klausa -ing untuk dua aksi bersamaan atau yang terjadi di tengah aksi lain (while/when + -ing).",
            "Gunakan 'Having + V3, ...' atau 'After -ing, ...' untuk aksi yang selesai lebih dulu.",
            "Klausa -ing di awal kalimat (dengan koma) bisa menjelaskan alasan (= because), dengan bentuk negatif 'Not + V-ing'."
        )
    )

    val unit69 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 69,
        title = "Countable and uncountable 1",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 138–139 & kunci hlm. 350",
        summaryId = "Memahami perbedaan mendasar antara kata benda dapat dihitung (countable) dan tidak dapat dihitung (uncountable), aturan penggunaan a/an, kata takaran untuk uncountable, serta pasangan some/any/many/few vs much/little.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Countable Nouns (Dapat Dihitung)",
                explanationId = "Kata benda countable memiliki bentuk tunggal dan jamak (banana / bananas, car / cars, accident / accidents). Jika berbentuk TUNGGAL, WAJIB memakai determiner seperti a/an/the/my.",
                formulas = listOf(
                    "Singular countable  →  WAJIB a / an / the / my / this + noun",
                    "Plural countable    →  noun + -s / -es (bisa tanpa artikel)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Do you want a banana?",
                        indonesian = "Apakah kamu mau sebuah pisang?"
                    ),
                    LessonExample(
                        english = "There's been an accident.",
                        indonesian = "Telah terjadi sebuah kecelakaan."
                    ),
                    LessonExample(
                        english = "He doesn't have a car.",
                        indonesian = "Dia tidak memiliki mobil."
                    ),
                    LessonExample(
                        english = "We went to a very nice restaurant.",
                        indonesian = "Kami pergi ke sebuah restoran yang sangat bagus."
                    ),
                    LessonExample(
                        english = "I use a toothbrush to brush my teeth.",
                        indonesian = "Saya menggunakan sikat gigi untuk menyikat gigi saya."
                    ),
                    LessonExample(
                        english = "Can you tell me if there's a bank near here?",
                        indonesian = "Bisakah kamu memberi tahu saya apakah ada bank di dekat sini?"
                    ),
                    LessonExample(
                        english = "Have a biscuit!",
                        indonesian = "Ambillah sepotong biskuit!"
                    )
                ),
                noteId = "Jangan pernah membiarkan singular countable noun berdiri sendiri: salah 'He doesn't have car', benar 'He doesn't have a car'."
            ),
            LessonSection(
                code = "B",
                heading = "Uncountable Nouns (Tidak Dapat Dihitung)",
                explanationId = "Kata benda uncountable hanya memiliki satu bentuk (tanpa bentuk jamak -s) dan TIDAK boleh memakai 'a/an'. Contoh umum: rice, music, sand, money, electricity, water, blood, luck, ice, meat, patience. Untuk menghitungnya, gunakan satuan/takaran seperti 'a bowl of', 'a packet of', atau 'a grain of'.",
                formulas = listOf(
                    "✗ a rice / a music / moneys",
                    "✓ a bowl / packet / grain of rice"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I eat rice every day.",
                        indonesian = "Saya makan nasi setiap hari."
                    ),
                    LessonExample(
                        english = "Can you hear music?",
                        indonesian = "Bisakah kamu mendengar musik?"
                    ),
                    LessonExample(
                        english = "Would you like ice in your drink?",
                        indonesian = "Apakah kamu mau es di dalam minumanmu?"
                    ),
                    LessonExample(
                        english = "A vegetarian is a person who doesn't eat meat.",
                        indonesian = "Seorang vegetarian adalah orang yang tidak makan daging."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "some/any, many/few vs much/little",
                explanationId = "'Some' dan 'any' dapat digunakan baik untuk plural countable maupun uncountable. Namun 'many' dan 'few' HANYA untuk plural countable, sedangkan 'much' dan 'little' HANYA untuk uncountable.",
                formulas = listOf(
                    "Plural countable  →  some / any / many / few + plural noun",
                    "Uncountable       →  some / any / much / little + uncountable noun"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We sang some songs.",
                        indonesian = "Kami menyanyikan beberapa lagu."
                    ),
                    LessonExample(
                        english = "We didn't take many pictures.",
                        indonesian = "Kami tidak mengambil banyak foto."
                    ),
                    LessonExample(
                        english = "We listened to some music.",
                        indonesian = "Kami mendengarkan musik."
                    ),
                    LessonExample(
                        english = "We didn't do much shopping.",
                        indonesian = "Kami tidak banyak berbelanja."
                    ),
                    LessonExample(
                        english = "Paul doesn't have much patience.",
                        indonesian = "Paul tidak memiliki banyak kesabaran."
                    )
                ),
                noteId = "Perhatikan: 'pictures' countable → 'many pictures'; 'shopping' & 'patience' uncountable → 'much shopping', 'much patience'."
            )
        ),
        keyTakeaways = listOf(
            "Singular countable wajib memakai a/an/the/my (a car, a bank, an accident, a toothbrush).",
            "Uncountable (rice, music, sand, money, electricity, water, blood, luck, ice, meat, patience) tidak memakai a/an atau -s.",
            "Gunakan many/few untuk plural countable dan much/little untuk uncountable."
        )
    )
}
