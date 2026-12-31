package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons70To71 {

    val unit70 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 70,
        title = "Countable and uncountable 2",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 140–141 & kunci hlm. 350–351",
        summaryId = "Memahami kata benda yang bisa bersifat countable atau uncountable dengan makna yang berbeda (noise, paper, hair, room, experience, time, coffee), serta menghafal daftar kata benda yang selalu uncountable dalam bahasa Inggris (advice, furniture, information, luggage, news, progress, travel, weather, work, dll.).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Kata Benda dengan Dua Arti (Countable vs Uncountable)",
                explanationId = "Beberapa kata benda berubah makna tergantung apakah dipakai sebagai countable (spesifik/satuan) atau uncountable (bahan/konsep umum).",
                formulas = listOf(
                    "a noise (suara tertentu) vs noise (kebisingan umum)",
                    "a paper (koran) vs paper (kertas)",
                    "a hair (sehelai rambut) vs hair (rambut di kepala)",
                    "a room (kamar) vs room (ruang/tempat kosong)",
                    "experiences (kejadian yang dialami) vs experience (pengalaman kerja)",
                    "have a great time (bersenang-senang) vs have time (punya waktu)",
                    "a coffee (secangkir kopi) vs coffee (kopi sebagai minuman/biji)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The engine is making a strange noise.",
                        indonesian = "Mesin itu mengeluarkan suara yang aneh."
                    ),
                    LessonExample(
                        english = "There's room for two cars.",
                        indonesian = "Ada ruang/tempat untuk dua mobil."
                    ),
                    LessonExample(
                        english = "Your hair is too long. You should have it cut.",
                        indonesian = "Rambutmu terlalu panjang. Kamu sebaiknya memotongnya."
                    )
                ),
                noteId = "'hair' untuk seluruh rambut di kepala adalah uncountable (pakai 'is' dan 'it', bukan 'are/them')."
            ),
            LessonSection(
                code = "B",
                heading = "Kata Benda yang Umumnya Uncountable (Tanpa a/an dan -s)",
                explanationId = "Banyak kata benda yang dalam bahasa lain bisa dihitung, ternyata UNCOUNTABLE dalam bahasa Inggris. Jangan pakai 'a/an' dan jangan tambahkan '-s': accommodation, advice, baggage, behaviour, bread, chaos, damage, furniture, information, luck, luggage, news, permission, progress, scenery, traffic, travel, weather, work.",
                formulas = listOf(
                    "✗ an advice / furnitures / informations / a news / travels (spesifik)",
                    "✓ some bread / a loaf of bread   |   The news WAS ...",
                    "travel (bepergian secara umum)  vs  a trip / a journey (perjalanan spesifik)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm going to buy some bread.",
                        indonesian = "Saya akan membeli roti."
                    ),
                    LessonExample(
                        english = "Where are you going to put all your furniture?",
                        indonesian = "Di mana kamu akan meletakkan semua perabotanmu?"
                    ),
                    LessonExample(
                        english = "The news was unexpected.",
                        indonesian = "Berita itu tidak terduga."
                    ),
                    LessonExample(
                        english = "Our journey from Paris to Moscow was very tiring.",
                        indonesian = "Perjalanan kami dari Paris ke Moskow sangat melelahkan."
                    ),
                    LessonExample(
                        english = "Bad news doesn't make people happy.",
                        indonesian = "Berita buruk tidak membuat orang bahagia."
                    ),
                    LessonExample(
                        english = "We have no furniture.",
                        indonesian = "Kami tidak memiliki perabotan."
                    ),
                    LessonExample(
                        english = "She's made good progress.",
                        indonesian = "Dia telah membuat kemajuan yang bagus."
                    ),
                    LessonExample(
                        english = "The damage caused by the storm will cost a lot to repair.",
                        indonesian = "Kerusakan yang disebabkan oleh badai akan memakan banyak biaya untuk diperbaiki."
                    )
                ),
                noteId = "Hati-hati 'news': meski berakhiran -s, 'news' selalu tunggal/uncountable ('The news WAS', 'Bad news DOESN'T')."
            )
        ),
        keyTakeaways = listOf(
            "Bedakan makna countable vs uncountable: a noise/noise, a paper/paper, a hair/hair, a room/room, experiences/experience, a great time/time, a coffee/coffee.",
            "Jangan pakai a/an atau -s untuk: accommodation, advice, baggage, behaviour, bread, chaos, damage, furniture, information, luck, luggage, news, permission, progress, scenery, traffic, travel, weather, work.",
            "Untuk satu perjalanan spesifik gunakan 'a trip' atau 'a journey', bukan 'a travel'."
        )
    )

    val unit71 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 71,
        title = "Countable nouns with a/an and some",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 142–143 & kunci hlm. 351",
        summaryId = "Menguasai penggunaan artikel a/an untuk singular countable nouns (termasuk jenis benda, seruan, profesi, dan ciri fisik), penggunaan plural tanpa artikel untuk pernyataan umum, serta dua fungsi 'some' pada plural countable nouns.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Singular Countable Wajib Pakai a/an/the/my & Menyebut Jenis",
                explanationId = "Kata benda countable tunggal TIDAK boleh berdiri tanpa penentu (a/an/the/my). Saat menyebut jenis suatu benda/orang, bentuk tunggal memakai 'a/an', sedangkan bentuk jamak TIDAK memakai 'some'.",
                formulas = listOf(
                    "Singular  →  Do you need an umbrella? / What a beautiful day! / A dog is an animal.",
                    "Plural    →  Dogs are animals. / Those are nice chairs. (TANPA 'some')"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Do you need an umbrella?",
                        indonesian = "Apakah kamu memerlukan payung?"
                    ),
                    LessonExample(
                        english = "She never wears a hat.",
                        indonesian = "Dia tidak pernah memakai topi."
                    ),
                    LessonExample(
                        english = "What a beautiful day!",
                        indonesian = "Betapa indahnya hari ini!"
                    ),
                    LessonExample(
                        english = "A dog is an animal.",
                        indonesian = "Anjing adalah seekor hewan."
                    ),
                    LessonExample(
                        english = "Dogs are animals.",
                        indonesian = "Anjing-anjing adalah hewan."
                    ),
                    LessonExample(
                        english = "An eagle is a bird.",
                        indonesian = "Elang adalah seekor burung."
                    ),
                    LessonExample(
                        english = "What a lovely present!",
                        indonesian = "Betapa indahnya hadiah ini!"
                    ),
                    LessonExample(
                        english = "Don't go out without an umbrella.",
                        indonesian = "Jangan pergi keluar tanpa payung."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Dua Kegunaan 'some' dengan Plural Countable Nouns",
                explanationId = "Gunakan 'some' sebelum plural countable nouns untuk: (1) menyatakan 'sejumlah/beberapa', dan (2) menyatakan 'sebagian (tidak semua)'. JANGAN gunakan 'some' saat membicarakan sesuatu secara umum.",
                formulas = listOf(
                    "1. Sejumlah / beberapa  →  I've seen some good movies recently.",
                    "2. Sebagian (bukan semua)  →  Some children learn very quickly.",
                    "✗ Hal umum  →  I love bananas. / She writes books. (BUKAN some bananas/some books)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I've seen some good movies recently.",
                        indonesian = "Saya sudah menonton beberapa film bagus akhir-akhir ini."
                    ),
                    LessonExample(
                        english = "I need some new sunglasses.",
                        indonesian = "Saya membutuhkan kacamata hitam baru."
                    ),
                    LessonExample(
                        english = "Some children learn very quickly.",
                        indonesian = "Sebagian anak belajar dengan sangat cepat."
                    ),
                    LessonExample(
                        english = "Some birds, for example the penguin, cannot fly.",
                        indonesian = "Sebagian burung, misalnya penguin, tidak bisa terbang."
                    ),
                    LessonExample(
                        english = "My aunt is a writer. She writes books.",
                        indonesian = "Bibi saya seorang penulis. Dia menulis buku."
                    ),
                    LessonExample(
                        english = "Mark works in a bookshop. He sells books.",
                        indonesian = "Mark bekerja di toko buku. Dia menjual buku."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Wajib Pakai a/an untuk Profesi & Ciri Fisik Tunggal",
                explanationId = "Ketika menyebutkan pekerjaan/profesi seseorang, sifat perannya, atau ciri fisik tunggal, selalu gunakan 'a/an'. Untuk ciri fisik jamak (seperti 'blue eyes'), jangan gunakan 'a/an'.",
                formulas = listOf(
                    "Profesi  →  Sandra is a nurse. / Would you like to be an English teacher?",
                    "Ciri fisik tunggal  →  Jack has a long nose.",
                    "Ciri fisik jamak    →  Jack has blue eyes. (TANPA 'a')"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Sarah looks after patients in hospital. She's a nurse.",
                        indonesian = "Sarah merawat pasien di rumah sakit. Dia seorang perawat."
                    ),
                    LessonExample(
                        english = "Are you a careful driver?",
                        indonesian = "Apakah kamu pengemudi yang berhati-hati?"
                    ),
                    LessonExample(
                        english = "He's a liar.",
                        indonesian = "Dia seorang pembohong."
                    )
                ),
                noteId = "Ingat pengejaan bunyi vokal: 'an umbrella', 'an eagle', 'an English teacher', tetapi 'a nurse', 'a liar', 'a careful driver'."
            )
        ),
        keyTakeaways = listOf(
            "Singular countable wajib memakai a/an/the/my (termasuk seruan 'What a ...!').",
            "Gunakan 'some' untuk 'beberapa' atau 'sebagian (tidak semua)', jangan untuk pernyataan umum (I love bananas; He sells books).",
            "Wajib pakai 'a/an' untuk profesi (a nurse, an English teacher, a liar) dan ciri fisik tunggal (a long nose), tapi plural tanpa 'a' (blue eyes)."
        )
    )
}
