package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons91To95 {

    val unit91 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 91,
        title = "each and every",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 182–183",
        summaryId = "Memahami perbedaan makna dan tata bahasa antara 'each' dan 'every', pola penggunaan 'each of' dan 'every one of', perbedaan 'everyone' vs 'every one', serta penggunaan 'every' untuk menyatakan frekuensi waktu.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Perbedaan each vs every",
                explanationId = "'Each' digunakan ketika kita memandang sesuatu secara terpisah satu per satu (lebih umum untuk jumlah kecil dan dapat dipakai untuk 2 hal). 'Every' digunakan ketika kita memandang hal-hal sebagai satu kelompok secara keseluruhan, mirip maknanya dengan 'all' (lebih umum untuk jumlah besar dan juga untuk frekuensi).",
                formulas = listOf(
                    "each  + singular noun  →  satu per satu (jumlah kecil, bisa untuk 2 hal)",
                    "every + singular noun  →  semua dalam satu kelompok / mirip 'all' (jumlah besar)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "There were four books on the table. Each book was a different colour.",
                        indonesian = "Ada empat buku di atas meja. Masing-masing buku warnanya berbeda."
                    ),
                    LessonExample(
                        english = "In football, each team has eleven players.",
                        indonesian = "Dalam sepak bola, setiap tim memiliki sebelas pemain."
                    ),
                    LessonExample(
                        english = "She has read every book in the library.",
                        indonesian = "Dia sudah membaca semua buku di perpustakaan."
                    ),
                    LessonExample(
                        english = "There's a bus every ten minutes.",
                        indonesian = "Ada bus setiap sepuluh menit."
                    )
                ),
                noteId = "Untuk 2 benda/orang (mis. dua tangan, dua tim, dua sisi jalan), gunakan 'each' (bukan 'every')."
            ),
            LessonSection(
                code = "B",
                heading = "Struktur each dan every dalam Kalimat",
                explanationId = "'Each' dan 'every' selalu diikuti kata benda tunggal (singular noun) dan kata kerja tunggal (singular verb). Perbedaannya: 'each' dapat berdiri sendiri (tanpa noun), diikuti 'of', atau diletakkan di tengah/akhir kalimat; sedangkan 'every' harus selalu diikuti noun (gunakan 'every one' bila tanpa noun, dan 'every one of' bila diikuti 'of').",
                formulas = listOf(
                    "each (tanpa noun)      →  None of the rooms was the same. Each was different.",
                    "each of + plural/the   →  each of the students / each of them",
                    "each di tengah/akhir   →  The tickets cost ten dollars each. / We each paid.",
                    "every one (tanpa noun) →  I've read every one. (BUKAN: I've read every.)",
                    "every one of + plural  →  every one of my friends (BUKAN: every of)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Each of the bedrooms has its own balcony.",
                        indonesian = "Masing-masing kamar tidur memiliki balkon sendiri."
                    ),
                    LessonExample(
                        english = "These oranges are fifty pence each.",
                        indonesian = "Jeruk-jeruk ini harganya lima puluh pence per buah."
                    ),
                    LessonExample(
                        english = "I invited six cousins, and every one of them came.",
                        indonesian = "Saya mengundang enam sepupu, dan masing-masing dari mereka datang."
                    ),
                    LessonExample(
                        english = "Have you watched all those documentaries? Yes, I've seen every one.",
                        indonesian = "Apakah kamu sudah menonton semua film dokumenter itu? Ya, saya sudah menonton semuanya."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Perbedaan everyone vs every one",
                explanationId = "'Everyone' (satu kata) hanya dipakai untuk orang dan berarti 'everybody' (semua orang). 'Every one' (dua kata) dapat dipakai untuk orang maupun benda, dan berarti 'setiap satu (dari sekumpulan yang sudah disebut)'.",
                formulas = listOf(
                    "everyone (= everybody) →  hanya untuk orang (semua orang)",
                    "every one              →  untuk benda atau orang (setiap satu)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Everyone enjoyed the outdoor concert last night.",
                        indonesian = "Semua orang menikmati konser luar ruang tadi malam."
                    ),
                    LessonExample(
                        english = "Emma owns lots of vinyl records and has played every one.",
                        indonesian = "Emma memiliki banyak piringan hitam dan telah memutar semuanya satu per satu."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "every untuk Menyatakan Frekuensi",
                explanationId = "Gunakan 'every' (bukan 'each') bersama ungkapan waktu/jarak untuk menjelaskan seberapa sering sesuatu terjadi.",
                formulas = listOf(
                    "every + day / morning / week / month / year",
                    "every + angka + plural noun  →  every two hours, every four years, every 500 metres"
                ),
                examples = listOf(
                    LessonExample(
                        english = "He visits his grandparents every weekend.",
                        indonesian = "Dia mengunjungi kakek-neneknya setiap akhir pekan."
                    ),
                    LessonExample(
                        english = "Take this medicine every six hours after eating.",
                        indonesian = "Minumlah obat ini setiap enam jam setelah makan."
                    )
                ),
                noteId = "Ingat: setelah 'every' + angka, kata benda berbentuk jamak (every ten minutes, every three days), namun kita tetap memakai 'every' bukan 'each'."
            )
        ),
        keyTakeaways = listOf(
            "Gunakan 'each' untuk melihat satu per satu (bisa untuk 2 hal) dan 'every' untuk melihat keseluruhan kelompok atau frekuensi.",
            "Keduanya diikuti kata benda tunggal dan kata kerja tunggal (each book is / every student has).",
            "Gunakan 'each of' dan 'every one of' (JANGAN pernah menulis 'every of').",
            "'Everyone' (1 kata) = semua orang; 'every one' (2 kata) = setiap satu dari benda/orang."
        )
    )

    val unit92 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 92,
        title = "Relative clauses 1: who/that/which",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 184–185",
        summaryId = "Memahami cara membentuk relative clause (klausa relatif) menggunakan 'who', 'that', dan 'which' untuk menjelaskan orang atau benda dalam satu kalimat yang padu.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Fungsi Relative Clause",
                explanationId = "Klausa relatif (relative clause) adalah bagian kalimat yang menjelaskan kata benda di depannya—memberi tahu orang atau benda mana yang sedang kita bicarakan. Klausa ini diawali kata penghubung seperti 'who', 'that', atau 'which'.",
                formulas = listOf(
                    "Orang  →  noun + who / that + verb ...",
                    "Benda  →  noun + that / which + verb ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "The nurse who cared for my father was very patient.",
                        indonesian = "Perawat yang merawat ayah saya sangat sabar."
                    ),
                    LessonExample(
                        english = "I met a chef who speaks four languages.",
                        indonesian = "Saya bertemu seorang koki yang berbicara empat bahasa."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "who untuk Orang",
                explanationId = "Gunakan 'who' ketika kita menjelaskan orang (bukan benda). Anda juga dapat memakai 'that' untuk orang, tetapi 'who' lebih umum digunakan dalam kalimat yang merujuk manusia.",
                formulas = listOf(
                    "A person + who ...   (bisa juga: A person + that ...)",
                    "JANGAN memakai 'which' untuk menjelaskan orang."
                ),
                examples = listOf(
                    LessonExample(
                        english = "An architect is someone who designs buildings.",
                        indonesian = "Arsitek adalah seseorang yang merancang bangunan."
                    ),
                    LessonExample(
                        english = "Do you know the neighbours who moved in yesterday?",
                        indonesian = "Apakah kamu mengenal tetangga yang baru pindah kemarin?"
                    ),
                    LessonExample(
                        english = "The people that run the bakery are always friendly.",
                        indonesian = "Orang-orang yang mengelola toko roti itu selalu ramah."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "that dan which untuk Benda",
                explanationId = "Ketika menjelaskan benda, hewan, atau konsep, gunakan 'that' atau 'which' (bukan 'who'). Dalam percakapan sehari-hari, 'that' lebih sering dipakai, sementara 'which' terdengar sedikit lebih formal.",
                formulas = listOf(
                    "Benda  →  noun + that / which ...",
                    "JANGAN memakai 'who' untuk benda."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Where is the parcel that arrived this morning?",
                        indonesian = "Di mana paket yang tiba pagi ini?"
                    ),
                    LessonExample(
                        english = "She works for a company which manufactures solar panels.",
                        indonesian = "Dia bekerja di perusahaan yang memproduksi panel surya."
                    ),
                    LessonExample(
                        english = "The laptop that keeps freezing needs a repair.",
                        indonesian = "Laptop yang terus membeku itu perlu diperbaiki."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Kesalahan Umum yang Harus Dihindari",
                explanationId = "Ingat bahwa 'who/that/which' sudah menggantikan subjek atau objek (he/she/it/they) di dalam klausa relatif, sehingga kata ganti tersebut tidak boleh ditulis ulang. Selain itu, jangan gunakan 'what' setelah kata benda untuk menggantikan 'that/which'.",
                formulas = listOf(
                    "✓  The machine that broke down has been fixed.",
                    "✗  The machine that IT broke down has been fixed.",
                    "✓  Everything that happened was unexpected.",
                    "✗  Everything WHAT happened was unexpected."
                ),
                examples = listOf(
                    LessonExample(
                        english = "We stayed at a guest house that had a lovely garden.",
                        indonesian = "Kami menginap di penginapan yang memiliki taman indah."
                    ),
                    LessonExample(
                        english = "The tourists who visited the museum loved the exhibition.",
                        indonesian = "Para wisatawan yang mengunjungi museum menyukai pameran tersebut."
                    )
                ),
                noteId = "Gunakan 'what' hanya bila bermakna 'the thing(s) that' tanpa kata benda sebelumnya (mis. What happened was unexpected)."
            )
        ),
        keyTakeaways = listOf(
            "Gunakan 'who' (atau 'that') untuk orang, dan 'that'/'which' untuk benda.",
            "Jangan memakai 'which' untuk orang atau 'who' untuk benda.",
            "Jangan mengulang kata ganti subjek (he/she/it/they) setelah who/that/which.",
            "Gunakan 'that' (bukan 'what') setelah kata benda seperti 'everything', 'all', atau 'the book'."
        )
    )

    val unit93 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 93,
        title = "Relative clauses 2: with and without who/that/which",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 186–187",
        summaryId = "Memahami kapan 'who/that/which' wajib ditulis (sebagai subjek), kapan boleh dihilangkan (sebagai objek), pola preposisi di akhir klausa relatif, serta perbedaan antara 'what' dan 'that'.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Kapan who/that/which WAJIB Ditulis (Subjek)",
                explanationId = "Jika 'who/that/which' berfungsi sebagai SUBJEK di dalam klausa relatif (langsung diikuti kata kerja), kata tersebut WAJIB ditulis dan tidak boleh dihilangkan.",
                formulas = listOf(
                    "Subjek: noun + [who / that / which] + VERB ...   (WAJIB dipakai)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The man who lives next door is a pilot.",
                        indonesian = "Pria yang tinggal di sebelah rumah adalah seorang pilot."
                    ),
                    LessonExample(
                        english = "I lost the ring that belonged to my grandmother.",
                        indonesian = "Saya kehilangan cincin yang dulu milik nenek saya."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Kapan who/that/which BOLEH Dihilangkan (Objek)",
                explanationId = "Jika 'who/that/which' berfungsi sebagai OBJEK di dalam klausa relatif (diikuti oleh subjek lain seperti I, you, we, she, the doctor, dll.), Anda boleh menghilangkan 'who/that/which'.",
                formulas = listOf(
                    "Objek: noun + (who / that / which) + SUBJECT + VERB ...   (OPSIONAL)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The man (who) I met at the station was very helpful.",
                        indonesian = "Pria yang saya temui di stasiun sangat membantu."
                    ),
                    LessonExample(
                        english = "Have you read the article (that) I sent you?",
                        indonesian = "Apakah kamu sudah membaca artikel yang saya kirimkan kepadamu?"
                    ),
                    LessonExample(
                        english = "Everything (that) she said turned out to be true.",
                        indonesian = "Semua yang dia katakan ternyata benar."
                    )
                ),
                noteId = "Hati-hati: kata kerja di akhir klausa tetap utuh, tetapi jangan menambahkan objek ganda seperti 'it/him/them' (BUKAN: the article I sent you it)."
            ),
            LessonSection(
                code = "C",
                heading = "Preposisi dalam Klausa Relatif",
                explanationId = "Ketika kata kerja dalam klausa relatif diikuti preposisi (in, at, to, for, with, about, on, dll.), preposisi tersebut biasanya diletakkan di AKHIR klausa relatif.",
                formulas = listOf(
                    "noun + (who / that / which) + S + V + PREPOSITION"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Do you know the woman David is talking to?",
                        indonesian = "Apakah kamu mengenal wanita yang sedang diajak bicara oleh David?"
                    ),
                    LessonExample(
                        english = "The hotel we stayed at was close to the harbour.",
                        indonesian = "Hotel tempat kami menginap dekat dengan pelabuhan."
                    ),
                    LessonExample(
                        english = "I couldn't find the keys I was looking for.",
                        indonesian = "Saya tidak bisa menemukan kunci yang sedang saya cari."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Perbedaan what vs that",
                explanationId = "'What' berarti 'the thing(s) that' sehingga tidak memerlukan kata benda di depannya. Sebaliknya, setelah kata benda atau kata seperti 'everything', 'all', 'the only thing', kita memakai 'that' (atau boleh dihilangkan bila sebagai objek).",
                formulas = listOf(
                    "what  = the thing(s) that   →  What we need is more time.",
                    "everything/all + (that)     →  Everything (that) happened was accidental."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Did you hear what the teacher announced?",
                        indonesian = "Apakah kamu mendengar apa yang diumumkan guru?"
                    ),
                    LessonExample(
                        english = "I gave him all the money (that) I had in my wallet.",
                        indonesian = "Saya memberinya semua uang yang saya miliki di dompet."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Jika langsung diikuti verb (subjek), 'who/that/which' WAJIB ditulis.",
            "Jika diikuti subject + verb (objek), 'who/that/which' BOLEH dihilangkan.",
            "Preposisi (to, with, at, for, in, about) biasanya diletakkan di akhir klausa relatif.",
            "'What' = 'the thing(s) that'; jangan dipakai setelah 'everything' atau 'all' (pakai 'that')."
        )
    )

    val unit94 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 94,
        title = "Relative clauses 3: whose/whom/where",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 188–189",
        summaryId = "Menguasai penggunaan 'whose' untuk kepemilikan, 'whom' sebagai objek formal, 'where' untuk tempat, serta klausa relatif yang menjelaskan waktu dan alasan.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "whose (Kepemilikan)",
                explanationId = "Gunakan 'whose' dalam klausa relatif untuk menggantikan 'his', 'her', atau 'their'. 'Whose' paling sering digunakan untuk orang dan selalu langsung diikuti kata benda (noun).",
                formulas = listOf(
                    "noun + whose + noun + ...   (menggantikan his / her / their)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We helped a traveller whose luggage had been stolen.",
                        indonesian = "Kami membantu seorang pelancong yang bagasinya telah dicuri."
                    ),
                    LessonExample(
                        english = "I met a musician whose songs are popular worldwide.",
                        indonesian = "Saya bertemu seorang musisi yang lagu-lagunya populer di seluruh dunia."
                    ),
                    LessonExample(
                        english = "What's the name of the girl whose brother plays tennis?",
                        indonesian = "Siapa nama gadis yang saudara laki-lakinya bermain tenis?"
                    )
                ),
                noteId = "Jangan tertukar antara 'who's' (= who is / who has) dan 'whose' (= milik siapa / yang ...-nya)."
            ),
            LessonSection(
                code = "B",
                heading = "whom (Objek — Formal)",
                explanationId = "'Whom' dapat menggantikan 'who' ketika berfungsi sebagai OBJEK kata kerja dalam klausa relatif. Namun dalam bahasa sehari-hari, 'whom' jarang dipakai; kita biasanya memakai 'who', 'that', atau menghilangkannya. 'Whom' wajib dipakai tepat setelah preposisi (to whom, with whom, from whom).",
                formulas = listOf(
                    "Formal: preposition + whom  →  the people with whom I worked",
                    "Umum:   (who / that) ... + preposition  →  the people I worked with"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The client whom we called yesterday has replied.",
                        indonesian = "Klien yang kami hubungi kemarin sudah membalas."
                    ),
                    LessonExample(
                        english = "She is the colleague to whom I sent the proposal.",
                        indonesian = "Dia adalah rekan kerja yang kepadanya saya mengirim proposal tersebut."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "where (Tempat)",
                explanationId = "Gunakan 'where' untuk berbicara tentang tempat (= in/at/to which). Namun jika tempat tersebut menjadi objek langsung (tanpa preposisi in/at/to di kalimat asalnya), gunakan 'that/which' atau hilangkan saja.",
                formulas = listOf(
                    "Dengan makna di/ke tempat  →  where  (the café where we met = in which we met)",
                    "Sebagai objek langsung     →  that / which / (tanpa)  (the café we visited)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "This is the village where my grandfather grew up.",
                        indonesian = "Ini adalah desa tempat kakek saya dibesarkan."
                    ),
                    LessonExample(
                        english = "Do you know a quiet place where we can study?",
                        indonesian = "Apakah kamu tahu tempat yang tenang di mana kita bisa belajar?"
                    ),
                    LessonExample(
                        english = "The museum that we visited yesterday was impressive.",
                        indonesian = "Museum yang kami kunjungi kemarin sangat mengesankan."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Ungkapan Waktu dan Alasan",
                explanationId = "Setelah kata waktu seperti 'the day', 'the year', 'the time', kita dapat memakai 'that' atau menghilangkannya (bukan 'when' sebagai keharusan). Setelah 'the reason', gunakan 'why', 'that', atau hilangkan keduanya.",
                formulas = listOf(
                    "the day / year / time + (that) + S + V ...",
                    "the reason + (why / that) + S + V ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'll never forget the day (that) we first met.",
                        indonesian = "Saya tidak akan pernah melupakan hari ketika kami pertama kali bertemu."
                    ),
                    LessonExample(
                        english = "The reason (why) I called is to confirm our schedule.",
                        indonesian = "Alasan saya menelepon adalah untuk memastikan jadwal kita."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "'Whose' menggantikan his/her/their dan selalu diikuti kata benda (a man whose car...).",
            "'Whom' adalah bentuk objek formal (sering setelah preposisi: to whom, with whom).",
            "Gunakan 'where' untuk lokasi tempat sesuatu terjadi (= in/at which), tetapi gunakan 'that/which' jika hanya objek langsung.",
            "Gunakan 'the day (that)...' dan 'the reason (why/that)...'."
        )
    )

    val unit95 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 95,
        title = "Relative clauses 4: extra information clauses 1",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 190–191",
        summaryId = "Membedakan defining relative clause (Tipe 1, tanpa koma) dan extra information / non-defining relative clause (Tipe 2, dengan koma), serta memahami aturan ketat penggunaan who/which/that dan penghilangan kata penghubung.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Dua Jenis Relative Clause: Tipe 1 vs Tipe 2",
                explanationId = "Tipe 1 (defining) memberi tahu orang atau benda MANA yang kita maksud—klausa ini penting bagi makna kalimat dan TIDAK memakai koma. Tipe 2 (extra information / non-defining) hanya menambahkan informasi ekstra karena pendengar sudah tahu siapa/apa yang dibicarakan—klausa ini SELALU diapit tanda koma (,).",
                formulas = listOf(
                    "Tipe 1 (Tanpa koma) →  The woman who lives next door is a surgeon.",
                    "Tipe 2 (Pakai koma) →  My brother, who lives in Perth, is a surgeon."
                ),
                examples = listOf(
                    LessonExample(
                        english = "The train that stops at Brighton leaves at noon.",
                        indonesian = "Kereta yang berhenti di Brighton berangkat pukul dua belas siang."
                    ),
                    LessonExample(
                        english = "My sister, who speaks Japanese fluently, works in Kyoto.",
                        indonesian = "Kakak perempuan saya, yang berbicara bahasa Jepang dengan fasih, bekerja di Kyoto."
                    ),
                    LessonExample(
                        english = "We stayed at the Grand Hotel, which overlooks the bay.",
                        indonesian = "Kami menginap di Grand Hotel, yang menghadap ke teluk."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Larangan Memakai 'that' pada Klausa Informasi Tambahan",
                explanationId = "Pada Tipe 2 (extra information clauses, dengan koma), Anda HARUS memakai 'who' untuk orang dan 'which' untuk benda. Anda TIDAK BOLEH memakai 'that'.",
                formulas = listOf(
                    "✓  Sara, who is a talented painter, held an exhibition.",
                    "✗  Sara, THAT is a talented painter, held an exhibition.",
                    "✓  This camera, which cost a fortune, takes sharp photos.",
                    "✗  This camera, THAT cost a fortune, takes sharp photos."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Oliver told me about his new job, which he really enjoys.",
                        indonesian = "Oliver bercerita tentang pekerjaan barunya, yang sangat dia nikmati."
                    ),
                    LessonExample(
                        english = "Mr Chen, who taught us physics, has retired.",
                        indonesian = "Pak Chen, yang mengajar kami fisika, telah pensiun."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Tidak Boleh Menghilangkan who / which pada Tipe 2",
                explanationId = "Berbeda dengan Tipe 1 (di mana objek boleh dihilangkan), pada klausa informasi tambahan (Tipe 2, dengan koma) Anda TIDAK BOLEH menghilangkan 'who' atau 'which' walaupun berfungsi sebagai objek.",
                formulas = listOf(
                    "Tipe 1 (opsional) →  The book (that) I lent you is great.",
                    "Tipe 2 (WAJIB)    →  This novel, which I lent you, is great.  (BUKAN: which hilang)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "His bicycle, which he bought last month, was stolen.",
                        indonesian = "Sepedanya, yang baru dia beli bulan lalu, telah dicuri."
                    ),
                    LessonExample(
                        english = "Hannah, whom we invited to dinner, brought homemade cake.",
                        indonesian = "Hannah, yang kami undang makan malam, membawa kue buatan sendiri."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "whose dan where pada Klausa Informasi Tambahan",
                explanationId = "Sama seperti 'who' dan 'which', Anda dapat memakai 'whose' (kepemilikan) dan 'where' (tempat) dalam klausa informasi tambahan dengan tetap menggunakan tanda koma.",
                formulas = listOf(
                    "Nama/Orang, whose + noun ..., ...",
                    "Nama Tempat, where + S + V ..., ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Daniel, whose mother runs a bakery, gave us fresh croissants.",
                        indonesian = "Daniel, yang ibunya mengelola toko roti, memberi kami croissant segar."
                    ),
                    LessonExample(
                        english = "We flew to Lisbon, where we spent five sunny days.",
                        indonesian = "Kami terbang ke Lisbon, tempat kami menghabiskan lima hari yang cerah."
                    )
                ),
                noteId = "Perhatikan jeda suara saat membaca koma: informasi di antara koma memberi tambahan konteks tetapi kalimat utama tetap lengkap jika klausa itu dihapus."
            )
        ),
        keyTakeaways = listOf(
            "Tipe 1 (defining) tanpa koma; Tipe 2 (extra information) selalu memakai koma (,).",
            "Pada Tipe 2, gunakan 'who' (orang) atau 'which' (benda) — JANGAN pernah pakai 'that'.",
            "Pada Tipe 2, 'who'/'which' TIDAK BOLEH dihilangkan meskipun berfungsi sebagai objek.",
            "'Whose' dan 'where' juga dapat digunakan dalam klausa informasi tambahan dengan koma."
        )
    )
}
