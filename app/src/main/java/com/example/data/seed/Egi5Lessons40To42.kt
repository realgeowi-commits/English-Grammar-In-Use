package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons40To42 {

    val unit40 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 40,
        title = "if I had known ... / I wish I had known ...",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 80–81 & kunci hlm. 344",
        summaryId = "Menggunakan 'if + had + V3' dan 'I wish + had + V3' untuk membayangkan atau menyesali situasi di MASA LAMPAU yang tidak terjadi atau berbeda dari kenyataan masa lalu, serta membedakannya dari pengandaian masa sekarang (Unit 39) dan memperhatikan bentuk singkatan 'd (would vs had).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "if + had + V3 untuk Membayangkan Situasi Masa Lampau",
                explanationId = "Gunakan 'if + had + V3 (past perfect), would have + V3' untuk membicarakan kejadian di MASA LAMPAU yang tidak sesuai dengan kenyataan yang sebenarnya terjadi.",
                formulas = listOf(
                    "Pengandaian masa lampau  →  if + S + had ('d) + V3, S + would ('d) have + V3",
                    "Bisa juga memakai  →  could have + V3  /  might have + V3  di klausa utama"
                ),
                examples = listOf(
                    LessonExample(
                        english = "If I had known you were in hospital, I would have gone to see you.",
                        indonesian = "Seandainya saya tahu kamu dirawat di rumah sakit, saya akan pergi menjengukmu. (kenyataannya saya tidak tahu saat itu)"
                    ),
                    LessonExample(
                        english = "I didn't see you when you passed me in the street. If I'd seen you, I would have said hello.",
                        indonesian = "Saya tidak melihatmu saat kamu melewatiku di jalan. Seandainya saya melihatmu, saya pasti menyapamu."
                    ),
                    LessonExample(
                        english = "If we'd left earlier, we wouldn't have missed the train.",
                        indonesian = "Seandainya kami berangkat lebih awal, kami tidak akan ketinggalan kereta."
                    ),
                    LessonExample(
                        english = "If you'd been paying attention, you might have heard what he said.",
                        indonesian = "Seandainya kamu memperhatikan, kamu mungkin mendengar apa yang dia katakan."
                    )
                ),
                noteId = "Jangan gunakan 'would have' di dalam klausa if: salah jika mengatakan 'if I would have known'. Gunakan 'if I had known'."
            ),
            LessonSection(
                code = "B",
                heading = "wish + had + V3 untuk Menyesali Masa Lampau",
                explanationId = "Gunakan 'I wish + S + had + V3' (atau 'I wish I hadn't + V3') untuk menyatakan penyesalan tentang sesuatu yang terjadi atau tidak terjadi di masa lampau.",
                formulas = listOf(
                    "Menyesali hal yang TIDAK terjadi  →  I wish + S + had + V3",
                    "Menyesali hal yang TERJADI  →  I wish + S + hadn't + V3"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I wish I'd known that Gary was ill. I would have gone to see him.",
                        indonesian = "Andai saja saya tahu bahwa Gary sakit. Saya pasti pergi menjenguknya."
                    ),
                    LessonExample(
                        english = "I feel sick. I wish I hadn't eaten so much cake.",
                        indonesian = "Saya merasa mual. Andai saja saya tidak makan kue terlalu banyak."
                    ),
                    LessonExample(
                        english = "Do you wish you had studied science instead of languages?",
                        indonesian = "Apakah kamu berharap dulu belajar sains daripada bahasa?"
                    ),
                    LessonExample(
                        english = "I wish we hadn't stayed at that hotel. It was terrible.",
                        indonesian = "Andai saja kami tidak menginap di hotel itu. Hotelnya sangat buruk."
                    )
                ),
                noteId = "Jangan gunakan 'would have' setelah 'wish': katakan 'I wish I had gone' (BUKAN 'I wish I would have gone')."
            ),
            LessonSection(
                code = "C",
                heading = "Perbandingan Pengandaian Sekarang vs Masa Lampau",
                explanationId = "Bandingkan bentuk 'past simple' (Unit 39) untuk menyesali keadaan SEKARANG dengan 'past perfect' (Unit 40) untuk menyesali kejadian MASA LAMPAU.",
                formulas = listOf(
                    "Sekarang  →  If I knew / I wish I knew  →  I would tell you",
                    "Lampau  →  If I had known / I wish I had known  →  I would have told you"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm not hungry. If I was hungry, I would eat something. (sekarang)",
                        indonesian = "Saya tidak lapar. Seandainya saya lapar sekarang, saya akan makan sesuatu."
                    ),
                    LessonExample(
                        english = "I wasn't hungry. If I had been hungry, I would have eaten something. (lampau)",
                        indonesian = "Saya tidak lapar tadi. Seandainya saya lapar saat itu, saya akan makan sesuatu."
                    ),
                    LessonExample(
                        english = "If you were tired, you'd go to bed. (sekarang)",
                        indonesian = "Seandainya kamu lelah sekarang, kamu akan tidur."
                    ),
                    LessonExample(
                        english = "If you'd been tired, you'd have gone to bed. (lampau)",
                        indonesian = "Seandainya kamu lelah tadi, kamu pasti sudah tidur."
                    )
                ),
                noteId = "Perhatikan arti ganda singkatan ''d': sebelum V3 di klausa if/wish berarti 'had' (If I'd known = If I had known); sebelum V1/have di klausa utama berarti 'would' (I'd have gone = I would have gone)."
            )
        ),
        keyTakeaways = listOf(
            "if + had + V3, would/could/might have + V3 = membayangkan situasi masa lampau yang tidak terjadi.",
            "I wish + had + V3 / hadn't + V3 = menyesali kejadian masa lampau.",
            "Jangan pakai 'would have' di dalam klausa if maupun tepat setelah wish.",
            "Singkatan 'd = 'had' sebelum past participle (if I'd seen), dan 'd = 'would' sebelum V1/have (I'd have said)."
        )
    )

    val unit41 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 41,
        title = "wish",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 82–83 & kunci hlm. 344–345",
        summaryId = "Memahami seluruh pola penggunaan 'wish': 'wish somebody + noun' untuk mendoakan, perbedaan 'I wish' dan 'I hope', serta pemakaian 'I wish ... would' untuk mengeluh atau menginginkan perubahan perilaku/situasi dibandingkan 'I wish + past' untuk keadaan statis.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "I wish somebody something vs I hope",
                explanationId = "Gunakan 'wish' untuk mendoakan seseorang (seperti ucapan selamat). Untuk berharap sesuatu yang mungkin terjadi di masa depan, gunakan 'hope', BUKAN 'wish'.",
                formulas = listOf(
                    "Doa / ucapan  →  I wish you + noun  (a pleasant stay, all the best, luck)",
                    "Harapan nyata masa depan  →  I hope + S + present simple / will  (✗ I wish it doesn't rain)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I wish you a pleasant stay at this hotel.",
                        indonesian = "Saya mendoakan Anda mendapatkan pengalaman menginap yang menyenangkan di hotel ini."
                    ),
                    LessonExample(
                        english = "I wish you all the best in the future.",
                        indonesian = "Saya mendoakan yang terbaik untukmu di masa depan."
                    ),
                    LessonExample(
                        english = "I hope you pass your driving test.",
                        indonesian = "Saya berharap kamu lulus ujian mengemudimu. (bukan: I wish you pass)"
                    ),
                    LessonExample(
                        english = "I hope it doesn't rain tomorrow.",
                        indonesian = "Saya berharap besok tidak hujan."
                    )
                ),
                noteId = "Kita tidak mengatakan 'I wish you have a good time', melainkan 'I hope you have a good time' atau 'I wish you a good time'."
            ),
            LessonSection(
                code = "B",
                heading = "Ringkasan I wish + past dan I wish + past perfect",
                explanationId = "Ingat kembali dua pola penyesalan: 'I wish + past simple' untuk menyesali keadaan sekarang, dan 'I wish + past perfect (had + V3)' untuk menyesali kejadian masa lampau.",
                formulas = listOf(
                    "Penyesalan sekarang  →  I wish I knew / had / didn't live / could ...",
                    "Penyesalan masa lampau  →  I wish I'd known / hadn't said / had gone ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "I wish I knew what to do about the problem. (sekarang)",
                        indonesian = "Andai saja saya tahu apa yang harus dilakukan tentang masalah ini."
                    ),
                    LessonExample(
                        english = "I wish I hadn't said that. It was stupid. (lampau)",
                        indonesian = "Andai saja saya tidak mengatakan hal itu. Itu bodoh sekali."
                    ),
                    LessonExample(
                        english = "I wish I could remember where I put my keys.",
                        indonesian = "Andai saja saya bisa mengingat di mana saya menaruh kunci saya."
                    )
                ),
                noteId = "Keduanya menyatakan sesuatu yang berlawanan dengan kenyataan (bukan harapan nyata seperti 'hope')."
            ),
            LessonSection(
                code = "C",
                heading = "I wish ... would ... untuk Keluhan & Menginginkan Perubahan",
                explanationId = "Gunakan 'I wish + subjek lain + would / wouldn't + V1' ketika kamu merasa terganggu dan berharap seseorang mau berubah atau sesuatu segera berubah (misalnya hujan berhenti, seseorang berhenti berisik).",
                formulas = listOf(
                    "Mengeluh / minta perubahan  →  I wish + (somebody / something) + would / wouldn't + V1",
                    "✗ TIDAK untuk diri sendiri  →  jangan katakan 'I wish I would ...'",
                    "✗ TIDAK untuk keadaan statis  →  'I wish Sarah would be here' (✗) → 'I wish Sarah were here' (✓)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It's been raining all day. I wish it would stop raining.",
                        indonesian = "Hujan sudah turun sepanjang hari. Andai saja hujannya mau berhenti."
                    ),
                    LessonExample(
                        english = "I wish somebody would buy me a coffee.",
                        indonesian = "Andai saja ada seseorang yang mau membelikanku kopi."
                    ),
                    LessonExample(
                        english = "I wish you wouldn't keep interrupting me.",
                        indonesian = "Saya berharap kamu tidak terus-menerus memotong pembicaraan saya."
                    ),
                    LessonExample(
                        english = "The music next door is so loud. I wish they'd turn it down.",
                        indonesian = "Musik di sebelah sangat keras. Andai saja mereka mau mengecilkannya."
                    ),
                    LessonExample(
                        english = "I wish I had more money. (NOT I wish I would have)",
                        indonesian = "Andai saja saya punya lebih banyak uang. (keadaan, bukan tindakan/keluhan)"
                    )
                ),
                noteId = "'I wish ... would' hanya untuk tindakan atau perubahan perilaku yang bisa dilakukan/berhenti; untuk keadaan tetap (like, have, be, know), pakai past simple."
            )
        ),
        keyTakeaways = listOf(
            "Gunakan 'I wish you + noun' untuk ucapan doa, dan 'I hope + present/will' untuk harapan nyata masa depan.",
            "Gunakan 'I wish + past' untuk penyesalan sekarang, dan 'I wish + had + V3' untuk penyesalan masa lampau.",
            "Gunakan 'I wish ... would / wouldn't' ketika kesal/terganggu dan menginginkan seseorang atau sesuatu berubah.",
            "Jangan memakai 'I wish ... would' untuk diri sendiri ('I wish I would') atau untuk keadaan statis ('have', 'know', 'be')."
        )
    )

    val unit42 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 42,
        title = "Passive 1 (is done / was done)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 84–85 & kunci hlm. 345",
        summaryId = "Memahami perbedaan kalimat aktif dan pasif, kapan menggunakan bentuk pasif serta 'by + pelaku', dan cara membentuk kalimat pasif Present Simple (am/is/are + V3) serta Past Simple (was/were + V3).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Perbandingan Kalimat Aktif dan Pasif",
                explanationId = "Dalam kalimat aktif, subjek melakukan tindakan. Dalam kalimat pasif, subjek menerima tindakan. Gunakan pasif saat yang penting adalah apa yang terjadi pada benda/orang, atau saat pelakunya tidak diketahui / tidak penting.",
                formulas = listOf(
                    "Aktif  →  Somebody cleans this room every day.",
                    "Pasif  →  This room is cleaned every day.  (be + past participle / V3)",
                    "Menyebut pelaku  →  ... + by + pelaku  (by Thomas Edison)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "My grandfather was a builder. He built this house in 1961. (aktif)",
                        indonesian = "Kakek saya adalah tukang bangunan. Dia membangun rumah ini pada tahun 1961."
                    ),
                    LessonExample(
                        english = "This house is quite old. It was built in 1961. (pasif)",
                        indonesian = "Rumah ini cukup tua. Rumah ini dibangun pada tahun 1961."
                    ),
                    LessonExample(
                        english = "A lot of money was stolen in the robbery.",
                        indonesian = "Banyak uang dicuri dalam perampokan itu. (pelaku tidak disebutkan)"
                    ),
                    LessonExample(
                        english = "This house was built by my grandfather.",
                        indonesian = "Rumah ini dibangun oleh kakek saya. (memakai 'by' untuk menyebut pelaku)"
                    )
                ),
                noteId = "Gunakan 'by' jika kamu ingin menyebutkan siapa atau apa yang menyebabkan tindakan dalam kalimat pasif."
            ),
            LessonSection(
                code = "B",
                heading = "Pembentukan Pasif: be + past participle (V3)",
                explanationId = "Bentuk dasar kalimat pasif adalah 'be + past participle (V3)'. Pada Unit 42 ini kita fokus pada dua tenses utama: Present Simple Passive dan Past Simple Passive.",
                formulas = listOf(
                    "Present Simple Passive  →  am / is / are + V3  (is cleaned / are invited)",
                    "Past Simple Passive  →  was / were + V3  (was built / were stolen)",
                    "Bentuk negatif  →  isn't / aren't / wasn't / weren't + V3",
                    "Bentuk tanya  →  Is / Are / Was / Were + S + V3 ... ?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Many accidents are caused by careless driving.",
                        indonesian = "Banyak kecelakaan disebabkan oleh mengemudi yang ceroboh."
                    ),
                    LessonExample(
                        english = "I'm not invited to parties very often.",
                        indonesian = "Saya tidak terlalu sering diundang ke pesta."
                    ),
                    LessonExample(
                        english = "How is this word pronounced?",
                        indonesian = "Bagaimana cara melafalkan kata ini?"
                    ),
                    LessonExample(
                        english = "We were woken up by a loud noise during the night.",
                        indonesian = "Kami terbangun oleh suara keras pada malam hari."
                    ),
                    LessonExample(
                        english = "Two hundred people are employed by the company.",
                        indonesian = "Dua ratus orang dipekerjakan oleh perusahaan itu."
                    )
                ),
                noteId = "Past participle kata kerja beraturan berakhiran -ed (cleaned, invited, caused); kata tak beraturan harus dihafal (built, stolen, broken, woken, written)."
            ),
            LessonSection(
                code = "C",
                heading = "Ungkapan Pasif Umum (be born, was written, etc.)",
                explanationId = "Beberapa ungkapan bahasa Inggris selalu berbentuk pasif, terutama 'be born' (dilahirkan). Hati-hati: jangan katakan 'I am born' untuk tanggal/tempat lahir masa lalu; gunakan 'I was born'.",
                formulas = listOf(
                    "Tempat / waktu lahir  →  S + was / were born in ...  (✗ I am born)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I was born in Chicago in 1995.",
                        indonesian = "Saya lahir di Chicago pada tahun 1995."
                    ),
                    LessonExample(
                        english = "Where were you born?",
                        indonesian = "Di mana kamu dilahirkan?"
                    ),
                    LessonExample(
                        english = "When was the telephone invented?",
                        indonesian = "Kapan telepon ditemukan?"
                    ),
                    LessonExample(
                        english = "Water covers most of the Earth's surface. → Most of the Earth's surface is covered by water.",
                        indonesian = "Sebagian besar permukaan bumi ditutupi oleh air."
                    )
                ),
                noteId = "Hafalkan pasangan aktif–pasif populer: build → was built, steal → was stolen, invent → was invented, make → is made, clean → is cleaned."
            )
        ),
        keyTakeaways = listOf(
            "Rumus dasar kalimat pasif adalah 'be + past participle (V3)'.",
            "Present simple passive: am/is/are + V3; Past simple passive: was/were + V3.",
            "Gunakan 'by + pelaku' ketika ingin menyebutkan siapa atau apa yang melakukan tindakan.",
            "Untuk lahir di masa lalu, selalu gunakan 'was/were born' (bukan 'am/is/are born')."
        )
    )
}
