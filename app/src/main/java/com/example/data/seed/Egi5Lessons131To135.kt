package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons131To135 {

    val unit131 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 131,
        title = "Adjective + preposition 2",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 262–263 & kunci hlm. 364",
        summaryId = "Menguasai pasangan kata sifat (adjective) dengan preposisi of, at, to, from, in, on, with, for, dan about beserta perbedaan penting seperti dependent on vs independent of, crowded with vs full/short of, dan married to vs married with.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "adjective + of",
                explanationId = "Banyak kata sifat perasaan, sikap, dan penilaian diikuti oleh preposisi 'of'. Hafalkan kelompoknya berdasarkan makna agar lebih mudah diingat.",
                formulas = listOf(
                    "Takut       →  afraid / scared / frightened / terrified OF ...",
                    "Suka/Bangga →  fond / proud / ashamed / jealous / envious OF ...",
                    "Sikap       →  suspicious / critical / tolerant OF ...",
                    "Kesadaran   →  aware / conscious OF ...   |   capable / incapable OF ...   |   typical OF ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Are you afraid of spiders? Yes, I'm terrified of them.",
                        indonesian = "Apakah kamu takut pada laba-laba? Ya, saya sangat takut pada mereka."
                    ),
                    LessonExample(
                        english = "Why is he so jealous of other people?",
                        indonesian = "Mengapa dia begitu iri terhadap orang lain?"
                    ),
                    LessonExample(
                        english = "It's typical of him to keep everybody waiting.",
                        indonesian = "Sudah menjadi kebiasaannya membuat semua orang menunggu."
                    ),
                    LessonExample(
                        english = "My children have done very well. I'm proud of them.",
                        indonesian = "Anak-anak saya sudah berhasil dengan sangat baik. Saya bangga pada mereka."
                    ),
                    LessonExample(
                        english = "He wouldn't be able to run his own business. He's not capable of it.",
                        indonesian = "Dia tidak akan mampu menjalankan bisnisnya sendiri. Dia tidak mampu melakukannya."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "adjective + at / to / from / in / on / with / for / about",
                explanationId = "Selain 'of', sejumlah kata sifat penting menggunakan preposisi tetap lain: 'at' untuk kemampuan, 'to' untuk kemiripan/pernikahan, 'from/to' untuk perbedaan, 'in' untuk minat, 'for' untuk ketenaran/tanggung jawab, 'on' untuk ketergantungan/ketertarikan, dan 'with' untuk kepadatan.",
                formulas = listOf(
                    "good / bad / brilliant / better / hopeless AT + noun / -ing",
                    "similar TO ...  |  married / engaged TO ...  (tapi: married WITH three children)",
                    "different FROM / TO ...  |  interested IN ...  |  famous / responsible FOR ...",
                    "dependent ON ...  (tapi: independent OF ...)  |  keen ON ...",
                    "crowded WITH ...  (tapi: full / short OF ...)  |  certain / sure OF or ABOUT ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm not very good at repairing things.",
                        indonesian = "Saya tidak terlalu pandai memperbaiki barang-barang."
                    ),
                    LessonExample(
                        english = "Louise is married to an American.",
                        indonesian = "Louise menikah dengan seorang warga Amerika."
                    ),
                    LessonExample(
                        english = "Your camera is similar to mine.",
                        indonesian = "Kameramu mirip dengan kameraku."
                    ),
                    LessonExample(
                        english = "The streets were crowded with tourists.",
                        indonesian = "Jalan-jalan dipadati oleh wisatawan."
                    ),
                    LessonExample(
                        english = "I'm a bit short of money.",
                        indonesian = "Saya sedang agak kekurangan uang."
                    ),
                    LessonExample(
                        english = "He's completely dependent on his parents.",
                        indonesian = "Dia sepenuhnya bergantung pada orang tuanya."
                    )
                ),
                noteId = "Bandingkan: 'married TO somebody' (pasangannya) vs 'married WITH three children' (memiliki anak); 'dependent ON' vs 'independent OF'; 'crowded WITH' vs 'full OF / short OF'."
            )
        ),
        keyTakeaways = listOf(
            "Gunakan 'of' setelah afraid/terrified, proud/ashamed/jealous, aware/conscious, capable/incapable, typical, full, short, dan independent.",
            "Gunakan 'at' untuk keahlian (good at -ing), 'to' untuk similar/married/engaged, dan 'with' untuk crowded.",
            "Gunakan 'on' untuk dependent/keen, 'for' untuk famous/responsible, dan 'of/about' untuk certain/sure."
        )
    )

    val unit132 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 132,
        title = "Verb + preposition 1: to and at",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 264–265 & kunci hlm. 364–365",
        summaryId = "Memahami kata kerja yang diikuti 'to', kata kerja yang TIDAK memakai 'to', kata kerja yang diikuti 'at', serta perbedaan makna penting antara 'shout at vs shout to' dan 'throw at vs throw to'.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "verb + to",
                explanationId = "Gunakan preposisi 'to' setelah kata kerja komunikasi seperti talk, speak, listen, apologise, dan explain. Perhatikan bahwa setelah 'explain' kita tidak boleh langsung menempatkan objek orang tanpa 'to' ('explain this word to me', BUKAN 'explain me this word').",
                formulas = listOf(
                    "talk / speak TO somebody   |   listen TO ...",
                    "apologise TO somebody (for ...)",
                    "✓  explain something TO somebody    ✗  explain somebody something",
                    "explain / describe (to somebody) what / how / why ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Can you explain this word to me?",
                        indonesian = "Bisakah kamu menjelaskan kata ini kepada saya?"
                    ),
                    LessonExample(
                        english = "I need somebody to explain to me what I have to do.",
                        indonesian = "Saya butuh seseorang untuk menjelaskan kepada saya apa yang harus saya lakukan."
                    ),
                    LessonExample(
                        english = "Listen to the radio.",
                        indonesian = "Dengarkan radionya."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Kata Kerja TANPA 'to'",
                explanationId = "Jangan tambahkan 'to' setelah ask, thank, phone, call, email, text, dan answer saat diikuti langsung oleh orang atau benda. Sebaliknya, 'write (a letter) to somebody' dan 'reply to an email/letter' tetap memakai 'to'.",
                formulas = listOf(
                    "TANPA to  →  ask somebody | thank somebody (for ...) | phone/call/email/text somebody | answer somebody/something",
                    "PAKAI to  →  write (a letter) TO somebody | reply TO an email / a letter"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We'd better phone the restaurant to reserve a table.",
                        indonesian = "Sebaiknya kita menelepon restoran untuk memesan meja."
                    ),
                    LessonExample(
                        english = "I couldn't answer the question.",
                        indonesian = "Saya tidak bisa menjawab pertanyaannya."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "verb + at",
                explanationId = "Gunakan 'at' setelah kata kerja yang mengarahkan pandangan, tawa, atau sasaran ke seseorang/sesuatu.",
                formulas = listOf(
                    "look / stare / glance AT ...   |   have a look / take a look AT ...",
                    "laugh AT ...   |   aim / point (something) AT ...   |   shoot / fire (a gun) AT ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Don't point those scissors at me!",
                        indonesian = "Jangan arahkan gunting itu ke saya!"
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Perbandingan Makna: at vs to (shout & throw)",
                explanationId = "'at' menunjukkan sasaran langsung atau sikap agresif/marah, sedangkan 'to' menunjukkan tujuan agar diterima atau terdengar.",
                formulas = listOf(
                    "shout AT somebody  →  membentak (marah/agresif)",
                    "shout TO somebody  →  berteriak agar terdengar dari jauh",
                    "throw something AT ...  →  melempar untuk mengenai (serangan)",
                    "throw something TO ...  →  melempar untuk ditangkap"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Please don't shout at me!",
                        indonesian = "Tolong jangan membentak saya!"
                    ),
                    LessonExample(
                        english = "I saw Lisa and shouted to her, but she didn't hear me.",
                        indonesian = "Saya melihat Lisa dan berteriak memanggilnya, tetapi dia tidak mendengar saya."
                    ),
                    LessonExample(
                        english = "Throw the sandwich to the birds.",
                        indonesian = "Lemparkan roti lapis itu kepada burung-burung."
                    )
                ),
                noteId = "Ingat kesalahan umum: ✗ 'explain me this word' → ✓ 'explain this word to me'; ✗ 'phone to me' → ✓ 'phone me'; ✗ 'answer to the question' → ✓ 'answer the question'."
            )
        ),
        keyTakeaways = listOf(
            "Pakai 'to' pada talk/speak/listen/apologise/explain/describe/reply/write, tetapi TANPA 'to' pada ask/thank/phone/call/email/text/answer.",
            "Pakai 'at' pada look/stare/glance/laugh/aim/point/shoot/fire.",
            "Bedakan 'shout/throw AT' (marah / mengenai) dengan 'shout/throw TO' (agar terdengar / agar ditangkap)."
        )
    )

    val unit133 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 133,
        title = "Verb + preposition 2: about / for / of / after",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 266–267 & kunci hlm. 365",
        summaryId = "Mempelajari pasangan kata kerja dengan about, for, of, dan after, termasuk perbedaan 'have a discussion about' vs 'discuss', 'search a place for' vs 'search a place', serta variasi makna 'care' dan 'look'.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "verb + about",
                explanationId = "Gunakan 'about' setelah kata kerja talk, read, know, do something/nothing, dan frasa 'have a discussion'. Namun, kata kerja 'discuss' berdiri sendiri TANPA preposisi 'about'.",
                formulas = listOf(
                    "talk / read / know ABOUT ...   |   do something / nothing ABOUT ...",
                    "have a discussion ABOUT something   ↔   ✓  discuss something   ✗  discuss about something"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We discussed the problem.",
                        indonesian = "Kami mendiskusikan masalah tersebut."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "verb + for",
                explanationId = "Gunakan 'for' untuk meminta barang, melamar pekerjaan, mencari sesuatu di suatu tempat, berangkat menuju tempat tujuan, dan menunggu.",
                formulas = listOf(
                    "ask (somebody) FOR ...   (tapi: ask somebody the way / the time tanpa 'for')",
                    "apply (TO a company / university) FOR a job / a place",
                    "search (a place/bag) FOR ...   vs   search my bag (memeriksa isi tas)",
                    "leave (a place) FOR another place   |   wait FOR somebody / something"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I asked him for a receipt.",
                        indonesian = "Saya meminta struk kepadanya."
                    ),
                    LessonExample(
                        english = "What time do I need to leave the hotel for the airport?",
                        indonesian = "Jam berapa saya harus berangkat dari hotel menuju bandara?"
                    ),
                    LessonExample(
                        english = "I've applied to three universities.",
                        indonesian = "Saya telah mendaftar ke tiga universitas."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Variasi Makna 'care'",
                explanationId = "'care' mengubah maknanya tergantung preposisi yang mengikutinya: 'care about' (peduli), 'care for' (merawat atau menyukai dalam kalimat negatif/tanya), 'take care of' (menjaga/merawat), dan tanpa preposisi sebelum what/where/how.",
                formulas = listOf(
                    "care ABOUT ...  →  peduli / menganggap penting",
                    "care FOR somebody  =  take care OF ...  =  look AFTER ...  (merawat)",
                    "I don't care FOR ...  →  saya tidak suka",
                    "care what / where / how ...  (TANPA 'about')"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Alan is 85. He needs somebody to look after / care for him.",
                        indonesian = "Alan berusia 85 tahun. Dia membutuhkan seseorang untuk merawatnya."
                    ),
                    LessonExample(
                        english = "I don't care how much it costs.",
                        indonesian = "Saya tidak peduli berapa harganya."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Perbandingan: look for vs look after",
                explanationId = "Pastikan tidak tertukar antara 'look for' (= mencari) dan 'look after' (= merawat/menjaga).",
                formulas = listOf(
                    "look FOR ...    →  mencari sesuatu/seseorang",
                    "look AFTER ...  →  merawat / menjaga seseorang/sesuatu"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Kate is looking for a job.",
                        indonesian = "Kate sedang mencari pekerjaan."
                    ),
                    LessonExample(
                        english = "Who looked after you when you were ill?",
                        indonesian = "Siapa yang merawatmu ketika kamu sakit?"
                    )
                ),
                noteId = "Hati-hati: 'apply TO a company FOR a job'; 'leave home FOR work' (= berangkat kerja); jangan tulis 'discuss about'."
            )
        ),
        keyTakeaways = listOf(
            "Gunakan 'have a discussion about', tetapi langsung 'discuss something' tanpa preposisi.",
            "Gunakan 'ask for', 'apply to ... for ...', 'search ... for ...', 'leave ... for ...', dan 'wait for'.",
            "Bedakan 'care about' (peduli), 'care for/take care of/look after' (merawat), dan 'look for' (mencari)."
        )
    )

    val unit134 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 134,
        title = "Verb + preposition 3: about and of",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 268–269 & kunci hlm. 365",
        summaryId = "Membedakan makna halus pasangan kata kerja dengan 'about', 'of', dan 'from' pada dream, hear, remind, complain, dan think.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "dream about vs dream of",
                explanationId = "Gunakan 'dream about' untuk mimpi saat tidur. Gunakan 'dream of/about being or doing' untuk cita-cita atau bayangan. Frasa 'I wouldn't dream of doing ...' berarti 'saya tidak akan pernah berani/mau melakukan ...'.",
                formulas = listOf(
                    "dream ABOUT ...  →  bermimpi saat tidur",
                    "dream OF / ABOUT being / doing ...  →  bercita-cita / membayangkan",
                    "I wouldn't dream OF doing ...  →  tidak akan pernah mau/berani"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I dreamt about you last night.",
                        indonesian = "Saya bermimpi tentang kamu tadi malam."
                    ),
                    LessonExample(
                        english = "I wouldn't dream of buying something so expensive.",
                        indonesian = "Saya tidak akan pernah terpikir untuk membeli barang semahal itu."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "hear about vs hear of vs hear from",
                explanationId = "Ketiga bentuk ini sangat berbeda artinya: 'hear about' = mendengar berita/detail tentang sesuatu, 'hear of' = tahu bahwa seseorang/sesuatu itu ada, dan 'hear from' = menerima pesan/kabar langsung dari seseorang.",
                formulas = listOf(
                    "hear ABOUT ...  →  mendengar kabar/cerita tentang",
                    "hear OF ...     →  pernah mendengar nama / tahu keberadaannya",
                    "hear FROM ...   →  mendapat kabar / kontak dari seseorang"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I haven't heard from Sarah for a long time.",
                        indonesian = "Saya sudah lama tidak mendengar kabar dari Sarah."
                    ),
                    LessonExample(
                        english = "Have you heard of William Hudson?",
                        indonesian = "Apakah kamu pernah mendengar tentang William Hudson?"
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "remind somebody about vs remind somebody of",
                explanationId = "Gunakan 'remind somebody about' saat mengingatkan seseorang agar tidak lupa melakukan sesuatu. Gunakan 'remind somebody of' saat sesuatu membuat seseorang teringat karena kemiripan.",
                formulas = listOf(
                    "remind somebody ABOUT ...  →  mengingatkan agar tidak lupa",
                    "remind somebody OF ...     →  membuat teringat karena mirip"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I would have forgotten my appointment if you hadn't reminded me about it.",
                        indonesian = "Saya pasti lupa janji saya jika kamu tidak mengingatkannya."
                    ),
                    LessonExample(
                        english = "This house reminds me of the one I lived in when I was a child.",
                        indonesian = "Rumah ini mengingatkan saya pada rumah yang saya tinggali saat kecil."
                    ),
                    LessonExample(
                        english = "It reminds me of a warm day in spring.",
                        indonesian = "Ini mengingatkan saya pada hari yang hangat di musim semi."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "complain about vs complain of",
                explanationId = "Gunakan 'complain (to somebody) about' saat merasa tidak puas. Gunakan 'complain of' saat mengeluhkan rasa sakit atau penyakit.",
                formulas = listOf(
                    "complain (TO somebody) ABOUT ...  →  mengeluh karena tidak puas",
                    "complain OF a pain / an illness   →  mengeluhkan gejala/sakit"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Paul was complaining of pains in his chest.",
                        indonesian = "Paul mengeluhkan rasa sakit di dadanya."
                    )
                )
            ),
            LessonSection(
                code = "E",
                heading = "think about vs think of",
                explanationId = "Gunakan 'think about' saat mempertimbangkan atau memusatkan pikiran pada sesuatu. Gunakan 'think of' saat suatu ide muncul atau saat menanyakan pendapat.",
                formulas = listOf(
                    "think ABOUT ...  →  mempertimbangkan / memikirkan secara mendalam",
                    "think OF ...     →  menghasilkan ide / memberi pendapat (What did you think of ...?)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'll think about it.",
                        indonesian = "Saya akan memikirkannya."
                    ),
                    LessonExample(
                        english = "Why didn't I think of that?",
                        indonesian = "Mengapa saya tidak terpikir hal itu?"
                    ),
                    LessonExample(
                        english = "What did you think of the movie?",
                        indonesian = "Bagaimana pendapatmu tentang film itu?"
                    )
                ),
                noteId = "Perhatikan perbedaan halus: 'hear from' (kontak langsung) vs 'hear of' (tahu namanya) vs 'hear about' (tahu beritanya)."
            )
        ),
        keyTakeaways = listOf(
            "dream ABOUT (tidur) vs dream OF (cita-cita / wouldn't dream of doing).",
            "hear ABOUT (berita), hear OF (tahu ada), hear FROM (dapat kabar dari).",
            "remind ABOUT (agar tak lupa) vs remind OF (mirip); complain ABOUT (tak puas) vs complain OF (sakit); think ABOUT (pertimbangkan) vs think OF (ide/pendapat)."
        )
    )

    val unit135 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 135,
        title = "Verb + preposition 4: of / for / from / on",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 270–271 & kunci hlm. 365",
        summaryId = "Menguasai pasangan kata kerja dengan of, for, from, dan on, termasuk perbedaan 'pay for' vs 'pay a bill/fine/tax', serta 'blame somebody for' vs 'blame something on somebody'.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "verb + of",
                explanationId = "Gunakan 'of' setelah kata kerja menuduh, mencurigai, menyetujui, meninggal karena penyakit (of atau from), dan terdiri dari.",
                formulas = listOf(
                    "accuse / suspect somebody OF ...   |   approve / disapprove OF ...",
                    "die OF / FROM an illness   |   consist OF ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "The meal consisted of seven courses.",
                        indonesian = "Hidangan itu terdiri dari tujuh menu."
                    ),
                    LessonExample(
                        english = "The apartment consists of three rooms.",
                        indonesian = "Apartemen itu terdiri dari tiga kamar."
                    ),
                    LessonExample(
                        english = "Sue accused me of being selfish.",
                        indonesian = "Sue menuduh saya egois."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "verb + for (dan pengecualian pay & blame)",
                explanationId = "Gunakan 'for' setelah thank, forgive, apologise, pay (untuk barang/jasa), dan blame (menyalahkan seseorang atas sesuatu). Namun, untuk tagihan/denda/biaya/pajak/sewa kita tidak memakai 'for' ('pay a bill'). Untuk menyalahkan masalah pada seseorang, gunakan 'blame something ON somebody'.",
                formulas = listOf(
                    "thank / forgive somebody FOR ...   |   apologise (TO somebody) FOR ...",
                    "pay (somebody) FOR ...   vs   TANPA for: pay a bill / fine / fee / tax / rent",
                    "blame somebody FOR something   ↔   blame something ON somebody"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We paid the bill and left.",
                        indonesian = "Kami membayar tagihannya lalu pergi."
                    ),
                    LessonExample(
                        english = "I had to pay for the repairs.",
                        indonesian = "Saya harus membayar perbaikannya."
                    ),
                    LessonExample(
                        english = "Don't blame it on me.",
                        indonesian = "Jangan menyalahkan itu pada saya."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "verb + from",
                explanationId = "Gunakan 'from' setelah kata kerja 'suffer' (menderita sakit) dan 'protect' (melindungi dari bahaya/penyakit).",
                formulas = listOf(
                    "suffer FROM an illness",
                    "protect somebody / something FROM ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Vaccinations may protect you from a number of diseases.",
                        indonesian = "Vaksinasi dapat melindungi Anda dari sejumlah penyakit."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "verb + on",
                explanationId = "Gunakan 'on' setelah congratulate, compliment, live (hidup dari uang/makanan), depend, dan rely. Sebelum kata tanya when/where/how, preposisi 'on' setelah 'depend' boleh dihilangkan.",
                formulas = listOf(
                    "congratulate / compliment somebody ON ...",
                    "live ON money / food   |   rely ON ...",
                    "depend ON ...   (atau tanpa 'on': It depends (on) how much it is.)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "You can always rely on me.",
                        indonesian = "Kamu selalu bisa mengandalkan saya."
                    ),
                    LessonExample(
                        english = "I complimented her on her English.",
                        indonesian = "Saya memuji kemampuan bahasa Inggrisnya."
                    )
                ),
                noteId = "Hafalkan pasangan kontras: 'pay FOR the repairs' vs 'pay the bill'; 'blame me FOR it' vs 'blame it ON me'."
            )
        ),
        keyTakeaways = listOf(
            "verb + of: accuse/suspect of, approve/disapprove of, die of/from, consist of.",
            "verb + for: thank/forgive/apologise/pay for (tetapi TANPA for pada pay a bill/fine/fee/tax/rent).",
            "blame somebody FOR something vs blame something ON somebody; suffer/protect FROM; congratulate/compliment/live/depend/rely ON."
        )
    )
}
