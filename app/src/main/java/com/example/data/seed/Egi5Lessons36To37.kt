package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons36To37 {

    val unit36 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 36,
        title = "would",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 72–73 & kunci hlm. 343",
        summaryId = "Menggunakan would ('d) / wouldn't untuk membayangkan situasi yang tidak nyata (serta would have + V3 untuk masa lampau), sebagai bentuk lampau dari will/won't dan penolakan di masa lalu, serta untuk kebiasaan berulang di masa lampau (mirip used to).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "would ('d) / wouldn't dan would have (done) — Situasi Tidak Nyata",
                explanationId = "Gunakan would ('d) atau wouldn't ketika membayangkan suatu situasi atau tindakan yang tidak nyata di masa sekarang atau masa depan. Untuk membayangkan kejadian masa lampau yang sebenarnya TIDAK terjadi, gunakan would have + V3 ('d have + V3).",
                formulas = listOf(
                    "Sekarang / depan (tidak nyata)  →  S + would ('d) / wouldn't + V1",
                    "Masa lampau (tidak terjadi)  →  S + would ('d) have + V3"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It would be nice to buy a new car, but we can't afford it.",
                        indonesian = "Akan menyenangkan sekali membeli mobil baru, tetapi kami tidak mampu membelinya."
                    ),
                    LessonExample(
                        english = "I'd love to live by the sea.",
                        indonesian = "Saya sangat ingin tinggal di tepi laut."
                    ),
                    LessonExample(
                        english = "They helped us a lot. I don't know what we'd have done without their help.",
                        indonesian = "Mereka banyak membantu kami. Saya tidak tahu apa yang akan kami lakukan tanpa bantuan mereka."
                    ),
                    LessonExample(
                        english = "It's a shame you didn't see the film. You would have liked it.",
                        indonesian = "Sayang sekali kamu tidak menonton film itu. Kamu pasti akan menyukainya."
                    ),
                    LessonExample(
                        english = "Shall I apply for the job or not? What would you do in my position?",
                        indonesian = "Apakah saya sebaiknya melamar pekerjaan itu atau tidak? Apa yang akan kamu lakukan jika di posisi saya?"
                    ),
                    LessonExample(
                        english = "We took a taxi home last night, but got stuck in the traffic. It would have been quicker to walk.",
                        indonesian = "Kami naik taksi pulang tadi malam, tetapi terjebak macet. Akan lebih cepat jika berjalan kaki."
                    )
                ),
                noteId = "Perhatikan singkatan: 'we'd have done' = 'we would have done'."
            ),
            LessonSection(
                code = "B",
                heading = "would / wouldn't sebagai Bentuk Lampau will / won't & Penolakan Masa Lalu",
                explanationId = "Gunakan would/wouldn't sebagai bentuk lampau dari will/won't (misalnya setelah said, promised). Selain itu, wouldn't juga bermakna MENOLAK melakukan sesuatu (atau benda yang tidak mau bekerja) di masa lalu.",
                formulas = listOf(
                    "Kalimat tak langsung lampau  →  said / promised + (that) + S + would / wouldn't + V1",
                    "Menolak di masa lalu  →  S + wouldn't + V1  (he wouldn't listen / the car wouldn't start)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Tom said he'd call me on Sunday.",
                        indonesian = "Tom mengatakan dia akan menelepon saya pada hari Minggu."
                    ),
                    LessonExample(
                        english = "Amy promised that she wouldn't be late.",
                        indonesian = "Amy berjanji bahwa dia tidak akan terlambat."
                    ),
                    LessonExample(
                        english = "I tried to warn him, but he wouldn't listen to me.",
                        indonesian = "Saya mencoba memperingatkannya, tetapi dia tidak mau mendengarkan saya."
                    ),
                    LessonExample(
                        english = "The car wouldn't start.",
                        indonesian = "Mobilnya tidak mau menyala."
                    ),
                    LessonExample(
                        english = "She promised she wouldn't be late.",
                        indonesian = "Dia berjanji tidak akan terlambat."
                    ),
                    LessonExample(
                        english = "Martina insisted on carrying all her luggage. She wouldn't let me help her.",
                        indonesian = "Martina bersikeras membawa semua barang bawaannya sendiri. Dia tidak mau membiarkan saya membantunya."
                    )
                ),
                noteId = "Contoh kunci hlm. 73 & 343: 'She wouldn't let me help her.' menegaskan penolakan Martina di masa lalu."
            ),
            LessonSection(
                code = "C",
                heading = "would untuk Kebiasaan Berulang di Masa Lampau (Mirip used to)",
                explanationId = "Gunakan would + V1 untuk menceritakan tindakan atau kebiasaan yang terjadi berulang kali di masa lampau, mirip dengan used to.",
                formulas = listOf(
                    "Kebiasaan lampau berulang  →  Whenever + past simple, S + would + V1"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Whenever Richard was angry, he would walk out of the room.",
                        indonesian = "Setiap kali Richard marah, dia biasanya berjalan keluar dari ruangan."
                    )
                ),
                noteId = "Di sini 'would walk out' menceritakan kebiasaan berulang di masa lalu (bukan situasi pengandaian)."
            )
        ),
        keyTakeaways = listOf(
            "would / wouldn't = membayangkan situasi tidak nyata sekarang/depan; would have + V3 = membayangkan kejadian masa lampau yang tidak terjadi.",
            "would / wouldn't = bentuk lampau dari will / won't (said he'd call / promised she wouldn't be late).",
            "wouldn't = menolak melakukan sesuatu di masa lalu (he wouldn't listen / the car wouldn't start).",
            "would juga dipakai untuk kebiasaan berulang di masa lalu, mirip used to (Whenever Richard was angry, he would walk out)."
        )
    )

    val unit37 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 37,
        title = "can/could/would you ... ? etc. (Requests, offers, permission and invitations)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 74–75 & kunci hlm. 343",
        summaryId = "Menggunakan can, could, may, would you like, Do you mind if, Is it all right if, dan I'd like secara tepat dan sopan untuk meminta bantuan, meminta barang, meminta izin, menawarkan sesuatu, serta mengundang seseorang.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Meminta Orang Melakukan Sesuatu (Requests)",
                explanationId = "Gunakan Can you ... ?, Could you ... ?, atau Do you think you could ... ? untuk meminta orang lain melakukan sesuatu dengan sopan. Bisa juga memakai Would you ... ?.",
                formulas = listOf(
                    "Can / Could / Would you + V1 ... ?",
                    "Do you think you could + V1 ... ?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Can you wait a moment, please?",
                        indonesian = "Bisakah Anda menunggu sebentar?"
                    ),
                    LessonExample(
                        english = "Could you wait a moment, please?",
                        indonesian = "Dapatkah Anda menunggu sebentar?"
                    ),
                    LessonExample(
                        english = "Do you think you could take me to the airport?",
                        indonesian = "Apakah menurutmu kamu bisa mengantarku ke bandara?"
                    ),
                    LessonExample(
                        english = "Can you turn the music down, please? (= Could you turn the music down, please?)",
                        indonesian = "Tolong kecilkan volume musiknya, ya?"
                    )
                ),
                noteId = "'Could you ...?' terdengar sedikit lebih sopan daripada 'Can you ...?'."
            ),
            LessonSection(
                code = "B",
                heading = "Meminta Barang (Asking for Things)",
                explanationId = "Untuk meminta barang (misalnya di toko atau restoran), gunakan Can I have ... ?, Can I get ... ?, Could we have ... ?, atau May I have ... ? (lebih formal).",
                formulas = listOf(
                    "Can I have / Can I get / Could we have / May I have + noun, please?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Can I have these postcards, please?",
                        indonesian = "Boleh saya minta kartu pos ini?"
                    ),
                    LessonExample(
                        english = "May I have these postcards, please?",
                        indonesian = "Bolehkah saya meminta kartu pos ini?"
                    ),
                    LessonExample(
                        english = "Can we have the bill, please? (= Could we have the bill, please?)",
                        indonesian = "Boleh kami minta tagihannya?"
                    )
                ),
                noteId = "Di restoran atau kafe, frasa 'Can/Could I/we have the bill, please?' sangat umum dan sopan."
            ),
            LessonSection(
                code = "C",
                heading = "Meminta Izin (Asking for Permission)",
                explanationId = "Gunakan Can I ... ?, Could I ... ?, May I ... ?, Do you mind if I ... ?, atau Is it all right if I ... ? untuk meminta izin melakukan sesuatu.",
                formulas = listOf(
                    "Can / Could / May I + V1 ... ?",
                    "Do you mind if I + present simple ... ?",
                    "Is it all right if I + present simple ... ?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Hello, can I speak to Steve, please?",
                        indonesian = "Halo, boleh saya berbicara dengan Steve?"
                    ),
                    LessonExample(
                        english = "Could I use your phone charger?",
                        indonesian = "Bolehkah saya memakai pengisi daya ponselmu?"
                    ),
                    LessonExample(
                        english = "May I ask you a question?",
                        indonesian = "Bolehkah saya mengajukan pertanyaan kepadamu?"
                    ),
                    LessonExample(
                        english = "Do you mind if I use your phone charger?",
                        indonesian = "Apakah kamu keberatan jika saya memakai pengisi daya ponselmu?"
                    ),
                    LessonExample(
                        english = "Is it all right if I sit here?",
                        indonesian = "Apakah tidak apa-apa jika saya duduk di sini?"
                    ),
                    LessonExample(
                        english = "Do you mind if I join you?",
                        indonesian = "Apakah kamu keberatan jika saya bergabung denganmu?"
                    )
                ),
                noteId = "Ingat: setelah 'Do you mind if I ...', gunakan kata kerja present simple ('use', 'join'), dan jawaban 'No, go ahead!' berarti tidak keberatan (diizinkan)."
            ),
            LessonSection(
                code = "D",
                heading = "Menawarkan, Mengundang, dan Menyatakan Keinginan (Offers, Invitations & I'd like)",
                explanationId = "Gunakan Can I help you? / Can I give you a lift? untuk menawarkan bantuan. Untuk menawarkan barang atau mengundang, gunakan Would you like ... ? (JANGAN pakai Do you like). Untuk menyatakan keinginan secara sopan, gunakan I'd like (= I would like).",
                formulas = listOf(
                    "Menawarkan bantuan  →  Can I + V1 ... ?",
                    "Menawarkan barang / mengundang  →  Would you like + noun / to + V1 ... ?  (✗ Do you like)",
                    "Keinginan sopan  →  I'd like + noun / to + V1, please."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Can I help you?",
                        indonesian = "Ada yang bisa saya bantu?"
                    ),
                    LessonExample(
                        english = "Can I give you a lift?",
                        indonesian = "Boleh saya beri kamu tumpangan?"
                    ),
                    LessonExample(
                        english = "Would you like some coffee?",
                        indonesian = "Apakah kamu mau kopi?"
                    ),
                    LessonExample(
                        english = "Would you like ice in your drink?",
                        indonesian = "Apakah kamu mau es di minumanmu?"
                    ),
                    LessonExample(
                        english = "Would you like to eat with us tonight?",
                        indonesian = "Apakah kamu mau makan bersama kami malam ini?"
                    ),
                    LessonExample(
                        english = "Would you like to come to a concert tomorrow night?",
                        indonesian = "Apakah kamu mau datang ke konser besok malam?"
                    ),
                    LessonExample(
                        english = "I'd like some information about hotels, please.",
                        indonesian = "Saya ingin meminta beberapa informasi tentang hotel."
                    ),
                    LessonExample(
                        english = "I'd like a chicken salad, please.",
                        indonesian = "Saya pesan salad ayam, ya."
                    )
                ),
                noteId = "Beda penting: 'Do you like coffee?' (menanyakan selera umum) vs 'Would you like some coffee?' (menawarkan kopi sekarang)."
            )
        ),
        keyTakeaways = listOf(
            "Meminta bantuan: Can/Could you ... ? atau Do you think you could ... ?",
            "Meminta barang: Can/Could I/we have ... ?, Can I get ... ?, atau May I have ... ?",
            "Meminta izin: Can/Could/May I ... ?, Do you mind if I ... ?, atau Is it all right if I ... ?",
            "Menawarkan/mengundang: Can I ... ? dan Would you like ... ? (bukan Do you like). Keinginan sopan: I'd like ..."
        )
    )
}
