package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Soal terjemahan Indonesia ↔ Inggris untuk Unit 7–12
 * English Grammar in Use (Fifth Edition).
 * Setiap unit memiliki 4 soal ID → EN dan 4 soal EN → ID.
 */
internal object Egi5TranslationQuestions7To12 {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    private fun q(
        id: String,
        unit: Int,
        type: QuestionType,
        prompt: String,
        hint: String,
        answer: String,
        alts: List<String> = emptyList(),
        explanation: String,
        page: String,
        tags: List<String> = emptyList()
    ) = QuizQuestion(
        id = id,
        bookId = SampleDataProvider.BOOK_EGI5,
        unitNumber = unit,
        type = type,
        prompt = prompt,
        hint = hint,
        correctAnswer = answer,
        acceptedAlternatives = alts,
        explanationId = explanation,
        bookReference = BOOK_REF,
        pageNumber = page,
        vocabTags = tags
    )

    val unit7: List<QuizQuestion> = listOf(
        // ID -> EN (Present perfect 1)
        q(
            id = "egi5_u7_tr1", unit = 7, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya sudah kehilangan kunci saya.",
            hint = "Present perfect: I have lost my key (hasilnya masih terasa sekarang).",
            answer = "I have lost my key.",
            alts = listOf("I've lost my key", "I have lost my keys", "I've lost my keys"),
            explanation = "Gunakan Present perfect ('have lost') karena akibatnya masih dirasakan sekarang (kuncinya belum ketemu).",
            page = "hlm. 14", tags = listOf("lost", "key")
        ),
        q(
            id = "egi5_u7_tr2", unit = 7, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia (laki-laki) baru saja pergi keluar.",
            hint = "Gunakan 'just' di antara 'has' dan V3 ('gone').",
            answer = "He has just gone out.",
            alts = listOf("He's just gone out", "He has just left", "He's just left"),
            explanation = "'Just' berarti 'baru saja' dan diletakkan di antara auxiliary 'has/have' dan Verb-3.",
            page = "hlm. 14", tags = listOf("just", "gone out")
        ),
        q(
            id = "egi5_u7_tr3", unit = 7, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya sudah makan siang.",
            hint = "Present perfect dengan 'already' → I've already had lunch.",
            answer = "I have already had lunch.",
            alts = listOf("I've already had lunch", "I have already eaten lunch", "I've already eaten lunch", "I have had lunch", "I've had lunch"),
            explanation = "Untuk aksi yang sudah selesai lebih awal dari perkiraan atau berdampak ke sekarang, gunakan 'have/has + already + V3'.",
            page = "hlm. 14", tags = listOf("already", "lunch")
        ),
        q(
            id = "egi5_u7_tr4", unit = 7, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Apakah hujan sudah berhenti?",
            hint = "Kalimat tanya dengan 'yet' di akhir kalimat.",
            answer = "Has it stopped raining yet?",
            alts = listOf("Has it stopped raining", "Has the rain stopped yet"),
            explanation = "Pada pertanyaan Present perfect, gunakan 'Has it + V3 ... yet?' untuk menanyakan apakah sesuatu sudah terjadi.",
            page = "hlm. 14", tags = listOf("stopped", "raining", "yet")
        ),
        // EN -> ID
        q(
            id = "egi5_u7_tr5", unit = 7, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Tom has forgotten his passport.",
            hint = "'forgotten' = lupa (V3 dari forget).",
            answer = "Tom lupa membawa paspornya.",
            alts = listOf("Tom telah melupakan paspornya", "Tom sudah lupa paspornya", "Tom kelupaan paspornya"),
            explanation = "'Has forgotten' menunjukkan peristiwa lupa yang akibatnya masih terjadi sekarang.",
            page = "hlm. 14", tags = listOf("forgotten", "passport")
        ),
        q(
            id = "egi5_u7_tr6", unit = 7, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I haven't finished my homework yet.",
            hint = "'yet' pada kalimat negatif berarti 'belum'.",
            answer = "Saya belum menyelesaikan pekerjaan rumah saya.",
            alts = listOf("Saya belum selesai mengerjakan PR", "Aku belum menyelesaikan PR saya", "Saya belum menyelesaikan PR saya"),
            explanation = "Polanya 'haven't + V3 ... yet' selalu berarti 'belum selesai / belum terjadi sampai sekarang'.",
            page = "hlm. 14", tags = listOf("finished", "homework", "yet")
        ),
        q(
            id = "egi5_u7_tr7", unit = 7, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "She has gone to Italy.",
            hint = "Bedakan 'has gone to' (sedang berada di sana) vs 'has been to'.",
            answer = "Dia telah pergi ke Italia.",
            alts = listOf("Dia sudah pergi ke Italia", "Dia sedang pergi ke Italia", "Ia telah berangkat ke Italia"),
            explanation = "'Has gone to Italy' artinya dia pergi dan sekarang masih berada di sana atau dalam perjalanan ke sana.",
            page = "hlm. 14", tags = listOf("gone to", "Italy")
        ),
        q(
            id = "egi5_u7_tr8", unit = 7, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I've just had some good news.",
            hint = "'just' = baru saja, 'news' = berita/kabar.",
            answer = "Saya baru saja mendapat kabar baik.",
            alts = listOf("Aku baru saja mendengar kabar baik", "Saya baru saja menerima berita bagus", "Saya baru saja mendapatkan berita baik"),
            explanation = "'I've just had ...' menekankan kejadian yang baru saja berlangsung beberapa saat lalu.",
            page = "hlm. 14", tags = listOf("just", "good news")
        )
    )

