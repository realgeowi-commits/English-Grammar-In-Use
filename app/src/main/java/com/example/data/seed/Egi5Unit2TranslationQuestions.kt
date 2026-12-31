package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal terjemahan Indonesia ↔ Inggris Unit 2 — English Grammar in Use (Fifth Edition), hlm. 4–5.
 * Topik: Present simple (I do).
 * Total: 30 soal (15 ID → EN + 15 EN → ID).
 */
internal object Egi5Unit2TranslationQuestions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    private fun q(
        id: String,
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
        unitNumber = 2,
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

    val questions: List<QuizQuestion> = listOf(
        // === ID -> EN (15 soal: tr1–tr4 + tr9–tr19) ===
        q(
            id = "egi5_u2_tr1", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia (perempuan) berbicara bahasa Inggris dengan lancar.",
            hint = "Subjek 'She' → kata kerja ditambah -s.",
            answer = "She speaks English fluently.",
            alts = listOf("She speaks English very fluently"),
            explanation = "Dalam Present simple, subjek orang ketiga tunggal (he/she/it) menambahkan akhiran '-s' pada kata kerja: 'She speaks'.",
            page = "hlm. 4", tags = listOf("speaks", "fluently")
        ),
        q(
            id = "egi5_u2_tr2", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya tidak minum kopi di pagi hari.",
            hint = "Negatif Present simple untuk 'I' menggunakan don't.",
            answer = "I don't drink coffee in the morning.",
            alts = listOf("I do not drink coffee in the morning"),
            explanation = "Kebiasaan negatif dengan subjek 'I' memakai 'do not' atau 'don't' diikuti verb dasar ('drink').",
            page = "hlm. 4", tags = listOf("drink", "coffee", "morning")
        ),
        q(
            id = "egi5_u2_tr3", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Apakah dia (laki-laki) tinggal di Jakarta?",
            hint = "Pertanyaan Present simple untuk 'he' diawali 'Does'.",
            answer = "Does he live in Jakarta?",
            alts = listOf("Does he live in Jakarta"),
            explanation = "Setelah 'Does', kata kerja kembali ke bentuk dasar tanpa '-s': 'Does he live ...?' (bukan 'lives').",
            page = "hlm. 4", tags = listOf("does", "live")
        ),
        q(
            id = "egi5_u2_tr4", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Air mendidih pada suhu 100 derajat Celsius.",
            hint = "Fakta ilmiah → Present simple: Water boils at ...",
            answer = "Water boils at 100 degrees Celsius.",
            alts = listOf("Water boils at 100 degrees centigrade", "Water boils at one hundred degrees Celsius"),
            explanation = "Fakta umum dan hukum alam selalu menggunakan Present simple ('Water boils').",
            page = "hlm. 4", tags = listOf("water", "boils", "degrees")
        ),
        q(
            id = "egi5_u2_tr9", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Bumi mengelilingi matahari.",
            hint = "Fakta ilmiah dengan subjek tunggal 'The earth' + goes round.",
            answer = "The earth goes round the sun.",
            alts = listOf("The earth goes around the sun", "Earth goes round the sun", "Earth goes around the sun"),
            explanation = "Menurut Unit 2 bagian A (hlm. 4), fakta alam yang selalu benar memakai Present simple. Kata kerja 'go' mendapat akhiran '-es' untuk subjek tunggal 'the earth' → 'goes'.",
            page = "hlm. 4", tags = listOf("earth", "goes round", "sun")
        ),
        q(
            id = "egi5_u2_tr10", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kafe itu buka pukul 7.30 pagi.",
            hint = "Jadwal rutin dengan subjek tunggal 'The cafe' + opens.",
            answer = "The cafe opens at 7.30 in the morning.",
            alts = listOf("The cafe opens at 7:30 in the morning", "The cafe opens at 7.30 am", "The cafe opens at 7:30 am", "The cafe opens at 7:30 a.m."),
            explanation = "Jadwal rutin tempat umum memakai Present simple. Subjek tunggal 'The cafe' membutuhkan akhiran '-s' pada 'open' → 'opens'.",
            page = "hlm. 4", tags = listOf("cafe", "opens", "morning")
        ),
        q(
            id = "egi5_u2_tr11", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya bangun pukul 6 setiap pagi.",
            hint = "Kebiasaan harian dengan subjek 'I': I get up at 6 every morning.",
            answer = "I get up at 6 every morning.",
            alts = listOf("I get up at 6 o'clock every morning", "I get up at six every morning", "I wake up at 6 every morning", "I wake up at 6 o'clock every morning"),
            explanation = "Untuk kebiasaan berulang dengan subjek 'I/we/you/they', gunakan kata kerja dasar tanpa '-s/-es' ('get up') dan letakkan keterangan waktu 'every morning' di akhir kalimat.",
            page = "hlm. 4", tags = listOf("get up", "every morning")
        ),
        q(
            id = "egi5_u2_tr12", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia (perempuan) tidak terlalu sering minum teh.",
            hint = "Negatif Present simple untuk 'She' memakai doesn't + V1.",
            answer = "She doesn't drink tea very often.",
            alts = listOf("She does not drink tea very often"),
            explanation = "Rumus negatif Present simple untuk he/she/it: subjek + doesn't/does not + V1 (tanpa '-s'). Jadi gunakan 'She doesn't drink tea very often.'.",
            page = "hlm. 4", tags = listOf("doesn't drink", "tea", "very often")
        ),
        q(
            id = "egi5_u2_tr13", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Di mana orang tuamu tinggal?",
            hint = "Pertanyaan dengan subjek jamak 'your parents' memakai 'do'.",
            answer = "Where do your parents live?",
            alts = listOf("Where do your parents live"),
            explanation = "Rumus pertanyaan Wh- Present simple: Where + do + subjek jamak (your parents) + V1 (live). Jangan memakai 'does' karena 'parents' berbentuk jamak.",
            page = "hlm. 4", tags = listOf("where", "parents", "live")
        ),
        q(
            id = "egi5_u2_tr14", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya berjanji tidak akan terlambat.",
            hint = "Kata kerja performatif: I promise + I won't be late.",
            answer = "I promise I won't be late.",
            alts = listOf("I promise I will not be late", "I promise not to be late"),
            explanation = "Menurut Unit 2 bagian D (hlm. 4–5), kata kerja tindakan bicara (performative verbs) seperti 'promise', 'apologise', 'agree', dan 'suggest' selalu memakai Present simple: 'I promise', bukan 'I am promising'.",
            page = "hlm. 4–5", tags = listOf("promise", "won't be late")
        ),
        q(
            id = "egi5_u2_tr15", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya minta maaf atas kesalahan itu.",
            hint = "Gunakan kata kerja performatif 'apologise' / 'apologize' (Present simple).",
            answer = "I apologise for the mistake.",
            alts = listOf("I apologize for the mistake", "I apologise for that mistake", "I apologize for that mistake"),
            explanation = "Saat meminta maaf secara langsung dengan mengucapkannya, gunakan Present simple: 'I apologise for...' (British) atau 'I apologize for...' (American), bukan 'I'm apologising'.",
            page = "hlm. 4–5", tags = listOf("apologise", "mistake")
        ),
        q(
            id = "egi5_u2_tr16", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Apa arti kata ini?",
            hint = "Subjek tunggal 'this word' memakai 'does'.",
            answer = "What does this word mean?",
            alts = listOf("What does this word mean"),
            explanation = "Rumus pertanyaan Present simple untuk subjek tunggal 'this word': What + does + this word + V1 ('mean'). Setelah 'does', tidak ada akhiran '-s'.",
            page = "hlm. 5", tags = listOf("what", "word", "mean")
        ),
        q(
            id = "egi5_u2_tr17", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Matahari terbit di timur.",
            hint = "Fakta alam dengan subjek tunggal 'The sun' + rises.",
            answer = "The sun rises in the east.",
            alts = listOf("The sun rises from the east"),
            explanation = "Kebenaran umum tentang alam memakai Present simple. Subjek tunggal 'the sun' menambahkan '-s' pada 'rise' menjadi 'rises'.",
            page = "hlm. 5", tags = listOf("sun", "rises", "east")
        ),
        q(
            id = "egi5_u2_tr18", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Vegetarian tidak makan daging.",
            hint = "Subjek jamak 'Vegetarians' + don't eat meat.",
            answer = "Vegetarians don't eat meat.",
            alts = listOf("Vegetarians do not eat meat"),
            explanation = "Untuk fakta umum negatif dengan subjek jamak ('vegetarians'), gunakan 'don't' (atau 'do not') + kata kerja dasar 'eat'.",
            page = "hlm. 5", tags = listOf("vegetarians", "meat")
        ),
        q(
            id = "egi5_u2_tr19", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Olimpiade berlangsung setiap empat tahun.",
            hint = "'The Olympic Games' berbentuk jamak → take place (tanpa -s).",
            answer = "The Olympic Games take place every four years.",
            alts = listOf("The Olympic Games happen every four years"),
            explanation = "Nama acara 'The Olympic Games' dianggap jamak (plural), sehingga dalam Present simple menggunakan bentuk dasar 'take place' tanpa akhiran '-s'.",
            page = "hlm. 5", tags = listOf("Olympic Games", "take place", "every four years")
        ),

        // === EN -> ID (15 soal: tr5–tr8 + tr20–tr30) ===
        q(
            id = "egi5_u2_tr5", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Nurses look after patients in hospitals.",
            hint = "'look after' = merawat, 'patients' = pasien.",
            answer = "Perawat merawat pasien di rumah sakit.",
            alts = listOf("Para perawat merawat pasien di rumah sakit", "Perawat menjaga pasien di rumah sakit", "Para perawat merawat para pasien di rumah sakit"),
            explanation = "Kalimat ini menyatakan tugas/kebiasaan umum sehingga memakai Present simple ('look after').",
            page = "hlm. 4", tags = listOf("nurses", "look after", "patients")
        ),
        q(
            id = "egi5_u2_tr6", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Rice doesn't grow in cold climates.",
            hint = "'grow' = tumbuh, 'climate' = iklim.",
            answer = "Padi tidak tumbuh di iklim dingin.",
            alts = listOf("Beras tidak tumbuh di iklim dingin", "Padi tidak tumbuh di iklim yang dingin", "Padi tidak dapat tumbuh di iklim dingin"),
            explanation = "Bentuk negatif 'doesn't grow' menyatakan fakta umum bahwa padi tidak tumbuh di wilayah beriklim dingin.",
            page = "hlm. 4", tags = listOf("rice", "grow", "cold climates")
        ),
        q(
            id = "egi5_u2_tr7", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "How often do you go to the dentist?",
            hint = "'How often' = seberapa sering, 'dentist' = dokter gigi.",
            answer = "Seberapa sering kamu pergi ke dokter gigi?",
            alts = listOf("Seberapa sering Anda pergi ke dokter gigi", "Berapa sering kamu pergi ke dokter gigi", "Seberapa sering kamu ke dokter gigi"),
            explanation = "'How often do you ...?' adalah pola Present simple untuk menanyakan frekuensi kebiasaan.",
            page = "hlm. 4", tags = listOf("how often", "dentist")
        ),
        q(
            id = "egi5_u2_tr8", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I usually go away at weekends.",
            hint = "'go away' = pergi bepergian, 'at weekends' = di akhir pekan.",
            answer = "Saya biasanya pergi bepergian di akhir pekan.",
            alts = listOf("Saya biasanya bepergian pada akhir pekan", "Aku biasanya pergi di akhir pekan", "Saya biasanya pergi ke luar kota saat akhir pekan"),
            explanation = "Kata keterangan 'usually' (biasanya) adalah penanda kuat untuk Present simple.",
            page = "hlm. 4", tags = listOf("usually", "weekends")
        ),
        q(
            id = "egi5_u2_tr20", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "The museum closes at 4 o'clock on Sundays.",
            hint = "'closes' = tutup, 'on Sundays' = setiap hari Minggu.",
            answer = "Museum itu tutup pukul 4 pada hari Minggu.",
            alts = listOf("Museum tutup jam 4 di hari Minggu", "Museum tersebut tutup pukul 4 setiap hari Minggu", "Museum itu tutup jam 4 pada hari Minggu"),
            explanation = "Jadwal buka/tutup rutin menggunakan Present simple ('closes'). Frasa 'on Sundays' (jamak) berarti 'setiap hari Minggu'.",
            page = "hlm. 5", tags = listOf("museum", "closes", "Sundays")
        ),
        q(
            id = "egi5_u2_tr21", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Bad driving causes many accidents.",
            hint = "'causes' = menyebabkan, 'accidents' = kecelakaan.",
            answer = "Mengemudi dengan buruk menyebabkan banyak kecelakaan.",
            alts = listOf("Berkendara dengan buruk menyebabkan banyak kecelakaan", "Cara mengemudi yang buruk menyebabkan banyak kecelakaan", "Menyetir dengan buruk menyebabkan banyak kecelakaan"),
            explanation = "Frasa gerund 'bad driving' berfungsi sebagai subjek tunggal (setara 'it'), sehingga kata kerjanya mendapat akhiran '-s': 'causes'.",
            page = "hlm. 5", tags = listOf("bad driving", "causes", "accidents")
        ),
        q(
            id = "egi5_u2_tr22", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Tanya speaks German very well.",
            hint = "Kemampuan bahasa seseorang dinyatakan dalam Present simple.",
            answer = "Tanya berbicara bahasa Jerman dengan sangat baik.",
            alts = listOf("Tanya pandai berbahasa Jerman", "Tanya fasih berbahasa Jerman", "Tanya bisa berbicara bahasa Jerman dengan sangat baik"),
            explanation = "Kemampuan atau fakta umum tentang seseorang menggunakan Present simple ('speaks' dengan '-s' karena 'Tanya' tunggal).",
            page = "hlm. 5", tags = listOf("speaks", "German", "very well")
        ),
        q(
            id = "egi5_u2_tr23", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "What time do the banks close here?",
            hint = "Menanyakan jadwal rutin tempat umum.",
            answer = "Jam berapa bank-bank tutup di sini?",
            alts = listOf("Pukul berapa bank tutup di sini", "Jam berapa bank tutup di sini", "Pukul berapa bank-bank di sini tutup"),
            explanation = "Pertanyaan 'What time do the banks close?' memakai auxiliary 'do' karena subjek 'the banks' berbentuk jamak.",
            page = "hlm. 5", tags = listOf("what time", "banks", "close")
        ),
        q(
            id = "egi5_u2_tr24", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Where does Maria come from?",
            hint = "'come from' = berasal dari.",
            answer = "Dari mana asal Maria?",
            alts = listOf("Maria berasal dari mana", "Dari mana Maria berasal"),
            explanation = "Pertanyaan asal seseorang selalu memakai Present simple: 'Where does ... come from?'. Karena 'Maria' tunggal, pakai 'does'.",
            page = "hlm. 5", tags = listOf("where", "come from")
        ),
        q(
            id = "egi5_u2_tr25", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Bees make honey.",
            hint = "'bees' = lebah, 'honey' = madu.",
            answer = "Lebah membuat madu.",
            alts = listOf("Lebah menghasilkan madu", "Para lebah membuat madu", "Lebah-lebah menghasilkan madu"),
            explanation = "Kebenaran umum dengan subjek jamak 'bees' menggunakan bentuk dasar kata kerja tanpa '-s' ('make').",
            page = "hlm. 5", tags = listOf("bees", "make", "honey")
        ),
        q(
            id = "egi5_u2_tr26", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "An interpreter translates from one language into another.",
            hint = "'interpreter' = penerjemah lisan / juru bahasa.",
            answer = "Seorang penerjemah menerjemahkan dari satu bahasa ke bahasa lain.",
            alts = listOf("Penerjemah menerjemahkan dari satu bahasa ke bahasa lainnya", "Seorang juru bahasa menerjemahkan dari satu bahasa ke bahasa lain"),
            explanation = "Penjelasan definisi profesi memakai Present simple. Subjek tunggal 'an interpreter' membutuhkan akhiran '-s' pada 'translate' → 'translates'.",
            page = "hlm. 5", tags = listOf("interpreter", "translates", "language")
        ),
        q(
            id = "egi5_u2_tr27", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Liars are people who don't tell the truth.",
            hint = "'liars' = pembohong, 'tell the truth' = berkata jujur.",
            answer = "Pembohong adalah orang-orang yang tidak mengatakan kebenaran.",
            alts = listOf("Pembohong adalah orang yang tidak berkata jujur", "Pembohong adalah orang yang tidak mengatakan kejujuran", "Para pembohong adalah orang-orang yang tidak berkata jujur"),
            explanation = "Kata 'people' bersifat jamak sehingga klausa relatifnya memakai bentuk negatif Present simple 'don't tell' (bukan 'doesn't tell').",
            page = "hlm. 5", tags = listOf("liars", "people", "truth")
        ),
        q(
            id = "egi5_u2_tr28", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I suggest that you apply for the job.",
            hint = "'suggest' = menyarankan, 'apply for' = melamar.",
            answer = "Saya menyarankan agar kamu melamar pekerjaan itu.",
            alts = listOf("Saya sarankan kamu melamar pekerjaan itu", "Saya menyarankan Anda untuk melamar pekerjaan tersebut", "Aku sarankan kamu melamar pekerjaan itu"),
            explanation = "Unit 2 bagian D (hlm. 4–5): 'I suggest' adalah kata kerja performatif dalam Present simple untuk menyampaikan saran secara langsung.",
            page = "hlm. 4–5", tags = listOf("suggest", "apply for", "job")
        ),
        q(
            id = "egi5_u2_tr29", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Robert usually goes away two or three times a year.",
            hint = "'two or three times a year' = dua atau tiga kali setahun.",
            answer = "Robert biasanya pergi bepergian dua atau tiga kali setahun.",
            alts = listOf("Robert biasanya bepergian dua atau tiga kali setahun", "Robert biasanya pergi dua atau tiga kali dalam setahun"),
            explanation = "Kombinasi 'usually' dan 'two or three times a year' menunjukkan frekuensi rutin sehingga memakai Present simple ('goes away').",
            page = "hlm. 4", tags = listOf("usually", "goes away", "times a year")
        ),
        q(
            id = "egi5_u2_tr30", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "The Panama Canal connects the Atlantic and Pacific oceans.",
            hint = "'connects' = menghubungkan, 'oceans' = samudra.",
            answer = "Terusan Panama menghubungkan Samudra Atlantik dan Pasifik.",
            alts = listOf("Kanal Panama menghubungkan Samudra Atlantik dan Samudra Pasifik", "Terusan Panama menghubungkan lautan Atlantik dan Pasifik"),
            explanation = "Fakta geografis permanen selalu menggunakan Present simple. Subjek tunggal 'The Panama Canal' memakai akhiran '-s' → 'connects'.",
            page = "hlm. 5", tags = listOf("Panama Canal", "connects", "oceans")
        )
    )
}
