package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons55To56 {

    val unit55 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 55,
        title = "Verb (+ object) + to ... (I want you to ...)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 110–111 & kunci hlm. 347",
        summaryId = "Memahami pola kata kerja dengan atau tanpa objek diikuti to + infinitive (want, expect, ask, help, would like, would prefer), kata kerja yang wajib memiliki objek sebelum to ... (tell, advise, remind, warn, invite, encourage, persuade, allow, enable, dll.), larangan pola suggest + objek + to, serta penggunaan make dan let tanpa to.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "verb + to ... vs verb + object + to ...",
                explanationId = "Kata kerja want, expect, ask, help, would like, dan would prefer dapat langsung diikuti 'to + V1' atau disisipi objek orang terlebih dahulu ('verb + object + to + V1'). Khusus 'help', kita boleh memakai 'to' ataupun tanpa 'to'.",
                formulas = listOf(
                    "Tanpa objek  →  want / expect / ask / would like + to + V1",
                    "Dengan objek  →  want / expect / ask / would like + object + to + V1",
                    "✗ Salah  →  Do you want that I come?   |   ✓ Benar  →  Do you want me to come?",
                    "Khusus help  →  help somebody (to) do something"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We expected to be late.",
                        indonesian = "Kami memperkirakan akan terlambat."
                    ),
                    LessonExample(
                        english = "We expected Dan to be late.",
                        indonesian = "Kami memperkirakan Dan akan terlambat."
                    ),
                    LessonExample(
                        english = "Do you want me to come with you?",
                        indonesian = "Apakah kamu ingin saya ikut denganmu?"
                    ),
                    LessonExample(
                        english = "Can you help me move this table? / Can you help me to move this table?",
                        indonesian = "Bisakah kamu membantu saya memindahkan meja ini?"
                    )
                ),
                noteId = "Setelah 'want', 'would like', dan 'expect', jangan gunakan klausa 'that' (katakan 'I want you to stay', bukan 'I want that you stay')."
            ),
            LessonSection(
                code = "B",
                heading = "Kata Kerja yang Wajib Memiliki Objek (verb + object + to ...)",
                explanationId = "Kelompok kata kerja ini wajib memiliki objek sebelum 'to + V1': tell, advise, remind, warn, invite, encourage, persuade, get, force, teach, allow, dan enable. Dalam bentuk pasif, subjeknya bergeser ke depan lalu langsung diikuti 'to + V1'.",
                formulas = listOf(
                    "Aktif  →  verb + object + (not) to + V1",
                    "Pasif  →  be + V3 + (not) to + V1   (I was warned not to touch the switch.)",
                    "Pengecualian 'suggest'  →  suggest (that) + S + V1   (✗ suggested me to ask)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I wouldn't advise you to stay there.",
                        indonesian = "Saya tidak akan menyarankan kamu tinggal di sana."
                    ),
                    LessonExample(
                        english = "Can you remind me to call Sam?",
                        indonesian = "Bisakah kamu mengingatkan saya untuk menelepon Sam?"
                    ),
                    LessonExample(
                        english = "Joe warned me not to touch it.",
                        indonesian = "Joe memperingatkan saya agar tidak menyentuhnya."
                    ),
                    LessonExample(
                        english = "Who taught you to drive?",
                        indonesian = "Siapa yang mengajarimu menyetir?"
                    ),
                    LessonExample(
                        english = "I was warned not to touch the switch.",
                        indonesian = "Saya diperingatkan agar tidak menyentuh sakelar itu."
                    ),
                    LessonExample(
                        english = "Jane suggested that I ask you.",
                        indonesian = "Jane menyarankan agar saya bertanya kepadamu."
                    ),
                    LessonExample(
                        english = "My father allowed me to use his car.",
                        indonesian = "Ayah saya mengizinkan saya menggunakan mobilnya."
                    ),
                    LessonExample(
                        english = "Sarah persuaded me to apply for the job.",
                        indonesian = "Sarah meyakinkan saya untuk melamar pekerjaan itu."
                    ),
                    LessonExample(
                        english = "My lawyer advised me not to say anything to the police.",
                        indonesian = "Pengacara saya menasihati saya agar tidak mengatakan apa pun kepada polisi."
                    ),
                    LessonExample(
                        english = "Having a car enables you to get around more easily.",
                        indonesian = "Memiliki mobil memungkinkan kamu bepergian dengan lebih mudah."
                    )
                ),
                noteId = "Perhatikan lagi larangan penting: jangan gunakan 'suggest + objek + to ...'. Gunakan 'Jane suggested that I ask you'."
            ),
            LessonSection(
                code = "C",
                heading = "make somebody do dan let somebody do (Tanpa to)",
                explanationId = "Setelah 'make' (= membuat/memaksa) dan 'let' (= mengizinkan/membiarkan), kita menggunakan bentuk kata kerja dasar TANPA 'to' (bare infinitive). Namun, jika kalimat dengan 'make' diubah menjadi bentuk pasif, kata 'to' wajib muncul kembali.",
                formulas = listOf(
                    "Aktif  →  make / let + somebody + V1   (TANPA 'to')",
                    "Pasif 'make'  →  be made + to + V1   (We were made to wait ...)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I made him promise.",
                        indonesian = "Saya membuatnya berjanji."
                    ),
                    LessonExample(
                        english = "Hot weather makes me feel tired.",
                        indonesian = "Cuaca panas membuat saya merasa lelah."
                    ),
                    LessonExample(
                        english = "Her parents wouldn't let her go out alone.",
                        indonesian = "Orang tuanya tidak mengizinkannya pergi keluar sendirian."
                    ),
                    LessonExample(
                        english = "We were made to wait for two hours.",
                        indonesian = "Kami dibuat menunggu selama dua jam."
                    ),
                    LessonExample(
                        english = "Tom's glasses make him look older.",
                        indonesian = "Kacamata Tom membuatnya tampak lebih tua."
                    ),
                    LessonExample(
                        english = "The film was very sad. It made me cry.",
                        indonesian = "Filmnya sangat sedih. Film itu membuat saya menangis."
                    ),
                    LessonExample(
                        english = "Sarah won't let me drive her car.",
                        indonesian = "Sarah tidak akan membiarkan saya menyetir mobilnya."
                    )
                ),
                noteId = "Bandingkan 'allow' dan 'let': 'allow somebody TO do' memakai 'to', sedangkan 'let somebody do' TIDAK memakai 'to'."
            )
        ),
        keyTakeaways = listOf(
            "want, expect, ask, help, would like, dan would prefer bisa dipakai dengan atau tanpa objek sebelum 'to ...'.",
            "tell, advise, remind, warn, invite, encourage, persuade, get, force, teach, allow, dan enable wajib ada objek sebelum 'to ...'.",
            "Jangan gunakan 'suggest + objek + to ...'; gunakan 'suggest (that) + subjek + kata kerja'.",
            "Gunakan 'make/let + objek + V1' tanpa 'to', tetapi pada kalimat pasif gunakan 'be made to V1'."
        )
    )

    val unit56 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 56,
        title = "Verb + -ing or to ... 1 (remember, regret etc.)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 112–113 & kunci hlm. 347–348",
        summaryId = "Memahami kata kerja yang berubah makna drastis ketika diikuti verb-ing vs to + infinitive (remember, regret, go on), serta kata kerja yang tidak memiliki perbedaan makna (begin, start, continue, intend, bother) beserta catatan menghindari dua bentuk -ing berurutan.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Perbedaan Makna: remember dan regret",
                explanationId = "Beberapa kata kerja berubah makna tergantung apakah diikuti -ing (mengacu ke peristiwa yang sudah dilakukan) atau 'to + V1' (mengacu ke kewajiban/berita sekarang atau ke depan).",
                formulas = listOf(
                    "remember + -ing   →   ingat setelah melakukannya (memori masa lalu)",
                    "remember + to V1  →   ingat bahwa harus melakukannya (sebelum melakukan)",
                    "regret + -ing     →   menyesal telah melakukan sesuatu di masa lalu",
                    "regret + to say/tell/inform  →  menyesal harus menyampaikan kabar buruk sekarang"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I clearly remember locking the door.",
                        indonesian = "Saya ingat dengan jelas sudah mengunci pintu."
                    ),
                    LessonExample(
                        english = "I remembered to lock the door, but I forgot to shut the windows.",
                        indonesian = "Saya ingat untuk mengunci pintu, tetapi saya lupa menutup jendela."
                    ),
                    LessonExample(
                        english = "I now regret saying what I said.",
                        indonesian = "Sekarang saya menyesal telah mengatakan apa yang saya katakan."
                    ),
                    LessonExample(
                        english = "I regret to say that we are unable to accept your offer.",
                        indonesian = "Dengan menyesal saya sampaikan bahwa kami tidak dapat menerima tawaran Anda."
                    ),
                    LessonExample(
                        english = "He remembers being in hospital when he was a small child.",
                        indonesian = "Dia ingat pernah dirawat di rumah sakit ketika masih kecil."
                    ),
                    LessonExample(
                        english = "When you see Steve, remember to say hello.",
                        indonesian = "Saat kamu bertemu Steve, ingat untuk menyampaikan salam."
                    )
                ),
                noteId = "Cara mudah mengingat: bentuk '-ing' menengok ke belakang (sudah terjadi), sedangkan 'to ...' melihat ke depan (belum dilakukan saat diingat/disampaikan)."
            ),
            LessonSection(
                code = "B",
                heading = "Perbedaan Makna: go on",
                explanationId = "'go on doing' berarti melanjutkan aktivitas yang sama, sedangkan 'go on to do' berarti berhenti dari aktivitas sebelumnya lalu beralih melakukan atau membahas hal yang baru.",
                formulas = listOf(
                    "go on + -ing   →   melanjutkan hal yang sama",
                    "go on + to V1  →   beralih ke hal / topik baru"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The president paused and then went on talking.",
                        indonesian = "Presiden berhenti sejenak lalu melanjutkan berbicara."
                    ),
                    LessonExample(
                        english = "After discussing the economy, he went on to talk about foreign policy.",
                        indonesian = "Setelah membahas ekonomi, dia beralih membicarakan kebijakan luar negeri."
                    )
                ),
                noteId = "Jika topik atau tindakannya tetap sama, gunakan '-ing'. Jika berpindah ke tahap atau topik berikutnya, gunakan 'to + V1'."
            ),
            LessonSection(
                code = "C",
                heading = "Tanpa Perbedaan Makna (begin, start, continue, intend, bother)",
                explanationId = "Setelah begin, start, continue, intend, dan bother, kita boleh menggunakan -ing maupun 'to + V1' tanpa perubahan makna. Namun, hindari dua bentuk -ing berurutan (setelah continuous seperti 'starting', gunakan 'to + V1').",
                formulas = listOf(
                    "begin / start / continue / intend / bother + -ing ATAU to + V1",
                    "Hindari -ing setelah -ing  →  It's starting to rain.   (✗ It's starting raining.)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It started raining. / It started to rain.",
                        indonesian = "Hujan mulai turun."
                    ),
                    LessonExample(
                        english = "It's starting to rain.",
                        indonesian = "Hujan sedang mulai turun."
                    ),
                    LessonExample(
                        english = "They denied stealing the money. (review Unit 53)",
                        indonesian = "Mereka menyangkal telah mencuri uang itu."
                    ),
                    LessonExample(
                        english = "I can't afford to go away. (review Unit 54)",
                        indonesian = "Saya tidak mampu bepergian jauh."
                    ),
                    LessonExample(
                        english = "Why do you keep asking me questions? (review Unit 53)",
                        indonesian = "Mengapa kamu terus-menerus bertanya kepada saya?"
                    ),
                    LessonExample(
                        english = "I forgot to tell her. (review Unit 54)",
                        indonesian = "Saya lupa memberi tahunya."
                    )
                ),
                noteId = "Pada kalimat latihan buku (hlm. 113), beberapa soal mencampur ulang kata kerja dari Unit 53–54 (deny, keep, afford, forget) agar kamu makin teliti membedakan -ing dan to ...."
            )
        ),
        keyTakeaways = listOf(
            "remember doing = ingat memori setelah melakukannya; remember to do = ingat tugas yang harus dilakukan.",
            "regret doing = menyesali masa lalu; regret to say/tell/inform = menyesal harus memberi berita buruk sekarang.",
            "go on doing = melanjutkan hal yang sama; go on to do = beralih ke hal atau topik baru.",
            "begin, start, continue, intend, dan bother bisa memakai -ing atau to ..., tetapi hindari -ing setelah -ing (It's starting to rain)."
        )
    )
}
