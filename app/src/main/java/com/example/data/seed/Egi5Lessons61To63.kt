package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons61To63 {

    val unit61 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 61,
        title = "be/get used to ... (I'm used to ...)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 122–123 & kunci hlm. 349",
        summaryId = "Memahami penggunaan be used to (terbiasa) dan get used to (mulai/proses terbiasa) yang wajib diikuti kata benda atau verb-ing karena 'to' di sini adalah preposisi, serta membedakannya secara tegas dari 'I used to do' (kebiasaan masa lalu, Unit 18).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Arti be used to dan get used to",
                explanationId = "'Be used to something' berarti sesuatu itu tidak lagi terasa baru atau asing bagimu karena kamu sudah terbiasa dengannya. 'Get used to something' menekankan proses menjadi terbiasa (mulai terbiasa). Bentuk ini bisa dipakai dalam berbagai tense (is, was, will have to, dll.).",
                formulas = listOf(
                    "be used to + noun / pronoun   →   sudah terbiasa dengan sesuatu",
                    "get used to + noun / pronoun  →   mulai / belajar terbiasa dengan sesuatu"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Lisa is used to driving on the left.",
                        indonesian = "Lisa sudah terbiasa menyetir di sisi kiri."
                    ),
                    LessonExample(
                        english = "She didn't like it at first, but then she got used to driving on the left.",
                        indonesian = "Awalnya dia tidak suka, tetapi kemudian dia mulai terbiasa menyetir di sisi kiri."
                    ),
                    LessonExample(
                        english = "They'll have to get used to the noise.",
                        indonesian = "Mereka harus membiasakan diri dengan kebisingan itu."
                    ),
                    LessonExample(
                        english = "I didn't understand the accent when I first moved here, but I quickly got used to it.",
                        indonesian = "Saya tidak mengerti aksennya saat pertama pindah ke sini, tetapi saya cepat terbiasa dengannya."
                    )
                ),
                noteId = "'Get used to' sering dipakai bersama 'took ... to get used to' atau 'will have to get used to' untuk menunjukkan proses adaptasi."
            ),
            LessonSection(
                code = "B",
                heading = "be/get used to + -ing (BUKAN to + V1)",
                explanationId = "Waspada! Dalam struktur 'be/get used to', kata 'to' adalah PREPOSISI, bukan bagian dari infinitive. Karena itu, jika diikuti kata kerja, kata kerja tersebut WAJIB berbentuk -ing (gerund), termasuk bentuk pasif 'being + V3'.",
                formulas = listOf(
                    "be/get used to + V-ing   (✓ I'm used to living alone.)",
                    "✗ I'm used to live alone.   (SALAH!)",
                    "Bentuk pasif  →  be used to + being + V3"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm used to living alone.",
                        indonesian = "Saya sudah terbiasa tinggal sendirian."
                    ),
                    LessonExample(
                        english = "Helen finds this difficult because she isn't used to getting up so early.",
                        indonesian = "Helen merasa ini sulit karena dia tidak terbiasa bangun sepagi itu."
                    ),
                    LessonExample(
                        english = "I'm not used to going to bed so late.",
                        indonesian = "Saya tidak terbiasa tidur selarut itu."
                    ),
                    LessonExample(
                        english = "I'm not used to being told what to do.",
                        indonesian = "Saya tidak terbiasa disuruh melakukan apa pun."
                    )
                ),
                noteId = "Jika setelah 'used to' adalah kata kerja, selalu tanyakan: apakah ada 'be/get' di depannya? Jika YA, wajib tambahkan -ing."
            ),
            LessonSection(
                code = "C",
                heading = "Penggunaan dalam Bentuk Negatif & Past/Future",
                explanationId = "Bentuk 'be used to' dan 'get used to' sangat fleksibel dalam kalimat negatif maupun berbagai waktu (present, past, future) untuk menggambarkan kondisi adaptasi seseorang.",
                formulas = listOf(
                    "isn't / wasn't / 'm not + used to + V-ing / noun",
                    "It took (somebody) + waktu + to get used to + V-ing / it"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Sarah wasn't used to working nights. It took her a few months to get used to it.",
                        indonesian = "Sarah tidak terbiasa bekerja malam. Butuh beberapa bulan baginya untuk terbiasa."
                    ),
                    LessonExample(
                        english = "Are you getting used to your new job?",
                        indonesian = "Apakah kamu sudah mulai terbiasa dengan pekerjaan barumu?"
                    ),
                    LessonExample(
                        english = "We aren't used to eating so late in the evening.",
                        indonesian = "Kami tidak terbiasa makan selarut itu di malam hari."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Perbedaan Total: I am used to doing vs I used to do (Unit 18)",
                explanationId = "Jangan pernah tertukar antara keduanya! 'I am used to doing' membahas hal yang terasa biasa/akrab bagimu SEKARANG. Sebaliknya, 'I used to do' hanya dipakai untuk kebiasaan masa lalu yang sekarang sudah tidak dilakukan lagi.",
                formulas = listOf(
                    "I am used to + V-ing   →   terbiasa SEKARANG ('to' = preposisi)",
                    "I used to + V1         →   dulu terbiasa / dulu sering (Unit 18, masa lalu)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm used to driving on the left.",
                        indonesian = "Saya terbiasa menyetir di kiri (sekarang terasa normal)."
                    ),
                    LessonExample(
                        english = "I used to drive to work every day, but these days I usually go by bike.",
                        indonesian = "Dulu saya biasa menyetir ke kantor setiap hari, tetapi sekarang saya biasanya naik sepeda."
                    ),
                    LessonExample(
                        english = "Daniel used to drink a lot of coffee, but he doesn't drink it now.",
                        indonesian = "Daniel dulu biasa minum banyak kopi, tetapi sekarang dia tidak meminumnya lagi."
                    )
                ),
                noteId = "Ingat singkat: ada 'be/get' = terbiasa (+ -ing); tanpa 'be/get' = dulu pernah/sering (+ V1)."
            )
        ),
        keyTakeaways = listOf(
            "be used to = sudah terbiasa; get used to = mulai/proses menjadi terbiasa.",
            "'to' pada be/get used to adalah preposisi, jadi wajib diikuti noun atau verb-ing (BUKAN infinitive).",
            "Beda total: 'I'm used to driving' (terbiasa sekarang) vs 'I used to drive' (kebiasaan masa lalu, Unit 18)."
        )
    )

    val unit62 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 62,
        title = "Verb + preposition + -ing",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 124–125 & kunci hlm. 349",
        summaryId = "Menguasai pola kata kerja yang berpasangan dengan preposisi tetap lalu diikuti verb-ing (seperti succeed in -ing, insist on -ing, look forward to -ing), serta pola dengan objek di tengahnya (verb + object + preposition + -ing seperti accuse ... of, prevent ... from).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "verb + preposition + -ing",
                explanationId = "Banyak kata kerja dalam bahasa Inggris memiliki pasangan preposisi tertentu. Ketika kata kerja tersebut diikuti oleh aksi lain, kata kerja keduanya WAJIB berbentuk -ing.",
                formulas = listOf(
                    "talk about / think of(about) / dream of / approve of + V-ing",
                    "apologise for / decide against / feel like + V-ing",
                    "insist on / succeed in / look forward to + V-ing"
                ),
                examples = listOf(
                    LessonExample(
                        english = "You should apologise for not telling the truth.",
                        indonesian = "Kamu seharusnya meminta maaf karena tidak mengatakan kebenaran."
                    ),
                    LessonExample(
                        english = "We have decided against moving to London.",
                        indonesian = "Kami telah memutuskan untuk tidak pindah ke London."
                    ),
                    LessonExample(
                        english = "I don't feel like going out tonight.",
                        indonesian = "Saya sedang tidak ingin pergi keluar malam ini."
                    ),
                    LessonExample(
                        english = "Has Paul succeeded in finding a job yet?",
                        indonesian = "Apakah Paul sudah berhasil menemukan pekerjaan?"
                    ),
                    LessonExample(
                        english = "Joe insisted on coming with me.",
                        indonesian = "Joe bersikeras ikut bersamaku."
                    ),
                    LessonExample(
                        english = "We finally succeeded in solving the problem.",
                        indonesian = "Kami akhirnya berhasil memecahkan masalah itu."
                    )
                ),
                noteId = "Perhatikan bentuk negatifnya: letakkan 'not' tepat sebelum verb-ing ('apologise for not telling the truth'). Dan pada 'look forward to', kata 'to' adalah preposisi sehingga tetap wajib -ing!"
            ),
            LessonSection(
                code = "B",
                heading = "verb + object + preposition + -ing",
                explanationId = "Beberapa kata kerja meletakkan objek (orang) di antara kata kerja dan preposisi. Setelah preposisi tersebut, kata kerja berikutnya tetap WAJIB berakhiran -ing.",
                formulas = listOf(
                    "accuse / suspect + somebody + OF + V-ing",
                    "congratulate + somebody + ON + V-ing",
                    "prevent + somebody + FROM + V-ing   |   stop + somebody + (from) + V-ing",
                    "thank + somebody + FOR + V-ing   |   apologise TO somebody FOR + V-ing"
                ),
                examples = listOf(
                    LessonExample(
                        english = "He accused me of telling lies.",
                        indonesian = "Dia menuduhku berbohong."
                    ),
                    LessonExample(
                        english = "We congratulated Lisa on winning the first prize.",
                        indonesian = "Kami mengucapkan selamat kepada Lisa atas keberhasilannya memenangkan hadiah pertama."
                    ),
                    LessonExample(
                        english = "The rain didn't stop us from enjoying our holiday.",
                        indonesian = "Hujan tidak menghentikan kami untuk menikmati liburan kami."
                    ),
                    LessonExample(
                        english = "I apologised to them for keeping them waiting.",
                        indonesian = "Saya meminta maaf kepada mereka karena telah membuat mereka menunggu."
                    ),
                    LessonExample(
                        english = "The police stopped the car because they suspected the driver of stealing it.",
                        indonesian = "Polisi menghentikan mobil itu karena mereka mencurigai pengemudinya mencuri mobil tersebut."
                    ),
                    LessonExample(
                        english = "Bad weather prevented the plane from taking off.",
                        indonesian = "Cuaca buruk mencegah pesawat itu lepas landas."
                    ),
                    LessonExample(
                        english = "Kevin thanked me for helping him.",
                        indonesian = "Kevin berterima kasih kepadaku karena telah membantunya."
                    )
                ),
                noteId = "Jangan lupa pasangan preposisi yang tepat: 'succeed IN', 'insist ON', 'congratulate ON', 'accuse/suspect OF', 'prevent/stop FROM', 'thank/apologise FOR'."
            )
        ),
        keyTakeaways = listOf(
            "Hafalkan pasangan tetap: succeed in, insist on, decide against, feel like, look forward to, apologise for (+ -ing).",
            "Pola dengan objek: accuse/suspect sb of, congratulate sb on, prevent/stop sb (from), thank sb for (+ -ing).",
            "Pada 'apologise', gunakan 'apologise TO somebody FOR doing something'.",
            "Untuk bentuk negatif, tempatkan 'not' sebelum -ing (apologise for not telling)."
        )
    )

    val unit63 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 63,
        title = "there's no point in -ing, it's worth -ing etc.",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 126–127 & kunci hlm. 349",
        summaryId = "Mempelajari berbagai ungkapan tetap bahasa Inggris yang selalu diikuti verb-ing, seperti there's no point in, it's no use/good, it's worth, have trouble/difficulty/a problem, spend/waste time, (be) busy, serta go -ing untuk aktivitas dan olahraga.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "there's no point in / it's no use / it's no good + -ing",
                explanationId = "Untuk mengatakan bahwa melakukan suatu tindakan itu sia-sia atau tidak ada gunanya, gunakan ungkapan 'there's no point in doing', 'it's no use doing', atau 'it's no good doing'. Perhatikan perbedaan antara 'no point in -ing' dan 'the point of -ing'.",
                formulas = listOf(
                    "there's no point in + V-ing   |   it's no use + V-ing   |   it's no good + V-ing",
                    "Beda  →  no point IN -ing   vs   the point OF -ing (tujuan/alasan)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "There's no point in having a car if you never use it.",
                        indonesian = "Tidak ada gunanya memiliki mobil jika kamu tidak pernah menggunakannya."
                    ),
                    LessonExample(
                        english = "It's no use worrying about what happened.",
                        indonesian = "Tidak ada gunanya mengkhawatirkan apa yang sudah terjadi."
                    ),
                    LessonExample(
                        english = "There's no point in working if you don't need money.",
                        indonesian = "Tidak ada gunanya bekerja jika kamu tidak membutuhkan uang."
                    ),
                    LessonExample(
                        english = "What's the point of going to university if you don't want to study?",
                        indonesian = "Apa gunanya kuliah jika kamu tidak ingin belajar?"
                    )
                ),
                noteId = "Gunakan preposisi 'in' setelah 'no point', tetapi 'of' setelah 'the point' ('the point of doing')."
            ),
            LessonSection(
                code = "B",
                heading = "it's worth / it's not worth + -ing",
                explanationId = "Gunakan '(be) worth + V-ing' untuk menyatakan apakah suatu hal layak atau pantas dilakukan (sebanding dengan usaha, waktu, atau biayanya).",
                formulas = listOf(
                    "It's worth + V-ing   →   layak / pantas dilakukan",
                    "It's not worth + V-ing   →   tidak layak / percuma dilakukan"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It's a great movie. It's worth seeing.",
                        indonesian = "Itu film yang bagus. Layak untuk ditonton."
                    ),
                    LessonExample(
                        english = "Our flight was very early, so it wasn't worth going to bed.",
                        indonesian = "Penerbangan kami sangat pagi, jadi tidak ada gunanya tidur."
                    ),
                    LessonExample(
                        english = "I live only a short walk from here, so it's not worth taking a taxi.",
                        indonesian = "Saya tinggal hanya sebentar berjalan kaki dari sini, jadi tidak perlu naik taksi."
                    )
                ),
                noteId = "Kamu juga bisa memakai 'be worth + noun' untuk nilai uang atau harga, misalnya 'worth a lot of money'."
            ),
            LessonSection(
                code = "C",
                heading = "have trouble / difficulty / a problem + -ing",
                explanationId = "Ketika menceritakan kesulitan atau masalah saat melakukan sesuatu, langsung gunakan bentuk -ing setelah 'trouble', 'difficulty', atau 'a problem' (tanpa preposisi 'to').",
                formulas = listOf(
                    "have trouble + V-ing",
                    "have difficulty + V-ing   (BUKAN have difficulty to do)",
                    "have a problem + V-ing"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I had no trouble finding a place to stay.",
                        indonesian = "Saya tidak kesulitan menemukan tempat tinggal."
                    ),
                    LessonExample(
                        english = "I had a problem getting a visa.",
                        indonesian = "Saya mengalami masalah saat mengurus visa."
                    ),
                    LessonExample(
                        english = "She had no trouble finding a job.",
                        indonesian = "Dia tidak mengalami kesulitan mencari pekerjaan."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "spend / waste (time) + -ing dan (be) busy + -ing",
                explanationId = "Setelah 'spend (time/money)', 'waste (time/money)', dan 'be busy', kata kerja aktivitas yang menyertainya selalu berbentuk -ing.",
                formulas = listOf(
                    "spend / waste + (time / money) + V-ing",
                    "be busy + V-ing"
                ),
                examples = listOf(
                    LessonExample(
                        english = "He spent hours trying to repair the clock.",
                        indonesian = "Dia menghabiskan berjam-jam mencoba memperbaiki jam itu."
                    ),
                    LessonExample(
                        english = "She was too busy doing other things.",
                        indonesian = "Dia terlalu sibuk melakukan hal-hal lain."
                    ),
                    LessonExample(
                        english = "How much time do you spend going to and from work?",
                        indonesian = "Berapa banyak waktu yang kamu habiskan untuk pergi dan pulang kerja?"
                    )
                )
            ),
            LessonSection(
                code = "E",
                heading = "go + -ing (Olahraga & Aktivitas)",
                explanationId = "Untuk menyebut berbagai olahraga dan aktivitas rekreasi atau belanja, bahasa Inggris menggunakan pola 'go + verb-ing'.",
                formulas = listOf(
                    "go sailing / swimming / fishing / riding / hiking",
                    "go skiing / jogging / camping / shopping"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It was a very hot day, so we went swimming in the lake.",
                        indonesian = "Hari itu sangat panas, jadi kami pergi berenang di danau."
                    ),
                    LessonExample(
                        english = "How often do you go shopping?",
                        indonesian = "Seberapa sering kamu pergi berbelanja?"
                    ),
                    LessonExample(
                        english = "We went camping in the mountains last weekend.",
                        indonesian = "Kami pergi berkemah di pegunungan akhir pekan lalu."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Gunakan -ing setelah: there's no point in, it's no use, it's no good, dan it's (not) worth.",
            "Hati-hati: 'no point IN -ing' vs 'the point OF -ing'.",
            "Gunakan -ing langsung setelah: have trouble/difficulty/a problem, spend/waste time, dan (be) busy.",
            "Gunakan 'go + -ing' untuk olahraga dan aktivitas seperti swimming, fishing, hiking, camping, shopping."
        )
    )
}
