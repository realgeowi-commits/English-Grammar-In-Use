package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons106To110 {

    val unit106 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 106,
        title = "Comparative 2 (much better / any better etc.)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 212–213",
        summaryId = "Memperluas penggunaan bentuk perbandingan (comparative) dengan kata penguat (much, a lot, far, a bit, a little, slightly), bentuk any/no + comparative, pengulangan komparatif (better and better), pola sebab-akibat berbanding lurus (the ... the ...), serta perbedaan older dan elder.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Penguat Sebelum Komparatif (much, a lot, far, a bit, a little, slightly)",
                explanationId = "Sebelum bentuk comparative, kita dapat menambahkan kata penguat untuk menunjukkan seberapa besar perbedaannya. Gunakan 'much', 'a lot', atau 'far' untuk perbedaan besar (= jauh lebih), dan gunakan 'a bit', 'a little', atau 'slightly' untuk perbedaan kecil (= sedikit lebih).",
                formulas = listOf(
                    "Jauh lebih    →  much / a lot / far + comparative",
                    "Sedikit lebih →  a bit / a little / slightly + comparative",
                    "✗  very better / very more expensive   ✓  much better / far more expensive"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I feel much better now.",
                        indonesian = "Saya merasa jauh lebih baik sekarang."
                    ),
                    LessonExample(
                        english = "It's a lot more expensive.",
                        indonesian = "Harganya jauh lebih mahal."
                    ),
                    LessonExample(
                        english = "Could you speak a bit more slowly?",
                        indonesian = "Bisakah kamu berbicara sedikit lebih pelan?"
                    ),
                    LessonExample(
                        english = "This bag is slightly heavier than the other one.",
                        indonesian = "Tas ini sedikit lebih berat daripada tas yang satunya."
                    ),
                    LessonExample(
                        english = "This bag is too small. I need something much bigger.",
                        indonesian = "Tas ini terlalu kecil. Saya butuh sesuatu yang jauh lebih besar."
                    ),
                    LessonExample(
                        english = "I'm afraid the problem is far more complicated than it seems.",
                        indonesian = "Sayangnya masalahnya jauh lebih rumit daripada kelihatannya."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "any dan no + Comparative",
                explanationId = "Kita dapat menggunakan 'any' dan 'no' sebelum bentuk comparative (any longer, any better, no bigger, any further). Bentuk 'no + comparative' memiliki arti yang sama dengan 'not any + comparative'. 'any + comparative' juga sering digunakan dalam kalimat tanya.",
                formulas = listOf(
                    "not ... any + comparative   ↔   no + comparative",
                    "Pertanyaan:  Do you feel any better?",
                    "Contoh:  no bigger than ours  =  isn't any bigger than ours"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm not waiting any longer.",
                        indonesian = "Saya tidak mau menunggu lebih lama lagi."
                    ),
                    LessonExample(
                        english = "Their apartment is no bigger than ours. (atau: isn't any bigger than ours)",
                        indonesian = "Apartemen mereka tidak lebih besar daripada milik kami."
                    ),
                    LessonExample(
                        english = "Do you feel any better?",
                        indonesian = "Apakah kamu merasa sedikit lebih baik?"
                    ),
                    LessonExample(
                        english = "I need to stop for a rest. I can't walk any further/farther.",
                        indonesian = "Saya perlu berhenti untuk beristirahat. Saya tidak sanggup berjalan lebih jauh lagi."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Pengulangan Komparatif (better and better, more and more ...)",
                explanationId = "Ulangi bentuk comparative dengan 'and' (better and better, bigger and bigger, more and more ...) untuk menyatakan perubahan yang berlangsung terus-menerus atau semakin lama semakin meningkat.",
                formulas = listOf(
                    "Kata pendek   →  -er and -er          (better and better, bigger and bigger)",
                    "Kata panjang  →  more and more + adj  (more and more expensive)",
                    "Kata benda    →  more and more + noun (more and more tourists)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Your English is getting better and better.",
                        indonesian = "Bahasa Inggrismu semakin lama semakin bagus."
                    ),
                    LessonExample(
                        english = "More and more tourists are visiting this part of the country.",
                        indonesian = "Semakin banyak turis yang mengunjungi bagian negara ini."
                    ),
                    LessonExample(
                        english = "That hole in your sweater is getting bigger and bigger.",
                        indonesian = "Lubang di swetermu semakin lama semakin besar."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Pola the ... the ... (= semakin ... semakin ...)",
                explanationId = "Gunakan pola 'the + comparative ..., the + comparative ...' untuk menyatakan bahwa satu hal bergantung pada atau berubah seiring dengan hal lain ('semakin ..., semakin ...').",
                formulas = listOf(
                    "the + comparative (+ klausa),  the + comparative (+ klausa)",
                    "Ungkapan singkat:  The sooner the better. (= Semakin cepat semakin baik.)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The sooner the better.",
                        indonesian = "Semakin cepat semakin baik."
                    ),
                    LessonExample(
                        english = "The sooner we leave, the earlier we'll arrive.",
                        indonesian = "Semakin cepat kita berangkat, semakin awal kita akan tiba."
                    ),
                    LessonExample(
                        english = "The younger you are, the easier it is to learn.",
                        indonesian = "Semakin muda usiamu, semakin mudah untuk belajar."
                    ),
                    LessonExample(
                        english = "The more expensive the hotel, the better the service.",
                        indonesian = "Semakin mahal hotelnya, semakin baik pelayanannya."
                    ),
                    LessonExample(
                        english = "The more tired you are, the harder it is to concentrate.",
                        indonesian = "Semakin lelah kamu, semakin sulit untuk berkonsentrasi."
                    ),
                    LessonExample(
                        english = "The more electricity you use, the higher your bill will be.",
                        indonesian = "Semakin banyak listrik yang kamu gunakan, semakin tinggi tagihanmu nanti."
                    )
                )
            ),
            LessonSection(
                code = "E",
                heading = "older vs elder",
                explanationId = "Kita bisa memakai 'elder' ATAU 'older' saat membicarakan anggota keluarga dan posisinya di depan kata benda (my elder sister / my older sister). Namun, kita TIDAK BISA memakai 'elder' sebelum 'than' — selalu gunakan 'older than'.",
                formulas = listOf(
                    "Anggota keluarga + noun  →  my elder sister  /  my older sister",
                    "Dengan 'than'            →  ✓  older than me    ✗  elder than me"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Jane's elder/older sister is a nurse.",
                        indonesian = "Kakak perempuan Jane adalah seorang perawat."
                    ),
                    LessonExample(
                        english = "My sister is older than me.",
                        indonesian = "Kakak perempuan saya lebih tua daripada saya."
                    )
                ),
                noteId = "Jangan gunakan 'very' sebelum comparative (✗ very better, ✗ very bigger). Gunakan 'much', 'a lot', atau 'far'."
            )
        ),
        keyTakeaways = listOf(
            "Gunakan much / a lot / far (= jauh lebih) dan a bit / a little / slightly (= sedikit lebih) sebelum comparative.",
            "Gunakan pengulangan komparatif (bigger and bigger, more and more) untuk perubahan berkelanjutan, dan pola 'the ..., the ...' untuk 'semakin ..., semakin ...'.",
            "'elder' hanya dipakai untuk anggota keluarga sebelum noun; sebelum 'than' wajib memakai 'older'."
        )
    )

    val unit107 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 107,
        title = "Comparative 3 (as ... as / than)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 214–215",
        summaryId = "Menguasai pola perbandingan kesetaraan dan ketidaksamaan menggunakan not as ... as, less ... than, as ... as dalam kalimat positif/tanya serta kelipatan (twice as ... as), pola the same as, serta pilihan kata ganti setelah than dan as.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "not as ... as (atau not so ... as) dan less ... than",
                explanationId = "Untuk menyatakan sesuatu tidak setinggi/secepat/sebaik hal lain, gunakan 'not as + adj/adv + as' (bentuk 'not so ... as' juga benar pada kalimat negatif, tetapi 'not as ... as' lebih umum). Kita juga bisa menggunakan 'less ... than' dengan makna yang sepadan.",
                formulas = listOf(
                    "not as + adjective / adverb + as   (atau: not so ... as)",
                    "less + adjective / uncountable noun + than",
                    "not as many + plural noun + as   |   not as much + uncountable + as"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Jack isn't as old as he looks.",
                        indonesian = "Jack tidak setua kelihatannya."
                    ),
                    LessonExample(
                        english = "Lisa didn't do as well in the exam as she had hoped.",
                        indonesian = "Lisa tidak mengerjakan ujian sebaik yang dia harapkan."
                    ),
                    LessonExample(
                        english = "I spent less money than you.",
                        indonesian = "Saya menghabiskan lebih sedikit uang daripada kamu."
                    ),
                    LessonExample(
                        english = "My salary isn't as high as yours.",
                        indonesian = "Gaji saya tidak setinggi gajimu."
                    ),
                    LessonExample(
                        english = "The station wasn't as far as I thought.",
                        indonesian = "Stasiunnya tidak sejauh yang saya kira."
                    ),
                    LessonExample(
                        english = "There aren't as many students in this class as in the other one.",
                        indonesian = "Tidak sebanyak itu murid di kelas ini dibandingkan dengan kelas yang satunya."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "as ... as dalam Kalimat Positif/Tanya & Kelipatan (twice as ... as)",
                explanationId = "Pola 'as ... as' juga digunakan dalam kalimat positif dan kalimat tanya (misalnya 'as fast as I could', 'as soon as possible'). Untuk menyatakan kelipatan dua kali, tiga kali, atau setengahnya, gunakan 'twice as ... as', 'three times as ... as', dst. (BUKAN 'twice more ... than').",
                formulas = listOf(
                    "as + adj/adv + as ...   →  as fast as I could / as soon as possible",
                    "Kelipatan               →  twice / three times + as + adj + as",
                    "✗  twice heavier than   ✓  twice as heavy as"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I got here as fast as I could.",
                        indonesian = "Saya sampai di sini secepat yang saya bisa."
                    ),
                    LessonExample(
                        english = "Can you send me the information as soon as possible?",
                        indonesian = "Bisakah kamu mengirim informasi itu kepadaku sesegera mungkin?"
                    ),
                    LessonExample(
                        english = "Petrol is twice as expensive as it was a few years ago.",
                        indonesian = "Bensin sekarang dua kali lebih mahal daripada beberapa tahun yang lalu."
                    ),
                    LessonExample(
                        english = "Their house is about three times as big as ours.",
                        indonesian = "Rumah mereka kira-kira tiga kali lebih besar daripada rumah kami."
                    ),
                    LessonExample(
                        english = "Mine is twice as heavy as yours.",
                        indonesian = "Milikku dua kali lebih berat daripada milikmu."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "the same as (BUKAN the same like)",
                explanationId = "Untuk menyatakan bahwa dua hal sama, selalu pasangkan 'the same' dengan 'as' ('the same ... as'). Jangan pernah menggunakan 'the same like' atau 'the same than'.",
                formulas = listOf(
                    "✓  the same + (noun) + as",
                    "✗  the same like / the same than"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Laura's salary is the same as mine.",
                        indonesian = "Gaji Laura sama dengan gajiku."
                    ),
                    LessonExample(
                        english = "David is the same age as James.",
                        indonesian = "David seumuran dengan James."
                    ),
                    LessonExample(
                        english = "Your hair is the same colour as mine.",
                        indonesian = "Warna rambutmu sama dengan warna rambutku."
                    ),
                    LessonExample(
                        english = "I arrived at the same time as you.",
                        indonesian = "Saya tiba pada waktu yang sama denganmu."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "than me / than I am dan as him / as he is",
                explanationId = "Setelah 'than' dan 'as', dalam bahasa Inggris sehari-hari lebih umum memakai kata ganti objek (me, him, her, us, them) jika tidak ada kata kerja sesudahnya. Jika diikuti kata kerja bantu (am, is, can, did, dll.), gunakan kata ganti subjek (I, he, she, we, they).",
                formulas = listOf(
                    "Tanpa kata kerja   →  than me / as him (sangat umum & alami)",
                    "Dengan kata kerja  →  than I am / as he can (lebih formal & lengkap)",
                    "Hindari menulis hanya 'than I' tanpa kata kerja dalam percakapan biasa."
                ),
                examples = listOf(
                    LessonExample(
                        english = "You're taller than me. / You're taller than I am.",
                        indonesian = "Kamu lebih tinggi daripadaku."
                    ),
                    LessonExample(
                        english = "I can't run as fast as him. / I can't run as fast as he can.",
                        indonesian = "Saya tidak bisa berlari secepat dia."
                    )
                ),
                noteId = "Ingat: setelah 'as ... as', kata sifat tetap dalam bentuk dasar (as tall as, BUKAN as taller as)."
            )
        ),
        keyTakeaways = listOf(
            "Gunakan 'not as ... as' (atau 'less ... than') untuk perbandingan tidak setara; kata sifat tetap bentuk dasar di antara as ... as.",
            "Untuk kelipatan, selalu pakai 'twice as ... as' atau 'three times as ... as'.",
            "Gunakan 'the same as' (jangan pernah 'the same like'), dan 'than me / than I am' setelah than/as."
        )
    )

    val unit108 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 108,
        title = "Superlative (the longest / the most enjoyable etc.)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 216–217",
        summaryId = "Mempelajari pembentukan bentuk superlative (-est dan most ...) dengan kata sandang the/my/your, bentuk tidak beraturan (best, worst, furthest/farthest), perbedaan oldest vs eldest, pilihan preposisi in vs of, serta penggunaan Present Perfect + ever.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Bentuk -est vs most ... dan Bentuk Irregular",
                explanationId = "Superlative digunakan untuk membandingkan satu hal dengan seluruh kelompoknya ('paling ...' / 'ter-...'). Kata sifat pendek (1 suku kata) memakai '-est', kata 2 suku kata berakhiran '-y' menjadi '-iest', dan kata sifat panjang memakai 'most ...'. Superlative hampir selalu diawali 'the' atau kata ganti milik (my, your, their).",
                formulas = listOf(
                    "Kata pendek    →  the + adj + -est       (the longest, the hottest)",
                    "Akhiran -y     →  the + -iest            (the easiest, the funniest)",
                    "Kata panjang   →  the most + adj         (the most famous, the most enjoyable)",
                    "Irregular      →  good → best  |  bad → worst  |  far → furthest / farthest"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Yesterday was the hottest day of the year.",
                        indonesian = "Kemarin adalah hari terpanas tahun ini."
                    ),
                    LessonExample(
                        english = "The Louvre is one of the most famous museums in the world.",
                        indonesian = "Louvre adalah salah satu museum paling terkenal di dunia."
                    ),
                    LessonExample(
                        english = "It was the worst day of my life.",
                        indonesian = "Itu adalah hari terburuk dalam hidupku."
                    ),
                    LessonExample(
                        english = "Sarah is one of the most honest people I know.",
                        indonesian = "Sarah adalah salah satu orang paling jujur yang saya kenal."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Penggunaan 'the' atau Possessive (my/your/their)",
                explanationId = "Di depan bentuk superlative kita biasanya meletakkan 'the', atau kata sifat kepemilikan seperti 'my', 'your', 'his', 'their'. Jangan lupa memakai kata benda jamak setelah frasa 'one of the + superlative + plural noun'.",
                formulas = listOf(
                    "the / my / your + superlative + noun",
                    "one of the + superlative + PLURAL noun  (one of the best students)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "She's one of the best students in the class.",
                        indonesian = "Dia adalah salah satu murid terbaik di kelas."
                    ),
                    LessonExample(
                        english = "Everest is the highest mountain in the world.",
                        indonesian = "Everest adalah gunung tertinggi di dunia."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "oldest vs eldest",
                explanationId = "Bentuk superlative dari 'old' adalah 'oldest'. Kita juga dapat menggunakan 'eldest' KHUSUS untuk anggota keluarga (my eldest son / their eldest daughter). Untuk bangunan, kota, atau benda lain, wajib memakai 'oldest' (BUKAN eldest).",
                formulas = listOf(
                    "Anggota keluarga  →  the eldest / the oldest  (Their eldest/oldest son is 13.)",
                    "Bangunan / benda  →  ✓  the oldest building    ✗  the eldest building"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Their eldest (or oldest) son is 13.",
                        indonesian = "Putra tertua mereka berusia 13 tahun."
                    ),
                    LessonExample(
                        english = "That church is the oldest building in the town.",
                        indonesian = "Gereja itu adalah bangunan tertua di kota ini."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Preposisi in vs of Setelah Superlative",
                explanationId = "Setelah superlative, gunakan 'in' untuk tempat, organisasi, atau kelompok orang (in the world, in the hotel, in the class, in South America). Gunakan 'of' untuk periode waktu atau rentang kehidupan (of the year, of my life, of the week).",
                formulas = listOf(
                    "in  →  tempat / organisasi / kelompok  (in the world, in the class, in the hotel)",
                    "of  →  periode waktu                   (of the year, of my life, of the day)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It's the largest country in South America.",
                        indonesian = "Itu adalah negara terbesar di Amerika Selatan."
                    ),
                    LessonExample(
                        english = "What's the longest river in the world?",
                        indonesian = "Apa sungai terpanjang di dunia?"
                    ),
                    LessonExample(
                        english = "Yesterday was the hottest day of the year.",
                        indonesian = "Kemarin adalah hari terpanas dalam setahun."
                    )
                )
            ),
            LessonSection(
                code = "E",
                heading = "Superlative + Present Perfect (have/has + ever + V3)",
                explanationId = "Kita sangat sering menggunakan Present Perfect ('have/has + ever + past participle') setelah bentuk superlative untuk membicarakan pengalaman terbaik, terburuk, atau paling berkesan seumur hidup.",
                formulas = listOf(
                    "the + superlative + noun + subject + have/has + ever + V3"
                ),
                examples = listOf(
                    LessonExample(
                        english = "What's the most important decision you've ever made?",
                        indonesian = "Apa keputusan paling penting yang pernah kamu buat?"
                    ),
                    LessonExample(
                        english = "What's the most expensive thing you've ever bought?",
                        indonesian = "Apa barang termahal yang pernah kamu beli?"
                    ),
                    LessonExample(
                        english = "That's the funniest joke I've ever heard.",
                        indonesian = "Itu adalah lelucon paling lucu yang pernah saya dengar."
                    )
                ),
                noteId = "Hindari memakai 'of the world' atau 'in my life' secara tertukar — gunakan 'in the world' dan 'of my life'."
            )
        ),
        keyTakeaways = listOf(
            "Superlative: the + -est (kata pendek), the + -iest (-y), the most ... (kata panjang), irregular: best, worst, furthest/farthest.",
            "'eldest' hanya untuk anggota keluarga; untuk bangunan atau benda wajib memakai 'the oldest'.",
            "Pakai 'in' untuk tempat/kelompok (in the world, in the class), 'of' untuk periode waktu (of the year, of my life), serta Present Perfect + ever."
        )
    )

    val unit109 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 109,
        title = "Word order 1: verb + object; place and time",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 218–219",
        summaryId = "Memahami aturan dasar urutan kata bahasa Inggris: menjaga verb dan object tetap berdampingan tanpa disisipi kata keterangan di tengahnya, serta meletakkan keterangan tempat (place) sebelum keterangan waktu (time).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Verb + Object Harus Berdampingan",
                explanationId = "Dalam bahasa Inggris, kata kerja (verb) dan objeknya (object) umumnya berjalan berdampingan. Jangan memisahkan verb dan object dengan meletakkan kata keterangan (seperti very much, fluently, easily, quickly, all the time) di antara keduanya.",
                formulas = listOf(
                    "✓  Subject + Verb + Object + Adverb",
                    "✗  Subject + Verb + Adverb + Object",
                    "✓  I like my job very much.    ✗  I like very much my job."
                ),
                examples = listOf(
                    LessonExample(
                        english = "I like my job very much.",
                        indonesian = "Saya sangat menyukai pekerjaan saya."
                    ),
                    LessonExample(
                        english = "Our guide spoke English fluently.",
                        indonesian = "Pemandu kami berbicara bahasa Inggris dengan fasih."
                    ),
                    LessonExample(
                        english = "I also lost my passport.",
                        indonesian = "Saya juga kehilangan paspor saya."
                    ),
                    LessonExample(
                        english = "Joe doesn't like football very much.",
                        indonesian = "Joe tidak begitu menyukai sepak bola."
                    ),
                    LessonExample(
                        english = "Dan won the race easily.",
                        indonesian = "Dan memenangkan perlombaan itu dengan mudah."
                    ),
                    LessonExample(
                        english = "I ate my breakfast quickly and went out.",
                        indonesian = "Saya makan sarapan saya dengan cepat lalu keluar."
                    ),
                    LessonExample(
                        english = "Sam watches TV all the time.",
                        indonesian = "Sam menonton TV sepanjang waktu."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Posisi Keterangan Tempat (Place)",
                explanationId = "Keterangan tempat (place) biasanya diletakkan setelah kata kerja (atau setelah objek jika kata kerja memiliki objek). Contoh: 'go to work', 'live in a city', 'take the children to the zoo', 'give somebody a lift home'.",
                formulas = listOf(
                    "Verb + Place                  →  walk to work / live in London",
                    "Verb + Object + Place         →  take the children to the zoo"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We took the children to the zoo.",
                        indonesian = "Kami membawa anak-anak ke kebun binatang."
                    ),
                    LessonExample(
                        english = "I met a friend of mine on my way home.",
                        indonesian = "Saya bertemu seorang teman saya dalam perjalanan pulang."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Urutan Place (Tempat) → Time (Waktu)",
                explanationId = "Jika dalam satu kalimat terdapat keterangan tempat (where) dan keterangan waktu (when / how long / how often), letakkan TEMPAT terlebih dahulu, baru WAKTU. Namun, keterangan waktu juga boleh diletakkan di awal kalimat untuk penekanan.",
                formulas = listOf(
                    "✓  Verb (+ Object) + PLACE + TIME",
                    "✗  Verb (+ Object) + TIME + PLACE",
                    "Penekanan waktu:  TIME + Subject + Verb (+ Object) + PLACE"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Ben walks to work every morning.",
                        indonesian = "Ben berjalan kaki ke tempat kerja setiap pagi."
                    ),
                    LessonExample(
                        english = "They've lived in the same house for a long time.",
                        indonesian = "Mereka sudah tinggal di rumah yang sama untuk waktu yang lama."
                    ),
                    LessonExample(
                        english = "Sarah gave me a lift home after the party.",
                        indonesian = "Sarah memberiku tumpangan pulang setelah pesta."
                    ),
                    LessonExample(
                        english = "On Monday I'm going to Paris.",
                        indonesian = "Pada hari Senin saya akan pergi ke Paris."
                    ),
                    LessonExample(
                        english = "Why did you come home so late?",
                        indonesian = "Kenapa kamu pulang begitu larut?"
                    ),
                    LessonExample(
                        english = "Lisa left her umbrella in a restaurant last night.",
                        indonesian = "Lisa meninggalkan payungnya di sebuah restoran tadi malam."
                    ),
                    LessonExample(
                        english = "Anna has been teaching Italian in London for the last three years.",
                        indonesian = "Anna telah mengajar bahasa Italia di London selama tiga tahun terakhir."
                    )
                ),
                noteId = "Hati-hati terpengaruh urutan bahasa Indonesia! Dalam bahasa Indonesia kita sering berkata 'saya sangat suka pekerjaan saya', tetapi dalam bahasa Inggris wajib 'I like my job very much'."
            )
        ),
        keyTakeaways = listOf(
            "Verb dan Object harus selalu berdampingan (I like my job very much, BUKAN I like very much my job).",
            "Jika ada tempat dan waktu di akhir kalimat, selalu dahulukan Place lalu Time (walks to work every morning).",
            "Keterangan waktu boleh dipindahkan ke awal kalimat untuk penekanan (On Monday I'm going to Paris.)."
        )
    )

    val unit110 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 110,
        title = "Word order 2: adverbs with the verb",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 220–221",
        summaryId = "Menguasai penempatan kata keterangan (adverbs) di tengah kalimat seperti always, also, probably, usually, hardly ever, already, dan still bersama kata kerja satu kata, to be, kata kerja bantu, bentuk negatif, serta posisi all dan both.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Adverb di Tengah Kalimat dengan Kata Kerja 1 Kata",
                explanationId = "Beberapa kata keterangan seperti always, also, probably, usually, almost, hardly ever, rarely, already, never, definitely, even, dan still diletakkan di tengah kalimat bersama kata kerja. Jika kata kerjanya hanya SATU kata (misalnya drives, cooked, have to), letakkan adverb SEBELUM kata kerja tersebut.",
                formulas = listOf(
                    "Subject + ADVERB + Verb (1 kata)",
                    "Termasuk 'have to':  Subject + ADVERB + have to + V1"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Emily always drives to work.",
                        indonesian = "Emily selalu menyetir ke tempat kerja."
                    ),
                    LessonExample(
                        english = "I cleaned the house and also cooked the dinner.",
                        indonesian = "Saya membersihkan rumah dan juga memasak makan malam."
                    ),
                    LessonExample(
                        english = "I always have to phone him.",
                        indonesian = "Saya selalu harus meneleponnya."
                    ),
                    LessonExample(
                        english = "I usually have a shower in the morning.",
                        indonesian = "Saya biasanya mandi di pagi hari."
                    ),
                    LessonExample(
                        english = "Steve hardly ever gets angry.",
                        indonesian = "Steve hampir tidak pernah marah."
                    ),
                    LessonExample(
                        english = "I always have to repeat things.",
                        indonesian = "Saya selalu harus mengulang hal-hal."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Posisi Adverb Setelah am / is / are / was / were",
                explanationId = "Jika kata kerja utamanya adalah 'to be' (am, is, are, was, were), letakkan adverb SETELAH to be (bukan sebelumnya).",
                formulas = listOf(
                    "Subject + am / is / are / was / were + ADVERB + ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "We were also hungry.",
                        indonesian = "Kami juga lapar."
                    ),
                    LessonExample(
                        english = "You're always late.",
                        indonesian = "Kamu selalu terlambat."
                    ),
                    LessonExample(
                        english = "When I arrived, my friends were already there.",
                        indonesian = "Ketika saya tiba, teman-teman saya sudah ada di sana."
                    ),
                    LessonExample(
                        english = "She's hardly ever at home.",
                        indonesian = "Dia hampir tidak pernah berada di rumah."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Kata Kerja 2 Kata atau Lebih & Pengecualian 'probably'",
                explanationId = "Jika kata kerjanya terdiri dari 2 kata atau lebih (misalnya can remember, have been, will be), letakkan adverb SETELAH kata kerja bantu PERTAMA (verb 1 + adverb + verb 2). Pengecualian penting: 'probably' (serta certainly/definitely) diletakkan SEBELUM bentuk negatif (probably won't, BUKAN won't probably).",
                formulas = listOf(
                    "Subject + Auxiliary 1 + ADVERB + Main Verb  (can never remember / have always been)",
                    "Kalimat tanya:  Auxiliary + Subject + ADVERB + Verb?  (Do you still work ...?)",
                    "Negatif dengan probably:  ✓  I probably won't ...   ✗  I won't probably ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "I can never remember her name.",
                        indonesian = "Saya tidak pernah bisa mengingat namanya."
                    ),
                    LessonExample(
                        english = "You've always been very kind.",
                        indonesian = "Kamu selalu sangat baik hati."
                    ),
                    LessonExample(
                        english = "Do you still work for the same company?",
                        indonesian = "Apakah kamu masih bekerja untuk perusahaan yang sama?"
                    ),
                    LessonExample(
                        english = "I probably won't see you.",
                        indonesian = "Saya mungkin tidak akan bertemu kamu."
                    ),
                    LessonExample(
                        english = "Thanks for the invitation, but I probably won't be able to come to the party.",
                        indonesian = "Terima kasih atas undangannya, tetapi saya mungkin tidak akan bisa datang ke pesta."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Posisi 'all' dan 'both'",
                explanationId = "Kata 'all' dan 'both' mengikuti aturan posisi yang persis sama dengan adverb di atas: sebelum kata kerja 1 kata, setelah to be (am/is/are/was/were), dan setelah kata kerja bantu pertama.",
                formulas = listOf(
                    "Subject + all / both + Verb (1 kata)     →  We all felt ill.",
                    "Subject + be + all / both                →  My parents are both teachers.",
                    "Subject + Aux 1 + all / both + Verb 2    →  Mark and Amy were both born in Manchester."
                ),
                examples = listOf(
                    LessonExample(
                        english = "We all felt ill.",
                        indonesian = "Kami semua merasa sakit."
                    ),
                    LessonExample(
                        english = "My parents are both teachers.",
                        indonesian = "Kedua orang tua saya adalah guru."
                    ),
                    LessonExample(
                        english = "Mark and Amy were both born in Manchester.",
                        indonesian = "Mark dan Amy keduanya lahir di Manchester."
                    )
                )
            ),
            LessonSection(
                code = "E",
                heading = "Adverb Sebelum Kata Kerja Bantu di Akhir Kalimat Pendek",
                explanationId = "Terkadang kita menggunakan kata kerja bantu (is, was, can, will, does, dll.) di akhir kalimat pendek tanpa mengulang kata kerja utamanya. Dalam posisi ini, adverb diletakkan SEBELUM kata kerja bantu tersebut.",
                formulas = listOf(
                    "✓  ... but he always is.     ✗  ... but he is always.",
                    "✓  ... and I still do.       ✓  ... but she never does."
                ),
                examples = listOf(
                    LessonExample(
                        english = "He always says he won't be late, but he always is.",
                        indonesian = "Dia selalu bilang tidak akan terlambat, tetapi dia selalu terlambat."
                    ),
                    LessonExample(
                        english = "I've never done it and I never will.",
                        indonesian = "Saya belum pernah melakukannya dan tidak akan pernah."
                    )
                ),
                noteId = "Perhatikan perbedaan: di kalimat biasa 'He is always late' (to be dulu, lalu always), tetapi di akhir kalimat pendek 'but he always is' (always dulu, lalu is)."
            )
        ),
        keyTakeaways = listOf(
            "Kata kerja 1 kata → adverb sebelum verb (always drives, always have to); dengan to be → adverb setelah am/is/are/was/were (were already there).",
            "Kata kerja 2+ kata → adverb setelah kata kerja bantu pertama (can never remember, have always been), kecuali 'probably' sebelum negatif (probably won't).",
            "'all' dan 'both' mengikuti aturan posisi yang sama, dan di akhir kalimat pendek adverb diletakkan sebelum auxiliary (he always is)."
        )
    )
}