    val unit8: List<QuizQuestion> = listOf(
        // ID -> EN (Present perfect 2)
        q(
            id = "egi5_u8_tr1", unit = 8, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Apakah kamu pernah pergi ke Jepang?",
            hint = "Pengalaman hidup: Have you ever been to Japan?",
            answer = "Have you ever been to Japan?",
            alts = listOf("Have you ever gone to Japan"),
            explanation = "Untuk menanyakan pengalaman pernah mengunjungi suatu tempat, gunakan 'Have you ever been to ...?'.",
            page = "hlm. 16", tags = listOf("ever", "been to", "Japan")
        ),
        q(
            id = "egi5_u8_tr2", unit = 8, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya belum pernah mencoba makanan itu.",
            hint = "Gunakan 'never' dengan Present perfect: I have never tried ...",
            answer = "I have never tried that food.",
            alts = listOf("I've never tried that food", "I have never tried that meal", "I haven't ever tried that food"),
            explanation = "Dengan 'never', kata kerja tidak memakai 'not' lagi: 'I have never tried ...'.",
            page = "hlm. 16", tags = listOf("never", "tried", "food")
        ),
        q(
            id = "egi5_u8_tr3", unit = 8, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya minum tiga cangkir kopi hari ini.",
            hint = "Periode 'today' belum selesai → I've drunk / I've had three cups of coffee today.",
            answer = "I've had three cups of coffee today.",
            alts = listOf("I have had three cups of coffee today", "I have drunk three cups of coffee today", "I've drunk three cups of coffee today"),
            explanation = "Periode waktu 'today' masih berlangsung, sehingga kita memakai Present perfect ('I've had' atau 'I've drunk').",
            page = "hlm. 16", tags = listOf("cups", "coffee", "today")
        ),
        q(
            id = "egi5_u8_tr4", unit = 8, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Ini pertama kalinya saya mengemudikan mobil.",
            hint = "Gunakan 'It's the first time I have driven a car.'",
            answer = "It's the first time I have driven a car.",
            alts = listOf("It is the first time I have driven a car", "It's the first time I've driven a car", "This is the first time I have driven a car", "This is the first time I've driven a car"),
            explanation = "Setelah frasa 'It's the first time ...', selalu gunakan Present perfect ('have driven').",
            page = "hlm. 16", tags = listOf("first time", "driven")
        ),
        // EN -> ID
        q(
            id = "egi5_u8_tr5", unit = 8, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I haven't seen Tom this week.",
            hint = "'this week' = minggu ini (belum selesai).",
            answer = "Saya belum melihat Tom minggu ini.",
            alts = listOf("Aku belum bertemu Tom minggu ini", "Saya belum bertemu Tom pekan ini"),
            explanation = "Gunakan Present perfect dengan periode waktu yang belum berakhir seperti 'this week'.",
            page = "hlm. 16", tags = listOf("seen", "this week")
        ),
        q(
            id = "egi5_u8_tr6", unit = 8, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Have you ever played tennis?",
            hint = "'ever' = pernah.",
            answer = "Apakah kamu pernah bermain tenis?",
            alts = listOf("Apakah Anda pernah bermain tenis", "Pernahkah kamu bermain tenis"),
            explanation = "Struktur 'Have you ever + V3?' menanyakan pengalaman hidup hingga sekarang.",
            page = "hlm. 16", tags = listOf("ever", "played", "tennis")
        ),
        q(
            id = "egi5_u8_tr7", unit = 8, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I have never been to Australia.",
            hint = "'never been to' = belum pernah ke.",
            answer = "Saya belum pernah ke Australia.",
            alts = listOf("Saya tidak pernah pergi ke Australia", "Aku belum pernah pergi ke Australia", "Saya belum pernah mengunjungi Australia"),
            explanation = "'Never been to' menyatakan belum pernah mengunjungi suatu tempat seumur hidup.",
            page = "hlm. 16", tags = listOf("never", "been to", "Australia")
        ),
        q(
            id = "egi5_u8_tr8", unit = 8, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "It's the second time she has lost her phone.",
            hint = "'the second time' = kedua kalinya.",
            answer = "Ini kedua kalinya dia kehilangan ponselnya.",
            alts = listOf("Ini kali kedua dia kehilangan teleponnya", "Ini adalah kedua kalinya ia kehilangan ponselnya", "Ini kedua kalinya dia kehilangan HP-nya"),
            explanation = "Setelah 'It's the second time ...', gunakan Present perfect ('has lost').",
            page = "hlm. 16", tags = listOf("second time", "lost", "phone")
        )
    )

