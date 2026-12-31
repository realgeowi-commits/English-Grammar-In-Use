package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons29To32 {

    val unit29 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 29,
        title = "may and might 1",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 58–59 & kunci hlm. 341–342",
        summaryId = "Menggunakan may dan might untuk menyatakan kemungkinan saat ini maupun masa depan (serta bentuk negatif may not / might not), membedakan may be vs maybe, memakai may have / might have (done) untuk kemungkinan di masa lampau, dan membedakan couldn't dengan may not / might not.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "may / might untuk Kemungkinan Saat Ini atau Masa Depan",
                explanationId = "Gunakan may atau might untuk mengatakan bahwa sesuatu mungkin benar atau mungkin terjadi saat ini maupun di masa depan. Keduanya memiliki arti yang hampir sama. Bentuk negatifnya adalah may not dan might not (bukan mightn't dalam percakapan umum yang kaku). Perhatikan pula beda antara may be (2 kata: modal + be) dan maybe (1 kata = perhaps / mungkin).",
                formulas = listOf(
                    "(+) S + may / might + V1  →  It may/might be true.",
                    "(−) S + may not / might not + V1  →  It may not be true.",
                    "Continuous: S + may / might + be + V-ing  →  He might be waiting outside.",
                    "may be (2 kata = modal + be)  vs  maybe (1 kata = perhaps)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It may be true. (= It might be true.)",
                        indonesian = "Itu mungkin benar."
                    ),
                    LessonExample(
                        english = "She might know. (= She may know.)",
                        indonesian = "Dia mungkin tahu."
                    ),
                    LessonExample(
                        english = "It may not be true.",
                        indonesian = "Itu mungkin tidak benar."
                    ),
                    LessonExample(
                        english = "I'm not sure. It may be her brother.",
                        indonesian = "Saya tidak yakin. Itu mungkin saudara laki-lakinya."
                    ),
                    LessonExample(
                        english = "He might be waiting outside.",
                        indonesian = "Dia mungkin sedang menunggu di luar."
                    )
                ),
                noteId = "Hati-hati: jangan menulis 'maybe' saat Anda membutuhkan kata kerja 'may be'. Benar: 'It may be true.' / 'Maybe it is true.'."
            ),
            LessonSection(
                code = "B",
                heading = "may have (done) dan might have (done) — Kemungkinan di Masa Lampau",
                explanationId = "Untuk membicarakan kemungkinan tentang sesuatu yang sudah terjadi di masa lampau, gunakan may have + V3 atau might have + V3. Bentuk negatifnya adalah may not have + V3 atau might not have + V3.",
                formulas = listOf(
                    "(+) S + may / might + have + V3  →  may have been / might have left",
                    "(−) S + may / might + not have + V3  →  might not have known / may not have arrived"
                ),
                examples = listOf(
                    LessonExample(
                        english = "She may have been asleep.",
                        indonesian = "Dia mungkin sedang tertidur tadi."
                    ),
                    LessonExample(
                        english = "You might have left it at work.",
                        indonesian = "Kamu mungkin meninggalkannya di tempat kerja."
                    ),
                    LessonExample(
                        english = "She might not have known about it.",
                        indonesian = "Dia mungkin tidak tahu tentang hal itu."
                    ),
                    LessonExample(
                        english = "I can't see her. She may not have arrived yet.",
                        indonesian = "Saya tidak melihatnya. Dia mungkin belum tiba."
                    )
                ),
                noteId = "Struktur 'may/might have + V3' selalu mengacu ke masa lalu; untuk sekarang gunakan 'may/might + V1' atau 'may/might be + V-ing'."
            ),
            LessonSection(
                code = "C",
                heading = "could vs may/might dan Beda couldn't vs may not / might not",
                explanationId = "Dalam kalimat positif, could mirip artinya dengan may/might untuk kemungkinan. Namun dalam kalimat negatif, maknanya BERBEDA jauh: couldn't (have) berarti mustahil / tidak mungkin terjadi, sedangkan may not / might not (have) berarti mungkin tidak terjadi.",
                formulas = listOf(
                    "Positif mirip: could be = may be = might be",
                    "Negatif BEDA: couldn't have + V3 (mustahil terjadi)  ≠  might not have + V3 (mungkin tidak terjadi)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It's a strange story, but it could be true.",
                        indonesian = "Itu cerita yang aneh, tetapi bisa saja benar."
                    ),
                    LessonExample(
                        english = "Sarah couldn't have received my message. (= Mustahil dia menerimanya.)",
                        indonesian = "Sarah mustahil sudah menerima pesan saya."
                    ),
                    LessonExample(
                        english = "She might not have received it. (= Mungkin dia tidak menerimanya.)",
                        indonesian = "Dia mungkin belum/tidak menerimanya."
                    ),
                    LessonExample(
                        english = "No, the police say it couldn't have been an accident. It was deliberate.",
                        indonesian = "Tidak, polisi mengatakan itu tidak mungkin kecelakaan. Itu disengaja."
                    )
                ),
                noteId = "Contoh kunci hlm. 59 & 341–342: karena 'It was deliberate' (disengaja), gunakan 'couldn't have been' (mustahil), bukan 'might not have been'."
            )
        ),
        keyTakeaways = listOf(
            "may dan might dipakai untuk kemungkinan sekarang atau masa depan; negatifnya may not / might not.",
            "Bedakan may be (2 kata: modal + verb) vs maybe (1 kata = perhaps).",
            "Untuk masa lampau gunakan may have + V3 / might have + V3 (negatif: may/might not have + V3).",
            "couldn't have (mustahil terjadi) berbeda dengan may/might not have (mungkin tidak terjadi)."
        )
    )

    val unit30 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 30,
        title = "may and might 2",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 60–61 & kunci hlm. 342",
        summaryId = "Menggunakan may dan might untuk kemungkinan rencana/kejadian masa depan (termasuk bentuk continuous might be doing), menggunakan might (bukan may) untuk situasi pengandaian/tidak nyata, serta ungkapan might as well / may as well.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "may dan might untuk Kemungkinan di Masa Depan",
                explanationId = "Gunakan may atau might ketika membicarakan kemungkinan tindakan atau kejadian di masa depan (hal yang belum diputuskan atau belum pasti).",
                formulas = listOf(
                    "Rencana belum pasti  →  S + may / might + V1",
                    "Negatif masa depan  →  S + may not / might not + V1",
                    "Dengan 'be able to'  →  S + might / may + be able to + V1"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I may go to Ireland.",
                        indonesian = "Saya mungkin akan pergi ke Irlandia."
                    ),
                    LessonExample(
                        english = "Take an umbrella with you. It might rain later.",
                        indonesian = "Bawalah payung bersamamu. Nanti mungkin turun hujan."
                    ),
                    LessonExample(
                        english = "Where are you going for your holidays? I haven't decided yet. I might go to Ireland.",
                        indonesian = "Ke mana kamu akan pergi berlibur? Saya belum memutuskan. Saya mungkin pergi ke Irlandia."
                    ),
                    LessonExample(
                        english = "Tell me about your problem. I might be able to help you.",
                        indonesian = "Ceritakan masalahmu kepadaku. Saya mungkin bisa membantumu."
                    ),
                    LessonExample(
                        english = "Lisa might not come to the party.",
                        indonesian = "Lisa mungkin tidak akan datang ke pesta."
                    )
                ),
                noteId = "Di sini 'might go' dan 'may go' memiliki arti yang sama untuk kemungkinan yang belum pasti."
            ),
            LessonSection(
                code = "B",
                heading = "may be doing / might be doing untuk Kegiatan Masa Depan",
                explanationId = "Sama seperti will be doing, kita bisa memakai may be + V-ing atau might be + V-ing untuk mengatakan bahwa suatu kegiatan mungkin sedang berlangsung pada waktu tertentu di masa depan (atau kemungkinan rencana masa depan).",
                formulas = listOf(
                    "S + may / might + be + V-ing  →  I might be watching TV at 8.30."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Don't phone at 8.30. I might be watching the football on TV.",
                        indonesian = "Jangan menelepon pukul 8.30. Saya mungkin sedang menonton sepak bola di TV."
                    ),
                    LessonExample(
                        english = "I may be going to Ireland in July.",
                        indonesian = "Saya mungkin akan pergi ke Irlandia bulan Juli."
                    )
                ),
                noteId = "Bandingkan: 'I might watch TV' (mungkin menonton) vs 'I might be watching TV at 8.30' (mungkin sedang menonton pada jam itu)."
            ),
            LessonSection(
                code = "C",
                heading = "Wajib might (Bukan may) untuk Situasi Pengandaian / Tidak Nyata",
                explanationId = "Ketika membicarakan situasi tidak nyata atau pengandaian (unreal condition dengan if + past simple), kita WAJIB menggunakan might — JANGAN gunakan may.",
                formulas = listOf(
                    "Pengandaian tidak nyata  →  If + S + past simple, S + might + V1  (✗ may)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "If they paid me better, I might work harder. (bukan may)",
                        indonesian = "Jika mereka membayar saya lebih baik, saya mungkin akan bekerja lebih keras."
                    ),
                    LessonExample(
                        english = "If I knew her number, I might phone her.",
                        indonesian = "Jika saya tahu nomornya, saya mungkin akan meneleponnya."
                    )
                ),
                noteId = "Situasi 'If they paid me better' bersifat tidak nyata saat ini (kenyataannya tidak dibayar lebih baik), sehingga wajib memakai 'might'."
            ),
            LessonSection(
                code = "D",
                heading = "might as well / may as well (Sebaiknya Melakukan karena Tidak Ada Alternatif Lebih Baik)",
                explanationId = "Gunakan might as well (atau may as well) ketika Anda sebaiknya melakukan sesuatu karena tidak ada alasan untuk tidak melakukannya atau tidak ada alternatif yang lebih baik.",
                formulas = listOf(
                    "S + might as well + V1  /  S + may as well + V1"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We might as well walk. It's a nice day and I don't want to wait here for an hour.",
                        indonesian = "Sebaiknya kita berjalan kaki saja. Harinya cerah dan saya tidak mau menunggu di sini selama satu jam."
                    ),
                    LessonExample(
                        english = "Your computer doesn't work any more. It's not worth repairing. I might as well buy a new one.",
                        indonesian = "Komputermu sudah tidak berfungsi lagi. Tidak sepadan untuk diperbaiki. Sebaiknya saya beli yang baru saja."
                    )
                ),
                noteId = "'might as well' tidak bermakna kemungkinan ragu-ragu lagi, melainkan saran praktis: 'daripada menunggu/sia-sia, lebih baik lakukan ini saja'."
            )
        ),
        keyTakeaways = listOf(
            "Gunakan may atau might (+ V1 / be + V-ing) untuk kemungkinan rencana atau kejadian masa depan.",
            "Wajib gunakan might (bukan may) dalam kalimat pengandaian / situasi tidak nyata (If they paid me better, I might work harder).",
            "Gunakan might as well / may as well ketika tidak ada pilihan yang lebih baik (We might as well walk / I might as well buy a new one)."
        )
    )

    val unit31 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 31,
        title = "have to and must",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 62–63 & kunci hlm. 342",
        summaryId = "Membedakan have to (kewajiban dari aturan luar/fakta, memakai do/does/did untuk tanya/negatif, dan had to untuk lampau) dengan must (kewajiban menurut pendapat pribadi pembicara atau aturan tertulis). Juga menegaskan perbedaan total mustn't (dilarang) vs don't have to (tidak wajib).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "have to untuk Kewajiban Luar & Bentuk Tanya/Negatif dengan do/does/did",
                explanationId = "Gunakan have to ketika kewajiban datang dari luar diri pembicara (aturan jalan, jadwal kerja, fakta situasi). Dalam kalimat tanya dan negatif, gunakan do/does (present) atau did (past).",
                formulas = listOf(
                    "(+) S + have to / has to + V1  (Lampau: had to + V1)",
                    "(−) S + don't / doesn't / didn't + have to + V1",
                    "(?) Do / Does / Did + S + have to + V1 ... ?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "You can't turn right here. You have to turn left.",
                        indonesian = "Kamu tidak boleh belok kanan di sini. Kamu harus belok kiri."
                    ),
                    LessonExample(
                        english = "I have to work from 8.30 to 5.30 every day.",
                        indonesian = "Saya harus bekerja dari pukul 8.30 sampai 5.30 setiap hari."
                    ),
                    LessonExample(
                        english = "What do I have to do?",
                        indonesian = "Apa yang harus saya lakukan?"
                    ),
                    LessonExample(
                        english = "Karen doesn't have to work Saturdays.",
                        indonesian = "Karen tidak harus bekerja pada hari Sabtu."
                    ),
                    LessonExample(
                        english = "Tom isn't going out this evening. He has to study for his exam.",
                        indonesian = "Tom tidak akan keluar malam ini. Dia harus belajar untuk ujiannya."
                    )
                ),
                noteId = "Contoh kunci hlm. 63 & 342: 'How long did you have to wait?' dan 'I couldn't get a taxi last night. I had to walk home.'."
            ),
            LessonSection(
                code = "B",
                heading = "must untuk Pendapat Pribadi & Aturan Tertulis (Lampau Wajib had to)",
                explanationId = "Gunakan must ketika kewajiban datang dari perasaan/pendapat pribadi pembicara atau dalam aturan/instruksi tertulis. Karena must tidak memiliki bentuk lampau, wajib gunakan had to untuk masa lalu.",
                formulas = listOf(
                    "Pendapat pribadi / aturan tertulis  →  S + must + V1",
                    "Masa lampau (untuk must maupun have to)  →  S + had to + V1  (✗ musted)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I haven't spoken to Sue for ages. I must phone her.",
                        indonesian = "Saya sudah lama sekali tidak berbicara dengan Sue. Saya harus meneleponnya."
                    ),
                    LessonExample(
                        english = "Seat belts must be worn.",
                        indonesian = "Sabuk pengaman wajib dikenakan."
                    ),
                    LessonExample(
                        english = "I went to the meeting yesterday, but I had to leave early.",
                        indonesian = "Saya pergi ke rapat kemarin, tetapi saya harus pulang lebih awal."
                    ),
                    LessonExample(
                        english = "I couldn't get a taxi last night. I had to walk home.",
                        indonesian = "Saya tidak bisa mendapatkan taksi tadi malam. Saya harus berjalan kaki pulang."
                    )
                ),
                noteId = "Ingat: 'must' tidak pernah dipakai untuk masa lampau. Selalu gunakan 'had to' ('yesterday', 'last night')."
            ),
            LessonSection(
                code = "C",
                heading = "Perbedaan Total: mustn't vs don't have to",
                explanationId = "Jangan pernah tertukar antara mustn't dan don't have to! mustn't berarti DILARANG / jangan dilakukan. don't have to berarti TIDAK WAJIB / tidak perlu dilakukan (tetapi boleh saja jika mau).",
                formulas = listOf(
                    "mustn't + V1  =  dilarang / jangan dilakukan (prohibition)",
                    "don't / doesn't have to + V1  =  tidak wajib / tidak perlu dilakukan (no obligation)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I don't want anyone to know about our plan. You mustn't tell anyone.",
                        indonesian = "Saya tidak ingin siapa pun tahu tentang rencana kita. Kamu tidak boleh memberi tahu siapa pun."
                    ),
                    LessonExample(
                        english = "You don't have to come with me. I can go alone.",
                        indonesian = "Kamu tidak harus ikut denganku. Saya bisa pergi sendiri."
                    ),
                    LessonExample(
                        english = "Richard doesn't have to wear a suit to work.",
                        indonesian = "Richard tidak wajib memakai jas ke tempat kerja."
                    )
                ),
                noteId = "Bandingkan: 'You mustn't tell anyone' (rahasia, dilarang keras) vs 'You don't have to tell anyone' (bebas, tidak wajib memberi tahu)."
            ),
            LessonSection(
                code = "D",
                heading = "have got to sebagai Pengganti have to",
                explanationId = "Dalam percakapan sehari-hari, have got to dapat dipakai menggantikan have to untuk kewajiban sekarang atau masa depan yang dekat.",
                formulas = listOf(
                    "I've got to work tomorrow.  =  I have to work tomorrow."
                ),
                examples = listOf(
                    LessonExample(
                        english = "I've got to work tomorrow.",
                        indonesian = "Saya harus bekerja besok."
                    ),
                    LessonExample(
                        english = "When has Helen got to go?",
                        indonesian = "Kapan Helen harus pergi?"
                    )
                ),
                noteId = "Untuk masa lampau, tetap wajib memakai 'had to' (bukan 'had got to')."
            )
        ),
        keyTakeaways = listOf(
            "have to = aturan luar/fakta (tanya/negatif pakai do/does/did); must = pendapat pribadi pembicara atau aturan tertulis.",
            "Untuk bentuk masa lampau, wajib gunakan had to (bukan must).",
            "mustn't = dilarang / jangan lakukan; don't have to = tidak wajib / tidak perlu (boleh dilakukan jika mau).",
            "have got to bisa menggantikan have to untuk kewajiban sekarang atau besok."
        )
    )

    val unit32 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 32,
        title = "must | mustn't | needn't",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 64–65 & kunci hlm. 342",
        summaryId = "Menggunakan needn't (tanpa to) yang setara dengan don't/doesn't need to untuk menyatakan tidak perlu dilakukan, membedakannya dengan mustn't (dilarang), serta memahami beda penting antara needn't have (done) (sudah dilakukan tapi sia-sia) vs didn't need to (do) (tidak perlu dilakukan).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "needn't (do) = don't / doesn't need to (do)",
                explanationId = "needn't berarti TIDAK PERLU melakukan sesuatu. Perhatikan bentuknya: setelah needn't langsung diikuti kata kerja dasar TANPA 'to' (needn't hurry). Jika memakai 'need' biasa, gunakan do/doesn't + need to + V1.",
                formulas = listOf(
                    "S + needn't + V1  (tanpa 'to'!)  =  S + don't / doesn't need to + V1",
                    "✗ We needn't to hurry.  →  ✓ We needn't hurry."
                ),
                examples = listOf(
                    LessonExample(
                        english = "We have plenty of time. We needn't hurry.",
                        indonesian = "Kita punya banyak waktu. Kita tidak perlu terburu-buru."
                    ),
                    LessonExample(
                        english = "You needn't shout. I can hear you perfectly.",
                        indonesian = "Kamu tidak perlu berteriak. Saya bisa mendengarmu dengan sangat jelas."
                    ),
                    LessonExample(
                        english = "He doesn't need to hurry. (= He needn't hurry.)",
                        indonesian = "Dia tidak perlu terburu-buru."
                    )
                ),
                noteId = "Ingat: 'needn't' tidak memakai '-s' untuk he/she/it dan tidak diikuti 'to'."
            ),
            LessonSection(
                code = "B",
                heading = "Perbedaan needn't vs mustn't",
                explanationId = "needn't berarti tidak perlu (boleh dilakukan jika mau), sedangkan mustn't berarti dilarang atau jangan dilakukan sama sekali.",
                formulas = listOf(
                    "You needn't tell Steve.  =  Tidak perlu memberi tahu (saya bisa sendiri).",
                    "You mustn't tell Steve.  =  Jangan beri tahu (rahasia / dilarang)."
                ),
                examples = listOf(
                    LessonExample(
                        english = "You needn't tell Steve. I can tell him myself.",
                        indonesian = "Kamu tidak perlu memberi tahu Steve. Saya bisa memberitahunya sendiri."
                    ),
                    LessonExample(
                        english = "You mustn't tell Steve. I don't want him to know.",
                        indonesian = "Kamu tidak boleh memberi tahu Steve. Saya tidak ingin dia tahu."
                    )
                ),
                noteId = "Sama seperti perbedaan 'don't have to' vs 'mustn't' di Unit 31."
            ),
            LessonSection(
                code = "C",
                heading = "needn't have (done) — Sudah Terlanjur Dilakukan Padahal Tidak Perlu",
                explanationId = "Gunakan needn't have + V3 ketika seseorang SUDAH melakukan sesuatu di masa lalu, tetapi belakangan diketahui bahwa hal itu sebenarnya TIDAK PERLU (sia-sia).",
                formulas = listOf(
                    "S + needn't have + V3  →  sudah terlanjur dilakukan, padahal tidak perlu"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Paul and Sarah reserved a table, but the restaurant was empty. They needn't have reserved a table.",
                        indonesian = "Paul dan Sarah memesan meja, tetapi restorannya kosong. Mereka sebenarnya tidak perlu memesan meja."
                    ),
                    LessonExample(
                        english = "Everything was OK. You needn't have worried.",
                        indonesian = "Semuanya baik-baik saja. Kamu sebenarnya tidak perlu khawatir."
                    ),
                    LessonExample(
                        english = "Why did you rush? You needn't have rushed. You could have taken your time.",
                        indonesian = "Mengapa kamu tergesa-gesa? Kamu sebenarnya tidak perlu tergesa-gesa. Kamu tadinya bisa santai saja."
                    ),
                    LessonExample(
                        english = "Why did they stay at a hotel? They needn't have stayed at a hotel. They could have stayed with us.",
                        indonesian = "Mengapa mereka menginap di hotel? Mereka sebenarnya tidak perlu menginap di hotel. Mereka tadinya bisa menginap bersama kami."
                    )
                ),
                noteId = "Contoh kunci hlm. 65 & 342: 'needn't have done' sering diikuti oleh 'could have done' sebagai alternatif yang lebih baik."
            ),
            LessonSection(
                code = "D",
                heading = "Perbedaan needn't have (done) vs didn't need to (do) / didn't have to (do)",
                explanationId = "needn't have + V3 berarti tindakan itu BENAR-BENAR dilakukan di masa lalu tetapi sia-sia. Sedangkan didn't need to + V1 (atau didn't have to + V1) berarti tindakan itu memang tidak perlu dilakukan (entah akhirnya dilakukan atau tidak — biasanya tidak dilakukan).",
                formulas = listOf(
                    "needn't have + V3  →  dilakukan, tapi ternyata sia-sia",
                    "didn't need to + V1 / didn't have to + V1  →  memang tidak perlu dilakukan"
                ),
                examples = listOf(
                    LessonExample(
                        english = "He didn't need to get up early, so he didn't.",
                        indonesian = "Dia tidak perlu bangun pagi, jadi dia memang tidak bangun pagi."
                    ),
                    LessonExample(
                        english = "I didn't need to go out, so I stayed at home.",
                        indonesian = "Saya tidak perlu keluar, jadi saya tinggal di rumah."
                    ),
                    LessonExample(
                        english = "He got up early, but he needn't have got up early because it was a holiday.",
                        indonesian = "Dia bangun pagi, padahal dia sebenarnya tidak perlu bangun pagi karena itu hari libur."
                    )
                ),
                noteId = "Kunci cepat: jika ada 'so he didn't / so I stayed at home' (tidak dilakukan), gunakan 'didn't need to / didn't have to'."
            )
        ),
        keyTakeaways = listOf(
            "needn't + V1 (tanpa to) = don't/doesn't need to + V1 = tidak perlu dilakukan.",
            "needn't (tidak perlu) berbeda dengan mustn't (dilarang / jangan lakukan).",
            "needn't have + V3 = sudah terlanjur dilakukan di masa lalu padahal tidak perlu (sia-sia).",
            "didn't need to + V1 / didn't have to + V1 = memang tidak perlu dilakukan (umumnya tidak dilakukan)."
        )
    )
}
