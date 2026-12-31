package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons38To39 {

    val unit38 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 38,
        title = "if I do ... and if I did ...",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 76–77 & kunci hlm. 343–344",
        summaryId = "Membedakan kalimat pengandaian situasi nyata (if + present, will + V1) dengan situasi khayalan/tidak diharapkan terjadi di masa sekarang atau masa depan (if + past, would/could/might + V1), serta aturan penting untuk tidak memakai would di dalam klausa if.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Perbandingan Situasi Nyata vs Situasi Khayalan",
                explanationId = "Gunakan 'if + present, will + infinitive' ketika ada kemungkinan nyata hal tersebut akan terjadi. Gunakan 'if + past, would + infinitive' ketika kamu hanya membayangkan sesuatu yang tidak akan terjadi atau tidak diharapkan terjadi.",
                formulas = listOf(
                    "Situasi nyata (mungkin terjadi)  →  if + present simple, S + will ('ll) + V1",
                    "Situasi khayalan / imajinasi  →  if + past simple, S + would ('d) + V1"
                ),
                examples = listOf(
                    LessonExample(
                        english = "If we take the bus, it will be cheaper.",
                        indonesian = "Jika kita naik bus, ongkosnya akan lebih murah. (pilihan nyata yang mungkin diambil)"
                    ),
                    LessonExample(
                        english = "If we took the bus, it would be cheaper.",
                        indonesian = "Seandainya kita naik bus, ongkosnya akan lebih murah. (sekadar membayangkan; kenyataannya belum tentu naik bus)"
                    ),
                    LessonExample(
                        english = "If I won the lottery, I'd buy a big house.",
                        indonesian = "Seandainya saya menang lotre, saya akan membeli rumah besar."
                    ),
                    LessonExample(
                        english = "If I see Sarah, I'll tell her to call you.",
                        indonesian = "Jika saya bertemu Sarah, saya akan menyuruhnya meneleponmu. (kemungkinan nyata)"
                    ),
                    LessonExample(
                        english = "If we took the 10.30 train, we'd arrive too early.",
                        indonesian = "Seandainya kita naik kereta pukul 10.30, kita akan tiba terlalu awal."
                    )
                ),
                noteId = "Perhatikan perbedaannya: 'If we take ... will be' berbicara tentang kemungkinan nyata; 'If we took ... would be' hanya membayangkan skenario hipotetis."
            ),
            LessonSection(
                code = "B",
                heading = "if + past Bermakna Masa Sekarang / Masa Depan (BUKAN Lampau)",
                explanationId = "Meskipun kata kerja di dalam klausa if berbentuk lampau (past simple), maknanya dalam struktur ini adalah masa sekarang atau masa depan, BUKAN kejadian masa lalu.",
                formulas = listOf(
                    "Pertanyaan hipotetis  →  What would you do if + S + past simple ... ?",
                    "Perbandingan nyata vs khayalan  →  If you find it, can you ... ?  vs  If you found ..., what would you do?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "What would you do if you won a lot of money?",
                        indonesian = "Apa yang akan kamu lakukan seandainya kamu memenangkan banyak uang?"
                    ),
                    LessonExample(
                        english = "If there was an election tomorrow, who would you vote for?",
                        indonesian = "Seandainya besok ada pemilihan umum, siapa yang akan kamu pilih?"
                    ),
                    LessonExample(
                        english = "I'd be surprised if they didn't come to the party.",
                        indonesian = "Saya akan terkejut jika mereka tidak datang ke pesta itu."
                    ),
                    LessonExample(
                        english = "I think I left my watch at your house. If you find it, can you call me?",
                        indonesian = "Saya rasa saya meninggalkan jam tangan saya di rumahmu. Jika kamu menemukannya, bisakah kamu menelepon saya? (nyata/mungkin terjadi)"
                    ),
                    LessonExample(
                        english = "If you found a wallet in the street, what would you do with it?",
                        indonesian = "Seandainya kamu menemukan dompet di jalan, apa yang akan kamu lakukan dengannya? (imajinasi)"
                    ),
                    LessonExample(
                        english = "What would you do if there was a fire in the building?",
                        indonesian = "Apa yang akan kamu lakukan seandainya terjadi kebakaran di gedung ini?"
                    ),
                    LessonExample(
                        english = "Be careful with that vase. If you dropped it, it would break into small pieces.",
                        indonesian = "Hati-hati dengan vas itu. Jika kamu menjatuhkannya, vas itu akan pecah berkeping-keping."
                    )
                ),
                noteId = "Walau memakai bentuk 'won', 'was', 'didn't come', 'found', atau 'dropped', semua kalimat ini membicarakan masa kini atau masa depan."
            ),
            LessonSection(
                code = "C",
                heading = "Jangan Pakai would di Klausa if & Penggunaan could / might",
                explanationId = "Jangan pernah menaruh 'would' di dalam klausa if. Di klausa utama, selain 'would', kamu juga bisa menggunakan 'could' (= would be able to) atau 'might' (= would perhaps).",
                formulas = listOf(
                    "✗ SALAH: if somebody would point  →  ✓ BENAR: if somebody pointed",
                    "Alternatif klausa utama  →  if + past simple, S + could / might + V1"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'd be very scared if somebody pointed a gun at me.",
                        indonesian = "Saya akan sangat takut jika seseorang menodongkan senjata ke arah saya. (bukan: if somebody would point)"
                    ),
                    LessonExample(
                        english = "If I won a lot of money, I might buy a house.",
                        indonesian = "Seandainya saya memenangkan banyak uang, saya mungkin akan membeli rumah."
                    ),
                    LessonExample(
                        english = "If it stopped raining, we could go out.",
                        indonesian = "Seandainya hujan berhenti, kita bisa pergi keluar."
                    ),
                    LessonExample(
                        english = "If I bought a car, I'd have to borrow the money.",
                        indonesian = "Seandainya saya membeli mobil, saya harus meminjam uang."
                    )
                ),
                noteId = "Klausa if juga bisa diletakkan di belakang kalimat tanpa koma: 'I'd be very scared if somebody pointed a gun at me.'"
            )
        ),
        keyTakeaways = listOf(
            "if + present, will + V1 = kemungkinan nyata (If we take the bus, it will be cheaper).",
            "if + past, would + V1 = situasi khayalan/hipotetis sekarang atau masa depan (BUKAN masa lampau).",
            "Jangan pernah gunakan 'would' di dalam klausa if (pakai past simple: if somebody pointed, bukan if somebody would point).",
            "Di klausa utama, 'could' dan 'might' juga dapat menggantikan 'would'."
        )
    )

    val unit39 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 39,
        title = "if I knew ... / I wish I knew ...",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 78–79 & kunci hlm. 344",
        summaryId = "Menggunakan 'if + past' untuk situasi yang berlawanan dengan kenyataan sekarang, serta 'wish + past' untuk menyesali keadaan sekarang yang tidak sesuai harapan, termasuk aturan pemakaian were/was, larangan would setelah if/wish di tipe ini, dan penggunaan could.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "if + past untuk Situasi Berlawanan dengan Kenyataan Sekarang",
                explanationId = "Gunakan 'if + past simple' ketika kita membayangkan suatu situasi di masa sekarang yang BERBEDA atau berlawanan dengan kenyataan sebenarnya saat ini.",
                formulas = listOf(
                    "Kenyataan sekarang: tidak tahu / tidak punya  →  if + past simple, S + would ('d) + V1"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'd phone him if I knew his number.",
                        indonesian = "Saya akan meneleponnya seandainya saya tahu nomornya. (kenyataannya saya tidak tahu nomornya)"
                    ),
                    LessonExample(
                        english = "There are many things I'd like to do if I had more time.",
                        indonesian = "Ada banyak hal yang ingin saya lakukan seandainya saya punya lebih banyak waktu."
                    ),
                    LessonExample(
                        english = "If you were in my position, what would you do?",
                        indonesian = "Seandainya kamu berada di posisi saya, apa yang akan kamu lakukan?"
                    ),
                    LessonExample(
                        english = "This soup isn't very nice. It would taste better if it wasn't so salty.",
                        indonesian = "Sup ini kurang enak. Rasanya akan lebih enak seandainya tidak terlalu asin."
                    ),
                    LessonExample(
                        english = "If you didn't live so far away, we'd see you more often.",
                        indonesian = "Seandainya kamu tidak tinggal begitu jauh, kami akan lebih sering bertemu denganmu."
                    )
                ),
                noteId = "Walau menggunakan bentuk lampau ('knew', 'had', 'were', 'wasn't', 'didn't live'), artinya tetap merujuk ke keadaan SEKARANG."
            ),
            LessonSection(
                code = "B",
                heading = "wish + past untuk Menyesali Keadaan Sekarang",
                explanationId = "Gunakan 'I wish + past simple' (misalnya I wish I knew, I wish you were, I wish I didn't have to) untuk menyatakan bahwa kita menyesali keadaan saat ini atau berharap keadaan sekarang berbeda.",
                formulas = listOf(
                    "I wish + S + past simple  (maknanya: kenyataan sekarang tidak seperti itu)",
                    "Bentuk negatif  →  I wish + S + didn't + V1  /  weren't (wasn't)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I wish I knew Paul's phone number.",
                        indonesian = "Andai saja saya tahu nomor telepon Paul. (kenyataannya tidak tahu)"
                    ),
                    LessonExample(
                        english = "Do you ever wish you could fly?",
                        indonesian = "Apakah kamu pernah berharap bisa terbang?"
                    ),
                    LessonExample(
                        english = "It's very crowded here. I wish there weren't so many people.",
                        indonesian = "Di sini sangat ramai. Andai saja tidak ada begitu banyak orang."
                    ),
                    LessonExample(
                        english = "I wish I didn't have to work tomorrow.",
                        indonesian = "Andai saja saya tidak harus bekerja besok."
                    ),
                    LessonExample(
                        english = "I wish I had more free time.",
                        indonesian = "Andai saja saya punya lebih banyak waktu luang."
                    ),
                    LessonExample(
                        english = "I wish I didn't live in a big city.",
                        indonesian = "Andai saja saya tidak tinggal di kota besar."
                    )
                ),
                noteId = "Struktur 'I wish I knew' sejajar dengan 'If I knew': keduanya memakai bentuk past untuk membicarakan kenyataan sekarang."
            ),
            LessonSection(
                code = "C",
                heading = "Pemakaian were atau was setelah if dan wish",
                explanationId = "Setelah 'if' dan 'wish', untuk subjek I / he / she / it / there, kamu boleh menggunakan 'were' maupun 'was'. Keduanya benar; 'were' sering dipakai pada gaya lebih formal atau ungkapan 'If I were you'.",
                formulas = listOf(
                    "If I were you / If I was you, I would (n't) + V1",
                    "I wish + I / he / she / it + were / was ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "If I were you, I wouldn't buy that coat. (= If I was you)",
                        indonesian = "Seandainya saya menjadi kamu, saya tidak akan membeli mantel itu."
                    ),
                    LessonExample(
                        english = "I wish Anna were here. (= I wish Anna was here)",
                        indonesian = "Andai saja Anna ada di sini."
                    ),
                    LessonExample(
                        english = "If I were you, I wouldn't wait. I'd go now.",
                        indonesian = "Seandainya saya menjadi kamu, saya tidak akan menunggu. Saya akan pergi sekarang."
                    )
                ),
                noteId = "Dalam ujian grammar formal, 'If I were you' dan 'I wish she were here' sangat lazim dan selalu aman digunakan."
            ),
            LessonSection(
                code = "D–E",
                heading = "Jangan Pakai would setelah if / wish & Makna could",
                explanationId = "Jangan gunakan 'would' di dalam klausa 'if' atau tepat setelah 'wish' ketika menyesali keadaan sekarang. Selain itu, ingat bahwa 'could' dalam kalimat pengandaian/wish berarti 'would be able to'.",
                formulas = listOf(
                    "✗ SALAH: I wish I would have  →  ✓ BENAR: I wish I had",
                    "✗ SALAH: If I would be rich  →  ✓ BENAR: If I were rich",
                    "could = would be able to  →  I wish I could help you"
                ),
                examples = listOf(
                    LessonExample(
                        english = "If I were rich, I would travel a lot.",
                        indonesian = "Seandainya saya kaya, saya akan banyak bepergian."
                    ),
                    LessonExample(
                        english = "I wish I had something to read. (NOT I wish I would have)",
                        indonesian = "Andai saja saya punya sesuatu untuk dibaca."
                    ),
                    LessonExample(
                        english = "I wish I could help you.",
                        indonesian = "Andai saja saya bisa membantumu. (= I'm sorry I can't help you)"
                    ),
                    LessonExample(
                        english = "I'd help you if I could, but I'm afraid I can't.",
                        indonesian = "Saya akan membantumu seandainya saya bisa, tetapi maaf saya tidak bisa."
                    )
                ),
                noteId = "Ingat pola emas Unit 39: gunakan past simple ('knew', 'had', 'were') atau 'could' setelah 'if' dan 'wish' untuk keadaan sekarang."
            )
        ),
        keyTakeaways = listOf(
            "if + past simple (if I knew / if I had) menggambarkan situasi sekarang yang berlawanan dengan kenyataan.",
            "I wish + past simple (I wish I knew / I wish I didn't have to) menyatakan penyesalan atas keadaan sekarang.",
            "Setelah if dan wish, baik 'were' maupun 'was' sama-sama benar (If I were/was you, I wish Anna were/was here).",
            "Jangan pakai 'would' setelah if atau wish untuk keadaan sekarang (pakai 'I wish I had', bukan 'I wish I would have'); 'could' berarti 'would be able to'."
        )
    )
}