    val unit9: List<QuizQuestion> = listOf(
        // ID -> EN (Present perfect continuous)
        q(
            id = "egi5_u9_tr1", unit = 9, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Hujan sudah turun sejak jam dua.",
            hint = "Present perfect continuous: It has been raining since 2 o'clock.",
            answer = "It has been raining since two o'clock.",
            alts = listOf("It's been raining since two o'clock", "It has been raining since 2 o'clock", "It's been raining since 2 o'clock", "It has been raining since 2", "It's been raining since 2"),
            explanation = "Gunakan Present perfect continuous ('has been raining') untuk aksi yang dimulai di masa lalu dan masih berlangsung sekarang.",
            page = "hlm. 18", tags = listOf("been raining", "since")
        ),
        q(
            id = "egi5_u9_tr2", unit = 9, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya sudah belajar selama dua jam.",
            hint = "Gunakan 'have been studying' + 'for two hours'.",
            answer = "I have been studying for two hours.",
            alts = listOf("I've been studying for two hours", "I have been studying for 2 hours", "I've been studying for 2 hours", "I have been learning for two hours"),
            explanation = "Durasi yang masih terus berjalan memakai 'have/has been + V-ing' bersama 'for + durasi'.",
            page = "hlm. 18", tags = listOf("been studying", "for")
        ),
        q(
            id = "egi5_u9_tr3", unit = 9, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kamu terlihat lelah. Apakah kamu sedang berlari?",
            hint = "Tindakan baru saja berhenti dan hasilnya tampak: Have you been running?",
            answer = "You look tired. Have you been running?",
            alts = listOf("You look tired. Have you been running", "You seem tired. Have you been running"),
            explanation = "Present perfect continuous ('Have you been running?') juga menjelaskan aktivitas yang baru berhenti dan bekasnya terlihat sekarang.",
            page = "hlm. 18", tags = listOf("tired", "running")
        ),
        q(
            id = "egi5_u9_tr4", unit = 9, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia (perempuan) sudah menunggu bus selama 20 menit.",
            hint = "Subjek 'She' → has been waiting for the bus.",
            answer = "She has been waiting for the bus for 20 minutes.",
            alts = listOf("She's been waiting for the bus for 20 minutes", "She has been waiting for the bus for twenty minutes", "She's been waiting for the bus for twenty minutes"),
            explanation = "Rumus untuk subjek tunggal 'She' adalah 'has been + V-ing'.",
            page = "hlm. 18", tags = listOf("waiting", "bus", "minutes")
        ),
        // EN -> ID
        q(
            id = "egi5_u9_tr5", unit = 9, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "You're out of breath. Have you been running?",
            hint = "'out of breath' = terengah-engah / kehabisan napas.",
            answer = "Kamu terengah-engah. Apakah kamu habis berlari?",
            alts = listOf("Kamu kehabisan napas. Apakah kamu sudah berlari", "Napasmumu terengah-engah. Apa kamu habis berlari", "Kamu kehabisan napas. Apakah kamu baru saja berlari"),
            explanation = "'Have you been running?' dipakai karena efek fisiknya (terengah-engah) terlihat sekarang.",
            page = "hlm. 18", tags = listOf("out of breath", "running")
        ),
        q(
            id = "egi5_u9_tr6", unit = 9, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "How long have you been learning English?",
            hint = "'How long' = sudah berapa lama.",
            answer = "Sudah berapa lama kamu belajar bahasa Inggris?",
            alts = listOf("Berapa lama kamu sudah belajar bahasa Inggris", "Sudah berapa lama Anda belajar bahasa Inggris"),
            explanation = "'How long have you been + V-ing?' menanyakan durasi aktivitas yang masih terus berjalan.",
            page = "hlm. 18", tags = listOf("how long", "learning English")
        ),
        q(
            id = "egi5_u9_tr7", unit = 9, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "They've been watching TV all afternoon.",
            hint = "'all afternoon' = sepanjang sore.",
            answer = "Mereka sudah menonton TV sepanjang sore.",
            alts = listOf("Mereka telah menonton TV sepanjang sore", "Mereka menonton TV terus sepanjang sore"),
            explanation = "'All afternoon' menekankan proses yang berlangsung lama hingga sekarang.",
            page = "hlm. 18", tags = listOf("watching TV", "all afternoon")
        ),
        q(
            id = "egi5_u9_tr8", unit = 9, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "He has been working very hard recently.",
            hint = "'recently' = akhir-akhir ini / belakangan ini.",
            answer = "Dia telah bekerja sangat keras akhir-akhir ini.",
            alts = listOf("Dia sudah bekerja sangat keras belakangan ini", "Ia bekerja sangat keras akhir-akhir ini"),
            explanation = "Kata 'recently' sering dipasangkan dengan Present perfect continuous untuk aktivitas berulang akhir-akhir ini.",
            page = "hlm. 18", tags = listOf("working hard", "recently")
        )
    )

