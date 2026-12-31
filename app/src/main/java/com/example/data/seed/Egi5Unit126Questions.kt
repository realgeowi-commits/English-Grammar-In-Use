package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 126 (Bagian 1) — English Grammar in Use - Fifth Edition, hlm. 252–253 & kunci hlm. 363.
 * to, at, in and into
 * Berisi 15 Pilihan Ganda + 15 Isi Bagian Kosong = 30 soal.
 */
internal object Egi5Unit126Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 15 MULTIPLE CHOICE ---
        QuizQuestion(
            id = "egi5_u126_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "We left our luggage ___ the station.",
            hint = "Posisi diam di stasiun (bukan arah pergerakan).",
            options = listOf("to", "at", "into", "onto"),
            correctAnswer = "at",
            explanationId = "Gunakan 'at' untuk posisi diam di tempat singgah/bangunan seperti stasiun: 'at the station'. Sumber: English Grammar in Use - Fifth Edition, hlm. 252–253 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252–253 & 363",
            vocabTags = listOf("at")
        ),
        QuizQuestion(
            id = "egi5_u126_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The Amazon flows ___ the Atlantic Ocean.",
            hint = "Arah gerakan masuk ke dalam suatu perairan luas.",
            options = listOf("in", "at", "into", "to"),
            correctAnswer = "into",
            explanationId = "Gunakan 'into' untuk gerakan masuk ke dalam ruang atau perairan: 'flows into the Atlantic Ocean'. Sumber: English Grammar in Use - Fifth Edition, hlm. 252–253 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252–253 & 363",
            vocabTags = listOf("into")
        ),
        QuizQuestion(
            id = "egi5_u126_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Have you ever been ___ Canada?",
            hint = "Menanyakan pengalaman pernah berkunjung ke suatu negara.",
            options = listOf("in", "at", "to", "into"),
            correctAnswer = "to",
            explanationId = "Untuk pengalaman pernah berkunjung, gunakan 'been to + tempat': 'Have you ever been to Canada?'. Sumber: English Grammar in Use - Fifth Edition, hlm. 252–253 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252–253 & 363",
            vocabTags = listOf("been to")
        ),
        QuizQuestion(
            id = "egi5_u126_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Welcome ___ the hotel!",
            hint = "Ungkapan sambutan selalu memakai preposisi yang sama.",
            options = listOf("in", "at", "to", "into"),
            correctAnswer = "to",
            explanationId = "Gunakan 'Welcome to ...': 'Welcome to the hotel!', 'Welcome to our country!'. Sumber: English Grammar in Use - Fifth Edition, hlm. 252–253 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252–253 & 363",
            vocabTags = listOf("welcome to")
        ),
        QuizQuestion(
            id = "egi5_u126_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Marcel has just returned ___ France after two years ___ Brazil.",
            hint = "Bandingkan arah pergerakan kembali vs posisi tinggal.",
            options = listOf(
                "in ... to",
                "to ... in",
                "to ... at",
                "at ... in"
            ),
            correctAnswer = "to ... in",
            explanationId = "Gunakan 'return to' (pergerakan kembali ke negara tujuan) dan 'in Brazil' (posisi berada di negara). Sumber: English Grammar in Use - Fifth Edition, hlm. 252–253 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252–253 & 363",
            vocabTags = listOf("to", "in")
        ),
        QuizQuestion(
            id = "egi5_u126_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "They arrived ___ Barcelona a few days ago.",
            hint = "Kata kerja 'arrive' diikuti nama kota.",
            options = listOf("to", "at", "in", "into"),
            correctAnswer = "in",
            explanationId = "Gunakan 'arrive in' untuk kota atau negara (JANGAN 'arrive to'): 'arrived in Barcelona'. Sumber: English Grammar in Use - Fifth Edition, hlm. 252–253 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252–253 & 363",
            vocabTags = listOf("arrive in")
        ),
        QuizQuestion(
            id = "egi5_u126_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "What time do you usually arrive ___ work?",
            hint = "Kata kerja 'arrive' diikuti bangunan/tempat kerja/acara.",
            options = listOf("to", "in", "at", "into"),
            correctAnswer = "at",
            explanationId = "Gunakan 'arrive at' untuk bangunan, bandara, kantor, atau acara: 'arrive at work'. Sumber: English Grammar in Use - Fifth Edition, hlm. 252–253 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252–253 & 363",
            vocabTags = listOf("arrive at")
        ),
        QuizQuestion(
            id = "egi5_u126_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I got ___ the bus near the library.",
            hint = "Naik kendaraan umum besar (bus, kereta, pesawat).",
            options = listOf("into", "in", "on", "to"),
            correctAnswer = "on",
            explanationId = "Untuk bus, kereta, dan pesawat gunakan 'get on' (naik) dan 'get off' (turun). Sumber: English Grammar in Use - Fifth Edition, hlm. 252–253 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252–253 & 363",
            vocabTags = listOf("get on")
        ),
        QuizQuestion(
            id = "egi5_u126_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I got ___ my car and walked into the shop.",
            hint = "Lawan dari 'get into the car' (keluar dari mobil).",
            options = listOf("off", "out of", "away from", "out"),
            correctAnswer = "out of",
            explanationId = "Untuk keluar dari mobil gunakan 'get out of (my car)'. Untuk bus/kereta gunakan 'get off'. Sumber: English Grammar in Use - Fifth Edition, hlm. 252–253 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252–253 & 363",
            vocabTags = listOf("get out of")
        ),
        QuizQuestion(
            id = "egi5_u126_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I'm tired. I'm going ___ home now.",
            hint = "Aturan khusus untuk 'home' pada kalimat pergerakan.",
            options = listOf("to", "at", "into", "(tanpa preposisi)"),
            correctAnswer = "(tanpa preposisi)",
            explanationId = "Jangan gunakan 'to' sebelum 'home' pada pergerakan: 'go home', 'come home', 'get home', 'arrive home'. Sumber: English Grammar in Use - Fifth Edition, hlm. 252.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252",
            vocabTags = listOf("go home")
        ),
        QuizQuestion(
            id = "egi5_u126_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "What time did you get ___ the hotel last night?",
            hint = "Kata kerja 'get' selalu memakai preposisi yang sama untuk tujuan.",
            options = listOf("at", "in", "to", "into"),
            correctAnswer = "to",
            explanationId = "Gunakan 'get to + tempat' untuk semua tujuan (hotel, kota, pesta): 'get to the hotel'. Sumber: English Grammar in Use - Fifth Edition, hlm. 252.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252",
            vocabTags = listOf("get to")
        ),
        QuizQuestion(
            id = "egi5_u126_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Can you come ___ the party? I'll see you ___ the party.",
            hint = "Pergerakan menuju pesta vs posisi berada di pesta.",
            options = listOf(
                "at ... to",
                "to ... at",
                "in ... at",
                "to ... in"
            ),
            correctAnswer = "to ... at",
            explanationId = "'come to the party' (arah kedatangan) dan 'see you at the party' (posisi di acara). Sumber: English Grammar in Use - Fifth Edition, hlm. 252.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252",
            vocabTags = listOf("to", "at")
        ),
        QuizQuestion(
            id = "egi5_u126_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "He opened the door and walked ___ the room.",
            hint = "Gerakan dari luar masuk ke dalam ruangan.",
            options = listOf("into", "at", "on", "out"),
            correctAnswer = "into",
            explanationId = "Gunakan 'into' untuk gerakan masuk ke dalam suatu ruang: 'walked into the room'. Sumber: English Grammar in Use - Fifth Edition, hlm. 252.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252",
            vocabTags = listOf("into")
        ),
        QuizQuestion(
            id = "egi5_u126_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "They are going ___ France, because their friends live ___ France.",
            hint = "Arah tujuan vs tempat tinggal.",
            options = listOf(
                "in ... to",
                "to ... in",
                "at ... in",
                "to ... at"
            ),
            correctAnswer = "to ... in",
            explanationId = "'go to France' (tujuan perjalanan) vs 'live in France' (posisi tinggal). Sumber: English Grammar in Use - Fifth Edition, hlm. 252.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252",
            vocabTags = listOf("to", "in")
        ),
        QuizQuestion(
            id = "egi5_u126_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Which sentence is INCORRECT?",
            hint = "Cari kalimat yang salah memakai 'arrive to' atau 'to home'.",
            options = listOf(
                "We arrived at the airport early.",
                "We arrived to the airport early.",
                "They arrived in Spain yesterday.",
                "What time did you get home?"
            ),
            correctAnswer = "We arrived to the airport early.",
            explanationId = "Jangan pernah memakai 'arrive to'. Gunakan 'arrive at' (bangunan/acara) atau 'arrive in' (kota/negara). Sumber: English Grammar in Use - Fifth Edition, hlm. 252.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252",
            vocabTags = listOf("arrive at")
        ),

        // --- 15 FILL IN THE BLANK ---
        QuizQuestion(
            id = "egi5_u126_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with to, at, in, or into: We left our luggage ___ the station.",
            hint = "Posisi diam di stasiun.",
            correctAnswer = "at",
            explanationId = "Gunakan 'at the station'. Sumber: English Grammar in Use - Fifth Edition, hlm. 252–253 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252–253 & 363",
            vocabTags = listOf("at")
        ),
        QuizQuestion(
            id = "egi5_u126_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with to, at, in, or into: The Amazon flows ___ the Atlantic Ocean.",
            hint = "Mengalir masuk ke dalam samudra.",
            correctAnswer = "into",
            explanationId = "Gunakan 'into' untuk gerakan masuk ke dalam air/ruang. Sumber: English Grammar in Use - Fifth Edition, hlm. 252–253 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252–253 & 363",
            vocabTags = listOf("into")
        ),
        QuizQuestion(
            id = "egi5_u126_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with to, at, in, or into: Have you ever been ___ Canada?",
            hint = "Pengalaman berkunjung.",
            correctAnswer = "to",
            explanationId = "Gunakan 'been to Canada'. Sumber: English Grammar in Use - Fifth Edition, hlm. 252–253 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252–253 & 363",
            vocabTags = listOf("been to")
        ),
        QuizQuestion(
            id = "egi5_u126_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with to, at, in, or into: Welcome ___ the hotel!",
            hint = "Sambutan ke suatu tempat.",
            correctAnswer = "to",
            explanationId = "Gunakan 'Welcome to ...'. Sumber: English Grammar in Use - Fifth Edition, hlm. 252–253 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252–253 & 363",
            vocabTags = listOf("welcome to")
        ),
        QuizQuestion(
            id = "egi5_u126_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with to, at, in, or into: Marcel has just returned ___ France.",
            hint = "Arah tujuan kembali.",
            correctAnswer = "to",
            explanationId = "Gunakan 'return to France'. Sumber: English Grammar in Use - Fifth Edition, hlm. 252–253 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252–253 & 363",
            vocabTags = listOf("return to")
        ),
        QuizQuestion(
            id = "egi5_u126_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with to, at, in, or into: They arrived ___ Barcelona a few days ago.",
            hint = "Arrive + nama kota.",
            correctAnswer = "in",
            explanationId = "Gunakan 'arrive in' untuk kota atau negara. Sumber: English Grammar in Use - Fifth Edition, hlm. 252–253 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252–253 & 363",
            vocabTags = listOf("arrive in")
        ),
        QuizQuestion(
            id = "egi5_u126_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with to, at, in, or into: What time do you usually arrive ___ work?",
            hint = "Arrive + tempat kerja/bangunan.",
            correctAnswer = "at",
            explanationId = "Gunakan 'arrive at work'. Sumber: English Grammar in Use - Fifth Edition, hlm. 252–253 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252–253 & 363",
            vocabTags = listOf("arrive at")
        ),
        QuizQuestion(
            id = "egi5_u126_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with one preposition: We're going on a trip ___ Paris next month.",
            hint = "Perjalanan menuju tujuan.",
            correctAnswer = "to",
            explanationId = "Gunakan 'a trip to Paris'. Sumber: English Grammar in Use - Fifth Edition, hlm. 252.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252",
            vocabTags = listOf("trip to")
        ),
        QuizQuestion(
            id = "egi5_u126_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with one preposition: When did you get ___ the party?",
            hint = "Kata kerja 'get' untuk mencapai tujuan.",
            correctAnswer = "to",
            explanationId = "Gunakan 'get to the party'. Sumber: English Grammar in Use - Fifth Edition, hlm. 252.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252",
            vocabTags = listOf("get to")
        ),
        QuizQuestion(
            id = "egi5_u126_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with 'on' or 'into': I got ___ the bus and sat by the window.",
            hint = "Naik bus/kereta/pesawat.",
            correctAnswer = "on",
            explanationId = "Gunakan 'get on the bus'. Sumber: English Grammar in Use - Fifth Edition, hlm. 252–253 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252–253 & 363",
            vocabTags = listOf("get on")
        ),
        QuizQuestion(
            id = "egi5_u126_q26",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with 'out of' or 'off': I got ___ my car.",
            hint = "Keluar dari mobil.",
            correctAnswer = "out of",
            explanationId = "Gunakan 'get out of' untuk mobil. Sumber: English Grammar in Use - Fifth Edition, hlm. 252–253 & 363.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252–253 & 363",
            vocabTags = listOf("get out of")
        ),
        QuizQuestion(
            id = "egi5_u126_q27",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with one preposition: After the accident, he was taken ___ hospital.",
            hint = "Arah tujuan dibawa ke rumah sakit.",
            correctAnswer = "to",
            explanationId = "Gunakan 'be taken to hospital'. Sumber: English Grammar in Use - Fifth Edition, hlm. 252.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252",
            vocabTags = listOf("to hospital")
        ),
        QuizQuestion(
            id = "egi5_u126_q28",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with one preposition: She's on her way ___ the airport.",
            hint = "Dalam perjalanan menuju suatu tempat.",
            correctAnswer = "to",
            explanationId = "Gunakan 'on my way to ...' (kecuali 'home': 'on the way home'). Sumber: English Grammar in Use - Fifth Edition, hlm. 252.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252",
            vocabTags = listOf("on my way to")
        ),
        QuizQuestion(
            id = "egi5_u126_q29",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with 'into' or 'in': Quick! Get ___ the car before it starts raining.",
            hint = "Gerakan masuk ke dalam mobil.",
            correctAnswer = "into",
            acceptedAlternatives = listOf("in"),
            explanationId = "Gunakan 'get into (atau in) the car'. Sumber: English Grammar in Use - Fifth Edition, hlm. 252.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252",
            vocabTags = listOf("get into")
        ),
        QuizQuestion(
            id = "egi5_u126_q30",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 126,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with 'in' or 'at': What time did you arrive ___ the hotel?",
            hint = "Arrive + bangunan.",
            correctAnswer = "at",
            explanationId = "Gunakan 'arrive at the hotel'. Sumber: English Grammar in Use - Fifth Edition, hlm. 252.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 252",
            vocabTags = listOf("arrive at")
        )
    )
}
