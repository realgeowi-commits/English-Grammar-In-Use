package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons86To90 {

    val unit86 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 86,
        title = "no / none / any | nothing / nobody etc.",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 172–173 & kunci hlm. 354",
        summaryId = "Memahami penggunaan 'no + noun', 'none' (tanpa kata benda), 'none of', kata negatif 'nothing / nobody / no-one / nowhere' (tanpa double negative), serta perbedaan 'no-' dan 'any-'.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "no + noun vs none vs any",
                explanationId = "Gunakan 'no' langsung sebelum kata benda (= not a / not any). Gunakan 'none' sendiri TANPA kata benda setelahnya. Setelah 'none of + kata benda jamak', kata kerja boleh tunggal atau jamak.",
                formulas = listOf(
                    "no + noun                     →  There was no bus. (= There wasn't a bus.)",
                    "none (tanpa noun)             →  How much money do you have? 'None.' | There are none left.",
                    "none of + singular/uncountable→  None of this money is mine.",
                    "none of + plural noun         →  verb tunggal atau jamak (None of the students were/was happy.)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We had to walk home. There were no taxis.",
                        indonesian = "Kami harus berjalan pulang. Tidak ada taksi."
                    ),
                    LessonExample(
                        english = "Sarah will have no trouble finding a job.",
                        indonesian = "Sarah tidak akan mengalami kesulitan mencari pekerjaan."
                    ),
                    LessonExample(
                        english = "All the tickets have been sold. There are none left.",
                        indonesian = "Semua tiket telah terjual. Tidak ada yang tersisa."
                    ),
                    LessonExample(
                        english = "We took a few pictures, but none of them were very good.",
                        indonesian = "Kami mengambil beberapa foto, tetapi tidak satu pun yang terlalu bagus."
                    ),
                    LessonExample(
                        english = "We cancelled the party because none of the people we invited were able to come.",
                        indonesian = "Kami membatalkan pesta karena tidak satu pun orang yang kami undang bisa datang."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "nothing, nobody / no-one, nowhere",
                explanationId = "Kata-kata ini sudah bermakna negatif, sehingga JANGAN digabung dengan kata kerja negatif seperti isn't, didn't, atau wasn't (hindari double negative).",
                formulas = listOf(
                    "I said nothing.         =  I didn't say anything.   (✗ I didn't say nothing.)",
                    "Nobody told me.         =  No-one told me.",
                    "There is nowhere to go. =  There isn't anywhere to go."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Jane told nobody about her plans.",
                        indonesian = "Jane tidak memberi tahu siapa pun tentang rencananya."
                    ),
                    LessonExample(
                        english = "There was complete silence in the room. Nobody said anything.",
                        indonesian = "Ada keheningan total di ruangan itu. Tidak seorang pun mengatakan apa pun."
                    ),
                    LessonExample(
                        english = "'What's in that box?' 'Nothing. It's empty.'",
                        indonesian = "'Apa yang ada di dalam kotak itu?' 'Tidak ada apa-apa. Kosong.'"
                    ),
                    LessonExample(
                        english = "'Who were you talking to just now?' 'No-one. I wasn't talking to anyone.'",
                        indonesian = "'Dengan siapa kamu berbicara barusan?' 'Tidak dengan siapa-siapa. Saya tidak sedang berbicara dengan siapa pun.'"
                    )
                ),
                noteId = "Hati-hati: Jangan katakan 'I didn't say nothing' atau 'Nobody didn't come'. Gunakan 'I said nothing' atau 'I didn't say anything'."
            ),
            LessonSection(
                code = "C",
                heading = "Kata Ganti they/them/their Setelah nobody / no-one",
                explanationId = "Seperti 'somebody' dan 'anybody', kata 'nobody / no-one' memakai kata kerja tunggal tetapi dapat dirujuk dengan kata ganti jamak netral they/them/their.",
                formulas = listOf(
                    "nobody / no-one + singular verb ... they / them / their"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Nobody is perfect, are they?",
                        indonesian = "Tidak ada seorang pun yang sempurna, bukan?"
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Perbandingan no- vs any- (= Tidak Peduli yang Mana)",
                explanationId = "Bedakan makna 'no' (= tidak ada) dengan 'any' dalam kalimat positif (= bebas yang mana saja / siapa saja / apa saja).",
                formulas = listOf(
                    "no  →  There was no bus.  (tidak ada bus)",
                    "any →  You can take any bus.  (bus mana saja)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The exam is very easy. Anybody can pass it.",
                        indonesian = "Ujiannya sangat mudah. Siapa saja bisa lulus."
                    ),
                    LessonExample(
                        english = "I'm so hungry. I could eat anything.",
                        indonesian = "Saya sangat lapar. Saya bisa makan apa saja."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "'no + noun' vs 'none' (tanpa kata benda). Setelah 'none of + plural', verb boleh tunggal atau jamak.",
            "Jangan gabungkan nothing/nobody/no-one/nowhere dengan kata kerja negatif (I said nothing = I didn't say anything).",
            "'nobody/no-one' memakai verb tunggal + tag/pronoun they (Nobody is perfect, are they?); 'any-' di kalimat positif = bebas siapa/apa saja."
        )
    )

    val unit87 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 87,
        title = "much, many, little, few, a lot, plenty",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 174–175 & kunci hlm. 354–355",
        summaryId = "Menguasai penentu jumlah 'much / little' (uncountable), 'many / few' (plural countable), 'a lot of / lots of / plenty of' (keduanya), serta perbedaan makna penting 'little / few' vs 'a little / a few'.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "much / little vs many / few vs a lot of / plenty of",
                explanationId = "Gunakan 'much' dan 'little' untuk benda tak terhitung (uncountable). Gunakan 'many' dan 'few' untuk benda jamak dapat dihitung (plural countable). Gunakan 'a lot of', 'lots of', atau 'plenty of' (= lebih dari cukup) untuk keduanya.",
                formulas = listOf(
                    "Uncountable (uang, waktu, lalu lintas)  →  much  |  little  |  a little",
                    "Plural countable (teman, kata, dolar)   →  many  |  few     |  a few",
                    "Keduanya                                →  a lot of  |  lots of  |  plenty of (= lebih dari cukup)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We've got plenty of time.",
                        indonesian = "Kita punya waktu yang lebih dari cukup."
                    ),
                    LessonExample(
                        english = "There's plenty to do in this town.",
                        indonesian = "Ada banyak sekali hal yang bisa dilakukan di kota ini."
                    ),
                    LessonExample(
                        english = "My mother drinks a lot of tea.",
                        indonesian = "Ibu saya minum banyak teh."
                    ),
                    LessonExample(
                        english = "It cost a lot to repair the car.",
                        indonesian = "Biayanya mahal untuk memperbaiki mobil itu."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "Pemakaian much vs a lot of & many",
                explanationId = "'much' jarang dipakai dalam kalimat positif biasa — gunakan 'a lot of'. Namun, 'much' tetap lazim pada kalimat negatif, pertanyaan, atau bersama 'too much / so much / as much'. 'many' dan 'a lot of' dapat dipakai di semua jenis kalimat.",
                formulas = listOf(
                    "Negatif (-)  →  We didn't spend much money. / I don't know many people.",
                    "Positif (+)  →  We spent a lot of money.   (bukan 'We spent much money.')",
                    "Pengecualian →  too much  |  so much  |  as much"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We didn't spend much money.",
                        indonesian = "Kami tidak menghabiskan banyak uang."
                    ),
                    LessonExample(
                        english = "We spent a lot of money.",
                        indonesian = "Kami menghabiskan banyak uang."
                    ),
                    LessonExample(
                        english = "I don't know many people in this town.",
                        indonesian = "Saya tidak mengenal banyak orang di kota ini."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "little / few (Negatif) vs a little / a few (Positif)",
                explanationId = "'little' dan 'few' (tanpa 'a') bermakna negatif: sangat sedikit / hampir tidak ada. Sebaliknya, 'a little' dan 'a few' bermakna positif: ada sedikit / beberapa (cukup).",
                formulas = listOf(
                    "little  (uncountable, -)  →  hampir tidak ada     |  a little (+)  →  ada sedikit (cukup)",
                    "few     (countable, -)    →  hampir tidak ada     |  a few    (+)  →  beberapa (cukup)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Gary has little time for other things.",
                        indonesian = "Gary hanya punya sedikit sekali waktu untuk hal-hal lain. (sangat sibuk)"
                    ),
                    LessonExample(
                        english = "We have a little time before the train leaves.",
                        indonesian = "Kami punya sedikit waktu sebelum kereta berangkat. (cukup untuk ngopi)"
                    ),
                    LessonExample(
                        english = "Vicky has few friends in London.",
                        indonesian = "Vicky hanya punya sedikit sekali teman di London. (kesepian)"
                    ),
                    LessonExample(
                        english = "I have a few friends and we meet quite often.",
                        indonesian = "Saya punya beberapa teman dan kami cukup sering bertemu."
                    ),
                    LessonExample(
                        english = "It was the middle of the night, so there was little traffic.",
                        indonesian = "Saat itu tengah malam, jadi hampir tidak ada lalu lintas."
                    ),
                    LessonExample(
                        english = "I don't think Amy would be a good teacher. She has little patience.",
                        indonesian = "Saya rasa Amy tidak akan menjadi guru yang baik. Dia kurang sabar."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "only a little & only a few",
                explanationId = "Setelah 'only', gunakan bentuk 'a little' atau 'a few' — jangan katakan 'only little' atau 'only few'.",
                formulas = listOf(
                    "✓  only a little  |  only a few",
                    "✗  only little    |  only few"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Can you lend me a few dollars?",
                        indonesian = "Bisakah kamu meminjamkan beberapa dolar?"
                    ),
                    LessonExample(
                        english = "I don't know much Russian — only a few words.",
                        indonesian = "Saya tidak tahu banyak bahasa Rusia — hanya beberapa kata."
                    ),
                    LessonExample(
                        english = "Listen carefully. I'm going to give you a little advice.",
                        indonesian = "Dengarkan baik-baik. Saya akan memberimu sedikit nasihat."
                    )
                ),
                noteId = "Ingat: 'advice', 'traffic', 'time', 'patience', 'tea', dan 'money' adalah uncountable noun (pakai much / little / a little)."
            )
        ),
        keyTakeaways = listOf(
            "Uncountable: much/little/a little. Plural countable: many/few/a few. Keduanya: a lot of / lots of / plenty of.",
            "Hindari 'much' di kalimat positif biasa — gunakan 'a lot of' (kecuali too much / so much / as much).",
            "little/few = negatif (sangat sedikit/hampir tidak ada); a little/a few = positif (cukup). Pakai 'only a little / only a few'."
        )
    )

    val unit88 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 88,
        title = "all / all of | most / most of | no / none of etc.",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 176–177 & kunci hlm. 355",
        summaryId = "Memahami kapan memakai bentuk tanpa 'of' (makna umum) dan kapan wajib memakai 'of' (kelompok spesifik dengan the/my/this/these/those atau kata ganti it/us/you/them).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Tanpa of (Umum) vs Memakai of (Kelompok Spesifik)",
                explanationId = "Gunakan all, most, some, many, much, any, few, dan no TANPA 'of' untuk membicarakan sesuatu secara umum. Gunakan 'of' sebelum determiner spesifik (the, my, this, that, these, those, Tom's, dll.).",
                formulas = listOf(
                    "Umum (tanpa of)        →  all / most / some / many / no + noun  (All cars, Most problems, Some people)",
                    "Spesifik (pakai of)    →  most / some / none / any / much / a few + of + the/my/this/these/those + noun"
                ),
                examples = listOf(
                    LessonExample(
                        english = "All cars have wheels.",
                        indonesian = "Semua mobil memiliki roda."
                    ),
                    LessonExample(
                        english = "Most problems have a solution.",
                        indonesian = "Sebagian besar masalah memiliki solusi."
                    ),
                    LessonExample(
                        english = "Some people learn more easily.",
                        indonesian = "Beberapa orang belajar lebih mudah."
                    ),
                    LessonExample(
                        english = "Some of the people I work with are very strange.",
                        indonesian = "Beberapa orang yang bekerja bersama saya sangat aneh."
                    ),
                    LessonExample(
                        english = "None of this money is mine.",
                        indonesian = "Tidak ada sedikit pun uang ini yang milik saya."
                    ),
                    LessonExample(
                        english = "We were able to solve most of the problems we had.",
                        indonesian = "Kami mampu menyelesaikan sebagian besar masalah yang kami hadapi."
                    )
                ),
                noteId = "Hati-hati: Jangan katakan 'Some of people' atau 'Most of days'. Tanpa 'the/my/these/...', jangan pakai 'of'."
            ),
            LessonSection(
                code = "B",
                heading = "Pengecualian untuk all dan half",
                explanationId = "Setelah 'all' dan 'half' sebelum the/my/this/..., kata 'of' boleh dipakai atau dihilangkan.",
                formulas = listOf(
                    "All (of) my friends live near here.",
                    "Half (of) this money is mine."
                ),
                examples = listOf(
                    LessonExample(
                        english = "All of my friends live near here. / All my friends live near here.",
                        indonesian = "Semua teman saya tinggal di dekat sini."
                    ),
                    LessonExample(
                        english = "Half of this money is mine. / Half this money is mine.",
                        indonesian = "Setengah dari uang ini milik saya."
                    ),
                    LessonExample(
                        english = "Not all birds can fly.",
                        indonesian = "Tidak semua burung bisa terbang."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Wajib Pakai of Sebelum it / us / you / them",
                explanationId = "Sebelum kata ganti objek (it, us, you, them), SELALU gunakan 'of' — termasuk setelah 'all' dan 'half'.",
                formulas = listOf(
                    "all / half / most / some / none / any / a few + OF + it / us / you / them"
                ),
                examples = listOf(
                    LessonExample(
                        english = "All of us were late.",
                        indonesian = "Kami semua terlambat."
                    ),
                    LessonExample(
                        english = "I've only read half of it.",
                        indonesian = "Saya baru membaca setengahnya."
                    ),
                    LessonExample(
                        english = "We all got wet in the rain because none of us had an umbrella.",
                        indonesian = "Kami semua basah kuyup kehujanan karena tidak seorang pun dari kami membawa payung."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Dipakai Sendiri Tanpa Kata Benda",
                explanationId = "Penentu jumlah seperti 'some', 'most', 'a few', atau 'none' dapat berdiri sendiri tanpa kata benda jika maknanya sudah jelas dari konteks.",
                formulas = listOf(
                    "A few of the shops were open, but most (of them) were closed."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Some of the films I've seen recently have been very violent.",
                        indonesian = "Beberapa film yang saya tonton baru-baru ini sangat penuh kekerasan."
                    ),
                    LessonExample(
                        english = "Do you want any of these magazines?",
                        indonesian = "Apakah kamu mau salah satu dari majalah-majalah ini?"
                    ),
                    LessonExample(
                        english = "Most days I get up before 7 o'clock.",
                        indonesian = "Di sebagian besar hari saya bangun sebelum jam 7."
                    ),
                    LessonExample(
                        english = "I spend much of my spare time gardening.",
                        indonesian = "Saya menghabiskan banyak waktu luang saya untuk berkebun."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Tanpa 'of' untuk makna umum (All cars, Most days, Some people); pakai 'of' untuk kelompok spesifik (some of the people, none of this money).",
            "Setelah 'all' dan 'half', 'of' opsional sebelum the/my/this (All (of) my friends).",
            "Sebelum it/us/you/them, 'of' WAJIB dipakai (all of us, half of it, none of them)."
        )
    )

    val unit89 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 89,
        title = "both / both of | neither / neither of | either / either of",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 178–179 & kunci hlm. 355",
        summaryId = "Memahami penggunaan 'both', 'neither', dan 'either' khusus untuk DUA orang/benda, pasangan konjungsi (both ... and, neither ... nor, either ... or), serta perbandingannya dengan 'all / none / any' (lebih dari 2 hal).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Khusus untuk Dua Orang / Benda (both, neither, either)",
                explanationId = "Gunakan 'both' (= keduanya), 'neither' (= tidak satu pun dari keduanya), dan 'either' (= salah satu dari keduanya) saat membicarakan tepat DUA hal atau orang.",
                formulas = listOf(
                    "both + plural noun       →  plural verb    (Both restaurants are good.)",
                    "neither + singular noun  →  singular verb  (Neither restaurant is expensive.)",
                    "either + singular noun   →  singular verb  (We can go to either restaurant.)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Both restaurants are good.",
                        indonesian = "Kedua restoran itu bagus."
                    ),
                    LessonExample(
                        english = "Neither restaurant is expensive.",
                        indonesian = "Tidak satu pun dari kedua restoran itu mahal."
                    ),
                    LessonExample(
                        english = "We can go to either restaurant.",
                        indonesian = "Kita bisa pergi ke restoran yang mana saja (dari keduanya)."
                    ),
                    LessonExample(
                        english = "'What day is it today — the 18th or the 19th?' 'Neither. It's the 20th.'",
                        indonesian = "'Tanggal berapa hari ini — tanggal 18 atau 19?' 'Bukan keduanya. Hari ini tanggal 20.'"
                    ),
                    LessonExample(
                        english = "Fortunately neither driver was injured, but both cars were badly damaged.",
                        indonesian = "Untungnya tidak ada pengemudi yang terluka, tetapi kedua mobil rusak parah."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "both of / neither of / either of",
                explanationId = "Gunakan 'of' sebelum the/my/these/... atau kata ganti us/you/them. Setelah 'neither of ...', kata kerja boleh tunggal atau jamak (misalnya is/are atau was/were).",
                formulas = listOf(
                    "both (of) + the/my/these + plural  |  both of + us/you/them",
                    "neither of + plural                →  verb tunggal atau jamak (is / are | was / were)",
                    "either of + plural                 →  salah satu dari keduanya"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Both of us were tired.",
                        indonesian = "Kami berdua lelah."
                    ),
                    LessonExample(
                        english = "Neither of Tom's parents is English.",
                        indonesian = "Tidak satu pun dari kedua orang tua Tom orang Inggris."
                    ),
                    LessonExample(
                        english = "Neither of them is at home. / Neither of them are at home.",
                        indonesian = "Tidak satu pun dari mereka ada di rumah."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Pasangan Konjungsi (both ... and / neither ... nor / either ... or)",
                explanationId = "Ketiga kata ini dapat dipasangkan untuk menghubungkan dua hal atau dua pilihan secara sejajar.",
                formulas = listOf(
                    "both A and B     →  keduanya A dan B",
                    "neither A nor B  →  tidak A maupun B",
                    "either A or B    →  salah satu, A atau B"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Both Chris and Paul were late.",
                        indonesian = "Baik Chris maupun Paul terlambat."
                    ),
                    LessonExample(
                        english = "Neither Chris nor Paul came to the party.",
                        indonesian = "Baik Chris maupun Paul tidak datang ke pesta."
                    ),
                    LessonExample(
                        english = "She's either Spanish or Italian.",
                        indonesian = "Dia orang Spanyol atau Italia."
                    ),
                    LessonExample(
                        english = "The movie was both boring and long.",
                        indonesian = "Film itu membosankan sekaligus panjang."
                    ),
                    LessonExample(
                        english = "Neither Joe nor Sam has a car.",
                        indonesian = "Baik Joe maupun Sam tidak punya mobil."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "2 Hal (both/neither/either) vs Lebih dari 2 Hal (all/none/any)",
                explanationId = "Gunakan 'both / neither / either' hanya untuk 2 benda/orang. Jika jumlahnya 3 atau lebih, gunakan 'all / none / any'.",
                formulas = listOf(
                    "2 hal   →  both    |  neither  |  either",
                    "3+ hal  →  all     |  none     |  any"
                ),
                examples = listOf(
                    LessonExample(
                        english = "There are two good hotels. You could stay at either of them.",
                        indonesian = "Ada dua hotel bagus. Kamu bisa menginap di salah satunya."
                    ),
                    LessonExample(
                        english = "There are many good hotels. You could stay at any of them.",
                        indonesian = "Ada banyak hotel bagus. Kamu bisa menginap di mana saja."
                    ),
                    LessonExample(
                        english = "Sam has two sisters, but I haven't met either of them.",
                        indonesian = "Sam punya dua saudara perempuan, tetapi saya belum bertemu salah satu pun dari mereka."
                    ),
                    LessonExample(
                        english = "Emily has four brothers, but I haven't met any of them.",
                        indonesian = "Emily punya empat saudara laki-laki, tetapi saya belum bertemu seorang pun dari mereka."
                    )
                )
            )
        ),
        keyTakeaways = listOf(
            "Untuk 2 hal: both (keduanya), neither (tidak keduanya), either (salah satu). Untuk 3+ hal: all / none / any.",
            "Pasangan konjungsi: both ... and ..., neither ... nor ..., either ... or ...",
            "Setelah 'neither of + plural', kata kerja boleh tunggal atau jamak (Neither of them is/are at home)."
        )
    )

    val unit90 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 90,
        title = "all | every | whole",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 180–181 & kunci hlm. 355",
        summaryId = "Membedakan 'everybody / everyone / everything' vs 'all', penggunaan 'whole' (utuh/seluruh untuk kata benda tunggal) vs 'all', serta perbandingan waktu 'every day' vs 'all day / the whole day' dan 'all the time' vs 'every time'.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "everybody / everyone / everything vs all",
                explanationId = "Jangan pakai 'all' sendirian untuk berarti semua orang atau semua hal — gunakan 'everybody / everyone' dan 'everything'. Namun, 'all ...' dapat dipakai dalam pola 'all (that) I ...' yang berarti 'satu-satunya hal yang ...'.",
                formulas = listOf(
                    "✓  Everybody was happy.  |  He thinks he knows everything.   (✗ All were happy.)",
                    "all + S + V  (= satu-satunya hal)  →  All I've eaten today is a banana."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Everybody has their faults.",
                        indonesian = "Setiap orang memiliki kekurangannya masing-masing."
                    ),
                    LessonExample(
                        english = "Everything is the same as it was.",
                        indonesian = "Semuanya masih sama seperti sebelumnya."
                    ),
                    LessonExample(
                        english = "All I want to do is sleep.",
                        indonesian = "Satu-satunya hal yang ingin saya lakukan adalah tidur."
                    )
                )
            ),
            LessonSection(
                code = "B",
                heading = "whole vs all",
                explanationId = "'whole' berarti utuh/seluruh dan dipakai untuk kata benda TUNGGAL dapat dihitung (the whole book, her whole life). Jangan gunakan 'whole' untuk benda tak terhitung (uncountable) — gunakan 'all'.",
                formulas = listOf(
                    "the/my/her + whole + singular noun  →  the whole book | her whole life | the whole box",
                    "all + (the/my) + uncountable noun   →  all the money | all my luggage  (✗ the whole money)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Did you read the whole book?",
                        indonesian = "Apakah kamu membaca seluruh buku itu?"
                    ),
                    LessonExample(
                        english = "Emily has lived her whole life in the same town.",
                        indonesian = "Emily telah menjalani seluruh hidupnya di kota yang sama."
                    ),
                    LessonExample(
                        english = "Did you spend all the money I gave you?",
                        indonesian = "Apakah kamu menghabiskan semua uang yang saya berikan?"
                    ),
                    LessonExample(
                        english = "He ate the whole box of chocolates.",
                        indonesian = "Dia memakan seluruh kotak cokelat itu."
                    ),
                    LessonExample(
                        english = "All my luggage was stolen.",
                        indonesian = "Semua barang bawaan saya dicuri."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "every (Frekuensi) vs all day / the whole day (Durasi)",
                explanationId = "Gunakan 'every' untuk menyatakan seberapa sering sesuatu terjadi (every day, every ten minutes). Gunakan 'all day' atau 'the whole day' (tanpa 'the' setelah 'all') untuk menyatakan sepanjang hari dari pagi hingga malam.",
                formulas = listOf(
                    "every + singular time  →  every day | every week | every ten minutes  (frekuensi)",
                    "all day / all week     =  the whole day / the whole week              (sepanjang waktu)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It rained the whole week. / It rained all week.",
                        indonesian = "Hujan turun sepanjang minggu."
                    ),
                    LessonExample(
                        english = "There's a bus every ten minutes.",
                        indonesian = "Ada bus setiap sepuluh menit."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "all the time vs every time & Kata Kerja Tunggal",
                explanationId = "'all the time' berarti terus-menerus, sedangkan 'every time' berarti setiap kali. Ingat bahwa every, everybody, everyone, dan everything selalu memakai kata kerja tunggal.",
                formulas = listOf(
                    "all the time  =  terus-menerus   |   every time  =  setiap kali",
                    "every / everybody / everyone / everything  +  singular verb (was, has, is)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Every time I see you, you look different.",
                        indonesian = "Setiap kali saya melihatmu, kamu tampak berbeda."
                    ),
                    LessonExample(
                        english = "Every seat was taken.",
                        indonesian = "Setiap kursi telah terisi."
                    ),
                    LessonExample(
                        english = "Everybody has arrived.",
                        indonesian = "Semua orang telah tiba."
                    )
                ),
                noteId = "Ingat: 'every seat was', 'everybody has', 'everything is' — kata kerjanya selalu tunggal!"
            )
        ),
        keyTakeaways = listOf(
            "Jangan pakai 'all' sendirian untuk orang/benda: pakai everybody/everyone/everything. 'All I ...' = satu-satunya hal yang ...",
            "'whole' dipakai untuk singular countable noun (the whole book); uncountable wajib pakai 'all' (all the money, all my luggage).",
            "every (frekuensi) vs all/the whole (sepanjang durasi); all the time (terus-menerus) vs every time (setiap kali). Verb setelah every/everybody/everything selalu tunggal."
        )
    )
}
