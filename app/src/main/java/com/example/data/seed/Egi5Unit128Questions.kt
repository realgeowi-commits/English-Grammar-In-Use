package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 128 (Bagian 1) — English Grammar in Use - Fifth Edition, hlm. 256–257 & kunci hlm. 364.
 * by
 * Berisi 15 Pilihan Ganda + 15 Isi Bagian Kosong = 30 soal.
 */
internal object Egi5Unit128Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 15 MULTIPLE CHOICE ---
        QuizQuestion(
            id = "egi5_u128_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I took your umbrella ___ mistake.",
            hint = "Ketidaksengajaan selalu memakai preposisi apa (tanpa a/the)?",
            options = listOf("by", "on", "in", "with"),
            correctAnswer = "by",
            explanationId = "Gunakan 'by mistake', 'by accident', dan 'by chance' (tanpa 'a'/'the') sebagai lawan dari 'on purpose'. Sumber: English Grammar in Use - Fifth Edition, hlm. 256–257 & 364.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256–257 & 364",
            vocabTags = listOf("by mistake")
        ),
        QuizQuestion(
            id = "egi5_u128_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Some things happen ___ chance.",
            hint = "Ungkapan tetap: 'secara kebetulan'.",
            options = listOf("in", "on", "by", "at"),
            correctAnswer = "by",
            explanationId = "Gunakan 'by chance' (= secara kebetulan). Sumber: English Grammar in Use - Fifth Edition, hlm. 256–257 & 364.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256–257 & 364",
            vocabTags = listOf("by chance")
        ),
        QuizQuestion(
            id = "egi5_u128_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Jess usually goes to work ___ bus, and this morning she was ___ the bus.",
            hint = "Moda transportasi tanpa 'the' vs dengan 'the'.",
            options = listOf(
                "by ... by",
                "by ... on",
                "on ... by",
                "in ... on"
            ),
            correctAnswer = "by ... on",
            explanationId = "Tanpa kata penentu gunakan 'by bus'; jika ada kata penentu ('the bus'), gunakan 'on the bus' (bukan 'by the bus'). Sumber: English Grammar in Use - Fifth Edition, hlm. 256–257 & 364.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256–257 & 364",
            vocabTags = listOf("by bus", "on the bus")
        ),
        QuizQuestion(
            id = "egi5_u128_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Did you come here ___ Sarah's car or yours?",
            hint = "Ada kata penentu kepemilikan ('Sarah's') sebelum 'car'.",
            options = listOf("by", "in", "on", "with"),
            correctAnswer = "in",
            explanationId = "JANGAN pakai 'by' jika ada kata penentu (my, the, a, Sarah's). Untuk mobil gunakan 'in': 'in Sarah's car'. Sumber: English Grammar in Use - Fifth Edition, hlm. 256–257 & 364.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256–257 & 364",
            vocabTags = listOf("in")
        ),
        QuizQuestion(
            id = "egi5_u128_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "He goes everywhere ___ bike or ___ foot.",
            hint = "Pengecualian untuk berjalan kaki.",
            options = listOf(
                "by ... by",
                "by ... on",
                "on ... by",
                "with ... on"
            ),
            correctAnswer = "by ... on",
            explanationId = "Gunakan 'by bike' tetapi 'on foot' (= berjalan kaki). Sumber: English Grammar in Use - Fifth Edition, hlm. 256–257 & 364.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256–257 & 364",
            vocabTags = listOf("by bike", "on foot")
        ),
        QuizQuestion(
            id = "egi5_u128_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "We managed to put the fire out ___ a fire extinguisher.",
            hint = "Alat yang dipakai untuk memadamkan api (bukan pelaku).",
            options = listOf("by", "with", "on", "in"),
            correctAnswer = "with",
            explanationId = "Bandingkan 'by' (pelaku) vs 'with' (alat): 'put the fire out with a fire extinguisher'. Sumber: English Grammar in Use - Fifth Edition, hlm. 256–257 & 364.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256–257 & 364",
            vocabTags = listOf("with")
        ),
        QuizQuestion(
            id = "egi5_u128_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Helen won the election ___ two votes.",
            hint = "Menyatakan selisih jumlah suara.",
            options = listOf("with", "in", "by", "at"),
            correctAnswer = "by",
            explanationId = "Gunakan 'by' untuk menyatakan selisih jumlah, suara, persentase, atau jarak: 'by two votes'. Sumber: English Grammar in Use - Fifth Edition, hlm. 256–257 & 364.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256–257 & 364",
            vocabTags = listOf("by")
        ),
        QuizQuestion(
            id = "egi5_u128_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The door must have been opened ___ somebody ___ a key.",
            hint = "Pelaku (somebody) diikuti alat (a key).",
            options = listOf(
                "with ... by",
                "by ... with",
                "by ... by",
                "with ... with"
            ),
            correctAnswer = "by ... with",
            explanationId = "Gunakan 'by' untuk pelaku ('by somebody') dan 'with' untuk alat ('with a key'). Sumber: English Grammar in Use - Fifth Edition, hlm. 256.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256",
            vocabTags = listOf("by", "with")
        ),
        QuizQuestion(
            id = "egi5_u128_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Clare's salary has increased ___ ten per cent.",
            hint = "Menyatakan besaran kenaikan/selisih persentase.",
            options = listOf("with", "in", "by", "to"),
            correctAnswer = "by",
            explanationId = "Gunakan 'by' untuk selisih jumlah/ukuran: 'increased by ten per cent'. Sumber: English Grammar in Use - Fifth Edition, hlm. 256.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256",
            vocabTags = listOf("by")
        ),
        QuizQuestion(
            id = "egi5_u128_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The light switch is ___ the door. Come and sit ___ me.",
            hint = "Makna 'di sebelah' / 'next to'.",
            options = listOf("by", "on", "in", "with"),
            correctAnswer = "by",
            explanationId = "'by' juga berarti 'di sebelah / di dekat' (next to / beside): 'by the door', 'sit by me'. Sumber: English Grammar in Use - Fifth Edition, hlm. 256.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256",
            vocabTags = listOf("by")
        ),
        QuizQuestion(
            id = "egi5_u128_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Can I pay ___ card or do I have to pay ___ cash?",
            hint = "Bandingkan pembayaran kartu vs uang tunai.",
            options = listOf(
                "by ... by",
                "by ... in",
                "in ... by",
                "with ... by"
            ),
            correctAnswer = "by ... in",
            explanationId = "Gunakan 'pay by card / by cheque', tetapi pengecualian untuk tunai adalah 'pay cash / pay in cash'. Sumber: English Grammar in Use - Fifth Edition, hlm. 256.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256",
            vocabTags = listOf("by card", "in cash")
        ),
        QuizQuestion(
            id = "egi5_u128_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Have you ever seen a painting ___ Rembrandt?",
            hint = "Menyebutkan pencipta karya seni/sastra.",
            options = listOf("of", "with", "by", "from"),
            correctAnswer = "by",
            explanationId = "Gunakan 'by' untuk pencipta karya: 'a play by Shakespeare', 'a painting by Rembrandt'. Sumber: English Grammar in Use - Fifth Edition, hlm. 256.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256",
            vocabTags = listOf("by")
        ),
        QuizQuestion(
            id = "egi5_u128_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Carl won the race ___ five metres.",
            hint = "Selisih jarak kemenangan.",
            options = listOf("by", "with", "in", "for"),
            correctAnswer = "by",
            explanationId = "Gunakan 'by' untuk selisih jarak: 'won the race by five metres'. Sumber: English Grammar in Use - Fifth Edition, hlm. 256.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256",
            vocabTags = listOf("by")
        ),
        QuizQuestion(
            id = "egi5_u128_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "All the furniture in this shop is made ___ hand.",
            hint = "Ungkapan tetap: 'dengan tangan / buatan tangan'.",
            options = listOf("with", "by", "in", "on"),
            correctAnswer = "by",
            explanationId = "Gunakan 'by hand' (= dikerjakan dengan tangan). Sumber: English Grammar in Use - Fifth Edition, hlm. 256.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256",
            vocabTags = listOf("by hand")
        ),
        QuizQuestion(
            id = "egi5_u128_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Which sentence is INCORRECT?",
            hint = "Cari kalimat yang salah memakai 'by' sebelum kata penentu ('my', 'the', 'a').",
            options = listOf(
                "I came by car.",
                "I came by my car.",
                "I came in my car.",
                "I sent the letter by post."
            ),
            correctAnswer = "I came by my car.",
            explanationId = "Jangan gunakan 'by' bila ada kata penentu seperti 'my', 'a', 'the'. Yang benar adalah 'I came in my car.' Sumber: English Grammar in Use - Fifth Edition, hlm. 256.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256",
            vocabTags = listOf("by", "in my car")
        ),

        // --- 15 FILL IN THE BLANK ---
        QuizQuestion(
            id = "egi5_u128_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with one preposition: I took your umbrella ___ mistake.",
            hint = "Tidak sengaja (tanpa a/the).",
            correctAnswer = "by",
            explanationId = "Gunakan 'by mistake'. Sumber: English Grammar in Use - Fifth Edition, hlm. 256–257 & 364.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256–257 & 364",
            vocabTags = listOf("by mistake")
        ),
        QuizQuestion(
            id = "egi5_u128_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with one preposition: Some things happen ___ chance.",
            hint = "Secara kebetulan.",
            correctAnswer = "by",
            explanationId = "Gunakan 'by chance'. Sumber: English Grammar in Use - Fifth Edition, hlm. 256–257 & 364.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256–257 & 364",
            vocabTags = listOf("by chance")
        ),
        QuizQuestion(
            id = "egi5_u128_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with one preposition: Did you come here ___ Sarah's car or yours?",
            hint = "Mobil dengan kata pemilik 'Sarah's'.",
            correctAnswer = "in",
            explanationId = "Gunakan 'in Sarah's car' (bukan 'by'). Sumber: English Grammar in Use - Fifth Edition, hlm. 256–257 & 364.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256–257 & 364",
            vocabTags = listOf("in")
        ),
        QuizQuestion(
            id = "egi5_u128_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with one preposition: He goes everywhere by bike or ___ foot.",
            hint = "Berjalan kaki.",
            correctAnswer = "on",
            explanationId = "Gunakan 'on foot' (pengecualian dari 'by'). Sumber: English Grammar in Use - Fifth Edition, hlm. 256–257 & 364.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256–257 & 364",
            vocabTags = listOf("on foot")
        ),
        QuizQuestion(
            id = "egi5_u128_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with 'by' or 'with': We managed to put the fire out ___ a fire extinguisher.",
            hint = "Alat yang dipakai.",
            correctAnswer = "with",
            explanationId = "Gunakan 'with' untuk alat: 'with a fire extinguisher'. Sumber: English Grammar in Use - Fifth Edition, hlm. 256–257 & 364.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256–257 & 364",
            vocabTags = listOf("with")
        ),
        QuizQuestion(
            id = "egi5_u128_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with one preposition: Helen won the election ___ two votes.",
            hint = "Selisih suara.",
            correctAnswer = "by",
            explanationId = "Gunakan 'by two votes'. Sumber: English Grammar in Use - Fifth Edition, hlm. 256–257 & 364.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256–257 & 364",
            vocabTags = listOf("by")
        ),
        QuizQuestion(
            id = "egi5_u128_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with one preposition: I broke the glass ___ accident.",
            hint = "Tidak sengaja.",
            correctAnswer = "by",
            explanationId = "Gunakan 'by accident'. Sumber: English Grammar in Use - Fifth Edition, hlm. 256.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256",
            vocabTags = listOf("by accident")
        ),
        QuizQuestion(
            id = "egi5_u128_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with one preposition: The light switch is ___ the door.",
            hint = "Di sebelah pintu (= next to).",
            correctAnswer = "by",
            explanationId = "Gunakan 'by' (= di sebelah / next to). Sumber: English Grammar in Use - Fifth Edition, hlm. 256.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256",
            vocabTags = listOf("by")
        ),
        QuizQuestion(
            id = "egi5_u128_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with one preposition: He was bitten ___ a dog.",
            hint = "Pelaku dalam kalimat pasif.",
            correctAnswer = "by",
            explanationId = "Gunakan 'by' untuk pelaku dalam kalimat pasif. Sumber: English Grammar in Use - Fifth Edition, hlm. 256.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256",
            vocabTags = listOf("by")
        ),
        QuizQuestion(
            id = "egi5_u128_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with one preposition: I read a great play ___ Shakespeare.",
            hint = "Pencipta karya.",
            correctAnswer = "by",
            explanationId = "Gunakan 'by' untuk pencipta karya. Sumber: English Grammar in Use - Fifth Edition, hlm. 256.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256",
            vocabTags = listOf("by")
        ),
        QuizQuestion(
            id = "egi5_u128_q26",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with one preposition: Can I pay ___ cheque?",
            hint = "Cara pembayaran.",
            correctAnswer = "by",
            explanationId = "Gunakan 'by cheque' / 'by card'. Sumber: English Grammar in Use - Fifth Edition, hlm. 256.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256",
            vocabTags = listOf("by cheque")
        ),
        QuizQuestion(
            id = "egi5_u128_q27",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with one preposition: The parcel was sent ___ post.",
            hint = "Cara pengiriman.",
            correctAnswer = "by",
            explanationId = "Gunakan 'send by post'. Sumber: English Grammar in Use - Fifth Edition, hlm. 256.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256",
            vocabTags = listOf("by post")
        ),
        QuizQuestion(
            id = "egi5_u128_q28",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with one preposition: Clare's salary has increased ___ ten per cent.",
            hint = "Selisih persentase kenaikan.",
            correctAnswer = "by",
            explanationId = "Gunakan 'by ten per cent'. Sumber: English Grammar in Use - Fifth Edition, hlm. 256.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256",
            vocabTags = listOf("by")
        ),
        QuizQuestion(
            id = "egi5_u128_q29",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with one preposition: I saw Jane this morning. She was ___ the bus.",
            hint = "Ada kata penentu 'the' sebelum 'bus'.",
            correctAnswer = "on",
            explanationId = "Gunakan 'on the bus' (bukan 'by the bus'). Sumber: English Grammar in Use - Fifth Edition, hlm. 256–257 & 364.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256–257 & 364",
            vocabTags = listOf("on the bus")
        ),
        QuizQuestion(
            id = "egi5_u128_q30",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 128,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete with one preposition: Come and sit ___ me.",
            hint = "Di sebelahku.",
            correctAnswer = "by",
            explanationId = "Gunakan 'by' (= beside / next to). Sumber: English Grammar in Use - Fifth Edition, hlm. 256.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 256",
            vocabTags = listOf("by")
        )
    )
}
