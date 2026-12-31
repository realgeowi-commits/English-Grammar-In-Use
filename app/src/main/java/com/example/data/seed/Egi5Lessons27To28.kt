package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons27To28 {

    val unit27 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 27,
        title = "could (do) and could have (done)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 54–55 & kunci hlm. 341",
        summaryId = "Memahami bahwa could tidak selalu bermakna masa lampau: digunakan untuk saran atau tindakan yang mungkin saat ini/masa depan, ungkapan hiperbola/tidak realistis, serta kemungkinan sekarang/nanti. Untuk kemungkinan di masa lalu yang tidak terjadi gunakan could have (done), dan bedakan couldn't do (sekarang) vs couldn't have done (lampau).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "could untuk Saran & Tindakan yang Mungkin (Sekarang / Masa Depan)",
                explanationId = "Meskipun could sering merupakan bentuk lampau dari can (Unit 26), kita juga menggunakan could untuk membicarakan tindakan yang mungkin dilakukan SEKARANG atau di MASA DEPAN — terutama saat memberikan saran atau pilihan.",
                formulas = listOf(
                    "Saran / Pilihan  →  S + could + V1  (sekarang atau masa depan)",
                    "Contoh tanya: What shall we do tonight?  →  We could go to the cinema."
                ),
                examples = listOf(
                    LessonExample(
                        english = "What shall we do tonight? We could go to the cinema.",
                        indonesian = "Apa yang akan kita lakukan malam ini? Kita bisa pergi ke bioskop."
                    ),
                    LessonExample(
                        english = "When you go to Paris next month, you could stay with Sarah.",
                        indonesian = "Ketika kamu pergi ke Paris bulan depan, kamu bisa menginap di rumah Sarah."
                    ),
                    LessonExample(
                        english = "I'm free tomorrow evening. We could meet for dinner.",
                        indonesian = "Saya luang besok malam. Kita bisa bertemu untuk makan malam."
                    )
                ),
                noteId = "Di sini 'could' lebih lembut dan bersifat saran dibandingkan 'can' (kita bisa saja melakukan itu sebagai salah satu opsi)."
            ),
            LessonSection(
                code = "B",
                heading = "could untuk Hal yang Tidak Realistis / Berlebihan (Sekarang)",
                explanationId = "Gunakan could + V1 untuk menggambarkan sesuatu yang terasa sangat kuat hingga seolah tidak realistis atau dilebih-lebihkan pada saat sekarang.",
                formulas = listOf(
                    "Situasi sekarang (hiperbola / tidak realistis)  →  S + could + V1"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm so tired, I could sleep for a week.",
                        indonesian = "Saya sangat lelah, rasanya saya bisa tidur selama seminggu."
                    ),
                    LessonExample(
                        english = "I'm so hungry, I could eat a horse.",
                        indonesian = "Saya sangat lapar, rasanya saya bisa makan satu ekor kuda."
                    )
                ),
                noteId = "Jika konteksnya masa lampau ('I was so tired'), wajib ubah menjadi 'could have + V3': 'I was so tired, I could have slept for a week.' (lihat Poin D)."
            ),
            LessonSection(
                code = "C",
                heading = "could untuk Kemungkinan Saat Ini atau Masa Depan",
                explanationId = "Kita menggunakan could + V1 (dan juga may/might) untuk mengatakan bahwa sesuatu MUNGKIN terjadi sekarang atau di masa depan, meskipun kita tidak yakin.",
                formulas = listOf(
                    "Kemungkinan sekarang / depan  →  S + could + V1  (mirip may / might)",
                    "Sedang berlangsung sekarang  →  S + could be + V-ing"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The story could be true, but I don't think it is.",
                        indonesian = "Cerita itu bisa saja benar, tetapi saya tidak yakin demikian."
                    ),
                    LessonExample(
                        english = "I don't know what time Lisa is coming. She could get here at any time.",
                        indonesian = "Saya tidak tahu jam berapa Lisa akan datang. Dia bisa tiba di sini kapan saja."
                    ),
                    LessonExample(
                        english = "The weather is nice now, but it could change later.",
                        indonesian = "Cuacanya cerah sekarang, tetapi bisa saja berubah nanti."
                    )
                ),
                noteId = "Hati-hati pada kalimat negatif: 'couldn't' bukan berarti 'mungkin tidak', melainkan 'tidak mungkin/mustahil' (lihat Poin E)."
            ),
            LessonSection(
                code = "D",
                heading = "could have (done) — Kemungkinan di Masa Lalu yang Tidak Terjadi",
                explanationId = "Gunakan could have + past participle (V3) untuk membicarakan sesuatu yang MUNGKIN terjadi di masa lampau, atau sesuatu yang sebenarnya punya kemampuan/kesempatan untuk dilakukan tetapi TIDAK dilakukan.",
                formulas = listOf(
                    "(+) S + could have + V3  →  could have slept / could have stayed / could have hurt",
                    "Sering dipakai untuk: peluang yang terlewat, kritik ringan, atau bahaya yang nyaris terjadi."
                ),
                examples = listOf(
                    LessonExample(
                        english = "I was so tired, I could have slept for a week.",
                        indonesian = "Saya tadi sangat lelah, rasanya saya bisa saja tidur selama seminggu."
                    ),
                    LessonExample(
                        english = "Why did you stay at a hotel? You could have stayed with me.",
                        indonesian = "Mengapa kamu menginap di hotel? Kamu seharusnya bisa menginap di rumahku."
                    ),
                    LessonExample(
                        english = "David was lucky. He could have hurt himself when he fell, but he's all right.",
                        indonesian = "David beruntung. Dia bisa saja melukai dirinya sendiri saat jatuh, tetapi dia baik-baik saja."
                    ),
                    LessonExample(
                        english = "Why did you stay at home? You could have come out with us.",
                        indonesian = "Mengapa kamu tinggal di rumah saja? Kamu tadinya bisa ikut keluar bersama kami."
                    ),
                    LessonExample(
                        english = "It wasn't so bad. It could have been worse.",
                        indonesian = "Keadaannya tidak terlalu buruk. Tadinya bisa saja lebih parah."
                    ),
                    LessonExample(
                        english = "Why did you walk? You could have taken a taxi.",
                        indonesian = "Mengapa kamu berjalan kaki? Kamu tadinya bisa naik taksi."
                    )
                ),
                noteId = "Perhatikan bentuk 'could have + V3' (bukan 'could of'). Untuk bentuk lampau dari 'be', gunakan 'could have been'."
            ),
            LessonSection(
                code = "E",
                heading = "couldn't (do) vs couldn't have (done)",
                explanationId = "Gunakan couldn't + V1 untuk mengatakan sesuatu TIDAK MUNGKIN dilakukan sekarang (tidak sanggup/tidak cocok), dan couldn't have + V3 untuk mengatakan sesuatu TIDAK MUNGKIN terjadi lebih baik/berbeda di masa lampau.",
                formulas = listOf(
                    "Sekarang (tidak mungkin / tidak sanggup)  →  S + couldn't + V1",
                    "Masa lalu (mustahil terjadi lebih jauh/berbeda)  →  S + couldn't have + V3"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I couldn't live in a big city. I'd hate it.",
                        indonesian = "Saya tidak mungkin bisa tinggal di kota besar. Saya akan membencinya."
                    ),
                    LessonExample(
                        english = "I couldn't wear that hat. People would laugh at me.",
                        indonesian = "Saya tidak mungkin memakai topi itu. Orang-orang akan menertawakan saya."
                    ),
                    LessonExample(
                        english = "We had a really good holiday. It couldn't have been better.",
                        indonesian = "Liburan kami sangat menyenangkan. Tidak mungkin bisa lebih baik lagi."
                    ),
                    LessonExample(
                        english = "Jack prepared for the exam as well as he could. He couldn't have studied harder.",
                        indonesian = "Jack mempersiapkan ujian sebaik mungkin. Dia tidak mungkin belajar lebih keras lagi."
                    )
                ),
                noteId = "Bandingkan contoh kunci buku hlm. 55 & 341: 'couldn't wear' (sekarang/pengandaian) vs 'couldn't have studied harder' (maksimal di masa lalu)."
            )
        ),
        keyTakeaways = listOf(
            "could tidak selalu lampau: dipakai untuk saran/opsi masa depan (We could go to the cinema), hiperbola sekarang (I could sleep for a week), dan kemungkinan (The story could be true).",
            "could have + V3 menyatakan hal yang mungkin terjadi di masa lampau tetapi nyatanya tidak terjadi (You could have stayed with me / He could have hurt himself).",
            "couldn't + V1 = tidak mungkin / tidak sanggup sekarang (I couldn't live in a big city).",
            "couldn't have + V3 = tidak mungkin bisa terjadi berbeda/lebih baik di masa lalu (It couldn't have been better / He couldn't have studied harder)."
        )
    )

    val unit28 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 28,
        title = "must and can't",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 56–57 & kunci hlm. 341",
        summaryId = "Menggunakan must ketika kita yakin sesuatu itu benar berdasarkan bukti/logika, dan can't ketika kita yakin sesuatu itu tidak mungkin. Untuk kesimpulan logis mengenai kejadian masa lampau, gunakan must have (done) dan can't have (done) / couldn't have (done).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "must dan can't untuk Kepastian / Kesimpulan Logis Saat Ini",
                explanationId = "Gunakan must (pasti) untuk mengatakan bahwa Anda yakin sesuatu itu benar berdasarkan bukti saat ini. Gunakan can't (tidak mungkin) untuk mengatakan bahwa Anda yakin sesuatu itu mustahil — JANGAN gunakan mustn't untuk arti ini.",
                formulas = listOf(
                    "Yakin benar (+)  →  S + must + V1 / be / be + V-ing",
                    "Yakin tidak mungkin (−)  →  S + can't + V1 / be / be + V-ing  (✗ mustn't)",
                    "Bentuk sedang berlangsung: must be + V-ing  /  can't be + V-ing"
                ),
                examples = listOf(
                    LessonExample(
                        english = "You've been travelling all day. You must be tired.",
                        indonesian = "Kamu sudah bepergian seharian. Kamu pasti lelah."
                    ),
                    LessonExample(
                        english = "'Joe is a hard worker.' 'Joe? You must be joking. He doesn't do anything.'",
                        indonesian = "'Joe itu pekerja keras.' 'Joe? Kamu pasti bercanda. Dia tidak melakukan apa-apa.'"
                    ),
                    LessonExample(
                        english = "You've just had lunch. You can't be hungry already.",
                        indonesian = "Kamu baru saja makan siang. Kamu tidak mungkin sudah lapar lagi."
                    ),
                    LessonExample(
                        english = "They haven't lived here for very long. They can't know many people.",
                        indonesian = "Mereka belum lama tinggal di sini. Mereka tidak mungkin mengenal banyak orang."
                    ),
                    LessonExample(
                        english = "That restaurant must be very good. It's always full.",
                        indonesian = "Restoran itu pasti sangat enak. Tempatnya selalu penuh."
                    ),
                    LessonExample(
                        english = "This bill can't be correct. It's much too high.",
                        indonesian = "Tagihan ini tidak mungkin benar. Jumlahnya terlalu tinggi."
                    )
                ),
                noteId = "Ingat struktur: setelah 'must' atau 'can't' gunakan kata kerja dasar (be, know, work) atau continuous (be joking, be waiting). Negatif dari kepastian 'must' selalu 'can't', bukan 'mustn't'."
            ),
            LessonSection(
                code = "B",
                heading = "must have (done) dan can't have (done) / couldn't have (done) — Masa Lampau",
                explanationId = "Untuk menyimpulkan secara logis sesuatu yang sudah terjadi di masa lampau, gunakan must have + V3 (pasti sudah) dan can't have + V3 atau couldn't have + V3 (tidak mungkin sudah).",
                formulas = listOf(
                    "Pasti terjadi di masa lalu (+)  →  S + must have + V3",
                    "Tidak mungkin terjadi di masa lalu (−)  →  S + can't have + V3  /  couldn't have + V3",
                    "Sedang berlangsung di masa lalu  →  S + must/can't have been + V-ing"
                ),
                examples = listOf(
                    LessonExample(
                        english = "There's nobody at home. They must have gone out.",
                        indonesian = "Tidak ada siapa-siapa di rumah. Mereka pasti sudah pergi keluar."
                    ),
                    LessonExample(
                        english = "I lost one of my gloves. I must have dropped it somewhere.",
                        indonesian = "Saya kehilangan salah satu sarung tangan saya. Saya pasti menjatuhkannya di suatu tempat."
                    ),
                    LessonExample(
                        english = "Sarah hasn't contacted me. She can't have got my message.",
                        indonesian = "Sarah belum menghubungi saya. Dia tidak mungkin sudah menerima pesan saya."
                    ),
                    LessonExample(
                        english = "Max walked into a wall. He can't have been looking where he was going.",
                        indonesian = "Max menabrak tembok. Dia tidak mungkin sedang memperhatikan arah jalannya."
                    ),
                    LessonExample(
                        english = "The jacket you bought is very good quality. It must have been very expensive.",
                        indonesian = "Jaket yang kamu beli kualitasnya sangat bagus. Pasti sangat mahal."
                    ),
                    LessonExample(
                        english = "Amy was in a very difficult situation when she lost her job. It can't have been easy for her.",
                        indonesian = "Amy berada dalam situasi sangat sulit saat kehilangan pekerjaannya. Pasti tidak mudah baginya."
                    ),
                    LessonExample(
                        english = "The driver can't have seen the red light.",
                        indonesian = "Pengemudi itu tidak mungkin melihat lampu merah."
                    )
                ),
                noteId = "Catatan kunci buku hlm. 57 & 341: Dalam bentuk negatif lampau, 'couldn't have (done)' sering dapat menggantikan 'can't have (done)' (contoh: 'She couldn't have got my message.'). Untuk kalimat tanya kesimpulan, gunakan 'can/could' — bukan 'must'."
            )
        ),
        keyTakeaways = listOf(
            "must = yakin sesuatu benar berdasarkan bukti (You must be tired / That restaurant must be very good).",
            "can't = yakin sesuatu tidak mungkin benar (You can't be hungry already / This bill can't be correct). Jangan gunakan mustn't untuk arti ini.",
            "Masa lampau: gunakan must have + V3 (They must have gone out) dan can't have / couldn't have + V3 (She can't have got my message).",
            "Untuk kejadian yang sedang berlangsung saat itu: must/can't be + V-ing (sekarang) dan must/can't have been + V-ing (lampau)."
        )
    )
}
