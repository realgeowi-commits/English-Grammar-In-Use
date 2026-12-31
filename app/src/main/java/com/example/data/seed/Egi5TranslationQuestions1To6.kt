package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Soal terjemahan Indonesia ↔ Inggris untuk Unit 1–6
 * English Grammar in Use (Fifth Edition).
 * Unit 1–4 didelegasikan ke file per-unit (masing-masing 15 soal ID → EN + 15 soal EN → ID).
 * Unit 5–6 memiliki 4 soal ID → EN dan 4 soal EN → ID.
 */
internal object Egi5TranslationQuestions1To6 {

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

    val unit1: List<QuizQuestion> get() = Egi5Unit1TranslationQuestions.questions

    val unit2: List<QuizQuestion> get() = Egi5Unit2TranslationQuestions.questions

    val unit3: List<QuizQuestion> get() = Egi5Unit3TranslationQuestions.questions

    val unit4: List<QuizQuestion> get() = Egi5Unit4TranslationQuestions.questions

    val unit5: List<QuizQuestion> = listOf(
        // ID -> EN (Past simple)
        q(
            id = "egi5_u5_tr1", unit = 5, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kami menonton film bagus tadi malam.",
            hint = "Past simple: watched + last night.",
            answer = "We watched a good film last night.",
            alts = listOf("We watched a good movie last night", "We watched a nice movie last night", "We saw a good movie last night", "We saw a good film last night"),
            explanation = "Kata 'tadi malam' (last night) menandakan waktu lampau yang sudah selesai → gunakan Verb-2 ('watched').",
            page = "hlm. 10", tags = listOf("watched", "movie", "last night")
        ),
        q(
            id = "egi5_u5_tr2", unit = 5, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya tidak pergi ke pesta kemarin.",
            hint = "Negatif Past simple: didn't + V1 (go).",
            answer = "I didn't go to the party yesterday.",
            alts = listOf("I did not go to the party yesterday"),
            explanation = "Dalam kalimat negatif Past simple, gunakan 'didn't' diikuti bentuk dasar V1 ('go', bukan 'went').",
            page = "hlm. 10", tags = listOf("didn't", "party", "yesterday")
        ),
        q(
            id = "egi5_u5_tr3", unit = 5, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Apakah kamu tidur nyenyak tadi malam?",
            hint = "Pertanyaan Past simple: Did + you + sleep well last night?",
            answer = "Did you sleep well last night?",
            alts = listOf("Did you sleep well last night"),
            explanation = "Gunakan 'Did + subjek + V1' untuk pertanyaan Past simple ('Did you sleep ...?', bukan 'slept').",
            page = "hlm. 10", tags = listOf("sleep well", "last night")
        ),
        q(
            id = "egi5_u5_tr4", unit = 5, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Mereka membeli rumah baru tahun lalu.",
            hint = "Bentuk lampau (V2) dari 'buy' adalah 'bought'.",
            answer = "They bought a new house last year.",
            alts = listOf("They bought a new home last year"),
            explanation = "'Buy' adalah kata kerja tak beraturan (irregular verb), bentuk V2-nya adalah 'bought'.",
            page = "hlm. 10", tags = listOf("bought", "house", "last year")
        ),
        // EN -> ID
        q(
            id = "egi5_u5_tr5", unit = 5, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Mozart wrote more than 600 pieces of music.",
            hint = "'wrote' adalah bentuk lampau dari 'write'.",
            answer = "Mozart menulis lebih dari 600 karya musik.",
            alts = listOf("Mozart menulis lebih dari 600 lagu", "Mozart telah menulis lebih dari 600 karya musik", "Mozart menciptakan lebih dari 600 karya musik"),
            explanation = "Kejadian di masa lampau yang sudah berakhir menggunakan Past simple ('wrote').",
            page = "hlm. 10", tags = listOf("wrote", "music")
        ),
        q(
            id = "egi5_u5_tr6", unit = 5, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I was very tired, so I went to bed early.",
            hint = "'went to bed' = pergi tidur.",
            answer = "Saya sangat lelah, jadi saya pergi tidur lebih awal.",
            alts = listOf("Aku sangat lelah jadi aku tidur lebih awal", "Saya sangat capek jadi saya tidur lebih awal", "Saya sangat lelah sehingga saya tidur cepat"),
            explanation = "Bentuk lampau 'to be' untuk 'I' adalah 'was', dan V2 dari 'go' adalah 'went'.",
            page = "hlm. 10", tags = listOf("was", "tired", "went to bed")
        ),
        q(
            id = "egi5_u5_tr7", unit = 5, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "We didn't have enough money to buy a car.",
            hint = "'enough money' = cukup uang.",
            answer = "Kami tidak punya cukup uang untuk membeli mobil.",
            alts = listOf("Kami tidak memiliki cukup uang untuk membeli mobil", "Kita tidak punya cukup uang untuk membeli sebuah mobil", "Kami tidak mempunyai cukup uang untuk membeli mobil"),
            explanation = "'Didn't have' adalah bentuk negatif Past simple dari 'have' (memiliki).",
            page = "hlm. 10", tags = listOf("enough", "money", "car")
        ),
        q(
            id = "egi5_u5_tr8", unit = 5, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Were you angry because they were late?",
            hint = "Pertanyaan lampau menggunakan 'Were'.",
            answer = "Apakah kamu marah karena mereka terlambat?",
            alts = listOf("Apakah Anda marah karena mereka terlambat", "Apa kamu marah karena mereka terlambat"),
            explanation = "Past simple dari 'to be' untuk 'you' dan 'they' adalah 'were', tanpa memakai 'did'.",
            page = "hlm. 10", tags = listOf("angry", "late", "were")
        )
    )

