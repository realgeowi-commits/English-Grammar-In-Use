package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 19 (Bagian 2 — Terjemahan) — English Grammar in Use (Fifth Edition), hlm. 38–39 & kunci hlm. 340.
 * Present tenses (I am doing / I do) for the future
 * Berisi 15 Terjemahan Indonesia → Inggris + 15 Terjemahan Inggris → Indonesia = 30 soal.
 */
internal object Egi5Unit19TranslationQuestions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 15 TRANSLATE ID -> EN ---
        QuizQuestion(
            id = "egi5_u19_q31",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia akan bermain tenis pada Senin sore.",
            hint = "Rencana sudah diatur → gunakan present continuous ('He is playing ...').",
            correctAnswer = "He is playing tennis on Monday afternoon.",
            acceptedAlternatives = listOf("He's playing tennis on Monday afternoon."),
            explanationId = "Gunakan present continuous untuk rencana masa depan yang sudah diputuskan dan diatur sebelumnya. Sumber: English Grammar in Use - Fifth Edition, hlm. 38.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 38",
            vocabTags = listOf("is playing", "tennis", "Monday afternoon")
        ),
        QuizQuestion(
            id = "egi5_u19_q32",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Apa yang akan kamu lakukan Sabtu malam?",
            hint = "Gunakan present continuous: 'What are you doing ... ?'.",
            correctAnswer = "What are you doing on Saturday evening?",
            explanationId = "Untuk menanyakan rencana yang sudah diatur pada waktu tertentu, gunakan 'What are you doing on Saturday evening?'. Sumber: English Grammar in Use - Fifth Edition, hlm. 38.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 38",
            vocabTags = listOf("are you doing", "Saturday evening")
        ),
        QuizQuestion(
            id = "egi5_u19_q33",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya akan pergi ke bioskop.",
            hint = "Rencana yang sudah diputuskan → 'I'm going to the cinema.'.",
            correctAnswer = "I'm going to the cinema.",
            acceptedAlternatives = listOf("I am going to the cinema."),
            explanationId = "Gunakan present continuous 'I'm going' untuk rencana masa depan yang sudah diputuskan. Sumber: English Grammar in Use - Fifth Edition, hlm. 38.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 38",
            vocabTags = listOf("going to the cinema")
        ),
        QuizQuestion(
            id = "egi5_u19_q34",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Apa rencanamu malam ini?",
            hint = "Jangan pakai 'will' → 'What are you doing tonight?'.",
            correctAnswer = "What are you doing tonight?",
            explanationId = "Dalam bahasa Inggris alami, gunakan present continuous untuk menanyakan rencana malam ini. Sumber: English Grammar in Use - Fifth Edition, hlm. 38.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 38",
            vocabTags = listOf("What are you doing", "tonight")
        ),
        QuizQuestion(
            id = "egi5_u19_q35",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya lelah. Saya mau tidur sekarang.",
            hint = "Aksi sesaat sebelum mulai → 'I'm going to bed now.'.",
            correctAnswer = "I'm tired. I'm going to bed now.",
            acceptedAlternatives = listOf(
                "I am tired. I am going to bed now.",
                "I'm tired. I am going to bed now."
            ),
            explanationId = "Present continuous digunakan untuk menyatakan aksi tepat sebelum memulainya dengan go/come/leave. Sumber: English Grammar in Use - Fifth Edition, hlm. 38.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 38",
            vocabTags = listOf("tired", "going to bed", "now")
        ),
        QuizQuestion(
            id = "egi5_u19_q36",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kereta saya berangkat pukul 11.30.",
            hint = "Jadwal transportasi tetap → present simple ('leaves').",
            correctAnswer = "My train leaves at 11.30.",
            acceptedAlternatives = listOf("My train leaves at 11:30."),
            explanationId = "Jadwal tetap transportasi menggunakan present simple: 'My train leaves at 11.30.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 38.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 38",
            vocabTags = listOf("train", "leaves", "timetable")
        ),
        QuizQuestion(
            id = "egi5_u19_q37",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Jam berapa filmnya mulai malam ini?",
            hint = "Jadwal bioskop → 'What time does the film start tonight?'.",
            correctAnswer = "What time does the film start tonight?",
            explanationId = "Jadwal tayang film di bioskop memakai present simple dengan 'does'. Sumber: English Grammar in Use - Fifth Edition, hlm. 38.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 38",
            vocabTags = listOf("film", "start", "tonight")
        ),
        QuizQuestion(
            id = "egi5_u19_q38",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya mulai pekerjaan baru saya hari Senin.",
            hint = "Jadwal tetap kerja → present simple ('I start ...').",
            correctAnswer = "I start my new job on Monday.",
            explanationId = "Untuk jadwal resmi mulai kerja atau kuliah, gunakan present simple: 'I start my new job on Monday.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 38.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 38",
            vocabTags = listOf("start", "new job", "Monday")
        ),
        QuizQuestion(
            id = "egi5_u19_q39",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Ke mana kamu akan pergi?",
            hint = "Gunakan present continuous: 'Where are you going?'.",
            correctAnswer = "Where are you going?",
            explanationId = "Contoh latihan buku untuk menanyakan tujuan/rencana pergi: 'Where are you going?'. Sumber: English Grammar in Use - Fifth Edition, hlm. 39 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 39 & 340",
            vocabTags = listOf("where are you going")
        ),
        QuizQuestion(
            id = "egi5_u19_q40",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Steve tidak bermain sepak bola pada hari Sabtu.",
            hint = "Present continuous negatif → 'Steve isn't playing ...'.",
            correctAnswer = "Steve isn't playing football on Saturday.",
            acceptedAlternatives = listOf("Steve is not playing football on Saturday."),
            explanationId = "Contoh latihan buku untuk rencana pribadi yang tidak dilaksanakan: 'Steve isn't playing football on Saturday.'. Sumber: English Grammar in Use - Fifth Edition, hlm. 39 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 39 & 340",
            vocabTags = listOf("isn't playing", "football", "Saturday")
        ),
        QuizQuestion(
            id = "egi5_u19_q41",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Jam berapa itu mulai?",
            hint = "Jadwal tetap → 'What time does it start?'.",
            correctAnswer = "What time does it start?",
            explanationId = "Contoh latihan buku untuk menanyakan jadwal dimulainya suatu acara. Sumber: English Grammar in Use - Fifth Edition, hlm. 39 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 39 & 340",
            vocabTags = listOf("What time", "does it start")
        ),
        QuizQuestion(
            id = "egi5_u19_q42",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kapan semester ini berakhir?",
            hint = "Jadwal akademik → 'When does this term end?'.",
            correctAnswer = "When does this term end?",
            explanationId = "Kalender akademik memakai present simple: 'When does this term end?'. Sumber: English Grammar in Use - Fifth Edition, hlm. 39 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 39 & 340",
            vocabTags = listOf("term", "end")
        ),
        QuizQuestion(
            id = "egi5_u19_q43",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Itu mulai empat minggu setelah itu.",
            hint = "Present simple → 'It starts four weeks after that.'.",
            correctAnswer = "It starts four weeks after that.",
            explanationId = "Contoh latihan buku untuk jadwal dimulainya semester berikutnya. Sumber: English Grammar in Use - Fifth Edition, hlm. 39 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 39 & 340",
            vocabTags = listOf("starts", "four weeks")
        ),
        QuizQuestion(
            id = "egi5_u19_q44",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Kereta saya berangkat pukul 9.35 dan tiba pukul 12.47.",
            hint = "Kedua kata kerja memakai present simple ('leaves', 'arrives').",
            correctAnswer = "My train leaves at 9.35 and arrives at 12.47.",
            acceptedAlternatives = listOf("My train leaves at 9:35 and arrives at 12:47."),
            explanationId = "Jadwal keberangkatan dan kedatangan kereta selalu memakai present simple. Sumber: English Grammar in Use - Fifth Edition, hlm. 39 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 39 & 340",
            vocabTags = listOf("leaves", "arrives", "train")
        ),
        QuizQuestion(
            id = "egi5_u19_q45",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya akan bertemu Ann besok pukul 10.30.",
            hint = "Janji temu pribadi → present continuous ('I'm meeting ...').",
            correctAnswer = "I'm meeting Ann at 10.30 tomorrow.",
            acceptedAlternatives = listOf(
                "I am meeting Ann at 10.30 tomorrow.",
                "I'm meeting Ann tomorrow at 10.30.",
                "I'm meeting Ann tomorrow at 10:30."
            ),
            explanationId = "Janji temu dengan seseorang sudah diatur sebelumnya, jadi gunakan present continuous. Sumber: English Grammar in Use - Fifth Edition, hlm. 38.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 38",
            vocabTags = listOf("meeting", "tomorrow", "arrangement")
        ),

        // --- 15 TRANSLATE EN -> ID ---
        QuizQuestion(
            id = "egi5_u19_q46",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "He is playing tennis on Monday afternoon.",
            hint = "Rencana bermain tenis yang sudah diatur.",
            correctAnswer = "Dia akan bermain tenis pada Senin sore.",
            acceptedAlternatives = listOf(
                "Dia bermain tenis pada Senin sore.",
                "Ia akan bermain tenis Senin sore."
            ),
            explanationId = "Present continuous di sini menyatakan rencana masa depan yang sudah diatur sebelumnya. Sumber: English Grammar in Use - Fifth Edition, hlm. 38.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 38",
            vocabTags = listOf("tennis", "Monday afternoon")
        ),
        QuizQuestion(
            id = "egi5_u19_q47",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "What are you doing on Saturday evening?",
            hint = "'on Saturday evening' = pada Sabtu malam.",
            correctAnswer = "Apa yang akan kamu lakukan pada Sabtu malam?",
            acceptedAlternatives = listOf(
                "Apa yang kamu lakukan Sabtu malam?",
                "Apa rencanamu Sabtu malam?"
            ),
            explanationId = "'What are you doing ... ?' menanyakan rencana masa depan yang sudah diatur. Sumber: English Grammar in Use - Fifth Edition, hlm. 38.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 38",
            vocabTags = listOf("Saturday evening", "doing")
        ),
        QuizQuestion(
            id = "egi5_u19_q48",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I'm going to the cinema.",
            hint = "'cinema' = bioskop.",
            correctAnswer = "Saya akan pergi ke bioskop.",
            acceptedAlternatives = listOf(
                "Saya pergi ke bioskop.",
                "Aku mau pergi ke bioskop."
            ),
            explanationId = "Present continuous 'I'm going' menunjukkan rencana yang sudah diputuskan. Sumber: English Grammar in Use - Fifth Edition, hlm. 38.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 38",
            vocabTags = listOf("cinema", "going")
        ),
        QuizQuestion(
            id = "egi5_u19_q49",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "What are you doing tonight?",
            hint = "'tonight' = malam ini.",
            correctAnswer = "Apa yang akan kamu lakukan malam ini?",
            acceptedAlternatives = listOf(
                "Apa rencanamu malam ini?",
                "Kamu mau melakukan apa malam ini?"
            ),
            explanationId = "Gunakan present continuous (bukan 'will') untuk menanyakan rencana malam ini. Sumber: English Grammar in Use - Fifth Edition, hlm. 38.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 38",
            vocabTags = listOf("tonight", "plans")
        ),
        QuizQuestion(
            id = "egi5_u19_q50",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I'm tired. I'm going to bed now.",
            hint = "'go to bed' = pergi tidur.",
            correctAnswer = "Saya lelah. Saya mau tidur sekarang.",
            acceptedAlternatives = listOf(
                "Saya lelah. Saya akan pergi tidur sekarang.",
                "Aku capek. Aku mau tidur sekarang."
            ),
            explanationId = "Present continuous untuk aksi sesaat sebelum dilakukan dengan 'go'. Sumber: English Grammar in Use - Fifth Edition, hlm. 38.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 38",
            vocabTags = listOf("tired", "go to bed")
        ),
        QuizQuestion(
            id = "egi5_u19_q51",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "My train leaves at 11.30.",
            hint = "'train' = kereta, 'leaves' = berangkat.",
            correctAnswer = "Kereta saya berangkat pukul 11.30.",
            acceptedAlternatives = listOf("Keretaku berangkat jam 11.30."),
            explanationId = "Present simple digunakan untuk jadwal tetap transportasi. Sumber: English Grammar in Use - Fifth Edition, hlm. 38.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 38",
            vocabTags = listOf("train", "leaves")
        ),
        QuizQuestion(
            id = "egi5_u19_q52",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "What time does the film start tonight?",
            hint = "'start' = mulai.",
            correctAnswer = "Jam berapa filmnya mulai malam ini?",
            acceptedAlternatives = listOf(
                "Pukul berapa film itu mulai malam ini?",
                "Jam berapa filmnya dimulai malam ini?"
            ),
            explanationId = "Jadwal bioskop tetap menggunakan present simple. Sumber: English Grammar in Use - Fifth Edition, hlm. 38.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 38",
            vocabTags = listOf("film", "start", "tonight")
        ),
        QuizQuestion(
            id = "egi5_u19_q53",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I start my new job on Monday.",
            hint = "'new job' = pekerjaan baru.",
            correctAnswer = "Saya mulai pekerjaan baru saya hari Senin.",
            acceptedAlternatives = listOf(
                "Saya memulai pekerjaan baru saya pada hari Senin.",
                "Aku mulai kerja baru hari Senin."
            ),
            explanationId = "Jadwal tetap mulai kerja memakai present simple. Sumber: English Grammar in Use - Fifth Edition, hlm. 38.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 38",
            vocabTags = listOf("start", "new job", "Monday")
        ),
        QuizQuestion(
            id = "egi5_u19_q54",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Where are you going?",
            hint = "Pertanyaan tentang tujuan pergi.",
            correctAnswer = "Ke mana kamu akan pergi?",
            acceptedAlternatives = listOf(
                "Kamu mau ke mana?",
                "Ke mana kamu pergi?"
            ),
            explanationId = "Contoh latihan buku menggunakan present continuous untuk aksi pergi. Sumber: English Grammar in Use - Fifth Edition, hlm. 39 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 39 & 340",
            vocabTags = listOf("where", "going")
        ),
        QuizQuestion(
            id = "egi5_u19_q55",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Steve isn't playing football on Saturday.",
            hint = "'isn't playing' = tidak jadi / tidak akan bermain.",
            correctAnswer = "Steve tidak bermain sepak bola pada hari Sabtu.",
            acceptedAlternatives = listOf(
                "Steve tidak akan bermain sepak bola hari Sabtu.",
                "Steve tidak jadi main sepak bola hari Sabtu."
            ),
            explanationId = "Present continuous negatif untuk rencana masa depan yang batal. Sumber: English Grammar in Use - Fifth Edition, hlm. 39 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 39 & 340",
            vocabTags = listOf("football", "Saturday")
        ),
        QuizQuestion(
            id = "egi5_u19_q56",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "What time does it start?",
            hint = "Menanyakan jadwal mulai suatu acara.",
            correctAnswer = "Jam berapa itu mulai?",
            acceptedAlternatives = listOf(
                "Pukul berapa dimulainya?",
                "Jam berapa mulainya?"
            ),
            explanationId = "Pertanyaan jadwal tetap menggunakan present simple 'does it start'. Sumber: English Grammar in Use - Fifth Edition, hlm. 39 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 39 & 340",
            vocabTags = listOf("What time", "start")
        ),
        QuizQuestion(
            id = "egi5_u19_q57",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "When does this term end?",
            hint = "'term' = semester.",
            correctAnswer = "Kapan semester ini berakhir?",
            acceptedAlternatives = listOf("Kapan semester ini selesai?"),
            explanationId = "Jadwal akademik tetap ditanyakan dengan present simple. Sumber: English Grammar in Use - Fifth Edition, hlm. 39 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 39 & 340",
            vocabTags = listOf("term", "end")
        ),
        QuizQuestion(
            id = "egi5_u19_q58",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "It starts four weeks after that.",
            hint = "'four weeks after that' = empat minggu setelah itu.",
            correctAnswer = "Itu mulai empat minggu setelah itu.",
            acceptedAlternatives = listOf(
                "Itu dimulai empat minggu setelah itu.",
                "Semester itu mulai empat minggu setelahnya."
            ),
            explanationId = "Present simple untuk jadwal tetap semester berikutnya. Sumber: English Grammar in Use - Fifth Edition, hlm. 39 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 39 & 340",
            vocabTags = listOf("starts", "four weeks")
        ),
        QuizQuestion(
            id = "egi5_u19_q59",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "My train leaves at 9.35 and arrives at 12.47.",
            hint = "'leaves' = berangkat, 'arrives' = tiba.",
            correctAnswer = "Kereta saya berangkat pukul 9.35 dan tiba pukul 12.47.",
            acceptedAlternatives = listOf("Keretaku berangkat jam 9.35 dan sampai jam 12.47."),
            explanationId = "Jadwal kereta selalu menggunakan present simple. Sumber: English Grammar in Use - Fifth Edition, hlm. 39 & 340.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 39 & 340",
            vocabTags = listOf("leaves", "arrives", "train")
        ),
        QuizQuestion(
            id = "egi5_u19_q60",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 19,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Are you coming with me?",
            hint = "Aksi segera dengan 'come'.",
            correctAnswer = "Apakah kamu ikut dengan saya?",
            acceptedAlternatives = listOf(
                "Apakah kamu akan ikut dengan saya?",
                "Kamu ikut aku?"
            ),
            explanationId = "Kata kerja 'come' dalam present continuous untuk aksi tepat saat berangkat. Sumber: English Grammar in Use - Fifth Edition, hlm. 38.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 38",
            vocabTags = listOf("coming", "with me")
        )
    )
}