    val unit10: List<QuizQuestion> = listOf(
        // ID -> EN (Present perfect continuous vs simple)
        q(
            id = "egi5_u10_tr1", unit = 10, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya sudah mengecat kamar tidur sejak pagi.",
            hint = "Menekankan aktivitas yang masih berlangsung → have been painting.",
            answer = "I have been painting the bedroom since morning.",
            alts = listOf("I've been painting the bedroom since morning", "I have been painting the bedroom since this morning", "I've been painting the bedroom since this morning"),
            explanation = "Jika fokusnya pada aktivitas yang masih berlanjut (belum tentu selesai), gunakan Present perfect continuous ('have been painting').",
            page = "hlm. 20", tags = listOf("painting", "bedroom")
        ),
        q(
            id = "egi5_u10_tr2", unit = 10, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia (perempuan) sudah menulis sepuluh email hari ini.",
            hint = "Menyebut jumlah/hasil (how many) → Present perfect simple (has written).",
            answer = "She has written ten emails today.",
            alts = listOf("She's written ten emails today", "She has written 10 emails today", "She's written 10 emails today"),
            explanation = "Saat menyebutkan jumlah atau kuantitas yang telah selesai ('ten emails'), selalu gunakan Present perfect simple ('has written').",
            page = "hlm. 20", tags = listOf("written", "emails", "today")
        ),
        q(
            id = "egi5_u10_tr3", unit = 10, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Sudah berapa banyak buku yang kamu baca bulan ini?",
            hint = "'How many' → Present perfect simple: How many books have you read ...?",
            answer = "How many books have you read this month?",
            alts = listOf("How many books have you read this month"),
            explanation = "Pertanyaan 'How many' (berapa banyak) menanyakan hasil/jumlah, sehingga memakai Present perfect simple ('have you read').",
            page = "hlm. 20", tags = listOf("how many", "books", "read")
        ),
        q(
            id = "egi5_u10_tr4", unit = 10, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya sudah memperbaiki mobil saya dan sekarang sudah beres.",
            hint = "Selesai tuntas → Present perfect simple: I've repaired / fixed my car.",
            answer = "I have repaired my car and now it's fine.",
            alts = listOf("I've repaired my car and now it's fine", "I have fixed my car and now it is fine", "I've fixed my car and now it's okay", "I've repaired my car and it is fine now"),
            explanation = "Karena pekerjaan selesai tuntas, gunakan Present perfect simple ('have repaired/fixed').",
            page = "hlm. 20", tags = listOf("repaired", "fixed", "car")
        ),
        // EN -> ID
        q(
            id = "egi5_u10_tr5", unit = 10, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "My hands are very dirty. I've been repairing my bike.",
            hint = "Fokus pada aktivitas yang baru saja dilakukan.",
            answer = "Tangan saya sangat kotor. Saya habis memperbaiki sepeda saya.",
            alts = listOf("Tanganku sangat kotor. Aku baru saja memperbaiki sepedaku", "Tangan saya sangat kotor. Saya telah memperbaiki sepeda saya"),
            explanation = "'I've been repairing' menekankan aktivitas yang mengotori tangan, bukan apakah sepeda sudah selesai.",
            page = "hlm. 20", tags = listOf("dirty", "repairing", "bike")
        ),
        q(
            id = "egi5_u10_tr6", unit = 10, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Somebody has eaten all the chocolates. The box is empty.",
            hint = "Hasil akhir sudah tuntas (kotaknya kosong).",
            answer = "Seseorang telah memakan semua cokelatnya. Kotaknya kosong.",
            alts = listOf("Seseorang sudah makan semua cokelat. Kotaknya kosong", "Ada seseorang yang memakan semua cokelatnya. Kotaknya kosong"),
            explanation = "Karena fokus pada hasil selesai (semua habis), gunakan Present perfect simple ('has eaten').",
            page = "hlm. 20", tags = listOf("eaten", "chocolates", "empty")
        ),
        q(
            id = "egi5_u10_tr7", unit = 10, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "How long have you known Jane?",
            hint = "'know' adalah stative verb (tidak pakai been knowing).",
            answer = "Sudah berapa lama kamu mengenal Jane?",
            alts = listOf("Berapa lama kamu sudah kenal Jane", "Sudah berapa lama Anda mengenal Jane"),
            explanation = "Kata kerja keadaan 'know' selalu memakai Present perfect simple ('have known'), bukan continuous.",
            page = "hlm. 20", tags = listOf("how long", "known")
        ),
        q(
            id = "egi5_u10_tr8", unit = 10, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "She has been playing tennis since she was eight.",
            hint = "Masih bermain tenis sejak usia 8 tahun.",
            answer = "Dia sudah bermain tenis sejak dia berumur delapan tahun.",
            alts = listOf("Dia telah bermain tenis sejak usia delapan tahun", "Ia sudah bermain tenis sejak ia berusia 8 tahun"),
            explanation = "'Has been playing' menggambarkan kebiasaan/aktivitas yang berlanjut dari masa kecil sampai sekarang.",
            page = "hlm. 20", tags = listOf("playing tennis", "since")
        )
    )

