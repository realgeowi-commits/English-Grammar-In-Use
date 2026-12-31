package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 13 — English Grammar in Use (Fifth Edition), hlm. 26–27 & kunci hlm. 338.
 * Present perfect and past 1 (I have done and I did)
 * Total: 25 soal (12 Pilihan Ganda, 6 Isian Kosong, 4 Terjemahan ID→EN, 3 Terjemahan EN→ID).
 */
internal object Egi5Unit13Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 12 MULTIPLE CHOICE ---
        // 1 (MC)
        QuizQuestion(
            id = "egi5_u13_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Look! Somebody ___ that window.",
            hint = "Kejadian baru dengan hasil yang masih terlihat sekarang.",
            options = listOf("broke", "has broken", "was breaking", "breaks"),
            correctAnswer = "has broken",
            explanationId = "Gunakan Present perfect ('has broken') karena kejadian itu berdampak langsung pada kondisi sekarang (kacanya pecah sekarang).",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 26",
            vocabTags = listOf("has broken", "window")
        ),
        // 2 (MC)
        QuizQuestion(
            id = "egi5_u13_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Mozart was a composer. He ___ more than 600 pieces of music.",
            hint = "Tokoh sejarah yang sudah lama wafat.",
            options = listOf("has written", "wrote", "is writing", "was written"),
            correctAnswer = "wrote",
            explanationId = "Untuk tokoh sejarah atau kejadian yang sudah lama berlalu, WAJIB gunakan Past simple ('wrote'), bukan Present perfect.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 26",
            vocabTags = listOf("Mozart", "composer", "wrote")
        ),
        // 3 (MC)
        QuizQuestion(
            id = "egi5_u13_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Everybody ___ home. The office is completely empty now.",
            hint = "Kondisi sekarang: kantor kosong.",
            options = listOf("went", "has gone", "goes", "was going"),
            correctAnswer = "has gone",
            explanationId = "Gunakan Present perfect ('has gone') karena akibatnya berlaku saat ini (sekarang tidak ada orang di kantor).",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 27 & 338",
            vocabTags = listOf("everybody", "has gone")
        ),
        // 4 (MC)
        QuizQuestion(
            id = "egi5_u13_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Helen ___ to New York for a holiday, but she's back home in London now.",
            hint = "Sekarang Helen sudah kembali di London.",
            options = listOf("has gone", "went", "has been going", "is going"),
            correctAnswer = "went",
            explanationId = "Karena Helen sudah pulang kembali ke London (tidak lagi di New York), gunakan Past simple ('went'), bukan 'has gone'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 27 & 338",
            vocabTags = listOf("went", "holiday", "back home")
        ),
        // 5 (MC)
        QuizQuestion(
            id = "egi5_u13_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "A: Ow! I've burnt myself.  B: How ___ that?",
            hint = "Melanjutkan pembicaraan dengan menanyakan detail kejadian.",
            options = listOf("have you done", "did you do", "do you do", "are you doing"),
            correctAnswer = "did you do",
            explanationId = "Awal informasi baru memakai Present perfect ('I've burnt myself'), lalu detail lanjutan memakai Past simple ('How did you do that?').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 26",
            vocabTags = listOf("burnt", "how did you do")
        ),
        // 6 (MC)
        QuizQuestion(
            id = "egi5_u13_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "How many plays ___ William Shakespeare write?",
            hint = "Menanyakan karya tokoh sejarah di masa lampau.",
            options = listOf("has", "did", "was", "have"),
            correctAnswer = "did",
            explanationId = "William Shakespeare adalah tokoh sejarah yang sudah lama tiada, sehingga wajib memakai Past simple ('did ... write').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 27 & 338",
            vocabTags = listOf("plays", "Shakespeare", "write")
        ),
        // 7 (MC)
        QuizQuestion(
            id = "egi5_u13_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "My mother ___ up in Italy.",
            hint = "Masa kecil ibu adalah peristiwa yang sudah lama berakhir.",
            options = listOf("has grown", "grew", "is growing", "grows"),
            correctAnswer = "grew",
            explanationId = "Gunakan Past simple ('grew up') untuk fakta kehidupan yang sudah berakhir di masa lampau.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 26",
            vocabTags = listOf("grew up", "Italy")
        ),
        // 8 (MC)
        QuizQuestion(
            id = "egi5_u13_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I ___ German at school, but I've forgotten most of it now.",
            hint = "Kejadian masa sekolah adalah Past simple.",
            options = listOf("have studied", "studied", "am studying", "study"),
            correctAnswer = "studied",
            explanationId = "Masa sekolah sudah selesai di masa lalu sehingga memakai Past simple ('studied'), sedangkan kondisi lupa saat ini memakai Present perfect ('I've forgotten').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 27 & 338",
            vocabTags = listOf("studied", "forgotten")
        ),
        // 9 (MC)
        QuizQuestion(
            id = "egi5_u13_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Where ___ you born?",
            hint = "Kelahiran seseorang adalah peristiwa masa lalu.",
            options = listOf("have", "were", "are", "did"),
            correctAnswer = "were",
            explanationId = "Ungkapan untuk menanyakan tempat/waktu lahir selalu menggunakan Past simple pasif: 'Where were you born?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 27 & 338",
            vocabTags = listOf("born", "past simple")
        ),
        // 10 (MC)
        QuizQuestion(
            id = "egi5_u13_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The police arrested three people, but later they ___ them go.",
            hint = "Rangkaian detail peristiwa lampau setelah 'arrested'.",
            options = listOf("have let", "let", "are letting", "had letting"),
            correctAnswer = "let",
            explanationId = "Seluruh urutan kejadian masa lampau di sini menggunakan Past simple. Bentuk lampau (V2) dari 'let' tetap 'let'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 27 & 338",
            vocabTags = listOf("police", "arrested", "let")
        ),
        // 11 (MC)
        QuizQuestion(
            id = "egi5_u13_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "A: It's OK, I don't need an umbrella. It ___ raining now.",
            hint = "Menjelaskan kondisi cuaca saat ini.",
            options = listOf("stopped", "has stopped", "was stopping", "stops"),
            correctAnswer = "has stopped",
            explanationId = "Gunakan Present perfect ('has stopped') karena akibatnya terasa sekarang (hujan berhenti sehingga tidak butuh payung).",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 26",
            vocabTags = listOf("stopped raining", "umbrella")
        ),
        // 12 (MC)
        QuizQuestion(
            id = "egi5_u13_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Albert Einstein was the scientist who ___ the theory of relativity.",
            hint = "Penemuan ilmiah sejarah di masa lalu.",
            options = listOf("has developed", "developed", "develops", "was developing"),
            correctAnswer = "developed",
            explanationId = "Karena membicarakan tokoh sejarah Albert Einstein dan penemuan masa lalu, wajib menggunakan Past simple ('developed').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 27 & 338",
            vocabTags = listOf("Einstein", "developed", "theory")
        ),

        // --- 6 FILL IN THE BLANK ---
        // 13 (FIB)
        QuizQuestion(
            id = "egi5_u13_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I meant to call you last night, but I ___. (forget)",
            hint = "Bentuk Past simple (V2) dari 'forget'.",
            correctAnswer = "forgot",
            acceptedAlternatives = listOf(),
            explanationId = "Kejadian terjadi tadi malam ('last night'), sehingga wajib memakai Past simple dari 'forget', yaitu 'forgot'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 27 & 338",
            vocabTags = listOf("meant", "forgot", "last night")
        ),
        // 14 (FIB)
        QuizQuestion(
            id = "egi5_u13_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Who ___ the telephone? (invent)",
            hint = "Penemuan sejarah → wajib Past simple.",
            correctAnswer = "invented",
            acceptedAlternatives = listOf(),
            explanationId = "Penemuan telepon adalah peristiwa sejarah masa lalu, jadi gunakan Past simple ('invented'), bukan 'has invented'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 26",
            vocabTags = listOf("invented", "telephone")
        ),
        // 15 (FIB)
        QuizQuestion(
            id = "egi5_u13_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Our car ___ down. We can't drive anywhere right now. (break)",
            hint = "Kondisi sekarang: mobil sedang mogok → Present perfect.",
            correctAnswer = "has broken",
            acceptedAlternatives = listOf("'s broken"),
            explanationId = "Karena mobil masih mogok sekarang (hasil terasa di masa kini), gunakan Present perfect: 'has broken down'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 27 & 338",
            vocabTags = listOf("broken down", "car")
        ),
        // 16 (FIB)
        QuizQuestion(
            id = "egi5_u13_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "A: I've found my phone.  B: Where ___ you find it? (do)",
            hint = "Detail lanjutan setelah berita baru → Past simple.",
            correctAnswer = "did",
            acceptedAlternatives = listOf(),
            explanationId = "Setelah pembuka berita baru dengan Present perfect ('I've found'), pertanyaan detail lanjutan memakai Past simple: 'Where did you find it?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 27 & 338",
            vocabTags = listOf("found", "did you find")
        ),
        // 17 (FIB)
        QuizQuestion(
            id = "egi5_u13_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "He's broken his arm. — How did that happen? — He ___ off a ladder. (fall)",
            hint = "Detail bagaimana kejadian itu berlangsung → V2 dari 'fall'.",
            correctAnswer = "fell",
            acceptedAlternatives = listOf(),
            explanationId = "Jawaban lanjutan yang menceritakan detail kejadian memakai Past simple: 'He fell off a ladder.' (V2 dari 'fall' = 'fell').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 27 & 338",
            vocabTags = listOf("broken", "fell", "ladder")
        ),
        // 18 (FIB)
        QuizQuestion(
            id = "egi5_u13_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Yes, I ___ a headache earlier, but it's OK now. (have)",
            hint = "Sakit kepalanya sudah hilang sekarang → Past simple.",
            correctAnswer = "had",
            acceptedAlternatives = listOf(),
            explanationId = "Karena sakit kepala itu sudah berlalu ('but it's OK now'), gunakan Past simple ('had'), bukan 'have had'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 27 & 338",
            vocabTags = listOf("headache", "had")
        ),

        // --- 4 TRANSLATE ID -> EN ---
        // 19 (ID->EN)
        QuizQuestion(
            id = "egi5_u13_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya sudah memperbaiki mesin cuci. Sekarang berfungsi dengan baik.",
            hint = "Present perfect untuk kejadian baru yang berdampak sekarang ('I've repaired ...').",
            correctAnswer = "I have repaired the washing machine. It is working OK now.",
            acceptedAlternatives = listOf(
                "I've repaired the washing machine. It's working OK now",
                "I've repaired the washing machine. It is working well now",
                "I have repaired the washing machine. It works OK now",
                "I've fixed the washing machine. It's working OK now",
                "I have fixed the washing machine. It is working fine now"
            ),
            explanationId = "Gunakan Present perfect ('I've repaired') untuk pekerjaan yang baru selesai dan hasilnya langsung terlihat sekarang ('It's working OK now').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 26",
            vocabTags = listOf("repaired", "washing machine")
        ),
        // 20 (ID->EN)
        QuizQuestion(
            id = "egi5_u13_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Siapa yang menemukan kertas?",
            hint = "Pertanyaan tentang penemuan sejarah → wajib Past simple.",
            correctAnswer = "Who invented paper?",
            acceptedAlternatives = listOf("Who invented the paper"),
            explanationId = "Penemuan masa lalu wajib menggunakan Past simple: 'Who invented paper?' (bukan 'Who has invented paper?').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 27 & 338",
            vocabTags = listOf("who", "invented", "paper")
        ),
        // 21 (ID->EN)
        QuizQuestion(
            id = "egi5_u13_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Semua orang sudah pulang ke rumah.",
            hint = "Kondisi sekarang: tempat ini kosong → Present perfect.",
            correctAnswer = "Everybody has gone home.",
            acceptedAlternatives = listOf(
                "Everyone has gone home",
                "Everybody's gone home",
                "Everyone's gone home"
            ),
            explanationId = "Gunakan Present perfect ('has gone home') karena menekankan keadaan sekarang bahwa tidak ada siapa-siapa lagi di sini.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 27 & 338",
            vocabTags = listOf("everybody", "gone home")
        ),
        // 22 (ID->EN)
        QuizQuestion(
            id = "egi5_u13_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Aduh! Saya tidak sengaja membakar tangan saya. Bagaimana kamu melakukannya?",
            hint = "Kalimat pertama Present perfect ('I've burnt myself'), pertanyaan lanjutan Past simple ('How did you do that?').",
            correctAnswer = "Ow! I've burnt myself. How did you do that?",
            acceptedAlternatives = listOf(
                "Ow! I have burnt myself. How did you do that",
                "Ow! I've burned myself. How did you do that",
                "Ow! I've burnt my hand. How did you do that",
                "Ow! I have burned my hand. How did you do that"
            ),
            explanationId = "Menyampaikan berita baru memakai Present perfect ('I've burnt myself'), lalu menanyakan detail lanjutan memakai Past simple ('How did you do that?').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 26",
            vocabTags = listOf("burnt myself", "how did you do that")
        ),

        // --- 3 TRANSLATE EN -> ID ---
        // 23 (EN->ID)
        QuizQuestion(
            id = "egi5_u13_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "They went away, but I think they're back at home now.",
            hint = "'went away' = sempat pergi (sudah pulang sekarang).",
            correctAnswer = "Mereka pergi, tetapi saya rasa mereka sudah kembali di rumah sekarang.",
            acceptedAlternatives = listOf(
                "Mereka sempat pergi tapi kurasa mereka sudah pulang sekarang",
                "Mereka pergi tetapi saya pikir sekarang mereka sudah kembali ke rumah",
                "Mereka tadinya pergi, tapi saya rasa mereka sudah di rumah sekarang"
            ),
            explanationId = "Past simple 'went away' dipakai karena aksi pergi itu sudah berlalu dan tidak lagi menggambarkan posisi mereka saat ini.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 26",
            vocabTags = listOf("went away", "back at home")
        ),
        // 24 (EN->ID)
        QuizQuestion(
            id = "egi5_u13_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "It stopped raining for a while, but now it's raining again.",
            hint = "'for a while' = sebentar / sementara.",
            correctAnswer = "Hujannya berhenti sebentar, tetapi sekarang hujan lagi.",
            acceptedAlternatives = listOf(
                "Hujan sempat berhenti sebentar tetapi sekarang hujan lagi",
                "Hujan berhenti untuk sementara, tapi sekarang hujan kembali",
                "Hujannya sempat berhenti sebentar, tapi sekarang sedang hujan lagi"
            ),
            explanationId = "'It stopped raining' menggunakan Past simple karena berhenti hujan tersebut tidak berlaku lagi sekarang.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 26",
            vocabTags = listOf("stopped raining", "for a while")
        ),
        // 25 (EN->ID)
        QuizQuestion(
            id = "egi5_u13_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 13,
            type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Hannah has had a baby!",
            hint = "Berita baru terkini dengan Present perfect.",
            correctAnswer = "Hannah baru saja melahirkan seorang bayi!",
            acceptedAlternatives = listOf(
                "Hannah telah melahirkan bayi",
                "Hannah sudah punya bayi",
                "Hannah baru melahirkan bayi"
            ),
            explanationId = "Present perfect 'has had a baby' lazim dipakai untuk mengumumkan kabar baru yang baru saja terjadi.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 26",
            vocabTags = listOf("has had", "baby")
        )
    )
}
