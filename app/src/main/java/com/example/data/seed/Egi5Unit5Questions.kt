package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 5 — English Grammar in Use (Fifth Edition), hlm. 10–11 & kunci hlm. 336–337.
 * Past simple (I did).
 * Total: 25 soal (18 Pilihan Ganda + 7 Isian Singkat).
 */
internal object Egi5Unit5Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // 1 (MC)
        QuizQuestion(
            id = "egi5_u5_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Wolfgang Amadeus Mozart ___ from 1756 to 1791.",
            hint = "Kejadian yang sudah selesai sepenuhnya di masa lampau (regular verb).",
            options = listOf("lives", "lived", "was live", "is living"),
            correctAnswer = "lived",
            explanationId = "Untuk menyatakan kejadian atau fakta hidup yang sudah selesai di masa lampau, gunakan Past simple. 'Live' adalah kata kerja beraturan (regular verb), cukup tambahkan -d menjadi 'lived'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 10",
            vocabTags = listOf("lived", "from", "to")
        ),
        // 2 (MC)
        QuizQuestion(
            id = "egi5_u5_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The police ___ me on my way home last night.",
            hint = "Perhatikan ejaan Past simple dari kata kerja beraturan 'stop'.",
            options = listOf("stoped", "stop", "stopped", "stopping"),
            correctAnswer = "stopped",
            explanationId = "Penanda waktu 'last night' menunjukkan Past simple. Pada kata kerja beraturan 'stop' (pola konsonan–vokal–konsonan), huruf konsonan terakhir digandakan sebelum ditambah -ed → 'stopped'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 10",
            vocabTags = listOf("police", "stopped", "last night")
        ),
        // 3 (FIB)
        QuizQuestion(
            id = "egi5_u5_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Laura ___ up at 7 o'clock and had a big breakfast. (get)",
            hint = "Bentuk lampau tidak beraturan (irregular verb / V2) dari 'get'.",
            correctAnswer = "got",
            explanationId = "'Get' adalah kata kerja tidak beraturan (irregular verb) dengan bentuk Past simple 'got'. Rangkaian aktivitas masa lampau Laura memakai V2: 'got up ... and had a big breakfast'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 11 & 336–337",
            vocabTags = listOf("got up", "breakfast", "morning")
        ),
        // 4 (MC)
        QuizQuestion(
            id = "egi5_u5_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "We ___ very hard for the exam last week.",
            hint = "Kata kerja beraturan yang berakhiran konsonan + y.",
            options = listOf("studied", "studyed", "studies", "study"),
            correctAnswer = "studied",
            explanationId = "Kata kerja beraturan yang berakhiran huruf konsonan + 'y' seperti 'study' mengubah 'y' menjadi 'i' lalu ditambah -ed → 'studied'. Penanda waktu 'last week' memastikan konteks lampau.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 10",
            vocabTags = listOf("studied", "exam", "last week")
        ),
        // 5 (MC)
        QuizQuestion(
            id = "egi5_u5_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Mozart ___ more than 600 pieces of music.",
            hint = "Bentuk lampau tidak beraturan (irregular verb) dari 'write'.",
            options = listOf("writed", "written", "write", "wrote"),
            correctAnswer = "wrote",
            explanationId = "'Write' adalah irregular verb: V1 'write' → V2 'wrote' → V3 'written'. Untuk kalimat positif Past simple, gunakan bentuk V2 yaitu 'wrote'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 10",
            vocabTags = listOf("wrote", "pieces", "music")
        ),
        // 6 (FIB)
        QuizQuestion(
            id = "egi5_u5_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "My father ___ me to drive when I was young. (teach)",
            hint = "Bentuk Past simple (irregular verb) dari 'teach'.",
            correctAnswer = "taught",
            explanationId = "'Teach' adalah kata kerja tidak beraturan dengan bentuk lampau 'taught' (bukan 'teached'). Contoh dari buku: 'My father taught me to drive.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 11 & 336–337",
            vocabTags = listOf("taught", "drive", "father")
        ),
        // 7 (MC)
        QuizQuestion(
            id = "egi5_u5_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "We needed money, so we ___ our car.",
            hint = "Bentuk lampau tidak beraturan dari 'sell'.",
            options = listOf("sold", "selled", "sell", "selling"),
            correctAnswer = "sold",
            explanationId = "Kata kerja 'sell' (menjual) bersifat tidak beraturan dengan bentuk Past simple 'sold'. Kalimat ini selaras dengan klausa sebelumnya 'We needed money'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 11 & 336–337",
            vocabTags = listOf("sold", "car", "needed")
        ),
        // 8 (MC)
        QuizQuestion(
            id = "egi5_u5_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Dave ___ down the stairs and hurt his leg.",
            hint = "Bentuk lampau tidak beraturan dari 'fall' (jatuh).",
            options = listOf("falled", "felt", "fallen", "fell"),
            correctAnswer = "fell",
            explanationId = "'Fall' (jatuh) memiliki bentuk Past simple 'fell' (V3: 'fallen'). Hati-hati jangan tertukar dengan 'felt' yang merupakan bentuk lampau dari 'feel' (merasa).",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 11 & 336–337",
            vocabTags = listOf("fell", "stairs", "hurt", "leg")
        ),
        // 9 (MC)
        QuizQuestion(
            id = "egi5_u5_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Joe threw the ball to Sue, who ___ it.",
            hint = "Bentuk lampau tidak beraturan dari 'catch' (menangkap).",
            options = listOf("catched", "caught", "catch", "catching"),
            correctAnswer = "caught",
            explanationId = "'Catch' adalah irregular verb yang berubah menjadi 'caught' di bentuk Past simple. Kalimat ini berpasangan dengan 'threw' (V2 dari 'throw').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 11 & 336–337",
            vocabTags = listOf("threw", "ball", "caught")
        ),
        // 10 (FIB)
        QuizQuestion(
            id = "egi5_u5_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Kate spent a lot of money and bought a dress which ___ £100. (cost)",
            hint = "Bentuk V2 dari 'cost' tidak berubah dari bentuk dasarnya.",
            correctAnswer = "cost",
            explanationId = "'Cost' termasuk irregular verb yang bentuk dasar, Past simple, dan Past participle-nya sama ('cost – cost – cost'), bukan 'costed'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 11 & 336–337",
            vocabTags = listOf("spent", "bought", "dress", "cost")
        ),
        // 11 (MC)
        QuizQuestion(
            id = "egi5_u5_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "It was cold in the room, so I ___ the window.",
            hint = "Sama seperti 'cost' dan 'put', bentuk lampau 'shut' tetap sama.",
            options = listOf("shutted", "shuts", "shut", "was shut"),
            correctAnswer = "shut",
            explanationId = "'Shut' adalah kata kerja tidak beraturan yang tidak berubah pada bentuk lampau ('shut – shut – shut'). Jadi kalimat yang tepat adalah 'I shut the window.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 10",
            vocabTags = listOf("cold", "shut", "window")
        ),
        // 12 (MC)
        QuizQuestion(
            id = "egi5_u5_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I knew Sarah was busy, so I ___ her.",
            hint = "Kalimat negatif Past simple memakai didn't + infinitive (V1).",
            options = listOf("didn't disturbed", "wasn't disturb", "don't disturb", "didn't disturb"),
            correctAnswer = "didn't disturb",
            explanationId = "Untuk membentuk kalimat negatif Past simple, gunakan 'didn't + infinitive (V1)': 'I didn't disturb her.' (jangan tambahkan -ed setelah 'didn't').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 11 & 336–337",
            vocabTags = listOf("knew", "busy", "disturb")
        ),
        // 13 (MC)
        QuizQuestion(
            id = "egi5_u5_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "___ the film last night?",
            hint = "Rumus kalimat tanya Past simple: Did + subjek + V1.",
            options = listOf("Did you enjoy", "Did you enjoyed", "Were you enjoy", "Do you enjoy"),
            correctAnswer = "Did you enjoy",
            explanationId = "Kalimat tanya Past simple untuk kata kerja biasa menggunakan 'Did + subject + infinitive (V1)': 'Did you enjoy it?'. Tidak boleh memakai 'enjoyed' setelah 'did'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 10",
            vocabTags = listOf("enjoy", "film", "last night")
        ),
        // 14 (FIB)
        QuizQuestion(
            id = "egi5_u5_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I went to the shop yesterday, but I ___ anything. (not / buy)",
            hint = "Gunakan didn't + bentuk dasar (V1) dari 'buy'.",
            correctAnswer = "didn't buy",
            acceptedAlternatives = listOf("did not buy"),
            explanationId = "Kalimat negatif Past simple dibentuk dengan 'didn't + infinitive (V1)': 'I didn't buy anything.' (bukan 'didn't bought').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 10",
            vocabTags = listOf("shop", "yesterday", "anything", "buy")
        ),
        // 15 (MC)
        QuizQuestion(
            id = "egi5_u5_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "What ___ at the weekend?",
            hint = "Pola pertanyaan Wh- dalam Past simple: What + did + subjek + V1.",
            options = listOf("you did", "did you did", "did you do", "were you do"),
            correctAnswer = "did you do",
            explanationId = "Pada kalimat tanya Wh- Past simple, kata bantu 'did' mendahului subjek dan diikuti infinitive 'do': 'What did you do at the weekend?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 10",
            vocabTags = listOf("what", "weekend", "do")
        ),
        // 16 (MC)
        QuizQuestion(
            id = "egi5_u5_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I was very tired, so I ___ well last night.",
            hint = "Gunakan bentuk negatif Past simple dari 'sleep'.",
            options = listOf("didn't sleep", "didn't slept", "wasn't sleep", "don't sleep"),
            correctAnswer = "didn't sleep",
            explanationId = "Karena menyatakan tindakan negatif yang sudah berlalu ('last night'), gunakan 'didn't + infinitive (V1)': 'I didn't sleep well.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 11 & 336–337",
            vocabTags = listOf("tired", "sleep", "well", "last night")
        ),
        // 17 (MC)
        QuizQuestion(
            id = "egi5_u5_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "It was hard to carry the bags. They ___ really heavy.",
            hint = "Bentuk lampau 'be' untuk subjek jamak 'they'.",
            options = listOf("was", "were", "are", "did"),
            correctAnswer = "were",
            explanationId = "Bentuk Past simple dari 'be' (am/is/are) adalah 'was/wasn't' untuk I/he/she/it, dan 'were/weren't' untuk we/you/they. Jadi subjek 'They' memakai 'were'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 11 & 336–337",
            vocabTags = listOf("carry", "bags", "heavy")
        ),
        // 18 (FIB)
        QuizQuestion(
            id = "egi5_u5_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "The hotel was cheap, but the room ___ very clean. (not / be)",
            hint = "Gunakan negatif Past simple dari 'be' untuk subjek tunggal 'the room'.",
            correctAnswer = "wasn't",
            acceptedAlternatives = listOf("was not"),
            explanationId = "Subjek 'the room' bersifat tunggal, sehingga bentuk negatif Past simple dari 'be' adalah 'wasn't' (bukan 'didn't be'): 'The room wasn't very clean.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 11 & 336–337",
            vocabTags = listOf("hotel", "room", "clean")
        ),
        // 19 (MC)
        QuizQuestion(
            id = "egi5_u5_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The window was open and a bird ___ into the room.",
            hint = "Bentuk lampau tidak beraturan dari 'fly' (terbang).",
            options = listOf("flied", "flown", "flew", "flies"),
            correctAnswer = "flew",
            explanationId = "'Fly' adalah kata kerja tidak beraturan: V1 'fly' → V2 'flew' → V3 'flown'. Dalam kalimat positif Past simple, gunakan 'flew'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 11 & 336–337",
            vocabTags = listOf("window", "bird", "flew", "room")
        ),
        // 20 (MC)
        QuizQuestion(
            id = "egi5_u5_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Did you ___ out last night?",
            hint = "Setelah 'did' dalam kalimat tanya, kata kerja kembali ke bentuk dasar.",
            options = listOf("went", "gone", "going", "go"),
            correctAnswer = "go",
            explanationId = "Setelah auxiliary 'did', selalu gunakan bentuk dasar kata kerja (infinitive / V1), bukan bentuk lampau 'went'. Maka kalimat yang benar adalah 'Did you go out last night?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 10",
            vocabTags = listOf("go out", "last night")
        ),
        // 21 (FIB)
        QuizQuestion(
            id = "egi5_u5_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Laura was very busy at work, so she ___ lunch. (not / have)",
            hint = "Gunakan negatif Past simple: didn't + infinitive.",
            correctAnswer = "didn't have",
            acceptedAlternatives = listOf("did not have"),
            explanationId = "Bentuk negatif Past simple dari 'have' (dalam arti makan siang) tetap memakai 'didn't + V1': 'she didn't have lunch'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 11 & 336–337",
            vocabTags = listOf("busy", "lunch", "have")
        ),
        // 22 (MC)
        QuizQuestion(
            id = "egi5_u5_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "___ angry because you were late?",
            hint = "Jangan memakai 'did' dalam kalimat tanya dengan 'be' (was/were).",
            options = listOf("Did he be", "Was he", "Were he", "Did he was"),
            correctAnswer = "Was he",
            explanationId = "Kita tidak menggunakan 'did' dalam pertanyaan atau negatif dengan 'was/were'. Subjek tunggal 'he' langsung memakai 'Was he ...?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 10",
            vocabTags = listOf("angry", "late", "was")
        ),
        // 23 (MC)
        QuizQuestion(
            id = "egi5_u5_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I ___ Rose in town a few days ago.",
            hint = "Bentuk lampau tidak beraturan dari 'see' (melihat).",
            options = listOf("see", "seed", "saw", "seen"),
            correctAnswer = "saw",
            explanationId = "Keterangan 'a few days ago' menandakan Past simple. Bentuk V2 dari irregular verb 'see' adalah 'saw' (V3: 'seen').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 10",
            vocabTags = listOf("saw", "town", "days ago")
        ),
        // 24 (MC)
        QuizQuestion(
            id = "egi5_u5_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "She ___ to buy a new coat yesterday.",
            hint = "Kata kerja beraturan yang sudah berakhiran huruf -e cukup ditambah -d.",
            options = listOf("decided", "decideed", "decides", "was decide"),
            correctAnswer = "decided",
            explanationId = "'Decide' adalah kata kerja beraturan yang berakhiran huruf -e, sehingga bentuk Past simple-nya cukup ditambah -d → 'decided'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 10",
            vocabTags = listOf("decided", "coat", "yesterday")
        ),
        // 25 (FIB)
        QuizQuestion(
            id = "egi5_u5_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 5,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "After breakfast, Laura ___ to work. (walk)",
            hint = "Bentuk Past simple (regular verb) dari 'walk'.",
            correctAnswer = "walked",
            explanationId = "'Walk' adalah kata kerja beraturan (regular verb). Tambahkan -ed untuk membentuk Past simple: 'walked'. Ini mengikuti rangkaian kejadian masa lampau Laura di buku.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 11 & 336–337",
            vocabTags = listOf("breakfast", "walked", "work")
        )
    )
}