    val unit11: List<QuizQuestion> = listOf(
        // ID -> EN (how long have you (been) ... ?)
        q(
            id = "egi5_u11_tr1", unit = 11, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Sudah berapa lama mereka menikah?",
            hint = "Keadaan (stative) → How long have they been married?",
            answer = "How long have they been married?",
            alts = listOf("How long have they been married"),
            explanation = "Gunakan Present perfect ('have been married'), bukan Present simple ('are married'), untuk menyatakan durasi hingga sekarang.",
            page = "hlm. 22", tags = listOf("how long", "married")
        ),
        q(
            id = "egi5_u11_tr2", unit = 11, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya sudah tinggal di kota ini selama lima tahun.",
            hint = "Bisa pakai 'have been living' atau 'have lived'.",
            answer = "I have been living in this city for five years.",
            alts = listOf("I've been living in this city for five years", "I have lived in this city for five years", "I've lived in this city for five years", "I have lived in this city for 5 years"),
            explanation = "Dengan kata kerja 'live' dan 'work', baik Present perfect continuous maupun simple sama-sama benar dengan 'for/since'.",
            page = "hlm. 22", tags = listOf("living", "city", "five years")
        ),
        q(
            id = "egi5_u11_tr3", unit = 11, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Sudah berapa lama kamu memiliki mobil itu?",
            hint = "'have' (memiliki) adalah stative → How long have you had ...?",
            answer = "How long have you had that car?",
            alts = listOf("How long have you owned that car", "How long have you had the car"),
            explanation = "Kata kerja kepemilikan 'have' tidak memakai bentuk -ing, jadi gunakan 'How long have you had ...?'.",
            page = "hlm. 22", tags = listOf("how long", "had", "car")
        ),
        q(
            id = "egi5_u11_tr4", unit = 11, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia (laki-laki) sudah sakit sejak hari Senin.",
            hint = "Gunakan 'has been ill/sick since Monday'.",
            answer = "He has been sick since Monday.",
            alts = listOf("He's been sick since Monday", "He has been ill since Monday", "He's been ill since Monday"),
            explanation = "Untuk keadaan yang dimulai di masa lalu dan masih berlanjut, gunakan 'has been + adjective + since ...'.",
            page = "hlm. 22", tags = listOf("sick", "ill", "since Monday")
        ),
        // EN -> ID
        q(
            id = "egi5_u11_tr5", unit = 11, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "How long have you been waiting here?",
            hint = "'waiting' = menunggu.",
            answer = "Sudah berapa lama kamu menunggu di sini?",
            alts = listOf("Berapa lama kamu sudah menunggu di sini", "Sudah berapa lama Anda menunggu di sini"),
            explanation = "Gunakan 'How long have you been + V-ing?' untuk menanyakan durasi menunggu hingga saat ini.",
            page = "hlm. 22", tags = listOf("how long", "waiting")
        ),
        q(
            id = "egi5_u11_tr6", unit = 11, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "They have been married for ten years.",
            hint = "'for ten years' = selama sepuluh tahun.",
            answer = "Mereka sudah menikah selama sepuluh tahun.",
            alts = listOf("Mereka telah menikah selama 10 tahun", "Mereka sudah menikah selama 10 tahun"),
            explanation = "'Have been married' dipakai karena pernikahan masih berlangsung sampai sekarang.",
            page = "hlm. 22", tags = listOf("married", "ten years")
        ),
        q(
            id = "egi5_u11_tr7", unit = 11, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I haven't driven a car for a long time.",
            hint = "'for a long time' = untuk waktu yang lama / sudah lama.",
            answer = "Saya sudah lama tidak menyetir mobil.",
            alts = listOf("Saya belum menyetir mobil dalam waktu lama", "Aku sudah lama tidak mengemudikan mobil", "Saya tidak menyetir mobil untuk waktu yang lama"),
            explanation = "Present perfect negatif dengan 'for a long time' bermakna 'sudah lama tidak ...'.",
            page = "hlm. 22", tags = listOf("driven", "long time")
        ),
        q(
            id = "egi5_u11_tr8", unit = 11, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "How long has she worked at the bank?",
            hint = "'worked at the bank' = bekerja di bank.",
            answer = "Sudah berapa lama dia bekerja di bank itu?",
            alts = listOf("Berapa lama dia sudah bekerja di bank", "Sudah berapa lama dia bekerja di bank"),
            explanation = "Menanyakan lamanya masa kerja yang masih berlangsung memakai 'How long has she worked ...?'.",
            page = "hlm. 22", tags = listOf("how long", "worked", "bank")
        )
    )

