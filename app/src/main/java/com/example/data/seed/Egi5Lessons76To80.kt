package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons76To80 {

    val unit76 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 76,
        title = "the 4 (the giraffe / the telephone / the old etc.)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 152–153 & kunci hlm. 352",
        summaryId = "Memahami penggunaan 'the' + singular countable noun untuk mewakili spesies, penemuan, mata uang, atau alat musik; 'the' + adjective untuk kelompok orang secara jamak; serta aturan 'the' pada kata kebangsaan (-ch/-sh, -ese/-ss, dan kebangsaan lainnya).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "the + Singular Countable Noun (Spesies, Penemuan, Mata Uang, Alat Musik)",
                explanationId = "Gunakan 'the' + kata benda tunggal untuk berbicara tentang suatu jenis spesies hewan, penemuan/alat, mata uang, atau alat musik secara umum. Catatan: kata 'man' (tanpa 'the') dipakai untuk umat manusia secara umum.",
                formulas = listOf(
                    "Spesies / penemuan  →  The giraffe is the tallest of all animals. / When was the camera invented?",
                    "Mata uang           →  The dollar is the currency of the US.",
                    "Alat musik          →  Can you play the guitar?  (beda: I'd like to have a piano.)",
                    "Umat manusia        →  man (tanpa 'the')"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The giraffe is the tallest of all animals.",
                        indonesian = "Jerapah adalah hewan tertinggi dari semua hewan."
                    ),
                    LessonExample(
                        english = "The cheetah can run the fastest.",
                        indonesian = "Citah dapat berlari paling cepat."
                    ),
                    LessonExample(
                        english = "When was the camera invented?",
                        indonesian = "Kapan kamera ditemukan?"
                    ),
                    LessonExample(
                        english = "The wheel is the oldest invention.",
                        indonesian = "Roda adalah penemuan tertua."
                    ),
                    LessonExample(
                        english = "The computer has changed the way we live.",
                        indonesian = "Komputer telah mengubah cara kita hidup."
                    ),
                    LessonExample(
                        english = "The dollar is the currency of the US.",
                        indonesian = "Dolar adalah mata uang Amerika Serikat."
                    ),
                    LessonExample(
                        english = "Jessica plays the violin in an orchestra.",
                        indonesian = "Jessica memainkan biola dalam sebuah orkestra."
                    ),
                    LessonExample(
                        english = "I'd like to have a piano, but I can't play the piano.",
                        indonesian = "Saya ingin memiliki sebuah piano, tetapi saya tidak bisa bermain piano."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "the + Adjective (Kelompok Orang, Bermakna Jamak)",
                explanationId = "Gunakan 'the' + kata sifat tertentu untuk merujuk sekelompok orang secara umum. Maknanya selalu JAMAK dan jangan tambahkan '-s' (bukan 'the olds'). Untuk satu orang, gunakan 'a homeless person', dll.",
                formulas = listOf(
                    "Jamak (tanpa -s)  →  the old, the elderly, the rich, the poor, the homeless, the unemployed, the sick, the injured, the young",
                    "Tunggal (1 orang) →  a homeless person, a young person, an elderly man"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Do you think the rich should pay higher taxes?",
                        indonesian = "Apakah menurutmu orang kaya sebaiknya membayar pajak lebih tinggi?"
                    ),
                    LessonExample(
                        english = "Helen is a nurse. She's spent her life caring for the sick.",
                        indonesian = "Helen seorang perawat. Dia menghabiskan hidupnya merawat orang sakit."
                    ),
                    LessonExample(
                        english = "Ambulances took the injured to hospital.",
                        indonesian = "Ambulans membawa orang-orang yang terluka ke rumah sakit."
                    )
                ),
                noteId = "Jangan menulis 'the olds' atau 'the richs'. Gunakan 'the old', 'the rich', dst."
            ),
            LessonSection(
                code = "C",
                heading = "Kata Kebangsaan (Nationality Words)",
                explanationId = "Aturan 'the' pada kata kebangsaan bergantung pada akhiran katanya: -ch/-sh dan -ese/-ss memakai 'the' untuk jamak (orang-orang dari negara tersebut), sedangkan kebangsaan lain tidak memakai 'the' dalam bentuk jamak.",
                formulas = listOf(
                    "-ch / -sh (pakai 'the')   →  the French, the Dutch, the British, the English, the Spanish  (tunggal: a French woman / an English guy)",
                    "-ese / -ss (pakai 'the')  →  the Chinese, the Portuguese, the Swiss  (tunggal: a Chinese, a Swiss)",
                    "Lainnya (tanpa 'the')     →  Italians, Mexicans, Thais, Russians, Germans, Brazilians  (tunggal: a Russian)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The French are famous for their food.",
                        indonesian = "Orang-orang Prancis terkenal dengan makanan mereka."
                    ),
                    LessonExample(
                        english = "One person: a Russian. The people in general: Russians / Russian people.",
                        indonesian = "Satu orang: seorang Rusia. Penduduk secara umum: orang-orang Rusia."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Gunakan 'the' + singular noun untuk spesies (the giraffe), penemuan (the camera, the computer), mata uang (the dollar), dan alat musik (play the guitar).",
            "Gunakan 'the' + adjective untuk kelompok orang secara jamak (the rich, the poor, the sick, the injured) — tanpa akhiran -s.",
            "Kebangsaan -ch/-sh/-ese/-ss pakai 'the' (the French, the Chinese, the Swiss); lainnya tanpa 'the' di bentuk jamak (Russians, Italians, Brazilians)."
        )
    )

    val unit77 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 77,
        title = "Names with and without the 1",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 154–155 & kunci hlm. 352",
        summaryId = "Memahami kapan nama geografis, orang, gelar, perairan, pegunungan, dan arah mata angin ditulis tanpa 'the' dan kapan wajib memakai 'the'.",
        sections = listOf(
            LessonSection(
                code = "A–B",
                heading = "Nama Tanpa 'the' dan Pengecualian Republic / Kingdom / States",
                explanationId = "Nama orang, benua, sebagian besar negara/negara bagian, pulau, kota, gunung tunggal, serta gelar + nama tidak memakai 'the'. Pengecualian: negara yang mengandung kata Republic, Kingdom, atau States wajib memakai 'the'.",
                formulas = listOf(
                    "Tanpa 'the'  →  Africa, France, Texas, Sicily, Cairo, Everest, Mount Everest, Lake Superior",
                    "Gelar + nama →  Mr Johnson, Doctor Johnson, President Kennedy, Queen Catherine (tanpa 'the')",
                    "Pakai 'the'  →  the Czech Republic, the United Kingdom (the UK), the United States (the USA)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Doctor Thomas is an expert on heart disease.",
                        indonesian = "Dokter Thomas adalah seorang ahli penyakit jantung."
                    ),
                    LessonExample(
                        english = "President Kennedy was assassinated in 1963.",
                        indonesian = "Presiden Kennedy dibunuh pada tahun 1963."
                    ),
                    LessonExample(
                        english = "Last year I visited Mexico and the United States.",
                        indonesian = "Tahun lalu saya mengunjungi Meksiko dan Amerika Serikat."
                    ),
                    LessonExample(
                        english = "Chicago is on Lake Michigan.",
                        indonesian = "Chicago terletak di tepi Danau Michigan."
                    )
                )
            ),
            LessonSection(
                code = "C–D",
                heading = "Perairan, Gurun, Keluarga Jamak, Kepulauan & Pegunungan (Wajib 'the')",
                explanationId = "Gunakan 'the' untuk samudra, laut, sungai, terusan, gurun, nama keluarga dalam bentuk jamak, negara jamak, kepulauan, dan rangkaian pegunungan.",
                formulas = listOf(
                    "Perairan & gurun  →  the Atlantic Ocean, the Red Sea, the Nile, the Suez Canal, the Sahara Desert",
                    "Nama jamak        →  the Taylors, the Wilsons, the Netherlands, the Philippines, the Bahamas",
                    "Pegunungan        →  the Alps, the Andes, the Swiss Alps  (beda gunung tunggal: Mount Everest)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Do you know the Wilsons?",
                        indonesian = "Apakah kamu mengenal keluarga Wilson?"
                    ),
                    LessonExample(
                        english = "Next year we're going skiing in the Swiss Alps.",
                        indonesian = "Tahun depan kami akan pergi bermain ski di Pegunungan Alpen Swiss."
                    ),
                    LessonExample(
                        english = "The River Volga flows into the Caspian Sea.",
                        indonesian = "Sungai Volga mengalir ke Laut Kaspia."
                    )
                )
            ),
            LessonSection(
                code = "E",
                heading = "Arah Mata Angin (the north vs northern Brazil)",
                explanationId = "Gunakan 'the' saat arah mata angin berdiri sendiri (the north of Brazil). Hilangkan 'the' bila arah mata angin menjadi bagian dari nama wilayah atau kata sifat (northern Brazil, North America, South Africa, southeast Asia).",
                formulas = listOf(
                    "Pakai 'the'  →  the north (of Brazil), the south, the east, the west",
                    "Tanpa 'the'  →  northern Brazil, North America, South Africa, southeast Asia, Southern England"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Southern England is warmer than the north.",
                        indonesian = "Inggris bagian selatan lebih hangat daripada bagian utara."
                    )
                ),
                noteId = "Hafalkan pasangan kontras: 'the north of England' vs 'northern England', 'Lake Michigan' (tanpa the) vs 'the Caspian Sea' (pakai the)."
            )
        ),
        keyTakeaways = listOf(
            "Tanpa 'the': benua, sebagian besar negara, kota, pulau, gunung tunggal, danau, serta gelar + nama (Doctor Thomas, President Kennedy, Lake Michigan).",
            "Wajib 'the': negara dengan Republic/Kingdom/States, nama jamak (the Netherlands, the Philippines, the Wilsons), samudra/laut/sungai/terusan/gurun, dan pegunungan (the Swiss Alps).",
            "Arah mata angin: 'the north' (pakai the) vs 'Southern England / North America' (tanpa the)."
        )
    )

    val unit78 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 78,
        title = "Names with and without the 2",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 156–157 & kunci hlm. 352",
        summaryId = "Mempelajari penggunaan 'the' pada nama jalan, taman, alun-alun, bangunan/institusi 2 kata, hotel, teater, museum, gedung terkenal, frasa dengan 'of', toko/gereja dengan -'s/St, perusahaan, surat kabar, dan organisasi.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Jalan, Taman, Alun-alun & Bangunan 2 Kata (Tanpa 'the')",
                explanationId = "Nama jalan, alun-alun, dan taman tidak memakai 'the'. Begitu pula nama bandara, stasiun, universitas, atau istana 2 kata yang diawali nama tempat atau orang (kecuali diawali kata sifat seperti 'the Royal Palace').",
                formulas = listOf(
                    "Tanpa 'the'  →  Union Street, Fifth Avenue, Hyde Park, Times Square, Central Park, Baker Street",
                    "2 kata nama  →  Manchester Airport, Dublin Airport, Harvard University, Liverpool University, Victoria Station, Buckingham Palace",
                    "Pengecualian →  the Royal Palace (kata pertama kata sifat)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Buckingham Palace is in London.",
                        indonesian = "Istana Buckingham terletak di London."
                    ),
                    LessonExample(
                        english = "We took a taxi to Dublin Airport.",
                        indonesian = "Kami naik taksi ke Bandara Dublin."
                    )
                )
            ),
            LessonSection(
                code = "B–C",
                heading = "Hotel, Teater, Museum, Gedung Terkenal & Nama dengan 'of' (Pakai 'the')",
                explanationId = "Gunakan 'the' untuk nama hotel, teater/bioskop, museum/galeri, bangunan ikonik terkenal, serta hampir semua nama yang mengandung kata 'of'.",
                formulas = listOf(
                    "Hotel / seni / ikon  →  the Sheraton Hotel, the Imperial Hotel, the Palace Theatre, the National Gallery, the Eiffel Tower, the White House, the Acropolis, the Kremlin, the Statue of Liberty",
                    "Dengan 'of'          →  the Bank of England, the Great Wall of China, the Tower of London, the University of Cambridge"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The Eiffel Tower is in Paris.",
                        indonesian = "Menara Eiffel berada di Paris."
                    ),
                    LessonExample(
                        english = "The Imperial Hotel is in Baker Street.",
                        indonesian = "Hotel Imperial terletak di Baker Street."
                    ),
                    LessonExample(
                        english = "The Statue of Liberty is at the entrance to New York Harbor.",
                        indonesian = "Patung Liberty berada di pintu masuk Pelabuhan New York."
                    )
                )
            ),
            LessonSection(
                code = "D–E",
                heading = "Toko/Gereja (-'s / St), Perusahaan vs Surat Kabar & Organisasi",
                explanationId = "Toko, restoran, atau gereja berakhiran -'s/-s atau diawali St, serta nama perusahaan/maskapai ditulis tanpa 'the'. Sebaliknya, surat kabar dan organisasi umumnya memakai 'the'.",
                formulas = listOf(
                    "Tanpa 'the'  →  McDonald's, Barclays, St John's Church, St Paul's Cathedral, Fiat, Sony, Singapore Airlines, IBM, Cambridge University Press",
                    "Pakai 'the'  →  the Washington Post, the BBC, the European Union, the Red Cross"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Have you ever visited St Paul's Cathedral?",
                        indonesian = "Apakah kamu pernah mengunjungi Katedral St Paul?"
                    ),
                    LessonExample(
                        english = "I read it in the Washington Post.",
                        indonesian = "Saya membacanya di surat kabar Washington Post."
                    )
                ),
                noteId = "Bandingkan: 'Cambridge University' (tanpa the) vs 'the University of Cambridge' (pakai the, karena ada 'of')."
            )
        ),
        keyTakeaways = listOf(
            "Tanpa 'the': jalan/taman/alun-alun (Baker Street, Central Park), bangunan 2 kata nama tempat/orang (Buckingham Palace, Dublin Airport, Liverpool University), toko/gereja -'s/St (McDonald's, St Paul's Cathedral), dan perusahaan (Sony, IBM).",
            "Pakai 'the': hotel, teater, museum, gedung ikonik (the Eiffel Tower, the Imperial Hotel, the White House), nama dengan 'of' (the Great Wall of China, the Statue of Liberty, the University of Cambridge), serta koran/organisasi (the BBC, the Washington Post, the Red Cross)."
        )
    )

    val unit79 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 79,
        title = "Singular and plural",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 158–159 & kunci hlm. 353",
        summaryId = "Menguasai kesesuaian kata kerja tunggal/jamak pada benda berpasangan (trousers, glasses, scissors), kata berakhiran -s yang tunggal (physics, news) atau bentuknya tetap (means, series, species), kata kelompok (government, police, people), serta satuan uang/waktu/jarak.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Benda Berpasangan / Dua Bagian (Selalu Jamak)",
                explanationId = "Kata benda yang terdiri dari dua bagian seperti trousers, jeans, tights, shorts, pants, pyjamas, glasses, binoculars, dan scissors selalu jamak dan memakai kata kerja jamak. Gunakan 'a pair of ...' untuk menyebut satu buah.",
                formulas = listOf(
                    "Jamak  →  My trousers are too long. / These scissors aren't very sharp.",
                    "Tunggal →  That's a nice pair of jeans."
                ),
                examples = listOf(
                    LessonExample(
                        english = "My new glasses don't fit very well.",
                        indonesian = "Kacamata baru saya kurang pas dipakai."
                    ),
                    LessonExample(
                        english = "Susan was wearing black jeans.",
                        indonesian = "Susan mengenakan celana jins hitam."
                    ),
                    LessonExample(
                        english = "These scissors aren't very sharp.",
                        indonesian = "Gunting ini tidak terlalu tajam."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Kata Berakhiran -s yang Tunggal atau Bentuknya Tetap",
                explanationId = "Nama bidang/olahraga berakhiran -ics (athletics, gymnastics, economics, politics, physics, electronics, maths) dan 'news' selalu TUNGGAL. Sedangkan 'means', 'series', dan 'species' memiliki bentuk tunggal dan jamak yang sama.",
                formulas = listOf(
                    "Selalu tunggal  →  Gymnastics is ... / Physics was ... / It's good news!",
                    "Bentuk tetap    →  a means / many means  |  a TV series / two TV series  |  a species / 200 species"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Physics was my favourite subject at school.",
                        indonesian = "Fisika adalah mata pelajaran favorit saya di sekolah."
                    ),
                    LessonExample(
                        english = "It's good news!",
                        indonesian = "Itu kabar baik!"
                    )
                )
            ),
            LessonSection(
                code = "C–E",
                heading = "Kata Benda Kelompok, 'police', 'people', dan Satuan Jumlah",
                explanationId = "Kata kelompok (audience, committee, company, family, firm, government, staff, team) bisa memakai kata kerja tunggal atau jamak. 'police' selalu JAMAK (tunggalnya: a police officer), jamak 'person' adalah 'people'. Jumlah uang, waktu, dan jarak dianggap satu kesatuan (TUNGGAL).",
                formulas = listOf(
                    "Kelompok (UK)  →  The government have/has decided ...",
                    "police / people →  The police are investigating ... (tunggal: a police officer) | They are nice people.",
                    "Uang/waktu/jarak →  Fifty thousand pounds was stolen. / Three years is a long time. / Two miles isn't very far."
                ),
                examples = listOf(
                    LessonExample(
                        english = "The police want to interview two men.",
                        indonesian = "Polisi ingin mewawancarai dua orang pria."
                    ),
                    LessonExample(
                        english = "There was a police officer directing traffic.",
                        indonesian = "Ada seorang petugas polisi yang mengatur lalu lintas."
                    ),
                    LessonExample(
                        english = "They're very nice people.",
                        indonesian = "Mereka adalah orang-orang yang sangat baik."
                    ),
                    LessonExample(
                        english = "Twelve hours is a long time to be on a plane.",
                        indonesian = "Dua belas jam adalah waktu yang lama untuk berada di dalam pesawat."
                    )
                ),
                noteId = "Hati-hati: jangan katakan 'The police is' atau 'Twelve hours are a long time'. Gunakan 'The police are/want' dan 'Twelve hours is'."
            )
        ),
        keyTakeaways = listOf(
            "Benda dua bagian (trousers, jeans, glasses, scissors) selalu jamak; gunakan 'a pair of' untuk satu buah.",
            "Bidang -ics (physics, maths, gymnastics) dan 'news' selalu tunggal; means/series/species bentuk tunggal & jamaknya sama.",
            "police selalu jamak (tunggal: a police officer); jamak 'person' adalah 'people'. Jumlah uang, waktu, dan jarak memakai kata kerja tunggal (Three years is ...)."
        )
    )

    val unit80 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 80,
        title = "Noun + noun (a bus driver / a headache)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 160–161 & kunci hlm. 353",
        summaryId = "Memahami gabungan dua kata benda (noun + noun) tempat kata pertama berfungsi menjelaskan jenis kata kedua, perbedaan 'a coffee cup' vs 'a cup of coffee', serta aturan kata benda pertama yang selalu tunggal (tanpa -s), termasuk frasa angka bertanda hubung.",
        sections = listOf(
            LessonSection(
                code = "A–C",
                heading = "Fungsi, Penulisan & Perbedaan 'a coffee cup' vs 'a cup of coffee'",
                explanationId = "Dalam konstruksi 'noun + noun', kata benda pertama bertindak seperti kata sifat yang menjelaskan jenis atau kegunaan kata benda kedua. Penulisannya bisa satu kata (a headache, toothpaste, a weekend) atau dua kata (a car park, a road sign). Perhatikan juga perbedaan wadah (a coffee cup) dengan isinya (a cup of coffee).",
                formulas = listOf(
                    "noun + noun       →  a bus driver, income tax, the city centre, an apple tree, a frying pan, a washing machine, a hotel reception desk",
                    "Satu / dua kata   →  a headache, toothpaste, a weekend  |  a car park, a road sign, seat belt, credit card, weather forecast",
                    "Wadah vs isi      →  a coffee cup (cangkir kopi, mungkin kosong)  vs  a cup of coffee (secangkir berisi kopi)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "A ticket to travel by train is a train ticket.",
                        indonesian = "Tiket untuk bepergian dengan kereta api adalah tiket kereta."
                    ),
                    LessonExample(
                        english = "Shoes for running are running shoes.",
                        indonesian = "Sepatu untuk berlari adalah sepatu lari."
                    ),
                    LessonExample(
                        english = "A person who cleans windows is a window cleaner.",
                        indonesian = "Orang yang membersihkan jendela adalah pembersih jendela."
                    )
                )
            ),
            LessonSection(
                code = "D–E",
                heading = "Kata Benda Pertama Selalu Tunggal (Tanpa -s)",
                explanationId = "Pada gabungan noun + noun—termasuk ukuran atau angka dengan tanda hubung—kata benda pertama SELALU tunggal (tanpa akhiran '-s'). Bandingkan ketika menjadi keterangan waktu/ukuran di akhir kalimat yang memakai bentuk jamak.",
                formulas = listOf(
                    "Selalu tunggal (-s hilang) →  a three-hour journey, a ten-pound note, a four-week course, a six-mile walk, two 14-year-old girls",
                    "Perbandingan               →  It was a four-week course.  vs  The course lasted four weeks."
                ),
                examples = listOf(
                    LessonExample(
                        english = "It's only a two-hour flight from London to Madrid.",
                        indonesian = "Penerbangannya hanya dua jam dari London ke Madrid."
                    ),
                    LessonExample(
                        english = "I only have a twenty-pound note.",
                        indonesian = "Saya hanya punya uang kertas dua puluh pound."
                    ),
                    LessonExample(
                        english = "At work we usually have a 15-minute break.",
                        indonesian = "Di tempat kerja kami biasanya punya waktu istirahat 15 menit."
                    ),
                    LessonExample(
                        english = "Sam's daughter is six years old. Sam has a six-year-old daughter.",
                        indonesian = "Putri Sam berusia enam tahun. Sam memiliki putri berusia enam tahun."
                    )
                ),
                noteId = "Hati-hati: tulis 'a three-hour journey' (BUKAN 'a three-hours journey'), dan 'a six-year-old daughter' (BUKAN 'a six-years-old daughter')."
            )
        ),
        keyTakeaways = listOf(
            "Pada 'noun + noun', kata pertama menjelaskan jenis kata kedua (a bus driver, a train ticket, running shoes, a window cleaner).",
            "Bedakan 'a coffee cup' (cangkirnya, bisa kosong) dengan 'a cup of coffee' (secangkir berisi kopi).",
            "Kata benda pertama selalu TUNGGAL tanpa -s, termasuk angka bertanda hubung: a two-hour flight, a twenty-pound note, a 15-minute break, a six-year-old daughter."
        )
    )
}
