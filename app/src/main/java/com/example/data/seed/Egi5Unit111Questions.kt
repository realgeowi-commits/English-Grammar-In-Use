package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 111 (Bagian 1) — English Grammar in Use - Fifth Edition, hlm. 222–223 & kunci hlm. 360.
 * still / any more / yet / already
 * Berisi 15 Pilihan Ganda + 15 Isi Bagian Kosong = 30 soal.
 */
internal object Egi5Unit111Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 15 MULTIPLE CHOICE ---
        QuizQuestion(
            id = "egi5_u111_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "It's ten o'clock and Joe is ___ in bed.",
            hint = "Gunakan kata untuk situasi yang masih berlanjut dan belum berhenti.",
            options = listOf("yet", "still", "any more", "already"),
            correctAnswer = "still",
            explanationId = "Gunakan 'still' di tengah kalimat (setelah to be 'is') untuk situasi yang masih berlangsung: 'Joe is still in bed.' Sumber: English Grammar in Use - Fifth Edition, hlm. 222.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 222",
            vocabTags = listOf("still")
        ),
        QuizQuestion(
            id = "egi5_u111_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "Untuk 'tidak lagi', gunakan 'no longer' di tengah kalimat (BUKAN 'no more').",
            options = listOf(
                "Lucy no more works here.",
                "Lucy no longer works here.",
                "Lucy works no longer here.",
                "Lucy doesn't work here no longer."
            ),
            correctAnswer = "Lucy no longer works here.",
            explanationId = "Untuk makna 'tidak lagi' di tengah kalimat, gunakan 'no longer' sebelum kata kerja 1 kata: 'Lucy no longer works here.' Jangan gunakan 'no more' di tengah kalimat. Sumber: English Grammar in Use - Fifth Edition, hlm. 222.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 222",
            vocabTags = listOf("no longer")
        ),
        QuizQuestion(
            id = "egi5_u111_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Sally ___ works here, but Lucy doesn't work here ___.",
            hint = "Bandingkan 'masih' (tengah kalimat) dan 'tidak lagi' (akhir kalimat negatif).",
            options = listOf(
                "already ... yet",
                "still ... any more",
                "yet ... still",
                "still ... already"
            ),
            correctAnswer = "still ... any more",
            explanationId = "'still' berarti masih berlangsung, sedangkan 'not ... any more' di akhir kalimat berarti tidak lagi. Sumber: English Grammar in Use - Fifth Edition, hlm. 222.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 222",
            vocabTags = listOf("still", "any more")
        ),
        QuizQuestion(
            id = "egi5_u111_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "It's 10 o'clock and Joe isn't here ___.",
            hint = "Gunakan kata untuk 'sampai sekarang / belum' di akhir kalimat negatif.",
            options = listOf("still", "already", "yet", "any longer"),
            correctAnswer = "yet",
            explanationId = "Dalam kalimat negatif, 'yet' diletakkan di akhir kalimat untuk makna 'belum / sampai sekarang': 'Joe isn't here yet.' Sumber: English Grammar in Use - Fifth Edition, hlm. 222.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 222",
            vocabTags = listOf("yet")
        ),
        QuizQuestion(
            id = "egi5_u111_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Which sentence expresses stronger impatience or surprise?",
            hint = "Pola 'still ... not' lebih kuat daripada 'not ... yet'.",
            options = listOf(
                "He hasn't replied yet.",
                "He still hasn't replied.",
                "He has replied already.",
                "He doesn't reply any more."
            ),
            correctAnswer = "He still hasn't replied.",
            explanationId = "Bentuk 'still ... not' ('He still hasn't replied') menunjukkan rasa tidak sabar atau heran yang lebih kuat dibandingkan 'not ... yet'. Sumber: English Grammar in Use - Fifth Edition, hlm. 222.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 222",
            vocabTags = listOf("still hasn't")
        ),
        QuizQuestion(
            id = "egi5_u111_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "'What time is Sue leaving?' 'She has ___ left.'",
            hint = "Dia sudah pergi lebih cepat dari yang diperkirakan.",
            options = listOf("yet", "still", "already", "any more"),
            correctAnswer = "already",
            explanationId = "'already' digunakan untuk menyatakan sesuatu terjadi lebih cepat dari perkiraan: 'She has already left.' Sumber: English Grammar in Use - Fifth Edition, hlm. 222.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 222",
            vocabTags = listOf("already")
        ),
        QuizQuestion(
            id = "egi5_u111_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Shall I tell Joe or does he ___ know?",
            hint = "Gunakan kata untuk 'sudah' di tengah kalimat sebelum kata kerja 'know'.",
            options = listOf("yet", "any more", "already", "no longer"),
            correctAnswer = "already",
            explanationId = "'already' dapat dipakai dalam kalimat tanya ketika kita menduga sesuatu sudah terjadi/diketahui: 'does he already know?'. Sumber: English Grammar in Use - Fifth Edition, hlm. 222.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 222",
            vocabTags = listOf("already")
        ),
        QuizQuestion(
            id = "egi5_u111_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Have you decided what to do ___?",
            hint = "Kalimat tanya tentang apakah sesuatu sudah terjadi sampai sekarang (di akhir kalimat).",
            options = listOf("still", "yet", "any longer", "no longer"),
            correctAnswer = "yet",
            explanationId = "'yet' diletakkan di akhir kalimat tanya untuk menanyakan apakah suatu tindakan sudah selesai sampai sekarang. Sumber: English Grammar in Use - Fifth Edition, hlm. 222.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 222",
            vocabTags = listOf("yet")
        ),
        QuizQuestion(
            id = "egi5_u111_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "He has everything he needs, but he's ___ unhappy.",
            hint = "Di sini kata tersebut bermakna 'meskipun demikian / tetap saja'.",
            options = listOf("yet", "already", "still", "any more"),
            correctAnswer = "still",
            explanationId = "'still' juga bisa bermakna 'meskipun demikian / tetap': 'he's still unhappy.' Sumber: English Grammar in Use - Fifth Edition, hlm. 222.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 222",
            vocabTags = listOf("still")
        ),
        QuizQuestion(
            id = "egi5_u111_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Which sentence has the SAME meaning as 'It's still raining'?",
            hint = "Masih hujan berarti hujannya belum berhenti.",
            options = listOf(
                "It doesn't rain any more.",
                "It hasn't stopped raining yet.",
                "It has already stopped raining.",
                "It no longer rains."
            ),
            correctAnswer = "It hasn't stopped raining yet.",
            explanationId = "'It's still raining' (masih hujan) memiliki makna yang sama dengan 'It hasn't stopped raining yet' (hujannya belum berhenti). Sumber: English Grammar in Use - Fifth Edition, hlm. 223 & 360.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 223 & 360",
            vocabTags = listOf("still", "yet")
        ),
        QuizQuestion(
            id = "egi5_u111_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I was hungry earlier, but I don't feel hungry ___.",
            hint = "Situasi berubah: sekarang sudah tidak lapar lagi.",
            options = listOf("still", "yet", "already", "any more"),
            correctAnswer = "any more",
            explanationId = "Untuk perubahan situasi menjadi tidak lagi berlaku, gunakan 'not ... any more' (atau 'any longer') di akhir kalimat. Sumber: English Grammar in Use - Fifth Edition, hlm. 223 & 360.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 223 & 360",
            vocabTags = listOf("any more")
        ),
        QuizQuestion(
            id = "egi5_u111_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "There's no need to introduce me to Joe. We've ___ met.",
            hint = "Kami sudah pernah bertemu sebelumnya.",
            options = listOf("yet", "still", "already", "any longer"),
            correctAnswer = "already",
            explanationId = "'already' menunjukkan peristiwa sudah terjadi sebelum saat ini: 'We've already met.' Sumber: English Grammar in Use - Fifth Edition, hlm. 223 & 360.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 223 & 360",
            vocabTags = listOf("already")
        ),
        QuizQuestion(
            id = "egi5_u111_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I'm hungry. Is dinner ready ___?",
            hint = "Menanyakan apakah makan malam sudah siap sampai sekarang.",
            options = listOf("still", "already", "yet", "any more"),
            correctAnswer = "yet",
            explanationId = "Gunakan 'yet' di akhir pertanyaan tentang sesuatu yang sedang ditunggu: 'Is dinner ready yet?' Sumber: English Grammar in Use - Fifth Edition, hlm. 223 & 360.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 223 & 360",
            vocabTags = listOf("yet")
        ),
        QuizQuestion(
            id = "egi5_u111_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "When I went to bed, Chris was ___ working.",
            hint = "Posisi di antara 'was' dan 'working' untuk tindakan yang masih berlangsung.",
            options = listOf("yet", "any more", "still", "no longer"),
            correctAnswer = "still",
            explanationId = "'still' diletakkan setelah auxiliary pertama ('was') untuk kegiatan yang belum berhenti: 'Chris was still working.' Sumber: English Grammar in Use - Fifth Edition, hlm. 222.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 222",
            vocabTags = listOf("still")
        ),
        QuizQuestion(
            id = "egi5_u111_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the CORRECT sentence:",
            hint = "'Do you still want ...?' adalah urutan yang tepat untuk kalimat tanya.",
            options = listOf(
                "Do you want still to go away?",
                "Do you still want to go away?",
                "Do still you want to go away?",
                "Do you want to go away still?"
            ),
            correctAnswer = "Do you still want to go away?",
            explanationId = "Dalam kalimat tanya, 'still' diletakkan setelah subjek dan sebelum kata kerja utama: 'Do you still want to go away?' Sumber: English Grammar in Use - Fifth Edition, hlm. 222.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 222",
            vocabTags = listOf("still")
        ),

        // --- 15 FILL IN THE BLANK ---
        QuizQuestion(
            id = "egi5_u111_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with still, yet, already, or any more: It's ten o'clock and Joe is ___ in bed.",
            hint = "Situasi masih berlangsung sejak tadi.",
            correctAnswer = "still",
            explanationId = "'still' menyatakan sesuatu masih berlangsung sampai sekarang. Sumber: English Grammar in Use - Fifth Edition, hlm. 222.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 222",
            vocabTags = listOf("still")
        ),
        QuizQuestion(
            id = "egi5_u111_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with still, yet, already, or any more: Lucy doesn't work here ___.",
            hint = "Akhir kalimat negatif bermakna 'tidak lagi'.",
            correctAnswer = "any more",
            acceptedAlternatives = listOf("any longer", "anymore"),
            explanationId = "Gunakan 'not ... any more' atau 'not ... any longer' di akhir kalimat untuk makna 'tidak lagi'. Sumber: English Grammar in Use - Fifth Edition, hlm. 222.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 222",
            vocabTags = listOf("any more")
        ),
        QuizQuestion(
            id = "egi5_u111_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete the sentence (two words): Lucy ___ works here. (= Lucy doesn't work here any more.)",
            hint = "Bentuk 'tidak lagi' di tengah kalimat (BUKAN 'no more').",
            correctAnswer = "no longer",
            explanationId = "'no longer' dipakai di tengah kalimat bersama kata kerja positif untuk menggantikan 'not ... any more'. Sumber: English Grammar in Use - Fifth Edition, hlm. 222.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 222",
            vocabTags = listOf("no longer")
        ),
        QuizQuestion(
            id = "egi5_u111_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with still, yet, already, or any more: Has it stopped raining ___?",
            hint = "Akhir kalimat tanya untuk hal yang ditunggu sampai sekarang.",
            correctAnswer = "yet",
            explanationId = "'yet' diletakkan di akhir kalimat tanya: 'Has it stopped raining yet?' Sumber: English Grammar in Use - Fifth Edition, hlm. 222.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 222",
            vocabTags = listOf("yet")
        ),
        QuizQuestion(
            id = "egi5_u111_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with still, yet, already, or any more: She has ___ left, even before I arrived.",
            hint = "Bermakna 'sudah', lebih cepat dari perkiraan.",
            correctAnswer = "already",
            explanationId = "'already' menunjukkan sesuatu terjadi lebih cepat dari dugaan: 'She has already left.' Sumber: English Grammar in Use - Fifth Edition, hlm. 222.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 222",
            vocabTags = listOf("already")
        ),
        QuizQuestion(
            id = "egi5_u111_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with still, yet, already, or any more: He ___ travels a lot. (He hasn't stopped.)",
            hint = "Masih sering bepergian.",
            correctAnswer = "still",
            explanationId = "Letakkan 'still' sebelum kata kerja 1 kata 'travels': 'He still travels a lot.' Sumber: English Grammar in Use - Fifth Edition, hlm. 223 & 360.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 223 & 360",
            vocabTags = listOf("still")
        ),
        QuizQuestion(
            id = "egi5_u111_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete the sentence: He doesn't work in a shop ___.",
            hint = "Dua kata di akhir kalimat negatif = tidak lagi.",
            correctAnswer = "any more",
            acceptedAlternatives = listOf("any longer", "anymore"),
            explanationId = "Untuk situasi yang sudah berhenti, gunakan 'not ... any more' di akhir kalimat. Sumber: English Grammar in Use - Fifth Edition, hlm. 223 & 360.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 223 & 360",
            vocabTags = listOf("any more")
        ),
        QuizQuestion(
            id = "egi5_u111_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with two words: He ___ writes poems. (= He used to, but not now.)",
            hint = "Bentuk tengah kalimat pengganti 'not ... any more'.",
            correctAnswer = "no longer",
            explanationId = "'no longer' diletakkan sebelum kata kerja 1 kata 'writes': 'He no longer writes poems.' Sumber: English Grammar in Use - Fifth Edition, hlm. 223 & 360.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 223 & 360",
            vocabTags = listOf("no longer")
        ),
        QuizQuestion(
            id = "egi5_u111_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with still, yet, already, or any more: I sent him an invitation weeks ago and he ___ hasn't replied.",
            hint = "Menunjukkan rasa tidak sabar/heran sebelum bentuk negatif.",
            correctAnswer = "still",
            explanationId = "'still ... not' menunjukkan rasa heran atau tidak sabar yang lebih kuat daripada 'not ... yet'. Sumber: English Grammar in Use - Fifth Edition, hlm. 222.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 222",
            vocabTags = listOf("still")
        ),
        QuizQuestion(
            id = "egi5_u111_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with still, yet, already, or any more: Have you decided what to do ___?",
            hint = "Akhir kalimat tanya = sudah sampai sekarang?",
            correctAnswer = "yet",
            explanationId = "Gunakan 'yet' di akhir pertanyaan: 'Have you decided what to do yet?' Sumber: English Grammar in Use - Fifth Edition, hlm. 222.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 222",
            vocabTags = listOf("yet")
        ),
        QuizQuestion(
            id = "egi5_u111_q26",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with still, yet, already, or any more: I'm hungry. Is dinner ready ___?",
            hint = "Akhir pertanyaan tentang makanan yang ditunggu.",
            correctAnswer = "yet",
            explanationId = "'yet' dipakai pada kalimat tanya untuk menanyakan apakah sesuatu yang diharapkan sudah siap. Sumber: English Grammar in Use - Fifth Edition, hlm. 223 & 360.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 223 & 360",
            vocabTags = listOf("yet")
        ),
        QuizQuestion(
            id = "egi5_u111_q27",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with still, yet, already, or any more: I was hungry earlier, but I don't feel hungry ___.",
            hint = "Sekarang sudah tidak lapar lagi.",
            correctAnswer = "any more",
            acceptedAlternatives = listOf("any longer", "anymore"),
            explanationId = "'not ... any more' di akhir kalimat menunjukkan perasaan lapar itu sudah tidak ada lagi. Sumber: English Grammar in Use - Fifth Edition, hlm. 223 & 360.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 223 & 360",
            vocabTags = listOf("any more")
        ),
        QuizQuestion(
            id = "egi5_u111_q28",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with still, yet, already, or any more: There's no need to introduce me to Joe. We've ___ met.",
            hint = "Sudah pernah bertemu sebelumnya.",
            correctAnswer = "already",
            explanationId = "'already' digunakan setelah 'have' untuk menyatakan hal yang sudah terjadi: 'We've already met.' Sumber: English Grammar in Use - Fifth Edition, hlm. 223 & 360.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 223 & 360",
            vocabTags = listOf("already")
        ),
        QuizQuestion(
            id = "egi5_u111_q29",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with still, yet, already, or any more: Shall I tell Joe or does he ___ know?",
            hint = "Apakah dia sudah tahu?",
            correctAnswer = "already",
            explanationId = "'already' diletakkan sebelum 'know' dalam pertanyaan untuk makna 'sudah'. Sumber: English Grammar in Use - Fifth Edition, hlm. 222.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 222",
            vocabTags = listOf("already")
        ),
        QuizQuestion(
            id = "egi5_u111_q30",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 111,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with still, yet, already, or any more: It's still raining. It hasn't stopped raining ___.",
            hint = "Kalimat negatif yang setara dengan 'still raining'.",
            correctAnswer = "yet",
            explanationId = "'still raining' berarti 'hasn't stopped raining yet'. Sumber: English Grammar in Use - Fifth Edition, hlm. 223 & 360.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 223 & 360",
            vocabTags = listOf("yet")
        )
    )
}
