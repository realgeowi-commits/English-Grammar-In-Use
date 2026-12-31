package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons59To60 {

    val unit59 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 59,
        title = "prefer and would rather",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 118–119 & kunci hlm. 348",
        summaryId = "Memahami cara menyatakan pilihan dan preferensi dengan prefer (pilihan umum), would prefer (pilihan spesifik), would rather + V1 tanpa to (termasuk negatif & perbandingan dengan than), serta pola I'd rather somebody did something (bentuk past bermakna present/future).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "prefer (Pilihan Umum) & would prefer (Pilihan Spesifik)",
                explanationId = "Gunakan 'prefer' untuk menyatakan pilihan secara umum. Untuk membandingkan kata benda, pakai 'prefer A to B'. Untuk membandingkan aktivitas, pakai 'prefer doing X to doing Y' atau 'prefer to do X rather than (do) Y'. Sedangkan untuk pilihan spesifik pada suatu momen, gunakan 'would prefer to do'.",
                formulas = listOf(
                    "prefer something TO something else",
                    "prefer doing X TO doing Y",
                    "prefer to do X RATHER THAN (do) Y",
                    "would prefer + to + V1   (pilihan spesifik saat ini)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I prefer this coat to the other one.",
                        indonesian = "Saya lebih suka mantel ini daripada yang satunya."
                    ),
                    LessonExample(
                        english = "I prefer driving to travelling by train.",
                        indonesian = "Saya lebih suka menyetir daripada bepergian naik kereta."
                    ),
                    LessonExample(
                        english = "I prefer to drive rather than travel by train.",
                        indonesian = "Saya lebih suka menyetir daripada naik kereta."
                    ),
                    LessonExample(
                        english = "'Shall we go by train?' 'I'd prefer to drive.'",
                        indonesian = "'Apakah kita pergi naik kereta?' 'Saya lebih memilih menyetir.'"
                    ),
                    LessonExample(
                        english = "I'd prefer to eat at home rather than go to a restaurant.",
                        indonesian = "Saya lebih memilih makan di rumah daripada pergi ke restoran."
                    )
                ),
                noteId = "Jangan gunakan 'than' setelah 'prefer doing'; pasangkan 'prefer ... to ...' atau 'prefer to ... rather than ...'."
            ),
            LessonSection(
                code = "B",
                heading = "would rather (I'd rather do) — Tanpa to",
                explanationId = "Setelah 'would rather' (disingkat ''d rather'), gunakan kata kerja dasar TANPA 'to'. Bentuk negatifnya adalah 'would rather not + V1', dan perbandingan dua pilihan memakai 'than'.",
                formulas = listOf(
                    "I'd rather + V1   (TANPA 'to')   |   Negatif: I'd rather not + V1",
                    "Perbandingan  →  I'd rather do X THAN do Y"
                ),
                examples = listOf(
                    LessonExample(
                        english = "'Shall we go by train?' 'I'd rather drive.'",
                        indonesian = "'Apakah kita pergi naik kereta?' 'Saya lebih baik menyetir.'"
                    ),
                    LessonExample(
                        english = "I'd rather not go out this evening.",
                        indonesian = "Saya lebih memilih tidak pergi keluar malam ini."
                    ),
                    LessonExample(
                        english = "I'd rather stay at home tonight than go to the cinema.",
                        indonesian = "Saya lebih memilih tinggal di rumah malam ini daripada pergi ke bioskop."
                    ),
                    LessonExample(
                        english = "I'd rather get a taxi than wait for a bus.",
                        indonesian = "Saya lebih memilih naik taksi daripada menunggu bus."
                    )
                ),
                noteId = "Perhatikan perbedaannya: 'I'd prefer TO drive' (pakai 'to'), sedangkan 'I'd rather drive' (TANPA 'to')."
            ),
            LessonSection(
                code = "C",
                heading = "I'd rather somebody did something",
                explanationId = "Ketika kita ingin ORANG LAIN melakukan (atau tidak melakukan) sesuatu sekarang atau nanti, gunakan pola 'I'd rather + subjek + V2 (past simple)'. Bentuknya lampau, tetapi maknanya adalah masa sekarang atau masa depan.",
                formulas = listOf(
                    "Positif  →  I'd rather + somebody + V2 (past)",
                    "Negatif  →  I'd rather + somebody + didn't + V1"
                ),
                examples = listOf(
                    LessonExample(
                        english = "'Who's going to drive?' 'I'd rather you drove.'",
                        indonesian = "'Siapa yang akan menyetir?' 'Saya lebih suka kamu yang menyetir.'"
                    ),
                    LessonExample(
                        english = "I'd rather you didn't tell anyone what I said.",
                        indonesian = "Saya lebih suka kamu tidak memberi tahu siapa pun apa yang saya katakan."
                    ),
                    LessonExample(
                        english = "Are you going to make dinner or would you rather I made it?",
                        indonesian = "Apakah kamu akan membuat makan malam atau kamu lebih suka saya yang membuatnya?"
                    ),
                    LessonExample(
                        english = "This is a private matter. I'd rather you didn't tell anybody else.",
                        indonesian = "Ini masalah pribadi. Saya lebih suka kamu tidak memberi tahu orang lain."
                    )
                ),
                noteId = "Jangan gunakan 'I'd rather you drive' atau 'I'd rather you don't tell'; dalam grammar standar wajib memakai past form ('drove', 'made', 'didn't tell')."
            )
        ),
        keyTakeaways = listOf(
            "prefer something TO something else / prefer doing X TO doing Y / prefer to do X RATHER THAN (do) Y.",
            "would prefer diikuti 'to + V1'; would rather diikuti V1 TANPA 'to'.",
            "Perbandingan dengan would rather memakai 'than' (I'd rather get a taxi than wait for a bus).",
            "I'd rather somebody DID something (atau didn't do) memakai bentuk past meskipun bermakna sekarang/nanti."
        )
    )

    val unit60 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 60,
        title = "Preposition (in/for/about etc.) + -ing",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 120–121 & kunci hlm. 348–349",
        summaryId = "Memahami aturan emas bahwa setiap kata kerja yang muncul tepat setelah preposisi (in, at, with, of, for, about, instead of, in spite of, before, after, by, without) wajib berakhiran -ing, termasuk kasus menjebak saat 'to' berfungsi sebagai preposisi (prefer ... to -ing, look forward to -ing).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Semua Preposisi + Verb-ing",
                explanationId = "Jika sebuah kata kerja langsung mengikuti kata depan (preposition) seperti in, at, with, of, for, about, instead of, atau in spite of, kata kerja tersebut WAJIB berbentuk -ing (gerund), tidak pernah 'to infinitive' atau kata kerja dasar.",
                formulas = listOf(
                    "preposition + V-ing   →   in / at / of / for / about / with + doing",
                    "instead of + V-ing   |   in spite of + V-ing"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Are you interested in working for us?",
                        indonesian = "Apakah kamu tertarik bekerja untuk kami?"
                    ),
                    LessonExample(
                        english = "I'm not good at learning languages.",
                        indonesian = "Saya tidak pandai mempelajari bahasa."
                    ),
                    LessonExample(
                        english = "Thanks very much for inviting me.",
                        indonesian = "Terima kasih banyak telah mengundang saya."
                    ),
                    LessonExample(
                        english = "Why don't you go out instead of sitting at home?",
                        indonesian = "Mengapa kamu tidak pergi keluar daripada duduk di rumah?"
                    ),
                    LessonExample(
                        english = "What are the advantages of having a car?",
                        indonesian = "Apa saja keuntungan memiliki mobil?"
                    ),
                    LessonExample(
                        english = "We went to a restaurant instead of eating at home.",
                        indonesian = "Kami pergi ke restoran daripada makan di rumah."
                    )
                ),
                noteId = "Aturan ini berlaku tanpa pengecualian: begitu ada preposisi lalu langsung diikuti kata kerja, ubah kata kerjanya ke bentuk -ing."
            ),
            LessonSection(
                code = "B",
                heading = "before -ing, after -ing, by -ing, without -ing",
                explanationId = "Kata before (= sebelum), after (= setelah), by (= dengan cara), dan without (= tanpa) juga diikuti kata kerja berakhiran -ing.",
                formulas = listOf(
                    "before / after + V-ing   →   urutan waktu",
                    "by + V-ing   →   menyatakan cara melakukan sesuatu",
                    "without + V-ing   →   menyatakan 'tanpa melakukan'"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Before going out, I phoned Sarah.",
                        indonesian = "Sebelum pergi keluar, saya menelepon Sarah."
                    ),
                    LessonExample(
                        english = "You can improve your English by reading more.",
                        indonesian = "Kamu bisa meningkatkan bahasa Inggrismu dengan lebih banyak membaca."
                    ),
                    LessonExample(
                        english = "We ran ten kilometres without stopping.",
                        indonesian = "Kami berlari sepuluh kilometer tanpa berhenti."
                    ),
                    LessonExample(
                        english = "We got into the exhibition without having to queue.",
                        indonesian = "Kami masuk ke pameran tanpa harus mengantre."
                    ),
                    LessonExample(
                        english = "You turn on the computer by pressing the button at the back.",
                        indonesian = "Kamu menyalakan komputer dengan menekan tombol di bagian belakang."
                    ),
                    LessonExample(
                        english = "Dan left the hotel without paying his bill.",
                        indonesian = "Dan meninggalkan hotel tanpa membayar tagihannya."
                    )
                ),
                noteId = "Untuk menjelaskan cara mengoperasikan sesuatu atau mencapai hasil, hampir selalu gunakan 'by + verb-ing'."
            ),
            LessonSection(
                code = "C",
                heading = "to + -ing (Saat 'to' Berfungsi sebagai Preposisi)",
                explanationId = "Waspada! Tidak semua kata 'to' adalah bagian dari 'to infinitive'. Pada frasa seperti 'prefer X to Y' dan 'look forward to', kata 'to' adalah preposisi sehingga wajib diikuti bentuk -ing (BUKAN V1).",
                formulas = listOf(
                    "prefer + -ing + TO + -ing   (BUKAN to + V1)",
                    "look forward TO + -ing   (✗ looking forward to go)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I prefer driving to travelling by train.",
                        indonesian = "Saya lebih suka menyetir daripada bepergian naik kereta."
                    ),
                    LessonExample(
                        english = "Are you looking forward to going on holiday?",
                        indonesian = "Apakah kamu menantikan pergi berlibur?"
                    ),
                    LessonExample(
                        english = "I'm not looking forward to going away.",
                        indonesian = "Saya tidak bersemangat/menantikan untuk pergi jauh."
                    )
                ),
                noteId = "Tes cepat: jika setelah 'to' kamu bisa menaruh kata benda (misalnya 'look forward to the weekend'), berarti 'to' adalah preposisi — jadi kata kerjanya wajib '-ing'!"
            )
        ),
        keyTakeaways = listOf(
            "Semua kata kerja tepat setelah preposisi (in, at, with, of, for, about, instead of, in spite of) wajib berbentuk -ing.",
            "Gunakan before -ing, after -ing, by -ing (cara), dan without -ing (tanpa).",
            "Saat 'to' adalah preposisi (seperti pada 'prefer ... to ...' dan 'look forward to ...'), wajib diikuti -ing."
        )
    )
}
