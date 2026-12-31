package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons141To145 {

    val unit141 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 141,
        title = "Phrasal verbs 5: on / off (2)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 282–283 & kunci hlm. 366",
        summaryId = "Menguasai phrasal verbs lanjutan dengan 'on' (= melanjutkan aktivitas), variasi makna 'get on' (berkembang, akur, melanjutkan pekerjaan), serta ungkapan penting dengan 'off' (doze/nod off, go off, show off, tell off, finish off, rip off, put off).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "verb + on (= melanjutkan)",
                explanationId = "Gunakan 'on' setelah kata kerja seperti go, keep, drive, walk, play, atau carry untuk menyatakan terus melakukan atau melanjutkan suatu tindakan.",
                formulas = listOf(
                    "go on / carry on (doing something)       |  go on with / carry on with something",
                    "keep (on) doing something                |  drive on / walk on / play on"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The music stopped, but they kept on dancing.",
                        indonesian = "Musiknya berhenti, tetapi mereka terus menari."
                    ),
                    LessonExample(
                        english = "Carry on with your work while I'm away.",
                        indonesian = "Lanjutkan pekerjaanmu selama saya pergi."
                    ),
                    LessonExample(
                        english = "We didn't stop for lunch. We drove on to the next town.",
                        indonesian = "Kami tidak berhenti untuk makan siang. Kami terus berkendara ke kota berikutnya."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Tiga Makna Penting 'get on'",
                explanationId = "'get on' sangat sering dipakai dalam percakapan sehari-hari dengan tiga arti berbeda tergantung konteks dan preposisi pasangannya.",
                formulas = listOf(
                    "1. get on (tanpa objek)             →  berkembang / berjalan (How are you getting on?)",
                    "2. get on (with somebody)           →  akur / berhubungan baik",
                    "3. get on with something            →  melanjutkan pekerjaan (terutama setelah jeda)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "How are you getting on in your new job?",
                        indonesian = "Bagaimana perkembanganmu di pekerjaan barumu?"
                    ),
                    LessonExample(
                        english = "We all get on really well together.",
                        indonesian = "Kami semua sangat akur bersama."
                    ),
                    LessonExample(
                        english = "I must get on with my homework now.",
                        indonesian = "Saya harus melanjutkan pekerjaan rumah saya sekarang."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "verb + off (Beragam Makna Populer)",
                explanationId = "Hafalkan ungkapan 'verb + off' berikut yang sering muncul dalam situasi sehari-hari, kantor, dan belanja.",
                formulas = listOf(
                    "doze off / drop off / nod off     →  tertidur tanpa sengaja",
                    "go off                            →  alarm/bel berbunyi",
                    "show off                          →  pamer",
                    "tell somebody off                 →  memarahi / menegur keras",
                    "finish something off              →  menyelesaikan bagian akhir",
                    "rip somebody off / be ripped off  →  menipu / membayar terlalu mahal",
                    "put somebody off (doing) something → membuat hilang minat"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I have a few things to finish off.",
                        indonesian = "Saya punya beberapa hal yang harus diselesaikan."
                    ),
                    LessonExample(
                        english = "I think he was ripped off.",
                        indonesian = "Saya rasa dia ditipu (membayar kemahalan)."
                    ),
                    LessonExample(
                        english = "The fire alarm went off.",
                        indonesian = "Alarm kebakarannya berbunyi."
                    ),
                    LessonExample(
                        english = "Ben was told off by his boss.",
                        indonesian = "Ben dimarahi oleh bosnya."
                    ),
                    LessonExample(
                        english = "We were put off by the long queue.",
                        indonesian = "Kami kehilangan minat karena antrean yang panjang."
                    ),
                    LessonExample(
                        english = "I nearly dozed off at my desk.",
                        indonesian = "Saya hampir tertidur di meja kerja saya."
                    )
                ),
                noteId = "Ingat posisi kata ganti: 'tell him off', 'finish it off', 'rip us off', 'put me off'. Setelah 'put somebody off', gunakan bentuk -ing (put me off buying it)."
            )
        ),
        keyTakeaways = listOf(
            "verb + on = melanjutkan: go on, carry on (with), keep (on) doing, drive/walk/play on.",
            "3 arti get on: berkembang (How are you getting on?), akur (get on with somebody), melanjutkan kerja (get on with something).",
            "verb + off: doze/drop/nod off, go off (alarm), show off, tell off, finish off, rip off, put off (hilang minat)."
        )
    )

    val unit142 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 142,
        title = "Phrasal verbs 6: up / down",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 284–285 & kunci hlm. 367",
        summaryId = "Mempelajari pasangan berlawanan 'up' vs 'down', kata kerja tentang merobohkan/rusak/menolak (knock down, blow down, cut down, burn down, break down, turn down), serta ungkapan mengurangi dan mencatat.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Pasangan Berlawanan up vs down",
                explanationId = "Banyak phrasal verbs memiliki pasangan arah naik/pasang (up) dan turun/lepas (down).",
                formulas = listOf(
                    "put something up    ↔  take something down    (memasang ↔ menurunkan)",
                    "pick something up   ↔  put something down     (mengangkat/mengambil ↔ meletakkan)",
                    "stand up            ↔  sit / bend / lie down  (berdiri ↔ duduk/membungkuk/berbaring)",
                    "turn something up   ↔  turn something down    (membesarkan ↔ mengecilkan volume/suhu)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'm going to take this picture down.",
                        indonesian = "Saya akan menurunkan lukisan ini."
                    ),
                    LessonExample(
                        english = "The music is too loud. Can you turn it down?",
                        indonesian = "Musiknya terlalu keras. Bisakah kamu mengecilkannya?"
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Merobohkan, Rusak, dan Menolak (+ down)",
                explanationId = "Gunakan 'down' untuk menyatakan bangunan/pohon roboh atau terbakar habis, kendaraan/hubungan rusak, dan menolak tawaran atau lamaran.",
                formulas = listOf(
                    "knock down (a building) / be knocked down by a car   |   blow something down",
                    "cut something down (menebang)   |   burn down (terbakar habis)",
                    "break down (mogok / hubungan kandas)",
                    "turn somebody / something down (menolak lamaran / tawaran / undangan)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Sarah was turned down for medical school.",
                        indonesian = "Sarah ditolak masuk sekolah kedokteran."
                    ),
                    LessonExample(
                        english = "A lot of old buildings are being knocked down.",
                        indonesian = "Banyak bangunan tua sedang dirobohkan."
                    ),
                    LessonExample(
                        english = "Our car broke down on the way home.",
                        indonesian = "Mobil kami mogok dalam perjalanan pulang."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Berkurang, Tenang, & Tutup (+ down)",
                explanationId = "Phrasal verb dengan 'down' juga dipakai untuk menurunkan kecepatan, menenangkan emosi, mengurangi konsumsi, dan menutup usaha secara permanen.",
                formulas = listOf(
                    "slow down (melambat)   |   calm (somebody) down (tenang / menenangkan)",
                    "cut down (on something) (mengurangi konsumsi / pengeluaran)",
                    "close down / shut down  (tutup permanen untuk toko/pabrik/usaha)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I tried to calm him down.",
                        indonesian = "Saya mencoba menenangkannya."
                    ),
                    LessonExample(
                        english = "I'm going to cut down on things I don't need.",
                        indonesian = "Saya akan mengurangi membeli barang-barang yang tidak saya butuhkan."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Mengecewakan & Mencatat (+ down)",
                explanationId = "Dua ungkapan sangat penting dalam keseharian dan dunia kerja adalah 'let somebody down' dan 'write something down'.",
                formulas = listOf(
                    "let somebody down     →  mengecewakan seseorang",
                    "write something down  →  mencatat di kertas / buku"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I don't want to let her down.",
                        indonesian = "Saya tidak ingin mengecewakannya."
                    ),
                    LessonExample(
                        english = "I should have written it down.",
                        indonesian = "Seharusnya saya mencatatnya."
                    )
                ),
                noteId = "Bedakan 'cut down a tree' (menebang pohon) dengan 'cut down ON sugar/coffee' (mengurangi konsumsi gula/kopi)."
            )
        ),
        keyTakeaways = listOf(
            "Pasangan: put up ↔ take down, pick up ↔ put down, stand up ↔ sit/bend/lie down, turn up ↔ turn down.",
            "Roboh/rusak/tolak: knock down, blow down, cut down, burn down, break down, turn down (menolak).",
            "Berkurang/lainnya: slow down, calm down, cut down on, close/shut down, let somebody down, write down."
        )
    )

    val unit143 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 143,
        title = "Phrasal verbs 7: up (1)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 286–287 & kunci hlm. 367",
        summaryId = "Mengenal kelompok phrasal verbs populer dengan 'up' bagian 1: menghampiri (go/come/walk up to), mendirikan dan merapikan (set up, grow up, clean/tidy up, take up, bring up, wash up), hingga menyusul, muncul, dan menyerah.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Menghampiri & Merapikan (+ up)",
                explanationId = "Gunakan 'up to' untuk bergerak mendekati seseorang atau sesuatu, dan 'up' untuk menyelesaikan pembersihan/perapian secara menyeluruh.",
                formulas = listOf(
                    "go / come / walk up (to ...)   →  menghampiri",
                    "clean / clear / tidy up        →  membersihkan / merapikan",
                    "wash up                        →  mencuci piring"
                ),
                examples = listOf(
                    LessonExample(
                        english = "A man came up to me in the street and asked for directions.",
                        indonesian = "Seorang pria menghampiri saya di jalan dan menanyakan arah."
                    ),
                    LessonExample(
                        english = "I'll cook dinner if you wash up afterwards.",
                        indonesian = "Saya akan memasak makan malam jika kamu mencuci piring setelahnya."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Memulai, Tumbuh, & Membesarkan (+ up)",
                explanationId = "Phrasal verb berikut sering dipakai untuk kehidupan pribadi, hobi, karier, dan keluarga.",
                formulas = listOf(
                    "set up            →  mendirikan / memulai (bisnis, situs web, sistem)",
                    "grow up           →  tumbuh dewasa",
                    "take up           →  mulai menekuni (hobi) / memakan (ruang/waktu)",
                    "bring up a child  →  membesarkan / mengasuh anak"
                ),
                examples = listOf(
                    LessonExample(
                        english = "A friend helped her to set up her website.",
                        indonesian = "Seorang teman membantunya membuat situs webnya."
                    ),
                    LessonExample(
                        english = "I'm thinking of taking up tennis.",
                        indonesian = "Saya sedang berpikir untuk mulai bermain tenis."
                    ),
                    LessonExample(
                        english = "I was brought up by my grandparents.",
                        indonesian = "Saya dibesarkan oleh kakek-nenek saya."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Muncul, Menghabiskan, & Mengatur (+ up)",
                explanationId = "Gunakan ungkapan-ungkapan berikut saat membicarakan kedatangan, stok barang, dan jadwal pertemuan.",
                formulas = listOf(
                    "turn up / show up   →  muncul / datang",
                    "use something up    →  menghabiskan stok sampai habis",
                    "fix up a meeting    →  mengatur / menetapkan pertemuan"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Tom didn't turn up at the meeting.",
                        indonesian = "Tom tidak muncul di rapat itu."
                    ),
                    LessonExample(
                        english = "We've used up all the milk.",
                        indonesian = "Kami sudah menghabiskan semua susu."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Menyusul, Mengimbangi, & Berakhir (+ up)",
                explanationId = "Perhatikan preposisi 'with' pada 'catch up with' dan 'keep up with'.",
                formulas = listOf(
                    "catch up (with somebody)  →  menyusul",
                    "keep up (with somebody)   →  mengimbangi kecepatan / perkembangan",
                    "end up                    →  berakhir (di suatu tempat/keadaan)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "He managed to catch up with them.",
                        indonesian = "Dia berhasil menyusul mereka."
                    ),
                    LessonExample(
                        english = "He couldn't keep up with her.",
                        indonesian = "Dia tidak bisa mengimbangi kecepatannya."
                    )
                )
            ),
            LessonSection(
                code = "E",
                heading = "Membentuk & Menyerah (+ up)",
                explanationId = "Dua phrasal verb bernilai tinggi yang sering muncul di bacaan akademik maupun percakapan.",
                formulas = listOf(
                    "make up / be made up of   →  membentuk / terdiri dari",
                    "give up                   →  menyerah / berhenti melakukan sesuatu"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Students make up 20 per cent of the population.",
                        indonesian = "Mahasiswa membentuk 20 persen dari populasi."
                    ),
                    LessonExample(
                        english = "Don't give up trying!",
                        indonesian = "Jangan menyerah untuk mencoba!"
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "go/come/walk up (to), set up (mendirikan), grow up (dewasa), clean/clear/tidy up, take up (hobi/ruang/waktu), bring up a child, wash up.",
            "turn up / show up (muncul), use something up (habiskan), fix up a meeting (mengatur jadwal).",
            "catch up with (menyusul), keep up with (mengimbangi), end up (berakhir), make up / be made up of, give up (menyerah)."
        )
    )

    val unit144 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 144,
        title = "Phrasal verbs 8: up (2)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 288–289 & kunci hlm. 367",
        summaryId = "Melanjutkan daftar phrasal verbs penting dengan 'up': bring up a topic, make up (mengarang), save up, tear up, break/split up, do up, look up, put up with, clear up, come up (with), cheer up, blow up, hold up, dan mix up.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Topik, Cerita, Tabungan, & Merobek (+ up)",
                explanationId = "Perhatikan bahwa 'bring up' di sini berarti mengangkat topik pembicaraan (berbeda dari 'bring up a child' di Unit 143).",
                formulas = listOf(
                    "bring up a topic        →  mengangkat topik pembicaraan",
                    "make something up       →  mengarang cerita / alasan",
                    "save up (for something) →  menabung (untuk membeli sesuatu)",
                    "tear something up       →  merobek-robek"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I don't think that story is true. He made it up.",
                        indonesian = "Saya rasa cerita itu tidak benar. Dia mengarangnya."
                    ),
                    LessonExample(
                        english = "We're saving up for a holiday.",
                        indonesian = "Kami sedang menabung untuk liburan."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Berpisah, Mengancingkan, & Merenovasi (+ up)",
                explanationId = "'do up' memiliki dua arti praktis: mengancingkan/mengikat pakaian serta merenovasi ruangan/bangunan.",
                formulas = listOf(
                    "break up / split up               →  putus / berpisah",
                    "do up a coat / shoelace           →  mengancingkan / mengikat",
                    "do up a building / room           →  merenovasi / mempercantik"
                ),
                examples = listOf(
                    LessonExample(
                        english = "They decided to split up after five years.",
                        indonesian = "Mereka memutuskan untuk berpisah setelah lima tahun."
                    ),
                    LessonExample(
                        english = "It's cold outside. Do up your coat.",
                        indonesian = "Di luar dingin. Kancingkan mantelmu."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Mencari Info, Menoleransi, & Cuaca (+ up)",
                explanationId = "Hafalkan 'look something up' (kamus/referensi) dan 'put up with' (bersabar menghadapi sesuatu yang mengganggu).",
                formulas = listOf(
                    "look something up (in a dictionary)   →  mencari arti/informasi",
                    "put up with something                 →  menoleransi / bersabar menghadapi",
                    "clear up                              →  cuaca cerah kembali",
                    "beat somebody up                      →  memukuli seseorang"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'll have to look it up.",
                        indonesian = "Saya harus mencarinya (di kamus/referensi)."
                    ),
                    LessonExample(
                        english = "I don't see why I should put up with it.",
                        indonesian = "Saya tidak mengerti mengapa saya harus menoleransinya."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Ide, Menghibur, Hambatan, & Tertukar (+ up)",
                explanationId = "Perhatikan perbedaan 'come up' (muncul dalam pembicaraan) vs 'come up with' (menemukan ide/solusi).",
                formulas = listOf(
                    "come up (topik muncul)  |  come up with an idea / solution (menemukan ide)",
                    "cheer (somebody) up     →  menghibur / menjadi ceria",
                    "blow up                 →  meledak / diledakkan",
                    "hold up                 →  menghambat / terjebak macet",
                    "mix up / get mixed up   →  tertukar / keliru"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Lisa was late because she was held up in the traffic.",
                        indonesian = "Lisa terlambat karena terjebak macet."
                    ),
                    LessonExample(
                        english = "We took him out for a meal to cheer him up.",
                        indonesian = "Kami mengajaknya makan di luar untuk menghiburnya."
                    ),
                    LessonExample(
                        english = "The ship blew up and sank.",
                        indonesian = "Kapal itu meledak dan tenggelam."
                    ),
                    LessonExample(
                        english = "I got the dates mixed up.",
                        indonesian = "Tanggal-tanggal saya tertukar/keliru."
                    ),
                    LessonExample(
                        english = "We managed to come up with a solution.",
                        indonesian = "Kami berhasil menemukan sebuah solusi."
                    )
                ),
                noteId = "Aturan objek kata ganti tetap berlaku: 'look IT up', 'cheer HIM up', 'make IT up', 'tear IT up'."
            )
        ),
        keyTakeaways = listOf(
            "bring up a topic, make up (mengarang), save up (menabung), tear up (merobek), break/split up, do up (kancing/renovasi).",
            "look up (kamus), put up with (menoleransi), clear up (cuaca cerah), beat up.",
            "come up (with an idea), cheer somebody up, blow up (meledak), hold up (terhambat), mix up / get mixed up (tertukar)."
        )
    )

    val unit145 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 145,
        title = "Phrasal verbs 9: away / back",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 290–291 & kunci hlm. 367",
        summaryId = "Membandingkan arah 'away' (= menjauh/pergi) vs 'back' (= kembali), serta menguasai ungkapan penting seperti keep away, give/put/throw away, get away (with), call back, get back to, look back on, dan pay back.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Perbandingan away (Menjauh) vs back (Kembali)",
                explanationId = "Gunakan 'away' untuk gerakan menjauh atau meninggalkan tempat; gunakan 'back' untuk kembali ke tempat semula atau mengembalikan sesuatu.",
                formulas = listOf(
                    "away  →  go / drive / fly / blow / take / walk / run / look away",
                    "back  →  be / walk / go / come / get / take back  |  give / put something back"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I dropped a £20 note and it blew away.",
                        indonesian = "Saya menjatuhkan uang kertas £20 dan uang itu terbang terbawa angin."
                    ),
                    LessonExample(
                        english = "Don't forget to give the book back.",
                        indonesian = "Jangan lupa mengembalikan bukunya."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Kata Kerja Lain + away",
                explanationId = "Beberapa phrasal verb populer dengan 'away' dipakai untuk menjaga jarak, memberi gratis, merapikan, membuang, dan lolos dari hukuman.",
                formulas = listOf(
                    "keep away (from ...)         →  menjauh dari",
                    "give something away          →  memberikan secara gratis",
                    "put something away           →  merapikan / menyimpan ke tempatnya",
                    "throw something away         →  membuang",
                    "get away                     →  kabur / lolos",
                    "get away with something      →  lolos dari hukuman atas kesalahan"
                ),
                examples = listOf(
                    LessonExample(
                        english = "If you cheat in the exam, you might get away with it.",
                        indonesian = "Jika kamu menyontek saat ujian, kamu mungkin lolos dari hukuman."
                    ),
                    LessonExample(
                        english = "Make sure you keep away from the electric fence.",
                        indonesian = "Pastikan kamu menjauh dari pagar listrik itu."
                    ),
                    LessonExample(
                        english = "Don't throw it away — I still need it.",
                        indonesian = "Jangan membuangnya — saya masih membutuhkannya."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Kata Kerja Lain + back",
                explanationId = "Gunakan 'back' untuk tindakan membalas (lambaian, senyuman, telepon, pesan), mengenang masa lalu, dan melunasi utang.",
                formulas = listOf(
                    "wave / smile / shout / hit back         →  membalas lambaian/senyuman/teriakan/pukulan",
                    "call / phone / ring (somebody) back     →  menelepon balik",
                    "get back to somebody                    →  membalas pesan / telepon seseorang",
                    "look back (on something)                →  mengenang masa lalu",
                    "pay back money / pay somebody back      →  melunasi utang"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'll get back to you as soon as I have the information.",
                        indonesian = "Saya akan segera mengabarimu kembali begitu saya mendapat informasinya."
                    ),
                    LessonExample(
                        english = "I'll pay you back as soon as I can.",
                        indonesian = "Saya akan melunasi uangmu secepat yang saya bisa."
                    ),
                    LessonExample(
                        english = "She hasn't called back.",
                        indonesian = "Dia belum menelepon balik."
                    )
                ),
                noteId = "Perhatikan: 'get back TO somebody' wajib memakai 'to' sebelum orangnya; 'pay you back' atau 'pay back the money' sama-sama benar."
            )
        ),
        keyTakeaways = listOf(
            "away = menjauh (go/drive/fly/blow/take/look away); back = kembali (be/go/come/give/put back).",
            "away lainnya: keep away from, give away (gratis), put away (simpan), throw away (buang), get away (with).",
            "back lainnya: wave/smile/shout/hit back, call/phone/ring back, get back to, look back on, pay back."
        )
    )
}
