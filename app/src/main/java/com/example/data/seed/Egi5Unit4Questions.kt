package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 4 — English Grammar in Use (Fifth Edition), hlm. 8–9 & kunci hlm. 336.
 * Present continuous and present simple 2 (I am doing and I do).
 * Total: 30 soal (15 Pilihan Ganda + 15 Isian Singkat).
 */
internal object Egi5Unit4Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // 1 (MC)
        QuizQuestion(
            id = "egi5_u4_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I'm hungry. I ___ something to eat.",
            hint = "Kata kerja 'want' tidak lazim dipakai dalam bentuk continuous (-ing).",
            options = listOf("am wanting", "want", "wants", "wanting"),
            correctAnswer = "want",
            explanationId = "'Want' termasuk stative verb (kata kerja keadaan) yang tidak lazim digunakan dalam bentuk continuous. Walaupun terasa sekarang, gunakan Present simple: 'I want something to eat.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("hungry", "want", "eat")
        ),
        // 2 (MC)
        QuizQuestion(
            id = "egi5_u4_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Do you ___ what I mean?",
            hint = "'Understand' dan 'mean' termasuk kata kerja yang tidak lazim memakai -ing.",
            options = listOf("understanding", "understand", "understands", "are understanding"),
            correctAnswer = "understand",
            explanationId = "Kata kerja 'understand' tidak lazim dipakai dalam bentuk continuous. Selain itu, setelah auxiliary 'do you', gunakan bentuk dasar kata kerja: 'Do you understand what I mean?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("understand", "mean")
        ),
        // 3 (FIB)
        QuizQuestion(
            id = "egi5_u4_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Anna ___ very happy right now. (not / seem)",
            hint = "Gunakan negatif Present simple karena 'seem' jarang dipakai continuous.",
            correctAnswer = "doesn't seem",
            acceptedAlternatives = listOf("does not seem"),
            explanationId = "Meskipun ada keterangan 'right now', kata kerja 'seem' tidak lazim dipakai dalam bentuk continuous. Subjek tunggal 'Anna' memakai negatif Present simple: 'doesn't seem'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("seem", "happy", "right now")
        ),
        // 4 (MC)
        QuizQuestion(
            id = "egi5_u4_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I ___ Mary is Canadian, but I'm not sure.",
            hint = "'Think' bermakna 'percaya / berpendapat'.",
            options = listOf("'m thinking", "think", "thinks", "am think"),
            correctAnswer = "think",
            explanationId = "Ketika 'think' berarti 'percaya' atau 'berpendapat' (opinion), kita menggunakan Present simple, bukan continuous: 'I think Mary is Canadian.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("think", "Canadian", "sure")
        ),
        // 5 (MC)
        QuizQuestion(
            id = "egi5_u4_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "What ___ of my idea?",
            hint = "Menanyakan pendapat menggunakan 'think'.",
            options = listOf("are you thinking", "do you think", "you think", "does you think"),
            correctAnswer = "do you think",
            explanationId = "Untuk menanyakan pendapat ('What is your opinion?'), gunakan 'think' dalam bentuk Present simple: 'What do you think of my idea?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("think of", "idea", "opinion")
        ),
        // 6 (FIB)
        QuizQuestion(
            id = "egi5_u4_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "You're very quiet. What's wrong? – I ___ about what happened. (think)",
            hint = "'Think' di sini bermakna 'memikirkan / merenungkan' (proses mental saat ini).",
            correctAnswer = "am thinking",
            acceptedAlternatives = listOf("'m thinking"),
            explanationId = "Ketika 'think' berarti 'mempertimbangkan' atau 'memikirkan' (proses aktif di pikiran), kita boleh memakai Present continuous: \"I'm thinking about what happened.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("quiet", "thinking about", "happened")
        ),
        // 7 (MC)
        QuizQuestion(
            id = "egi5_u4_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Nicky ___ of giving up her job.",
            hint = "'Think of' bermakna sedang mempertimbangkan suatu rencana.",
            options = listOf("thinks", "is thinking", "think", "are thinking"),
            correctAnswer = "is thinking",
            explanationId = "Di sini 'is thinking of' bermakna 'sedang mempertimbangkan' untuk berhenti dari pekerjaannya, sehingga bentuk Present continuous tepat digunakan.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("thinking of", "giving up", "job")
        ),
        // 8 (MC)
        QuizQuestion(
            id = "egi5_u4_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "___ that man over there?",
            hint = "Kata kerja indra 'see' lazimnya memakai Present simple.",
            options = listOf("Are you seeing", "Do you see", "Does you see", "You seeing"),
            correctAnswer = "Do you see",
            explanationId = "Kata kerja indra seperti 'see', 'hear', 'smell', dan 'taste' biasanya digunakan dalam Present simple (bukan continuous): 'Do you see that man over there?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("see", "man", "over there")
        ),
        // 9 (FIB)
        QuizQuestion(
            id = "egi5_u4_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Let's open a window. The room ___. (smell)",
            hint = "Kata kerja indra 'smell' lazimnya memakai Present simple (subjek tunggal 'the room').",
            correctAnswer = "smells",
            explanationId = "Kata kerja indra seperti 'see', 'hear', 'smell', dan 'taste' biasanya digunakan dalam Present simple, bukan continuous ('isn't smelling'). Subjek tunggal 'the room' menambah -s menjadi 'smells' (berbau).",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("window", "room", "smells")
        ),
        // 10 (FIB)
        QuizQuestion(
            id = "egi5_u4_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "This soup ___ very good. Maybe it needs more salt. (not / taste)",
            hint = "Kata kerja indra 'taste' memakai negatif Present simple.",
            correctAnswer = "doesn't taste",
            acceptedAlternatives = listOf("does not taste"),
            explanationId = "'Taste' adalah kata kerja indra yang lazimnya memakai Present simple. Subjek 'this soup' (uncountable, tunggal) membutuhkan 'doesn't taste'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("soup", "taste", "salt")
        ),
        // 11 (MC)
        QuizQuestion(
            id = "egi5_u4_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the correct statement about 'look' and 'feel' for how somebody is NOW.",
            hint = "Keduanya fleksibel untuk kondisi saat ini, namun tetap simple untuk kebiasaan.",
            options = listOf(
                "Both 'You look well today' and 'You're looking well today' are correct.",
                "Only 'You're looking well today' is correct.",
                "You can say 'I'm usually feeling tired in the morning'.",
                "'Look' and 'feel' can never use -ing."
            ),
            correctAnswer = "Both 'You look well today' and 'You're looking well today' are correct.",
            explanationId = "Untuk kondisi seseorang saat ini, 'look' dan 'feel' boleh memakai Present simple maupun Present continuous ('You look well today' / 'You're looking well today'). Namun untuk kebiasaan, tetap pakai simple ('I usually feel tired in the morning').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("look", "feel", "well", "today")
        ),
        // 12 (MC)
        QuizQuestion(
            id = "egi5_u4_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I usually ___ tired in the morning.",
            hint = "Kebiasaan rutin dengan kata 'usually'.",
            options = listOf("am feeling", "feel", "feels", "feeling"),
            correctAnswer = "feel",
            explanationId = "Meskipun 'feel' boleh memakai continuous untuk kondisi saat ini, untuk kebiasaan berulang ('usually ... in the morning') kita harus memakai Present simple: 'I usually feel tired in the morning.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("usually", "feel", "tired", "morning")
        ),
        // 13 (MC)
        QuizQuestion(
            id = "egi5_u4_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I can't understand why he's ___ so selfish. He isn't usually like that.",
            hint = "Perilaku sementara yang bisa dikontrol saat ini saja.",
            options = listOf("be", "being", "been", "is"),
            correctAnswer = "being",
            explanationId = "Gunakan 'am/is/are being' untuk menyatakan cara seseorang bersikap saat ini saja (perilaku yang bisa dikontrol), bukan sifat aslinya: \"he's being so selfish\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("selfish", "being", "usually")
        ),
        // 14 (MC)
        QuizQuestion(
            id = "egi5_u4_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Sam ___ ill, so he can't come to school today.",
            hint = "'Being' tidak dipakai untuk kondisi fisik atau perasaan yang tidak bisa dikontrol.",
            options = listOf("is being", "is", "are", "be"),
            correctAnswer = "is",
            explanationId = "Kita tidak menggunakan 'is being' untuk kondisi fisik atau perasaan seperti sakit ('ill') atau lelah ('tired'). Gunakan bentuk sederhana: 'Sam is ill.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("ill", "school", "today")
        ),
        // 15 (MC)
        QuizQuestion(
            id = "egi5_u4_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "You've been working all day. ___ tired?",
            hint = "Menanyakan perasaan/kondisi fisik (jangan pakai 'being').",
            options = listOf("Are you being", "Are you", "Do you be", "Is you"),
            correctAnswer = "Are you",
            explanationId = "Untuk menanyakan kondisi fisik/perasaan seperti 'tired', gunakan 'Are you tired?' dan bukan 'Are you being tired?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("working", "all day", "tired")
        ),
        // 16 (FIB)
        QuizQuestion(
            id = "egi5_u4_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Alan says he's 90 years old, but nobody ___ him. (believe)",
            hint = "'Believe' tidak lazim dalam bentuk -ing. Subjek 'nobody' bersifat tunggal.",
            correctAnswer = "believes",
            explanationId = "'Believe' termasuk stative verb yang tidak lazim memakai bentuk continuous. Kata ganti 'nobody' selalu dianggap tunggal, sehingga membutuhkan akhiran -s → 'believes'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 9 & 336",
            vocabTags = listOf("says", "nobody", "believes")
        ),
        // 17 (FIB)
        QuizQuestion(
            id = "egi5_u4_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I used to know his phone number, but I ___ it now. (not / remember)",
            hint = "Kata kerja keadaan 'remember' jarang dipakai continuous → pakai negatif Present simple.",
            correctAnswer = "don't remember",
            acceptedAlternatives = listOf("do not remember"),
            explanationId = "Meskipun ada kata 'now', 'remember' adalah kata kerja keadaan (mental state verb) yang lazim memakai Present simple, bukan 'am not remembering'. Subjek 'I' memakai 'don't remember' (atau 'do not remember').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 9 & 336",
            vocabTags = listOf("phone number", "remember", "now")
        ),
        // 18 (FIB)
        QuizQuestion(
            id = "egi5_u4_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Air ___ mainly of nitrogen and oxygen. (consist)",
            hint = "Fakta ilmiah + stative verb 'consist'. Subjek 'air' tunggal.",
            correctAnswer = "consists",
            explanationId = "'Consist' (terdiri dari) tidak dipakai dalam bentuk continuous. Karena 'air' adalah uncountable noun (tunggal), tambahkan -s → 'consists'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 9 & 336",
            vocabTags = listOf("air", "consists", "nitrogen", "oxygen")
        ),
        // 19 (MC)
        QuizQuestion(
            id = "egi5_u4_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Who ___ this umbrella belong to?",
            hint = "'Belong' adalah stative verb untuk kepemilikan.",
            options = listOf("is", "does", "do", "are"),
            correctAnswer = "does",
            explanationId = "'Belong' menyatakan kepemilikan dan tidak lazim memakai bentuk continuous. Karena subjek 'this umbrella' tunggal, kalimat tanya Present simple-nya memakai 'does': 'Who does this umbrella belong to?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 9 & 336",
            vocabTags = listOf("umbrella", "belong to", "who")
        ),
        // 20 (FIB)
        QuizQuestion(
            id = "egi5_u4_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "These gloves ___ me. They're too small. (not / fit)",
            hint = "Subjek jamak 'these gloves' + negatif Present simple dari 'fit'.",
            correctAnswer = "don't fit",
            acceptedAlternatives = listOf("do not fit"),
            explanationId = "'Fit' (muat/cocok ukurannya) adalah stative verb yang tidak lazim dalam continuous. Subjek jamak 'these gloves' memakai 'don't fit'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 9 & 336",
            vocabTags = listOf("gloves", "fit", "small")
        ),
        // 21 (MC)
        QuizQuestion(
            id = "egi5_u4_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Don't put the dictionary away. I ___ it.",
            hint = "'Need' tidak lazim dipakai dalam bentuk continuous.",
            options = listOf("am needing", "need", "needs", "needing"),
            correctAnswer = "need",
            explanationId = "Kata kerja 'need' (membutuhkan) termasuk stative verb yang jarang dipakai dalam continuous, jadi katakan 'I need it' (bukan 'I am needing it').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("dictionary", "need", "put away")
        ),
        // 22 (MC)
        QuizQuestion(
            id = "egi5_u4_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I've met her once before, but I ___ her name right now.",
            hint = "'Know' tidak dipakai dalam bentuk continuous.",
            options = listOf("am not knowing", "don't know", "doesn't know", "not knowing"),
            correctAnswer = "don't know",
            explanationId = "'Know' adalah kata kerja keadaan (stative verb) sehingga selalu menggunakan Present simple: 'I don't know her name right now.'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("met", "once", "know", "name")
        ),
        // 23 (MC)
        QuizQuestion(
            id = "egi5_u4_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "She usually prefers juice, and right now she ___ a glass of orange juice.",
            hint = "Perhatikan 'prefer' memakai simple, sedangkan 'drink' boleh continuous.",
            options = listOf("drinks", "is drinking", "is preferring", "prefers"),
            correctAnswer = "is drinking",
            explanationId = "Dalam kalimat ini, 'prefers' (stative verb) memakai Present simple, sedangkan tindakan minum yang sedang berlangsung sekarang memakai Present continuous: 'is drinking'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("prefers", "juice", "glass", "drinking")
        ),
        // 24 (FIB)
        QuizQuestion(
            id = "egi5_u4_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "That bottle ___ two litres of water. (contain)",
            hint = "'Contain' adalah stative verb untuk isi/kandungan (subjek tunggal 'that bottle').",
            correctAnswer = "contains",
            explanationId = "'Contain' (berisi/mengandung) termasuk stative verb yang tidak lazim dipakai dalam bentuk continuous. Subjek tunggal 'that bottle' menambahkan akhiran -s → 'contains'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("bottle", "contains", "litres", "water")
        ),
        // 25 (FIB)
        QuizQuestion(
            id = "egi5_u4_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I changed my hairstyle and glasses, so he ___ me right now. (not / recognise)",
            hint = "'Recognise' tidak lazim dalam continuous. Gunakan negatif Present simple untuk 'he' (UK/US diterima).",
            correctAnswer = "doesn't recognise",
            acceptedAlternatives = listOf("doesn't recognize", "does not recognise", "does not recognize"),
            explanationId = "'Recognise' (mengenali) adalah stative verb yang tidak lazim memakai bentuk continuous. Untuk subjek 'he', gunakan negatif Present simple: 'doesn't recognise' (atau 'doesn't recognize').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("recognise", "greeting", "without")
        ),
        // 26 (FIB)
        QuizQuestion(
            id = "egi5_u4_q26",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "He keeps interrupting the meeting. He ___ how annoyed everyone is. (not / realise)",
            hint = "'Realise' adalah stative verb (ejaan UK/US diterima). Subjek 'he'.",
            correctAnswer = "doesn't realise",
            acceptedAlternatives = listOf("doesn't realize", "does not realise", "does not realize"),
            explanationId = "'Realise' (menyadari) adalah stative verb yang tidak lazim digunakan dalam bentuk continuous. Karena subjeknya tunggal ('he'), gunakan negatif Present simple: 'doesn't realise' (atau 'doesn't realize' dalam ejaan Amerika).",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8–9",
            vocabTags = listOf("interrupting", "meeting", "realise", "annoyed")
        ),
        // 27 (FIB)
        QuizQuestion(
            id = "egi5_u4_q27",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I ___ we'll have to wait until tomorrow for the final answer. (suppose)",
            hint = "'Suppose' termasuk kata kerja pikiran/anggapan (Present simple).",
            correctAnswer = "suppose",
            explanationId = "Kata kerja 'suppose' (mengira/beranggapan) adalah stative verb yang selalu memakai Present simple, bukan 'I am supposing'. Subjek 'I' memakai bentuk dasar 'suppose'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("suppose", "wait", "tomorrow", "answer")
        ),
        // 28 (FIB)
        QuizQuestion(
            id = "egi5_u4_q28",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I'm surprised by Lisa today. She ___ very rude to the waiter, which isn't like her. (be)",
            hint = "Perilaku sementara saat ini saja: gunakan pola am/is/are + being.",
            correctAnswer = "is being",
            acceptedAlternatives = listOf("'s being"),
            explanationId = "Gunakan 'am/is/are being' untuk menyatakan bagaimana seseorang sedang bersikap sementara saat ini (tidak seperti sifat aslinya). Kalimat 'which isn't like her' memperjelas ini perilaku sementara → 'She is being very rude'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("surprised", "being", "rude", "waiter")
        ),
        // 29 (FIB)
        QuizQuestion(
            id = "egi5_u4_q29",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Shh, listen! ___ that strange music coming from upstairs? (you / hear)",
            hint = "Kata kerja indra 'hear' membentuk pertanyaan dengan 'Do you hear'.",
            correctAnswer = "Do you hear",
            explanationId = "Kata kerja indra 'hear' (mendengar) lazimnya digunakan dalam Present simple, bukan 'Are you hearing'. Untuk membuat pertanyaan dengan subjek 'you', gunakan 'Do you hear ...?'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8",
            vocabTags = listOf("listen", "hear", "strange", "music")
        ),
        // 30 (FIB)
        QuizQuestion(
            id = "egi5_u4_q30",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 4,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Even though everyone else is ordering coffee, Sarah ___ herbal tea. (prefer)",
            hint = "'Prefer' adalah stative verb untuk kesukaan (subjek tunggal 'Sarah').",
            correctAnswer = "prefers",
            explanationId = "Meskipun klausa pertama memakai Present continuous ('is ordering'), kata kerja 'prefer' (lebih menyukai) adalah stative verb yang tetap memakai Present simple. Subjek tunggal 'Sarah' membutuhkan akhiran -s → 'prefers'.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 8–9",
            vocabTags = listOf("ordering", "coffee", "prefers", "herbal tea")
        )
    )
}
