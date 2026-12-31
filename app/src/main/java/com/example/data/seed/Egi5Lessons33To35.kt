package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons33To35 {

    val unit33 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 33,
        title = "should 1",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 66–67 & kunci hlm. 342",
        summaryId = "Menggunakan should untuk saran dan hal yang diharapkan terjadi (tidak sekuat must/have to), should have / shouldn't have (done) untuk penyesalan atau kritik atas kejadian masa lampau, serta ought to sebagai padanan makna should.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "should untuk Saran dan Pendapat (Tidak Sekuat must / have to)",
                explanationId = "Gunakan should + V1 untuk memberikan saran atau mengatakan bahwa sesuatu adalah ide yang baik atau hal yang tepat untuk dilakukan. should tidak sekuat must atau have to (bersifat saran, bukan paksaan/kewajiban mutlak).",
                formulas = listOf(
                    "(+) S + should + V1  →  You should go to bed.",
                    "(−) S + shouldn't + V1  →  Kate shouldn't be driving so fast."
                ),
                examples = listOf(
                    LessonExample(
                        english = "You look tired. You should go to bed.",
                        indonesian = "Kamu tampak lelah. Kamu sebaiknya pergi tidur."
                    ),
                    LessonExample(
                        english = "Kate shouldn't be driving so fast.",
                        indonesian = "Kate seharusnya tidak menyetir begitu cepat."
                    )
                ),
                noteId = "Gunakan bentuk continuous 'shouldn't be + V-ing' saat mengomentari kegiatan yang sedang berlangsung sekarang."
            ),
            LessonSection(
                code = "B",
                heading = "should untuk Hal yang Diharapkan Terjadi",
                explanationId = "Kita juga memakai should untuk mengatakan bahwa kita memperkirakan atau mengharapkan sesuatu akan terjadi secara wajar.",
                formulas = listOf(
                    "Harapan logis  →  S + should + V1 / be"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Where's Tina? She should be here by now.",
                        indonesian = "Di mana Tina? Dia seharusnya sudah ada di sini sekarang."
                    ),
                    LessonExample(
                        english = "Helen has been studying hard, so she should pass.",
                        indonesian = "Helen sudah belajar dengan keras, jadi dia seharusnya lulus."
                    )
                ),
                noteId = "Bandingkan: 'She should pass' berarti 'Saya harap/perkirakan dia lulus'."
            ),
            LessonSection(
                code = "C",
                heading = "should have (done) dan shouldn't have (done) — Penyesalan / Kritik Masa Lampau",
                explanationId = "Gunakan should have + V3 untuk menyatakan penyesalan atau kritik bahwa sesuatu yang seharusnya dilakukan di masa lalu TERNYATA tidak dilakukan. Sebaliknya, gunakan shouldn't have + V3 untuk sesuatu yang sudah terlanjur dilakukan padahal salah.",
                formulas = listOf(
                    "Seharusnya dilakukan tapi tidak  →  S + should have + V3",
                    "Terlanjur dilakukan padahal salah  →  S + shouldn't have + V3",
                    "Continuous lampau  →  S + shouldn't have been + V-ing"
                ),
                examples = listOf(
                    LessonExample(
                        english = "You missed a great party last night. You should have come.",
                        indonesian = "Kamu melewatkan pesta yang seru tadi malam. Kamu seharusnya datang."
                    ),
                    LessonExample(
                        english = "I'm feeling sick. I shouldn't have eaten so much.",
                        indonesian = "Saya merasa mual. Saya seharusnya tidak makan terlalu banyak."
                    ),
                    LessonExample(
                        english = "We lost the game, but we were the better team. We should have won.",
                        indonesian = "Kami kalah dalam pertandingan, tetapi kami tim yang lebih baik. Kami seharusnya menang."
                    ),
                    LessonExample(
                        english = "When we got to the restaurant, there were no free tables. We should have reserved a table.",
                        indonesian = "Ketika kami sampai di restoran, tidak ada meja kosong. Kami seharusnya memesan meja."
                    ),
                    LessonExample(
                        english = "I shouldn't have been looking at my phone.",
                        indonesian = "Saya seharusnya tidak sedang melihat ponsel saya tadi."
                    )
                ),
                noteId = "Contoh kunci hlm. 67 & 342 menegaskan beda 'should have + V3' (fakta gagal dilakukan) vs 'shouldn't have been + V-ing' (aktivitas salah saat itu)."
            ),
            LessonSection(
                code = "D",
                heading = "ought to Bermakna Sama dengan should",
                explanationId = "Anda dapat memakai ought to (+ V1) sebagai pengganti should, dan ought to have (+ V3) sebagai pengganti should have.",
                formulas = listOf(
                    "S + ought to + V1  =  S + should + V1",
                    "S + ought to have + V3  =  S + should have + V3"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Do you think I ought to apply for this job?",
                        indonesian = "Menurutmu apakah saya sebaiknya melamar pekerjaan ini?"
                    ),
                    LessonExample(
                        english = "You ought to have come.",
                        indonesian = "Kamu seharusnya datang tadi."
                    )
                ),
                noteId = "Perhatikan: selalu pakai 'to' setelah 'ought' ('ought to apply'), sedangkan 'should' tidak pernah memakai 'to'."
            )
        ),
        keyTakeaways = listOf(
            "should = sebaiknya / saran atau hal yang diharapkan terjadi (tidak sekuat must/have to).",
            "should have + V3 = seharusnya dilakukan di masa lalu tetapi tidak; shouldn't have + V3 = terlanjur dilakukan padahal salah.",
            "ought to memiliki arti sama dengan should (selalu diikuti 'to')."
        )
    )

    val unit34 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 34,
        title = "should 2",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 68–69 & kunci hlm. 343",
        summaryId = "Menggunakan should (atau bentuk dasar subjunctive tanpa should) setelah kata kerja seperti insist, demand, recommend, suggest, propose serta frasa It's important/vital/necessary/essential that...; juga setelah kata sifat perasaan, dalam klausa kondisi Should ..., dan I should / I shouldn't untuk memberi saran.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "should Setelah insist, demand, recommend, suggest, propose",
                explanationId = "Kita sering memakai should dalam klausa 'that ...' setelah kata kerja seperti insist, demand, recommend, suggest, dan propose. Ingat: JANGAN gunakan 'to' setelah suggest (benar: 'What do you suggest we do?', salah: 'suggest us to do').",
                formulas = listOf(
                    "S + insist / demand / recommend / suggest / propose + that + S + (should) + V1",
                    "✗ suggest us to do  →  ✓ suggest (that) we (should) do"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I insisted that he should apologise.",
                        indonesian = "Saya bersikeras agar dia meminta maaf."
                    ),
                    LessonExample(
                        english = "Doctors recommend that everyone should eat plenty of fruit.",
                        indonesian = "Dokter merekomendasikan agar semua orang makan banyak buah."
                    ),
                    LessonExample(
                        english = "The doctor recommended that I should eat more fruit.",
                        indonesian = "Dokter menyarankan agar saya makan lebih banyak buah."
                    ),
                    LessonExample(
                        english = "What do you suggest I do? (= What do you suggest I should do?)",
                        indonesian = "Apa yang kamu sarankan agar saya lakukan?"
                    ),
                    LessonExample(
                        english = "I suggest you read this book.",
                        indonesian = "Saya sarankan kamu membaca buku ini."
                    )
                ),
                noteId = "Di sini 'should' sering terdengar lebih khas British English; dalam gaya modern/American English, 'should' kerap dihilangkan (lihat Poin C)."
            ),
            LessonSection(
                code = "B",
                heading = "should Setelah It's important / vital / necessary / essential that ...",
                explanationId = "Setelah ungkapan kepentingan seperti It's important/vital/necessary/essential that ..., gunakan should + V1 atau bentuk dasar subjunctive.",
                formulas = listOf(
                    "It's important / vital / necessary / essential + that + S + (should) + V1"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It's essential that everyone be here on time.",
                        indonesian = "Sangat penting agar semua orang berada di sini tepat waktu."
                    ),
                    LessonExample(
                        english = "The bridge needs to be repaired. It's essential that the work should be done as soon as possible.",
                        indonesian = "Jembatan itu perlu diperbaiki. Sangat penting agar pekerjaan itu diselesaikan sesegera mungkin."
                    )
                ),
                noteId = "Perhatikan bentuk pasif 'should be done' untuk objek 'the work'."
            ),
            LessonSection(
                code = "C",
                heading = "Subjunctive: Menghilangkan should (Bentuk Dasar Kata Kerja)",
                explanationId = "Setelah kata kerja di Poin A dan kata sifat kepentingan di Poin B, kata 'should' boleh dihilangkan sehingga langsung memakai kata kerja bentuk dasar (subjunctive) — tetap 'apologise' (bukan 'apologises') dan 'be' (bukan 'is/are').",
                formulas = listOf(
                    "I insisted that he should apologise.  =  I insisted that he apologise.",
                    "It's essential that everyone should be here.  =  It's essential that everyone be here."
                ),
                examples = listOf(
                    LessonExample(
                        english = "I insisted that he apologise.",
                        indonesian = "Saya bersikeras agar dia meminta maaf."
                    ),
                    LessonExample(
                        english = "It's essential that everyone be here on time.",
                        indonesian = "Sangat penting agar semua orang berada di sini tepat waktu."
                    )
                ),
                noteId = "Ingat: bentuk dasar subjunctive tidak berubah untuk he/she/it ('he apologise', 'everyone be')."
            ),
            LessonSection(
                code = "D",
                heading = "should Setelah Kata Sifat Perasaan",
                explanationId = "Gunakan should setelah kata sifat perasaan/reaksi seperti strange, odd, funny, typical, natural, interesting, surprised, dan surprising.",
                formulas = listOf(
                    "It's strange / surprising that + S + should + V1"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It's strange that he should be late.",
                        indonesian = "Aneh sekali bahwa dia terlambat."
                    ),
                    LessonExample(
                        english = "I was surprised that he should say such a thing.",
                        indonesian = "Saya terkejut bahwa dia sampai mengatakan hal seperti itu."
                    )
                ),
                noteId = "Penggunaan 'should' di sini menekankan rasa heran atau keterkejutan pembicara."
            ),
            LessonSection(
                code = "E",
                heading = "If ... should / Should ... (Kondisi Formal / Kemungkinan Kecil)",
                explanationId = "Untuk membicarakan kemungkinan kecil di masa depan dalam kalimat pengandaian, Anda bisa memakai 'If ... should' atau meletakkan 'Should' langsung di awal kalimat tanpa 'if'.",
                formulas = listOf(
                    "Should + S + V1, ...  =  If + S + should + V1, ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Should the situation change, we will contact you.",
                        indonesian = "Seandainya situasinya berubah, kami akan menghubungi Anda."
                    ),
                    LessonExample(
                        english = "Should it rain, can you bring the washing inside?",
                        indonesian = "Seandainya hujan turun, bisakah kamu memasukkan jemuran ke dalam?"
                    )
                ),
                noteId = "'Should it rain' memiliki arti yang sama dengan 'If it should rain'."
            ),
            LessonSection(
                code = "F",
                heading = "I should ... / I shouldn't ... untuk Memberi Saran",
                explanationId = "Anda dapat memakai I should ... atau I shouldn't ... untuk memberikan saran kepada orang lain (bermakna 'kalau saya jadi kamu, saya akan ...').",
                formulas = listOf(
                    "I should + V1  =  If I were you, I would + V1"
                ),
                examples = listOf(
                    LessonExample(
                        english = "'Shall I leave now?' 'No, I should wait a bit.'",
                        indonesian = "'Apakah saya sebaiknya pergi sekarang?' 'Jangan, sebaiknya tunggu sebentar.'"
                    )
                ),
                noteId = "Di sini 'I should wait a bit' sebenarnya sedang menyarankan lawan bicara untuk menunggu sebentar."
            )
        ),
        keyTakeaways = listOf(
            "Setelah insist, demand, recommend, suggest, propose dan It's important/vital/necessary/essential that..., pakai should + V1 atau bentuk dasar subjunctive (he apologise / everyone be).",
            "Jangan pernah pakai 'to' setelah suggest (benar: What do you suggest we do?).",
            "should juga dipakai setelah kata sifat perasaan (strange, surprised), inversi kondisi (Should it rain...), dan saran (I should wait a bit)."
        )
    )

    val unit35 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 35,
        title = "I'd better ... | it's time ...",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 70–71 & kunci hlm. 343",
        summaryId = "Membedakan had better ('d better) untuk saran mendesak pada situasi spesifik yang memiliki risiko jika diabaikan dengan should (saran umum), serta menggunakan It's time (for somebody) to do... dan It's time + past simple (bermakna sekarang, sering bernada kritik).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "I'd better (= I had better) do — Situasi Spesifik dengan Risiko",
                explanationId = "Gunakan had better ('d better) + V1 (TANPA 'to') untuk menyatakan apa yang sebaiknya dilakukan pada situasi tertentu sekarang atau dekat, karena akan ada masalah/bahaya/risiko jika tidak dilakukan. Bentuk negatifnya adalah had better not ('d better not).",
                formulas = listOf(
                    "(+) S + had better ('d better) + V1  (tanpa 'to'!)",
                    "(−) S + 'd better not + V1  →  You'd better not go out tonight.",
                    "Question tag: We'd better leave ..., hadn't we?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I have to meet Amy in ten minutes. I'd better go now or I'll be late.",
                        indonesian = "Saya harus bertemu Amy dalam sepuluh menit. Sebaiknya saya pergi sekarang atau saya akan terlambat."
                    ),
                    LessonExample(
                        english = "You'd better not go out tonight.",
                        indonesian = "Sebaiknya kamu tidak keluar malam ini."
                    ),
                    LessonExample(
                        english = "We'd better reserve a table.",
                        indonesian = "Sebaiknya kita memesan meja."
                    ),
                    LessonExample(
                        english = "You'd better put a plaster on it.",
                        indonesian = "Sebaiknya kamu menempelkan plester di luka itu."
                    ),
                    LessonExample(
                        english = "We'd better leave as soon as possible, hadn't we?",
                        indonesian = "Sebaiknya kita berangkat sesegera mungkin, bukan?"
                    )
                ),
                noteId = "Walau memakai kata 'had', makna 'had better' selalu untuk SEKARANG atau MASA DEPAN — bukan masa lampau!"
            ),
            LessonSection(
                code = "B",
                heading = "Perbedaan had better vs should",
                explanationId = "Gunakan had better hanya untuk situasi SPESIFIK (ada konsekuensi jika tidak dilakukan). Gunakan should untuk saran UMUM atau menyatakan sesuatu adalah hal yang baik/benar secara umum.",
                formulas = listOf(
                    "had better  →  situasi spesifik + ada risiko/masalah jika tidak dilakukan",
                    "should  →  saran umum / pendapat tentang hal yang baik"
                ),
                examples = listOf(
                    LessonExample(
                        english = "You're always at home. You should go out more often. (saran umum, bukan had better)",
                        indonesian = "Kamu selalu di rumah. Kamu sebaiknya lebih sering keluar."
                    ),
                    LessonExample(
                        english = "I think everybody should learn a foreign language.",
                        indonesian = "Menurut saya semua orang sebaiknya belajar bahasa asing."
                    )
                ),
                noteId = "Contoh kunci hlm. 71 & 343: pendapat umum seperti 'everybody should learn a foreign language' wajib memakai 'should', bukan 'had better'."
            ),
            LessonSection(
                code = "C",
                heading = "It's time (for somebody) to ... dan It's time + past simple",
                explanationId = "Anda bisa memakai 'It's time (for somebody) to + V1'. Untuk mengkritik keterlambatan atau mengeluhkan bahwa sesuatu seharusnya sudah terjadi sekarang, gunakan 'It's time + S + past simple' (walau memakai past simple, maknanya tetap SEKARANG!). Bentuk lebih kuat: 'It's about time ...'.",
                formulas = listOf(
                    "Netral  →  It's time (for somebody) to + V1",
                    "Kritik / terlambat  →  It's time + S + past simple  (maknanya SEKARANG!)",
                    "Lebih tegas  →  It's about time + S + past simple"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It's time we went home.",
                        indonesian = "Sudah waktunya kita pulang."
                    ),
                    LessonExample(
                        english = "It's time they were here.",
                        indonesian = "Seharusnya mereka sudah ada di sini sekarang."
                    ),
                    LessonExample(
                        english = "This situation can't continue. It's time you did something about it.",
                        indonesian = "Situasi ini tidak bisa berlanjut. Sudah saatnya kamu melakukan sesuatu tentang hal itu."
                    ),
                    LessonExample(
                        english = "It's about time he did something.",
                        indonesian = "Sudah saatnya sekali dia melakukan sesuatu."
                    ),
                    LessonExample(
                        english = "It's time the children were in bed.",
                        indonesian = "Sudah waktunya anak-anak berada di tempat tidur."
                    ),
                    LessonExample(
                        english = "It's time Kate stopped complaining about everything.",
                        indonesian = "Sudah saatnya Kate berhenti mengeluhkan segala hal."
                    )
                ),
                noteId = "Waspada: setelah 'It's time + subjek', jangan pakai present simple ('It's time Kate stops' ✗) — wajib past simple ('stopped' ✓)."
            )
        ),
        keyTakeaways = listOf(
            "I'd better ('d better) + V1 (tanpa to) = saran untuk situasi spesifik yang punya risiko bila tidak dilakukan; negatif: 'd better not.",
            "should = saran umum atau pendapat baik secara umum (bukan situasi berisiko spesifik).",
            "It's time + S + past simple bermakna SEKARANG dan sering dipakai untuk mengkritik keterlambatan (It's time we went home / It's about time he did something)."
        )
    )
}
