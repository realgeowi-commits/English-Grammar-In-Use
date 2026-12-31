package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons24To26 {

    val unit24 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 24,
        title = "will be doing and will have done",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 48–49",
        summaryId = "Memakai will be doing (future continuous) untuk kegiatan yang sedang berlangsung di masa depan atau rencana yang sudah rutin/terjadwal, serta will have done (future perfect) untuk menyatakan sesuatu yang sudah selesai sebelum titik waktu tertentu di masa depan.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "will be doing (Future Continuous) — Sedang Berlangsung di Masa Depan",
                explanationId = "Gunakan will be + V-ing ketika Anda membayangkan diri Anda berada di tengah-tengah suatu kegiatan pada titik waktu tertentu di masa depan (misalnya 'this time next week' atau 'at 8 o'clock tonight').",
                formulas = listOf(
                    "(+) S + will ('ll) be + V-ing  →  I'll be lying / I'll be watching",
                    "(−) S + won't be + V-ing  →  He won't be working at 9 o'clock",
                    "(?) Will + S + be + V-ing ... ?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "This time next week I'll be on holiday. I'll be lying on the beach or swimming in the sea.",
                        indonesian = "Minggu depan di jam seperti ini saya akan sedang berlibur. Saya akan sedang berbaring di pantai atau berenang di laut."
                    ),
                    LessonExample(
                        english = "You have no chance of getting the job. You'll be wasting your time if you apply.",
                        indonesian = "Kamu tidak punya peluang mendapatkan pekerjaan itu. Kamu hanya akan membuang-buang waktumu jika melamar."
                    ),
                    LessonExample(
                        english = "Don't phone between 7 and 8. We'll be having dinner.",
                        indonesian = "Jangan menelepon antara jam 7 dan 8. Kami akan sedang makan malam."
                    ),
                    LessonExample(
                        english = "At 10 o'clock tomorrow, she'll be in her office. She'll be working.",
                        indonesian = "Besok pukul 10, dia akan berada di kantornya. Dia akan sedang bekerja."
                    )
                ),
                noteId = "Bandingkan dengan will do (mulai nanti): 'We'll have dinner at 8' vs 'At 8.15 we'll be having dinner' (sedang berlangsung)."
            ),
            LessonSection(
                code = "B",
                heading = "will be doing untuk Rencana Masa Depan / Menanyakan Rencana dengan Sopan",
                explanationId = "Kita juga sering menggunakan will be doing untuk membicarakan tindakan masa depan yang sudah dipastikan, sudah terjadwal secara rutin, atau ketika menanyakan rencana seseorang secara sopan.",
                formulas = listOf(
                    "Rencana rutin/terjadwal  →  The government will be making a statement later today.",
                    "Menanyakan rencana  →  Will you be going away this summer?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The government will be making a statement about the crisis later today.",
                        indonesian = "Pemerintah akan menyampaikan pernyataan mengenai krisis tersebut hari ini."
                    ),
                    LessonExample(
                        english = "Later in the programme, I'll be talking to the Minister of Education.",
                        indonesian = "Nanti dalam program ini, saya akan berbicara dengan Menteri Pendidikan."
                    ),
                    LessonExample(
                        english = "Our best player is injured and won't be playing in the game on Saturday.",
                        indonesian = "Pemain terbaik kami cedera dan tidak akan bermain dalam pertandingan hari Sabtu."
                    ),
                    LessonExample(
                        english = "Will you be passing the post office when you go out?",
                        indonesian = "Apakah kamu akan melewati kantor pos saat keluar nanti?"
                    )
                ),
                noteId = "Di sini 'will be doing' memiliki arti yang mirip dengan present continuous ('is doing') untuk masa depan."
            ),
            LessonSection(
                code = "C",
                heading = "will have done (Future Perfect) — Sudah Selesai Sebelum Waktu Tertentu",
                explanationId = "Gunakan will have + past participle (V3) untuk mengatakan bahwa sesuatu akan SUDAH selesai atau tercapai sebelum titik waktu tertentu di masa depan.",
                formulas = listOf(
                    "(+) S + will ('ll) have + V3  →  she'll have gone / it will have started",
                    "(−) S + won't have + V3  →  I won't have finished by Monday",
                    "Penanda waktu umum: by Monday • by 2030 • by the time ... • already"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Sally always leaves for work at 8.30 in the morning. She won't be at home at 9 o'clock — she'll have gone to work.",
                        indonesian = "Sally selalu berangkat kerja pukul 8.30 pagi. Dia tidak akan di rumah pukul 9 — dia akan sudah berangkat kerja."
                    ),
                    LessonExample(
                        english = "We're late. The film will already have started by the time we get to the cinema.",
                        indonesian = "Kita terlambat. Filmnya akan sudah mulai pada saat kita sampai di bioskop."
                    ),
                    LessonExample(
                        english = "Ted and Amy have been married for 24 years. Next year they will have been married for 25 years.",
                        indonesian = "Ted dan Amy sudah menikah selama 24 tahun. Tahun depan mereka akan genap menikah selama 25 tahun."
                    ),
                    LessonExample(
                        english = "Call me after 8. I'll have finished dinner by then.",
                        indonesian = "Telepon saya setelah jam 8. Saat itu saya akan sudah selesai makan malam."
                    )
                ),
                noteId = "Gunakan 'by the time ...' diikuti present simple (bukan will): 'by the time we get to the cinema' (lihat juga Unit 25)."
            )
        ),
        keyTakeaways = listOf(
            "will be doing (future continuous) = sedang berlangsung di tengah kegiatan pada waktu tertentu di masa depan.",
            "will be doing juga dipakai untuk acara yang sudah terjadwal rutin atau bertanya rencana orang lain dengan sopan.",
            "will have done (future perfect) = sudah selesai sebelum titik waktu tertentu di masa depan (sering memakai by ..., by the time ...)."
        )
    )

    val unit25 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 25,
        title = "when I do and when I've done / if and when",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 50–51",
        summaryId = "Menggunakan bentuk present simple atau present perfect (bukan will) setelah when, while, before, after, as soon as, until, dan if saat membicarakan masa depan; serta membedakan kapan harus memakai when (pasti terjadi) vs if (mungkin terjadi).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Bentuk Present Simple (Bukan will) Setelah when, while, before, after, until, as soon as",
                explanationId = "Meskipun artinya mengacu ke masa depan, dalam klausa waktu setelah when, while, before, after, as soon as, dan until/till, kita TIDAK memakai will. Gunakan bentuk present simple.",
                formulas = listOf(
                    "S + will + V1 + when/before/after/until/as soon as + S + present simple",
                    "✗ I'll phone you when I will get home.  →  ✓ I'll phone you when I get home."
                ),
                examples = listOf(
                    LessonExample(
                        english = "We'll go out when it stops raining.",
                        indonesian = "Kami akan keluar ketika hujannya berhenti."
                    ),
                    LessonExample(
                        english = "I'll phone you as soon as I get home.",
                        indonesian = "Saya akan meneleponmu segera setelah saya sampai di rumah."
                    ),
                    LessonExample(
                        english = "Wait here until I come back.",
                        indonesian = "Tunggu di sini sampai saya kembali."
                    ),
                    LessonExample(
                        english = "I'll see you before you leave.",
                        indonesian = "Saya akan menemuimu sebelum kamu berangkat."
                    )
                ),
                noteId = "Hanya klausa utama yang memakai will ('We'll go out ...'); klausa setelah kata penghubung waktu memakai present simple ('when it stops')."
            ),
            LessonSection(
                code = "B",
                heading = "Present Perfect (when I've done) untuk Menekankan Urutan Selesai Lebih Dulu",
                explanationId = "Setelah when, after, until, dan as soon as, kita juga bisa memakai present perfect (have/has + V3) untuk menegaskan bahwa tindakan pertama harus SELESAI seluruhnya sebelum tindakan kedua dimulai. Jangan pakai present perfect jika kedua hal terjadi bersamaan.",
                formulas = listOf(
                    "A selesai lebih dulu, baru B terjadi  →  when / after / until / as soon as + S + have/has + V3",
                    "A dan B terjadi bersamaan  →  when + S + present simple (bukan have/has + V3)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Can I borrow that book when you've finished it?",
                        indonesian = "Bolehkah saya meminjam buku itu setelah kamu selesai membacanya?"
                    ),
                    LessonExample(
                        english = "Don't say anything while Ian is here. Wait until he has gone.",
                        indonesian = "Jangan katakan apa-apa selama Ian di sini. Tunggu sampai dia pergi."
                    ),
                    LessonExample(
                        english = "When I've phoned Kate, we can have dinner. (telepon dulu, lalu makan)",
                        indonesian = "Setelah saya selesai menelepon Kate, kita bisa makan malam."
                    ),
                    LessonExample(
                        english = "When I phone Kate, I'll ask her about the party. (bukan When I've phoned)",
                        indonesian = "Ketika saya menelepon Kate, saya akan menanyakan soal pestanya."
                    )
                ),
                noteId = "Pada kalimat terakhir, menanyakan soal pesta terjadi SELAMA menelepon Kate — jadi wajib memakai present simple ('When I phone Kate')."
            ),
            LessonSection(
                code = "C",
                heading = "Menggunakan Present Simple Setelah if untuk Masa Depan",
                explanationId = "Sama seperti when, setelah if kita menggunakan present simple (bukan will) untuk membicarakan kemungkinan di masa depan.",
                formulas = listOf(
                    "S + will + V1 + if + S + present simple",
                    "✗ We'll get wet if we will go out.  →  ✓ We'll get wet if we go out."
                ),
                examples = listOf(
                    LessonExample(
                        english = "It's raining hard. We'll get wet if we go out.",
                        indonesian = "Hujannya deras. Kita akan basah kuyup jika kita keluar."
                    ),
                    LessonExample(
                        english = "I'll be angry if it happens again.",
                        indonesian = "Saya akan marah jika hal itu terjadi lagi."
                    ),
                    LessonExample(
                        english = "Hurry up! If we don't hurry, we'll be late.",
                        indonesian = "Cepat! Jika kita tidak bergegas, kita akan terlambat."
                    )
                ),
                noteId = "Jika klausa 'if' berada di depan, gunakan koma sebelum klausa utama: 'If we don't hurry, we'll be late.'."
            ),
            LessonSection(
                code = "D",
                heading = "Perbedaan when vs if",
                explanationId = "Gunakan when untuk hal yang Anda YAKIN pasti akan terjadi. Gunakan if untuk hal yang MUNGKIN terjadi (belum pasti).",
                formulas = listOf(
                    "Pasti terjadi  →  when + present simple",
                    "Mungkin terjadi  →  if + present simple"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm going out later. When I go out, I'll get some bread.",
                        indonesian = "Saya akan keluar nanti. Ketika saya keluar, saya akan membeli roti. (Pasti keluar.)"
                    ),
                    LessonExample(
                        english = "I might go out later. If I go out, I'll get some bread.",
                        indonesian = "Saya mungkin akan keluar nanti. Jika saya keluar, saya akan membeli roti. (Belum pasti.)"
                    ),
                    LessonExample(
                        english = "If it's raining this evening, I won't go out. (bukan When it's raining)",
                        indonesian = "Jika nanti sore turun hujan, saya tidak akan keluar."
                    ),
                    LessonExample(
                        english = "Don't worry if I'm late tonight. (bukan when I'm late)",
                        indonesian = "Jangan khawatir jika saya pulang terlambat malam ini."
                    )
                ),
                noteId = "Kunci cepat: 'I'm going ...' → when; 'I might ... / Don't worry ...' → if."
            )
        ),
        keyTakeaways = listOf(
            "Jangan pakai will setelah when, while, before, after, as soon as, until, atau if — gunakan present simple.",
            "Gunakan present perfect (when I've done / until he has gone) jika satu tindakan selesai dulu sebelum tindakan berikutnya.",
            "Gunakan when untuk kejadian yang pasti terjadi, dan if untuk kejadian yang belum pasti / mungkin terjadi."
        )
    )

    val unit26 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 26,
        title = "can, could and (be) able to",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 52–53",
        summaryId = "Menggunakan can untuk kemampuan/kemungkinan saat ini, memakai (be) able to untuk bentuk tense yang tidak dimiliki can (seperti future, infinitive, dan present perfect), serta membedakan could (kemampuan umum masa lalu) vs was/were able to atau managed to (berhasil pada satu kejadian spesifik).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "can dan (be) able to",
                explanationId = "Gunakan can + infinitive untuk menyatakan bahwa sesuatu mungkin atau diperbolehkan, atau seseorang memiliki kemampuan melakukan sesuatu. Bentuk negatifnya adalah can't (cannot). Karena can hanya punya bentuk present (can) dan past (could), gunakan (be) able to untuk bentuk lain seperti present perfect, future, atau setelah modal verb lain.",
                formulas = listOf(
                    "Present: S + can / can't + V1",
                    "Bentuk lain: have been able to • will be able to • might be able to • must be able to"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We can see the lake from our hotel.",
                        indonesian = "Kami dapat melihat danau dari hotel kami."
                    ),
                    LessonExample(
                        english = "Can you speak any foreign languages?",
                        indonesian = "Apakah kamu bisa berbicara bahasa asing?"
                    ),
                    LessonExample(
                        english = "I haven't been able to sleep recently.",
                        indonesian = "Saya tidak bisa tidur akhir-akhir ini."
                    ),
                    LessonExample(
                        english = "Tom might be able to come tomorrow.",
                        indonesian = "Tom mungkin bisa datang besok."
                    ),
                    LessonExample(
                        english = "Applicants for the job must be able to speak two foreign languages.",
                        indonesian = "Pelamar pekerjaan ini harus bisa berbicara dua bahasa asing."
                    )
                ),
                noteId = "Catatan: 'can' lebih umum dipakai daripada 'am/is/are able to', namun keduanya benar secara tata bahasa."
            ),
            LessonSection(
                code = "B",
                heading = "could untuk Kemampuan Umum di Masa Lalu & Kata Kerja Indera",
                explanationId = "could adalah bentuk lampau dari can. Gunakan could untuk menyatakan kemampuan umum di masa lalu (misalnya 'my grandfather could speak five languages'), serta dengan kata kerja indera dan pikiran seperti see, hear, smell, taste, feel, remember, dan understand.",
                formulas = listOf(
                    "Kemampuan umum masa lalu  →  S + could + V1",
                    "Kata kerja indera: could see / hear / smell / taste / feel / remember / understand"
                ),
                examples = listOf(
                    LessonExample(
                        english = "My grandfather could speak five languages.",
                        indonesian = "Kakek saya bisa berbicara lima bahasa."
                    ),
                    LessonExample(
                        english = "We had a lovely room in the hotel. We could see the lake.",
                        indonesian = "Kami mendapat kamar yang bagus di hotel. Kami bisa melihat danau."
                    ),
                    LessonExample(
                        english = "When we went into the house, we could smell burning.",
                        indonesian = "Ketika kami masuk ke rumah, kami bisa mencium bau terbakar."
                    ),
                    LessonExample(
                        english = "She spoke in a very quiet voice, but I could understand what she said.",
                        indonesian = "Dia berbicara dengan suara sangat pelan, tetapi saya bisa memahami apa yang dia katakan."
                    )
                ),
                noteId = "Ingat: 'could' juga bisa dipakai untuk tindakan di masa sekarang/depan dalam kalimat pengandaian atau permintaan sopan (dibahas di unit berikutnya)."
            ),
            LessonSection(
                code = "C",
                heading = "could vs was/were able to & managed to (Kejadian Spesifik)",
                explanationId = "Ketika menceritakan seseorang BERHASIL melakukan sesuatu dalam SATU situasi/kejadian tertentu di masa lalu, JANGAN gunakan could — gunakan was/were able to atau managed to. Namun untuk kalimat NEGATIF, couldn't selalu boleh dipakai untuk kemampuan umum maupun situasi spesifik.",
                formulas = listOf(
                    "Berhasil pada 1 kejadian spesifik (+)  →  was/were able to + V1  /  managed to + V1 (✗ could)",
                    "Gagal / tidak bisa (−)  →  couldn't + V1  (selalu boleh!)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The fire spread quickly, but everybody was able to escape. (bukan could escape)",
                        indonesian = "Api menyebar dengan cepat, tetapi semua orang berhasil menyelamatkan diri."
                    ),
                    LessonExample(
                        english = "We didn't know where David was, but we managed to find him in the end.",
                        indonesian = "Kami tidak tahu di mana David berada, tetapi akhirnya kami berhasil menemukannya."
                    ),
                    LessonExample(
                        english = "My grandfather couldn't swim.",
                        indonesian = "Kakek saya tidak bisa berenang. (Kemampuan umum negatif.)"
                    ),
                    LessonExample(
                        english = "We tried hard, but we couldn't persuade them to come with us.",
                        indonesian = "Kami sudah berusaha keras, tetapi kami tidak berhasil membujuk mereka untuk ikut."
                    )
                ),
                noteId = "Bandingkan: 'Jack was an excellent tennis player. He could beat anybody.' (kemampuan umum) vs 'Jack and Alfie played tennis yesterday. Jack managed to beat him.' (satu pertandingan spesifik)."
            )
        ),
        keyTakeaways = listOf(
            "can hanya punya bentuk present (can) dan past (could); pakai (be) able to untuk future, infinitive, atau present perfect.",
            "Gunakan could untuk kemampuan umum masa lalu dan kata kerja indera (see, hear, smell, taste, feel, remember, understand).",
            "Gunakan was/were able to atau managed to (bukan could) untuk keberhasilan pada satu kejadian spesifik di masa lalu.",
            "Dalam bentuk negatif, couldn't selalu benar baik untuk kemampuan umum maupun kejadian spesifik."
        )
    )
}
