package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 6 — English Grammar in Use (Fifth Edition), hlm. 12–13 & kunci hlm. 337.
 * Past continuous (I was doing).
 * Total: 25 soal (18 Pilihan Ganda + 7 Isian Singkat).
 */
internal object Egi5Unit6Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // 1 (MC)
        QuizQuestion(
            id = "egi5_u6_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Yesterday Karen and Joe played tennis. At 10.30 they ___ tennis.",
            hint = "Mereka sedang berada di tengah-tengah permainan pada pukul 10.30 kemarin.",
            options = listOf("played", "were playing", "was playing", "are playing"),
            correctAnswer = "were playing",
            explanationId = "Past continuous ('was/were + -ing') menyatakan tindakan yang sedang berlangsung pada waktu tertentu di masa lampau. Subjek jamak 'they' memakai 'were playing'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 12",
            vocabTags = listOf("yesterday", "playing", "tennis")
        ),
        // 2 (MC)
        QuizQuestion(
            id = "egi5_u6_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "This time last year I ___ in Hong Kong.",
            hint = "Gunakan Past continuous untuk situasi yang sedang berlangsung pada titik waktu lampau.",
            options = listOf("was living", "lived", "am living", "were living"),
            correctAnswer = "was living",
            explanationId = "Ungkapan 'This time last year' merujuk ke waktu tertentu di masa lampau saat tindakan sedang berlangsung. Untuk subjek 'I', gunakan 'was living'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 12",
            vocabTags = listOf("this time", "last year", "living")
        ),
        // 3 (FIB)
        QuizQuestion(
            id = "egi5_u6_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "What ___ at 10 o'clock last night? (you / do)",
            hint = "Kalimat tanya Past continuous: were + subjek + V-ing.",
            correctAnswer = "were you doing",
            explanationId = "Untuk menanyakan apa yang sedang dilakukan seseorang pada jam tertentu di masa lampau, gunakan Past continuous: 'What were you doing at 10 o'clock last night?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 12",
            vocabTags = listOf("what", "doing", "last night")
        ),
        // 4 (MC)
        QuizQuestion(
            id = "egi5_u6_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "We ___ home when I met Dan.",
            hint = "Tindakan berjalan kaki belum selesai saat bertemu Dan.",
            options = listOf("walked", "are walking", "were walking", "was walking"),
            correctAnswer = "were walking",
            explanationId = "Bandingkan 'I was doing' (sedang berlangsung/belum selesai) vs 'I did' (selesai sepenuhnya). Saat bertemu Dan, kami sedang berada di tengah perjalanan pulang → 'were walking'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 12",
            vocabTags = listOf("walking", "home", "met")
        ),
        // 5 (MC)
        QuizQuestion(
            id = "egi5_u6_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "We ___ home after the party last night. (tindakan selesai seluruhnya)",
            hint = "Gunakan Past simple karena perjalanan pulang sudah selesai sepenuhnya.",
            options = listOf("were walking", "walked", "walk", "was walking"),
            correctAnswer = "walked",
            explanationId = "Untuk menyatakan tindakan yang selesai seluruhnya dari awal sampai akhir ('all the way, completely'), gunakan Past simple: 'We walked home after the party last night.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 12",
            vocabTags = listOf("walked", "party", "last night")
        ),
        // 6 (MC)
        QuizQuestion(
            id = "egi5_u6_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Matt ___ while we were having dinner.",
            hint = "Kejadian singkat yang menyela kejadian lain yang sedang berlangsung memakai Past simple.",
            options = listOf("was phoning", "phoning", "phoned", "phones"),
            correctAnswer = "phoned",
            explanationId = "Ketika kejadian singkat terjadi di tengah aktivitas yang sedang berlangsung, kejadian singkat memakai Past simple ('Matt phoned') dan aktivitas latar memakai Past continuous ('while we were having dinner').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 12",
            vocabTags = listOf("phoned", "while", "dinner")
        ),
        // 7 (FIB)
        QuizQuestion(
            id = "egi5_u6_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "It ___ when I got up this morning. (rain)",
            hint = "Hujan sudah dimulai sebelum bangun dan masih berlangsung saat bangun.",
            correctAnswer = "was raining",
            explanationId = "Gunakan Past continuous 'was raining' karena hujan sedang berlangsung pada saat kejadian singkat 'I got up' terjadi.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 12",
            vocabTags = listOf("raining", "got up", "morning")
        ),
        // 8 (MC)
        QuizQuestion(
            id = "egi5_u6_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I didn't see Sue in town yesterday, because she ___ the other way.",
            hint = "Sedang menoleh/melihat ke arah lain saat itu.",
            options = listOf("looked", "is looking", "were looking", "was looking"),
            correctAnswer = "was looking",
            explanationId = "Pada saat saya berada di dekatnya, Sue sedang melihat ke arah lain ('was looking the other way'). Gunakan Past continuous dengan 'she was + -ing'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 13 & 337",
            vocabTags = listOf("town", "looking", "other way")
        ),
        // 9 (MC)
        QuizQuestion(
            id = "egi5_u6_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I ___ home when a man stepped out into the road.",
            hint = "Aktivitas bersepeda yang sedang berlangsung saat pria itu melangkah ke jalan.",
            options = listOf("was cycling", "cycled", "am cycling", "were cycling"),
            correctAnswer = "was cycling",
            explanationId = "Bersepeda pulang adalah aktivitas yang sedang berlangsung (Past continuous: 'was cycling') ketika disela kejadian singkat 'a man stepped out' (Past simple).",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 13 & 337",
            vocabTags = listOf("cycling", "stepped out", "road")
        ),
        // 10 (MC)
        QuizQuestion(
            id = "egi5_u6_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Sam took a picture of me while I ___.",
            hint = "Negatif Past continuous untuk subjek 'I'.",
            options = listOf("didn't look", "weren't looking", "wasn't looking", "not looking"),
            correctAnswer = "wasn't looking",
            explanationId = "Di tengah situasi saya sedang tidak melihat kamera ('while I wasn't looking'), Sam mengambil foto ('took a picture'). Gunakan negatif Past continuous 'wasn't looking'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 13 & 337",
            vocabTags = listOf("picture", "while", "looking")
        ),
        // 11 (FIB)
        QuizQuestion(
            id = "egi5_u6_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Last night I dropped a plate when I ___ the washing up. (do)",
            hint = "Aktivitas mencuci piring sedang berlangsung saat piring terjatuh.",
            correctAnswer = "was doing",
            explanationId = "Kejadian singkat 'dropped a plate' (Past simple) terjadi di tengah aktivitas mencuci piring yang sedang berlangsung → Past continuous: 'was doing'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 13 & 337",
            vocabTags = listOf("dropped", "plate", "washing up")
        ),
        // 12 (MC)
        QuizQuestion(
            id = "egi5_u6_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I was walking along the road when I saw Dan. So I ___, and we talked.",
            hint = "Kejadian berurutan di masa lampau memakai Past simple.",
            options = listOf("was stopping", "stop", "am stopping", "stopped"),
            correctAnswer = "stopped",
            explanationId = "Melihat Dan, lalu berhenti, lalu mengobrol adalah kejadian yang terjadi berurutan satu demi satu. Untuk kejadian berurutan gunakan Past simple: 'So I stopped, and we talked.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 12",
            vocabTags = listOf("walking", "saw", "stopped", "talked")
        ),
        // 13 (MC)
        QuizQuestion(
            id = "egi5_u6_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "We were good friends. We ___ each other well.",
            hint = "'Know' adalah kata kerja keadaan (stative verb), tidak dipakai dalam -ing.",
            options = listOf("were knowing", "knew", "was knowing", "knowed"),
            correctAnswer = "knew",
            explanationId = "Beberapa kata kerja seperti 'know' dan 'want' tidak lazim dipakai dalam bentuk continuous (-ing). Gunakan Past simple: 'We knew each other well.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 12",
            vocabTags = listOf("friends", "knew", "each other")
        ),
        // 14 (MC)
        QuizQuestion(
            id = "egi5_u6_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I was enjoying the party, but Chris ___ to go home.",
            hint = "'Want' tidak dipakai dalam bentuk Past continuous.",
            options = listOf("was wanting", "wanting", "wanted", "were wanting"),
            correctAnswer = "wanted",
            explanationId = "'Want' adalah kata kerja keadaan (stative verb) yang tidak digunakan dalam bentuk continuous. Jadi katakan 'Chris wanted to go home' (bukan 'was wanting').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 12",
            vocabTags = listOf("enjoying", "party", "wanted")
        ),
        // 15 (FIB)
        QuizQuestion(
            id = "egi5_u6_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "We didn't know what to do, so we ___ nothing. (do)",
            hint = "Bentuk Past simple (irregular verb) dari 'do'.",
            correctAnswer = "did",
            explanationId = "Kalimat ini menyatakan keputusan/tindakan selesai sebagai hasil dari tidak tahu harus berbuat apa (bukan aktivitas sedang berlangsung), sehingga memakai Past simple: 'so we did nothing.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 13 & 337",
            vocabTags = listOf("know", "nothing", "did")
        ),
        // 16 (MC)
        QuizQuestion(
            id = "egi5_u6_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I was walking along the street when suddenly I heard something behind me. Somebody ___ me.",
            hint = "Seseorang sedang mengikuti saya pada saat itu.",
            options = listOf("was following", "followed", "is following", "were following"),
            correctAnswer = "was following",
            explanationId = "Ketika saya mendengar suara di belakang, seseorang sedang dalam proses mengikuti saya → gunakan Past continuous: 'Somebody was following me.' (kata ganti 'somebody' tunggal).",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 13 & 337",
            vocabTags = listOf("suddenly", "heard", "following")
        ),
        // 17 (MC)
        QuizQuestion(
            id = "egi5_u6_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I hurt my back while I ___ in the garden.",
            hint = "Setelah 'while' biasanya berupa aktivitas yang sedang berlangsung.",
            options = listOf("worked", "were working", "was working", "am working"),
            correctAnswer = "was working",
            explanationId = "Kejadian singkat 'hurt my back' (Past simple) terjadi di tengah aktivitas berkebun yang sedang berlangsung → 'while I was working in the garden'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 12",
            vocabTags = listOf("hurt", "back", "while", "working")
        ),
        // 18 (FIB)
        QuizQuestion(
            id = "egi5_u6_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "When Karen arrived, we ___ dinner. We had started eating earlier. (have)",
            hint = "Makan malam sedang berlangsung saat Karen tiba.",
            correctAnswer = "were having",
            explanationId = "Karena kami sudah mulai makan sebelum Karen tiba, aktivitas makan sedang berlangsung saat ia datang → gunakan Past continuous: 'we were having dinner'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 12",
            vocabTags = listOf("arrived", "having dinner")
        ),
        // 19 (MC)
        QuizQuestion(
            id = "egi5_u6_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "What does 'When Karen arrived, we had dinner' mean?",
            hint = "Bandingkan dua Past simple yang terjadi berurutan.",
            options = listOf(
                "Karen arrived, and then we had dinner.",
                "We were already eating before Karen arrived.",
                "Karen left before dinner started.",
                "We didn't have dinner with Karen."
            ),
            correctAnswer = "Karen arrived, and then we had dinner.",
            explanationId = "Jika kedua klausa memakai Past simple ('When Karen arrived, we had dinner'), artinya kejadian terjadi berurutan: Karen tiba terlebih dahulu, baru kemudian kami makan malam.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 12",
            vocabTags = listOf("arrived", "had dinner", "sequence")
        ),
        // 20 (MC)
        QuizQuestion(
            id = "egi5_u6_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The students ___ attention when the teacher explained the rule.",
            hint = "Negatif Past continuous untuk subjek jamak 'the students'.",
            options = listOf("wasn't paying", "weren't paying", "didn't paying", "not paying"),
            correctAnswer = "weren't paying",
            explanationId = "Subjek jamak 'the students' memakai 'were' dalam Past continuous, sehingga bentuk negatifnya adalah 'weren't paying'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 12",
            vocabTags = listOf("students", "attention", "explained")
        ),
        // 21 (MC)
        QuizQuestion(
            id = "egi5_u6_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I saw Tom in the park yesterday. He ___ a black jacket.",
            hint = "Menggambarkan pakaian yang sedang dipakai pada saat itu.",
            options = listOf("wears", "is wearing", "was wearing", "were wearing"),
            correctAnswer = "was wearing",
            explanationId = "Saat melihat Tom kemarin, ia sedang mengenakan jaket hitam. Untuk menggambarkan kondisi yang sedang berlangsung pada titik waktu lampau, gunakan 'was wearing'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 12",
            vocabTags = listOf("park", "wearing", "jacket")
        ),
        // 22 (FIB)
        QuizQuestion(
            id = "egi5_u6_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Sorry for the noise! I ___ you were sleeping. (not / know)",
            hint = "'Know' tidak dipakai continuous; gunakan negatif Past simple.",
            correctAnswer = "didn't know",
            acceptedAlternatives = listOf("did not know"),
            explanationId = "Kata kerja keadaan 'know' tidak dipakai dalam bentuk continuous (-ing). Jadi gunakan negatif Past simple: \"I didn't know you were sleeping.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 12",
            vocabTags = listOf("noise", "know", "sleeping")
        ),
        // 23 (MC)
        QuizQuestion(
            id = "egi5_u6_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I waved to Helen, but she ___.",
            hint = "Pada saat saya melambai, Helen sedang tidak melihat.",
            options = listOf("wasn't looking", "weren't looking", "doesn't look", "isn't looking"),
            correctAnswer = "wasn't looking",
            explanationId = "Kejadian 'I waved' (Past simple) terjadi ketika Helen sedang tidak melihat (Past continuous negatif): 'she wasn't looking'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 12",
            vocabTags = listOf("waved", "looking")
        ),
        // 24 (MC)
        QuizQuestion(
            id = "egi5_u6_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The television was on, but nobody ___ it.",
            hint = "Kata ganti 'nobody' selalu dianggap tunggal.",
            options = listOf("were watching", "watched", "watches", "was watching"),
            correctAnswer = "was watching",
            explanationId = "Menggambarkan situasi yang sedang berlangsung saat TV menyala: gunakan Past continuous. Kata ganti 'nobody' bersifat tunggal sehingga memakai 'was watching'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 12",
            vocabTags = listOf("television", "nobody", "watching")
        ),
        // 25 (FIB)
        QuizQuestion(
            id = "egi5_u6_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 6,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I fell asleep while I ___ the book. (read)",
            hint = "Aktivitas membaca sedang berlangsung ketika saya tertidur.",
            correctAnswer = "was reading",
            explanationId = "Kejadian singkat 'fell asleep' (Past simple) menyela aktivitas membaca buku yang sedang berlangsung → Past continuous: 'while I was reading'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 12",
            vocabTags = listOf("fell asleep", "while", "reading")
        )
    )
}
