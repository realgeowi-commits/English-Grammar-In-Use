package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons64To66 {

    val unit64 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 64,
        title = "to ... , for ... and so that ...",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 128–129 & kunci hlm. 349",
        summaryId = "Memahami tiga cara utama menyatakan tujuan dan fungsi: to + infinitive (tujuan tindakan orang), for + noun / for -ing (tujuan berupa benda atau fungsi sebuah alat), serta so that + klausa (sering memakai can/could atau will/would).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "to + infinitive untuk Menyatakan Tujuan (Purpose)",
                explanationId = "Gunakan 'to + V1' untuk menjelaskan MENGAPA seseorang melakukan suatu tindakan (menjawab pertanyaan 'why?').",
                formulas = listOf(
                    "aksi utama + to + V1   →   menyatakan alasan/tujuan",
                    "✗ for + V1 / for to + V1   (JANGAN pakai 'for' sebelum infinitive!)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I called the restaurant to reserve a table.",
                        indonesian = "Saya menelepon restoran untuk memesan meja."
                    ),
                    LessonExample(
                        english = "We shouted to warn everybody of the danger.",
                        indonesian = "Kami berteriak untuk memperingatkan semua orang tentang bahaya itu."
                    ),
                    LessonExample(
                        english = "I opened the box to see what was in it.",
                        indonesian = "Saya membuka kotak itu untuk melihat apa yang ada di dalamnya."
                    )
                ),
                noteId = "Salah jika berkata 'I called the restaurant for reserve a table'. Untuk tindakan orang, gunakan 'to reserve'."
            ),
            LessonSection(
                code = "B",
                heading = "Noun / Pronoun + to + infinitive",
                explanationId = "Kita juga memakai 'to + V1' setelah kata benda atau kata ganti tak tentu (a place, something, money, time, chance, opportunity, energy) untuk menjelaskan apa yang bisa dilakukan dengannya.",
                formulas = listOf(
                    "a place / something / a chair + to + V1 (+ preposisi jika perlu)",
                    "money / time / chance / opportunity / energy + to + V1"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Is there a chair to sit on?",
                        indonesian = "Apakah ada kursi untuk diduduki?"
                    ),
                    LessonExample(
                        english = "I need something to open this bottle with.",
                        indonesian = "Saya butuh sesuatu untuk membuka botol ini."
                    ),
                    LessonExample(
                        english = "We'll need time to make a decision.",
                        indonesian = "Kita akan membutuhkan waktu untuk mengambil keputusan."
                    ),
                    LessonExample(
                        english = "I'm going to London for a few days. I'll have a chance to see some friends.",
                        indonesian = "Saya akan pergi ke London selama beberapa hari. Saya akan punya kesempatan bertemu beberapa teman."
                    )
                ),
                noteId = "Perhatikan preposisi di akhir kalimat jika kata kerjanya memerlukannya: 'a chair to sit ON', 'something to open this bottle WITH'."
            ),
            LessonSection(
                code = "C",
                heading = "Perbedaan for + noun vs to + verb vs for -ing",
                explanationId = "Gunakan 'for + noun' jika tujuannya berupa kata benda, dan 'to + verb' jika tujuannya berupa tindakan. Adapun 'for + verb-ing' dipakai untuk menjelaskan FUNGSI/KEGUNAAN umum suatu benda, BUKAN tujuan tindakan seseorang.",
                formulas = listOf(
                    "for + noun   →   We stopped for petrol.",
                    "to + V1      →   We stopped to get petrol.",
                    "for + V-ing  →   fungsi benda (This brush is for washing the dishes.)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I went to the dentist for a check-up.",
                        indonesian = "Saya pergi ke dokter gigi untuk pemeriksaan."
                    ),
                    LessonExample(
                        english = "This brush is for washing the dishes.",
                        indonesian = "Sikat ini digunakan untuk mencuci piring."
                    ),
                    LessonExample(
                        english = "I went into the kitchen to wash the dishes.",
                        indonesian = "Saya masuk ke dapur untuk mencuci piring."
                    ),
                    LessonExample(
                        english = "Do you wear glasses for reading?",
                        indonesian = "Apakah kamu memakai kacamata untuk membaca?"
                    ),
                    LessonExample(
                        english = "I put on my glasses to read the letter.",
                        indonesian = "Saya memakai kacamataku untuk membaca surat itu."
                    )
                ),
                noteId = "Kunci cepat: menjelaskan benda itu 'untuk apa'? Pakai 'for -ing'. Menjelaskan orang itu 'melakukan ini untuk apa'? Pakai 'to + V1'."
            ),
            LessonSection(
                code = "D",
                heading = "so that + klausa (dengan can/could & will/would)",
                explanationId = "Gunakan 'so that' (supaya/agar) ketika tujuan diikuti subjek + kata kerja lengkap, terutama bersama 'can/could' (kemampuan) atau 'will/would' (terutama dalam kalimat negatif 'won't/wouldn't').",
                formulas = listOf(
                    "so that + S + can / will (present/future)",
                    "so that + S + could / would (past)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "She's learning English so that she can study in Canada.",
                        indonesian = "Dia belajar bahasa Inggris supaya dia bisa kuliah di Kanada."
                    ),
                    LessonExample(
                        english = "I hurried so that I wouldn't be late.",
                        indonesian = "Saya bergegas agar saya tidak terlambat."
                    ),
                    LessonExample(
                        english = "I wore warm clothes so that I wouldn't get cold.",
                        indonesian = "Saya memakai pakaian hangat supaya saya tidak kedinginan."
                    )
                ),
                noteId = "Ketika subjeknya sama dan kalimat positif sederhana, 'to + V1' biasanya lebih singkat; tetapi saat ada 'can/could' atau tujuan negatif ('wouldn't be late'), 'so that' jauh lebih alami dan jelas."
            )
        ),
        keyTakeaways = listOf(
            "Gunakan 'to + V1' untuk menjelaskan tujuan tindakan seseorang (bukan 'for + V1').",
            "Gunakan 'for + noun' (for petrol, for a check-up) dan 'for -ing' untuk fungsi alat/benda.",
            "Gunakan 'so that' diikuti subjek + can/could atau will/would (terutama untuk menghindari hasil negatif: 'so that I wouldn't ...')."
        )
    )

    val unit65 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 65,
        title = "Adjective + to ...",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 130–131 & kunci hlm. 349–350",
        summaryId = "Memahami pola kata sifat diikuti to-infinitive: struktur hard/easy/safe to do (tanpa objek ganda di akhir), penilaian perilaku dengan 'It's nice of somebody to ...', reaksi perasaan (sorry/glad/surprised to ...), urutan (the first/last/only to ...), serta kepastian (sure/likely/bound to ...).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Adjective + to ... (tanpa objek di belakang)",
                explanationId = "Untuk menilai seberapa mudah, sulit, atau aman suatu hal, kita bisa memakai pola 'It is + adjective + to + V1 + object' ATAU memindahkan objeknya ke depan menjadi subjek. Jika objek sudah di depan, JANGAN mengulangi kata ganti objek ('him/it/them') di akhir kalimat.",
                formulas = listOf(
                    "It is hard to understand him.   =   He is hard to understand.  (✗ him)",
                    "a/an + adjective + noun + to + V1   (a difficult question to answer)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Do you think this water is safe to drink?",
                        indonesian = "Apakah menurutmu air ini aman untuk diminum?"
                    ),
                    LessonExample(
                        english = "This is a difficult question to answer.",
                        indonesian = "Ini adalah pertanyaan yang sulit untuk dijawab."
                    ),
                    LessonExample(
                        english = "The window was difficult to open.",
                        indonesian = "Jendela itu sulit untuk dibuka."
                    ),
                    LessonExample(
                        english = "It was a difficult question to answer.",
                        indonesian = "Itu adalah pertanyaan yang sulit untuk dijawab."
                    )
                ),
                noteId = "Hati-hati kesalahan umum: jangan katakan 'This water is safe to drink it' atau 'The window was difficult to open it'."
            ),
            LessonSection(
                code = "B",
                heading = "It's nice of somebody to ...",
                explanationId = "Untuk memuji atau mengkritik perilaku seseorang dalam situasi tertentu, gunakan pola 'It is/was + adjective + of + somebody + to + V1'. Kata sifat yang umum antara lain nice, kind, generous, careless, silly, stupid, unfair, dan inconsiderate.",
                formulas = listOf(
                    "It is/was + nice / kind / generous / careless / silly / unfair + OF + somebody + to + V1"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It was nice of you to take me to the airport.",
                        indonesian = "Baik sekali kamu mengantarku ke bandara."
                    ),
                    LessonExample(
                        english = "It was inconsiderate of our neighbours to make so much noise.",
                        indonesian = "Tetangga kami sangat tidak bertenggang rasa karena membuat keributan sebesar itu."
                    ),
                    LessonExample(
                        english = "It was careless of me to leave the door unlocked.",
                        indonesian = "Saya ceroboh karena membiarkan pintu tidak terkunci."
                    )
                ),
                noteId = "Gunakan preposisi 'OF' (bukan 'for') ketika kata sifatnya menilai sikap/sifat orang yang melakukan tindakan."
            ),
            LessonSection(
                code = "C",
                heading = "Reaksi Perasaan + to ...",
                explanationId = "Kata sifat yang menunjukkan emosi atau reaksi perasaan—seperti sorry, glad, pleased, relieved, surprised, amazed, sad, dan disappointed—sering diikuti 'to + V1' untuk menjelaskan penyebab perasaan tersebut.",
                formulas = listOf(
                    "sorry / glad / pleased / relieved / surprised / amazed / sad / disappointed + to + V1"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm sorry to hear that your mother isn't well.",
                        indonesian = "Saya turut sedih mendengar bahwa ibumu kurang sehat."
                    ),
                    LessonExample(
                        english = "Was Julia surprised to see you?",
                        indonesian = "Apakah Julia terkejut melihatmu?"
                    ),
                    LessonExample(
                        english = "We were very relieved to hear that everyone was safe.",
                        indonesian = "Kami sangat lega mendengar bahwa semua orang selamat."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "the first / the second / the next / the last / the only + to ...",
                explanationId = "Setelah penanda urutan seperti the first, the second, the next, the last, dan the only (baik dengan atau tanpa noun), gunakan 'to + V1'.",
                formulas = listOf(
                    "the first / second / next / last / only (+ noun) + to + V1"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I was the only one to arrive on time.",
                        indonesian = "Saya adalah satu-satunya orang yang tiba tepat waktu."
                    ),
                    LessonExample(
                        english = "You will be the first to know.",
                        indonesian = "Kamu akan menjadi orang pertama yang tahu."
                    ),
                    LessonExample(
                        english = "Paul was the last person to arrive.",
                        indonesian = "Paul adalah orang terakhir yang tiba."
                    ),
                    LessonExample(
                        english = "Neil Armstrong was the first man to walk on the moon.",
                        indonesian = "Neil Armstrong adalah manusia pertama yang berjalan di bulan."
                    )
                )
            ),
            LessonSection(
                code = "E",
                heading = "sure / likely / bound + to ...",
                explanationId = "Untuk menyatakan tingkat kepastian atau kemungkinan tentang sesuatu yang akan terjadi, gunakan pola 'be + sure / likely / bound + to + V1'.",
                formulas = listOf(
                    "be sure to + V1     →   pasti akan terjadi",
                    "be bound to + V1    →   pasti / hampir pasti terjadi",
                    "be (not) likely to + V1  →   (tidak) mungkin terjadi"
                ),
                examples = listOf(
                    LessonExample(
                        english = "She's bound to pass the exam.",
                        indonesian = "Dia pasti akan lulus ujian itu."
                    ),
                    LessonExample(
                        english = "It's not likely to happen.",
                        indonesian = "Itu tidak mungkin terjadi."
                    ),
                    LessonExample(
                        english = "He's sure to forget anything you tell him.",
                        indonesian = "Dia pasti akan melupakan apa pun yang kamu katakan padanya."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Pada 'He is hard to understand' / 'This water is safe to drink', jangan tambahkan objek (him/it) di akhir.",
            "Gunakan 'It's + adjective + OF somebody + to ...' untuk menilai sifat/perilaku seseorang.",
            "Reaksi perasaan (sorry/glad/surprised/relieved), urutan (the first/last/only), dan kepastian (sure/likely/bound) semuanya diikuti 'to + V1'."
        )
    )

    val unit66 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 66,
        title = "to ... (afraid to do) and preposition + -ing (afraid of -ing)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 132–133 & kunci hlm. 350",
        summaryId = "Membedakan secara presisi arti antara pola adjective + to-infinitive dan adjective + preposition + -ing pada pasangan kunci afraid (to do vs of -ing), interested (in doing vs to hear/see/know), dan sorry (for doing vs to do).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "afraid to do vs afraid of -ing",
                explanationId = "'Afraid to do something' berarti kamu TIDAK BERANI melakukan tindakan itu (keputusan sadar karena takut bahaya/akibat buruk). Sebaliknya, 'afraid of -ing' berarti kamu merasa takut suatu hal buruk akan terjadi padamu secara tidak sengaja (kamu tidak sengaja melakukannya).",
                formulas = listOf(
                    "afraid to + V1    →   tidak berani melakukan sesuatu (pilihan sadar)",
                    "afraid of + V-ing →   takut hal buruk terjadi tanpa sengaja (risiko)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "People are afraid to walk here at night.",
                        indonesian = "Orang-orang takut/tidak berani berjalan di sini pada malam hari."
                    ),
                    LessonExample(
                        english = "The path was icy, so we walked very carefully. We were afraid of falling.",
                        indonesian = "Jalannya beres, jadi kami berjalan sangat hati-hati. Kami takut terjatuh."
                    ),
                    LessonExample(
                        english = "I was afraid to go near the dog because I was afraid of being bitten.",
                        indonesian = "Saya takut mendekati anjing itu karena saya takut digigit."
                    ),
                    LessonExample(
                        english = "I'm afraid of losing my passport.",
                        indonesian = "Saya takut kehilangan paspor saya."
                    ),
                    LessonExample(
                        english = "I was afraid to tell her.",
                        indonesian = "Saya tidak berani memberi tahunya."
                    ),
                    LessonExample(
                        english = "We were afraid of missing our train.",
                        indonesian = "Kami takut ketinggalan kereta kami."
                    )
                ),
                noteId = "Uji cepat: tidak ada orang yang sengaja ingin 'jatuh', 'digigit', 'kehilangan paspor', atau 'ketinggalan kereta', sehingga semuanya memakai 'afraid OF -ing'."
            ),
            LessonSection(
                code = "B",
                heading = "interested in doing vs interested to hear/see/know",
                explanationId = "Gunakan 'interested in doing' ketika kamu tertarik atau mempertimbangkan untuk melakukan suatu aktivitas. Gunakan 'interested to hear/see/know/learn' saat kamu merasa tertarik mendengar atau mengetahui sebuah informasi.",
                formulas = listOf(
                    "interested in + V-ing   →   tertarik / berniat melakukan sesuatu",
                    "interested to + hear / see / know / read / learn   →   reaksi terhadap info"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Let me know if you're interested in joining the club.",
                        indonesian = "Beri tahu saya jika kamu tertarik bergabung dengan klub itu."
                    ),
                    LessonExample(
                        english = "Nicola is interested in starting her own business.",
                        indonesian = "Nicola tertarik memulai bisnisnya sendiri."
                    ),
                    LessonExample(
                        english = "I was interested to hear that Tanya left her job.",
                        indonesian = "Saya tertarik mendengar bahwa Tanya keluar dari pekerjaannya."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "sorry for (doing) vs sorry to ...",
                explanationId = "'Sorry for (doing) / sorry about' dipakai untuk meminta maaf atas sesuatu yang sudah kamu lakukan sebelumnya (juga bisa 'sorry I shouted'). Sedangkan 'sorry to + V1' dipakai untuk menyatakan penyesalan atas kabar buruk sekarang atau meminta maaf dengan sopan saat menyela/merepotkan.",
                formulas = listOf(
                    "sorry for + V-ing / noun   →   meminta maaf atas tindakan masa lalu",
                    "sorry to + hear/see/learn  →   turut sedih/menyesal atas kabar",
                    "sorry to + bother/interrupt →  maaf telah mengganggu/menyela"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm sorry for shouting at you yesterday.",
                        indonesian = "Maaf karena sudah membentakmu kemarin."
                    ),
                    LessonExample(
                        english = "I'm sorry for making so much noise last night.",
                        indonesian = "Maaf karena telah membuat banyak kebisingan tadi malam."
                    ),
                    LessonExample(
                        english = "I'm sorry to hear that Nicky lost her job.",
                        indonesian = "Saya turut sedih mendengar bahwa Nicky kehilangan pekerjaannya."
                    ),
                    LessonExample(
                        english = "I'm sorry to bother you, but I need some help.",
                        indonesian = "Maaf mengganggu Anda, tetapi saya butuh bantuan."
                    )
                ),
                noteId = "Catatan tambahan Unit 66 (hlm. 133): kalimat 'We weren't allowed to leave the building' dapat diparafrasa memakai preposisi + -ing menjadi 'We were prevented from leaving the building'."
            )
        ),
        keyTakeaways = listOf(
            "afraid to do = tidak berani bertindak; afraid of -ing = takut sesuatu yang buruk terjadi tanpa sengaja.",
            "interested in doing = tertarik melakukan aktivitas; interested to hear/see/know = tertarik mengetahui info.",
            "sorry for doing = minta maaf atas kejadian lalu; sorry to hear/bother = turut sedih atau minta maaf saat menyela."
        )
    )
}
