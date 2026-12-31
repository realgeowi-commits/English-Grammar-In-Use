package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons111To115 {

    val unit111 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 111,
        title = "still / any more / yet / already",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 222–223 & kunci hlm. 360",
        summaryId = "Memahami perbedaan dan penempatan kata keterangan waktu still (= masih), not ... any more / no longer (= tidak lagi), yet (= belum / sudah dalam pertanyaan), dan already (= sudah, lebih cepat dari perkiraan).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "still (= masih berlanjut, belum berhenti)",
                explanationId = "Gunakan 'still' untuk menyatakan suatu situasi atau tindakan masih berlangsung dan belum berhenti. Posisinya di tengah kalimat bersama kata kerja (mengikuti aturan Unit 110: sebelum kata kerja 1 kata, setelah am/is/are/was/were, dan setelah auxiliary pertama). 'still' juga dapat bermakna 'meskipun demikian'.",
                formulas = listOf(
                    "Subject + am/is/are/was/were + still + ...",
                    "Subject + still + Verb (1 kata)   |   Aux 1 + still + Verb 2",
                    "Kalimat tanya:  Do you still + Verb ... ?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It's ten o'clock and Joe is still in bed.",
                        indonesian = "Sudah jam sepuluh dan Joe masih di tempat tidur."
                    ),
                    LessonExample(
                        english = "When I went to bed, Chris was still working.",
                        indonesian = "Ketika saya pergi tidur, Chris masih bekerja."
                    ),
                    LessonExample(
                        english = "Do you still want to go away?",
                        indonesian = "Apakah kamu masih ingin pergi berlibur?"
                    ),
                    LessonExample(
                        english = "He has everything he needs, but he's still unhappy.",
                        indonesian = "Dia punya semua yang dia butuhkan, tetapi dia tetap / masih tidak bahagia."
                    ),
                    LessonExample(
                        english = "He still travels a lot.",
                        indonesian = "Dia masih sering bepergian."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "not ... any more / not ... any longer & no longer (= tidak lagi)",
                explanationId = "Untuk menyatakan suatu situasi sudah berubah dan tidak lagi berlaku, gunakan 'not ... any more' atau 'not ... any longer' di AKHIR kalimat. Kita juga dapat menggunakan 'no longer' di TENGAH kalimat bersama kata kerja positif. Jangan pernah menggunakan 'no more' di tengah kalimat.",
                formulas = listOf(
                    "Akhir kalimat  →  not ... any more / not ... any longer",
                    "Tengah kalimat →  ✓  no longer + Verb    ✗  no more + Verb",
                    "Perbandingan   →  still (masih)  ↔  not ... any more / no longer (tidak lagi)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Lucy doesn't work here any more. / Lucy doesn't work here any longer.",
                        indonesian = "Lucy tidak bekerja di sini lagi."
                    ),
                    LessonExample(
                        english = "Lucy no longer works here.",
                        indonesian = "Lucy tidak lagi bekerja di sini."
                    ),
                    LessonExample(
                        english = "Sally still works here, but Lucy doesn't work here any more.",
                        indonesian = "Sally masih bekerja di sini, tetapi Lucy tidak bekerja di sini lagi."
                    ),
                    LessonExample(
                        english = "He doesn't work in a shop any more.",
                        indonesian = "Dia tidak bekerja di toko lagi."
                    ),
                    LessonExample(
                        english = "He no longer writes poems.",
                        indonesian = "Dia tidak lagi menulis puisi."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "yet (= sampai sekarang) & Perbandingan still ... not vs not ... yet",
                explanationId = "Gunakan 'yet' terutama pada kalimat negatif dan kalimat tanya untuk membicarakan sesuatu yang kita harapkan akan terjadi sampai saat ini. 'yet' biasanya diletakkan di AKHIR kalimat. Pola 'still ... not' menunjukkan rasa tidak sabar, terkejut, atau heran yang lebih kuat daripada 'not ... yet'.",
                formulas = listOf(
                    "Negatif / Tanya  →  ... not ... yet.  /  Have/Has ... yet?  (di akhir kalimat)",
                    "Lebih kuat       →  still + negative (still hasn't / still isn't)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It's 10 o'clock and Joe isn't here yet.",
                        indonesian = "Sudah jam 10 dan Joe belum ada di sini."
                    ),
                    LessonExample(
                        english = "Have you decided what to do yet?",
                        indonesian = "Apakah kamu sudah memutuskan apa yang akan dilakukan?"
                    ),
                    LessonExample(
                        english = "Has it stopped raining yet?",
                        indonesian = "Apakah hujannya sudah berhenti?"
                    ),
                    LessonExample(
                        english = "It's still raining. = It hasn't stopped raining yet.",
                        indonesian = "Masih hujan. = Hujannya belum berhenti."
                    ),
                    LessonExample(
                        english = "I sent him an invitation weeks ago and he still hasn't replied.",
                        indonesian = "Saya mengirim undangan kepadanya berminggu-minggu lalu dan dia masih juga belum membalas."
                    ),
                    LessonExample(
                        english = "I'm hungry. Is dinner ready yet?",
                        indonesian = "Saya lapar. Apakah makan malam sudah siap?"
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "already (= sudah, lebih cepat dari perkiraan)",
                explanationId = "Gunakan 'already' untuk menyatakan sesuatu terjadi lebih cepat dari yang diperkirakan atau sudah selesai sebelum sekarang. 'already' dapat diletakkan di TENGAH kalimat bersama kata kerja atau di AKHIR kalimat.",
                formulas = listOf(
                    "Tengah kalimat  →  Subject + Aux + already + V3  (She has already left.)",
                    "Akhir kalimat   →  Subject + Aux + V3 + already. (She's left already.)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "'What time is Sue leaving?' 'She has already left.' / 'She's left already.'",
                        indonesian = "'Jam berapa Sue berangkat?' 'Dia sudah berangkat.'"
                    ),
                    LessonExample(
                        english = "Shall I tell Joe or does he already know?",
                        indonesian = "Perlukah saya memberi tahu Joe atau dia sudah tahu?"
                    ),
                    LessonExample(
                        english = "I was hungry earlier, but I don't feel hungry any more.",
                        indonesian = "Tadi saya lapar, tetapi sekarang saya sudah tidak lapar lagi."
                    ),
                    LessonExample(
                        english = "There's no need to introduce me to Joe. We've already met.",
                        indonesian = "Tidak perlu memperkenalkan saya kepada Joe. Kami sudah pernah bertemu."
                    )
                ),
                noteId = "Ingat: jangan katakan 'Lucy no more works here' — gunakan 'no longer' di tengah kalimat atau 'not ... any more' di akhir kalimat."
            )
        ),
        keyTakeaways = listOf(
            "'still' = masih berlanjut (tengah kalimat); 'not ... any more/longer' (akhir) dan 'no longer' (tengah) = tidak lagi.",
            "'yet' dipakai di akhir kalimat negatif/tanya; 'still ... not' menekankan rasa heran atau tidak sabar.",
            "'already' = sudah (lebih cepat dari perkiraan), bisa di tengah atau akhir kalimat."
        )
    )

    val unit112 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 112,
        title = "even",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 224–225 & kunci hlm. 360",
        summaryId = "Menguasai penggunaan 'even' (= bahkan) untuk hal yang tidak biasa atau mengejutkan, posisi di tengah kalimat dan bentuk negatif (not even), even + comparative, serta penggunaan even though / even when / even if.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Makna Dasar 'even' (= bahkan)",
                explanationId = "Kita menggunakan 'even' untuk menyatakan bahwa sesuatu itu tidak biasa, ekstrem, atau mengejutkan. 'even' diletakkan tepat sebelum kata atau frasa yang ingin ditekankan.",
                formulas = listOf(
                    "even + noun / pronoun / prepositional phrase",
                    "Menekankan hal yang tidak disangka:  even the bathroom / even I / even in hot weather"
                ),
                examples = listOf(
                    LessonExample(
                        english = "She has a television in every room of the house, even the bathroom.",
                        indonesian = "Dia punya televisi di setiap ruangan rumah, bahkan kamar mandi."
                    ),
                    LessonExample(
                        english = "Even I take better pictures than these.",
                        indonesian = "Bahkan saya saja mengambil foto yang lebih bagus daripada ini."
                    ),
                    LessonExample(
                        english = "He always wears a coat, even in hot weather.",
                        indonesian = "Dia selalu memakai mantel, bahkan saat cuaca panas."
                    ),
                    LessonExample(
                        english = "Everybody liked the hotel, even Kate.",
                        indonesian = "Semua orang menyukai hotel itu, bahkan Kate."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Posisi 'even' di Tengah Kalimat & Bentuk Negatif",
                explanationId = "'even' juga sangat sering diletakkan di tengah kalimat bersama kata kerja (mengikuti aturan Unit 110). Dalam bentuk negatif, kita memakai 'not even', 'can't even', 'didn't even', 'never even' (= bahkan ... pun tidak).",
                formulas = listOf(
                    "Tengah kalimat  →  Aux + even + V3   (has even been ...)",
                    "Negatif         →  not even / can't even / didn't even + Verb"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Laura has even been to the Antarctic.",
                        indonesian = "Laura bahkan pernah pergi ke Antartika."
                    ),
                    LessonExample(
                        english = "I can't even boil an egg.",
                        indonesian = "Saya bahkan tidak bisa merebus sebutir telur pun."
                    ),
                    LessonExample(
                        english = "They didn't even say hello.",
                        indonesian = "Mereka bahkan tidak menyapa."
                    ),
                    LessonExample(
                        english = "I can't even remember her name.",
                        indonesian = "Saya bahkan tidak bisa mengingat namanya."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "even + Comparative (= bahkan lebih ...)",
                explanationId = "Gunakan 'even' sebelum bentuk perbandingan (comparative) seperti 'even earlier', 'even hotter', 'even more surprised' untuk menekankan tingkat perbandingan yang lebih jauh lagi.",
                formulas = listOf(
                    "even + -er / more + adjective / adverb",
                    "Contoh:  even earlier  |  even hotter  |  even more surprised"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I got up very early, but Jack got up even earlier.",
                        indonesian = "Saya bangun sangat pagi, tetapi Jack bangun bahkan lebih pagi."
                    ),
                    LessonExample(
                        english = "We were even more surprised.",
                        indonesian = "Kami bahkan lebih terkejut lagi."
                    ),
                    LessonExample(
                        english = "It was very hot yesterday, but today it's even hotter.",
                        indonesian = "Kemarin sangat panas, tetapi hari ini bahkan lebih panas."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "even though / even when / even if (+ subject + verb)",
                explanationId = "JANGAN pernah menggunakan 'even' sendirian tepat sebelum subject + verb. Selalu pasangkan dengan 'though', 'when', atau 'if'. Perhatikan bedanya: 'even if' berarti kondisi apa pun tidak akan mengubah rencana/hasil, sedangkan 'if' berarti hasil bergantung pada syarat tersebut.",
                formulas = listOf(
                    "✓  even though / even when / even if + Subject + Verb",
                    "✗  even + Subject + Verb   (✗ Even she can't drive ...)",
                    "even if (= meskipun / walaupun andaikan)  vs  if (= jika / kalau)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Even though Tina can't drive, she has a car.",
                        indonesian = "Meskipun Tina tidak bisa menyetir, dia punya mobil."
                    ),
                    LessonExample(
                        english = "We're going to the beach tomorrow even if the weather is bad.",
                        indonesian = "Kami akan pergi ke pantai besok walaupun cuacanya buruk."
                    ),
                    LessonExample(
                        english = "We won't go if the weather is bad.",
                        indonesian = "Kami tidak akan pergi jika cuacanya buruk."
                    ),
                    LessonExample(
                        english = "The bus leaves in two minutes. We won't catch it now even if we run.",
                        indonesian = "Busnya berangkat dua menit lagi. Kita tidak akan terkejar sekarang walaupun kita berlari."
                    ),
                    LessonExample(
                        english = "Mark's Spanish isn't very good, even though he lived in Spain for three years.",
                        indonesian = "Bahasa Spanyol Mark tidak terlalu bagus, meskipun dia tinggal di Spanyol selama tiga tahun."
                    )
                ),
                noteId = "Ingat kesalahan paling umum: ✗ 'Even she was tired, she worked.' → ✓ 'Even though she was tired, she worked.'"
            )
        ),
        keyTakeaways = listOf(
            "'even' menekankan sesuatu yang mengejutkan/tidak biasa (even the bathroom, didn't even say hello).",
            "Gunakan 'even + comparative' untuk penekanan lebih tinggi (even earlier, even hotter, even more surprised).",
            "Sebelum subject + verb, wajib memakai 'even though / even when / even if' (bukan 'even' sendirian)."
        )
    )

    val unit113 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 113,
        title = "although / though / even though / in spite of / despite",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 226–227 & kunci hlm. 360",
        summaryId = "Membedakan kata hubung pertentangan yang diikuti klausa (although / though / even though + subject + verb) dan preposisi yang diikuti kata benda atau -ing (in spite of / despite + noun / pronoun / -ing), termasuk pola 'the fact that' dan posisi 'though' di akhir kalimat.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "although + Subject + Verb",
                explanationId = "Gunakan 'although' (= meskipun / walaupun) untuk menghubungkan dua hal yang berlawanan. Setelah 'although', kita selalu menggunakan klausa lengkap (subject + verb).",
                formulas = listOf(
                    "Although + Subject + Verb,  Subject + Verb",
                    "Subject + Verb  although + Subject + Verb"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Although it rained a lot, they had a good time.",
                        indonesian = "Meskipun hujan turun sangat deras, mereka bersenang-senang."
                    ),
                    LessonExample(
                        english = "Although she has a very important job, she isn't well-paid.",
                        indonesian = "Meskipun dia memiliki pekerjaan yang sangat penting, gajinya tidak besar."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "in spite of / despite + Noun / Pronoun / -ing",
                explanationId = "Setelah 'in spite of' atau 'despite' (= meskipun / walaupun), gunakan kata benda (noun), kata ganti (this/that/what), atau bentuk -ing. Keduanya memiliki arti yang sama, tetapi 'despite' TIDAK memakai 'of' (JANGAN tulis 'despite of').",
                formulas = listOf(
                    "in spite of + noun / pronoun / -ing",
                    "✓  despite + noun / pronoun / -ing    ✗  despite of ...",
                    "in spite of the fact (that) / despite the fact (that) + Subject + Verb"
                ),
                examples = listOf(
                    LessonExample(
                        english = "In spite of the rain / Despite the rain, they had a good time.",
                        indonesian = "Meskipun hujan, mereka bersenang-senang."
                    ),
                    LessonExample(
                        english = "I didn't apply for the job in spite of having the necessary qualifications.",
                        indonesian = "Saya tidak melamar pekerjaan itu meskipun memiliki kualifikasi yang diperlukan."
                    ),
                    LessonExample(
                        english = "She wasn't well, but despite this she continued working.",
                        indonesian = "Dia tidak enak badan, tetapi meskipun demikian dia terus bekerja."
                    ),
                    LessonExample(
                        english = "In spite of / Despite all our careful plans, a lot of things went wrong.",
                        indonesian = "Meskipun semua rencana kami sudah matang, banyak hal berjalan salah."
                    ),
                    LessonExample(
                        english = "I couldn't sleep despite being very tired.",
                        indonesian = "Saya tidak bisa tidur meskipun sangat lelah."
                    ),
                    LessonExample(
                        english = "In spite of playing quite well, we lost the game.",
                        indonesian = "Meskipun bermain cukup bagus, kami kalah dalam pertandingan."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Perbandingan dengan because / because of",
                explanationId = "Perhatikan perbedaan struktur dan makna antara kelompok pertentangan (although / in spite of) dan kelompok sebab-akibat (because / because of): 'because' diikuti subject + verb, sedangkan 'because of' diikuti noun / pronoun.",
                formulas = listOf(
                    "Pertentangan  →  in spite of / despite the rain   (tetap pergi keluar)",
                    "Sebab-akibat  →  because of the rain              (tidak pergi keluar)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We went out in spite of the rain.",
                        indonesian = "Kami keluar meskipun hujan."
                    ),
                    LessonExample(
                        english = "We didn't go out because of the rain.",
                        indonesian = "Kami tidak keluar karena hujan."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "though dan even though",
                explanationId = "'though' berarti sama dengan 'although'. Dalam bahasa Inggris lisan, 'though' sangat sering diletakkan di AKHIR kalimat (seperti 'tapi / sih'). Sementara 'even though' adalah bentuk 'although' yang lebih kuat untuk menekankan kontras yang besar.",
                formulas = listOf(
                    "though = although  (formal / netral)",
                    "Percakapan akhir kalimat:  Sentence 1. Sentence 2, though.  (✗ ... although.)",
                    "even though  =  bentuk 'although' yang lebih kuat"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The house isn't so nice. I like the garden though.",
                        indonesian = "Rumahnya tidak terlalu bagus. Tapi saya suka kebunnya."
                    ),
                    LessonExample(
                        english = "They came to the party even though they hadn't been invited.",
                        indonesian = "Mereka datang ke pesta meskipun mereka belum diundang."
                    ),
                    LessonExample(
                        english = "I don't like her husband though.",
                        indonesian = "Tapi saya tidak menyukai suaminya."
                    )
                ),
                noteId = "Hati-hati: jangan menulis 'despite of the rain' dan jangan menggunakan 'although' di akhir kalimat — di akhir kalimat gunakan 'though'."
            )
        ),
        keyTakeaways = listOf(
            "Gunakan 'although / though / even though' sebelum subject + verb.",
            "Gunakan 'in spite of / despite' (tanpa 'of' setelah despite) sebelum noun, pronoun, -ing, atau 'the fact (that) + S + V'.",
            "'though' sering diletakkan di akhir kalimat dalam percakapan; 'even though' lebih kuat daripada 'although'."
        )
    )

    val unit114 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 114,
        title = "in case",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 228–229 & kunci hlm. 360–361",
        summaryId = "Memahami penggunaan 'in case' (= untuk berjaga-jaga kalau-kalau), aturan tense (present simple untuk masa depan, bukan will), perbedaan penting antara in case dan if, bentuk lampau in case + past, serta frasa in case of + noun.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "in case (= untuk berjaga-jaga) + Present Simple",
                explanationId = "Kita menggunakan 'in case' ketika melakukan sesuatu sekarang sebagai persiapan kalau-kalau suatu hal terjadi nanti. Setelah 'in case' untuk membicarakan masa depan, gunakan PRESENT SIMPLE — JANGAN gunakan 'will'. Frasa 'just in case' sering diletakkan di akhir kalimat.",
                formulas = listOf(
                    "Action + in case + Subject + Present Simple  (untuk masa depan)",
                    "✗  in case I will forget    ✓  in case I forget",
                    "Ungkapan singkat:  ... just in case."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Your car should have a spare wheel in case you have a puncture.",
                        indonesian = "Mobilmu sebaiknya punya ban serep kalau-kalau bannya bocor."
                    ),
                    LessonExample(
                        english = "I'd better write down my password in case I forget it.",
                        indonesian = "Sebaiknya saya mencatat kata sandi saya kalau-kalau saya lupa."
                    ),
                    LessonExample(
                        english = "I'll take an umbrella just in case.",
                        indonesian = "Saya akan membawa payung untuk berjaga-jaga."
                    ),
                    LessonExample(
                        english = "Take a map in case you get lost.",
                        indonesian = "Bawalah peta kalau-kalau kamu tersesat."
                    ),
                    LessonExample(
                        english = "Keep the receipt in case they don't fit you.",
                        indonesian = "Simpan struknya kalau-kalau ukurannya tidak pas."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Perbedaan Penting: in case vs if",
                explanationId = "'in case' dan 'if' SANGAT berbeda maknanya. 'in case' berarti kamu melakukan persiapan SEKARANG entah hal itu terjadi atau tidak. 'if' berarti kamu baru akan melakukan sesuatu SETELAH syaratnya benar-benar terjadi.",
                formulas = listOf(
                    "in case  →  lakukan SEKARANG untuk berjaga-jaga (sebelum kejadian)",
                    "if       →  baru lakukan NANTI hanya jika kejadiannya benar-benar terjadi"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We'll buy some more food in case Tom comes.",
                        indonesian = "Kami akan membeli makanan tambahan untuk berjaga-jaga kalau-kalau Tom datang. (Beli sekarang entah Tom datang atau tidak.)"
                    ),
                    LessonExample(
                        english = "We'll buy some more food if Tom comes.",
                        indonesian = "Kami akan membeli makanan tambahan jika Tom datang. (Baru beli kalau Tom benar-benar datang.)"
                    ),
                    LessonExample(
                        english = "Write your name and phone number on your bag in case you lose it.",
                        indonesian = "Tulis nama dan nomor teleponmu di tas kalau-kalau tasmu hilang."
                    ),
                    LessonExample(
                        english = "Go to the lost property office if you lose your bag.",
                        indonesian = "Pergilah ke kantor barang hilang jika tasmu hilang."
                    ),
                    LessonExample(
                        english = "You should tell the police if you have any information about the crime.",
                        indonesian = "Kamu sebaiknya memberi tahu polisi jika kamu punya informasi tentang kejahatan itu."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "in case + Past (untuk masa lampau)",
                explanationId = "Kita juga dapat menggunakan 'in case' dengan bentuk lampau (past simple) untuk menjelaskan alasan mengapa seseorang melakukan suatu persiapan pada masa lalu.",
                formulas = listOf(
                    "Past action + in case + Subject + Past Simple"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I gave him my phone number in case he needed to contact me.",
                        indonesian = "Saya memberinya nomor telepon saya kalau-kalau dia perlu menghubungi saya."
                    ),
                    LessonExample(
                        english = "I took an umbrella in case it rained.",
                        indonesian = "Saya membawa payung kalau-kalau turun hujan."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "in case of + Noun (pada papan peringatan / instruksi)",
                explanationId = "Frasa 'in case of + noun' berarti 'jika terjadi ...' (mirip 'if there is ...') dan terutama digunakan pada papan peringatan, tanda keselamatan, atau pengumuman resmi.",
                formulas = listOf(
                    "in case of + noun   (= if there is + noun)",
                    "Contoh:  in case of fire  |  in case of emergency"
                ),
                examples = listOf(
                    LessonExample(
                        english = "In case of fire, please leave the building.",
                        indonesian = "Jika terjadi kebakaran, harap tinggalkan gedung."
                    ),
                    LessonExample(
                        english = "In case of emergency, call this number.",
                        indonesian = "Dalam keadaan darurat, hubungi nomor ini."
                    )
                ),
                noteId = "Jangan pernah memakai 'in case + will'. Dan bedakan 'in case' (persiapan sebelumnya) dengan 'if' (syarat yang memicu tindakan)."
            )
        ),
        keyTakeaways = listOf(
            "'in case' = berjaga-jaga kalau-kalau; gunakan present simple (BUKAN will) untuk masa depan.",
            "Bedakan: 'in case' (persiapan sebelum terjadi) vs 'if' (tindakan setelah syarat terjadi).",
            "Gunakan 'in case + past' untuk cerita lampau, dan 'in case of + noun' pada tanda peringatan."
        )
    )

    val unit115 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 115,
        title = "unless / as long as / provided",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 230–231 & kunci hlm. 361",
        summaryId = "Mempelajari kata hubung syarat: unless (= kecuali jika / if ... not), as long as / so long as, serta provided (that) / providing (that) (= asalkan / dengan syarat), beserta aturan penggunaan present tense untuk masa depan.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "unless (= kecuali jika / except if)",
                explanationId = "'unless' memiliki arti 'except if' (kecuali jika). Dalam banyak kalimat, 'unless' dapat diganti dengan 'if ... not' dengan makna yang sama. Karena 'unless' sudah bermakna negatif, jangan menambahkan 'not' lagi setelahnya jika artinya sudah negatif.",
                formulas = listOf(
                    "unless + Subject + Verb   ≈   if + Subject + negative Verb",
                    "Unless we leave now, we'll be late.  =  If we don't leave now, we'll be late."
                ),
                examples = listOf(
                    LessonExample(
                        english = "You can't go in unless you are a member.",
                        indonesian = "Kamu tidak bisa masuk kecuali jika kamu adalah anggota."
                    ),
                    LessonExample(
                        english = "I'll see you tomorrow unless I have to work late.",
                        indonesian = "Sampai jumpa besok kecuali jika saya harus lembur."
                    ),
                    LessonExample(
                        english = "Unless we leave now, we'll be late.",
                        indonesian = "Kecuali jika kita berangkat sekarang, kita akan terlambat."
                    ),
                    LessonExample(
                        english = "You won't pass the exam unless you try a bit harder.",
                        indonesian = "Kamu tidak akan lulus ujian kecuali jika kamu berusaha sedikit lebih keras."
                    ),
                    LessonExample(
                        english = "The dog won't chase you unless you move suddenly.",
                        indonesian = "Anjing itu tidak akan mengejarmu kecuali jika kamu bergerak tiba-tiba."
                    ),
                    LessonExample(
                        english = "Children are not allowed to use the swimming pool unless they are with an adult.",
                        indonesian = "Anak-anak tidak diizinkan menggunakan kolam renang kecuali jika mereka bersama orang dewasa."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "as long as / so long as dan provided (that) / providing (that)",
                explanationId = "Keempat ungkapan ini berarti 'asalkan', 'selama', atau 'dengan syarat' (if / on condition that). 'that' setelah 'provided' dan 'providing' bersifat opsional (boleh dipakai, boleh tidak).",
                formulas = listOf(
                    "as long as / so long as + Subject + Verb",
                    "provided (that) / providing (that) + Subject + Verb",
                    "Makna:  dengan syarat / asalkan"
                ),
                examples = listOf(
                    LessonExample(
                        english = "You can borrow my car as long as you promise not to drive too fast.",
                        indonesian = "Kamu boleh meminjam mobilku asalkan kamu berjanji tidak mengebut."
                    ),
                    LessonExample(
                        english = "Travelling by car is convenient provided (that) you have somewhere to park.",
                        indonesian = "Bepergian dengan mobil itu nyaman asalkan kamu punya tempat untuk parkir."
                    ),
                    LessonExample(
                        english = "We're going to the beach tomorrow providing the weather is good.",
                        indonesian = "Kami akan pergi ke pantai besok asalkan cuacanya bagus."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Gunakan Bentuk Present (BUKAN will) untuk Masa Depan",
                explanationId = "Saat berbicara tentang masa depan, selalu gunakan bentuk PRESENT (present simple) setelah 'unless', 'as long as', 'so long as', 'provided', dan 'providing' — JANGAN pernah menggunakan 'will'.",
                formulas = listOf(
                    "✓  unless / as long as / provided + Present Simple",
                    "✗  unless it will stop raining    ✓  unless it stops raining",
                    "✗  providing the weather will be good  ✓  providing the weather is good"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm not going out unless it stops raining.",
                        indonesian = "Saya tidak akan keluar kecuali jika hujannya berhenti."
                    ),
                    LessonExample(
                        english = "Providing the weather is good, we're going to have a picnic tomorrow.",
                        indonesian = "Asalkan cuacanya bagus, kami akan piknik besok."
                    ),
                    LessonExample(
                        english = "We're going to the beach tomorrow unless the weather is bad.",
                        indonesian = "Kami akan pergi ke pantai besok kecuali jika cuacanya buruk."
                    )
                ),
                noteId = "Perhatikan arah maknanya: 'unless the weather is bad' ≈ 'providing / as long as the weather is good'."
            )
        ),
        keyTakeaways = listOf(
            "'unless' = kecuali jika (≈ if ... not). Jangan menambah 'not' ganda di dalam klausa 'unless'.",
            "'as long as / so long as' dan 'provided (that) / providing (that)' = asalkan / dengan syarat.",
            "Untuk masa depan, wajib pakai present simple (BUKAN will) setelah unless, as long as, dan provided/providing."
        )
    )
}
