package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons13To16 {

    val unit13 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 13,
        title = "Present perfect and past 1 (I have done and I did)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 26–27",
        summaryId = "Membedakan Present perfect (have done) yang terhubung dengan keadaan sekarang dan Past simple (did) yang hanya menceritakan masa lampau.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Perbandingan Utama: Present Perfect vs Past Simple",
                explanationId = "Present perfect (I have done) adalah bentuk waktu present yang selalu memberi tahu kondisi sekarang. Sebaliknya, Past simple (I did) hanya menceritakan masa lampau dan belum tentu masih berlaku sekarang.",
                formulas = listOf(
                    "Present perfect: S + have/has + V3  →  hasil/kondisi masih terasa sekarang",
                    "Past simple: S + V2  →  kejadian masa lampau saja (kondisi sekarang tidak diketahui / sudah berubah)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Tom has lost his key. (= He doesn't have it now.)",
                        indonesian = "Tom kehilangan kuncinya. (Artinya: sekarang dia tidak punya kuncinya.)"
                    ),
                    LessonExample(
                        english = "Tom lost his key. (= We don't know whether he has it now or not.)",
                        indonesian = "Tom kehilangan kuncinya (waktu lalu). (Kita tidak tahu apakah sekarang sudah ketemu atau belum.)"
                    ),
                    LessonExample(
                        english = "They've gone away. They'll be back on Friday.",
                        indonesian = "Mereka sedang pergi ke luar kota. Mereka akan kembali hari Jumat."
                    ),
                    LessonExample(
                        english = "They went away, but I think they're back at home now.",
                        indonesian = "Mereka sempat pergi, tetapi saya rasa sekarang mereka sudah pulang."
                    ),
                    LessonExample(
                        english = "It has stopped raining now, so we don't need the umbrella.",
                        indonesian = "Hujannya sudah berhenti sekarang, jadi kita tidak perlu payung."
                    ),
                    LessonExample(
                        english = "It stopped raining for a while, but now it's raining again.",
                        indonesian = "Hujannya sempat berhenti sebentar, tetapi sekarang hujan lagi."
                    )
                ),
                noteId = "Contoh lain: 'Everybody has gone home.' (sekarang kantor kosong) vs 'Helen went to New York for a holiday, but she's back home in London now.' • 'Yes, I had a headache, but it's OK now.'"
            ),
            LessonSection(
                code = "B",
                heading = "Kejadian Baru/Terkini vs Kejadian Lama/Sejarah",
                explanationId = "Untuk kejadian baru atau terkini, kita bisa memakai Present perfect (atau Past simple). Namun, untuk hal yang sudah lama berlalu, peristiwa masa lalu yang terpisah dari sekarang, atau tokoh sejarah, WAJIB gunakan Past simple.",
                formulas = listOf(
                    "Kejadian baru/terkini  →  Present perfect (have/has + V3) atau Past simple",
                    "Kejadian lama / sejarah  →  WAJIB Past simple (V2 / was / were)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I've repaired the washing machine. It's working OK now.",
                        indonesian = "Saya sudah memperbaiki mesin cuci. Sekarang sudah berfungsi normal."
                    ),
                    LessonExample(
                        english = "Hannah has had a baby! It's a boy.",
                        indonesian = "Hannah baru saja melahirkan bayi! Bayinya laki-laki."
                    ),
                    LessonExample(
                        english = "Mozart was a composer. He wrote more than 600 pieces of music.",
                        indonesian = "Mozart adalah seorang komponis. Ia menulis lebih dari 600 karya musik."
                    ),
                    LessonExample(
                        english = "My mother grew up in Italy.",
                        indonesian = "Ibu saya tumbuh besar di Italia."
                    ),
                    LessonExample(
                        english = "Who invented the telephone?",
                        indonesian = "Siapa yang menemukan telepon?"
                    )
                ),
                noteId = "Perhatikan: Jangan katakan 'Mozart has written...' atau 'Who has invented paper?'. Gunakan Past simple: 'How many plays did William Shakespeare write?' / 'Where were you born?' / 'Albert Einstein was the scientist who developed the theory of relativity.'"
            ),
            LessonSection(
                code = "C",
                heading = "Informasi Baru vs Detail Lanjutan",
                explanationId = "Saat menyampaikan informasi baru untuk pertama kali, gunakan Present perfect. Namun begitu pembicaraan berlanjut membahas detail kejadiannya (bagaimana, di mana, kapan), beralihlah ke Past simple.",
                formulas = listOf(
                    "Pembuka berita baru  →  Present perfect (I've burnt / I've found / He's broken)",
                    "Detail lanjutan  →  Past simple (How did ...? / Where did ...? / He fell ...)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "A: Ow! I've burnt myself.  B: How did you do that?  A: I picked up a hot dish.",
                        indonesian = "A: Aduh! Tangan saya kena luka bakar. B: Bagaimana bisa? A: Saya mengangkat piring panas."
                    ),
                    LessonExample(
                        english = "A: I've found my phone.  B: Where did you find it?  A: It was at the bottom of my bag.",
                        indonesian = "A: Saya sudah menemukan ponsel saya. B: Di mana kamu menemukannya? A: Ada di dasar tas saya."
                    ),
                    LessonExample(
                        english = "He's broken his arm. — How did that happen? — He fell off a ladder.",
                        indonesian = "Lengannya patah. — Bagaimana itu bisa terjadi? — Ia jatuh dari tangga."
                    )
                ),
                noteId = "Bandingkan juga: 'I studied German at school, but I've forgotten most of it now.' dan 'The police arrested three people, but later they let them go.'"
            )
        ),
        keyTakeaways = listOf(
            "Present perfect (have done) menunjukkan kondisi sekarang; Past simple (did) hanya bercerita tentang masa lalu.",
            "Tokoh sejarah dan fakta masa lalu yang sudah berakhir wajib memakai Past simple (Mozart wrote, Who invented ... ?).",
            "Awali berita baru dengan Present perfect, lalu lanjutkan detail cerita dengan Past simple."
        )
    )

    val unit14 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 14,
        title = "Present perfect and past 2 (I have done and I did)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 28–29",
        summaryId = "Menggunakan Past simple untuk waktu lampau yang sudah selesai (yesterday, last week, in 1999) dan Present perfect untuk periode yang masih berlanjut sampai sekarang.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Waktu Lampau yang Sudah Selesai (Finished Time)",
                explanationId = "JANGAN gunakan Present perfect ketika ada keterangan waktu yang sudah selesai seperti yesterday, last year, ten minutes ago, in 1999, atau when I was a child. Gunakan Past simple. Gunakan juga Past simple untuk pertanyaan 'When ... ?' atau 'What time ... ?'.",
                formulas = listOf(
                    "Finished time (yesterday, last week, ... ago, in 1999, when I was ...)  →  Past simple",
                    "Pertanyaan waktu spesifik: When did ... ?  /  What time did ... ?  →  Past simple"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It was very cold yesterday.",
                        indonesian = "Kemarin udaranya sangat dingin."
                    ),
                    LessonExample(
                        english = "Paul and Lucy arrived ten minutes ago.",
                        indonesian = "Paul dan Lucy tiba sepuluh menit yang lalu."
                    ),
                    LessonExample(
                        english = "Did you eat a lot of sweets when you were a child?",
                        indonesian = "Apakah kamu makan banyak permen waktu masih kecil?"
                    ),
                    LessonExample(
                        english = "When did your friends arrive?  /  What time did you finish work?",
                        indonesian = "Kapan teman-temanmu tiba? / Jam berapa kamu selesai bekerja?"
                    ),
                    LessonExample(
                        english = "Tom has lost his key.  vs  Tom lost his key yesterday.",
                        indonesian = "Tom kehilangan kuncinya (sekarang tidak bisa masuk) vs Tom kehilangan kuncinya kemarin."
                    )
                ),
                noteId = "Contoh latihan hlm. 29: 'I bought a new car last week.' • 'Where were you yesterday evening?' • 'Maria left school in 1999.' • 'When was this bridge built?'"
            ),
            LessonSection(
                code = "B",
                heading = "Periode Berlanjut sampai Sekarang vs Sudah Selesai",
                explanationId = "Gunakan Present perfect untuk periode waktu yang belum berakhir hingga saat ini (today, this week, since 2010, recently). Gunakan Past simple untuk periode yang seluruhnya sudah berlalu (yesterday, last week, from 2010 to 2014).",
                formulas = listOf(
                    "Belum selesai (today, this week, this year, recently, since 2010)  →  Present perfect",
                    "Sudah selesai (yesterday, last week, last year, from 2010 to 2014)  →  Past simple"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I've done a lot of work today.  vs  I did a lot of work yesterday.",
                        indonesian = "Hari ini saya sudah mengerjakan banyak pekerjaan vs Kemarin saya mengerjakan banyak pekerjaan."
                    ),
                    LessonExample(
                        english = "It hasn't rained this week.  vs  It didn't rain last week.",
                        indonesian = "Minggu ini belum hujan vs Minggu lalu tidak hujan."
                    ),
                    LessonExample(
                        english = "Have you seen Anna this morning? (masih pagi)  vs  Did you see Anna this morning? (sudah siang/sore)",
                        indonesian = "Apakah kamu melihat Anna pagi ini? (pagi masih berlangsung vs pagi sudah lewat)"
                    ),
                    LessonExample(
                        english = "I've been working here since 2010.  vs  I worked here from 2010 to 2014.",
                        indonesian = "Saya sudah bekerja di sini sejak 2010 (masih bekerja) vs Saya bekerja di sini dari 2010 sampai 2014."
                    ),
                    LessonExample(
                        english = "Jack lives in Los Angeles. He has lived there for seven years.",
                        indonesian = "Jack tinggal di Los Angeles. Dia sudah tinggal di sana selama tujuh tahun (hingga kini)."
                    ),
                    LessonExample(
                        english = "Jack lived in New York for ten years. Now he lives in Los Angeles.",
                        indonesian = "Jack dulu tinggal di New York selama sepuluh tahun. Sekarang dia tinggal di Los Angeles."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Latihan Perbandingan Penting",
                explanationId = "Selalu periksa apakah konteks waktu masih menyentuh hari ini atau sudah benar-benar tertutup di masa lampau sebelum memilih have/has + V3 atau V2.",
                formulas = listOf(
                    "recently / this year / today / since we arrived  →  have / has + V3",
                    "last week / yesterday / before I was born / then he gave it up  →  V2"
                ),
                examples = listOf(
                    LessonExample(
                        english = "The weather has been cold recently.  /  It was cold last week.",
                        indonesian = "Cuaca akhir-akhir ini dingin. / Minggu lalu cuacanya dingin."
                    ),
                    LessonExample(
                        english = "I haven't eaten any fruit today.  /  I didn't eat any fruit yesterday.",
                        indonesian = "Hari ini saya belum makan buah. / Kemarin saya tidak makan buah."
                    ),
                    LessonExample(
                        english = "Emily has earned a lot of money this year.  /  She didn't earn so much last year.",
                        indonesian = "Emily sudah menghasilkan banyak uang tahun ini. / Ia tidak menghasilkan sebanyak itu tahun lalu."
                    ),
                    LessonExample(
                        english = "Edward worked in a bank for 15 years. Then he gave it up. Now he works as a gardener.",
                        indonesian = "Edward dulu bekerja di bank selama 15 tahun. Lalu ia berhenti. Sekarang ia bekerja sebagai tukang kebun."
                    ),
                    LessonExample(
                        english = "My grandfather died before I was born. I never met him.",
                        indonesian = "Kakek saya meninggal sebelum saya lahir. Saya tidak pernah bertemu dengannya."
                    ),
                    LessonExample(
                        english = "It's been very warm here since we arrived. — Yes, it was 35 degrees yesterday.",
                        indonesian = "Di sini sangat hangat sejak kita tiba. — Ya, kemarin suhunya 35 derajat."
                    )
                ),
                noteId = "Contoh lain hlm. 29: 'There was a bus drivers' strike last week, so there were no buses.'"
            )
        ),
        keyTakeaways = listOf(
            "Jangan pernah pakai Present perfect dengan yesterday, last week, ... ago, atau in 1999.",
            "Pertanyaan When ... ? dan What time ... ? selalu memakai Past simple.",
            "Perhatikan apakah periode waktu (this morning, this year, for X years) masih berjalan atau sudah selesai."
        )
    )

    val unit15 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 15,
        title = "Past perfect (I had done)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 30–31",
        summaryId = "Menggunakan Past perfect (had + V3) untuk menyatakan kejadian yang sudah lebih dulu terjadi sebelum titik waktu atau kejadian lain di masa lampau.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Rumus & Kegunaan Past Perfect",
                explanationId = "Past perfect dibentuk dengan had ('d) + past participle (V3). Kita menggunakannya untuk membicarakan sesuatu yang terjadi LEBIH AWAL daripada titik waktu tertentu yang sedang kita bicarakan di masa lampau.",
                formulas = listOf(
                    "(+) Subjek + had ('d) + V3 (had gone, had seen, had finished)",
                    "(−) Subjek + hadn't + V3 (hadn't flown, hadn't heard)",
                    "(?) Had + Subjek + V3?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Sarah arrived at the party at 11 o'clock. Paul left at 10.30. So when Sarah arrived at the party, Paul had already gone home.",
                        indonesian = "Sarah tiba di pesta pukul 11. Paul pulang pukul 10.30. Jadi saat Sarah tiba, Paul sudah pulang."
                    ),
                    LessonExample(
                        english = "When we got home last night, we found that somebody had broken into the flat.",
                        indonesian = "Saat kami pulang tadi malam, kami mendapati seseorang telah membobol apartemen."
                    ),
                    LessonExample(
                        english = "Karen didn't come to the cinema with us. She'd already seen the movie.",
                        indonesian = "Karen tidak ikut ke bioskop bersama kami. Ia sudah menonton film itu sebelumnya."
                    ),
                    LessonExample(
                        english = "The people sitting next to me on the plane were nervous. They hadn't flown before.",
                        indonesian = "Orang-orang yang duduk di sebelah saya di pesawat merasa gugup. Mereka belum pernah naik pesawat sebelumnya."
                    )
                ),
                noteId = "Contoh latihan hlm. 31: 'There was a picture lying on the floor. It had fallen off the wall.' • 'We were driving along the road when we saw a car which had broken down, so we stopped to help.'"
            ),
            LessonSection(
                code = "B",
                heading = "Present Perfect (have done) vs Past Perfect (had done)",
                explanationId = "Past perfect adalah padanan masa lampau dari Present perfect. Present perfect menghubungkan kejadian masa lalu ke 'sekarang' (now), sedangkan Past perfect menghubungkan kejadian yang lebih awal ke titik waktu 'masa lampau' (past).",
                formulas = listOf(
                    "Present perfect (have/has + V3)  →  sebelum SEKARANG",
                    "Past perfect (had + V3)  →  sebelum SAAT ITU di masa lalu"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Who is that woman? I've seen her before, but I can't remember where.",
                        indonesian = "Siapa wanita itu? Saya pernah melihatnya sebelumnya (tapi sekarang lupa di mana)."
                    ),
                    LessonExample(
                        english = "I wasn't sure who she was. I'd seen her before, but I couldn't remember where.",
                        indonesian = "Saat itu saya tidak yakin siapa dia. Saya pernah melihatnya sebelumnya (sebelum kejadian itu)."
                    ),
                    LessonExample(
                        english = "The house is dirty. They haven't cleaned it for weeks.",
                        indonesian = "Rumahnya kotor sekarang. Mereka sudah berminggu-minggu belum membersihkannya."
                    ),
                    LessonExample(
                        english = "The house was dirty. They hadn't cleaned it for weeks.",
                        indonesian = "Rumahnya kotor waktu itu. Mereka sudah berminggu-minggu belum membersihkannya."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Past Simple (left, was) vs Past Perfect (had left, had been)",
                explanationId = "Perhatikan perbedaan urutan waktu antara Past simple dan Past perfect. Past simple menyatakan tindakan terjadi SETELAH atau BERSAMAAN dengan titik waktu masa lalu, sedangkan Past perfect terjadi SEBELUMNYA.",
                formulas = listOf(
                    "left / was  →  terjadi setelah atau bersamaan saat itu",
                    "had left / had been  →  sudah terjadi/selesai sebelum saat itu"
                ),
                examples = listOf(
                    LessonExample(
                        english = "A: Was Tom there when you arrived?  B: Yes, but he left soon afterwards.",
                        indonesian = "A: Apakah Tom ada saat kamu tiba? B: Ya, tetapi ia pergi tidak lama kemudian."
                    ),
                    LessonExample(
                        english = "A: Was Tom there when you arrived?  B: No, he'd already left.",
                        indonesian = "A: Apakah Tom ada saat kamu tiba? B: Tidak, ia sudah pergi duluan."
                    ),
                    LessonExample(
                        english = "Kate wasn't at home when I phoned. She was at her mother's house.",
                        indonesian = "Kate tidak ada di rumah saat saya menelepon. Ia sedang berada di rumah ibunya."
                    ),
                    LessonExample(
                        english = "Kate had just got home when I phoned. She'd been at her mother's house.",
                        indonesian = "Kate baru saja tiba di rumah saat saya menelepon. Ia tadi baru dari rumah ibunya."
                    )
                ),
                noteId = "Contoh lain hlm. 31: 'I went to Laura's house this morning and rang her doorbell, but there was no answer. She'd gone out.' • 'He'd sent her lots of emails, but she'd never replied to them.'"
            )
        ),
        keyTakeaways = listOf(
            "Rumus Past perfect adalah had ('d) + past participle (V3) untuk semua subjek.",
            "Gunakan untuk peristiwa yang terjadi lebih dulu sebelum peristiwa lain di masa lampau.",
            "Past perfect (had seen) adalah bentuk lampau dari Present perfect (have seen)."
        )
    )

    val unit16 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 16,
        title = "Past perfect continuous (I had been doing)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 32–33",
        summaryId = "Menggunakan Past perfect continuous (had been + -ing) untuk menyatakan aktivitas yang berlangsung terus-menerus selama suatu periode sebelum titik waktu tertentu di masa lampau.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Rumus & Kegunaan Past Perfect Continuous",
                explanationId = "Past perfect continuous dibentuk dengan had ('d) + been + Verb-ing. Gunakan untuk menyatakan aktivitas yang berlangsung terus-menerus (atau baru saja berhenti dengan bekas yang terlihat) sebelum titik waktu tertentu di masa lampau.",
                formulas = listOf(
                    "(+) Subjek + had ('d) + been + Verb-ing",
                    "(−) Subjek + hadn't + been + Verb-ing",
                    "(?) Had + Subjek + been + Verb-ing?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Yesterday morning I got up and looked out of the window. The sun was shining, but the ground was very wet. It had been raining.",
                        indonesian = "Kemarin pagi saya bangun dan melihat ke luar jendela. Matahari bersinar, tetapi tanah sangat basah. Sebelumnya hujan turun."
                    ),
                    LessonExample(
                        english = "When the boys came into the house, their clothes were dirty, their hair was untidy and one of them had a black eye. They'd been fighting.",
                        indonesian = "Saat anak-anak laki-laki itu masuk rumah, baju mereka kotor, rambut berantakan, dan salah satu matanya lebam. Mereka habis berkelahi."
                    ),
                    LessonExample(
                        english = "I was very tired when I got home. I'd been working hard all day.",
                        indonesian = "Saya sangat lelah ketika sampai di rumah. Saya sudah bekerja keras seharian."
                    ),
                    LessonExample(
                        english = "When I went to Madrid a few years ago, I stayed with a friend of mine. She hadn't been living there very long, but she knew the city very well.",
                        indonesian = "Ketika saya ke Madrid beberapa tahun lalu, saya menginap di rumah teman. Ia belum lama tinggal di sana, tetapi ia sangat mengenal kota itu."
                    )
                ),
                noteId = "Catatan: Anda bisa menyatakan durasi sebelum masa lalu, misalnya: 'We'd been playing tennis for about half an hour when it started to rain heavily.'"
            ),
            LessonSection(
                code = "B",
                heading = "Present Perfect Continuous vs Past Perfect Continuous",
                explanationId = "Past perfect continuous (had been -ing) adalah bentuk lampau dari Present perfect continuous (have been -ing). Present melihat ke masa sekarang, sedangkan Past melihat ke titik waktu di masa lalu.",
                formulas = listOf(
                    "have/has been + -ing  →  berlangsung / berbekas hingga SEKARANG",
                    "had been + -ing  →  berlangsung / berbekas hingga SAAT ITU di masa lalu"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I hope the bus comes soon. I've been waiting for 20 minutes. (before now)",
                        indonesian = "Semoga busnya segera datang. Saya sudah menunggu selama 20 menit (sampai sekarang)."
                    ),
                    LessonExample(
                        english = "At last the bus came. I'd been waiting for 20 minutes. (before the bus came)",
                        indonesian = "Akhirnya busnya datang juga. Saya sudah menunggu selama 20 menit (sebelum bus datang)."
                    ),
                    LessonExample(
                        english = "James is out of breath. He has been running.",
                        indonesian = "James terengah-engah sekarang. Dia habis berlari."
                    ),
                    LessonExample(
                        english = "James was out of breath. He had been running.",
                        indonesian = "James terengah-engah waktu itu. Dia habis berlari."
                    )
                )
            ),
            LessonSection(
                code = "C",
                heading = "Past Continuous (was doing) vs Past Perfect Continuous (had been doing)",
                explanationId = "Past continuous (was doing) menunjukkan kejadian yang SEDANG berlangsung pada saat itu. Past perfect continuous (had been doing) menunjukkan aktivitas yang sudah dimulai dan berlangsung SEBELUM saat itu (sering kali menjelaskan sebab/akibat).",
                formulas = listOf(
                    "was/were + -ing  →  sedang terjadi tepat pada momen lampau itu",
                    "had been + -ing  →  sudah berlangsung selama periode sebelum momen lampau itu"
                ),
                examples = listOf(
                    LessonExample(
                        english = "It wasn't raining when we went out. The sun was shining. But it had been raining, so the ground was wet.",
                        indonesian = "Saat kami keluar tidak sedang hujan. Matahari bersinar. Tetapi sebelumnya sudah hujan, jadi tanahnya basah."
                    ),
                    LessonExample(
                        english = "Katherine was lying on the sofa. She was tired because she'd been working hard.",
                        indonesian = "Katherine sedang berbaring di sofa. Ia lelah karena sebelumnya ia telah bekerja keras."
                    )
                )
            ),
            LessonSection(
                code = "D",
                heading = "Kata Kerja Keadaan (Stative Verbs)",
                explanationId = "Beberapa kata kerja (seperti know, like, believe, want, belong) TIDAK digunakan dalam bentuk continuous. Untuk kata kerja tersebut, gunakan Past perfect simple (had + V3), bukan had been + -ing.",
                formulas = listOf(
                    "Aksi: had been working / had been waiting / had been living",
                    "Keadaan (know, like, believe): WAJIB had known / had liked (BUKAN had been knowing)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We were good friends. We had known each other for years.",
                        indonesian = "Kami adalah sahabat baik. Kami sudah saling mengenal selama bertahun-tahun."
                    ),
                    LessonExample(
                        english = "I was sad when the shop closed. I had always liked going there.",
                        indonesian = "Saya sedih saat toko itu tutup. Saya selalu suka pergi ke sana."
                    )
                ),
                noteId = "Ingat: 'We had been knowing' adalah bentuk yang SALAH. Selalu pakai 'We had known'."
            )
        ),
        keyTakeaways = listOf(
            "Rumus Past perfect continuous: had ('d) + been + Verb-ing.",
            "Digunakan untuk aktivitas yang berlangsung atau baru berhenti sebelum titik waktu di masa lampau.",
            "Bandingkan dengan was/were + -ing: 'was raining' = sedang hujan saat itu; 'had been raining' = baru saja hujan sebelumnya.",
            "Kata kerja keadaan (know, like, believe) tetap menggunakan Past perfect simple (had known)."
        )
    )
}
