package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons17To18 {

    val unit17 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 17,
        title = "have and have got",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 34–35",
        summaryId = "Memahami perbedaan dan persamaan antara have dan have got untuk kepemilikan/keadaan, cara membentuk kalimat tanya & negatif (present & past), serta penggunaan have saja (tanpa got) untuk tindakan dan pengalaman.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Kepemilikan, Hubungan Keluarga, Penyakit, dan Janji",
                explanationId = "Untuk menyatakan kepemilikan, hubungan keluarga, kondisi penyakit, atau janji/jadwal, kita dapat memakai have atau have got tanpa perbedaan makna. Pada makna ini, TIDAK boleh memakai bentuk continuous (bukan I'm having). Untuk masa lampau, gunakan had (umumnya tanpa got).",
                formulas = listOf(
                    "Present: S + have / has  =  S + have got / has got",
                    "Tidak boleh continuous untuk kepemilikan:  ✗ I'm having a nice room  →  ✓ I have / I've got a nice room",
                    "Past: S + had (umumnya tanpa 'got')"
                ),
                examples = listOf(
                    LessonExample(
                        english = "They have a new car. / They've got a new car.",
                        indonesian = "Mereka punya mobil baru."
                    ),
                    LessonExample(
                        english = "Lisa has two brothers. / Lisa has got two brothers.",
                        indonesian = "Lisa punya dua saudara laki-laki."
                    ),
                    LessonExample(
                        english = "I have a headache. / I've got a headache.",
                        indonesian = "Saya sedang sakit kepala."
                    ),
                    LessonExample(
                        english = "We're enjoying our holiday. We have / We've got a nice room in the hotel.",
                        indonesian = "Kami sedang menikmati liburan kami. Kami punya kamar yang bagus di hotel."
                    ),
                    LessonExample(
                        english = "Lisa had long hair when she was a child.",
                        indonesian = "Lisa punya rambut panjang waktu ia masih kecil."
                    )
                ),
                noteId = "Ingat: Untuk makna kepemilikan/keadaan, bentuk 'We're having a nice room' salah. Untuk masa lampau gunakan 'had' (tanpa got): 'I had a cold yesterday.' • 'We had a great room last year.'"
            ),
            LessonSection(
                code = "B",
                heading = "Kalimat Tanya dan Negatif",
                explanationId = "Pada waktu present, kita bisa memakai do/does (dengan have) atau have/has ... got. Bentuk 'Have you any ... ?' tetap benar tetapi lebih jarang digunakan. Pada waktu past, gunakan did / didn't (tanpa got).",
                formulas = listOf(
                    "Present (?): Do/Does + S + have ... ?  atau  Have/Has + S + got ... ?  (jarang: Have + S + ... ?)",
                    "Present (−): S + don't/doesn't + have ...  atau  S + haven't/hasn't + got ...",
                    "Past (?): Did + S + have ... ?    |    Past (−): S + didn't + have ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Do you have any questions? / Have you got any questions?",
                        indonesian = "Apakah kamu punya pertanyaan? (Bentuk 'Have you any questions?' lebih jarang.)"
                    ),
                    LessonExample(
                        english = "I don't have any questions. / I haven't got any questions.",
                        indonesian = "Saya tidak punya pertanyaan."
                    ),
                    LessonExample(
                        english = "Did you have a car when you were living in Paris?",
                        indonesian = "Apakah kamu punya mobil saat kamu tinggal di Paris?"
                    ),
                    LessonExample(
                        english = "I didn't have my phone, so I couldn't call you.",
                        indonesian = "Saya tidak membawa ponsel saya, jadi saya tidak bisa meneleponmu."
                    ),
                    LessonExample(
                        english = "Lisa had long hair, didn't she?",
                        indonesian = "Lisa dulu punya rambut panjang, bukan?"
                    )
                ),
                noteId = "Contoh latihan hlm. 35 & 339: 'She couldn't get into the house. She didn't have a key.' • 'They don't have / haven't got any money.' • 'We got wet in the rain yesterday. We didn't have an umbrella.' • 'Jack doesn't have / hasn't got a car.' • 'Where's the remote control?' 'I don't have / haven't got it.'"
            ),
            LessonSection(
                code = "C",
                heading = "have (BUKAN have got) untuk Tindakan dan Pengalaman",
                explanationId = "Untuk berbagai ungkapan tindakan dan pengalaman, kita hanya boleh memakai have — TIDAK boleh memakai have got. Dalam makna tindakan ini, bentuk continuous (I'm having dll.) BOLEH dipakai, dan kalimat tanya/negatif memakai do/does/did.",
                formulas = listOf(
                    "Tindakan/pengalaman: have breakfast / dinner / a cup of coffee / something to eat",
                    "Aktivitas/istirahat: have a bath / a shower / a swim / a break / a rest / a party / a holiday",
                    "Pengalaman/obrolan: have an accident / an experience / a dream / a look (at) / a chat / a discussion / a conversation",
                    "Perasaan/lainnya: have trouble / difficulty / fun / a good time / a baby (= melahirkan)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Sometimes I have a sandwich for my lunch. (bukan I've got)",
                        indonesian = "Kadang-kadang saya makan roti lapis untuk makan siang saya."
                    ),
                    LessonExample(
                        english = "I've got / I have some sandwiches. Would you like one?",
                        indonesian = "Saya punya beberapa roti lapis. Mau satu? (Di sini maknanya kepemilikan.)"
                    ),
                    LessonExample(
                        english = "We're having a great time.",
                        indonesian = "Kami sedang bersenang-senang / menikmati waktu yang luar biasa."
                    ),
                    LessonExample(
                        english = "'Where's Mark?' 'He's having a shower.'",
                        indonesian = "'Di mana Mark?' 'Dia sedang mandi.'"
                    ),
                    LessonExample(
                        english = "I don't usually have a big breakfast.",
                        indonesian = "Saya biasanya tidak sarapan dalam porsi besar."
                    ),
                    LessonExample(
                        english = "Did you have trouble finding somewhere to stay?",
                        indonesian = "Apakah kamu kesulitan menemukan tempat menginap?"
                    ),
                    LessonExample(
                        english = "Suzanne had a baby a few weeks ago.",
                        indonesian = "Suzanne melahirkan bayi beberapa minggu yang lalu."
                    )
                ),
                noteId = "Contoh latihan hlm. 35 & 339: 'How often do you have a shower?' • 'David starts work at 8 o'clock and has a break at 10.30.' • 'We had a party last week.' • 'Can you have a look at it for me?' • 'I was having a shower when the light went out suddenly.'"
            )
        ),
        keyTakeaways = listOf(
            "Untuk kepemilikan, hubungan keluarga, penyakit, dan janji: have dan have got sama artinya, dan TIDAK boleh memakai continuous.",
            "Pada masa lampau, gunakan had, Did ... have?, dan didn't have (umumnya tanpa got).",
            "Untuk tindakan/pengalaman (have breakfast, have a shower, have fun, have a baby, have a look), wajib pakai have — BUKAN have got.",
            "Dalam makna tindakan/pengalaman, bentuk continuous (I'm having / I was having) boleh digunakan dan tanya/negatif memakai do/does/did."
        )
    )

    val unit18 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 18,
        title = "used to (do)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 36–37",
        summaryId = "Menggunakan used to + infinitive untuk kebiasaan atau keadaan di masa lampau yang sekarang sudah tidak lagi terjadi, lengkap dengan bentuk tanya/negatif serta perbandingannya dengan was doing dan be used to doing.",
        sections = listOf(
            LessonSection(
                code = "A & B",
                heading = "Rumus & Kegunaan used to (do)",
                explanationId = "Gunakan used to + infinitive (kata kerja dasar) untuk membicarakan sesuatu yang dulu sering dilakukan di masa lampau, atau suatu situasi/keadaan yang dulu benar, tetapi SEKARANG tidak lagi.",
                formulas = listOf(
                    "(+) S + used to + infinitive (used to travel, used to play, used to be, used to have)",
                    "Makna: dulu rutin / dulu benar di masa lampau  →  sekarang sudah berhenti / berubah"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Nicola doesn't travel much these days. But she used to travel a lot.",
                        indonesian = "Nicola tidak banyak bepergian akhir-akhir ini. Tetapi dulu ia sering bepergian."
                    ),
                    LessonExample(
                        english = "I used to play tennis a lot, but I don't play very much now.",
                        indonesian = "Saya dulu sering bermain tenis, tetapi sekarang tidak terlalu sering."
                    ),
                    LessonExample(
                        english = "This building is now a furniture shop. It used to be a cinema.",
                        indonesian = "Gedung ini sekarang adalah toko furnitur. Dulunya gedung ini adalah bioskop."
                    ),
                    LessonExample(
                        english = "Lisa used to have very long hair when she was a child.",
                        indonesian = "Lisa dulu punya rambut yang sangat panjang ketika ia masih kecil."
                    )
                ),
                noteId = "Contoh latihan hlm. 37 & 339–340: 'Sophie used to have/ride a motorbike, but last year she sold it and bought a car.' • 'They used to live in Paris.' • 'Jackie used to be my best friend.' • 'It used to take more than an hour.' • 'There used to be a hotel near the airport.'"
            ),
            LessonSection(
                code = "C",
                heading = "Tidak Ada Bentuk Present untuk used to",
                explanationId = "Bentuk 'used to' HANYA untuk masa lampau. JANGAN mengatakan 'I use to do' untuk menyatakan kebiasaan di masa sekarang — gunakan Present simple (I do).",
                formulas = listOf(
                    "Dulu (lampau): S + used to + V1",
                    "Sekarang (present): S + V1 / V1+s  (✗ I use to live  →  ✓ I live)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We used to live in a small village, but now we live in a city.",
                        indonesian = "Kami dulu tinggal di desa kecil, tetapi sekarang kami tinggal di kota."
                    ),
                    LessonExample(
                        english = "There used to be four cinemas in the town. Now there is only one.",
                        indonesian = "Dulu ada empat bioskop di kota ini. Sekarang hanya ada satu."
                    )
                ),
                noteId = "Bandingkan: untuk situasi sekarang selalu pakai present simple seperti 'now we live', 'now there is', atau 'I don't play very much now'. Contoh latihan hlm. 37 & 339–340: 'She used to be very lazy, but she works very hard these days.'"
            ),
            LessonSection(
                code = "D",
                heading = "Kalimat Tanya dan Negatif",
                explanationId = "Dalam kalimat tanya dan negatif dengan did / didn't, kata 'used' berubah kembali menjadi 'use' (tanpa huruf -d). Pada bentuk negatif juga kadang digunakan 'used not to', meski 'didn't use to' jauh lebih umum.",
                formulas = listOf(
                    "(?) Did + S + use to + infinitive ... ?",
                    "(−) S + didn't use to + infinitive ...  (atau: S + used not to + infinitive ...)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Did you use to eat a lot of sweets when you were a child?",
                        indonesian = "Apakah kamu dulu sering makan banyak permen waktu masih kecil?"
                    ),
                    LessonExample(
                        english = "I didn't use to like him.",
                        indonesian = "Saya dulu tidak menyukainya. (Bisa juga: I used not to like him.)"
                    )
                ),
                noteId = "Perhatikan ejaan: 'did you use to ... ?' dan 'didn't use to ...' (tanpa -d di akhir 'use'). Contoh latihan hlm. 37 & 339–340: 'What games did you use to play?' • 'I didn't use to eat as much.'"
            ),
            LessonSection(
                code = "E",
                heading = "Perbandingan: I used to do vs I was doing",
                explanationId = "Jangan tertukar antara kebiasaan masa lalu (used to do) dan aktivitas yang sedang berlangsung tepat pada suatu momen tertentu di masa lalu (was/were doing).",
                formulas = listOf(
                    "I used to do  →  kebiasaan rutin / situasi berulang di masa lampau",
                    "I was doing  →  sedang berada di tengah-tengah aktivitas pada momen tertentu di masa lampau"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I used to watch TV a lot.",
                        indonesian = "Saya dulu sering menonton TV. (Kebiasaan masa lalu.)"
                    ),
                    LessonExample(
                        english = "I was watching TV when Rob called.",
                        indonesian = "Saya sedang menonton TV ketika Rob menelepon. (Tepat pada momen itu.)"
                    )
                )
            ),
            LessonSection(
                code = "F",
                heading = "Jangan Tertukar: I used to do vs I am used to doing (Unit 61)",
                explanationId = "Dua pola ini terlihat mirip tetapi artinya sangat berbeda. 'used to + V1' menceritakan masa lampau yang sudah tidak terjadi lagi, sedangkan 'am/is/are used to + V-ing' berarti 'terbiasa melakukan sesuatu' sekarang.",
                formulas = listOf(
                    "S + used to + V1  →  dulu melakukan / dulu begitu (sekarang tidak lagi)",
                    "S + be (am/is/are) + used to + V-ing / noun  →  terbiasa dengan (dan tidak masalah)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I used to live alone.",
                        indonesian = "Saya dulu tinggal sendirian (tetapi sekarang tidak lagi)."
                    ),
                    LessonExample(
                        english = "I am used to living alone.",
                        indonesian = "Saya sudah terbiasa tinggal sendirian (dan merasa nyaman dengan itu)."
                    )
                ),
                noteId = "Materi lengkap tentang 'be/get used to + -ing' dibahas lebih lanjut pada Unit 61."
            )
        ),
        keyTakeaways = listOf(
            "Rumus utama: used to + infinitive untuk kebiasaan atau keadaan masa lampau yang sekarang tidak lagi terjadi.",
            "Tidak ada bentuk present untuk used to — gunakan Present simple untuk kebiasaan sekarang.",
            "Kalimat tanya & negatif: Did (you) use to ... ? dan didn't use to ... (tanpa huruf -d pada use).",
            "Bedakan I used to do (dulu), I was doing (sedang terjadi saat itu), dan I am used to doing (terbiasa sekarang)."
        )
    )
}
