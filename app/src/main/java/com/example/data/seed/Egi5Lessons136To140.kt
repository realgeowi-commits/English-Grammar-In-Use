package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons136To140 {

    val unit136 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 136,
        title = "Verb + preposition 5: in / into / with / to / on",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 272–273 & kunci hlm. 365",
        summaryId = "Menguasai kelompok kata kerja dengan preposisi in, into, with, to, dan on beserta perbedaan makna penting antara 'believe in' (percaya keberadaan/prinsip) vs 'believe' (percaya ucapan/berita), dan 'fill with' vs 'full of'.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "verb + in",
                explanationId = "Gunakan 'believe in' untuk percaya akan keberadaan atau prinsip sesuatu (believe in God/ghosts), sedangkan 'believe somebody/something' (tanpa 'in') berarti percaya pada ucapan atau berita. Kata kerja lain dengan 'in' adalah 'specialise in' dan 'succeed in'.",
                formulas = listOf(
                    "believe IN ...  (keberadaan/prinsip)   vs   believe somebody / something (ucapan/berita)",
                    "specialise IN ...   |   succeed IN ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "I don't believe in ghosts.",
                        indonesian = "Saya tidak percaya pada hantu."
                    ),
                    LessonExample(
                        english = "I couldn't believe the news.",
                        indonesian = "Saya tidak bisa memercayai berita itu."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "verb + into",
                explanationId = "Gunakan 'into' untuk kata kerja yang menunjukkan masuk secara paksa, membagi menjadi bagian-bagian, menabrak, atau menerjemahkan dari satu bahasa ke bahasa lain.",
                formulas = listOf(
                    "break INTO ...   |   divide / cut / split something INTO ...",
                    "crash / drive / bump / run INTO ...   |   translate FROM ... INTO ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "It's divided into four apartments.",
                        indonesian = "Bangunan itu dibagi menjadi empat apartemen."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "verb + with",
                explanationId = "Gunakan 'with' setelah collide, provide/supply somebody with something, dan fill something with. Perhatikan perbedaannya dengan kata sifat 'full OF'.",
                formulas = listOf(
                    "collide WITH ...   |   provide / supply somebody WITH ...",
                    "fill something WITH ...   (tapi kata sifat: full OF ...)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "A bus collided with a car.",
                        indonesian = "Sebuah bus bertabrakan dengan sebuah mobil."
                    ),
                    LessonExample(
                        english = "The school provides all its students with books.",
                        indonesian = "Sekolah menyediakan buku untuk semua siswanya."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "verb + to",
                explanationId = "Gunakan 'to' untuk membandingkan pilihan dengan 'prefer' dan mengundang seseorang ke suatu acara dengan 'invite'.",
                formulas = listOf(
                    "prefer one thing TO another",
                    "invite somebody TO a party / wedding"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I prefer tea to coffee.",
                        indonesian = "Saya lebih menyukai teh daripada kopi."
                    )
                )
            ),
            LessonSection(
                code = "E",
                heading = "verb + on",
                explanationId = "Gunakan 'on' setelah concentrate, spend (money/time), dan insist.",
                formulas = listOf(
                    "concentrate ON ...   |   spend (money) ON ...   |   insist ON ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "I spent eighty pounds on a pair of shoes.",
                        indonesian = "Saya menghabiskan delapan puluh pound untuk sepasang sepatu."
                    ),
                    LessonExample(
                        english = "Mark decided to concentrate on his studies.",
                        indonesian = "Mark memutuskan untuk berkonsentrasi pada studinya."
                    )
                ),
                noteId = "Hati-hati: 'fill something WITH water' (kata kerja), tetapi 'full OF water' (kata sifat); 'prefer tea TO coffee' (bukan 'than')."
            )
        ),
        keyTakeaways = listOf(
            "believe IN (keberadaan/prinsip) vs believe (berita/ucapan); specialise/succeed IN.",
            "break/divide/cut/split/crash/drive/bump/run/translate INTO; collide/provide/supply/fill WITH.",
            "prefer ... TO ..., invite ... TO ...; concentrate/spend/insist ON."
        )
    )

    val unit137 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 137,
        title = "Phrasal verbs 1: Introduction",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 274–275 & kunci hlm. 366",
        summaryId = "Pengantar phrasal verbs (verb + in/out/on/off/up/down/away/back), pola phrasal verb + preposition, dan aturan krusial posisi objek kata benda vs kata ganti (it, them, me, him, her, us).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Pengertian Phrasal Verbs",
                explanationId = "Phrasal verb adalah gabungan kata kerja (verb) dengan kata kecil seperti in, out, on, off, up, down, away, atau back. Beberapa phrasal verb memiliki makna kiasan/khusus yang berbeda dari kata aslinya.",
                formulas = listOf(
                    "verb + adverb particle  →  get on | drive off | come back | turn round",
                    "Makna khusus:  break down (mogok) | find out (mengetahui) | take off (lepas landas)",
                    "               give up (menyerah) | get on (berjalan/berkembang) | get by (bertahan/cukup)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The car broke down on the motorway.",
                        indonesian = "Mobil itu mogok di jalan tol."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Phrasal Verb + Preposition",
                explanationId = "Beberapa phrasal verb diikuti oleh preposisi tambahan sebelum objeknya (3 kata sekaligus).",
                formulas = listOf(
                    "look up at ...  |  run away from ...  |  keep up with ...  |  look forward to ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "You're walking too fast. I can't keep up with you.",
                        indonesian = "Kamu berjalan terlalu cepat. Saya tidak bisa mengimbangimu."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Posisi Objek (Kata Benda vs Kata Ganti)",
                explanationId = "Ini adalah aturan paling penting pada phrasal verbs: jika objeknya berupa kata benda (the light, my shoes, the TV), objek boleh diletakkan di TENGAH atau di AKHIR. Namun jika objeknya berupa kata ganti (it, them, me, him, her, us), objek WAJIB diletakkan di TENGAH.",
                formulas = listOf(
                    "Noun object     →  ✓  I turned on the light.   |   ✓  I turned the light on.",
                    "Pronoun object  →  ✓  I turned it on.          |   ✗  I turned on it.",
                    "Contoh wajib tengah:  take them off  |  Don't wake her up  |  don't throw it away"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I turned on the light. / I turned the light on.",
                        indonesian = "Saya menyalakan lampunya."
                    ),
                    LessonExample(
                        english = "We can turn the TV off. / We can turn off the TV.",
                        indonesian = "Kita bisa mematikan TV-nya."
                    ),
                    LessonExample(
                        english = "Don't throw it away.",
                        indonesian = "Jangan membuangnya."
                    ),
                    LessonExample(
                        english = "Can you wake me up at 6.30?",
                        indonesian = "Bisakah kamu membangunkan saya jam 6.30?"
                    ),
                    LessonExample(
                        english = "I don't want to wake her up.",
                        indonesian = "Saya tidak ingin membangunkannya."
                    )
                ),
                noteId = "Aturan emas: Pronoun (it/them/me/him/her/us) selalu berada DI ANTARA verb dan particle (turn IT on, wake ME up, throw IT away)."
            )
        ),
        keyTakeaways = listOf(
            "Phrasal verb = verb + particle (in/out/on/off/up/down/away/back), sering memiliki makna khusus seperti break down, take off, give up.",
            "Kombinasi 3 kata: look up at, run away from, keep up with, look forward to.",
            "Objek kata benda boleh di tengah atau akhir, tetapi objek kata ganti WAJIB di tengah."
        )
    )

    val unit138 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 138,
        title = "Phrasal verbs 2: in / out",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 276–277 & kunci hlm. 366",
        summaryId = "Mempelajari pasangan berlawanan 'in' vs 'out' pada gerak masuk/keluar serta berbagai phrasal verb populer dengan 'in' (fill in, drop in, join in, take in, plug in) dan 'out' (eat out, drop out, get out of, leave out, cross out).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Perbandingan in vs out (Masuk & Keluar)",
                explanationId = "Gunakan 'in' untuk gerakan masuk ke dalam ruangan, kendaraan, atau proses check-in; gunakan 'out' untuk gerakan keluar atau check-out.",
                formulas = listOf(
                    "in   →  get in | let yourself in | dive in | move in (into a flat) | check in",
                    "out  →  get out | locked out | climb out (of the pool) | look out | check out (of the hotel)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We checked out of the hotel.",
                        indonesian = "Kami melakukan check-out dari hotel."
                    ),
                    LessonExample(
                        english = "Thieves broke into the house.",
                        indonesian = "Pencuri membobol masuk ke dalam rumah."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Kata Kerja Lain + in",
                explanationId = "Beberapa phrasal verb penting dengan 'in': mengisi formulir, mampir, bergabung dalam aktivitas, menipu, dan mencolokkan kabel listrik.",
                formulas = listOf(
                    "fill in / fill out (a form)   |   plug in (listrik)",
                    "drop in (mampir tanpa janji)  |   join in (ikut bergabung)  |   take somebody in (menipu)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Don't be taken in by him.",
                        indonesian = "Jangan sampai tertipu olehnya."
                    ),
                    LessonExample(
                        english = "You haven't plugged the fridge in.",
                        indonesian = "Kamu belum mencolokkan kulkasnya."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Kata Kerja Lain + out",
                explanationId = "Phrasal verb penting dengan 'out' untuk makan di luar, berhenti sebelum selesai, menghindar dari tugas, melewatkan, dan mencoret.",
                formulas = listOf(
                    "eat out (makan di restoran)   |   drop out of college / a course / a race",
                    "get out of something (menghindar dari janji/tugas)",
                    "leave something out (melewatkan)   |   cross something out (mencoret)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Lisa eats out a lot.",
                        indonesian = "Lisa sering makan di luar."
                    ),
                    LessonExample(
                        english = "Just cross it out and correct it.",
                        indonesian = "Coret saja lalu perbaiki."
                    ),
                    LessonExample(
                        english = "Why did you drop out of college?",
                        indonesian = "Mengapa kamu berhenti kuliah?"
                    )
                ),
                noteId = "Ingat posisi kata ganti: 'cross IT out', 'leave IT out', 'plug IT in', 'fill IT in'."
            )
        ),
        keyTakeaways = listOf(
            "check in ↔ check out (of the hotel); move in ↔ locked out / get out.",
            "fill in/out (mengisi formulir), drop in (mampir), join in (ikut), take somebody in (menipu), plug in (mencolokkan listrik).",
            "eat out, drop out of, get out of, leave something out, cross something out."
        )
    )

    val unit139 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 139,
        title = "Phrasal verbs 3: out",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 278–279 & kunci hlm. 366",
        summaryId = "Mempelajari makna 'out' untuk api/lampu yang padam, empat arti penting 'work out', serta ungkapan populer dengan 'out' seperti carry out, point out, sort out, find out, turn out to be, hand out, run out of, dan try out.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "out (= padam / mati)",
                explanationId = "Gunakan 'out' untuk menyatakan api, lampu, lilin, atau rokok menjadi mati/padam.",
                formulas = listOf(
                    "go out (padam sendiri)   |   put out (a fire / cigarette / light)",
                    "turn out (a light)       |   blow out (a candle)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "All the lights went out.",
                        indonesian = "Semua lampunya padam."
                    ),
                    LessonExample(
                        english = "It took firefighters two hours to put out the fire.",
                        indonesian = "Petugas pemadam kebakaran membutuhkan dua jam untuk memadamkan api."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Empat Arti 'work out'",
                explanationId = "'work out' memiliki empat penggunaan sangat umum dalam bahasa Inggris sehari-hari.",
                formulas = listOf(
                    "1. Berolahraga di gym          →  work out twice a week",
                    "2. Berjalan lancar / berhasil   →  Things didn't work out.",
                    "3. Menghitung                   →  work out at £32.45 each / work it out in my head",
                    "4. Memecahkan masalah           →  figure out / work out a solution"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Things didn't work out.",
                        indonesian = "Segalanya tidak berjalan sesuai rencana."
                    ),
                    LessonExample(
                        english = "It worked out at £32.45 each.",
                        indonesian = "Hasil hitungannya masing-masing £32,45."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Ungkapan Penting + out",
                explanationId = "Hafalkan makna praktis phrasal verb berikut yang sering muncul dalam percakapan, berita, dan pekerjaan.",
                formulas = listOf(
                    "carry out (an order / experiment / survey / investigation)",
                    "point something out (menunjukkan)   |   sort something out (membereskan)",
                    "find out (mencari tahu)             |   turn out to be ... (ternyata)",
                    "give / hand things out (membagikan) |   run out of something (kehabisan)  |  try out (menguji coba)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We ran out of time.",
                        indonesian = "Kami kehabisan waktu."
                    ),
                    LessonExample(
                        english = "Someone pointed out the difference.",
                        indonesian = "Seseorang menunjukkan perbedaannya."
                    ),
                    LessonExample(
                        english = "She turned out to be Swedish.",
                        indonesian = "Dia ternyata orang Swedia."
                    ),
                    LessonExample(
                        english = "Let's try it out.",
                        indonesian = "Mari kita uji coba."
                    )
                ),
                noteId = "Perhatikan: 'run out of' selalu memakai 'of' sebelum benda yang habis (run out of time / petrol / money)."
            )
        ),
        keyTakeaways = listOf(
            "out = padam: go out, put out a fire, turn out a light, blow out a candle.",
            "4 arti work out: olahraga di gym, berjalan lancar, menghitung, memecahkan masalah.",
            "carry out, point out, sort out, find out, turn out to be, give/hand out, run out of, try out."
        )
    )

    val unit140 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 140,
        title = "Phrasal verbs 4: on / off (1)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 280–281 & kunci hlm. 366",
        summaryId = "Menguasai penggunaan 'on' dan 'off' untuk lampu/alat listrik, acara dan perjalanan (go on, call off, put off, set off, take off, see off), pakaian (put on, try on, take off), dan ungkapan pergi (be off, walk/run/drive off).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Lampu & Peralatan",
                explanationId = "Gunakan 'on' untuk menyalakan dan 'off' untuk mematikan lampu, musik, TV, atau ketel listrik.",
                formulas = listOf(
                    "put the light on / leave the light on",
                    "turn / switch the light on / off",
                    "put music on   |   put the kettle on"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I put the kettle on.",
                        indonesian = "Saya menyalakan ketel untuk merebus air."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Acara & Perjalanan",
                explanationId = "Phrasal verb dengan 'on' dan 'off' sangat sering dipakai untuk jadwal acara, pembatalan, penundaan, dan keberangkatan.",
                formulas = listOf(
                    "go on (terjadi)   |   call something off (membatalkan)",
                    "put something off / put off doing something (menunda)",
                    "set off (berangkat)  |  take off (lepas landas)  |  see somebody off (mengantar keberangkatan)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "What's going on?",
                        indonesian = "Apa yang sedang terjadi?"
                    ),
                    LessonExample(
                        english = "The weather was too bad for the plane to take off.",
                        indonesian = "Cuacanya terlalu buruk sehingga pesawat tidak bisa lepas landas."
                    ),
                    LessonExample(
                        english = "We set off early.",
                        indonesian = "Kami berangkat pagi-pagi."
                    ),
                    LessonExample(
                        english = "The wedding has been called off.",
                        indonesian = "Pernikahannya telah dibatalkan."
                    ),
                    LessonExample(
                        english = "I keep putting it off.",
                        indonesian = "Saya terus menundanya."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Pakaian & Pergi",
                explanationId = "Gunakan 'put on' untuk mengenakan atau bertambah berat badan, 'try on' untuk mencoba pakaian, 'take off' untuk melepas pakaian, dan 'be off / walk off / drive off' untuk pergi.",
                formulas = listOf(
                    "put on (clothes / glasses / weight)   |   try on (clothes)   |   take off (clothes)",
                    "be off (to Paris / on holiday)        |   walk / run / drive / ride / go off"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Tim needs to put on weight.",
                        indonesian = "Tim perlu menambah berat badan."
                    )
                ),
                noteId = "Bedakan: 'call off' (= membatalkan sama sekali) vs 'put off' (= menunda ke waktu lain). Setelah 'put off', kata kerja berikutnya selalu bentuk -ing (put off doing)."
            )
        ),
        keyTakeaways = listOf(
            "Lampu/alat: put/turn/switch on/off, leave the light on, put the kettle/music on.",
            "Acara/perjalanan: go on, call off (batal), put off (+ -ing, tunda), set off, take off, see somebody off.",
            "Pakaian & pergi: put on clothes/weight, try on, take off, be off (to ... / on holiday)."
        )
    )
}
