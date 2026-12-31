package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons121To125 {

    val unit121 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 121,
        title = "at/on/in (time)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 242–243 & kunci hlm. 362",
        summaryId = "Memahami penggunaan preposisi waktu 'at' (jam & titik waktu spesifik), 'on' (hari & tanggal), 'in' (periode panjang & durasi waktu), ungkapan waktu khusus seperti 'at night' vs 'in the night', serta kapan tidak memakai preposisi sebelum last/next/this/every.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Aturan dasar waktu: at, on, in",
                explanationId = "Gunakan 'at' untuk jam dan titik waktu spesifik, 'on' untuk hari dan tanggal, serta 'in' untuk periode waktu yang lebih panjang seperti bulan, tahun, musim, dekade, dan abad.",
                formulas = listOf(
                    "at  + jam / titik waktu spesifik  →  at 5 o'clock, at 11.45, at midnight, at lunchtime, at sunset, at midday",
                    "on  + hari / tanggal              →  on Friday, on Fridays, on 16 May 2012, on New Year's Day, on my birthday",
                    "in  + periode panjang             →  in June, in 2012, in the 1990s, in the 20th century, in the past, in winter"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Mozart was born in Salzburg in 1756.",
                        indonesian = "Mozart lahir di Salzburg pada tahun 1756."
                    ),
                    LessonExample(
                        english = "I've been invited to a wedding on 14 February.",
                        indonesian = "Saya diundang ke sebuah pernikahan pada tanggal 14 Februari."
                    ),
                    LessonExample(
                        english = "Amy's birthday is in May.",
                        indonesian = "Ulang tahun Amy ada di bulan Mei."
                    ),
                    LessonExample(
                        english = "The course begins on 7 January and ends sometime in April.",
                        indonesian = "Kursus dimulai pada 7 Januari dan berakhir sekitar bulan April."
                    ),
                    LessonExample(
                        english = "I usually finish work at 5 o'clock.",
                        indonesian = "Saya biasanya selesai bekerja pada pukul 5."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Ungkapan waktu khusus dengan at & perbandingan at night vs in the night",
                explanationId = "Beberapa ungkapan waktu menggunakan 'at' sebagai bentuk tetap, misalnya 'at the moment', 'at the same time', 'at the weekend / at weekends' (di Amerika Serikat: 'on the weekend'), dan 'at Christmas' (tetapi untuk harinya gunakan 'on Christmas Day'). Perhatikan pula perbedaan 'at night' (malam hari secara umum) dengan 'in the night' (pada suatu malam tertentu).",
                formulas = listOf(
                    "at the moment / at the minute / at present / at this time  (= saat ini)",
                    "at the same time   (= pada waktu yang sama)",
                    "at the weekend / at weekends   (US: on the weekend)",
                    "at Christmas   (tetapi: on Christmas Day)",
                    "at night (= malam hari secara umum)   vs   in the night (= pada suatu malam tertentu)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm busy at the moment.",
                        indonesian = "Saya sedang sibuk saat ini."
                    ),
                    LessonExample(
                        english = "I don't like going out at night.",
                        indonesian = "Saya tidak suka pergi keluar pada malam hari."
                    ),
                    LessonExample(
                        english = "I was woken up by a noise in the night.",
                        indonesian = "Saya terbangun oleh suara bising pada suatu malam."
                    ),
                    LessonExample(
                        english = "It rained very hard in the night.",
                        indonesian = "Hujan turun sangat deras pada malam itu."
                    ),
                    LessonExample(
                        english = "Do you give each other presents at Christmas?",
                        indonesian = "Apakah kalian saling memberi hadiah saat Natal?"
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "in the morning/afternoon/evening vs on + hari + bagian hari",
                explanationId = "Secara umum kita mengatakan 'in the morning(s)', 'in the afternoon(s)', dan 'in the evening(s)'. Namun jika disertai nama hari atau tanggal, preposisinya berubah menjadi 'on'.",
                formulas = listOf(
                    "in the morning(s) / in the afternoon(s) / in the evening(s)",
                    "on Friday morning(s) / on Sunday afternoon(s) / on Monday evening(s)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "My flight arrives at 5 o'clock in the morning.",
                        indonesian = "Penerbangan saya tiba pukul 5 pagi."
                    ),
                    LessonExample(
                        english = "The office is closed on Wednesday afternoons.",
                        indonesian = "Kantor tutup pada Rabu sore."
                    ),
                    LessonExample(
                        english = "I'll see you on Friday morning.",
                        indonesian = "Saya akan bertemu denganmu pada Jumat pagi."
                    ),
                    LessonExample(
                        english = "We usually stay at home in the evenings.",
                        indonesian = "Kami biasanya tinggal di rumah pada malam/petang hari."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Tanpa at/on/in sebelum last / next / this / every",
                explanationId = "Jangan gunakan 'at', 'on', atau 'in' sebelum kata 'last', 'next', 'this', atau 'every' ketika membicarakan waktu.",
                formulas = listOf(
                    "✓  last June / next Friday / this morning / every Sunday",
                    "✗  in last June / on next Friday / in this morning / on every Sunday"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'll see you next Friday.",
                        indonesian = "Saya akan bertemu denganmu Jumat depan."
                    ),
                    LessonExample(
                        english = "They got married last June.",
                        indonesian = "Mereka menikah bulan Juni lalu."
                    ),
                    LessonExample(
                        english = "We go out every Saturday night.",
                        indonesian = "Kami pergi keluar setiap Sabtu malam."
                    )
                ),
                noteId = "Hati-hati: jangan tambahkan 'on' di depan 'next Friday' atau 'in' di depan 'last June'."
            ),
            LessonSection(
                code = "E",
                heading = "in + durasi waktu",
                explanationId = "Gunakan 'in' diikuti durasi waktu (a few minutes, six months, four weeks, dll.) untuk menyatakan 'sekian waktu dari sekarang' atau 'lama pengerjaan suatu kegiatan'.",
                formulas = listOf(
                    "in + durasi  (= sekian waktu dari sekarang)  →  in a few minutes, in two weeks",
                    "in + durasi  (= lama pengerjaan)             →  I learnt to drive in four weeks."
                ),
                examples = listOf(
                    LessonExample(
                        english = "The train will be leaving in a few minutes.",
                        indonesian = "Kereta akan berangkat dalam beberapa menit lagi."
                    ),
                    LessonExample(
                        english = "I learnt to drive in four weeks.",
                        indonesian = "Saya belajar menyetir dalam waktu empat minggu."
                    ),
                    LessonExample(
                        english = "Jack has gone away. He'll be back in a week.",
                        indonesian = "Jack sedang pergi. Dia akan kembali dalam seminggu."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "at = jam & titik waktu spesifik (at 5 o'clock, at midnight, at lunchtime); on = hari & tanggal (on Friday, on 14 February); in = bulan, tahun, musim, abad (in May, in 1756, in winter).",
            "at night = malam secara umum; in the night = pada suatu malam tertentu.",
            "in the morning/afternoon/evening, tetapi memakai 'on' jika disertai nama hari: on Wednesday afternoons.",
            "Jangan pakai at/on/in sebelum last, next, this, atau every.",
            "in + durasi = sekian waktu dari sekarang atau lama menyelesaikan sesuatu."
        )
    )

    val unit122 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 122,
        title = "on time and in time / at the end and in the end",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 244–245 & kunci hlm. 362–363",
        summaryId = "Membedakan dua pasangan preposisi waktu yang sering tertukar: 'on time' (tepat waktu sesuai jadwal) vs 'in time' (cukup awal sebelum sesuatu terjadi), serta 'at the end' (bagian akhir suatu acara/periode) vs 'in the end' (pada akhirnya setelah suatu proses).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Perbedaan on time vs in time",
                explanationId = "'on time' berarti tepat waktu sesuai jadwal (tidak terlambat). 'in time (for something / to do something)' berarti cukup awal sehingga tidak terlambat untuk sesuatu; lawannya adalah 'too late'. Frasa 'just in time' berarti nyaris terlambat (hampir ketinggalan).",
                formulas = listOf(
                    "on time   = tepat waktu sesuai jadwal  (lawannya: late)",
                    "in time (for sth / to do sth)  = cukup awal / tidak terlambat  (lawannya: too late)",
                    "just in time  = nyaris terlambat / tepat sebelum terlambat"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The 11.45 train left on time.",
                        indonesian = "Kereta pukul 11.45 berangkat tepat waktu."
                    ),
                    LessonExample(
                        english = "Please be on time. Don't be late.",
                        indonesian = "Tolong datang tepat waktu. Jangan terlambat."
                    ),
                    LessonExample(
                        english = "The train service isn't very good. The trains are rarely on time.",
                        indonesian = "Layanan keretanya kurang bagus. Kereta-keretanya jarang tepat waktu."
                    ),
                    LessonExample(
                        english = "Will you be home in time for dinner?",
                        indonesian = "Apakah kamu akan sampai di rumah tepat waktu untuk makan malam?"
                    ),
                    LessonExample(
                        english = "I want to get home in time to watch the game.",
                        indonesian = "Saya ingin sampai di rumah cukup awal untuk menonton pertandingannya."
                    ),
                    LessonExample(
                        english = "We nearly missed our train. We got to the station just in time.",
                        indonesian = "Kami hampir ketinggalan kereta. Kami tiba di stasiun tepat sebelum terlambat."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Perbedaan at the end vs in the end",
                explanationId = "'at the end (of something)' menunjukkan titik atau bagian akhir dari suatu acara, benda, atau periode waktu; lawannya adalah 'at the beginning'. Sementara 'in the end' berarti 'pada akhirnya' (hasil akhir suatu situasi setelah menunggu atau melalui proses panjang).",
                formulas = listOf(
                    "at the end (of something)  = pada bagian akhir  (lawannya: at the beginning)",
                    "✗  in the end of ...       ✓  at the end of ...",
                    "in the end                 = pada akhirnya / hasil akhir setelah proses panjang"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The players shook hands at the end of the game.",
                        indonesian = "Para pemain berjabat tangan pada akhir pertandingan."
                    ),
                    LessonExample(
                        english = "I get paid at the end of the month.",
                        indonesian = "Saya menerima gaji pada akhir bulan."
                    ),
                    LessonExample(
                        english = "Are you going away at the beginning of August or at the end?",
                        indonesian = "Apakah kamu akan pergi pada awal Agustus atau pada akhirnya?"
                    ),
                    LessonExample(
                        english = "We had a lot of problems with our car. We sold it in the end.",
                        indonesian = "Kami mengalami banyak masalah dengan mobil kami. Pada akhirnya kami menjualnya."
                    ),
                    LessonExample(
                        english = "At first we didn't get on well, but in the end we became good friends.",
                        indonesian = "Awalnya kami tidak akrab, tetapi pada akhirnya kami menjadi teman baik."
                    ),
                    LessonExample(
                        english = "We waited ages for a bus. In the end we had to get a taxi.",
                        indonesian = "Kami menunggu bus sangat lama. Pada akhirnya kami harus naik taksi."
                    )
                ),
                noteId = "Ingat: jangan pernah menulis 'in the end of the month/game/film'. Selalu gunakan 'at the end of ...'."
            )
        ),
        keyTakeaways = listOf(
            "on time = sesuai jadwal (tepat waktu); in time = cukup awal sebelum sesuatu terjadi (lawan: too late).",
            "just in time = hampir terlambat tetapi masih sempat.",
            "at the end of ... = bagian akhir acara/periode (lawan: at the beginning).",
            "in the end = hasil akhir / pada akhirnya (tanpa 'of')."
        )
    )

    val unit123 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 123,
        title = "in/at/on (position) 1",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 246–247 & kunci hlm. 363",
        summaryId = "Dasar penggunaan preposisi tempat 'in' (di dalam ruang/area/air), 'at' (di titik lokasi/persimpangan/perhentian), dan 'on' (di atas permukaan/menempel pada dinding, langit-langit, halaman, pulau).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "in (di dalam ruang tertutup, area geografis, air)",
                explanationId = "Gunakan 'in' ketika membicarakan sesuatu atau seseorang yang berada di dalam ruang tertutup, area geografis (negara, kota, desa), atau di dalam air.",
                formulas = listOf(
                    "Ruang tertutup  →  in the room, in the building, in the garden, in your hand, in your mouth, in a tent",
                    "Area geografis  →  in Italy, in Venice, in California, in a small village in the mountains",
                    "Air             →  in the pool, in the sea, in a river"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The headquarters of the company are in California.",
                        indonesian = "Kantor pusat perusahaan itu berada di California."
                    ),
                    LessonExample(
                        english = "Have you ever slept in a tent?",
                        indonesian = "Apakah kamu pernah tidur di dalam tenda?"
                    ),
                    LessonExample(
                        english = "There is some water in the bottle.",
                        indonesian = "Ada sedikit air di dalam botol."
                    ),
                    LessonExample(
                        english = "There were a lot of people in the shop.",
                        indonesian = "Ada banyak orang di dalam toko itu."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "at (di titik lokasi spesifik / persimpangan / perhentian)",
                explanationId = "Gunakan 'at' saat menganggap tempat sebagai titik lokasi tertentu, perhentian, persimpangan, atau posisi di dekat sesuatu seperti pintu, jendela, atau meja kerja. Bandingkan 'in' (di dalam) dengan 'at' (di titik lokasi).",
                formulas = listOf(
                    "Titik spesifik  →  at the bus stop, at the door, at the window, at the traffic lights, at reception",
                    "Persimpangan    →  at the next junction, at the roundabout, at the next stop",
                    "in vs at        →  in the shop (di dalam)  vs  Turn left at the shop (di titik lokasi toko)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "There was a security guard standing at the entrance.",
                        indonesian = "Ada seorang petugas keamanan berdiri di pintu masuk."
                    ),
                    LessonExample(
                        english = "I couldn't spend the whole day sitting at a desk.",
                        indonesian = "Saya tidak sanggup menghabiskan seharian duduk di meja kerja."
                    ),
                    LessonExample(
                        english = "I'll meet you in the hotel lobby. / I'll meet you at the entrance to the hotel.",
                        indonesian = "Saya akan menemuimu di lobi hotel. / Saya akan menemuimu di pintu masuk hotel."
                    ),
                    LessonExample(
                        english = "Turn left at the traffic lights.",
                        indonesian = "Belok kiri di lampu lalu lintas."
                    ),
                    LessonExample(
                        english = "There is somebody at the door.",
                        indonesian = "Ada seseorang di pintu."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "on (di atas permukaan, menempel, halaman, pulau)",
                explanationId = "Gunakan 'on' untuk posisi di atas permukaan (lantai, rumput, pantai, kursi), benda yang menempel pada permukaan (dinding, pintu, langit-langit, kulit/jari/hidung), nomor halaman, serta pulau.",
                formulas = listOf(
                    "Permukaan / menempel  →  on the floor, on the ground, on the grass, on the beach, on a chair",
                    "Dinding / tubuh       →  on the ceiling, on your nose, on your shirt, on the wall, on the door",
                    "Halaman & pulau       →  on page seven, on the back page, on a small island"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Nicola was wearing a silver ring on her little finger.",
                        indonesian = "Nicola mengenakan cincin perak di jari kelingkingnya."
                    ),
                    LessonExample(
                        english = "You'll find the weather forecast on the back page of the newspaper.",
                        indonesian = "Kamu akan menemukan prakiraan cuaca di halaman belakang koran."
                    ),
                    LessonExample(
                        english = "I like that picture hanging on the wall in the kitchen.",
                        indonesian = "Saya suka lukisan yang tergantung di dinding dapur itu."
                    ),
                    LessonExample(
                        english = "There is a label on the bottle. / There is a notice on the door.",
                        indonesian = "Ada label di botol itu. / Ada pengumuman di pintu."
                    )
                ),
                noteId = "Bandingkan: 'somebody at the door' (orang berdiri di dekat pintu) vs 'a notice on the door' (kertas pengumuman menempel di permukaan pintu)."
            )
        ),
        keyTakeaways = listOf(
            "in = di dalam ruang tertutup, kota/negara/area geografis, dan di dalam air.",
            "at = titik lokasi spesifik, perhentian, persimpangan, resepsionis, atau dekat pintu/jendela/meja.",
            "on = di atas permukaan, menempel pada dinding/pintu/langit-langit/jari, halaman, dan pulau."
        )
    )

    val unit124 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 124,
        title = "in/at/on (position) 2",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 248–249 & kunci hlm. 363",
        summaryId = "Ungkapan posisi lanjutan dengan 'in', 'at', dan 'on': antrean/barisan, media cetak/digital, arah kiri/kanan, lantai gedung, posisi atas/bawah/akhir, depan/belakang mobil vs gedung vs kertas, serta pojok ruangan vs sudut jalan.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Ungkapan umum dengan in vs on",
                explanationId = "Beberapa ungkapan posisi selalu berpasangan dengan 'in' (barisan, foto, media cetak, ruangan kantor, langit, dunia, pedesaan), sedangkan lainnya selalu menggunakan 'on' (kiri/kanan, lantai gedung, peta/menu/daftar/halaman/situs web, sungai/jalan/pesisir, dalam perjalanan).",
                formulas = listOf(
                    "in  →  in a line, in a row, in a queue, in a picture/photo, in a newspaper/magazine/book, in an office/department, in the sky, in the world, in the country",
                    "on  →  on the left/right, on the ground/first/second floor, on a map/menu/list/page/website, on a river/road/coast, on the way"
                ),
                examples = listOf(
                    LessonExample(
                        english = "In most countries people drive on the right.",
                        indonesian = "Di sebagian besar negara orang mengemudi di sebelah kanan."
                    ),
                    LessonExample(
                        english = "San Francisco is on the west coast of the United States.",
                        indonesian = "San Francisco terletak di pesisir barat Amerika Serikat."
                    ),
                    LessonExample(
                        english = "We had seats in the front row.",
                        indonesian = "Kami mendapat tempat duduk di barisan depan."
                    ),
                    LessonExample(
                        english = "Is there anything interesting in today's newspaper?",
                        indonesian = "Apakah ada sesuatu yang menarik di koran hari ini?"
                    ),
                    LessonExample(
                        english = "Paris is on the (river) Seine.",
                        indonesian = "Paris terletak di tepi sungai Seine."
                    ),
                    LessonExample(
                        english = "My office is on the top floor. It's on your left.",
                        indonesian = "Kantor saya berada di lantai paling atas. Letaknya di sebelah kiri Anda."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "at the top / at the bottom / at the end",
                explanationId = "Untuk posisi bagian paling atas, paling bawah, atau paling ujung dari suatu halaman, tangga, jalan, atau daftar, gunakan 'at'.",
                formulas = listOf(
                    "at the top (of ...)     →  di bagian atas ...",
                    "at the bottom (of ...)  →  di bagian bawah ...",
                    "at the end (of ...)     →  di bagian ujung / akhir ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Write your name at the top of the page.",
                        indonesian = "Tulis namamu di bagian atas halaman."
                    ),
                    LessonExample(
                        english = "Jane's house is at the end of the street.",
                        indonesian = "Rumah Jane berada di ujung jalan."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Depan & belakang: in vs at vs on",
                explanationId = "Preposisi untuk 'the front' dan 'the back' berbeda sesuai konteksnya: gunakan 'in' untuk bagian dalam mobil, 'at' untuk bagian depan/belakang gedung, teater, kelas, atau sekelompok orang, dan 'on' untuk permukaan amplop, kertas, kartu, atau foto.",
                formulas = listOf(
                    "in the front / in the back   →  di dalam mobil",
                    "at the front / at the back   →  di gedung / teater / kelas / kelompok orang",
                    "on the front / on the back   →  di permukaan amplop / selembar kertas / kartu / foto"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I was sitting in the back of the car.",
                        indonesian = "Saya sedang duduk di kursi belakang mobil."
                    ),
                    LessonExample(
                        english = "I was sitting at the back of the class.",
                        indonesian = "Saya sedang duduk di bagian belakang kelas."
                    ),
                    LessonExample(
                        english = "Could you write your address on the back of this card?",
                        indonesian = "Bisakah kamu menulis alamatmu di bagian belakang kartu ini?"
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "in the corner vs at/on the corner",
                explanationId = "Untuk pojok di dalam ruangan, gunakan 'in the corner'. Untuk sudut jalan di luar ruangan, gunakan 'at the corner' atau 'on the corner'.",
                formulas = listOf(
                    "in the corner of a room          →  pojok di dalam ruangan",
                    "at / on the corner of a street   →  sudut jalan"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The TV is in the corner of the room.",
                        indonesian = "TV itu berada di pojok ruangan."
                    ),
                    LessonExample(
                        english = "There is a small shop at/on the corner of the street.",
                        indonesian = "Ada toko kecil di sudut jalan."
                    )
                ),
                noteId = "Ingat juga: 'in a newspaper / book' (isinya), tetapi 'on a page / menu / list / map / website' (tampilan permukaannya)."
            )
        ),
        keyTakeaways = listOf(
            "in: in a row/line/queue, in a photo/picture, in a newspaper/book, in the sky/world/country.",
            "on: on the left/right, on the first/top floor, on a map/menu/list/page/website, on a river/coast, on the way.",
            "at the top / at the bottom / at the end of ...",
            "in the back (mobil), at the back (gedung/kelas/kelompok), on the back (kertas/kartu/amplop/foto).",
            "in the corner (ruangan) vs at/on the corner (jalan)."
        )
    )

    val unit125 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 125,
        title = "in/at/on (position) 3",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 250–251 & kunci hlm. 363",
        summaryId = "Penggunaan preposisi posisi untuk keadaan tempat (in bed/hospital/prison, at home/work/school), acara (at a party/meeting), perbandingan 'in' vs 'at' pada bangunan dan kota/desa, serta moda transportasi (on a bus/plane/bike vs in a car/taxi).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "in bed / in hospital / in prison",
                explanationId = "Untuk menyatakan berada di tempat tidur, dirawat di rumah sakit, atau ditahan di penjara, gunakan 'in' tanpa artikel 'the'.",
                formulas = listOf(
                    "in bed   |   in hospital   |   in prison"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Some people are in prison for crimes they did not commit.",
                        indonesian = "Sebagian orang dipenjara karena kejahatan yang tidak mereka lakukan."
                    ),
                    LessonExample(
                        english = "Sarah has had an accident. She's in hospital.",
                        indonesian = "Sarah mengalami kecelakaan. Dia dirawat di rumah sakit."
                    ),
                    LessonExample(
                        english = "I'm tired. I want to stay in bed today.",
                        indonesian = "Saya lelah. Saya ingin tetap di tempat tidur hari ini."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "at home / at work / at school / acara",
                explanationId = "Gunakan 'at' untuk tempat aktivitas rutin seperti rumah, kantor, sekolah, universitas, dan untuk berbagai acara (pesta, konser, konferensi, rapat, pernikahan). Kita boleh mengatakan 'be home' tanpa 'at', tetapi jika menyebutkan aktivitas yang dilakukan, wajib memakai 'do something at home'.",
                formulas = listOf(
                    "at home (atau: be home)   |   do something at home (wajib 'at')",
                    "at work   |   at school   |   at university   |   at college",
                    "at a party   |   at a concert   |   at a conference   |   at a meeting   |   at a wedding"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Will you be at home this evening?",
                        indonesian = "Apakah kamu akan ada di rumah malam ini?"
                    ),
                    LessonExample(
                        english = "I like to relax at home at weekends.",
                        indonesian = "Saya suka bersantai di rumah pada akhir pekan."
                    ),
                    LessonExample(
                        english = "We met a lot of interesting people at the party.",
                        indonesian = "Kami bertemu banyak orang menarik di pesta itu."
                    ),
                    LessonExample(
                        english = "He's at a meeting right now.",
                        indonesian = "Dia sedang rapat sekarang."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "in vs at untuk bangunan",
                explanationId = "Gunakan 'at' ketika membicarakan lokasi acara, tempat singgah (at the station, at the airport), atau rumah/tempat seseorang (at Helen's house, at the doctor's, at the hairdresser's). Gunakan 'in' ketika membayangkan bagian dalam gedung secara fisik.",
                formulas = listOf(
                    "at  →  lokasi acara / tempat singgah / tempat seseorang  (at the station, at the airport, at Helen's house, at the doctor's)",
                    "in  →  bagian dalam gedung secara fisik  (It's always cold in Helen's house. / It was really cold in the cinema.)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We had dinner at Helen's house.",
                        indonesian = "Kami makan malam di rumah Helen."
                    ),
                    LessonExample(
                        english = "It's always cold in Helen's house.",
                        indonesian = "Di dalam rumah Helen selalu dingin."
                    ),
                    LessonExample(
                        english = "All the rooms in the hotel have air conditioning.",
                        indonesian = "Semua kamar di hotel itu dilengkapi AC."
                    ),
                    LessonExample(
                        english = "It was really cold in the cinema.",
                        indonesian = "Di dalam bioskop benar-benar dingin."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Kota & desa: in vs at",
                explanationId = "Biasanya gunakan 'in' untuk kota dan desa (in Paris, in a village). Namun gunakan 'at' apabila kota atau desa itu dipandang sebagai titik pemberhentian dalam perjalanan.",
                formulas = listOf(
                    "in + kota/desa   (lokasi tinggal/berada)  →  in Paris, in a village",
                    "at + kota/stasiun (titik pemberhentian)   →  Does this train stop at Oxford?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It was a very slow train. It stopped at every station.",
                        indonesian = "Kereta itu sangat lambat. Kereta berhenti di setiap stasiun."
                    ),
                    LessonExample(
                        english = "Does this train stop at Oxford?",
                        indonesian = "Apakah kereta ini berhenti di Oxford?"
                    ),
                    LessonExample(
                        english = "My sister lives in Paris.",
                        indonesian = "Kakak perempuan saya tinggal di Paris."
                    )
                )
            ),
            LessonSection(
                code = "E",
                heading = "Transportasi: on vs in",
                explanationId = "Gunakan 'on' untuk transportasi umum berukuran besar atau kendaraan yang dinaiki di atasnya (bus, train, plane, ship, bike, motorbike, horse). Gunakan 'in' untuk mobil pribadi dan taksi.",
                formulas = listOf(
                    "on  →  on a bus, on a train, on a plane, on a ship, on a bike, on a motorbike, on a horse",
                    "in  →  in a car, in a taxi"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We went home in a taxi.",
                        indonesian = "Kami pulang naik taksi."
                    ),
                    LessonExample(
                        english = "I enjoyed the flight, but the food on the plane was awful.",
                        indonesian = "Saya menikmati penerbangannya, tetapi makanan di pesawat tidak enak."
                    ),
                    LessonExample(
                        english = "Shall we travel in your car or mine?",
                        indonesian = "Apakah kita akan bepergian naik mobilmu atau mobilku?"
                    ),
                    LessonExample(
                        english = "Ben followed on his motorbike.",
                        indonesian = "Ben mengikuti dengan sepeda motornya."
                    )
                ),
                noteId = "Catatan: jika tidak ada artikel/kata ganti milik, moda transportasi umum memakai 'by' (Unit 128), tetapi dengan a/my/his gunakan 'on' atau 'in'."
            )
        ),
        keyTakeaways = listOf(
            "in bed, in hospital, in prison (tanpa 'the').",
            "at home / work / school / university / college, dan at a party / concert / conference / meeting / wedding.",
            "at untuk titik lokasi/tempat singgah/rumah seseorang; in untuk bagian dalam bangunan secara fisik.",
            "in untuk kota/desa; at jika merupakan titik pemberhentian perjalanan.",
            "on a bus/train/plane/ship/bike/motorbike/horse; in a car/taxi."
        )
    )
}