    val unit6: List<QuizQuestion> = listOf(
        // ID -> EN (Past continuous)
        q(
            id = "egi5_u6_tr1", unit = 6, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya sedang menonton TV ketika telepon berdering.",
            hint = "Aksi panjang = Past continuous (was watching), aksi pendek = Past simple (rang).",
            answer = "I was watching TV when the phone rang.",
            alts = listOf("I was watching television when the phone rang", "I was watching TV when the telephone rang"),
            explanation = "Gunakan Past continuous ('was watching') untuk kejadian yang sedang berlangsung di masa lampau saat kejadian lain ('rang') menyela.",
            page = "hlm. 12", tags = listOf("watching", "phone", "rang")
        ),
        q(
            id = "egi5_u6_tr2", unit = 6, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Apa yang sedang kamu lakukan jam 8 tadi malam?",
            hint = "Pertanyaan Past continuous: What were you doing at 8 last night?",
            answer = "What were you doing at 8 last night?",
            alts = listOf("What were you doing at eight last night", "What were you doing at 8 o'clock last night", "What were you doing at 8 pm last night"),
            explanation = "Untuk menanyakan aktivitas yang sedang berlangsung pada jam tertentu di masa lampau, gunakan Past continuous ('What were you doing...?').",
            page = "hlm. 12", tags = listOf("were", "doing", "last night")
        ),
        q(
            id = "egi5_u6_tr3", unit = 6, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Hujan sedang turun ketika saya meninggalkan rumah.",
            hint = "It was raining when I left home.",
            answer = "It was raining when I left home.",
            alts = listOf("It was raining when I left the house"),
            explanation = "Cuaca yang sedang berlangsung di masa lampau menggunakan 'was raining', disusul kejadian singkat 'left'.",
            page = "hlm. 12", tags = listOf("raining", "left", "home")
        ),
        q(
            id = "egi5_u6_tr4", unit = 6, type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Mereka tidak sedang mendengarkan guru.",
            hint = "Negatif Past continuous untuk 'they' → weren't listening.",
            answer = "They weren't listening to the teacher.",
            alts = listOf("They were not listening to the teacher"),
            explanation = "Subjek 'they' berpasangan dengan 'weren't' + V-ing ('listening to').",
            page = "hlm. 12", tags = listOf("listening", "teacher")
        ),
        // EN -> ID
        q(
            id = "egi5_u6_tr5", unit = 6, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I was walking home when I met Dan.",
            hint = "Gabungan Past continuous dan Past simple.",
            answer = "Saya sedang berjalan pulang ketika saya bertemu Dan.",
            alts = listOf("Aku sedang berjalan pulang waktu bertemu Dan", "Saya sedang berjalan ke rumah ketika bertemu Dan"),
            explanation = "'Was walking' menunjukkan proses sedang berjalan di masa lalu ketika bertemu ('met') Dan.",
            page = "hlm. 12", tags = listOf("walking", "home", "met")
        ),
        q(
            id = "egi5_u6_tr6", unit = 6, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "This time last year I was living in Japan.",
            hint = "'This time last year' = waktu seperti ini tahun lalu.",
            answer = "Waktu seperti ini tahun lalu saya sedang tinggal di Jepang.",
            alts = listOf("Tahun lalu di waktu seperti ini saya tinggal di Jepang", "Pada saat seperti ini tahun lalu aku tinggal di Jepang", "Di waktu ini tahun lalu saya sedang tinggal di Jepang"),
            explanation = "Frasa 'this time last year' menunjukkan titik waktu spesifik di masa lampau sehingga memakai Past continuous.",
            page = "hlm. 12", tags = listOf("last year", "living", "Japan")
        ),
        q(
            id = "egi5_u6_tr7", unit = 6, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Matt phoned while we were having dinner.",
            hint = "'while' = sementara / saat.",
            answer = "Matt menelepon saat kami sedang makan malam.",
            alts = listOf("Matt menelepon ketika kami sedang makan malam", "Matt menelpon saat kita sedang makan malam"),
            explanation = "Setelah 'while', biasanya digunakan Past continuous ('were having dinner') untuk aksi yang sedang berlangsung.",
            page = "hlm. 12", tags = listOf("phoned", "while", "dinner")
        ),
        q(
            id = "egi5_u6_tr8", unit = 6, type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "She wasn't wearing her glasses yesterday.",
            hint = "'wearing' = memakai (pakaian/kacamata).",
            answer = "Dia tidak sedang memakai kacamatanya kemarin.",
            alts = listOf("Dia tidak memakai kacamatanya kemarin", "Ia tidak mengenakan kacamatanya kemarin"),
            explanation = "Bentuk negatif 'wasn't wearing' menggambarkan keadaan sedang tidak mengenakan kacamata saat itu.",
            page = "hlm. 12", tags = listOf("wearing", "glasses", "yesterday")
        )
    )
}
