package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons57To58 {

    val unit57 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 57,
        title = "Verb + -ing or to ... 2 (try, need, help)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 114–115 & kunci hlm. 348",
        summaryId = "Memahami perbedaan makna penting antara try to do vs try doing, need to do vs something needs -ing (bermakna pasif), serta perbedaan help (to) do dengan ungkapan can't help doing.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "try to do vs try doing",
                explanationId = "'try to do' berarti berusaha keras atau berupaya melakukan sesuatu yang mungkin sulit. Sebaliknya, 'try doing' berarti mencoba sesuatu sebagai eksperimen atau tes untuk melihat apakah cara tersebut berhasil.",
                formulas = listOf(
                    "try + to + V1   →   berusaha keras melakukan sesuatu",
                    "try + V-ing     →   mencoba sebagai eksperimen / alternatif solusi"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I tried to keep my eyes open, but I couldn't.",
                        indonesian = "Saya berusaha keras menjaga mata tetap terbuka, tetapi tidak bisa."
                    ),
                    LessonExample(
                        english = "Please try to be quiet.",
                        indonesian = "Tolong usahakan untuk tenang."
                    ),
                    LessonExample(
                        english = "Try pressing the green button.",
                        indonesian = "Cobalah menekan tombol hijau itu."
                    ),
                    LessonExample(
                        english = "I tried moving the table to the other side of the room.",
                        indonesian = "Saya mencoba memindahkan meja itu ke sisi lain ruangan."
                    ),
                    LessonExample(
                        english = "I tried to reach the shelf, but I wasn't tall enough.",
                        indonesian = "Saya berusaha meraih rak itu, tetapi tubuh saya tidak cukup tinggi."
                    ),
                    LessonExample(
                        english = "I rang the doorbell, but there was no answer. Then I tried knocking on the window.",
                        indonesian = "Saya menekan bel pintu, tetapi tidak ada jawaban. Lalu saya mencoba mengetuk jendela."
                    )
                ),
                noteId = "Jika ada upaya fisik/mental agar berhasil, pakai 'try to'. Jika berupa saran/eksperimen ('coba deh cara ini'), pakai 'try -ing'."
            ),
            LessonSection(
                code = "B",
                heading = "need to do vs something needs -ing (Pasif)",
                explanationId = "'need to do' bermakna aktif (subjek perlu melakukan sesuatu). Sedangkan 'something needs -ing' bermakna pasif, sama artinya dengan 'needs to be + V3' (perlu di-...).",
                formulas = listOf(
                    "Aktif  →  somebody needs to + V1   (He needs to work harder.)",
                    "Pasif  →  something needs + V-ing  =  needs to be + V3   (My phone needs charging.)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "He needs to work harder.",
                        indonesian = "Dia perlu bekerja lebih keras."
                    ),
                    LessonExample(
                        english = "My phone needs charging. (= needs to be charged)",
                        indonesian = "Ponsel saya perlu diisi dayanya."
                    ),
                    LessonExample(
                        english = "Does your suit need cleaning?",
                        indonesian = "Apakah jasmu perlu dicuci / dibersihkan?"
                    ),
                    LessonExample(
                        english = "The grass is very long. It needs cutting.",
                        indonesian = "Rumputnya sangat panjang. Rumput itu perlu dipotong."
                    ),
                    LessonExample(
                        english = "The windows are dirty. They need cleaning.",
                        indonesian = "Jendela-jendelanya kotor. Jendela itu perlu dibersihkan."
                    ),
                    LessonExample(
                        english = "These clothes are dirty. They all need washing.",
                        indonesian = "Pakaian-pakaian ini kotor. Semuanya perlu dicuci."
                    )
                ),
                noteId = "Pada kalimat pasif 'needs -ing', subjeknya adalah benda yang menerima tindakan (rumput, jendela, pakaian, ponsel)."
            ),
            LessonSection(
                code = "C",
                heading = "help (to) do dan can't help doing",
                explanationId = "Kata kerja 'help' boleh diikuti 'to' maupun tanpa 'to' (bare infinitive). Berbeda sekali, ungkapan 'can't help doing' berarti tidak bisa menahan diri untuk tidak melakukan sesuatu (selalu diikuti -ing).",
                formulas = listOf(
                    "help (+ object) + (to) + V1   →   membantu melakukan sesuatu",
                    "can't help + V-ing   →   tidak bisa menahan diri untuk tidak melakukan sesuatu"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Can you help me move this table? / Can you help me to move this table?",
                        indonesian = "Bisakah kamu membantu saya memindahkan meja ini?"
                    ),
                    LessonExample(
                        english = "She tried to be serious, but she couldn't help laughing.",
                        indonesian = "Dia berusaha bersikap serius, tetapi dia tidak bisa menahan tawa."
                    ),
                    LessonExample(
                        english = "I can't help feeling sorry for him.",
                        indonesian = "Saya tidak bisa tidak merasa kasihan padanya."
                    ),
                    LessonExample(
                        english = "Whenever I see him, I can't help smiling.",
                        indonesian = "Setiap kali saya melihatnya, saya tidak bisa menahan senyum."
                    )
                ),
                noteId = "Jangan tertukar! 'can't help doing' sama sekali bukan tentang 'membantu', melainkan ketidakmampuan menahan reaksi atau perasaan."
            )
        ),
        keyTakeaways = listOf(
            "try to do = berusaha keras; try doing = mencoba sebagai eksperimen atau tes.",
            "need to do bermakna aktif; something needs -ing bermakna pasif (= needs to be done).",
            "help (to) do boleh memakai 'to' atau tanpa 'to'.",
            "can't help doing = tidak bisa menahan diri untuk tidak melakukan sesuatu (selalu diikuti -ing)."
        )
    )

    val unit58 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 58,
        title = "Verb + -ing or to ... 3 (like / would like etc.)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 116–117 & kunci hlm. 348",
        summaryId = "Memahami penggunaan like, love, hate (tindakan berulang, situasi yang sudah ada, dan perbedaan nuansa menikmati vs memilih), perbedaan like vs would like/love/hate/prefer, aturan enjoy/mind/would mind yang selalu -ing, serta pola would like to have (done) untuk penyesalan masa lalu.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "like / love / hate (-ing vs to ...)",
                explanationId = "Untuk tindakan berulang, like, love, dan hate umumnya boleh diikuti -ing maupun 'to + V1'. Namun untuk situasi yang sudah ada, kita wajib memakai -ing. Perhatikan juga nuansa halus antara 'I like doing' (menikmati) dan 'I like to do' (memilih/menganggap baik). Kata kerja enjoy dan mind selalu memakai -ing.",
                formulas = listOf(
                    "Tindakan berulang  →  like / love / hate + -ing ATAU to + V1",
                    "Situasi yang sudah ada  →  WAJIB -ing   (He likes living there.)",
                    "Nuansa  →  I like doing (menikmati)  vs  I like to do (memilih/menganggap baik)",
                    "Selalu -ing  →  enjoy doing  |  mind doing"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Do you like getting up early? / Do you like to get up early?",
                        indonesian = "Apakah kamu suka bangun pagi?"
                    ),
                    LessonExample(
                        english = "Stephanie hates flying. / Stephanie hates to fly.",
                        indonesian = "Stephanie benci terbang (naik pesawat)."
                    ),
                    LessonExample(
                        english = "Paul lives in Berlin now. He likes living there.",
                        indonesian = "Paul tinggal di Berlin sekarang. Dia suka tinggal di sana."
                    ),
                    LessonExample(
                        english = "I hated working there.",
                        indonesian = "Saya benci bekerja di sana."
                    ),
                    LessonExample(
                        english = "I like to clean the kitchen as often as possible.",
                        indonesian = "Saya memilih/menganggap baik untuk membersihkan dapur sesering mungkin."
                    ),
                    LessonExample(
                        english = "I like to get to the station in plenty of time.",
                        indonesian = "Saya suka tiba di stasiun dengan waktu yang cukup longgar."
                    )
                ),
                noteId = "Gunakan '-ing' ketika kamu sedang menikmati sebuah situasi yang benar-benar ada/pernah terjadi ('He likes living there', BUKAN 'likes to live there')."
            ),
            LessonSection(
                code = "B",
                heading = "would like / would love / would hate / would prefer",
                explanationId = "Bentuk dengan 'would' (would like, would love, would hate, would prefer) selalu diikuti 'to + V1', bukan -ing. Sebaliknya, 'would mind' selalu diikuti -ing.",
                formulas = listOf(
                    "would like / would love / would hate / would prefer + to + V1",
                    "I like playing tennis (suka secara umum)  vs  I'd like to play tennis today (ingin hari ini)",
                    "would mind + V-ing   →   Would you mind turning it down?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'd like to go away for a few days.",
                        indonesian = "Saya ingin pergi berlibur selama beberapa hari."
                    ),
                    LessonExample(
                        english = "Would you prefer to eat now or later?",
                        indonesian = "Apakah kamu lebih memilih makan sekarang atau nanti?"
                    ),
                    LessonExample(
                        english = "I like playing tennis. / I'd like to play tennis today.",
                        indonesian = "Saya suka bermain tenis. / Saya ingin bermain tenis hari ini."
                    ),
                    LessonExample(
                        english = "I would love to come to your wedding.",
                        indonesian = "Saya sangat ingin datang ke pernikahanmu."
                    ),
                    LessonExample(
                        english = "The music is very loud. Would you mind turning it down?",
                        indonesian = "Musiknya sangat keras. Apakah kamu keberatan mengecilkannya?"
                    )
                ),
                noteId = "Ingat perbedaan krusial: 'would like/love/hate/prefer' → 'to + V1', tetapi 'would mind' → '-ing'."
            ),
            LessonSection(
                code = "C",
                heading = "would like / love to have (done)",
                explanationId = "Gunakan pola 'would like / would love / would hate / would prefer + to have + V3' untuk menyatakan sesuatu di masa lalu yang kamu sesalkan karena tidak sempat atau tidak bisa terjadi.",
                formulas = listOf(
                    "would like / would love + to have + V3   →   keinginan masa lalu yang tidak terlaksana"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I would like to have seen her again.",
                        indonesian = "Saya sebenarnya ingin bertemu dengannya lagi (tetapi tidak kesampaian)."
                    ),
                    LessonExample(
                        english = "I'd love to have gone to the party.",
                        indonesian = "Saya sebenarnya sangat ingin pergi ke pesta itu (tetapi tidak bisa)."
                    ),
                    LessonExample(
                        english = "It's a shame I didn't see the programme. I would like to have seen the programme.",
                        indonesian = "Sayang sekali saya tidak menonton acara itu. Saya sebenarnya ingin menonton acara itu."
                    )
                ),
                noteId = "Pola ini sering didahului ungkapan penyesalan seperti 'It's a shame...' atau 'I'm sorry I missed...'."
            )
        ),
        keyTakeaways = listOf(
            "Untuk situasi yang sudah ada, gunakan like/love/hate + -ing (He likes living there).",
            "I like doing = menikmati; I like to do = memilih atau menganggap baik melakukannya.",
            "would like/love/hate/prefer selalu diikuti 'to + V1'; enjoy, mind, dan would mind selalu diikuti '-ing'.",
            "Gunakan 'would like/love to have + V3' untuk menyatakan penyesalan atas hal yang tidak terjadi di masa lalu."
        )
    )
}