    val unit12: List<QuizQuestion> = listOf(
        // ID -> EN (for and since / when ... ? and how long ... ?)
        q(
            id = "egi5_u12_tr1", unit = 12, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kami sudah berada di sini selama dua jam.",
            hint = "Durasi ('dua jam') memakai 'for', bukan 'since'.",
            answer = "We have been here for two hours.",
            alts = listOf("We've been here for two hours", "We have been here for 2 hours", "We've been here for 2 hours"),
            explanation = "Gunakan 'for' untuk periode/durasi waktu (two hours, three days, a week).",
            page = "hlm. 24", tags = listOf("for", "two hours")
        ),
        q(
            id = "egi5_u12_tr2", unit = 12, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya tidak melihatnya sejak tahun lalu.",
            hint = "Titik awal waktu ('tahun lalu') memakai 'since'.",
            answer = "I haven't seen him since last year.",
            alts = listOf("I have not seen him since last year", "I haven't seen her since last year", "I have not seen her since last year"),
            explanation = "Gunakan 'since' untuk titik awal waktu tertentu (last year, Monday, 8 o'clock, 2020).",
            page = "hlm. 24", tags = listOf("since", "last year")
        ),
        q(
            id = "egi5_u12_tr3", unit = 12, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kapan hujan mulai turun?",
            hint = "'When ...?' selalu memakai Past simple → When did it start raining?",
            answer = "When did it start raining?",
            alts = listOf("When did it start to rain"),
            explanation = "Pertanyaan 'When ...?' merujuk pada titik waktu di masa lampau, sehingga wajib memakai Past simple ('When did ...?').",
            page = "hlm. 24", tags = listOf("when", "start raining")
        ),
        q(
            id = "egi5_u12_tr4", unit = 12, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Sudah dua tahun sejak saya terakhir kali bertemu dia (laki-laki).",
            hint = "Pola: It's two years since I last saw him.",
            answer = "It's two years since I last saw him.",
            alts = listOf("It is two years since I last saw him", "It has been two years since I last saw him", "It's been two years since I last saw him", "It's 2 years since I last saw him"),
            explanation = "Struktur 'It's [durasi] since + Past simple' menyatakan sudah berapa lama sejak kejadian terakhir.",
            page = "hlm. 24", tags = listOf("since", "last saw")
        ),
        // EN -> ID
        q(
            id = "egi5_u12_tr5", unit = 12, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "When did they arrive?",
            hint = "'arrive' = tiba / sampai.",
            answer = "Kapan mereka tiba?",
            alts = listOf("Kapan mereka sampai", "Kapan mereka datang"),
            explanation = "Pertanyaan 'When' selalu dipasangkan dengan Past simple ('did ... arrive').",
            page = "hlm. 24", tags = listOf("when", "arrive")
        ),
        q(
            id = "egi5_u12_tr6", unit = 12, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I haven't been to a party for ages.",
            hint = "'for ages' = sudah sangat lama.",
            answer = "Saya sudah sangat lama tidak pergi ke pesta.",
            alts = listOf("Aku sudah lama sekali tidak ke pesta", "Saya belum pernah ke pesta selama bertahun-tahun"),
            explanation = "Ungkapan 'for ages' berarti 'sudah lama sekali' dan selalu memakai 'for'.",
            page = "hlm. 24", tags = listOf("for ages", "party")
        ),
        q(
            id = "egi5_u12_tr7", unit = 12, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "She has lived here since she was a child.",
            hint = "'since she was a child' = sejak dia masih kecil.",
            answer = "Dia sudah tinggal di sini sejak dia masih kecil.",
            alts = listOf("Dia telah tinggal di sini sejak kecil", "Ia sudah tinggal di sini sejak masa kecil"),
            explanation = "Setelah 'since' dapat diikuti klausa Past simple ('she was a child') untuk menandai titik awal.",
            page = "hlm. 24", tags = listOf("since", "child")
        ),
        q(
            id = "egi5_u12_tr8", unit = 12, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "It's been a long time since we last met.",
            hint = "'It's been a long time' = sudah lama sekali.",
            answer = "Sudah lama sekali sejak kita terakhir kali bertemu.",
            alts = listOf("Sudah lama sejak kita terakhir bertemu", "Sudah sangat lama sejak terakhir kali kita bertemu"),
            explanation = "Pola 'It's been a long time since + Past simple' sangat umum digunakan dalam percakapan sehari-hari.",
            page = "hlm. 24", tags = listOf("since", "last met")
        )
    )
}
