package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons101To105 {

    val unit101 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 101,
        title = "Adjectives and adverbs 2 (well, fast, late, hard/hardly)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 202–203",
        summaryId = "Memahami perbedaan good vs well, kata yang bentuk adjective dan adverb-nya sama (fast, hard, late), makna lately, serta perbedaan penting antara hard (= dengan keras) dan hardly (= hampir tidak).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "good vs well",
                explanationId = "'good' adalah kata sifat (adjective) untuk menjelaskan kata benda, sedangkan 'well' adalah kata keterangan (adverb) untuk menjelaskan kata kerja. Selain itu, 'well' sering digabung dengan past participle (V3) seperti well-known, well-educated, well-paid, dan well-behaved. 'well' juga bisa menjadi adjective yang berarti 'sehat' (dalam kesehatan).",
                formulas = listOf(
                    "good (adjective)  →  noun / be + good",
                    "well (adverb)     →  verb + ... + well",
                    "well + V3         →  well-known, well-paid, well-behaved, well-educated",
                    "well (adjective)  →  'sehat' (be/feel well)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Your English is good. / You speak English well.",
                        indonesian = "Bahasa Inggrismu bagus. / Kamu berbicara bahasa Inggris dengan baik."
                    ),
                    LessonExample(
                        english = "Joe did well in his exams.",
                        indonesian = "Joe mengerjakan ujiannya dengan baik."
                    ),
                    LessonExample(
                        english = "I didn't sleep well last night.",
                        indonesian = "Saya tidak tidur nyenyak tadi malam."
                    ),
                    LessonExample(
                        english = "The children were very good. They were well behaved.",
                        indonesian = "Anak-anak itu sangat baik. Mereka berperilaku baik."
                    ),
                    LessonExample(
                        english = "'How are you today?' 'I'm very well, thanks.'",
                        indonesian = "'Bagaimana kabarmu hari ini?' 'Saya sangat sehat, terima kasih.'"
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "fast, hard, dan late (Adjective = Adverb)",
                explanationId = "Beberapa kata memiliki bentuk adjective dan adverb yang persis sama, seperti 'fast', 'hard', dan 'late'. Hati-hati dengan 'lately' yang bukan bentuk adverb dari 'late', melainkan berarti 'akhir-akhir ini'.",
                formulas = listOf(
                    "Adjective & Adverb sama:  fast / hard / late",
                    "✗  Kate works hardly.     ✓  Kate works hard.",
                    "lately = akhir-akhir ini (bukan 'dengan terlambat')"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Darren is a fast runner. / Darren can run fast.",
                        indonesian = "Darren adalah pelari cepat. / Darren bisa berlari dengan cepat."
                    ),
                    LessonExample(
                        english = "Kate works hard.",
                        indonesian = "Kate bekerja keras."
                    ),
                    LessonExample(
                        english = "Sorry I'm late. / I got up late.",
                        indonesian = "Maaf saya terlambat. / Saya bangun terlambat."
                    ),
                    LessonExample(
                        english = "Have you seen Kate lately?",
                        indonesian = "Apakah kamu melihat Kate akhir-akhir ini?"
                    ),
                    LessonExample(
                        english = "I haven't been to the cinema lately.",
                        indonesian = "Saya belum pergi ke bioskop akhir-akhir ini."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "hard vs hardly (= hampir tidak)",
                explanationId = "'hard' berarti 'dengan keras / sungguh-sungguh', sedangkan 'hardly' memiliki makna negatif yaitu 'hampir tidak' atau 'sangat sedikit'. 'hardly' biasanya diletakkan tepat sebelum kata kerja utama (atau sesudah modal verb seperti can/could).",
                formulas = listOf(
                    "hard   = dengan keras / gigih  →  verb + hard",
                    "hardly = hampir tidak          →  subject + hardly + verb",
                    "can / could + hardly + V1      →  I can hardly see."
                ),
                examples = listOf(
                    LessonExample(
                        english = "He tried hard to find a job. vs He hardly tried.",
                        indonesian = "Dia berusaha keras mencari pekerjaan. vs Dia hampir tidak berusaha."
                    ),
                    LessonExample(
                        english = "We hardly know each other.",
                        indonesian = "Kami hampir tidak saling mengenal."
                    ),
                    LessonExample(
                        english = "This coat is practically unused. I've hardly worn it.",
                        indonesian = "Mantel ini praktis belum terpakai. Saya hampir tidak pernah memakainya."
                    ),
                    LessonExample(
                        english = "It's really dark in here. I can hardly see.",
                        indonesian = "Di sini benar-benar gelap. Saya hampir tidak bisa melihat."
                    ),
                    LessonExample(
                        english = "My leg was hurting. I could hardly walk.",
                        indonesian = "Kaki saya sakit. Saya hampir tidak bisa berjalan."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "hardly + any / anything / ever",
                explanationId = "'hardly' sering dipasangkan dengan 'any', 'anybody', 'anyone', 'anything', 'anywhere' (bermakna hampir tidak ada apa-apa/siapa-siapa/di mana-mana), serta 'hardly ever' yang berarti 'hampir tidak pernah'.",
                formulas = listOf(
                    "hardly + any / anybody / anyone / anything / anywhere",
                    "hardly ever = hampir tidak pernah (= almost never)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "There's hardly anything in the fridge.",
                        indonesian = "Hampir tidak ada apa-apa di dalam kulkas."
                    ),
                    LessonExample(
                        english = "There's hardly anything to eat.",
                        indonesian = "Hampir tidak ada makanan untuk dimakan."
                    ),
                    LessonExample(
                        english = "I hardly ever go out.",
                        indonesian = "Saya hampir tidak pernah pergi keluar."
                    ),
                    LessonExample(
                        english = "Scott and Tracy hardly know each other.",
                        indonesian = "Scott dan Tracy hampir tidak saling mengenal."
                    )
                ),
                noteId = "Karena 'hardly' sudah bermakna negatif, jangan tambahkan 'not' di kalimat yang sama (✗ I don't hardly know her)."
            )
        ),
        keyTakeaways = listOf(
            "good = adjective; well = adverb (atau adjective yang berarti 'sehat'). Gunakan well + V3 (well-known, well-behaved).",
            "fast, hard, dan late memiliki bentuk adjective dan adverb yang sama. lately berarti 'akhir-akhir ini'.",
            "hardly berarti 'hampir tidak' (makna negatif) dan sering dipakai bersama can/could, any/anything, atau ever."
        )
    )

    val unit102 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 102,
        title = "so and such",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 204–205",
        summaryId = "Mempelajari penggunaan so dan such untuk penekanan makna ('begitu / sangat'), pola akibat so ... that / such ... that, serta ungkapan khusus seperti no such ..., so long vs such a long time, dan so much/many vs such a lot (of).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Rumus Dasar: so vs such",
                explanationId = "Gunakan 'so' sebelum adjective atau adverb yang berdiri sendiri (tanpa kata benda sesudahnya). Gunakan 'such' sebelum kata benda (noun), baik dengan maupun tanpa adjective di depannya. Untuk kata benda tunggal yang bisa dihitung, urutannya wajib 'such a/an' (bukan 'a such').",
                formulas = listOf(
                    "so + adjective / adverb",
                    "such + (adjective) + noun",
                    "✓  such a stupid story    ✗  a such stupid story"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The story was so stupid.",
                        indonesian = "Cerita itu begitu bodoh."
                    ),
                    LessonExample(
                        english = "Everything happened so quickly.",
                        indonesian = "Semuanya terjadi begitu cepat."
                    ),
                    LessonExample(
                        english = "It was such a stupid story.",
                        indonesian = "Itu adalah cerita yang sangat bodoh."
                    ),
                    LessonExample(
                        english = "They are such nice people.",
                        indonesian = "Mereka adalah orang-orang yang sangat baik."
                    ),
                    LessonExample(
                        english = "It was such a shock. / These are such lovely flowers.",
                        indonesian = "Itu benar-benar mengejutkan. / Ini adalah bunga-bunga yang sangat indah."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Pola so ... that dan such ... that",
                explanationId = "Untuk menyatakan sebab dan akibat ('begitu ... sehingga ...'), gunakan pola 'so + adj/adv + (that) ...' atau 'such + (adj) + noun + (that) ...'. Kata 'that' boleh dihilangkan dalam percakapan maupun tulisan santai.",
                formulas = listOf(
                    "so + adjective / adverb + (that) + klausa akibat",
                    "such + (adjective) + noun + (that) + klausa akibat"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I was so tired (that) I fell asleep.",
                        indonesian = "Saya begitu lelah sehingga saya tertidur."
                    ),
                    LessonExample(
                        english = "It was such nice weather (that) we spent the whole day on the beach.",
                        indonesian = "Cuacanya begitu bagus sehingga kami menghabiskan sepanjang hari di pantai."
                    ),
                    LessonExample(
                        english = "The bag was so heavy, she couldn't lift it.",
                        indonesian = "Tas itu begitu berat sehingga dia tidak bisa mengangkatnya."
                    ),
                    LessonExample(
                        english = "It was such horrible weather, we spent the whole day indoors.",
                        indonesian = "Cuacanya begitu buruk sehingga kami menghabiskan sepanjang hari di dalam ruangan."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Ungkapan Khusus dengan such",
                explanationId = "Kita menggunakan 'no such ...' untuk mengatakan bahwa sesuatu tidak ada atau tidak eksis. Selain itu, banyak frasa umum yang memakai 'such a/an' seperti such a shame, such a hurry, dan such a good time.",
                formulas = listOf(
                    "There's no such word / person / thing ...",
                    "such a good time / such a shame / in such a hurry / such an optimist"
                ),
                examples = listOf(
                    LessonExample(
                        english = "There's no such word.",
                        indonesian = "Tidak ada kata seperti itu."
                    ),
                    LessonExample(
                        english = "We had such a good time.",
                        indonesian = "Kami bersenang-senang sekali."
                    ),
                    LessonExample(
                        english = "It was such a shame you couldn't come.",
                        indonesian = "Sangat disayangkan kamu tidak bisa datang."
                    ),
                    LessonExample(
                        english = "Why are you in such a hurry?",
                        indonesian = "Kenapa kamu begitu terburu-buru?"
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Perbandingan Pasangan: so vs such",
                explanationId = "Perhatikan pasangan ungkapan waktu, jarak, dan jumlah berikut ini: 'so' dipakai bersama long, far, much, many, sedangkan 'such' dipakai bersama frasa kata benda (a long time, a long way, a lot of).",
                formulas = listOf(
                    "so long   ↔  such a long time",
                    "so far    ↔  such a long way",
                    "so much / so many  ↔  such a lot (of)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Why does it always take you such a long time to get ready?",
                        indonesian = "Kenapa kamu selalu butuh waktu begitu lama untuk bersiap-siap?"
                    ),
                    LessonExample(
                        english = "You're such an optimist.",
                        indonesian = "Kamu orang yang sangat optimis."
                    ),
                    LessonExample(
                        english = "Why did you buy such an expensive phone?",
                        indonesian = "Kenapa kamu membeli ponsel yang begitu mahal?"
                    )
                ),
                noteId = "Ingat: 'weather', 'news', 'information', 'furniture' adalah uncountable noun, jadi gunakan 'such nice weather' (bukan 'such a nice weather')."
            )
        ),
        keyTakeaways = listOf(
            "Gunakan so + adjective/adverb, tetapi such + (adjective) + noun.",
            "Untuk benda tunggal countable, selalu tulis 'such a/an ...' (bukan 'a such ...').",
            "Bandingkan: so long vs such a long time; so far vs such a long way; so much/many vs such a lot (of)."
        )
    )

    val unit103 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 103,
        title = "enough and too",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 206–207",
        summaryId = "Menguasai posisi enough (setelah adj/adv, sebelum noun) vs too (bermakna berlebihan), pola for somebody/something dan to do something, serta larangan mengulang objek it/them di akhir kalimat.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Posisi enough",
                explanationId = "'enough' (cukup) diletakkan SETELAH adjective atau adverb, tetapi diletakkan SEBELUM noun (kata benda). 'enough' juga bisa berdiri sendiri tanpa kata benda jika konteksnya sudah jelas.",
                formulas = listOf(
                    "adjective / adverb + enough   →  fit enough / long enough / hard enough",
                    "enough + noun                 →  enough money / enough chairs"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm not fit enough.",
                        indonesian = "Saya tidak cukup bugar."
                    ),
                    LessonExample(
                        english = "We've waited long enough.",
                        indonesian = "Kami sudah menunggu cukup lama."
                    ),
                    LessonExample(
                        english = "We have enough money. / There weren't enough chairs.",
                        indonesian = "Kami punya cukup uang. / Tidak ada cukup kursi."
                    ),
                    LessonExample(
                        english = "You don't work hard enough. / The space isn't wide enough.",
                        indonesian = "Kamu tidak bekerja cukup keras. / Ruangannya tidak cukup lebar."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Penggunaan too (= berlebihan)",
                explanationId = "'too' diletakkan sebelum adjective atau adverb untuk menyatakan sesuatu melebihi batas yang diinginkan atau dibutuhkan. Untuk jumlah kata benda, gunakan 'too much' (uncountable) atau 'too many' (countable jamak).",
                formulas = listOf(
                    "too + adjective / adverb   →  too hard / too small / too busy",
                    "too much + uncountable     ↔  too many + plural countable"
                ),
                examples = listOf(
                    LessonExample(
                        english = "You work too hard.",
                        indonesian = "Kamu bekerja terlalu keras."
                    ),
                    LessonExample(
                        english = "There's too much furniture and not enough space.",
                        indonesian = "Ada terlalu banyak perabotan dan tidak cukup ruang."
                    ),
                    LessonExample(
                        english = "I'm not tall enough.",
                        indonesian = "Saya tidak cukup tinggi."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "enough / too + for ... dan + to do ...",
                explanationId = "Baik 'enough' maupun 'too' dapat diikuti oleh 'for somebody/something' (untuk siapa/apa) dan/atau infinitive 'to do something' (untuk melakukan sesuatu).",
                formulas = listOf(
                    "enough / too ... + for somebody / something",
                    "enough / too ... + to + V1",
                    "too + adj + (for somebody) + to + V1"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Does Joe have enough experience for the job?",
                        indonesian = "Apakah Joe memiliki cukup pengalaman untuk pekerjaan itu?"
                    ),
                    LessonExample(
                        english = "That shirt is too small for you.",
                        indonesian = "Kemeja itu terlalu kecil untukmu."
                    ),
                    LessonExample(
                        english = "It's too far to walk home from here.",
                        indonesian = "Terlalu jauh untuk berjalan kaki pulang dari sini."
                    ),
                    LessonExample(
                        english = "She's not old enough to have a driving licence.",
                        indonesian = "Dia belum cukup umur untuk memiliki SIM."
                    ),
                    LessonExample(
                        english = "I'm afraid I'm too busy to talk to you now.",
                        indonesian = "Maaf, saya terlalu sibuk untuk berbicara denganmu sekarang."
                    ),
                    LessonExample(
                        english = "It's not warm enough to sit outside. / No, I'm too shy to be a politician.",
                        indonesian = "Tidak cukup hangat untuk duduk di luar. / Tidak, saya terlalu pemalu untuk menjadi politisi."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Jangan Ulangi Objek (it/them) di Akhir",
                explanationId = "Pada struktur 'too / enough ... to do', subjek di awal kalimat sudah menjadi objek dari kata kerja di akhir. Karena itu, JANGAN menambahkan kata ganti objek 'it' atau 'them' di belakang infinitive.",
                formulas = listOf(
                    "✓  The food was too hot to eat.",
                    "✗  The food was too hot to eat IT.",
                    "✓  This chair isn't strong enough to stand on."
                ),
                examples = listOf(
                    LessonExample(
                        english = "This coffee is too hot to drink.",
                        indonesian = "Kopi ini terlalu panas untuk diminum."
                    ),
                    LessonExample(
                        english = "These boxes are too heavy to carry.",
                        indonesian = "Kotak-kotak ini terlalu berat untuk dibawa."
                    ),
                    LessonExample(
                        english = "The situation is too complicated to explain.",
                        indonesian = "Situasinya terlalu rumit untuk dijelaskan."
                    ),
                    LessonExample(
                        english = "This sofa isn't big enough for three people (to sit on).",
                        indonesian = "Sofa ini tidak cukup besar untuk tiga orang (duduk di atasnya)."
                    )
                ),
                noteId = "Hati-hati juga saat menerjemahkan 'terlalu' — 'too' berbeda dari 'very'. 'too hot' artinya terlalu panas sampai tidak bisa diminum/dimakan."
            )
        ),
        keyTakeaways = listOf(
            "Urutan enough: adjective/adverb + enough, tetapi enough + noun.",
            "too diletakkan sebelum adjective/adverb dan bermakna berlebihan (lebih dari yang diinginkan).",
            "Pada pola too / enough ... to do, jangan ulangi kata ganti objek 'it' atau 'them' di akhir kalimat."
        )
    )

    val unit104 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 104,
        title = "quite, pretty, rather and fairly",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 208–209",
        summaryId = "Membedakan tingkat penekanan antara quite, pretty, rather, dan fairly (= lumayan / cukup), posisi kata sandang a/an, serta makna khusus quite = 'sepenuhnya / benar-benar' (completely).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "quite dan pretty (= lumayan / cukup)",
                explanationId = "'quite' dan 'pretty' memiliki arti mirip, yaitu lebih lemah dari 'very' tetapi lebih kuat dari 'a little'. 'pretty' lebih informal dan lebih umum dalam percakapan. Perhatikan posisi 'a/an': 'quite' diletakkan SEBELUM a/an, sedangkan 'pretty' berada SETELAH a/an.",
                formulas = listOf(
                    "quite + a/an + adjective + noun    →  quite an old house / quite a good job",
                    "a/an + pretty + adjective + noun   →  a pretty good job / a pretty cold wind",
                    "quite a + noun / quite a lot (of) / I quite like ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "She's quite famous. / She's pretty famous.",
                        indonesian = "Dia cukup terkenal."
                    ),
                    LessonExample(
                        english = "We live in quite an old house.",
                        indonesian = "Kami tinggal di rumah yang cukup tua."
                    ),
                    LessonExample(
                        english = "Sarah has quite a good job. / He has quite a good voice.",
                        indonesian = "Sarah punya pekerjaan yang cukup bagus. / Dia punya suara yang cukup bagus."
                    ),
                    LessonExample(
                        english = "We had to walk quite a long way. / There was quite a lot of traffic.",
                        indonesian = "Kami harus berjalan cukup jauh. / Ada cukup banyak kemacetan."
                    ),
                    LessonExample(
                        english = "There's a pretty cold wind. / I quite like tennis.",
                        indonesian = "Ada angin yang cukup dingin. / Saya lumayan suka tenis."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "rather (Hal Negatif / Positif Mengejutkan)",
                explanationId = "'rather' mirip dengan 'quite' dan 'pretty', tetapi lebih sering dipakai untuk hal atau ide negatif. Jika dipakai untuk hal positif, biasanya menunjukkan sesuatu yang mengejutkan atau lebih baik dari dugaan.",
                formulas = listOf(
                    "rather + adj negatif   →  rather cloudy / rather shy",
                    "rather + adj positif   →  bermakna 'ternyata cukup bagus' (mengejutkan)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It's rather cloudy.",
                        indonesian = "Cuacanya agak/cukup berawan."
                    ),
                    LessonExample(
                        english = "Paul is rather shy.",
                        indonesian = "Paul agak pemalu."
                    ),
                    LessonExample(
                        english = "These oranges are rather good.",
                        indonesian = "Jeruk-jeruk ini ternyata cukup enak."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "fairly (Lebih Lemah)",
                explanationId = "'fairly' adalah yang paling lemah di antara quite, pretty, dan rather. Jika kamu menyebut sesuatu 'fairly big', artinya cukup besar tetapi masih ada ruang untuk lebih baik/lebih besar.",
                formulas = listOf(
                    "Urutan kekuatan (lemah → kuat):  a little  <  fairly  <  quite / pretty / rather  <  very"
                ),
                examples = listOf(
                    LessonExample(
                        english = "My room is fairly big, but I'd prefer a bigger one.",
                        indonesian = "Kamar saya cukup besar, tapi saya lebih suka yang lebih besar."
                    ),
                    LessonExample(
                        english = "She started fairly recently.",
                        indonesian = "Dia mulai belum lama ini."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "quite = 'sepenuhnya / benar-benar' (completely)",
                explanationId = "Dengan kata sifat tertentu yang maknanya mutlak/penuh (seperti sure, right, true, clear, different, incredible, amazing, certain, wrong, safe, obvious, unnecessary, impossible), 'quite' berarti 'sepenuhnya / benar-benar' (completely). 'Not quite' berarti 'belum sepenuhnya'.",
                formulas = listOf(
                    "quite + sure / right / true / clear / different / safe / impossible / obvious / wrong / certain / amazing / incredible / unnecessary",
                    "I quite agree with you.   |   Not quite (= belum sepenuhnya)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Yes, quite sure. / You are quite right.",
                        indonesian = "Ya, sangat yakin. / Kamu benar sekali."
                    ),
                    LessonExample(
                        english = "She was quite different from what I expected.",
                        indonesian = "Dia benar-benar berbeda dari yang saya duga."
                    ),
                    LessonExample(
                        english = "The ladder is quite safe.",
                        indonesian = "Tangga ini benar-benar aman."
                    ),
                    LessonExample(
                        english = "I'm afraid I can't do what you ask. It's quite impossible.",
                        indonesian = "Maaf, saya tidak bisa melakukan apa yang kamu minta. Itu benar-benar mustahil."
                    ),
                    LessonExample(
                        english = "I quite agree with you.",
                        indonesian = "Saya sepenuhnya setuju denganmu."
                    )
                ),
                noteId = "Saat memakai 'quite' dengan kata sifat mutlak seperti 'impossible' atau 'right', nadanya berarti 100% penuh — bukan 'agak/lumayan'."
            )
        ),
        keyTakeaways = listOf(
            "Posisi artikel: 'quite a good job' (quite sebelum a/an) vs 'a pretty good job' (pretty sesudah a/an).",
            "rather sering dipakai untuk hal negatif (atau positif yang mengejutkan); fairly lebih lemah dari quite/rather/pretty.",
            "Dengan kata sifat seperti sure, right, safe, different, impossible, 'quite' berarti 'completely' (sepenuhnya)."
        )
    )

    val unit105 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 105,
        title = "Comparative 1 (cheaper, more expensive etc.)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 210–211",
        summaryId = "Memahami pembentukan dasar bentuk perbandingan (comparative): akhiran -er untuk kata pendek, -ier untuk akhiran -y, more ... untuk kata panjang dan adverb -ly, kata yang bisa keduanya, serta bentuk tidak beraturan (better, worse, further/farther).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Akhiran -er vs more ...",
                explanationId = "Untuk membentuk comparative, tambahkan '-er' pada kata sifat 1 suku kata (cheaper, faster, larger, thinner). Jika kata 2 suku kata berakhiran '-y', ubah '-y' menjadi '-ier' (luckier, earlier, easier, prettier). Untuk kata panjang (2+ suku kata) serta adverb berakhiran '-ly', gunakan 'more ...' di depannya.",
                formulas = listOf(
                    "1 suku kata          →  adj + -er       (cheaper, faster, larger, thinner)",
                    "2 suku kata (-y)     →  -y → -ier       (luckier, earlier, easier, prettier)",
                    "Kata panjang (2+)    →  more + adj      (more serious, more expensive)",
                    "Adverb (-ly)         →  more + adv      (more often, more slowly, more carefully)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "This restaurant is very expensive. Let's go somewhere cheaper.",
                        indonesian = "Restoran ini sangat mahal. Ayo pergi ke tempat yang lebih murah."
                    ),
                    LessonExample(
                        english = "The weather is too cold here. I'd like to live somewhere warmer.",
                        indonesian = "Cuaca di sini terlalu dingin. Saya ingin tinggal di tempat yang lebih hangat."
                    ),
                    LessonExample(
                        english = "Unfortunately the problem was more serious than we thought at first.",
                        indonesian = "Sayangnya masalahnya lebih serius daripada yang kami kira semula."
                    ),
                    LessonExample(
                        english = "Health and happiness are more important than money.",
                        indonesian = "Kesehatan dan kebahagiaan lebih penting daripada uang."
                    ),
                    LessonExample(
                        english = "Can you speak more slowly, please?",
                        indonesian = "Bisakah kamu berbicara lebih pelan?"
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Kata yang Bisa Memakai -er atau more",
                explanationId = "Beberapa kata sifat 2 suku kata yang umum bisa menggunakan akhiran '-er' MAUPUN 'more ...'. Keduanya benar dan sering digunakan.",
                formulas = listOf(
                    "clever / narrow / quiet / shallow / simple  →  -er  ATAU  more ...",
                    "Contoh:  quieter / more quiet   |   simpler / more simple"
                ),
                examples = listOf(
                    LessonExample(
                        english = "This street is quieter (or more quiet) than the main road.",
                        indonesian = "Jalan ini lebih tenang daripada jalan utama."
                    ),
                    LessonExample(
                        english = "Is there a simpler (or more simple) way to explain it?",
                        indonesian = "Apakah ada cara yang lebih sederhana untuk menjelaskannya?"
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Bentuk Tidak Beraturan (Irregular)",
                explanationId = "Beberapa adjective dan adverb memiliki bentuk comparative tidak beraturan yang wajib dihafalkan: good/well → better, bad/badly → worse, dan far → further atau farther. Catatan khusus: 'further' (bukan farther) juga berarti 'tambahan / lebih lanjut'.",
                formulas = listOf(
                    "good / well  →  better",
                    "bad / badly  →  worse",
                    "far          →  further / farther   (further juga = 'lebih lanjut / tambahan')"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Your work isn't very good. I'm sure you can do better.",
                        indonesian = "Pekerjaanmu tidak terlalu bagus. Saya yakin kamu bisa melakukan yang lebih baik."
                    ),
                    LessonExample(
                        english = "The traffic today is worse than usual.",
                        indonesian = "Lalu lintas hari ini lebih buruk dari biasanya."
                    ),
                    LessonExample(
                        english = "Let me know if you hear any further news.",
                        indonesian = "Beri tahu saya jika kamu mendengar berita lebih lanjut."
                    )
                ),
                noteId = "Jangan gabungkan 'more' dengan akhiran '-er' atau bentuk irregular (✗ more cheaper, ✗ more better)."
            )
        ),
        keyTakeaways = listOf(
            "1 suku kata pakai -er (thinner, larger); 2 suku kata berakhiran -y berubah menjadi -ier (easier, prettier).",
            "Kata panjang & adverb -ly memakai 'more ...' (more expensive, more slowly, more carefully).",
            "Irregular: good/well → better, bad/badly → worse, far → further/farther (further juga = tambahan)."
        )
    )
}
