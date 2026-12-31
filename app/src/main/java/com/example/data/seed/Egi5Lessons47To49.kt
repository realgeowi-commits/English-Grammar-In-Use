package com.example.data.seed

import com.example.domain.model.LessonContent
import com.example.domain.model.LessonExample
import com.example.domain.model.LessonSection

internal object Egi5Lessons47To49 {

    val unit47 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 47,
        title = "Reported speech 1 (he said that ...)",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 94–95 & kunci hlm. 345–346",
        summaryId = "Mempelajari cara melaporkan ucapan orang lain (reported speech / kalimat tidak langsung) dengan mengubah sudut pandang kata ganti, menghilangkan atau mempertahankan kata 'that', memundurkan bentuk waktu (tense) dari present ke past, serta memahami perlakuan khusus untuk kalimat past simple.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Perbandingan Direct Speech vs Reported Speech",
                explanationId = "Ketika kita ingin menceritakan kembali apa yang dikatakan seseorang (reported speech), kita tidak memakai tanda kutip dan biasanya mengubah kata ganti orang (pronoun) sesuai sudut pandang pembicara sekarang. Kata 'that' setelah 'said' bersifat opsional (boleh dipakai atau dihilangkan).",
                formulas = listOf(
                    "Direct speech  →  Paul said, 'I'm feeling ill.'",
                    "Reported speech  →  Paul said (that) he was feeling ill.",
                    "Tanpa 'that'  →  Paul said he was feeling ill.  (lebih alami dalam percakapan)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Direct: Paul said, 'I'm feeling ill.' → Reported: Paul said (that) he was feeling ill.",
                        indonesian = "Paul berkata bahwa dia merasa sakit."
                    ),
                    LessonExample(
                        english = "Direct: 'My parents are fine.' → Reported: He said (that) his parents were fine.",
                        indonesian = "Dia berkata bahwa orang tuanya baik-baik saja."
                    ),
                    LessonExample(
                        english = "Direct: 'I want to go on holiday.' → Reported: Anna said she wanted to go on holiday.",
                        indonesian = "Anna berkata dia ingin pergi berlibur."
                    )
                ),
                noteId = "Kata 'that' boleh dihilangkan tanpa mengubah arti: 'Paul said he was feeling ill' sama benarnya dengan 'Paul said that he was feeling ill'."
            ),
            LessonSection(
                code = "B",
                heading = "Perubahan Bentuk Waktu (Tense) dari Present ke Past",
                explanationId = "Saat melaporkan ucapan di masa lalu ('Paul said ...', 'Anna told me ...'), kata kerja di dalam kalimat langsung biasanya berubah dari bentuk present menjadi bentuk past (backshift).",
                formulas = listOf(
                    "am / is  →  was     |     are  →  were",
                    "do / does  →  did     |     have / has  →  had",
                    "will  →  would     |     can  →  could",
                    "want / like / know / go  →  wanted / liked / knew / went"
                ),
                examples = listOf(
                    LessonExample(
                        english = "'I've lost my phone.' → Anna said (that) she had lost her phone.",
                        indonesian = "Anna berkata bahwa dia telah kehilangan ponselnya."
                    ),
                    LessonExample(
                        english = "'I can't come to the party on Friday.' → She said (that) she couldn't come to the party on Friday.",
                        indonesian = "Dia berkata bahwa dia tidak bisa datang ke pesta hari Jumat."
                    ),
                    LessonExample(
                        english = "'I'll phone you when I get back.' → She said she would phone me when she got back.",
                        indonesian = "Dia berkata dia akan menelepon saya ketika dia kembali."
                    ),
                    LessonExample(
                        english = "'I haven't seen her for a while.' → Ben told me (that) he hadn't seen her for a while.",
                        indonesian = "Ben memberi tahu saya bahwa dia sudah lama tidak melihatnya."
                    ),
                    LessonExample(
                        english = "'You can borrow mine.' → Kate said (that) I could borrow hers.",
                        indonesian = "Kate berkata bahwa saya boleh meminjam miliknya."
                    )
                ),
                noteId = "Perhatikan juga perubahan kata kerja utama di klausa waktu: 'when I get back' menjadi 'when she got back', dan kata ganti kepemilikan 'mine' menjadi 'hers'."
            ),
            LessonSection(
                code = "C",
                heading = "Bentuk Past Simple di Ucapan Langsung",
                explanationId = "Jika kalimat langsung sudah menggunakan past simple (did / woke up / sold), dalam reported speech kata kerjanya boleh TETAP berbentuk past simple, atau boleh juga diubah menjadi past perfect (had + V3). Keduanya benar.",
                formulas = listOf(
                    "Past simple  →  TETAP past simple  ATAU  berubah ke past perfect (had + V3)",
                    "Direct: 'I didn't go'  →  Reported: he didn't go  /  he hadn't gone"
                ),
                examples = listOf(
                    LessonExample(
                        english = "'I woke up feeling ill, so I didn't go to work.' → Paul said he woke up (or had woken up) feeling ill, so he didn't go (or hadn't gone) to work.",
                        indonesian = "Paul berkata dia bangun dalam keadaan sakit, jadi dia tidak pergi bekerja."
                    ),
                    LessonExample(
                        english = "'I sold it a few months ago.' → James told me (that) he sold it (or he'd sold it) a few months ago.",
                        indonesian = "James memberi tahu saya bahwa dia telah menjualnya beberapa bulan yang lalu."
                    ),
                    LessonExample(
                        english = "'I don't know.' → Sarah said (that) she didn't know.",
                        indonesian = "Sarah berkata bahwa dia tidak tahu."
                    )
                ),
                noteId = "Mempertahankan past simple biasanya lebih sering digunakan dalam percakapan sehari-hari selama urutan waktunya tetap jelas."
            ),
            LessonSection(
                code = "D",
                heading = "Ringkasan Contoh Perubahan dari Latihan (hlm. 95 & 345–346)",
                explanationId = "Berikut beberapa contoh kalimat kunci dari latihan Unit 47 untuk membiasakan perubahan pronoun, tense, dan modal verb secara cepat.",
                formulas = listOf(
                    "Tom: 'It's too far.'  →  Tom said (that) it was too far.",
                    "Anna: 'I don't want to go.'  →  Anna told me (that) she didn't want to go.",
                    "Dan: 'I'll let you know next week.'  →  Dan said (that) he would let me know next week."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Tom said (that) it was too far.",
                        indonesian = "Tom berkata bahwa tempat itu terlalu jauh."
                    ),
                    LessonExample(
                        english = "Anna told me (that) she didn't want to go.",
                        indonesian = "Anna memberi tahu saya bahwa dia tidak ingin pergi."
                    ),
                    LessonExample(
                        english = "Dan said (that) he would let me know next week.",
                        indonesian = "Dan berkata bahwa dia akan memberi tahu saya minggu depan."
                    ),
                    LessonExample(
                        english = "Ben told me (that) he hadn't seen her for a while.",
                        indonesian = "Ben memberi tahu saya bahwa dia sudah agak lama tidak melihatnya."
                    )
                ),
                noteId = "Selalu sesuaikan kata ganti (I/me/my/you/mine) agar cocok dengan siapa yang berbicara dan siapa yang diceritakan."
            )
        ),
        keyTakeaways = listOf(
            "Kata 'that' setelah 'said' atau 'told me' bersifat opsional dan boleh dihilangkan.",
            "Dalam reported speech, bentuk present mundur ke past: am/is → was, are → were, do/does → did, have/has → had, will → would, can → could.",
            "Past simple di kalimat langsung boleh tetap past simple atau berubah ke past perfect (had + V3).",
            "Jangan lupa menyesuaikan kata ganti (I → he/she, my → his/her, you → me, mine → hers/his)."
        )
    )

    val unit48 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 48,
        title = "Reported speech 2",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 96–97 & kunci hlm. 346",
        summaryId = "Melanjutkan materi reported speech: kapan tense tidak wajib berubah ke past dan kapan wajib berubah, perbedaan penting antara 'say' dan 'tell', serta cara melaporkan kalimat perintah dan permintaan memakai 'tell/ask somebody (not) to ...' dan 'said (not) to ...'.",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Kapan Tense Tidak Perlu Berubah",
                explanationId = "Jika situasi yang dilaporkan masih sama atau masih benar saat kita mengucapkannya sekarang, kita tidak wajib mengubah kata kerja ke bentuk past. Kita boleh memakai bentuk present maupun past.",
                formulas = listOf(
                    "Situasi masih sama  →  Paul said that his new job is boring.  (ATAU  was boring.)",
                    "Fakta yang masih berlaku  →  I didn't know you have / had a sister."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Direct: 'My new job is boring.' → Reported: Paul said that his new job is boring. (or was boring)",
                        indonesian = "Paul berkata bahwa pekerjaan barunya membosankan. (masih sama sekarang)"
                    ),
                    LessonExample(
                        english = "Direct: 'I want to go to New York next year.' → Reported: Helen told me that she wants (or wanted) to go to New York next year.",
                        indonesian = "Helen memberi tahu saya bahwa dia ingin pergi ke New York tahun depan."
                    ),
                    LessonExample(
                        english = "I told him that I am (or was) studying English.",
                        indonesian = "Saya memberi tahu dia bahwa saya sedang belajar bahasa Inggris."
                    )
                ),
                noteId = "Menggunakan bentuk past (was boring / wanted) selalu aman dan benar, bahkan ketika situasinya belum berubah."
            ),
            LessonSection(
                code = "B",
                heading = "Kapan Tense Wajib Berubah ke Past",
                explanationId = "Kita WAJIB menggunakan bentuk past (bukan present) ketika situasi yang diceritakan sudah berubah, sudah selesai, atau bertentangan dengan kenyataan yang kita lihat sekarang (termasuk saat membantah ucapan seseorang sebelumnya).",
                formulas = listOf(
                    "Bertentangan dengan kenyataan sekarang  →  WAJIB past (were / didn't like / couldn't)",
                    "Membantah ucapan lama  →  But you said you + past simple ..."
                ),
                examples = listOf(
                    LessonExample(
                        english = "Joe, this is a surprise. Rachel said you were in hospital. (NOT you are)",
                        indonesian = "Joe, ini kejutan. Rachel berkata kamu sedang dirawat di rumah sakit. (nyatanya Joe ada di depan kita)"
                    ),
                    LessonExample(
                        english = "But you said you didn't like fish.",
                        indonesian = "Tapi kamu tadi bilang kamu tidak suka ikan. (nyatanya sekarang dia memakan ikan)"
                    ),
                    LessonExample(
                        english = "But you said you couldn't drive.",
                        indonesian = "Tapi kamu tadi bilang kamu tidak bisa menyetir. (nyatanya dia sedang menyetir)"
                    )
                ),
                noteId = "Gunakan 'you said you + past' ketika seseorang melakukan hal yang berlawanan dengan apa yang pernah ia katakan."
            ),
            LessonSection(
                code = "C",
                heading = "Perbedaan say dan tell",
                explanationId = "Aturan emas: jika kamu menyebutkan lawan bicara (me, you, him, her, us, Dan, dll.) tepat setelah kata kerja, gunakan 'tell'. Jika tidak menyebutkan lawan bicara, gunakan 'say'. Untuk tetap menyebut lawan bicara bersama 'say', gunakan 'say something TO somebody'.",
                formulas = listOf(
                    "Menyebut orang  →  tell + somebody + (that) ...     (✗ said me)",
                    "Tidak menyebut orang  →  say + (that) ...     (✗ told that)",
                    "Dengan 'to'  →  say + something + to + somebody     (said goodbye to me)",
                    "Dengan 'about'  →  tell + somebody + about + something"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Rachel told me that you were in hospital. (NOT Rachel said me)",
                        indonesian = "Rachel memberi tahu saya bahwa kamu dirawat di rumah sakit."
                    ),
                    LessonExample(
                        english = "Rachel said that you were in hospital. (NOT Rachel told that)",
                        indonesian = "Rachel berkata bahwa kamu dirawat di rumah sakit."
                    ),
                    LessonExample(
                        english = "Anna said goodbye to me and left.",
                        indonesian = "Anna mengucapkan selamat tinggal kepada saya lalu pergi."
                    ),
                    LessonExample(
                        english = "Tell us about your holiday.",
                        indonesian = "Ceritakan kepada kami tentang liburanmu."
                    ),
                    LessonExample(
                        english = "Say something!",
                        indonesian = "Katakan sesuatu!"
                    ),
                    LessonExample(
                        english = "Dan told me that he was bored.",
                        indonesian = "Dan memberi tahu saya bahwa dia bosan."
                    ),
                    LessonExample(
                        english = "Don't tell anybody what I said.",
                        indonesian = "Jangan beri tahu siapa pun apa yang saya katakan."
                    )
                ),
                noteId = "Ingat pengecualian ringan: 'say goodbye to me', 'say hello to her', 'say sorry to them'. Tidak pernah 'said me'!"
            ),
            LessonSection(
                code = "D",
                heading = "Kalimat Perintah & Permintaan Tidak Langsung",
                explanationId = "Untuk melaporkan perintah (orders) atau permintaan (requests), gunakan pola 'tell somebody (not) to do something' dan 'ask somebody (not) to do something'. Kita juga boleh memakai 'said (not) to do something' tanpa menyebut objek orang.",
                formulas = listOf(
                    "Perintah positif  →  tell + somebody + to + V1",
                    "Perintah negatif  →  tell + somebody + not to + V1",
                    "Permintaan sopan  →  ask + somebody + (not) to + V1",
                    "Tanpa objek orang  →  somebody + said + (not) to + V1     (✗ said me to ...)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "'Drink plenty of water,' the doctor said to me. → The doctor told me to drink plenty of water.",
                        indonesian = "Dokter menyuruh saya minum banyak air."
                    ),
                    LessonExample(
                        english = "'Don't work too hard,' I said to Joe. → I told Joe not to work too hard.",
                        indonesian = "Saya menyuruh Joe agar tidak bekerja terlalu keras."
                    ),
                    LessonExample(
                        english = "'Can you help me, please?' → Jackie asked me to help her.",
                        indonesian = "Jackie meminta saya untuk membantunya."
                    ),
                    LessonExample(
                        english = "Paul said not to worry about him.",
                        indonesian = "Paul berkata agar tidak mengkhawatirkannya. (bukan: Paul said me not to worry)"
                    ),
                    LessonExample(
                        english = "I asked her to slow down.",
                        indonesian = "Saya memintanya untuk memperlambat (kecepatan)."
                    ),
                    LessonExample(
                        english = "I told her not to worry.",
                        indonesian = "Saya menyuruhnya agar tidak khawatir."
                    ),
                    LessonExample(
                        english = "I asked Tom to give me a hand.",
                        indonesian = "Saya meminta Tom untuk membantu saya."
                    )
                ),
                noteId = "Kata 'not' selalu diletakkan SEBELUM 'to': 'not to worry', 'not to work too hard' (BUKAN 'to not worry')."
            )
        ),
        keyTakeaways = listOf(
            "Jika situasinya masih sama, tense boleh tetap present atau berubah ke past; jika sudah berbeda/bertentangan dengan kenyataan sekarang, WAJIB pakai past.",
            "Gunakan 'tell + orang' (told me) dan 'say + kalimat' (said that) atau 'say something to somebody' (said goodbye to me).",
            "Kalimat perintah dan permintaan memakai 'tell/ask somebody (not) to + V1'.",
            "Gunakan 'somebody said (not) to + V1' tanpa objek orang (jangan pernah katakan 'said me')."
        )
    )

    val unit49 = LessonContent(
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = 49,
        title = "Questions 1",
        pageReference = "English Grammar in Use – 5th Edition • hlm. 98–99 & kunci hlm. 346",
        summaryId = "Memahami aturan utama membuat pertanyaan dalam bahasa Inggris: urutan kata 'verb + subject', penggunaan 'do/does/did' vs pengecualian ketika 'who/what/which/how many' menjadi subjek, posisi preposisi di akhir kalimat tanya, serta pertanyaan negatif (negative questions).",
        sections = listOf(
            LessonSection(
                code = "A",
                heading = "Urutan Kata dalam Pertanyaan (Auxiliary Verb + Subject)",
                explanationId = "Dalam kalimat tanya, subjek selalu diletakkan SETELAH kata kerja bantu (auxiliary verb) pertama. Jika kalimat hanya memiliki satu kata kerja biasa (bukan 'be' atau modal), gunakan 'do/does' untuk present simple dan 'did' untuk past simple.",
                formulas = listOf(
                    "Dengan auxiliary/be  →  (Wh-) + auxiliary pertama + Subject + sisa verb ... ?",
                    "Present simple  →  (Wh-) + do / does + Subject + V1 ... ?",
                    "Past simple  →  (Wh-) + did + Subject + V1 ... ?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Will Tom be here tomorrow? (NOT Will be Tom here)",
                        indonesian = "Apakah Tom akan berada di sini besok?"
                    ),
                    LessonExample(
                        english = "Is Katherine working today? (NOT Is working Katherine)",
                        indonesian = "Apakah Katherine sedang bekerja hari ini?"
                    ),
                    LessonExample(
                        english = "What time does the film start?",
                        indonesian = "Jam berapa filmnya dimulai?"
                    ),
                    LessonExample(
                        english = "Why did the train stop?",
                        indonesian = "Mengapa kereta itu berhenti?"
                    ),
                    LessonExample(
                        english = "Were you born there?",
                        indonesian = "Apakah kamu lahir di sana?"
                    ),
                    LessonExample(
                        english = "How long have you been married?",
                        indonesian = "Sudah berapa lama kamu menikah?"
                    ),
                    LessonExample(
                        english = "What does your wife do?",
                        indonesian = "Apa pekerjaan istrimu?"
                    )
                ),
                noteId = "Setelah 'do/does/did', kata kerja utama selalu kembali ke bentuk dasar (V1): 'did the train stop' (BUKAN 'did the train stopped')."
            ),
            LessonSection(
                code = "B",
                heading = "Pengecualian: Subject Questions (who / what / which / how many)",
                explanationId = "JANGAN gunakan 'do/does/did' apabila kata tanya 'who', 'what', 'which', atau 'how many' berperan sebagai SUBJEK kalimat. Gunakan urutan normal seperti kalimat berita (kata tanya subjek + kata kerja).",
                formulas = listOf(
                    "Subjek  →  Who / What / Which / How many + Verb ... ?   (TANPA do/does/did)",
                    "Objek  →  Who / What + do / does / did + Subject + V1 ... ?"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Who phoned Emma? (who = subjek: seseorang menelepon Emma)",
                        indonesian = "Siapa yang menelepon Emma?"
                    ),
                    LessonExample(
                        english = "Who did Emma phone? (who = objek: Emma menelepon seseorang)",
                        indonesian = "Siapa yang ditelepon oleh Emma?"
                    ),
                    LessonExample(
                        english = "Who wants something to eat? (NOT Who does want)",
                        indonesian = "Siapa yang mau sesuatu untuk dimakan?"
                    ),
                    LessonExample(
                        english = "What happened to you last night?",
                        indonesian = "Apa yang terjadi padamu tadi malam?"
                    ),
                    LessonExample(
                        english = "How many people came to the party?",
                        indonesian = "Berapa banyak orang yang datang ke pesta?"
                    ),
                    LessonExample(
                        english = "Who paid the bill?",
                        indonesian = "Siapa yang membayar tagihannya?"
                    )
                ),
                noteId = "Uji cepat: jika jawabannya mengisi posisi SEBELUM kata kerja ('Tom paid the bill'), maka itu subject question tanpa 'do/does/did'."
            ),
            LessonSection(
                code = "C",
                heading = "Posisi Preposisi di Akhir Pertanyaan",
                explanationId = "Dalam bahasa Inggris sehari-hari (natural spoken & written English), preposisi seperti 'from', 'like', 'to', 'for', 'about', 'with' biasanya diletakkan di AKHIR pertanyaan.",
                formulas = listOf(
                    "Umum  →  Wh-word + auxiliary + Subject + Verb + preposisi?",
                    "Formal  →  Preposisi + whom / which + ... ?   (To whom do you wish to speak?)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Where are you from?",
                        indonesian = "Dari mana asalmu?"
                    ),
                    LessonExample(
                        english = "What was the weather like?",
                        indonesian = "Seperti apa cuacanya tadi?"
                    ),
                    LessonExample(
                        english = "Who do you want to speak to? (Formal: To whom do you wish to speak?)",
                        indonesian = "Dengan siapa kamu ingin berbicara?"
                    ),
                    LessonExample(
                        english = "Which job has Tina applied for?",
                        indonesian = "Pekerjaan mana yang sudah dilamar Tina?"
                    ),
                    LessonExample(
                        english = "What are you worried about?",
                        indonesian = "Apa yang sedang kamu khawatirkan?"
                    ),
                    LessonExample(
                        english = "Who does this book belong to?",
                        indonesian = "Milik siapa buku ini?"
                    )
                ),
                noteId = "Dalam gaya sangat formal, preposisi boleh ditaruh di depan 'whom' ('To whom ...'), tetapi dalam percakapan normal selalu letakkan di akhir kalimat."
            ),
            LessonSection(
                code = "D",
                heading = "Pertanyaan Negatif (Negative Questions)",
                explanationId = "Gunakan pertanyaan negatif ('isn't it?', 'didn't you?', 'haven't we?', 'why don't...?') untuk mengungkapkan rasa terkejut, mengharap persetujuan pendengar, atau membuat saran. Perhatikan makna jawaban 'Yes' dan 'No'!",
                formulas = listOf(
                    "Terkejut / konfirmasi  →  Didn't you ... ?  /  Haven't we ... ?  /  Isn't she ... ?",
                    "Saran  →  Why don't we + V1 ... ?",
                    "Alasan negatif  →  Why + negative auxiliary + Subject ... ?  (BUKAN Why don't you be ...)"
                ),
                examples = listOf(
                    LessonExample(
                        english = "Didn't you hear the doorbell?",
                        indonesian = "Tidakkah kamu mendengar bel pintu tadi?"
                    ),
                    LessonExample(
                        english = "Haven't we met before?",
                        indonesian = "Bukankah kita pernah bertemu sebelumnya?"
                    ),
                    LessonExample(
                        english = "Why don't we eat out tonight?",
                        indonesian = "Kenapa kita tidak makan di luar malam ini?"
                    ),
                    LessonExample(
                        english = "Why wasn't Emma at work yesterday?",
                        indonesian = "Mengapa Emma tidak masuk kerja kemarin?"
                    ),
                    LessonExample(
                        english = "'Don't you want to go?' 'Yes.' (= I want to go) / 'No.' (= I don't want to go)",
                        indonesian = "'Apakah kamu tidak mau pergi?' 'Ya (= mau pergi).' / 'Tidak (= tidak mau pergi).'"
                    ),
                    LessonExample(
                        english = "Why isn't Sue working today? / Isn't she coming out with us? / Don't you like him?",
                        indonesian = "Kenapa Sue tidak bekerja hari ini? / Bukankah dia ikut keluar bersama kita? / Apakah kamu tidak menyukainya?"
                    )
                ),
                noteId = "Hati-hati dengan jawaban 'Yes/No' di bahasa Inggris! 'Yes' selalu berarti pernyataan positif ('I want to go'), dan 'No' selalu berarti pernyataan negatif ('I don't want to go')."
            )
        ),
        keyTakeaways = listOf(
            "Subjek selalu berada tepat setelah kata kerja bantu pertama: 'Is Katherine working today?', 'Will Tom be here?'.",
            "Gunakan do/does/did untuk pertanyaan present/past simple, KECUALI ketika who/what/which/how many adalah subjek kalimat.",
            "Preposisi biasanya ditaruh di akhir pertanyaan: 'Where are you from?', 'Who does this book belong to?'.",
            "Pada pertanyaan negatif ('Don't you want to go?'), jawaban 'Yes' = mau (positif) dan 'No' = tidak mau (negatif)."
        )
    )
}
