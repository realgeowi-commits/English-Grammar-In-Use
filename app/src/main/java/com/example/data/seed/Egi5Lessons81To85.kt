package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons81To85 {

    val unit81 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 81,
        title = "-'s (your sister's name) and of ... (the name of the book)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 162–163 & kunci hlm. 353",
        summaryId = "Menguasai penggunaan bentuk kepemilikan -'s / -s' untuk orang, hewan, organisasi, dan ekspresi waktu, serta penggunaan 'of ...' untuk benda, ide, dan frasa panjang.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "-'s untuk Orang dan Hewan (Tunggal vs Jamak)",
                explanationId = "Gunakan -'s (apostrophe + s) untuk menunjukkan kepemilikan oleh orang atau hewan. Kata benda tunggal memakai -'s. Kata benda jamak yang berakhiran -s cukup diberi tanda petik ('). Kata benda jamak tidak beraturan (tanpa -s) tetap memakai -'s.",
                formulas = listOf(
                    "Tunggal / nama diri        →  noun + 's      (Tom's, my sister's, Mr Carter's, Chris's, James's)",
                    "Jamak berakhiran -s        →  noun-s + '     (my sisters' room, the Carters' house, our neighbours' garden)",
                    "Jamak tidak beraturan      →  plural + 's    (the men's changing room, a children's book, children's clothes)",
                    "Dua pemilik bersama        →  A and B + 's   (Helen and Andy's son)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "This is Tom's computer.",
                        indonesian = "Ini adalah komputer Tom."
                    ),
                    LessonExample(
                        english = "My sisters' room is upstairs.",
                        indonesian = "Kamar saudara-saudara perempuan saya ada di lantai atas."
                    ),
                    LessonExample(
                        english = "Children's clothes are expensive.",
                        indonesian = "Pakaian anak-anak itu mahal."
                    ),
                    LessonExample(
                        english = "We saw Chris's children and James's daughter.",
                        indonesian = "Kami melihat anak-anak Chris dan putri James."
                    ),
                    LessonExample(
                        english = "Have you met Helen and Andy's son?",
                        indonesian = "Sudahkah kamu bertemu putra Helen dan Andy?"
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "-'s Tanpa Kata Benda & Frasa Panjang dengan of",
                explanationId = "Kamu boleh memakai -'s tanpa kata benda setelahnya jika maknanya sudah jelas. Namun, untuk frasa pemilik yang panjang, gunakan struktur 'of ...' agar kalimat lebih alami.",
                formulas = listOf(
                    "Tanpa kata benda setelahnya →  It's my sister's.  (bukan diulang 'my sister's book')",
                    "Frasa pemilik panjang       →  the + noun + of + long phrase"
                ),
                examples = listOf(
                    LessonExample(
                        english = "This isn't my book. It's my sister's.",
                        indonesian = "Ini bukan buku saya. Ini buku saudara perempuan saya."
                    ),
                    LessonExample(
                        english = "What's the name of the man we met yesterday?",
                        indonesian = "Siapa nama pria yang kita temui kemarin?"
                    ),
                    LessonExample(
                        english = "She's the mother of the man we met yesterday.",
                        indonesian = "Dia adalah ibu dari pria yang kita temui kemarin."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "of untuk Benda dan Ide",
                explanationId = "Untuk benda mati, gagasan, atau bagian dari sesuatu, biasanya gunakan 'of ...', bukan -'s.",
                formulas = listOf(
                    "the + noun + of + thing/idea  →  the temperature of the water | the name of the book | the top of the hill"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I didn't like the name of the book.",
                        indonesian = "Saya tidak menyukai judul buku itu."
                    ),
                    LessonExample(
                        english = "What's the temperature of the water?",
                        indonesian = "Berapa suhu airnya?"
                    ),
                    LessonExample(
                        english = "We walked to the top of the hill.",
                        indonesian = "Kami berjalan ke puncak bukit."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Organisasi dan Tempat (Keduanya Bisa)",
                explanationId = "Untuk organisasi (seperti government, company) atau tempat (seperti city, country), baik -'s maupun 'of ...' sama-sama benar dan alami.",
                formulas = listOf(
                    "Organisasi  →  the government's decision  =  the decision of the government",
                    "Tempat      →  the city's streets         =  the streets of the city"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It was the government's decision. / It was the decision of the government.",
                        indonesian = "Itu adalah keputusan pemerintah."
                    ),
                    LessonExample(
                        english = "The city's streets were very quiet.",
                        indonesian = "Jalanan kota itu sangat sepi."
                    )
                )
            ),
            LessonSection(
                code = "E",
                heading = "-'s / -s' untuk Kata Waktu dan Durasi",
                explanationId = "Gunakan -'s (tunggal) atau -s' (jamak) dengan ungkapan waktu tertentu dan durasi seperti today, yesterday, next week, a week, three weeks, atau ten minutes.",
                formulas = listOf(
                    "Waktu spesifik  →  yesterday's newspaper | next week's meeting | tomorrow's weather",
                    "Durasi tunggal  →  a week's holiday | an hour's delay",
                    "Durasi jamak    →  three weeks' holiday | ten minutes' walk | twenty minutes' walk"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Have you seen yesterday's newspaper?",
                        indonesian = "Sudahkah kamu melihat koran kemarin?"
                    ),
                    LessonExample(
                        english = "It's my father's birthday tomorrow.",
                        indonesian = "Besok adalah hari ulang tahun ayah saya."
                    ),
                    LessonExample(
                        english = "It's twenty minutes' walk from my house to the centre.",
                        indonesian = "Jaraknya dua puluh menit berjalan kaki dari rumah saya ke pusat kota."
                    ),
                    LessonExample(
                        english = "We had three weeks' holiday in August.",
                        indonesian = "Kami mendapat liburan selama tiga minggu pada bulan Agustus."
                    )
                ),
                noteId = "Perhatikan letak tanda petik: a week's holiday (tunggal) vs three weeks' holiday (jamak berakhiran -s)."
            )
        ),
        keyTakeaways = listOf(
            "Orang/hewan: tunggal pakai -'s (Tom's, Chris's, James's), jamak berakhiran -s pakai ' (my sisters', our neighbours'), jamak tak beraturan pakai -'s (men's, children's).",
            "Benda/ide & frasa pemilik panjang memakai 'of ...' (the top of the hill, the name of the book).",
            "Organisasi & tempat boleh pakai -'s atau 'of ...'; waktu & durasi memakai -'s / -s' (yesterday's, twenty minutes' walk)."
        )
    )

    val unit82 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 82,
        title = "myself/yourself/themselves etc.",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 164–165 & kunci hlm. 353",
        summaryId = "Memahami kata ganti refleksif (myself, yourself, himself, herself, itself, ourselves, yourselves, themselves), kata kerja yang TIDAK memakai bentuk refleksif, perbedaan dengan 'each other', serta penggunaan untuk penekanan.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Kata Ganti Refleksif (Subjek = Objek)",
                explanationId = "Gunakan kata ganti refleksif ketika subjek dan objek kalimat adalah orang atau benda yang sama.",
                formulas = listOf(
                    "I → myself        |  you (tunggal) → yourself",
                    "he → himself      |  she → herself        |  it → itself",
                    "we → ourselves    |  you (jamak) → yourselves  |  they → themselves",
                    "Ungkapan umum: hurt oneself | enjoy oneself | introduce oneself | blame oneself | take care of oneself | Help yourself!"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I'll pay for myself.",
                        indonesian = "Saya akan membayar untuk diri saya sendiri."
                    ),
                    LessonExample(
                        english = "She really enjoyed herself.",
                        indonesian = "Dia benar-benar bersenang-senang."
                    ),
                    LessonExample(
                        english = "Steve introduced himself.",
                        indonesian = "Steve memperkenalkan dirinya sendiri."
                    ),
                    LessonExample(
                        english = "Ben fell down some steps, but fortunately he didn't hurt himself.",
                        indonesian = "Ben jatuh dari beberapa anak tangga, tetapi untungnya dia tidak melukai dirinya sendiri."
                    ),
                    LessonExample(
                        english = "Don't worry about us. We can take care of ourselves.",
                        indonesian = "Jangan khawatir tentang kami. Kami bisa menjaga diri kami sendiri."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Kata Kerja yang TIDAK Memakai -self / -selves",
                explanationId = "Jangan gunakan myself, yourself, dll. setelah kata kerja seperti feel, relax, concentrate, meet, atau aktivitas rutin perawatan diri seperti wash, shave, dress.",
                formulas = listOf(
                    "TANPA -self:  feel | relax | concentrate | meet",
                    "Aktivitas rutin:  wash | shave | dress   (mis. He got up, washed, shaved and dressed.)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I feel nervous. I can't relax.",
                        indonesian = "Saya merasa gugup. Saya tidak bisa bersantai."
                    ),
                    LessonExample(
                        english = "You need to concentrate.",
                        indonesian = "Kamu perlu berkonsentrasi."
                    ),
                    LessonExample(
                        english = "He got up, washed, shaved and dressed.",
                        indonesian = "Dia bangun, mandi, bercukur, dan berpakaian."
                    ),
                    LessonExample(
                        english = "Don't worry about the children. I'll take care of them.",
                        indonesian = "Jangan khawatir tentang anak-anak. Saya akan menjaga mereka."
                    )
                ),
                noteId = "Hati-hati: Jangan katakan 'I feel myself nervous' atau 'I can't relax myself' atau 'We met ourselves yesterday'."
            ),
            LessonSection(
                code = "C",
                heading = "Perbandingan -selves vs each other / one another",
                explanationId = "Gunakan -selves jika setiap orang melakukan tindakan kepada dirinya sendiri. Gunakan 'each other' atau 'one another' jika dua orang atau lebih saling melakukan tindakan satu sama lain.",
                formulas = listOf(
                    "A and B ... themselves  →  A ke A, dan B ke B",
                    "A and B ... each other  →  A ke B, dan B ke A  (= one another)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Kate and Joe looked at themselves in the mirror.",
                        indonesian = "Kate dan Joe melihat diri mereka sendiri di cermin."
                    ),
                    LessonExample(
                        english = "Kate and Joe looked at each other.",
                        indonesian = "Kate dan Joe saling memandang."
                    ),
                    LessonExample(
                        english = "How long have you and Ben known each other?",
                        indonesian = "Sudah berapa lama kamu dan Ben saling mengenal?"
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Penekanan (Emphasis = Dikerjakan Sendiri)",
                explanationId = "Kata ganti refleksif juga dipakai untuk menekankan bahwa seseorang melakukan sesuatu sendiri tanpa bantuan orang lain, atau untuk menekankan subjek/benda tertentu.",
                formulas = listOf(
                    "Subject + verb + (object) + myself/ourselves/...  (penekanan 'sendiri')",
                    "The + noun + itself/himself/...                   (benda/orang itu sendiri)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I repaired it myself.",
                        indonesian = "Saya memperbaikinya sendiri."
                    ),
                    LessonExample(
                        english = "Let's paint the house ourselves.",
                        indonesian = "Mari kita mengecat rumah ini sendiri."
                    ),
                    LessonExample(
                        english = "I didn't buy this cake from a shop. I made it myself.",
                        indonesian = "Saya tidak membeli kue ini dari toko. Saya membuatnya sendiri."
                    ),
                    LessonExample(
                        english = "The film itself wasn't very good.",
                        indonesian = "Filmnya sendiri tidak terlalu bagus."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Pakai -self/-selves bila subjek dan objek sama (pay for myself, enjoy herself, blame herself).",
            "JANGAN pakai -self/-selves setelah feel, relax, concentrate, meet, wash, shave, dress.",
            "Bedakan themselves (ke diri masing-masing) vs each other (saling); pakai -self di akhir untuk penekanan."
        )
    )

    val unit83 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 83,
        title = "a friend of mine | my own house | on my own / by myself",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 166–167 & kunci hlm. 353–354",
        summaryId = "Mempelajari pola '(a friend) of mine/yours/Amy's', penggunaan 'my own' untuk milik pribadi atau melakukan sesuatu sendiri, serta 'on my own' = 'by myself' yang berarti sendirian.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "(a friend) of mine / yours / Tom's / my sister's",
                explanationId = "Untuk mengatakan 'salah satu teman/kerabat/buku milik saya/kamu/Tom', gunakan 'of + kata ganti milik' (mine, yours, his, hers, ours, theirs) atau 'of + nama/noun + 's'. Jangan gunakan 'a friend of me'.",
                formulas = listOf(
                    "a/some/this/that + noun + of + mine / yours / his / hers / ours / theirs",
                    "a/some/this/that + noun + of + Tom's / my sister's / Amy's"
                ),
                examples = listOf(
                    LessonExample(
                        english = "A friend of mine is getting married.",
                        indonesian = "Salah satu teman saya akan menikah."
                    ),
                    LessonExample(
                        english = "We went on holiday with some friends of ours.",
                        indonesian = "Kami pergi berlibur bersama beberapa teman kami."
                    ),
                    LessonExample(
                        english = "That woman is a friend of my sister's.",
                        indonesian = "Wanita itu adalah teman saudara perempuan saya."
                    ),
                    LessonExample(
                        english = "We met a relative of yours.",
                        indonesian = "Kami bertemu seorang kerabatmu."
                    ),
                    LessonExample(
                        english = "Jason borrowed a book of mine.",
                        indonesian = "Jason meminjam sebuah buku milik saya."
                    ),
                    LessonExample(
                        english = "I met a friend of Amy's at the party.",
                        indonesian = "Saya bertemu seorang teman Amy di pesta."
                    )
                ),
                noteId = "Ingat: SELALU 'a friend of mine / of Amy's', BUKAN 'a friend of me' atau 'a friend of Amy'."
            ),
            LessonSection(
                code = "B",
                heading = "my own / your own / her own ... (Milik Pribadi)",
                explanationId = "Gunakan 'my own / your own / his own / her own / our own / their own' untuk menekankan bahwa sesuatu adalah milik pribadi dan tidak berbagi dengan orang lain. Kata benda setelahnya boleh dihilangkan jika sudah jelas.",
                formulas = listOf(
                    "possessive (my/your/his/her/our/their) + own + (noun)",
                    "Contoh tanpa noun: Why don't you use your own? | We usually bake our own."
                ),
                examples = listOf(
                    LessonExample(
                        english = "I want my own room.",
                        indonesian = "Saya ingin kamar saya sendiri."
                    ),
                    LessonExample(
                        english = "Why don't you use your own?",
                        indonesian = "Mengapa kamu tidak memakai milikmu sendiri?"
                    ),
                    LessonExample(
                        english = "Gary doesn't think like me. He has his own opinions.",
                        indonesian = "Gary tidak berpikir seperti saya. Dia punya pendapatnya sendiri."
                    ),
                    LessonExample(
                        english = "She wants to start her own business.",
                        indonesian = "Dia ingin memulai bisnisnya sendiri."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "my own ... untuk Sesuatu yang Dikerjakan Sendiri",
                explanationId = "Kamu juga dapat memakai 'own' untuk menyatakan bahwa seseorang mengerjakan sesuatu untuk dirinya sendiri, alih-alih menyuruh orang lain atau membelinya.",
                formulas = listOf(
                    "verb + my/his/her/our own + noun  →  cut his own hair | grow my own vegetables | bake our own"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Paul usually cuts his own hair.",
                        indonesian = "Paul biasanya memotong rambutnya sendiri."
                    ),
                    LessonExample(
                        english = "I'd like to have a garden so that I could grow my own vegetables.",
                        indonesian = "Saya ingin punya kebun agar bisa menanam sayuran saya sendiri."
                    ),
                    LessonExample(
                        english = "We don't often buy bread. We usually bake our own.",
                        indonesian = "Kami tidak sering membeli roti. Kami biasanya memanggang roti sendiri."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "on my own = by myself (Sendirian / Tanpa Bantuan)",
                explanationId = "Gunakan 'on my/your/his/her/its/our/their own' atau 'by myself/yourself/himself/...' untuk menyatakan sendirian atau tanpa bantuan siapa pun.",
                formulas = listOf(
                    "on my own    =  by myself",
                    "on your own  =  by yourself",
                    "on our own   =  by ourselves",
                    "on their own =  by themselves"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I like living on my own. / I like living by myself.",
                        indonesian = "Saya suka tinggal sendirian."
                    ),
                    LessonExample(
                        english = "Did you go on holiday on your own?",
                        indonesian = "Apakah kamu pergi berlibur sendirian?"
                    ),
                    LessonExample(
                        english = "The box was too heavy for me to lift by myself.",
                        indonesian = "Kotak itu terlalu berat untuk saya angkat sendirian."
                    ),
                    LessonExample(
                        english = "We did it completely on our own.",
                        indonesian = "Kami melakukannya sepenuhnya sendiri."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Gunakan 'of mine/yours/hers/ours/theirs' atau 'of Amy's' (bukan 'of me').",
            "Gunakan 'my own (+ noun)' untuk menekankan kepemilikan pribadi atau hal yang dibuat/dilakukan sendiri.",
            "'on my own' dan 'by myself' sama artinya: sendirian atau tanpa bantuan."
        )
    )

    val unit84 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 84,
        title = "there ... and it ...",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 168–169 & kunci hlm. 354",
        summaryId = "Membedakan penggunaan 'there ...' (memperkenalkan keberadaan sesuatu untuk pertama kali) dan 'it ...' (merujuk pada hal spesifik, cuaca, jarak, waktu, dan kalimat 'It's + adjective + to ...'), serta kombinasi modal dengan 'there'.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Perbandingan there ... vs it ...",
                explanationId = "Gunakan 'there is/was/...' saat pertama kali menyebut atau memperkenalkan keberadaan sesuatu. Setelah itu, gunakan 'it is/was/...' untuk merujuk kembali ke hal atau situasi spesifik tersebut. Kata 'there' juga bisa berarti 'di tempat itu'.",
                formulas = listOf(
                    "there + be + noun  →  memperkenalkan keberadaan sesuatu (a new restaurant, a lot of traffic)",
                    "it + be + ...      →  merujuk kembali ke hal/situasi spesifik (It's very good.)",
                    "there = di sana    →  There's nobody living there."
                ),
                examples = listOf(
                    LessonExample(
                        english = "There's a new restaurant in Hill Street. We went to the new restaurant. It's very good.",
                        indonesian = "Ada restoran baru di Hill Street. Kami pergi ke restoran baru itu. Restoran itu sangat bagus."
                    ),
                    LessonExample(
                        english = "There was a lot of traffic.",
                        indonesian = "Lalu lintas sangat padat. (Ada banyak kendaraan.)"
                    ),
                    LessonExample(
                        english = "There's something wrong with the washing machine.",
                        indonesian = "Ada yang salah dengan mesin cucinya."
                    ),
                    LessonExample(
                        english = "I wanted to visit the museum yesterday, but there wasn't enough time.",
                        indonesian = "Saya ingin mengunjungi museum kemarin, tetapi waktunya tidak cukup."
                    ),
                    LessonExample(
                        english = "My phone won't work here. There's no signal.",
                        indonesian = "Ponsel saya tidak bisa berfungsi di sini. Tidak ada sinyal."
                    )
                ),
                noteId = "Hati-hati: Gunakan 'There was a lot of traffic' (BUKAN 'It was a lot of traffic')."
            ),
            LessonSection(
                code = "B",
                heading = "Kombinasi Modal dan Ungkapan dengan there",
                explanationId = "'there' dapat digabung dengan will, must, might, should, would, bentuk lampau have been, ungkapan sure/bound/going/likely/supposed to be, serta 'used to be'.",
                formulas = listOf(
                    "there will be / there must be / there might be / there used to be",
                    "there must have been / there should have been / there would have been",
                    "there is sure / bound / going / likely / supposed to be"
                ),
                examples = listOf(
                    LessonExample(
                        english = "They live on a busy road. There must be a lot of noise. (vs It must be very noisy.)",
                        indonesian = "Mereka tinggal di jalan yang ramai. Pasti banyak suara bising. (vs Pasti sangat bising.)"
                    ),
                    LessonExample(
                        english = "Look at those clouds. There's going to be a storm.",
                        indonesian = "Lihat awan-awan itu. Akan ada badai."
                    ),
                    LessonExample(
                        english = "There used to be a lot of tourists here.",
                        indonesian = "Dulunya ada banyak wisatawan di sini."
                    ),
                    LessonExample(
                        english = "A few days ago there was a big storm.",
                        indonesian = "Beberapa hari yang lalu ada badai besar."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "It sebagai Subjek Awal (Jarak, Waktu, Cuaca, Adjective + to)",
                explanationId = "Gunakan 'it' sebagai subjek awal untuk jarak, waktu, suhu/cuaca (dengan kata sifat), serta pola 'It's + adjective + to + verb'.",
                formulas = listOf(
                    "Jarak / waktu  →  How far is it from here to the airport? | It's late.",
                    "Cuaca (adj)    →  It was windy.   vs   Cuaca (noun): There was a cold wind.",
                    "Pola sifat     →  It's + adjective + to + verb  (It's dangerous to walk in the road.)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It's dangerous to walk in the road.",
                        indonesian = "Berbahaya berjalan kaki di tengah jalan."
                    ),
                    LessonExample(
                        english = "How far is it from here to the airport?",
                        indonesian = "Seberapa jauh dari sini ke bandara?"
                    ),
                    LessonExample(
                        english = "It was windy. There was a cold wind.",
                        indonesian = "Saat itu berangin. Ada angin dingin."
                    ),
                    LessonExample(
                        english = "It's difficult to get a job right now. There's a lot of unemployment.",
                        indonesian = "Sulit mendapatkan pekerjaan saat ini. Ada banyak pengangguran."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Gunakan 'there + be + noun' untuk memperkenalkan keberadaan; gunakan 'it' untuk merujuk kembali hal tersebut.",
            "Kombinasi modal: there will/must/might be, there must/should/would have been, there is going/likely/bound/supposed to be, there used to be.",
            "Gunakan 'it' untuk jarak, waktu, cuaca (It was windy vs There was a cold wind), dan 'It's + adj + to ...'."
        )
    )

    val unit85 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 85,
        title = "some and any",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 170–171 & kunci hlm. 354",
        summaryId = "Memahami perbedaan 'some' dan 'any' (beserta somebody, something, somewhere, anybody, anything, anywhere) dalam kalimat positif, negatif, pertanyaan, klausa 'if', makna 'yang mana saja', dan kesesuaian kata ganti they/them/their.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Kalimat Positif vs Negatif (some vs any)",
                explanationId = "Umumnya gunakan 'some' (+ somebody/someone/something/somewhere) dalam kalimat positif, dan 'any' (+ anybody/anyone/anything/anywhere) dalam kalimat negatif atau setelah kata bermakna negatif seperti without, never, refuse, atau hardly.",
                formulas = listOf(
                    "Positif (+)  →  some | somebody / someone | something | somewhere",
                    "Negatif (-)  →  any  | anybody / anyone   | anything  | anywhere",
                    "Kata negatif →  without, never, refuse, hardly + any / anybody / anything"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We bought some flowers. We didn't buy any flowers.",
                        indonesian = "Kami membeli beberapa bunga. Kami tidak membeli bunga apa pun."
                    ),
                    LessonExample(
                        english = "There's somebody at the door.",
                        indonesian = "Ada seseorang di pintu."
                    ),
                    LessonExample(
                        english = "She went out without any money.",
                        indonesian = "Dia keluar tanpa membawa uang sama sekali."
                    ),
                    LessonExample(
                        english = "Hardly anybody fails.",
                        indonesian = "Hampir tidak ada seorang pun yang gagal."
                    ),
                    LessonExample(
                        english = "Sue is very secretive. She never tells anybody anything.",
                        indonesian = "Sue sangat tertutup. Dia tidak pernah memberi tahu siapa pun apa pun."
                    ),
                    LessonExample(
                        english = "I didn't have any money. I had to borrow some.",
                        indonesian = "Saya tidak punya uang. Saya harus meminjam sedikit."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "some dan any dalam Pertanyaan",
                explanationId = "Dalam kebanyakan pertanyaan umum, gunakan 'any'. Namun, gunakan 'some' ketika kita menawarkan sesuatu, meminta sesuatu, atau yakin bahwa benda/orang itu ada.",
                formulas = listOf(
                    "Pertanyaan umum            →  any      (Do you have any luggage? | Is there anybody in the house?)",
                    "Meminta / menawarkan       →  some     (Can I have some sugar, please? | Would you like something to eat?)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Do you have any luggage?",
                        indonesian = "Apakah kamu membawa barang bawaan?"
                    ),
                    LessonExample(
                        english = "Is there anybody in the house?",
                        indonesian = "Apakah ada seseorang di dalam rumah?"
                    ),
                    LessonExample(
                        english = "Can I have some sugar, please?",
                        indonesian = "Bolehkah saya minta gula?"
                    ),
                    LessonExample(
                        english = "Would you like something to eat?",
                        indonesian = "Apakah kamu mau sesuatu untuk dimakan?"
                    ),
                    LessonExample(
                        english = "Does anybody mind if I open the window?",
                        indonesian = "Apakah ada yang keberatan jika saya membuka jendelanya?"
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "if + any",
                explanationId = "Gunakan 'any' (beserta anybody/anything/anywhere) setelah 'if' untuk menunjukkan kemungkinan atau syarat.",
                formulas = listOf(
                    "if + ... + any / anybody / anyone / anything / anywhere"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Let me know if you need anything.",
                        indonesian = "Beri tahu saya jika kamu membutuhkan apa pun."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "any Bermakna 'Tidak Masalah yang Mana Saja'",
                explanationId = "'any' dapat digunakan dalam kalimat positif dengan arti 'bebas yang mana saja / siapa saja / di mana saja'.",
                formulas = listOf(
                    "any + noun (= yang mana saja)  |  anybody/anyone (= siapa saja)  |  anywhere (= di mana saja)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "You can take any bus. They all go to the centre.",
                        indonesian = "Kamu bisa naik bus mana saja. Semuanya menuju pusat kota."
                    ),
                    LessonExample(
                        english = "'Where shall we go?' 'Anywhere.'",
                        indonesian = "'Kita mau pergi ke mana?' 'Ke mana saja.'"
                    ),
                    LessonExample(
                        english = "With the special tourist train ticket, you can travel on any train you like.",
                        indonesian = "Dengan tiket kereta wisata khusus, kamu bisa naik kereta mana pun yang kamu suka."
                    )
                )
            ),
            LessonSection(
                code = "E",
                heading = "Kata Kerja Tunggal + Kata Ganti they/them/their",
                explanationId = "Kata seperti somebody, someone, anybody, dan anyone selalu diikuti kata kerja tunggal (has, is, wants), tetapi ketika merujuk kembali ke orang tersebut, gunakan kata ganti they/them/their.",
                formulas = listOf(
                    "somebody/someone/anybody/anyone + singular verb (is/has/wants/parks) ... they / them / their"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Someone has forgotten their umbrella.",
                        indonesian = "Seseorang telah melupakan payungnya."
                    ),
                    LessonExample(
                        english = "If anybody wants to leave early, they can.",
                        indonesian = "Jika ada yang ingin pulang lebih awal, mereka boleh."
                    ),
                    LessonExample(
                        english = "Anybody who parks their car here will have to pay a fine.",
                        indonesian = "Siapa pun yang memarkir mobilnya di sini harus membayar denda."
                    )
                ),
                noteId = "Ingat: Kata kerjanya tetap tunggal (has forgotten, wants, parks), meskipun kata ganti selanjutnya memakai they/their."
            )
        ),
        keyTakeaways = listOf(
            "Positif pakai 'some', negatif & kata negatif (without, never, refuse, hardly) pakai 'any'.",
            "Pertanyaan umum pakai 'any', tetapi tawaran/permintaan pakai 'some' (Would you like something... / Can I have some...).",
            "'any' di kalimat positif = tidak masalah yang mana saja; somebody/anybody + verb tunggal, lalu rujuk dengan they/them/their."
        )
    )
}
