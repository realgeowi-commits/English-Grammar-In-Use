package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons53To54 {

    val unit53 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 53,
        title = "Verb + -ing (enjoy doing / stop doing etc.)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 106–107 & kunci hlm. 347",
        summaryId = "Memahami daftar kata kerja yang wajib diikuti bentuk verb-ing (bukan to + infinitive) seperti enjoy, mind, suggest, stop, finish, recommend, consider, admit, deny, avoid, risk, imagine, fancy, serta phrasal verbs (give up, put off, go on/carry on, keep/keep on), termasuk bentuk negatif (not -ing), pola verb + somebody + -ing, having done, dan klausa that.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Kata Kerja yang Wajib Diikuti -ing (Bukan to ...)",
                explanationId = "Beberapa kata kerja utama diikuti langsung oleh kata kerja berakhiran -ing (gerund), bukan 'to ...'. Kelompok ini meliputi: enjoy, mind, suggest, stop, finish, recommend, consider, admit, deny, avoid, risk, imagine, dan fancy.",
                formulas = listOf(
                    "verb + -ing   →   enjoy / mind / suggest / stop / finish + doing",
                    "✗ Salah  →  I enjoy to read.   |   ✓ Benar  →  I enjoy reading.",
                    "Bentuk negatif  →  verb + not + -ing   (enjoy not having to get up early)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I enjoy reading.",
                        indonesian = "Saya menikmati membaca."
                    ),
                    LessonExample(
                        english = "Would you mind closing the door?",
                        indonesian = "Apakah kamu keberatan menutup pintu?"
                    ),
                    LessonExample(
                        english = "Chris suggested going to the cinema.",
                        indonesian = "Chris menyarankan pergi ke bioskop."
                    ),
                    LessonExample(
                        english = "Suddenly everybody stopped talking.",
                        indonesian = "Tiba-tiba semua orang berhenti berbicara."
                    ),
                    LessonExample(
                        english = "He tried to avoid answering my question.",
                        indonesian = "Dia mencoba menghindari menjawab pertanyaan saya."
                    ),
                    LessonExample(
                        english = "I considered applying for the job.",
                        indonesian = "Saya mempertimbangkan untuk melamar pekerjaan itu."
                    ),
                    LessonExample(
                        english = "When I'm on holiday, I enjoy not having to get up early.",
                        indonesian = "Saat saya sedang liburan, saya menikmati tidak harus bangun pagi."
                    ),
                    LessonExample(
                        english = "Would you mind not interrupting me all the time?",
                        indonesian = "Apakah kamu keberatan untuk tidak terus-menerus memotong pembicaraan saya?"
                    )
                ),
                noteId = "Hafalkan daftar inti ini karena sangat sering muncul di ujian dan percakapan sehari-hari: enjoy, mind, suggest, stop, finish, recommend, consider, admit, deny, avoid, risk, imagine, fancy."
            ),
            LessonSection(
                code = "B",
                heading = "Phrasal Verbs yang Diikuti -ing",
                explanationId = "Beberapa kata kerja frasa (phrasal verbs) juga selalu diikuti oleh bentuk -ing: give up (= berhenti/menyerah), put off (= menunda), go on atau carry on (= melanjutkan), dan keep atau keep on (= melakukan terus-menerus atau berulang).",
                formulas = listOf(
                    "give up + -ing   →   berhenti melakukan kebiasaan",
                    "put off + -ing   →   menunda melakukan sesuatu",
                    "go on / carry on + -ing   →   melanjutkan aktivitas",
                    "keep / keep on + -ing   →   terus-menerus / berulang kali"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I've given up buying newspapers.",
                        indonesian = "Saya sudah berhenti membeli koran."
                    ),
                    LessonExample(
                        english = "You shouldn't put off telling him.",
                        indonesian = "Kamu seharusnya tidak menunda untuk memberi tahunya."
                    ),
                    LessonExample(
                        english = "I've put off paying this bill so many times.",
                        indonesian = "Saya sudah terlalu sering menunda membayar tagihan ini."
                    ),
                    LessonExample(
                        english = "My memory is getting worse. I keep forgetting things.",
                        indonesian = "Daya ingat saya makin memburuk. Saya terus saja melupakan berbagai hal."
                    ),
                    LessonExample(
                        english = "Please stop making so much noise!",
                        indonesian = "Tolong berhenti membuat begitu banyak keributan!"
                    )
                ),
                noteId = "Pada 'keep', kita bisa memakai 'keep doing' maupun 'keep on doing' dengan makna yang hampir sama untuk hal yang berulang atau berlangsung terus."
            ),
            LessonSection(
                code = "C",
                heading = "Pola verb + somebody + -ing",
                explanationId = "Setelah beberapa kata kerja tertentu (seperti stop, keep, imagine, mind), kita dapat menempatkan objek (orang atau benda) sebelum bentuk -ing untuk menyatakan siapa yang melakukan aksi tersebut.",
                formulas = listOf(
                    "verb + somebody / something + -ing",
                    "Contoh  →  stop people doing ...  |  keep you waiting  |  stop it raining"
                ),
                examples = listOf(
                    LessonExample(
                        english = "You can't stop people doing what they want.",
                        indonesian = "Kamu tidak bisa menghentikan orang melakukan apa yang mereka inginkan."
                    ),
                    LessonExample(
                        english = "Sorry to keep you waiting so long.",
                        indonesian = "Maaf sudah membuat kamu menunggu begitu lama."
                    ),
                    LessonExample(
                        english = "We can't stop it raining.",
                        indonesian = "Kita tidak bisa menghentikan hujan turun."
                    )
                ),
                noteId = "Dalam bahasa Inggris sehari-hari, pola 'stop somebody doing' jauh lebih umum daripada menambahkan 'from' sebelum -ing."
            ),
            LessonSection(
                code = "D",
                heading = "Bentuk Selesai: having done",
                explanationId = "Untuk merujuk pada tindakan yang sudah selesai terjadi sebelum kata kerja utama (terutama setelah admit, deny, regret, dll.), kita dapat memakai 'having + V3' (having done). Namun dalam banyak kalimat, bentuk -ing biasa juga sudah benar dan lebih ringkas.",
                formulas = listOf(
                    "admit / deny + having + V3   (aksi selesai lebih dulu)",
                    "Alternatif umum  →  admit / deny + V-ing   (keduanya benar)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "They admitted having stolen the money.",
                        indonesian = "Mereka mengakui telah mencuri uang itu."
                    ),
                    LessonExample(
                        english = "They admitted stealing the money.",
                        indonesian = "Mereka mengakui mencuri uang itu."
                    )
                ),
                noteId = "Pada percakapan biasa, bentuk sederhana 'stealing' lebih sering digunakan daripada 'having stolen' jika urutan waktunya sudah jelas dari konteks."
            ),
            LessonSection(
                code = "E",
                heading = "Pola Klausa that (admit, deny, suggest, recommend)",
                explanationId = "Setelah kata kerja admit, deny, suggest, dan recommend, kita juga bisa menggunakan klausa 'that' (kata 'that' boleh dihilangkan). Khusus dengan suggest dan recommend, kata kerja dalam klausa boleh berbentuk dasar (subjunctive) atau memakai 'should'.",
                formulas = listOf(
                    "suggest / recommend + (that) + Subject + V1 (dasar) / should + V1",
                    "admit / deny + (that) + Subject + Verb",
                    "✗ Salah  →  Chris suggested me to go.   |   ✓ Benar  →  Chris suggested (that) we go."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Chris suggested (that) we go to the cinema.",
                        indonesian = "Chris menyarankan agar kita pergi ke bioskop."
                    ),
                    LessonExample(
                        english = "They denied (that) they had stolen the money.",
                        indonesian = "Mereka menyangkal bahwa mereka telah mencuri uang itu."
                    )
                ),
                noteId = "Jangan pernah memakai 'suggest + objek + to ...'. Gunakan 'suggest + -ing' atau 'suggest (that) + subjek + kata kerja'."
            )
        ),
        keyTakeaways = listOf(
            "Kata kerja seperti enjoy, mind, suggest, stop, finish, recommend, consider, admit, deny, avoid, risk, imagine, dan fancy selalu diikuti -ing.",
            "Phrasal verbs seperti give up, put off, go on/carry on, dan keep/keep on juga diikuti bentuk -ing.",
            "Bentuk negatifnya adalah 'not -ing' (enjoy not having to get up early).",
            "Gunakan 'verb + somebody + -ing' (keep you waiting, stop it raining) dan 'having done' untuk aksi selesai.",
            "Setelah suggest, recommend, admit, deny, kamu bisa memakai klausa '(that) ...'; jangan pakai 'suggest me to ...'."
        )
    )

    val unit54 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 54,
        title = "Verb + to ... (decide to ... / forget to ... etc.)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 108–109 & kunci hlm. 347",
        summaryId = "Memahami daftar kata kerja yang wajib diikuti to + infinitive (offer, agree, refuse, decide, plan, arrange, hope, forget, manage, fail, promise, threaten, deserve, afford, learn, tend), aturan khusus dare vs daren't, pola seem/appear/pretend/claim dengan to / to be -ing / to have done, serta pola verb + kata tanya + to ....",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Kata Kerja yang Wajib Diikuti to + infinitive",
                explanationId = "Kelompok kata kerja berikut diikuti oleh 'to + V1' (to infinitive): offer, agree, refuse, decide, plan, arrange, hope, forget, manage, fail, promise, threaten, deserve, afford, learn, dan tend. Bentuk negatifnya dibentuk dengan meletakkan 'not' sebelum 'to'.",
                formulas = listOf(
                    "verb + to + V1   →   decide / offer / agree / refuse / hope / afford + to do",
                    "Bentuk negatif  →  verb + not + to + V1   (We decided not to go out.)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "We decided to take a taxi home.",
                        indonesian = "Kami memutuskan untuk naik taksi pulang."
                    ),
                    LessonExample(
                        english = "Simon agreed to help him.",
                        indonesian = "Simon setuju untuk membantunya."
                    ),
                    LessonExample(
                        english = "I failed to attract her attention.",
                        indonesian = "Saya gagal menarik perhatiannya."
                    ),
                    LessonExample(
                        english = "He tends to talk too much.",
                        indonesian = "Dia cenderung terlalu banyak bicara."
                    ),
                    LessonExample(
                        english = "We decided not to go out.",
                        indonesian = "Kami memutuskan untuk tidak pergi keluar."
                    ),
                    LessonExample(
                        english = "Don't forget to lock the door.",
                        indonesian = "Jangan lupa mengunci pintu."
                    ),
                    LessonExample(
                        english = "We managed to get to the airport in time.",
                        indonesian = "Kami berhasil sampai di bandara tepat waktu."
                    ),
                    LessonExample(
                        english = "We couldn't afford to live in London.",
                        indonesian = "Kami tidak mampu (secara finansial) tinggal di London."
                    ),
                    LessonExample(
                        english = "I refuse to move.",
                        indonesian = "Saya menolak untuk pindah / bergerak."
                    )
                ),
                noteId = "Bandingkan dengan Unit 53: 'enjoy' selalu memakai -ing ('When I'm tired, I enjoy watching TV.'), sedangkan kata kerja di atas memakai 'to ...'."
            ),
            LessonSection(
                code = "B",
                heading = "Aturan Khusus Kata Kerja dare",
                explanationId = "Setelah kata kerja 'dare' (= berani), kita boleh memakai 'to' ataupun tanpa 'to'. Namun setelah bentuk negatif 'dare not' atau 'daren't', kita wajib menghilangkan 'to' (bare infinitive).",
                formulas = listOf(
                    "didn't dare + (to) V1   →   boleh pakai 'to' atau tanpa 'to'",
                    "dare not / daren't + V1   →   TANPA 'to'   (✗ I daren't to tell him)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "I didn't dare to tell him. / I didn't dare tell him.",
                        indonesian = "Saya tidak berani memberi tahunya."
                    ),
                    LessonExample(
                        english = "I daren't tell him.",
                        indonesian = "Saya tidak berani memberi tahunya."
                    )
                ),
                noteId = "Ingat perbedaan pentingnya: 'didn't dare (to) tell' fleksibel, tetapi 'daren't tell' tidak pernah memakai 'to'."
            ),
            LessonSection(
                code = "C",
                heading = "seem, appear, pretend, claim (+ to / to be -ing / to have done)",
                explanationId = "Kata kerja seem (= tampak), appear (= kelihatan), pretend (= berpura-pura), dan claim (= mengklaim) dapat diikuti 'to + V1', continuous infinitive ('to be + -ing') untuk aksi yang sedang berlangsung, atau perfect infinitive ('to have + V3') untuk aksi yang sudah terjadi.",
                formulas = listOf(
                    "Keadaan / umum  →  seem / appear / pretend / claim + (not) to + V1",
                    "Sedang berlangsung  →  ... + to be + V-ing   (pretended to be reading)",
                    "Sudah terjadi  →  ... + to have + V3   (I seem to have lost my keys.)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "They seem to have plenty of money.",
                        indonesian = "Mereka tampaknya punya banyak uang."
                    ),
                    LessonExample(
                        english = "Ann pretended not to see me.",
                        indonesian = "Ann berpura-pura tidak melihat saya."
                    ),
                    LessonExample(
                        english = "I seem to have lost my keys.",
                        indonesian = "Saya tampaknya kehilangan kunci saya."
                    ),
                    LessonExample(
                        english = "I pretended to be asleep.",
                        indonesian = "Saya berpura-pura sedang tertidur."
                    ),
                    LessonExample(
                        english = "Tom appears to be worried about something.",
                        indonesian = "Tom kelihatan sedang khawatir tentang sesuatu."
                    )
                ),
                noteId = "Gunakan 'to have + V3' ketika peristiwa yang tampak/diklaim tersebut terjadi lebih dulu daripada waktu saat kita berbicara."
            ),
            LessonSection(
                code = "D",
                heading = "Kata Kerja + Kata Tanya (what / how / where / whether) + to ...",
                explanationId = "Setelah kata kerja seperti ask, know, decide, remember, forget, learn, explain, understand, wonder, show, tell, advise, dan teach, kita bisa menempatkan kata tanya (what, how, where, whether) diikuti 'to + V1'.",
                formulas = listOf(
                    "verb (+ object) + what / how / where / whether + to + V1",
                    "Contoh  →  know what to do  |  ask how to get there  |  show me how to use ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "We asked how to get to the station.",
                        indonesian = "Kami bertanya bagaimana cara menuju ke stasiun."
                    ),
                    LessonExample(
                        english = "Can somebody show me how to use this camera?",
                        indonesian = "Bisakah seseorang menunjukkan kepada saya cara menggunakan kamera ini?"
                    ),
                    LessonExample(
                        english = "Do you know what to do if there was a fire?",
                        indonesian = "Apakah kamu tahu apa yang harus dilakukan jika terjadi kebakaran?"
                    )
                ),
                noteId = "Perhatikan bahwa kata kerja seperti show, tell, advise, dan teach biasanya memerlukan objek orang sebelum kata tanya (show me how to ...)."
            )
        ),
        keyTakeaways = listOf(
            "Kata kerja offer, agree, refuse, decide, plan, arrange, hope, forget, manage, fail, promise, threaten, deserve, afford, learn, dan tend diikuti 'to + V1'.",
            "Bentuk negatifnya adalah 'not to ...' (decided not to go out).",
            "Setelah 'didn't dare' boleh memakai atau tanpa 'to', tetapi setelah 'dare not / daren't' wajib tanpa 'to'.",
            "Gunakan seem, appear, pretend, claim bersama 'to V1', 'to be V-ing', atau 'to have V3' sesuai waktu aksinya.",
            "Gunakan pola 'verb (+ objek) + what/how/where/whether + to V1' untuk menyatakan cara atau pilihan tindakan."
        )
    )
}
