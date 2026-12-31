package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons72To75 {

    val unit72 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 72,
        title = "a/an and the",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 144–145 & kunci hlm. 351",
        summaryId = "Membedakan penggunaan a/an (penyebutan pertama kali atau benda belum spesifik) dengan the (pendengar sudah mengetahui benda/orang spesifik yang dimaksud atau jelas dari konteks). Juga mencakup penggunaan a/an untuk frekuensi dan harga satuan.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "a/an (Pertama Kali / Belum Spesifik) vs the (Spesifik)",
                explanationId = "Gunakan 'a/an' saat menyebutkan sesuatu untuk pertama kalinya atau ketika pendengar belum tahu benda/orang mana yang dimaksud. Gunakan 'the' saat benda/orang itu sudah disebutkan sebelumnya atau jelas spesifik yang dimaksud.",
                formulas = listOf(
                    "Penyebutan ke-1 (belum spesifik)  →  a/an + singular noun",
                    "Penyebutan ke-2 / sudah spesifik   →  the + noun",
                    "Tim sat down on a chair. (kursi mana saja)  vs  the chair nearest the door (kursi spesifik)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I had a sandwich and an apple for lunch. The sandwich wasn't very good, but the apple was nice.",
                        indonesian = "Saya makan sebuah roti lapis dan sebuah apel untuk makan siang. Roti lapisnya kurang enak, tetapi apelnya enak."
                    ),
                    LessonExample(
                        english = "Tim sat down on a chair. / Tim sat down on the chair nearest the door.",
                        indonesian = "Tim duduk di sebuah kursi. / Tim duduk di kursi yang paling dekat dengan pintu."
                    ),
                    LessonExample(
                        english = "We stayed at a very cheap hotel. / The hotel where we stayed was very cheap.",
                        indonesian = "Kami menginap di hotel yang sangat murah. / Hotel tempat kami menginap itu sangat murah."
                    ),
                    LessonExample(
                        english = "This morning I bought a book and a magazine. The book is in my bag, but I can't remember where I put the magazine.",
                        indonesian = "Pagi ini saya membeli sebuah buku dan sebuah majalah. Bukunya ada di tas saya, tetapi saya tidak ingat di mana saya menaruh majalahnya."
                    ),
                    LessonExample(
                        english = "I saw an accident this morning. A car crashed into a tree. The driver of the car wasn't hurt, but the car was badly damaged.",
                        indonesian = "Saya melihat kecelakaan pagi ini. Sebuah mobil menabrak pohon. Pengemudi mobil itu tidak terluka, tetapi mobilnya rusak parah."
                    )
                )
            ),
            LessonSection(
                code = "B–C",
                heading = "Menggunakan 'the' Saat Konteksnya Sudah Jelas",
                explanationId = "Kita memakai 'the' walaupun benda itu baru pertama kali disebut jika konteks di sekitar kita sudah membuatnya jelas (bagian ruangan, kota, toko, atau tempat/profesi langganan).",
                formulas = listOf(
                    "Bagian ruangan / kota / toko  →  the light, the door, the station, the airport, the manager",
                    "Tempat/layanan langganan      →  go to the bank / the post office / the doctor / the dentist",
                    "Bukan tempat langganan        →  Is there a bank near here? / My sister is a dentist."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Can you turn off the light?",
                        indonesian = "Bisakah kamu mematikan lampunya?"
                    ),
                    LessonExample(
                        english = "I took a taxi to the station.",
                        indonesian = "Saya naik taksi ke stasiun."
                    ),
                    LessonExample(
                        english = "I'd like to speak to the manager.",
                        indonesian = "Saya ingin berbicara dengan manajernya."
                    ),
                    LessonExample(
                        english = "There isn't an airport near where I live. The nearest airport is 70 miles away.",
                        indonesian = "Tidak ada bandara di dekat tempat tinggal saya. Bandara terdekat berjarak 70 mil."
                    ),
                    LessonExample(
                        english = "We had dinner in the best restaurant in town.",
                        indonesian = "Kami makan malam di restoran terbaik di kota."
                    )
                ),
                noteId = "Jika menyebut keberadaan bank secara umum ('Is there a bank near here?') atau profesi seseorang ('My sister is a dentist'), gunakan 'a/an', bukan 'the'."
            ),
            LessonSection(
                code = "D",
                heading = "a/an untuk Frekuensi dan Harga Satuan",
                explanationId = "Gunakan 'a/an' (bukan 'the') ketika menyatakan berapa kali dalam periode tertentu, jam kerja per hari, atau harga per satuan ukuran/berat.",
                formulas = listOf(
                    "Frekuensi  →  once a week / twice a month / three times a day",
                    "Harga      →  £1.50 a kilo / €2 a litre",
                    "Durasi     →  eight hours a day / five days a week"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I go to the gym three times a week.",
                        indonesian = "Saya pergi ke pusat kebugaran tiga kali seminggu."
                    ),
                    LessonExample(
                        english = "Apples are £1.50 a kilo.",
                        indonesian = "Apel berharga £1,50 per kilogram."
                    ),
                    LessonExample(
                        english = "He works eight hours a day.",
                        indonesian = "Dia bekerja delapan jam sehari."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Gunakan 'a/an' untuk penyebutan pertama kali atau benda yang belum spesifik; gunakan 'the' saat sudah jelas benda mana yang dimaksud.",
            "Gunakan 'the' untuk bagian ruangan/kota/toko (the light, the station, the manager) dan kunjungan langganan (the bank, the doctor, the dentist).",
            "Gunakan 'a/an' untuk frekuensi dan harga satuan: once a week, three times a day, £1.50 a kilo, eight hours a day."
        )
    )

    val unit73 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 73,
        title = "the 1",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 146–147 & kunci hlm. 351",
        summaryId = "Memahami penggunaan 'the' untuk hal yang hanya ada satu-satunya, bentuk superlative, kata 'the same', alam/lingkungan (the sun, the sky, dll.), media & internet, serta pengecualian tanpa 'the' pada space (luar angkasa), TV, waktu makan, dan kata benda + angka.",
        sections = listOf(
            LessonSection(
                code = "A–B",
                heading = "Sesuatu yang Hanya Satu-Satunya, Superlative & 'the same'",
                explanationId = "Gunakan 'the' ketika hanya ada satu hal tersebut di suatu tempat/konteks, termasuk bentuk superlative (the best, the longest, the hottest), urutan (the second floor), dan ungkapan 'the same'.",
                formulas = listOf(
                    "Unik / satu-satunya  →  the equator, the capital of ..., the end of this month, the tenth floor",
                    "Superlative          →  the longest river in Europe, the best way, the hottest day of the year",
                    "Wajib pakai 'the'    →  the same (Your sweater is the same colour as mine.)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm fed up with doing the same thing every day.",
                        indonesian = "Saya bosan melakukan hal yang sama setiap hari."
                    ),
                    LessonExample(
                        english = "Your sweater is the same colour as mine.",
                        indonesian = "Swetermu berwarna sama dengan milikku."
                    ),
                    LessonExample(
                        english = "Room 25 is on the second floor.",
                        indonesian = "Kamar 25 berada di lantai dua."
                    ),
                    LessonExample(
                        english = "It was a very hot day. It was the hottest day of the year.",
                        indonesian = "Itu hari yang sangat panas. Itu adalah hari terpanas tahun ini."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Alam Semesta, 'space' dan 'Earth'",
                explanationId = "Biasanya kita memakai 'the' untuk unsur alam yang kita kenal (the world, the universe, the sun, the moon, the earth, the sky, the sea, the ground, the country). Namun, tanpa 'the' untuk nama planet Earth di tata surya dan 'space' yang bermakna luar angkasa.",
                formulas = listOf(
                    "Pakai 'the'  →  the world, the universe, the sun, the moon, the earth, the sky, the sea, the ground, the country",
                    "Tanpa 'the'  →  Earth (sebagai planet), space (luar angkasa)",
                    "Pakai 'the'  →  the space (ruang kosong/ruang parkir tertentu)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "There are millions of stars in space.",
                        indonesian = "Ada jutaan bintang di luar angkasa."
                    ),
                    LessonExample(
                        english = "I tried to park my car, but the space was too small.",
                        indonesian = "Saya mencoba memarkir mobil saya, tetapi ruangnya terlalu kecil."
                    ),
                    LessonExample(
                        english = "We went to the country last weekend.",
                        indonesian = "Kami pergi ke pedesaan akhir pekan lalu."
                    )
                )
            ),
            LessonSection(
                code = "D–F",
                heading = "Media, Makanan, dan Kata Benda + Angka/Huruf",
                explanationId = "Perhatikan perbedaan penggunaan 'the' pada media hiburan, waktu makan, serta kode/nomor urutan (platform, room, gate, page, size, vitamin, section).",
                formulas = listOf(
                    "Media (pakai 'the')     →  the cinema, the theatre, the radio, the internet",
                    "TV (tanpa 'the')        →  watch TV / television  (pakai 'the' jika merujuk perangkat fisiknya)",
                    "Makanan (tanpa 'the')   →  breakfast, lunch, dinner  (pakai a/an jika ada kata sifat: a very nice lunch)",
                    "Noun + angka/huruf      →  TANPA 'the': platform 5, size 43, room 126, page 29, vitamin A, section B"
                ),
                examples = listOf(
                    LessonExample(
                        english = "This computer is not connected to the internet.",
                        indonesian = "Komputer ini tidak terhubung ke internet."
                    ),
                    LessonExample(
                        english = "I watch TV a lot. / Can you turn off the television?",
                        indonesian = "Saya sering menonton TV. / Bisakah kamu mematikan televisinya?"
                    ),
                    LessonExample(
                        english = "What did you have for breakfast? / We had a very nice lunch.",
                        indonesian = "Apa yang kamu makan untuk sarapan? / Kami menikmati makan siang yang sangat enak."
                    ),
                    LessonExample(
                        english = "The next train to London leaves from platform 3.",
                        indonesian = "Kereta berikutnya ke London berangkat dari peron 3."
                    ),
                    LessonExample(
                        english = "Flight AB123 to Rome is now boarding at Gate 24.",
                        indonesian = "Penerbangan AB123 ke Roma sekarang mulai naik pesawat di Gerbang 24."
                    )
                ),
                noteId = "Hati-hati: 'watch television' tidak memakai 'the', tetapi 'turn off the television' memakai 'the' karena merujuk pada alat TV fisik."
            )
        ),
        keyTakeaways = listOf(
            "Selalu pakai 'the' untuk hal satu-satunya, superlative, urutan (the second floor), dan 'the same'.",
            "Gunakan 'space' (tanpa the) untuk luar angkasa, tetapi 'the space' untuk ruang parkir/tempat kosong tertentu.",
            "Pakai 'the' untuk the cinema/theatre/radio/internet; tanpa 'the' untuk watch TV, breakfast/lunch/dinner (kecuali ada kata sifat), dan noun + angka (platform 3, Gate 24, room 126)."
        )
    )

    val unit74 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 74,
        title = "the 2 (school / the school etc.)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 148–149 & kunci hlm. 351–352",
        summaryId = "Membedakan penggunaan tanpa 'the' (menjalankan fungsi utama tempat seperti murid di sekolah, pasien di rumah sakit, narapidana di penjara) dengan memakai 'the' (berkunjung ke gedung fisik sebagai tamu, keluarga, atau pekerja) serta ungkapan tetap tanpa 'the' (bed, work, home).",
        sections = listOf(
            LessonSection(
                code = "A–B",
                heading = "Fungsi Utama (Tanpa 'the') vs Gedung Fisik / Kunjungan (Pakai 'the')",
                explanationId = "Untuk kata school, university, college, hospital, prison/jail, dan church: hilangkan 'the' saat berbicara tentang fungsi utamanya (belajar, dirawat, dipenjara, beribadah). Tambahkan 'the' saat merujuk gedung fisik atau kunjungan selain fungsi utamanya.",
                formulas = listOf(
                    "Fungsi utama (tanpa 'the')  →  go to school, at school, go to university, in hospital, in prison, go to church",
                    "Kunjungan/gedung ('the')    →  go to the school (bertemu guru), go to the hospital (menjenguk), the university (gedung), the prison (menjenguk), the church (memperbaiki atap)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Why aren't your children at school today?",
                        indonesian = "Mengapa anak-anakmu tidak di sekolah hari ini?"
                    ),
                    LessonExample(
                        english = "Ellie's mother has gone to the school to see her teacher.",
                        indonesian = "Ibu Ellie pergi ke sekolah itu untuk menemui gurunya."
                    ),
                    LessonExample(
                        english = "There were some parents waiting outside the school.",
                        indonesian = "Ada beberapa orang tua yang menunggu di luar sekolah."
                    ),
                    LessonExample(
                        english = "Neil didn't want to go to university. / Where is the university?",
                        indonesian = "Neil tidak ingin kuliah. / Di mana gedung universitasnya?"
                    ),
                    LessonExample(
                        english = "My brother has never been in hospital.",
                        indonesian = "Saudara laki-laki saya belum pernah dirawat di rumah sakit."
                    ),
                    LessonExample(
                        english = "When my friend was ill, I went to the hospital to see her.",
                        indonesian = "Ketika teman saya sakit, saya pergi ke rumah sakit untuk menjenguknya."
                    ),
                    LessonExample(
                        english = "Ken went to the prison to visit his brother.",
                        indonesian = "Ken pergi ke penjara itu untuk menjenguk saudaranya."
                    ),
                    LessonExample(
                        english = "Some workmen went to the church to repair the roof.",
                        indonesian = "Beberapa pekerja pergi ke gereja itu untuk memperbaiki atapnya."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Ungkapan Tetap Tanpa 'the': bed, work, home",
                explanationId = "Ungkapan umum dengan 'bed', 'work', dan 'home' tidak memakai 'the'. Namun, jika merujuk pada tempat tidur sebagai perabot fisik, gunakan 'the bed' (I sat down on the bed).",
                formulas = listOf(
                    "bed   →  go to bed / be in bed  (tapi: sit on the bed)",
                    "work  →  go to work / be at work / start work / finish work",
                    "home  →  go home / come home / arrive home / get home / be (at) home / at home"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Sam likes to go to bed early.",
                        indonesian = "Sam suka tidur lebih awal."
                    ),
                    LessonExample(
                        english = "I sat down on the bed.",
                        indonesian = "Saya duduk di atas tempat tidur itu."
                    ),
                    LessonExample(
                        english = "I left my phone at home.",
                        indonesian = "Saya meninggalkan ponsel saya di rumah."
                    ),
                    LessonExample(
                        english = "What time do you finish work?",
                        indonesian = "Jam berapa kamu selesai bekerja?"
                    )
                ),
                noteId = "Ingat: 'go home' tidak memakai 'to' maupun 'the' (bukan go to home atau go to the home)."
            )
        ),
        keyTakeaways = listOf(
            "Tanpa 'the' untuk fungsi utama: at school (belajar), go to university (kuliah), in hospital (dirawat), in prison (dipenjara), go to church (beribadah).",
            "Pakai 'the' saat mengunjungi orang, bekerja, atau merujuk gedung fisiknya: to the hospital to visit..., outside the school, where is the university?, repair the roof of the church.",
            "Hafalkan ungkapan tetap tanpa 'the': go to bed, in bed, go to work, at work, finish work, go home, at home."
        )
    )

    val unit75 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 75,
        title = "the 3 (children / the children)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 150–151 & kunci hlm. 352",
        summaryId = "Membedakan pernyataan tentang sesuatu/orang secara umum (tanpa 'the') dengan kelompok atau benda yang spesifik (dengan 'the'), baik untuk kata benda jamak maupun uncountable noun.",
        sections = listOf(
            LessonSection(
                code = "A–B",
                heading = "Umum (Tanpa 'the') vs Spesifik (Pakai 'the')",
                explanationId = "Ketika kita berbicara tentang suatu jenis benda, orang, atau konsep secara umum, JANGAN gunakan 'the'. Gunakan 'the' hanya ketika kita memaksudkan benda/orang tertentu yang spesifik.",
                formulas = listOf(
                    "UMUM (tanpa 'the')   →  Plural / Uncountable noun (Dogs, Children, Music, Sugar, Apples, Water)",
                    "SPESIFIK ('the')     →  the + noun yang dibatasi konteks/keterangan (the apples on that tree, the music in the film)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm afraid of dogs. / Children learn from playing.",
                        indonesian = "Saya takut anjing. / Anak-anak belajar dari bermain."
                    ),
                    LessonExample(
                        english = "We took the children to the zoo.",
                        indonesian = "Kami membawa anak-anak itu ke kebun binatang."
                    ),
                    LessonExample(
                        english = "I couldn't live without music. / The film wasn't very good, but I liked the music.",
                        indonesian = "Saya tidak bisa hidup tanpa musik. / Filmnya kurang bagus, tetapi saya suka musiknya."
                    ),
                    LessonExample(
                        english = "Sugar isn't very good for you. / Can you pass the sugar, please?",
                        indonesian = "Gula tidak begitu baik untukmu. / Tolong operkan gulanya?"
                    ),
                    LessonExample(
                        english = "Apples are good for you. / Look at the apples on that tree.",
                        indonesian = "Apel baik untukmu. / Lihatlah apel-apel di pohon itu."
                    ),
                    LessonExample(
                        english = "Don't swim in this pool. The water doesn't look very clean.",
                        indonesian = "Jangan berenang di kolam ini. Airnya tidak terlihat terlalu bersih."
                    ),
                    LessonExample(
                        english = "Everybody needs water to live.",
                        indonesian = "Setiap orang membutuhkan air untuk hidup."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Perbandingan dengan Frasa Penjelas, 'people', 'most', dan 'all the'",
                explanationId = "Keterangan tambahan seperti 'I know', 'I work with', 'in this picture', atau 'on the top shelf' membuat kata benda menjadi spesifik sehingga wajib memakai 'the'. Sebaliknya, 'most' untuk pernyataan umum TIDAK memakai 'the'.",
                formulas = listOf(
                    "Umum     →  English people drink a lot of tea. / Most shops accept credit cards.",
                    "Spesifik →  The English people I know drink a lot of tea. / I like the people I work with.",
                    "Hati-hati →  BUKAN 'The most shops', melainkan 'Most shops'. Untuk spesifik semua: 'All the books on the top shelf'."
                ),
                examples = listOf(
                    LessonExample(
                        english = "English people drink a lot of tea.",
                        indonesian = "Orang-orang Inggris banyak minum teh."
                    ),
                    LessonExample(
                        english = "The English people I know drink a lot of tea.",
                        indonesian = "Orang-orang Inggris yang saya kenal banyak minum teh."
                    ),
                    LessonExample(
                        english = "Most shops accept credit cards.",
                        indonesian = "Sebagian besar toko menerima kartu kredit."
                    ),
                    LessonExample(
                        english = "Who are the people in this picture? / It annoys me when people throw rubbish.",
                        indonesian = "Siapa orang-orang di foto ini? / Saya kesal ketika orang-orang membuang sampah sembarangan."
                    ),
                    LessonExample(
                        english = "What were the names of those people we met last night?",
                        indonesian = "Siapa nama orang-orang yang kita temui tadi malam?"
                    ),
                    LessonExample(
                        english = "Biology is the study of plants and animals.",
                        indonesian = "Biologi adalah ilmu yang mempelajari tumbuhan dan hewan."
                    ),
                    LessonExample(
                        english = "All the books on the top shelf belong to me.",
                        indonesian = "Semua buku di rak paling atas adalah milik saya."
                    )
                ),
                noteId = "Uji cepat: jika bisa ditanya 'yang mana?' dan jawabannya spesifik ('yang di rak atas', 'yang saya kenal'), gunakan 'the'."
            )
        ),
        keyTakeaways = listOf(
            "Jangan pakai 'the' untuk membicarakan hal secara umum: Dogs, Children, Apples, Water, Sugar, Music, Biology, Most shops.",
            "Pakai 'the' ketika kata benda dibatasi menjadi spesifik (the children we took, the sugar on the table, the music in the film, the apples on that tree).",
            "Jangan tulis 'The most shops'; tulis 'Most shops'."
        )
    )
}
