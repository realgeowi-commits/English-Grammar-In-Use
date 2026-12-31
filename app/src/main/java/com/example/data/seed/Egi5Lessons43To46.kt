package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons43To46 {

    val unit43 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 43,
        title = "Passive 2 (be done / been done / being done)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 86–87 & kunci hlm. 345",
        summaryId = "Membentuk kalimat pasif dalam berbagai tenses dan struktur modal: infinitive passive ((to) be + V3), perfect infinitive passive ((to) have been + V3), present/past perfect passive (have/has/had been + V3), serta present/past continuous passive (am/is/are/was/were being + V3).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Infinitive Passive: (to) be + past participle (V3)",
                explanationId = "Setelah kata kerja modal (will, must, can, should, might) dan bentuk 'to + infinitive' (seperti going to, have to, want to), bentuk pasifnya adalah '(to) be + V3'.",
                formulas = listOf(
                    "Aktif  →  modal + V1  /  to + V1",
                    "Pasif  →  will / must / can / should + be + V3",
                    "Pasif dengan 'to'  →  is going to / has to / wants to + be + V3"
                ),
                examples = listOf(
                    LessonExample(
                        english = "This room will be cleaned later.",
                        indonesian = "Ruangan ini akan dibersihkan nanti."
                    ),
                    LessonExample(
                        english = "Something must be done before it's too late.",
                        indonesian = "Sesuatu harus dilakukan sebelum terlambat."
                    ),
                    LessonExample(
                        english = "A new supermarket is going to be built next year.",
                        indonesian = "Sebuah supermarket baru akan dibangun tahun depan."
                    ),
                    LessonExample(
                        english = "The situation is serious. Nobody wants to be left behind.",
                        indonesian = "Situasinya serius. Tidak ada yang mau ditinggalkan."
                    )
                ),
                noteId = "Ingat selalu memasang kata 'be' di antara modal/to dan past participle (V3): 'must be done', bukan 'must done'."
            ),
            LessonSection(
                code = "B",
                heading = "Perfect Infinitive Passive: (to) have been + V3",
                explanationId = "Untuk membicarakan tindakan pasif yang seharusnya/mungkin sudah terjadi di masa lampau, gunakan '(to) have been + past participle (V3)' setelah modal seperti should, might, could, must, atau would.",
                formulas = listOf(
                    "Aktif  →  modal + have + V3",
                    "Pasif  →  should / might / could / must / would + have been + V3"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The room should have been cleaned.",
                        indonesian = "Ruangan itu seharusnya sudah dibersihkan."
                    ),
                    LessonExample(
                        english = "It might have been sent to the wrong address.",
                        indonesian = "Barang/surat itu mungkin telah dikirim ke alamat yang salah."
                    ),
                    LessonExample(
                        english = "This road is in bad condition. It should have been repaired a long time ago.",
                        indonesian = "Jalan ini dalam kondisi buruk. Seharusnya jalan ini sudah diperbaiki sejak lama."
                    )
                ),
                noteId = "Contoh latihan hlm. 87 & 345: 'This road is in bad condition. It should have been repaired a long time ago.' — 'should have been + V3' menyatakan hal yang seharusnya dilakukan tetapi tidak dilakukan."
            ),
            LessonSection(
                code = "C",
                heading = "Present Perfect & Past Perfect Passive (been + V3)",
                explanationId = "Gunakan 'have / has been + V3' untuk present perfect passive (sudah terjadi dan relevan sekarang) dan 'had been + V3' untuk past perfect passive (sudah selesai sebelum kejadian lampau lain).",
                formulas = listOf(
                    "Present perfect passive  →  have / has + been + V3",
                    "Past perfect passive  →  had + been + V3"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The room has been cleaned.",
                        indonesian = "Ruangan itu sudah dibersihkan."
                    ),
                    LessonExample(
                        english = "Have you ever been bitten by a dog?",
                        indonesian = "Apakah kamu pernah digigit anjing?"
                    ),
                    LessonExample(
                        english = "The vegetables didn't taste good. They had been cooked too long.",
                        indonesian = "Sayurannya tidak enak. Sayuran itu telah dimasak terlalu lama."
                    ),
                    LessonExample(
                        english = "My bike has disappeared. It's been stolen!",
                        indonesian = "Sepeda saya hilang. Sepeda itu telah dicuri!"
                    ),
                    LessonExample(
                        english = "The date of the meeting has been changed.",
                        indonesian = "Tanggal rapatnya telah diubah."
                    )
                ),
                noteId = "Perhatikan singkatan: 'It's been stolen' = 'It has been stolen' (BUKAN 'It is been')."
            ),
            LessonSection(
                code = "D",
                heading = "Present & Past Continuous Passive (being + V3)",
                explanationId = "Untuk tindakan pasif yang SEDANG berlangsung sekarang atau sedang berlangsung di suatu waktu lampau, gunakan 'am/is/are being + V3' atau 'was/were being + V3'.",
                formulas = listOf(
                    "Present continuous passive  →  am / is / are + being + V3",
                    "Past continuous passive  →  was / were + being + V3"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The room is being cleaned at the moment.",
                        indonesian = "Ruangan itu sedang dibersihkan saat ini."
                    ),
                    LessonExample(
                        english = "A new bridge is being built across the river.",
                        indonesian = "Sebuah jembatan baru sedang dibangun menyeberangi sungai."
                    ),
                    LessonExample(
                        english = "There's somebody behind us. I think we're being followed.",
                        indonesian = "Ada seseorang di belakang kita. Saya rasa kita sedang diikuti."
                    ),
                    LessonExample(
                        english = "The office was being painted when I arrived.",
                        indonesian = "Kantornya sedang dicat ketika saya tiba."
                    )
                ),
                noteId = "Jangan tertukar antara 'been' (perfect: has been cleaned) dan 'being' (continuous: is being cleaned)."
            )
        ),
        keyTakeaways = listOf(
            "Infinitive passive: (to) be + V3 — dipakai setelah will, must, can, going to, dll.",
            "Perfect infinitive passive: (to) have been + V3 — mis. should have been repaired, might have been sent.",
            "Present/Past perfect passive: have/has been + V3 dan had been + V3.",
            "Present/Past continuous passive: am/is/are being + V3 dan was/were being + V3."
        )
    )

    val unit44 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 44,
        title = "Passive 3",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 88–89 & kunci hlm. 345",
        summaryId = "Memahami kalimat pasif dari kata kerja berobjek ganda (give, offer, show, tell, ask, pay), bentuk pasif -ing (being + V3), penggunaan wajib 'I was born', serta perbedaan pasif informal 'get' (untuk kejadian) vs 'be' (untuk keadaan) dan ungkapan 'get' non-pasif.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Kata Kerja dengan Dua Objek (give, ask, offer, pay, show, tell)",
                explanationId = "Beberapa kata kerja seperti give, ask, offer, pay, show, dan tell dapat memiliki dua objek (orang dan benda). Dalam kalimat pasif, jauh lebih umum memulai kalimat dengan ORANGNYA sebagai subjek.",
                formulas = listOf(
                    "Aktif  →  Somebody gave me this watch.",
                    "Pasif (lebih umum)  →  I was given this watch.",
                    "Pasif (alternatif)  →  This watch was given to me."
                ),
                examples = listOf(
                    LessonExample(
                        english = "I was given this watch by my grandfather.",
                        indonesian = "Saya diberi jam tangan ini oleh kakek saya."
                    ),
                    LessonExample(
                        english = "I've been offered the job, but I don't think I'll accept it.",
                        indonesian = "Saya telah ditawari pekerjaan itu, tetapi saya rasa saya tidak akan menerimanya."
                    ),
                    LessonExample(
                        english = "You will be given plenty of time to decide.",
                        indonesian = "Kamu akan diberi banyak waktu untuk memutuskan."
                    ),
                    LessonExample(
                        english = "Amy was given a present by her colleagues.",
                        indonesian = "Amy diberi sebuah hadiah oleh rekan-rekan kerjanya."
                    )
                ),
                noteId = "Contoh latihan hlm. 89 & 345: 'Amy was given a present by her colleagues.' — mulai dengan nama orang (Amy) agar terdengar lebih alami."
            ),
            LessonSection(
                code = "B",
                heading = "Bentuk Pasif -ing: being + past participle (V3)",
                explanationId = "Setelah kata kerja atau preposisi yang diikuti bentuk -ing (like, hate, avoid, without, instead of, dll.), bentuk pasifnya adalah 'being + past participle (V3)'.",
                formulas = listOf(
                    "Aktif -ing  →  telling / keeping / seeing",
                    "Pasif -ing  →  being told / being kept / being seen / being invited / being bitten"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I don't like being told what to do.",
                        indonesian = "Saya tidak suka disuruh apa yang harus dilakukan."
                    ),
                    LessonExample(
                        english = "Steve hates being kept waiting.",
                        indonesian = "Steve benci dibiarkan menunggu."
                    ),
                    LessonExample(
                        english = "We climbed over the wall without being seen.",
                        indonesian = "Kami memanjat tembok tanpa terlihat."
                    ),
                    LessonExample(
                        english = "We went to the wedding without being invited.",
                        indonesian = "Kami pergi ke pesta pernikahan itu tanpa diundang."
                    ),
                    LessonExample(
                        english = "How do you avoid being bitten by mosquitoes?",
                        indonesian = "Bagaimana cara menghindari gigitan nyamuk?"
                    )
                ),
                noteId = "Contoh latihan hlm. 89 & 345: 'without being invited' dan 'avoid being bitten by mosquitoes'."
            ),
            LessonSection(
                code = "C",
                heading = "I was born ...",
                explanationId = "'Be born' selalu berupa ungkapan pasif. Karena kelahiran terjadi di masa lampau, gunakan 'was born / were born' (BUKAN 'am born').",
                formulas = listOf(
                    "Pernyataan  →  S + was / were born in (tempat/tahun)",
                    "Pertanyaan  →  Where were you born?  /  Which year were you born in?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I was born in Chicago.",
                        indonesian = "Saya lahir di Chicago."
                    ),
                    LessonExample(
                        english = "Where were you born?",
                        indonesian = "Di mana kamu dilahirkan?"
                    ),
                    LessonExample(
                        english = "Which year were you born in?",
                        indonesian = "Tahun berapa kamu lahir?"
                    )
                ),
                noteId = "Jangan katakan 'I am born in 2000' — selalu gunakan bentuk lampau 'I was born in 2000'."
            ),
            LessonSection(
                code = "D",
                heading = "Pasif Informal dengan 'get' vs Ungkapan Non-Pasif 'get'",
                explanationId = "Dalam bahasa Inggris lisan/informal, 'get + V3' dapat menggantikan 'be + V3' untuk KEJADIAN atau sesuatu yang terjadi secara tiba-tiba (nobody got hurt, get invited, get offered, got stung). Jangan pakai 'get' untuk keadaan tetap (katakan 'Jessica is liked by everybody', bukan 'gets liked'). Hati-hati juga dengan ungkapan 'get' non-pasif seperti get married, get divorced, get lost, get dressed, get changed.",
                formulas = listOf(
                    "Pasif kejadian (informal)  →  get + V3  (got hurt, got invited, got stung)",
                    "✗ Keadaan tetap  →  Jessica gets liked  (✓ Jessica is liked by everybody)",
                    "Ungkapan 'get' non-pasif  →  get married, get divorced, get lost, get dressed, get changed"
                ),
                examples = listOf(
                    LessonExample(
                        english = "There was a fight, but nobody got hurt.",
                        indonesian = "Ada perkelahian, tetapi tidak ada seorang pun yang terluka."
                    ),
                    LessonExample(
                        english = "Alex got stung by a bee while he was sitting in the garden.",
                        indonesian = "Alex disengat lebah saat sedang duduk di taman."
                    ),
                    LessonExample(
                        english = "Jessica is liked by everybody. (bukan gets liked)",
                        indonesian = "Jessica disukai oleh semua orang."
                    ),
                    LessonExample(
                        english = "I got lost on the way to the station.",
                        indonesian = "Saya tersesat dalam perjalanan menuju stasiun."
                    )
                ),
                noteId = "Contoh latihan hlm. 89 & 345: 'Alex got stung by a bee.' — kejadian tiba-tiba sehingga alami memakai 'got'."
            )
        ),
        keyTakeaways = listOf(
            "Pada kata kerja dua objek (give, offer, show, tell, ask, pay), biasanya orangnya menjadi subjek pasif (I was given / I've been offered).",
            "Bentuk pasif -ing adalah 'being + V3' (being told, being kept waiting, without being seen).",
            "Selalu gunakan bentuk lampau pasif 'was/were born' untuk menyatakan kelahiran.",
            "Pasif informal 'get' hanya dipakai untuk kejadian (got hurt, got stung), bukan keadaan tetap ('is liked')."
        )
    )

    val unit45 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 45,
        title = "it is said that ... / he is said to ... / he is supposed to ...",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 90–91 & kunci hlm. 345",
        summaryId = "Menggunakan pola laporan pasif 'It is said that ...' dan 'He is said to ...' (juga dengan alleged, believed, considered, expected, known, reported, thought, understood), serta memahami dua makna utama 'be supposed to ...' dan larangan 'not supposed to'.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "It is said that ... dan He is said to ...",
                explanationId = "Untuk melaporkan berita, rumor, atau pendapat umum dengan kata kerja seperti said, alleged, believed, considered, expected, known, reported, thought, dan understood, ada dua pola pasif yang sama artinya: 'It is + V3 + that ...' atau 'S + is/are + V3 + to + V1 / to have + V3'.",
                formulas = listOf(
                    "Pola 1  →  It is said / reported / thought that + klausa lengkap",
                    "Pola 2 (sekarang/rutin)  →  S + is / are + said / reported / believed + to + V1",
                    "Pola 2 (lampau)  →  S + is / are + reported / thought + to have + V3 / to have been + V3"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It is said that he is 108 years old. / He is said to be 108 years old.",
                        indonesian = "Konon/dikatakan bahwa dia berusia 108 tahun."
                    ),
                    LessonExample(
                        english = "Two people are reported to have been injured in the explosion.",
                        indonesian = "Dua orang dilaporkan telah terluka dalam ledakan itu."
                    ),
                    LessonExample(
                        english = "Many people are reported to be homeless after the floods.",
                        indonesian = "Banyak orang dilaporkan kehilangan tempat tinggal setelah banjir."
                    ),
                    LessonExample(
                        english = "The thieves are thought to have got in through a window.",
                        indonesian = "Para pencuri diperkirakan masuk melalui jendela."
                    )
                ),
                noteId = "Contoh latihan hlm. 91 & 345: gunakan 'to have + V3' atau 'to have been + V3' jika kejadian yang dilaporkan terjadi SEBELUM saat berbicara ('are thought to have got in')."
            ),
            LessonSection(
                code = "B",
                heading = "Dua Makna 'supposed to ...' dan 'not supposed to ...'",
                explanationId = "'Be supposed to' memiliki dua makna penting: (1) sama dengan 'said to' (kata orang / menurut reputasi), dan (2) sesuatu yang direncanakan, diatur, atau diharapkan terjadi. Bentuk negatifnya 'not supposed to' berarti tidak diperbolehkan / dilarang.",
                formulas = listOf(
                    "Makna 1 (kata orang)  →  It is supposed to be + adj  (= It is said to be ...)",
                    "Makna 2 (diatur/diharapkan)  →  S + am/is/are/was/were supposed to + V1",
                    "Negatif (dilarang)  →  S + am not / isn't / aren't supposed to + V1"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I want to see that film. It's supposed to be good.",
                        indonesian = "Saya ingin menonton film itu. Katanya filmnya bagus."
                    ),
                    LessonExample(
                        english = "The plan is supposed to be a secret, but everybody seems to know about it.",
                        indonesian = "Rencana itu seharusnya dirahasiakan, tetapi semua orang tampaknya tahu."
                    ),
                    LessonExample(
                        english = "You're supposed to be on holiday. What are you doing at work?",
                        indonesian = "Seharusnya kamu sedang berlibur. Apa yang kamu lakukan di tempat kerja?"
                    ),
                    LessonExample(
                        english = "You're not supposed to park your car here. It's private parking only.",
                        indonesian = "Kamu tidak boleh memarkir mobil di sini. Ini khusus parkir pribadi."
                    ),
                    LessonExample(
                        english = "We're supposed to start work at 8.15. / I was supposed to phone Helen last night, but I completely forgot.",
                        indonesian = "Kami seharusnya mulai bekerja pukul 8.15. / Seharusnya saya menelepon Helen tadi malam, tetapi saya benar-benar lupa."
                    )
                ),
                noteId = "Contoh latihan hlm. 91 & 345: 'was supposed to phone' dipakai ketika ada kewajiban/rencana di masa lalu yang akhirnya tidak dilakukan."
            )
        ),
        keyTakeaways = listOf(
            "Dua pola laporan umum: 'It is said that he is ...' = 'He is said to be ...'.",
            "Gunakan 'to have (+ been) + V3' saat peristiwa yang dilaporkan terjadi di masa lampau (are reported to have been injured).",
            "'supposed to' bisa berarti 'katanya/konon' (It's supposed to be good) atau 'seharusnya/diatur untuk' (We're supposed to start at 8.15).",
            "'not supposed to' berarti tidak diperbolehkan/dilarang (You're not supposed to park here)."
        )
    )

    val unit46 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 46,
        title = "have something done",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 92–93 & kunci hlm. 345",
        summaryId = "Menggunakan struktur kausatif 'have + object + past participle (V3)' (atau informal 'get something done') untuk menyatakan bahwa kita menyuruh/mengatur orang lain melakukan suatu jasa bagi kita, serta untuk menceritakan musibah/kejadian tak menyenangkan yang menimpa barang atau diri kita.",
        sections = listOf(
            LessonSection(
                code = "A–C",
                heading = "have + object + V3 (Menyuruh / Mengatur Orang Lain)",
                explanationId = "Gunakan 'have + object + past participle (V3)' ketika Anda mengatur agar orang lain (mis. montir, tukang, penata rambut) melakukan sesuatu untuk Anda. Dalam percakapan santai, 'get something done' juga sering dipakai dengan arti yang sama. Perhatikan urutan katanya: objek SELALU berada di antara 'have' dan 'V3'.",
                formulas = listOf(
                    "Rumus  →  S + have (berubah sesuai tense) + OBJECT + V3",
                    "Bentuk informal  →  S + get + OBJECT + V3",
                    "✗ Lisa had repaired the roof. (melakukannya sendiri)  vs  ✓ Lisa had the roof repaired. (menyuruh orang)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Lisa had the roof repaired yesterday.",
                        indonesian = "Lisa meminta atapnya diperbaiki kemarin. (bukan dia sendiri yang memperbaiki)"
                    ),
                    LessonExample(
                        english = "Where did you have your hair cut?",
                        indonesian = "Di mana kamu memotong rambutmu?"
                    ),
                    LessonExample(
                        english = "We are having the house painted this week.",
                        indonesian = "Kami sedang meminta rumah kami dicat minggu ini."
                    ),
                    LessonExample(
                        english = "Sarah has her car serviced once a year.",
                        indonesian = "Sarah menyervis mobilnya setahun sekali (di bengkel)."
                    ),
                    LessonExample(
                        english = "Have you had your eyes tested recently?",
                        indonesian = "Apakah kamu sudah memeriksakan matamu baru-baru ini?"
                    )
                ),
                noteId = "Contoh latihan hlm. 93 & 345: 'Lisa didn't repair the roof herself. She had it repaired.' — ingat 'it' tetap di antara 'had' dan 'repaired'."
            ),
            LessonSection(
                code = "D",
                heading = "Makna Musibah / Kejadian yang Menimpa Barang atau Diri",
                explanationId = "Pola 'have + object + V3' juga dipakai untuk menyatakan sesuatu yang tidak menyenangkan atau musibah yang terjadi pada seseorang atau miliknya (tentu bukan disengaja/disuruh).",
                formulas = listOf(
                    "Musibah / kejadian  →  S + had + OBJECT + V3"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Paul and Karen had their bags stolen while they were travelling.",
                        indonesian = "Tas Paul dan Karen dicuri saat mereka sedang bepergian."
                    ),
                    LessonExample(
                        english = "Gary had his nose broken in a fight.",
                        indonesian = "Hidung Gary patah dalam sebuah perkelahian."
                    ),
                    LessonExample(
                        english = "We had our bags searched at the airport.",
                        indonesian = "Tas kami diperiksa/digeledah di bandara."
                    )
                ),
                noteId = "Contoh latihan hlm. 93 & 345: 'We had our bags searched.' — di sini artinya bukan menyuruh orang menggeledah, melainkan mengalami kejadian diperiksa."
            )
        ),
        keyTakeaways = listOf(
            "Rumus kausatif: have + OBJECT + V3 (objek wajib di tengah, sebelum past participle).",
            "Berubah sesuai tense: has her car serviced, are having the house painted, had the roof repaired, have had your eyes tested.",
            "Dalam konteks santai, 'get something done' dapat menggantikan 'have something done'.",
            "'have + object + V3' juga menyatakan musibah/kejadian yang dialami seseorang (had their bags stolen, had his nose broken)."
        )
    )
}
