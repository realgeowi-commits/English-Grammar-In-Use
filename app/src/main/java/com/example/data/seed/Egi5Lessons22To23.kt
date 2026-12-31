package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons22To23 {

    val unit22 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 22,
        title = "will and shall 2",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 44–45",
        summaryId = "Memakai will ('ll) / won't untuk memprediksi atau menyatakan keyakinan tentang masa depan (bukan rencana yang sudah diatur), mengenali frasa seperti probably/I think/I hope, memakai will untuk kondisi saat ini, serta memahami aturan shall / shan't untuk subjek I dan we.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Prediksi Masa Depan vs Rencana yang Sudah Diatur",
                explanationId = "Jangan gunakan will untuk hal yang SUDAH Anda atur atau putuskan sebelumnya (gunakan present continuous: Lisa is working next week, bukan Lisa will work). Gunakan will ketika Anda memprediksi atau mengatakan apa yang Anda ketahui atau yakini akan terjadi di masa depan.",
                formulas = listOf(
                    "Rencana sudah diatur (✗ will)  →  Lisa is working next week.",
                    "Prediksi / keyakinan  →  S + will ('ll) / won't + infinitive",
                    "Bandingkan: I think James is going to the party. (sudah memutuskan pergi)",
                    "vs I think James will go to the party. (prediksi bahwa dia akan memutuskan pergi)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Lisa is working next week. (bukan Lisa will work)",
                        indonesian = "Lisa bekerja minggu depan. (Sudah dijadwalkan/diatur sebelumnya.)"
                    ),
                    LessonExample(
                        english = "Do you think Kate will pass the exam? Yes, she'll pass easily.",
                        indonesian = "Menurutmu apakah Kate akan lulus ujian? Ya, dia akan lulus dengan mudah."
                    ),
                    LessonExample(
                        english = "When they return, they'll find a lot of changes here.",
                        indonesian = "Ketika mereka kembali, mereka akan menemukan banyak perubahan di sini."
                    ),
                    LessonExample(
                        english = "Lisa isn't free on Saturday. She's working.",
                        indonesian = "Lisa tidak luang hari Sabtu. Dia bekerja."
                    ),
                    LessonExample(
                        english = "I've got some incredible news! You won't believe it.",
                        indonesian = "Saya punya berita yang luar biasa! Kamu tidak akan mempercayainya."
                    )
                ),
                noteId = "Contoh latihan hlm. 45 & 340: 'Can you wait for me? I won't be long.' • 'There's no point in asking Amanda for advice. She won't know what to do.' • 'It was an amazing experience. I'll never forget it.'"
            ),
            LessonSection(
                code = "B",
                heading = "will ('ll) dengan probably, I'm sure, I think, I wonder & Bentuk Present setelah I hope",
                explanationId = "Kita sering memakai will bersama kata/frasa seperti probably, I'm sure, I think, I don't think, dan I wonder untuk menyatakan perkiraan atau opini tentang masa depan. Namun setelah I hope, umumnya kita menggunakan bentuk present (bukan will), walaupun artinya mengacu ke masa depan.",
                formulas = listOf(
                    "I'll probably ...  /  I'm sure S + will ...  /  I think S + will ...",
                    "I don't think S + will ...  (bukan I think ... won't)",
                    "I wonder what/who/where ... + will ...",
                    "I hope + present simple  →  I hope Kate passes ...  /  I hope it doesn't rain ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'll probably be home late tonight.",
                        indonesian = "Saya kemungkinan akan pulang larut malam ini."
                    ),
                    LessonExample(
                        english = "I don't think the exam will be very difficult.",
                        indonesian = "Menurut saya ujiannya tidak akan terlalu sulit."
                    ),
                    LessonExample(
                        english = "Don't worry about your exam. I'm sure you'll pass.",
                        indonesian = "Jangan khawatir tentang ujianmu. Saya yakin kamu akan lulus."
                    ),
                    LessonExample(
                        english = "Do you think it will rain?",
                        indonesian = "Menurutmu apakah akan turun hujan?"
                    ),
                    LessonExample(
                        english = "I hope Kate passes the driving test.",
                        indonesian = "Saya harap Kate lulus ujian mengemudi."
                    ),
                    LessonExample(
                        english = "I hope it doesn't rain tomorrow.",
                        indonesian = "Saya harap besok tidak turun hujan."
                    )
                ),
                noteId = "Catatan penting: gunakan 'I don't think ... will' (lebih alami daripada 'I think ... won't'). Setelah 'I hope', bentuk present lebih umum digunakan ('I hope Kate passes' / 'I hope it doesn't rain')."
            ),
            LessonSection(
                code = "C",
                heading = "will untuk Membicarakan Kondisi Saat Ini",
                explanationId = "Terkadang will dipakai bukan untuk masa depan, melainkan untuk menyatakan apa yang kita yakini atau perkirakan sedang terjadi/berlaku pada saat ini.",
                formulas = listOf(
                    "Don't phone Amy now. She'll be busy. (= I'm sure she is busy now)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Don't phone Amy now. She'll be busy.",
                        indonesian = "Jangan menelepon Amy sekarang. Dia pasti sedang sibuk."
                    ),
                    LessonExample(
                        english = "You can try calling them, though they'll probably be at lunch right now.",
                        indonesian = "Kamu bisa coba menelepon mereka, meskipun mereka mungkin sedang makan siang sekarang."
                    )
                ),
                noteId = "Di sini 'll / will bermakna keyakinan atau asumsi logis tentang keadaan saat ini."
            ),
            LessonSection(
                code = "D",
                heading = "Penggunaan shall dan shan't",
                explanationId = "Dalam bahasa Inggris modern, shall umumnya hanya digunakan dengan subjek I dan we dalam kalimat pernyataan (agak formal). Bentuk negatifnya adalah shall not atau shan't. Jangan pernah memakai shall untuk subjek he, she, it, you, atau they.",
                formulas = listOf(
                    "I / we + shall (atau will / 'll) + infinitive",
                    "(−) I / we + shall not (shan't) + infinitive",
                    "✗ She shall be very angry.  →  ✓ She will be very angry."
                ),
                examples = listOf(
                    LessonExample(
                        english = "I shall be late this evening. (atau I will / I'll be late)",
                        indonesian = "Saya akan terlambat sore/malam ini."
                    ),
                    LessonExample(
                        english = "We shall probably go to France in June.",
                        indonesian = "Kami kemungkinan akan pergi ke Prancis pada bulan Juni."
                    ),
                    LessonExample(
                        english = "I shan't be here tomorrow. (atau I won't be here tomorrow)",
                        indonesian = "Saya tidak akan berada di sini besok."
                    ),
                    LessonExample(
                        english = "She will be very angry. (bukan She shall)",
                        indonesian = "Dia akan sangat marah."
                    )
                ),
                noteId = "Dalam percakapan sehari-hari, I'll / we'll dan I won't / we won't jauh lebih umum dipakai daripada shall / shan't."
            )
        ),
        keyTakeaways = listOf(
            "Jangan pakai will untuk rencana/jadwal yang sudah diatur sebelumnya — gunakan present continuous (Lisa is working next week).",
            "Gunakan will untuk prediksi atau keyakinan masa depan, sering bersama probably, I'm sure, I think, I don't think, I wonder.",
            "Setelah I hope, umumnya pakai bentuk present simple (I hope Kate passes / I hope it doesn't rain tomorrow).",
            "will dapat dipakai untuk memperkirakan kondisi saat ini (Don't phone Amy now. She'll be busy.).",
            "shall / shan't hanya dipakai dengan subjek I dan we; jangan dipakai untuk he/she/it/you/they."
        )
    )

    val unit23 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 23,
        title = "I will and I'm going to",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 46–47",
        summaryId = "Membedakan will (keputusan baru yang dibuat saat berbicara) vs be going to (keputusan/niat yang sudah dibuat sebelumnya), serta membedakan prediksi berdasarkan opini (will) vs prediksi berdasarkan situasi/bukti jelas saat ini (be going to).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Keputusan Baru Saat Berbicara (will) vs Keputusan Sebelumnya (going to)",
                explanationId = "Gunakan will ('ll) ketika Anda memutuskan melakukan sesuatu tepat pada saat berbicara (keputusan baru/spontan). Gunakan be going to ketika Anda SUDAH memutuskan sebelumnya dan sekarang menceritakan rencana/niat Anda.",
                formulas = listOf(
                    "Keputusan baru saat berbicara  →  S + will ('ll) + infinitive",
                    "Sudah diputuskan sebelumnya  →  S + am/is/are + going to + infinitive"
                ),
                examples = listOf(
                    LessonExample(
                        english = "'Let's have a party.' 'That's a great idea. We'll invite lots of people.'",
                        indonesian = "'Ayo adakan pesta.' 'Ide bagus. Kita akan mengundang banyak orang.' (Baru diputuskan sekarang.)"
                    ),
                    LessonExample(
                        english = "Sue and I have decided to have a party. We're going to invite lots of people.",
                        indonesian = "Sue dan saya sudah memutuskan untuk mengadakan pesta. Kami akan mengundang banyak orang. (Sudah diputuskan sebelumnya.)"
                    ),
                    LessonExample(
                        english = "'Gary has been trying to contact you.' 'Has he? OK, I'll call him.'",
                        indonesian = "'Gary sudah mencoba menghubungimu.' 'Oh ya? Baik, saya akan meneleponnya.' (Baru tahu sekarang.)"
                    ),
                    LessonExample(
                        english = "'Gary has been trying to contact you.' 'Yes, I know. I'm going to call him.'",
                        indonesian = "'Gary sudah mencoba menghubungimu.' 'Ya, saya tahu. Saya memang akan meneleponnya.' (Sudah tahu dan berniat sebelumnya.)"
                    ),
                    LessonExample(
                        english = "'Anna is in hospital.' 'Really? I didn't know. I'll go and visit her.'",
                        indonesian = "'Anna dirawat di rumah sakit.' 'Benarkah? Saya tidak tahu. Saya akan pergi menjenguknya.'"
                    ),
                    LessonExample(
                        english = "'Anna is in hospital.' 'Yes, I know. I'm going to visit her this evening.'",
                        indonesian = "'Anna dirawat di rumah sakit.' 'Ya, saya tahu. Saya akan menjenguknya malam ini.'"
                    )
                ),
                noteId = "Kunci cepat: ada petunjuk 'Oh, I didn't know / Really? / Wait a second / I completely forgot' → will. Ada petunjuk 'Yes, I know / I've decided' → going to."
            ),
            LessonSection(
                code = "B",
                heading = "Membandingkan Prediksi: will vs be going to",
                explanationId = "Untuk memprediksi masa depan, kita sering dapat memakai will atau going to. Namun gunakan will ketika memprediksi berdasarkan pendapat/perkiraan pribadi, dan gunakan be going to ketika situasi SAAT INI menunjukkan bukti yang jelas bahwa sesuatu akan segera terjadi.",
                formulas = listOf(
                    "Opini / perkiraan pribadi  →  I think + S + will + infinitive",
                    "Ada bukti jelas sekarang  →  S + am/is/are + going to + infinitive"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I think the weather will be nice later.",
                        indonesian = "Saya rasa cuacanya akan cerah nanti. (Perkiraan/opini.)"
                    ),
                    LessonExample(
                        english = "Dan will probably arrive at about 8 o'clock.",
                        indonesian = "Dan kemungkinan akan tiba sekitar pukul 8."
                    ),
                    LessonExample(
                        english = "Look at those black clouds! It's going to rain.",
                        indonesian = "Lihat awan hitam itu! Akan turun hujan. (Ada bukti visual jelas sekarang.)"
                    ),
                    LessonExample(
                        english = "I feel terrible. I think I'm going to be sick.",
                        indonesian = "Saya merasa sangat tidak enak badan. Sepertinya saya akan muntah. (Gejala terasa sekarang.)"
                    )
                ),
                noteId = "Pada banyak prediksi netral tanpa bukti fisik mendesak, kedua bentuk dapat digunakan: 'I think the weather will be nice' atau 'I think the weather is going to be nice'."
            ),
            LessonSection(
                code = "C",
                heading = "Penerapan dalam Percakapan Sehari-hari (Latihan hlm. 47 & 340)",
                explanationId = "Perhatikan bagaimana konteks dialog menentukan apakah pembicara baru mengambil keputusan (will) atau sudah menyiapkan rencana (going to).",
                formulas = listOf(
                    "Menolong langsung: 'I haven't got any money.' → 'I'll lend you some.'",
                    "Menjelaskan tujuan tindakan: 'Why are you turning on the TV?' → 'I'm going to watch the news.'"
                ),
                examples = listOf(
                    LessonExample(
                        english = "'I've got a headache.' 'Have you? Wait a second and I'll get an aspirin for you.'",
                        indonesian = "'Saya sakit kepala.' 'Oh ya? Tunggu sebentar, biar saya ambilkan aspirin untukmu.'"
                    ),
                    LessonExample(
                        english = "'Why are you turning on the TV?' 'I'm going to watch the news.'",
                        indonesian = "'Kenapa kamu menyalakan TV?' 'Saya mau menonton berita.'"
                    ),
                    LessonExample(
                        english = "'Oh, I've just realised. I haven't got any money.' 'Don't worry. I'll lend you some.'",
                        indonesian = "'Oh, saya baru sadar. Saya tidak punya uang.' 'Jangan khawatir. Saya akan meminjamimu.'"
                    ),
                    LessonExample(
                        english = "'I've decided to repaint this room.' 'Oh, have you? What colour are you going to paint it?'",
                        indonesian = "'Saya sudah memutuskan untuk mengecat ulang ruangan ini.' 'Oh ya? Warna apa yang akan kamu gunakan?'"
                    ),
                    LessonExample(
                        english = "'Did you post that letter for me?' 'Oh, I'm sorry. I completely forgot. I'll do it now.'",
                        indonesian = "'Apakah kamu sudah mengirim surat itu untukku?' 'Oh, maaf. Saya benar-benar lupa. Saya akan melakukannya sekarang.'"
                    )
                ),
                noteId = "Menanyakan rencana yang sudah diputuskan orang lain juga menggunakan going to: 'What colour are you going to paint it?'"
            )
        ),
        keyTakeaways = listOf(
            "will ('ll) = keputusan baru tepat saat berbicara (respon spontan, menawarkan bantuan, lupa lalu langsung melakukan).",
            "be going to = niat atau keputusan yang sudah dibuat sebelum berbicara (Yes, I know / I've decided).",
            "Gunakan be going to saat ada bukti jelas sekarang (Look at those black clouds! It's going to rain.).",
            "Gunakan will untuk prediksi berdasarkan pendapat atau keyakinan pribadi (I think it will be nice / Dan will probably arrive at 8)."
        )
    )
}
