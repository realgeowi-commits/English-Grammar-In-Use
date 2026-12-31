package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 123 (Bagian 1) — English Grammar in Use - Fifth Edition, hlm. 246–247 & kunci hlm. 363.
 * in/at/on (position) 1
 * Berisi 15 Pilihan Ganda + 15 Isi Bagian Kosong = 30 soal.
 */
internal object Egi5Unit123Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 15 MULTIPLE CHOICE ---
        QuizQuestion(
            id = "egi5_u123_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Nicola was wearing a silver ring ___ her little finger.",
            hint = "Menempel atau terpasang pada permukaan jari.",
            options = listOf("in", "at", "on", "to"),
            correctAnswer = "on",
            explanationId = "Gunakan 'on' untuk benda yang menempel atau dipakai pada bagian tubuh/permukaan: 'on her little finger'. Sumber: English Grammar in Use - Fifth Edition, hlm. 246–247 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246–247 & 363",
            vocabTags = listOf("on")
        ),
        QuizQuestion(
            id = "egi5_u123_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "There was a security guard standing ___ the entrance.",
            hint = "Titik lokasi spesifik di pintu masuk.",
            options = listOf("in", "on", "at", "by"),
            correctAnswer = "at",
            explanationId = "Gunakan 'at' untuk titik lokasi spesifik seperti 'at the entrance', 'at the door', atau 'at the bus stop'. Sumber: English Grammar in Use - Fifth Edition, hlm. 246–247 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246–247 & 363",
            vocabTags = listOf("at")
        ),
        QuizQuestion(
            id = "egi5_u123_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "You'll find the weather forecast ___ the back page of the newspaper.",
            hint = "Menyebutkan halaman tertentu.",
            options = listOf("in", "at", "on", "for"),
            correctAnswer = "on",
            explanationId = "Gunakan 'on' untuk nomor atau posisi halaman: 'on the back page', 'on page seven'. Sumber: English Grammar in Use - Fifth Edition, hlm. 246–247 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246–247 & 363",
            vocabTags = listOf("on", "page")
        ),
        QuizQuestion(
            id = "egi5_u123_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The headquarters of the company are ___ California.",
            hint = "Area geografis luas (negara bagian).",
            options = listOf("in", "at", "on", "to"),
            correctAnswer = "in",
            explanationId = "Gunakan 'in' untuk area geografis seperti negara, negara bagian, kota, atau desa: 'in California'. Sumber: English Grammar in Use - Fifth Edition, hlm. 246–247 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246–247 & 363",
            vocabTags = listOf("in")
        ),
        QuizQuestion(
            id = "egi5_u123_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I couldn't spend the whole day sitting ___ a desk.",
            hint = "Posisi berada di titik meja kerja.",
            options = listOf("in", "on", "at", "over"),
            correctAnswer = "at",
            explanationId = "Gunakan 'at a desk' untuk menyatakan posisi duduk bekerja di meja. Sumber: English Grammar in Use - Fifth Edition, hlm. 246–247 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246–247 & 363",
            vocabTags = listOf("at a desk")
        ),
        QuizQuestion(
            id = "egi5_u123_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Have you ever slept ___ a tent?",
            hint = "Di dalam ruang tertutup.",
            options = listOf("on", "at", "in", "by"),
            correctAnswer = "in",
            explanationId = "Gunakan 'in' untuk berada di dalam ruang tertutup seperti 'in a tent', 'in a room', 'in a building'. Sumber: English Grammar in Use - Fifth Edition, hlm. 246–247 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246–247 & 363",
            vocabTags = listOf("in a tent")
        ),
        QuizQuestion(
            id = "egi5_u123_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I like that picture hanging ___ the wall ___ the kitchen.",
            hint = "Benda menempel di dinding, berada di dalam ruangan dapur.",
            options = listOf(
                "in ... on",
                "on ... in",
                "at ... in",
                "on ... at"
            ),
            correctAnswer = "on ... in",
            explanationId = "Gunakan 'on the wall' (menempel pada permukaan dinding) dan 'in the kitchen' (di dalam ruang dapur). Sumber: English Grammar in Use - Fifth Edition, hlm. 246–247 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246–247 & 363",
            vocabTags = listOf("on the wall", "in the kitchen")
        ),
        QuizQuestion(
            id = "egi5_u123_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "There is some water ___ the bottle, and a label ___ the bottle.",
            hint = "Isi di dalam botol vs label yang menempel di luar botol.",
            options = listOf(
                "on ... in",
                "in ... on",
                "in ... at",
                "at ... on"
            ),
            correctAnswer = "in ... on",
            explanationId = "Air berada di dalam ruang ('in the bottle'), sedangkan label menempel pada permukaannya ('on the bottle'). Sumber: English Grammar in Use - Fifth Edition, hlm. 246.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246",
            vocabTags = listOf("in", "on")
        ),
        QuizQuestion(
            id = "egi5_u123_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "There is somebody ___ the door, and there is a notice ___ the door.",
            hint = "Orang berdiri dekat pintu vs pengumuman menempel pada pintu.",
            options = listOf(
                "at ... on",
                "on ... at",
                "in ... on",
                "at ... in"
            ),
            correctAnswer = "at ... on",
            explanationId = "Seseorang berdiri di dekat pintu memakai 'at the door', sedangkan kertas pengumuman menempel pada pintu memakai 'on the door'. Sumber: English Grammar in Use - Fifth Edition, hlm. 246.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246",
            vocabTags = listOf("at the door", "on the door")
        ),
        QuizQuestion(
            id = "egi5_u123_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "There were a lot of people ___ the shop. Turn left ___ the shop.",
            hint = "Di dalam toko vs menjadikan toko sebagai titik patokan belok.",
            options = listOf(
                "at ... in",
                "in ... at",
                "on ... at",
                "in ... on"
            ),
            correctAnswer = "in ... at",
            explanationId = "'in the shop' = berada di dalam bangunan toko; 'at the shop' = titik lokasi patokan arah. Sumber: English Grammar in Use - Fifth Edition, hlm. 246.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246",
            vocabTags = listOf("in", "at")
        ),
        QuizQuestion(
            id = "egi5_u123_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "They live in a small house ___ a small island.",
            hint = "Pulau selalu memakai preposisi permukaan.",
            options = listOf("in", "at", "on", "to"),
            correctAnswer = "on",
            explanationId = "Gunakan 'on' untuk pulau: 'on a small island'. Sumber: English Grammar in Use - Fifth Edition, hlm. 246.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246",
            vocabTags = listOf("on an island")
        ),
        QuizQuestion(
            id = "egi5_u123_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Turn right ___ the traffic lights and then go straight ahead.",
            hint = "Titik persimpangan jalan.",
            options = listOf("in", "on", "at", "into"),
            correctAnswer = "at",
            explanationId = "Gunakan 'at' untuk titik persimpangan/lampu lalu lintas: 'at the traffic lights', 'at the roundabout', 'at the next junction'. Sumber: English Grammar in Use - Fifth Edition, hlm. 246.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246",
            vocabTags = listOf("at the traffic lights")
        ),
        QuizQuestion(
            id = "egi5_u123_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Look! There's a fly ___ the ceiling.",
            hint = "Menempel pada permukaan langit-langit.",
            options = listOf("in", "at", "on", "under"),
            correctAnswer = "on",
            explanationId = "Gunakan 'on' untuk permukaan termasuk dinding dan langit-langit: 'on the ceiling'. Sumber: English Grammar in Use - Fifth Edition, hlm. 246.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246",
            vocabTags = listOf("on the ceiling")
        ),
        QuizQuestion(
            id = "egi5_u123_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "It's a lovely day. The children are swimming ___ the sea.",
            hint = "Berada di dalam air.",
            options = listOf("on", "at", "in", "by"),
            correctAnswer = "in",
            explanationId = "Gunakan 'in' untuk berada di dalam air: 'in the pool', 'in the sea', 'in a river'. Sumber: English Grammar in Use - Fifth Edition, hlm. 246.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246",
            vocabTags = listOf("in the sea")
        ),
        QuizQuestion(
            id = "egi5_u123_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Which sentence is CORRECT?",
            hint = "Periksa preposisi untuk titik resepsionis dan permukaan.",
            options = listOf(
                "Please sign in at reception when you arrive.",
                "Please sign in on reception when you arrive.",
                "There's a mark in your nose.",
                "We live at Italy."
            ),
            correctAnswer = "Please sign in at reception when you arrive.",
            explanationId = "Gunakan 'at reception' untuk titik meja resepsionis. Seharusnya 'on your nose' dan 'in Italy'. Sumber: English Grammar in Use - Fifth Edition, hlm. 246.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246",
            vocabTags = listOf("at reception")
        ),

        // --- 15 FILL IN THE BLANK ---
        QuizQuestion(
            id = "egi5_u123_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with in, at, or on: Nicola was wearing a silver ring ___ her little finger.",
            hint = "Terpasang pada permukaan jari.",
            correctAnswer = "on",
            explanationId = "Gunakan 'on her little finger'. Sumber: English Grammar in Use - Fifth Edition, hlm. 246–247 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246–247 & 363",
            vocabTags = listOf("on")
        ),
        QuizQuestion(
            id = "egi5_u123_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with in, at, or on: There was a security guard standing ___ the entrance.",
            hint = "Titik lokasi pintu masuk.",
            correctAnswer = "at",
            explanationId = "Gunakan 'at the entrance'. Sumber: English Grammar in Use - Fifth Edition, hlm. 246–247 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246–247 & 363",
            vocabTags = listOf("at")
        ),
        QuizQuestion(
            id = "egi5_u123_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with in, at, or on: You'll find the weather forecast ___ the back page of the newspaper.",
            hint = "Posisi halaman.",
            correctAnswer = "on",
            explanationId = "Gunakan 'on the back page' untuk halaman. Sumber: English Grammar in Use - Fifth Edition, hlm. 246–247 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246–247 & 363",
            vocabTags = listOf("on")
        ),
        QuizQuestion(
            id = "egi5_u123_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with in, at, or on: The headquarters of the company are ___ California.",
            hint = "Area geografis luas.",
            correctAnswer = "in",
            explanationId = "Gunakan 'in California'. Sumber: English Grammar in Use - Fifth Edition, hlm. 246–247 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246–247 & 363",
            vocabTags = listOf("in")
        ),
        QuizQuestion(
            id = "egi5_u123_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with in, at, or on: I couldn't spend the whole day sitting ___ a desk.",
            hint = "Duduk di meja kerja.",
            correctAnswer = "at",
            explanationId = "Gunakan 'at a desk'. Sumber: English Grammar in Use - Fifth Edition, hlm. 246–247 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246–247 & 363",
            vocabTags = listOf("at")
        ),
        QuizQuestion(
            id = "egi5_u123_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with in, at, or on: Have you ever slept ___ a tent?",
            hint = "Di dalam ruang tertutup.",
            correctAnswer = "in",
            explanationId = "Gunakan 'in a tent'. Sumber: English Grammar in Use - Fifth Edition, hlm. 246–247 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246–247 & 363",
            vocabTags = listOf("in")
        ),
        QuizQuestion(
            id = "egi5_u123_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with in, at, or on: There's a small stain ___ your shirt.",
            hint = "Menempel pada permukaan baju.",
            correctAnswer = "on",
            explanationId = "Gunakan 'on your shirt' untuk noda di permukaan pakaian. Sumber: English Grammar in Use - Fifth Edition, hlm. 246.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246",
            vocabTags = listOf("on")
        ),
        QuizQuestion(
            id = "egi5_u123_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with in, at, or on: She was waiting ___ the bus stop.",
            hint = "Titik pemberhentian bus.",
            correctAnswer = "at",
            explanationId = "Gunakan 'at the bus stop'. Sumber: English Grammar in Use - Fifth Edition, hlm. 246.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246",
            vocabTags = listOf("at")
        ),
        QuizQuestion(
            id = "egi5_u123_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with in, at, or on: I'll meet you ___ the hotel lobby.",
            hint = "Di dalam ruang lobi hotel.",
            correctAnswer = "in",
            explanationId = "Gunakan 'in the hotel lobby' karena membicarakan bagian dalam ruangan. Sumber: English Grammar in Use - Fifth Edition, hlm. 246.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246",
            vocabTags = listOf("in")
        ),
        QuizQuestion(
            id = "egi5_u123_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with in, at, or on: You have to get off ___ the next stop.",
            hint = "Titik perhentian berikutnya.",
            correctAnswer = "at",
            explanationId = "Gunakan 'at the next stop'. Sumber: English Grammar in Use - Fifth Edition, hlm. 246.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246",
            vocabTags = listOf("at")
        ),
        QuizQuestion(
            id = "egi5_u123_q26",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with in, at, or on: Don't sit ___ the grass. It's wet.",
            hint = "Di atas permukaan rumput.",
            correctAnswer = "on",
            explanationId = "Gunakan 'on the grass' (permukaan). Sumber: English Grammar in Use - Fifth Edition, hlm. 246.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246",
            vocabTags = listOf("on")
        ),
        QuizQuestion(
            id = "egi5_u123_q27",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with in, at, or on: What do you have ___ your hand?",
            hint = "Di dalam genggaman tangan.",
            correctAnswer = "in",
            explanationId = "Gunakan 'in your hand' untuk benda yang digenggam di dalam tangan. Sumber: English Grammar in Use - Fifth Edition, hlm. 246.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246",
            vocabTags = listOf("in")
        ),
        QuizQuestion(
            id = "egi5_u123_q28",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with in, at, or on: We stayed ___ a small village in the mountains.",
            hint = "Area geografis (desa).",
            correctAnswer = "in",
            explanationId = "Gunakan 'in a small village' untuk desa/kota. Sumber: English Grammar in Use - Fifth Edition, hlm. 246.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246",
            vocabTags = listOf("in")
        ),
        QuizQuestion(
            id = "egi5_u123_q29",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with in, at, or on: Take the second exit ___ the roundabout.",
            hint = "Titik bundaran jalan.",
            correctAnswer = "at",
            explanationId = "Gunakan 'at the roundabout' untuk bundaran/persimpangan. Sumber: English Grammar in Use - Fifth Edition, hlm. 246.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246",
            vocabTags = listOf("at")
        ),
        QuizQuestion(
            id = "egi5_u123_q30",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 123,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with in, at, or on: Write your answer ___ page seven.",
            hint = "Nomor halaman buku.",
            correctAnswer = "on",
            explanationId = "Gunakan 'on page seven' untuk halaman. Sumber: English Grammar in Use - Fifth Edition, hlm. 246.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 246",
            vocabTags = listOf("on")
        )
    )
}
