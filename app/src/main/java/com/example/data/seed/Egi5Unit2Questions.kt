package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 2 — English Grammar in Use (Fifth Edition), hlm. 4–5 & kunci hlm. 336.
 * Total: 30 soal (15 Pilihan Ganda + 15 Isian Singkat).
 */
internal object Egi5Unit2Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // 1 (MC)
        QuizQuestion(
            id = "egi5_u2_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Nurses ___ after patients in hospitals.",
            hint = "Pekerjaan atau kebenaran umum dengan subjek jamak.",
            options = listOf("look", "looks", "are looking", "looked"),
            correctAnswer = "look",
            explanationId = "Gunakan Present simple untuk membicarakan hal-hal secara umum atau tugas yang terjadi berulang kali. Karena subjek 'nurses' jamak, gunakan kata kerja dasar tanpa -s: 'look'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 4",
            vocabTags = listOf("nurses", "patients", "hospitals", "look after")
        ),
        // 2 (FIB)
        QuizQuestion(
            id = "egi5_u2_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "The earth ___ round the sun.",
            hint = "Fakta ilmiah memakai Present simple. Kata kerja: 'go'.",
            correctAnswer = "goes",
            explanationId = "Kebenaran umum atau fakta ilmiah selalu memakai Present simple. Subjek tunggal 'the earth' (it) menambahkan akhiran -es pada 'go' menjadi 'goes'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 4",
            vocabTags = listOf("earth", "round", "sun", "goes")
        ),
        // 3 (MC)
        QuizQuestion(
            id = "egi5_u2_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The cafe ___ at 7.30 in the morning.",
            hint = "Jadwal buka rutin dengan subjek tunggal 'the cafe'.",
            options = listOf("open", "opens", "is opening", "opened"),
            correctAnswer = "opens",
            explanationId = "Jadwal rutin atau sesuatu yang terjadi berulang setiap hari memakai Present simple. Subjek tunggal 'the cafe' membutuhkan akhiran -s → 'opens'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 4",
            vocabTags = listOf("cafe", "opens", "morning")
        ),
        // 4 (MC)
        QuizQuestion(
            id = "egi5_u2_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Rice ___ in cold climates.",
            hint = "Fakta umum berbentuk negatif untuk kata benda tak terhitung 'rice'.",
            options = listOf("don't grow", "doesn't grow", "doesn't grows", "isn't growing"),
            correctAnswer = "doesn't grow",
            explanationId = "Kata benda tak terhitung (uncountable) seperti 'rice' dianggap tunggal (it), sehingga kalimat negatifnya memakai 'doesn't' + kata kerja dasar tanpa -s: 'doesn't grow'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 4",
            vocabTags = listOf("rice", "cold", "climates", "grow")
        ),
        // 5 (FIB)
        QuizQuestion(
            id = "egi5_u2_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I ___ at 8 o'clock every morning.",
            hint = "Kebiasaan harian dengan subjek 'I'. Kata kerja frasa: 'get up'.",
            correctAnswer = "get up",
            explanationId = "Untuk menyatakan kebiasaan rutin atau seberapa sering melakukan sesuatu dengan subjek 'I/we/you/they', gunakan kata kerja dasar tanpa akhiran -s/-es: 'get up'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 4",
            vocabTags = listOf("get up", "every morning", "o'clock")
        ),
        // 6 (FIB)
        QuizQuestion(
            id = "egi5_u2_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Julie ___ tea very often; she prefers coffee. (not / drink)",
            hint = "Bentuk negatif Present simple untuk subjek orang ketiga tunggal 'Julie'.",
            correctAnswer = "doesn't drink",
            acceptedAlternatives = listOf("does not drink"),
            explanationId = "Untuk subjek tunggal he/she/it ('Julie'), bentuk negatif Present simple menggunakan 'doesn't' (atau 'does not') diikuti kata kerja dasar tanpa akhiran -s: 'doesn't drink' (bukan 'doesn't drinks').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 4",
            vocabTags = listOf("tea", "often", "prefers", "coffee")
        ),
        // 7 (MC)
        QuizQuestion(
            id = "egi5_u2_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Robert usually ___ away two or three times a year.",
            hint = "Perhatikan ejaan akhiran -es untuk 'go' dengan subjek 'Robert'.",
            options = listOf("go", "goes", "gos", "is going"),
            correctAnswer = "goes",
            explanationId = "Kata keterangan 'usually' dan 'two or three times a year' menunjukkan frekuensi kebiasaan. Subjek tunggal 'Robert' membuat 'go' mendapat akhiran -es → 'goes'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 4",
            vocabTags = listOf("usually", "goes away", "times a year")
        ),
        // 8 (MC)
        QuizQuestion(
            id = "egi5_u2_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I ___ I won't be late.",
            hint = "Performative verb: melakukan tindakan berjanji dengan mengucapkannya.",
            options = listOf("promise", "am promising", "promises", "promised"),
            correctAnswer = "promise",
            explanationId = "Untuk kata kerja performatif seperti 'I promise', 'I apologise', 'I advise', 'I insist', 'I agree', 'I refuse', dan 'I suggest', kita selalu memakai Present simple, bukan continuous.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 4–5",
            vocabTags = listOf("promise", "won't", "late")
        ),
        // 9 (MC)
        QuizQuestion(
            id = "egi5_u2_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Which sentence correctly uses a performative verb in Present simple?",
            hint = "Pilih kalimat dengan bentuk 'I + verb' (bukan continuous atau salah subjek).",
            options = listOf(
                "I suggest that you wait until tomorrow.",
                "I am suggesting that you wait until tomorrow.",
                "I suggests that you wait until tomorrow.",
                "I am agree with your plan."
            ),
            correctAnswer = "I suggest that you wait until tomorrow.",
            explanationId = "Saat memberikan saran dengan mengucapkannya langsung, gunakan Present simple: 'I suggest...'. Hindari bentuk 'I am suggesting' atau 'I am agree' (seharusnya 'I agree').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 4–5",
            vocabTags = listOf("suggest", "agree", "tomorrow")
        ),
        // 10 (FIB)
        QuizQuestion(
            id = "egi5_u2_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Tanya ___ German very well.",
            hint = "Subjek tunggal 'Tanya', kata kerja 'speak'.",
            correctAnswer = "speaks",
            explanationId = "Kemampuan atau fakta umum tentang seseorang memakai Present simple. Subjek orang ketiga tunggal 'Tanya' memerlukan akhiran -s → 'speaks'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 5 & 336",
            vocabTags = listOf("speaks", "German", "well")
        ),
        // 11 (MC)
        QuizQuestion(
            id = "egi5_u2_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Bad driving ___ many accidents.",
            hint = "Subjek 'bad driving' (gerund) bersifat tunggal.",
            options = listOf("cause", "causes", "are causing", "causing"),
            correctAnswer = "causes",
            explanationId = "Frasa gerund 'bad driving' berfungsi sebagai subjek tunggal (setara dengan 'it'), sehingga kata kerjanya ditambah -s menjadi 'causes'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 5 & 336",
            vocabTags = listOf("bad driving", "causes", "accidents")
        ),
        // 12 (MC)
        QuizQuestion(
            id = "egi5_u2_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The museum ___ at 4 o'clock on Sundays.",
            hint = "Jadwal rutin hari Minggu untuk satu museum.",
            options = listOf("close", "closes", "is closing", "closed"),
            correctAnswer = "closes",
            explanationId = "Jadwal buka atau tutup tempat umum yang berlaku rutin memakai Present simple. Subjek tunggal 'the museum' memakai 'closes'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 5 & 336",
            vocabTags = listOf("museum", "closes", "Sundays")
        ),
        // 13 (MC)
        QuizQuestion(
            id = "egi5_u2_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The Olympic Games ___ every four years.",
            hint = "Perhatikan bahwa 'The Olympic Games' berbentuk jamak.",
            options = listOf("takes place", "take place", "is taking place", "took place"),
            correctAnswer = "take place",
            explanationId = "Nama acara 'The Olympic Games' bersifat jamak (plural), sehingga dalam Present simple tidak memakai akhiran -s: 'take place' (diselenggarakan).",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 5 & 336",
            vocabTags = listOf("Olympic Games", "take place", "every four years")
        ),
        // 14 (FIB)
        QuizQuestion(
            id = "egi5_u2_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "The Panama Canal ___ the Atlantic and Pacific oceans.",
            hint = "Fakta geografis dengan subjek tunggal. Kata kerja: 'connect'.",
            correctAnswer = "connects",
            explanationId = "Fakta geografis permanen memakai Present simple. Subjek tunggal 'The Panama Canal' memerlukan akhiran -s pada 'connect' → 'connects'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 5 & 336",
            vocabTags = listOf("canal", "connects", "oceans")
        ),
        // 15 (MC)
        QuizQuestion(
            id = "egi5_u2_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "What time ___ the banks close here?",
            hint = "Kata bantu tanya Present simple untuk subjek jamak 'the banks'.",
            options = listOf("do", "does", "are", "is"),
            correctAnswer = "do",
            explanationId = "Untuk membentuk kalimat tanya Present simple dengan subjek jamak ('the banks'), gunakan auxiliary 'do' → 'What time do the banks close here?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 5 & 336",
            vocabTags = listOf("what time", "banks", "close")
        ),
        // 16 (MC)
        QuizQuestion(
            id = "egi5_u2_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Where ___ Maria come from?",
            hint = "Subjek 'Maria' adalah orang ketiga tunggal (she).",
            options = listOf("do", "does", "is", "are"),
            correctAnswer = "does",
            explanationId = "Pertanyaan asal seseorang memakai Present simple. Karena 'Maria' tunggal (she), gunakan 'does' dan kata kerja dasar 'come': 'Where does Maria come from?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 5 & 336",
            vocabTags = listOf("where", "come from", "Maria")
        ),
        // 17 (MC)
        QuizQuestion(
            id = "egi5_u2_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "What ___ this word mean?",
            hint = "Kata bantu tanya untuk 'this word' (tunggal).",
            options = listOf("do", "does", "is", "means"),
            correctAnswer = "does",
            explanationId = "Subjek tunggal 'this word' menggunakan auxiliary 'does' pada kalimat tanya, diikuti kata kerja dasar 'mean' tanpa akhiran -s.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 5 & 336",
            vocabTags = listOf("word", "mean", "what")
        ),
        // 18 (FIB)
        QuizQuestion(
            id = "egi5_u2_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "The sun ___ in the east.",
            hint = "Kebenaran alam. Kata kerja: 'rise'.",
            correctAnswer = "rises",
            explanationId = "Kebenaran umum tentang alam memakai Present simple. Subjek tunggal 'the sun' menambah -s pada 'rise' menjadi 'rises'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 5 & 336",
            vocabTags = listOf("sun", "rises", "east")
        ),
        // 19 (FIB)
        QuizQuestion(
            id = "egi5_u2_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Bees ___ honey. (make)",
            hint = "Fakta umum dengan subjek jamak 'bees' (tidak perlu akhiran -s).",
            correctAnswer = "make",
            explanationId = "Kebenaran umum selalu menggunakan Present simple. Karena subjek 'bees' (lebah-lebah) berbentuk jamak, gunakan bentuk dasar kata kerja tanpa akhiran -s: 'Bees make honey.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 5 & 336",
            vocabTags = listOf("bees", "make", "honey")
        ),
        // 20 (FIB)
        QuizQuestion(
            id = "egi5_u2_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Vegetarians ___ meat. (not / eat)",
            hint = "Kalimat negatif Present simple untuk subjek jamak 'vegetarians'.",
            correctAnswer = "don't eat",
            acceptedAlternatives = listOf("do not eat"),
            explanationId = "Subjek 'vegetarians' berbentuk jamak (they), sehingga bentuk negatif Present simple-nya memakai 'don't' (atau 'do not') + kata kerja dasar 'eat': 'Vegetarians don't eat meat.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 5 & 336",
            vocabTags = listOf("vegetarians", "eat", "meat")
        ),
        // 21 (MC)
        QuizQuestion(
            id = "egi5_u2_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "An atheist ___ in God.",
            hint = "Subjek tunggal 'an atheist' dalam bentuk negatif.",
            options = listOf("don't believe", "doesn't believe", "doesn't believes", "isn't believing"),
            correctAnswer = "doesn't believe",
            explanationId = "Definisi umum dengan subjek tunggal 'an atheist' memakai 'doesn't' + kata kerja dasar 'believe' tanpa -s.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 5 & 336",
            vocabTags = listOf("atheist", "believe", "God")
        ),
        // 22 (FIB)
        QuizQuestion(
            id = "egi5_u2_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "An interpreter ___ from one language into another.",
            hint = "Profesi tunggal 'an interpreter'. Kata kerja: 'translate'.",
            correctAnswer = "translates",
            explanationId = "Untuk menjelaskan tugas profesi secara umum, gunakan Present simple. Subjek tunggal 'an interpreter' membutuhkan akhiran -s → 'translates'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 5 & 336",
            vocabTags = listOf("interpreter", "translates", "language")
        ),
        // 23 (MC)
        QuizQuestion(
            id = "egi5_u2_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Liars are people who ___ the truth.",
            hint = "Kata ganti 'who' merujuk pada 'people' (jamak).",
            options = listOf("doesn't tell", "don't tell", "not tell", "aren't tell"),
            correctAnswer = "don't tell",
            explanationId = "Dalam kalimat 'Liars are people who...', kata 'people' berbentuk jamak, sehingga bentuk negatif Present simple yang tepat adalah 'don't tell'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 5 & 336",
            vocabTags = listOf("liars", "people", "truth", "tell")
        ),
        // 24 (MC)
        QuizQuestion(
            id = "egi5_u2_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Mr. Lee ___ English at a local school, and he always ___ a great attitude.",
            hint = "Perhatikan ejaan Present simple untuk 'teach' dan 'have' (subjek he).",
            options = listOf("teaches / has", "teachs / haves", "teaches / haves", "teach / has"),
            correctAnswer = "teaches / has",
            explanationId = "Dalam Present simple dengan subjek orang ketiga tunggal (he/she/it), kata kerja berakhiran -ch mendapat -es ('teach' → 'teaches'), dan bentuk khusus 'have' berubah menjadi 'has'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 4",
            vocabTags = listOf("teaches", "local", "school", "attitude")
        ),
        // 25 (FIB)
        QuizQuestion(
            id = "egi5_u2_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I ___ for the mistake. It won't happen again. (use the performative verb 'apologise')",
            hint = "Gunakan bentuk Present simple dari 'apologise' (ejaan UK/US diterima).",
            correctAnswer = "apologise",
            acceptedAlternatives = listOf("apologize"),
            explanationId = "Saat meminta maaf secara langsung dengan mengucapkannya, gunakan Present simple performatif: 'I apologise' (British) atau 'I apologize' (American), bukan 'I am apologising'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 4–5",
            vocabTags = listOf("apologise", "mistake", "again")
        ),
        // 26 (FIB)
        QuizQuestion(
            id = "egi5_u2_q26",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "My brother ___ engineering at a university in Bandung. (study)",
            hint = "Perhatikan aturan ejaan huruf '-y' setelah konsonan untuk subjek tunggal 'my brother'.",
            correctAnswer = "studies",
            explanationId = "Dalam Present simple dengan subjek orang ketiga tunggal (he/she/it), kata kerja berakhiran konsonan + 'y' seperti 'study' mengubah 'y' menjadi 'ies' → 'studies'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 4",
            vocabTags = listOf("brother", "studies", "engineering", "university")
        ),
        // 27 (FIB)
        QuizQuestion(
            id = "egi5_u2_q27",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "David rarely ___ television on weekday evenings. (watch)",
            hint = "Kata kerja berakhiran '-ch' mendapat akhiran -es untuk subjek 'David'.",
            correctAnswer = "watches",
            explanationId = "Kata keterangan frekuensi 'rarely' (jarang) adalah penanda Present simple. Subjek tunggal 'David' (he) membuat kata kerja berakhiran '-ch' seperti 'watch' mendapat akhiran '-es' → 'watches'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 4",
            vocabTags = listOf("rarely", "watches", "television", "evenings")
        ),
        // 28 (FIB)
        QuizQuestion(
            id = "egi5_u2_q28",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "How often ___ to the dentist? (you / go)",
            hint = "Kalimat tanya Present simple: auxiliary + subjek + V1.",
            correctAnswer = "do you go",
            explanationId = "Untuk menanyakan frekuensi kebiasaan dengan subjek 'you', gunakan rumus: How often + do + subjek (you) + kata kerja dasar (go) → 'How often do you go to the dentist?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 4–5",
            vocabTags = listOf("how often", "dentist", "go")
        ),
        // 29 (FIB)
        QuizQuestion(
            id = "egi5_u2_q29",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Excuse me, what time ___ for Surabaya? (the train / leave)",
            hint = "Subjek tunggal 'the train' memakai auxiliary 'does' + V1.",
            correctAnswer = "does the train leave",
            explanationId = "Jadwal transportasi menggunakan Present simple. Karena 'the train' adalah subjek tunggal (it), gunakan 'does' sebelum subjek lalu kembalikan kata kerja ke bentuk dasar 'leave' (bukan 'leaves').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 4–5",
            vocabTags = listOf("what time", "train", "leave")
        ),
        // 30 (FIB)
        QuizQuestion(
            id = "egi5_u2_q30",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 2,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "It's raining heavily outside. I ___ we take a taxi instead of walking. (suggest)",
            hint = "Kata kerja performatif 'suggest' selalu memakai Present simple.",
            correctAnswer = "suggest",
            explanationId = "Saat melakukan tindakan memberi saran dengan mengucapkannya langsung, gunakan kata kerja performatif dalam Present simple: 'I suggest...' (bukan 'I am suggesting'). Subjek 'I' memakai bentuk dasar tanpa akhiran -s.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 4–5",
            vocabTags = listOf("suggest", "taxi", "instead of", "walking")
        )
    )
}
