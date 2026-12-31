package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons96To100 {

    val unit96 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 96,
        title = "Relative clauses 5: extra information clauses 2",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 192–193",
        summaryId = "Memahami lanjutan klausa informasi tambahan (non-defining): penggunaan preposisi + whom/which, frasa jumlah (all of/most of/none of + whom/which), serta 'which' untuk merujuk pada seluruh klausa sebelumnya.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Preposisi + whom / which",
                explanationId = "Dalam klausa informasi tambahan (diapit koma), preposisi dapat diletakkan tepat di depan 'whom' (orang) atau 'which' (benda) untuk gaya formal. Dalam bahasa sehari-hari, preposisi biasanya diletakkan di akhir klausa dengan 'who' atau 'which'.",
                formulas = listOf(
                    "Formal:    preposition + whom (orang) / which (benda)  →  Mr Lee, to whom I wrote...",
                    "Informal:  who / which ... + preposition               →  Mr Lee, who I wrote to..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Luckily we had a map, without which we would have got lost.",
                        indonesian = "Untungnya kami punya peta, tanpanya kami pasti sudah tersesat."
                    ),
                    LessonExample(
                        english = "Professor Lin, with whom I collaborated, won a national award.",
                        indonesian = "Profesor Lin, yang bersama saya berkolaborasi, memenangkan penghargaan nasional."
                    ),
                    LessonExample(
                        english = "The cottage, in which they lived for decades, was restored.",
                        indonesian = "Pondok itu, tempat mereka tinggal selama puluhan tahun, telah dipugar."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "all of / most of / none of + whom / which",
                explanationId = "Setelah tanda koma, kita sering menggunakan ungkapan jumlah seperti 'all of', 'most of', 'none of', 'both of', 'neither of', 'some of', 'many of', atau angka + 'of', lalu diikuti 'whom' untuk orang dan 'which' untuk benda (jangan memakai 'them/it').",
                formulas = listOf(
                    "Orang  →  ..., all of / most of / none of / two of + whom ...",
                    "Benda  →  ..., all of / most of / none of / half of + which ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "I applied for three jobs, none of which was suitable.",
                        indonesian = "Saya melamar tiga pekerjaan, yang tidak satu pun cocok."
                    ),
                    LessonExample(
                        english = "We invited twenty guests, most of whom arrived early.",
                        indonesian = "Kami mengundang dua puluh tamu, yang sebagian besar tiba lebih awal."
                    ),
                    LessonExample(
                        english = "She has two brothers, both of whom live abroad.",
                        indonesian = "Dia memiliki dua saudara laki-laki, yang keduanya tinggal di luar negeri."
                    )
                ),
                noteId = "Gunakan 'whom' untuk orang dan 'which' untuk benda setelah 'of' — jangan gunakan 'who' atau 'that'."
            ),
            LessonSection(
                code = "C",
                heading = "which untuk Merujuk Seluruh Kalimat Sebelumnya",
                explanationId = "Gunakan ', which ...' untuk mengomentari atau menjelaskan seluruh kejadian/fakta dalam klausa sebelumnya. Dalam konteks ini, 'which' bermakna 'hal itu / fakta itu'.",
                formulas = listOf(
                    "Klausa lengkap + , which + verb ...   (= and this / and that fact ...)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The train was delayed, which made us miss our connection.",
                        indonesian = "Kereta terlambat, yang membuat kami ketinggalan kereta sambungan."
                    ),
                    LessonExample(
                        english = "She passed her driving test on the first try, which surprised everyone.",
                        indonesian = "Dia lulus ujian mengemudi pada percobaan pertama, yang mengejutkan semua orang."
                    ),
                    LessonExample(
                        english = "He forgot his wallet at home, which was really inconvenient.",
                        indonesian = "Dia lupa membawa dompetnya dari rumah, yang sangat merepotkan."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Kesalahan Umum yang Perlu Dihindari",
                explanationId = "Saat merujuk seluruh klausa sebelumnya, selalu gunakan 'which' (didahului koma). JANGAN pernah menggunakan 'what' atau 'that' untuk fungsi ini.",
                formulas = listOf(
                    "✓  Mark arrived late, which annoyed the manager.",
                    "✗  Mark arrived late, WHAT annoyed the manager.",
                    "✗  Mark arrived late, THAT annoyed the manager."
                ),
                examples = listOf(
                    LessonExample(
                        english = "It rained all afternoon, which ruined our picnic.",
                        indonesian = "Hujan turun sepanjang sore, yang merusak piknik kami."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Preposisi + whom (orang) / which (benda) dipakai dalam klausa informasi tambahan yang formal.",
            "Setelah 'all of / most of / none of / both of', gunakan 'whom' untuk orang dan 'which' untuk benda.",
            "Gunakan ', which ...' (bukan 'what' atau 'that') untuk merujuk pada seluruh fakta di klausa sebelumnya."
        )
    )

    val unit97 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 97,
        title = "-ing and -ed clauses",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 194–195",
        summaryId = "Memahami cara memadatkan kalimat menggunakan klausa '-ing' (makna aktif) dan klausa '-ed' (makna pasif) untuk menjelaskan kata benda, serta pola 'There is/was + noun + -ing/-ed'.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Klausa -ing (Makna Aktif)",
                explanationId = "Gunakan klausa '-ing' (present participle) untuk menjelaskan seseorang atau sesuatu yang melakukan suatu tindakan (makna aktif). Klausa ini dapat menjelaskan kejadian yang sedang berlangsung maupun fakta/keadaan umum.",
                formulas = listOf(
                    "noun + V-ing ...   (= noun who/that is/was doing / does ...)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Who is the woman talking to our neighbour?",
                        indonesian = "Siapa wanita yang sedang berbicara dengan tetangga kita?"
                    ),
                    LessonExample(
                        english = "The footpath leading to the waterfall is quite steep.",
                        indonesian = "Jalan setapak yang menuju ke air terjun cukup curam."
                    ),
                    LessonExample(
                        english = "Do you know the students waiting outside the hall?",
                        indonesian = "Apakah kamu mengenal para siswa yang menunggu di luar aula?"
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Klausa -ed (Makna Pasif)",
                explanationId = "Gunakan klausa '-ed' (past participle / V3) untuk menjelaskan seseorang atau sesuatu yang menerima tindakan (makna pasif). Perhatikan bentuk tidak beraturan (V3) seperti written, made, stolen, built, injured, left.",
                formulas = listOf(
                    "noun + V3 (-ed / irregular) ...   (= noun who/that is/was done ...)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The cyclist injured in the crash is recovering well.",
                        indonesian = "Pesepeda yang terluka dalam kecelakaan itu sedang pulih dengan baik."
                    ),
                    LessonExample(
                        english = "Most of the furniture made in this workshop uses oak wood.",
                        indonesian = "Sebagian besar furnitur yang dibuat di bengkel ini memakai kayu ek."
                    ),
                    LessonExample(
                        english = "I finally read the novel recommended by my tutor.",
                        indonesian = "Saya akhirnya membaca novel yang direkomendasikan oleh tutor saya."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Perbandingan -ing (Aktif) vs -ed (Pasif)",
                explanationId = "Kuncinya adalah hubungan kata benda dengan kata kerjanya: jika kata benda melakukan tindakan → pakai '-ing'; jika kata benda dikenai tindakan → pakai '-ed' (V3).",
                formulas = listOf(
                    "Aktif →  the dog chasing the cat   (anjing mengejar kucing)",
                    "Pasif →  the cat chased by the dog (kucing dikejar oleh anjing)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The police questioned the driver causing the delay.",
                        indonesian = "Polisi menanyai pengemudi yang menyebabkan keterlambatan."
                    ),
                    LessonExample(
                        english = "All tickets sold online include a digital QR code.",
                        indonesian = "Semua tiket yang dijual secara daring menyertakan kode QR digital."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Pola There is / There was + noun + -ing / -ed",
                explanationId = "Klausa '-ing' dan '-ed' sangat sering digunakan tepat setelah 'there is', 'there are', 'there was', atau 'there were'.",
                formulas = listOf(
                    "There is / was + noun + V-ing ...  (aktif)",
                    "There is / was + noun + V3 ...     (pasif)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "There were several children swimming in the shallow pool.",
                        indonesian = "Ada beberapa anak yang sedang berenang di kolam dangkal."
                    ),
                    LessonExample(
                        english = "There was a mysterious parcel left outside our gate.",
                        indonesian = "Ada sebuah paket misterius yang ditinggalkan di luar gerbang kami."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Klausa '-ing' menjelaskan kata benda secara aktif (yang melakukan/sedang melakukan).",
            "Klausa '-ed' (V3) menjelaskan kata benda secara pasif (yang dikenai tindakan).",
            "Keduanya sering dipakai setelah 'There is/are/was/were + noun'."
        )
    )

    val unit98 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 98,
        title = "Adjectives ending in -ing and -ed",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 196–197",
        summaryId = "Membedakan secara tepat kata sifat berakhiran '-ing' (penyebab perasaan/sifat) dan '-ed' (perasaan yang dialami), pasangan kata yang sering muncul, serta preposisi pasangannya.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Perbedaan Dasar: -ing vs -ed",
                explanationId = "Kata sifat berakhiran '-ing' menjelaskan hal, situasi, atau orang yang MENYEBABKAN perasaan tertentu (mis. membosankan, menarik). Kata sifat berakhiran '-ed' menjelaskan BAGAIMANA perasaan seseorang (mis. merasa bosan, merasa tertarik).",
                formulas = listOf(
                    "-ing  →  sifat / penyebab perasaan  (interesting, boring, tiring, exciting)",
                    "-ed   →  perasaan yang dialami      (interested, bored, tired, excited)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Julia thinks geology is fascinating, so she feels fascinated during lectures.",
                        indonesian = "Julia menganggap geologi sangat memukau, jadi dia merasa terpukau saat kuliah."
                    ),
                    LessonExample(
                        english = "The documentary was boring, and we soon got bored.",
                        indonesian = "Film dokumenter itu membosankan, dan kami segera merasa bosan."
                    ),
                    LessonExample(
                        english = "It was a tiring hike, so everyone felt exhausted afterward.",
                        indonesian = "Itu pendakian yang melelahkan, jadi semua orang merasa sangat lelah setelahnya."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Pasangan Kata Sifat -ing dan -ed yang Umum",
                explanationId = "Banyak kata sifat perasaan memiliki bentuk '-ing' dan '-ed'. Kenali pasangan yang sering digunakan dalam percakapan maupun tulisan.",
                formulas = listOf(
                    "amazing / amazed           →  menakjubkan / takjub",
                    "confusing / confused       →  membingungkan / bingung",
                    "disappointing / disappointed → mengecewakan / kecewa",
                    "embarrassing / embarrassed →  memalukan / malu",
                    "frightening / frightened   →  menakutkan / takut",
                    "relaxing / relaxed         →  menenangkan / santai"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The instructions on the box were confusing, so I was confused.",
                        indonesian = "Petunjuk pada kotak itu membingungkan, jadi saya bingung."
                    ),
                    LessonExample(
                        english = "We heard surprising news this morning.",
                        indonesian = "Kami mendengar berita yang mengejutkan pagi ini."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Hati-hati: Orang Juga Bisa Menggunakan -ing",
                explanationId = "Jangan selalu menganggap orang pasti memakai '-ed'! Gunakan '-ing' jika orang tersebutlah yang menimbulkan perasaan itu kepada orang lain.",
                formulas = listOf(
                    "He is boring.  →  Dia orang yang membosankan (membuat orang lain bosan).",
                    "He is bored.   →  Dia sedang merasa bosan."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Our tour guide is really amusing; we laughed all day.",
                        indonesian = "Pemandu wisata kami benar-benar menghibur; kami tertawa sepanjang hari."
                    ),
                    LessonExample(
                        english = "The children were terrified by the loud thunder.",
                        indonesian = "Anak-anak sangat ketakutan mendengar guntur yang keras."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Preposisi Umum Setelah Kata Sifat -ed",
                explanationId = "Biasakan menghafal preposisi yang sering berpasangan dengan kata sifat '-ed'.",
                formulas = listOf(
                    "interested IN   |  bored WITH      |  excited ABOUT",
                    "surprised AT/BY |  disappointed WITH/BY |  frightened OF"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Are you interested in learning calligraphy?",
                        indonesian = "Apakah kamu tertarik belajar kaligrafi?"
                    ),
                    LessonExample(
                        english = "They were disappointed with the final result of the match.",
                        indonesian = "Mereka kecewa dengan hasil akhir pertandingan tersebut."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "'-ing' = menyebabkan perasaan (membosankan, membingungkan, melelahkan).",
            "'-ed' = merasakan perasaan (merasa bosan, bingung, lelah).",
            "Orang bisa memakai '-ing' jika sifatnya menimbulkan perasaan bagi orang lain (a boring speaker)."
        )
    )

    val unit99 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 99,
        title = "Adjectives: a nice new house",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 198–199",
        summaryId = "Menguasai urutan kata sifat sebelum kata benda (opinion vs fact adjectives), urutan baku fact adjectives, penggunaan kata sifat setelah linking verbs, serta urutan kata bilangan.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Opinion Adjectives vs Fact Adjectives",
                explanationId = "Ketika beberapa kata sifat muncul sebelum kata benda, letakkan 'opinion adjectives' (pendapat subjektif: nice, delicious, wonderful, ugly) di DEPAN 'fact adjectives' (fakta objektif: new, large, round, wooden).",
                formulas = listOf(
                    "a/an + OPINION + FACT + noun  →  a nice new house / a delicious hot soup"
                ),
                examples = listOf(
                    LessonExample(
                        english = "They bought a charming old stone cottage by the river.",
                        indonesian = "Mereka membeli pondok batu tua yang menawan di tepi sungai."
                    ),
                    LessonExample(
                        english = "She wore a lovely long silk scarf.",
                        indonesian = "Dia mengenakan syal sutra panjang yang indah."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Urutan Baku Fact Adjectives",
                explanationId = "Jika ada dua atau lebih kata sifat fakta sebelum kata benda, ikuti urutan standar berikut agar terdengar alami.",
                formulas = listOf(
                    "Size (berapa besar) → Age (berapa tua) → Shape (bentuk) → Colour (warna) → Origin (asal) → Material (bahan) → Noun"
                ),
                examples = listOf(
                    LessonExample(
                        english = "There is a large round wooden table in the dining room.",
                        indonesian = "Ada meja kayu bundar besar di ruang makan."
                    ),
                    LessonExample(
                        english = "He carried a small black leather briefcase.",
                        indonesian = "Dia membawa tas kerja kulit hitam kecil."
                    ),
                    LessonExample(
                        english = "We saw an old Japanese ceramic vase at the auction.",
                        indonesian = "Kami melihat vas keramik Jepang tua di lelang itu."
                    )
                ),
                noteId = "Biasanya kita cukup memakai maksimal 2–3 kata sifat sebelum satu kata benda agar kalimat tetap alami."
            ),
            LessonSection(
                code = "C",
                heading = "Kata Sifat Setelah Linking Verbs",
                explanationId = "Kata sifat tidak hanya berdiri sebelum kata benda; kita juga memakainya setelah kata kerja penghubung (linking verbs) seperti 'be', 'get', 'become', 'seem', 'look', 'feel', 'sound', 'smell', dan 'taste'.",
                formulas = listOf(
                    "Subject + be / get / become / seem / look / feel / sound / smell / taste + ADJECTIVE"
                ),
                examples = listOf(
                    LessonExample(
                        english = "You look tired today. Did you sleep well?",
                        indonesian = "Kamu tampak lelah hari ini. Apakah kamu tidur nyenyak?"
                    ),
                    LessonExample(
                        english = "This fresh bread smells wonderful.",
                        indonesian = "Roti segar ini baunya harum sekali."
                    ),
                    LessonExample(
                        english = "That plan sounds very practical.",
                        indonesian = "Rencana itu terdengar sangat praktis."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Urutan Kata Penunjuk: the first two / the next few",
                explanationId = "Gunakan 'the first', 'the last', atau 'the next' sebelum kata bilangan (two, three) atau 'few'.",
                formulas = listOf(
                    "the first two days     (BUKAN: the two first days)",
                    "the next few weeks     (BUKAN: the few next weeks)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The first two chapters of the book are very clear.",
                        indonesian = "Dua bab pertama dari buku itu sangat jelas."
                    ),
                    LessonExample(
                        english = "I will be travelling for the next few days.",
                        indonesian = "Saya akan bepergian selama beberapa hari ke depan."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Opinion adjective selalu di depan fact adjective (a nice new house).",
            "Urutan fact adjectives: Size → Age → Shape → Colour → Origin → Material.",
            "Gunakan adjective setelah linking verbs: look, feel, sound, smell, taste, seem, get, become.",
            "Urutan yang benar adalah 'the first two days' dan 'the next few weeks'."
        )
    )

    val unit100 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 100,
        title = "Adjectives and adverbs 1 (quick/quickly)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 200–201",
        summaryId = "Memahami perbedaan fungsi antara adjective (menjelaskan kata benda) dan adverb (menjelaskan kata kerja/sifat), aturan pembentukan akhiran '-ly', pengecualian kata sifat berakhiran '-ly', dan kata kerja indera.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Adjective vs Adverb",
                explanationId = "Adjective (kata sifat) menjelaskan kata benda (noun) dan memberi tahu sifat orang/benda. Adverb (kata keterangan) menjelaskan kata kerja (verb) dan memberi tahu BAGAIMANA suatu tindakan dilakukan.",
                formulas = listOf(
                    "Adjective + NOUN   →  a quick lunch / a careful driver / a quiet room",
                    "VERB + Adverb      →  eat quickly / drive carefully / speak quietly"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Ben is a careful driver, so he always drives carefully.",
                        indonesian = "Ben adalah pengemudi yang hati-hati, jadi dia selalu mengemudi dengan hati-hati."
                    ),
                    LessonExample(
                        english = "We had a quick breakfast and left quickly.",
                        indonesian = "Kami sarapan cepat dan berangkat dengan cepat."
                    ),
                    LessonExample(
                        english = "She speaks English very fluently.",
                        indonesian = "Dia berbicara bahasa Inggris dengan sangat fasih."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Aturan Ejaan Akhiran -ly",
                explanationId = "Banyak adverb dibentuk dari adjective + '-ly', namun perhatikan perubahan ejaan pada kata berakhiran -y, -le, dan -ic.",
                formulas = listOf(
                    "Umum:      quick → quickly  |  bad → badly  |  sudden → suddenly",
                    "-y → -ily: easy → easily    |  happy → happily  |  heavy → heavily",
                    "-le → -ly: terrible → terribly  |  simple → simply",
                    "-ic → -ically: automatic → automatically  |  dramatic → dramatically"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It rained heavily throughout the night.",
                        indonesian = "Hujan turun dengan deras sepanjang malam."
                    ),
                    LessonExample(
                        english = "The doors lock automatically after ten seconds.",
                        indonesian = "Pintu-pintu mengunci secara otomatis setelah sepuluh detik."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Kata Berakhiran -ly yang Tetap ADJECTIVE",
                explanationId = "Tidak semua kata berakhiran '-ly' adalah adverb! Kata seperti friendly, lively, elderly, lonely, silly, dan lovely adalah ADJECTIVE. Kita tidak bisa memakainya langsung sebagai adverb.",
                formulas = listOf(
                    "ADJECTIVE (-ly): friendly, lively, elderly, lonely, silly, lovely",
                    "Cara jadi keterangan: in a friendly way / manner"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The receptionist greeted us in a friendly way.",
                        indonesian = "Resepsionis menyapa kami dengan cara yang ramah."
                    ),
                    LessonExample(
                        english = "We spent a lovely afternoon by the lake.",
                        indonesian = "Kami menghabiskan sore yang menyenangkan di tepi danau."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Adverb + Adjective / Past Participle & Linking Verbs",
                explanationId = "Gunakan adverb di depan kata sifat atau past participle (V3) untuk memperjelas tingkat/sifatnya (mis. reasonably cheap, badly damaged). Sebaliknya, setelah linking verbs (look, feel, sound, smell, taste), gunakan ADJECTIVE, bukan adverb.",
                formulas = listOf(
                    "Adverb + adjective/V3  →  reasonably cheap / surprisingly easy / badly damaged",
                    "look/smell/taste/feel + ADJECTIVE  →  You look nervous. (BUKAN: nervously)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The hotel was reasonably cheap and surprisingly clean.",
                        indonesian = "Hotel itu cukup murah dan ternyata sangat bersih."
                    ),
                    LessonExample(
                        english = "Several roofs were badly damaged during the cyclone.",
                        indonesian = "Beberapa atap rusak parah saat badai siklon."
                    ),
                    LessonExample(
                        english = "Why do you look so worried today?",
                        indonesian = "Mengapa kamu tampak begitu khawatir hari ini?"
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Adjective menjelaskan kata benda; adverb (-ly) menjelaskan kata kerja, adjective, atau adverb lain.",
            "Perhatikan ejaan: easy → easily, terrible → terribly, automatic → automatically.",
            "Friendly, lovely, lively, elderly, lonely, silly adalah ADJECTIVE (bukan adverb).",
            "Setelah look/feel/sound/smell/taste, selalu pakai adjective; gunakan adverb sebelum V3 (badly damaged)."
        )
    )
}
