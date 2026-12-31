package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal terjemahan Indonesia ↔ Inggris Unit 4 — English Grammar in Use (Fifth Edition), hlm. 8–9.
 * Topik: Present continuous and present simple 2 (stative verbs, think, be being, senses).
 * Total: 30 soal (15 ID → EN + 15 EN → ID).
 */
internal object Egi5Unit4TranslationQuestions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    private fun q(
        id: String,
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
        unitNumber = 4,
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

    val questions: List<QuizQuestion> = listOf(
        // === ID -> EN (15 soal: tr1–tr4 + tr9–tr19) ===
        q(
            id = "egi5_u4_tr1", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya mengerti maksudmu sekarang.",
            hint = "'understand' adalah kata kerja keadaan (bukan V-ing).",
            answer = "I understand what you mean now.",
            alts = listOf("I understand you now", "I understand what you mean"),
            explanation = "Kata kerja keadaan (stative verb) seperti 'understand' tidak dipakai dalam bentuk -ing, meski ada kata 'now'.",
            page = "hlm. 8", tags = listOf("understand", "mean")
        ),
        q(
            id = "egi5_u4_tr2", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya tidak percaya ceritanya.",
            hint = "'believe' adalah stative verb → gunakan Present simple.",
            answer = "I don't believe his story.",
            alts = listOf("I do not believe his story", "I don't believe her story", "I do not believe her story"),
            explanation = "'Believe' selalu digunakan dalam Present simple ('I don't believe'), bukan 'I'm not believing'.",
            page = "hlm. 8", tags = listOf("believe", "story")
        ),
        q(
            id = "egi5_u4_tr3", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia (laki-laki) terlihat sangat lelah hari ini.",
            hint = "'seem' / 'look' untuk penampilan saat ini.",
            answer = "He looks very tired today.",
            alts = listOf("He seems very tired today", "He is looking very tired today", "He's looking very tired today"),
            explanation = "Dengan kata kerja 'look' atau 'feel' untuk kondisi saat ini, kita biasanya menggunakan Present simple ('He looks') atau continuous.",
            page = "hlm. 8", tags = listOf("looks", "tired")
        ),
        q(
            id = "egi5_u4_tr4", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Menurutku dia benar.",
            hint = "'I think' = berpendapat (stative, bukan 'I am thinking').",
            answer = "I think he is right.",
            alts = listOf("I think he's right", "I think she is right", "I think she's right"),
            explanation = "Saat 'think' berarti 'berpendapat/percaya', selalu gunakan Present simple ('I think'), bukan bentuk -ing.",
            page = "hlm. 8", tags = listOf("think", "right")
        ),
        q(
            id = "egi5_u4_tr9", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya lapar. Saya ingin sesuatu untuk dimakan.",
            hint = "'want' adalah stative verb (jangan pakai 'I'm wanting').",
            answer = "I'm hungry. I want something to eat.",
            alts = listOf("I am hungry. I want something to eat"),
            explanation = "Unit 4 bagian A (hlm. 8): 'want' termasuk kata kerja keadaan yang menyatakan keinginan, sehingga harus memakai Present simple ('I want'), bukan continuous.",
            page = "hlm. 8", tags = listOf("hungry", "want", "eat")
        ),
        q(
            id = "egi5_u4_tr10", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Apa pendapatmu tentang ide saya?",
            hint = "Menanyakan pendapat menggunakan 'What do you think of ...?'",
            answer = "What do you think of my idea?",
            alts = listOf("What do you think about my idea"),
            explanation = "Unit 4 bagian B (hlm. 8): saat 'think' bermakna 'pendapat/opini', gunakan Present simple: 'What do you think of my idea?', bukan 'What are you thinking of...?'.",
            page = "hlm. 8", tags = listOf("think of", "idea", "opinion")
        ),
        q(
            id = "egi5_u4_tr11", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Dia (perempuan) sedang mempertimbangkan untuk berhenti dari pekerjaannya.",
            hint = "'think of' bermakna mempertimbangkan → Present continuous.",
            answer = "She is thinking of giving up her job.",
            alts = listOf("She's thinking of giving up her job", "She is thinking about giving up her job", "She's thinking about giving up her job", "She is thinking of quitting her job"),
            explanation = "Ketika 'think' berarti 'sedang mempertimbangkan suatu rencana' (aktivitas mental aktif), bentuk Present continuous ('is thinking of') tepat digunakan.",
            page = "hlm. 8", tags = listOf("thinking of", "giving up", "job")
        ),
        q(
            id = "egi5_u4_tr12", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Apakah kamu melihat pria di sebelah sana?",
            hint = "Kata kerja indra 'see' lazimnya memakai Present simple.",
            answer = "Do you see that man over there?",
            alts = listOf("Can you see that man over there"),
            explanation = "Unit 4 bagian D (hlm. 8): kata kerja indra seperti 'see', 'hear', 'smell', dan 'taste' biasanya digunakan dalam Present simple ('Do you see...?'), bukan continuous.",
            page = "hlm. 8", tags = listOf("see", "man", "over there")
        ),
        q(
            id = "egi5_u4_tr13", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Sup ini rasanya tidak terlalu enak.",
            hint = "Kata kerja indra 'taste' memakai negatif Present simple untuk 'this soup'.",
            answer = "This soup doesn't taste very good.",
            alts = listOf("This soup does not taste very good", "This soup doesn't taste good"),
            explanation = "'Taste' adalah kata kerja indra yang tidak lazim dalam continuous. Subjek tunggal uncountable 'this soup' memakai 'doesn't taste'.",
            page = "hlm. 8", tags = listOf("soup", "taste", "good")
        ),
        q(
            id = "egi5_u4_tr14", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Milik siapa payung ini?",
            hint = "Stative verb kepemilikan 'belong to' memakai 'does'.",
            answer = "Who does this umbrella belong to?",
            alts = listOf("Whose umbrella is this"),
            explanation = "'Belong' adalah stative verb untuk kepemilikan sehingga selalu memakai Present simple. Karena 'this umbrella' tunggal, gunakan 'Who does this umbrella belong to?'.",
            page = "hlm. 9", tags = listOf("belong to", "umbrella", "who")
        ),
        q(
            id = "egi5_u4_tr15", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya tidak ingat nomor teleponnya sekarang.",
            hint = "'remember' adalah stative verb (tetap pakai Present simple meski ada 'now').",
            answer = "I don't remember his phone number now.",
            alts = listOf("I do not remember his phone number now", "I don't remember her phone number now", "I don't remember his telephone number now", "I don't remember her telephone number now"),
            explanation = "Meskipun ada kata waktu 'now', 'remember' adalah stative verb pikiran yang memakai Present simple: 'I don't remember'.",
            page = "hlm. 9", tags = listOf("remember", "phone number", "now")
        ),
        q(
            id = "egi5_u4_tr16", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya membutuhkan kamus ini sekarang.",
            hint = "'need' adalah stative verb (bukan 'I'm needing').",
            answer = "I need this dictionary now.",
            alts = listOf("I need this dictionary right now"),
            explanation = "Kata kerja 'need' (membutuhkan) termasuk stative verb yang jarang dipakai dalam bentuk continuous, jadi katakan 'I need this dictionary now.'.",
            page = "hlm. 8", tags = listOf("need", "dictionary", "now")
        ),
        q(
            id = "egi5_u4_tr17", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Saya biasanya merasa lelah di pagi hari.",
            hint = "Untuk kebiasaan, 'feel' wajib memakai Present simple.",
            answer = "I usually feel tired in the morning.",
            alts = listOf("I usually feel tired in the mornings"),
            explanation = "Meski 'feel' boleh memakai continuous untuk kondisi saat ini, untuk kebiasaan berulang ('usually') kita wajib memakai Present simple: 'I usually feel tired'.",
            page = "hlm. 8", tags = listOf("usually", "feel", "tired", "morning")
        ),
        q(
            id = "egi5_u4_tr18", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Sam sedang sakit hari ini.",
            hint = "Jangan gunakan 'is being' untuk kondisi fisik/kesehatan!",
            answer = "Sam is ill today.",
            alts = listOf("Sam is sick today", "Sam's ill today", "Sam's sick today"),
            explanation = "Unit 4 bagian C (hlm. 8): kita TIDAK menggunakan 'is being' untuk kondisi fisik atau perasaan seperti sakit ('ill') atau lelah ('tired'). Gunakan 'Sam is ill today.'.",
            page = "hlm. 8", tags = listOf("ill", "sick", "today")
        ),
        q(
            id = "egi5_u4_tr19", type = QuestionType.TRANSLATE_ID_TO_EN,
            prompt = "Sarung tangan ini tidak muat untuk saya.",
            hint = "'fit' adalah stative verb; subjek jamak 'these gloves' memakai don't fit.",
            answer = "These gloves don't fit me.",
            alts = listOf("These gloves do not fit me"),
            explanation = "'Fit' (muat/cocok ukurannya) adalah stative verb yang tidak lazim dalam continuous. Subjek jamak 'these gloves' memakai negatif Present simple: 'don't fit'.",
            page = "hlm. 9", tags = listOf("gloves", "fit")
        ),

        // === EN -> ID (15 soal: tr5–tr8 + tr20–tr30) ===
        q(
            id = "egi5_u4_tr5", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I'm thinking about what happened.",
            hint = "'thinking about' = sedang memikirkan.",
            answer = "Saya sedang memikirkan apa yang terjadi.",
            alts = listOf("Aku sedang memikirkan apa yang telah terjadi", "Saya sedang memikirkan hal yang terjadi"),
            explanation = "Saat 'think' berarti aktivitas mental ('mempertimbangkan/memikirkan'), bentuk continuous 'I'm thinking' tepat digunakan.",
            page = "hlm. 8", tags = listOf("thinking about", "happened")
        ),
        q(
            id = "egi5_u4_tr6", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Are you hungry? Do you want something to eat?",
            hint = "'want' adalah stative verb.",
            answer = "Apakah kamu lapar? Apakah kamu ingin sesuatu untuk dimakan?",
            alts = listOf("Kamu lapar? Mau makan sesuatu", "Apakah kamu lapar? Kamu mau sesuatu untuk dimakan", "Apakah Anda lapar? Apakah Anda ingin sesuatu untuk dimakan"),
            explanation = "Kata kerja 'want' (ingin) tidak menggunakan bentuk -ing: gunakan 'Do you want ...?'.",
            page = "hlm. 8", tags = listOf("hungry", "want", "eat")
        ),
        q(
            id = "egi5_u4_tr7", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "He is being very selfish today.",
            hint = "'is being' = sedang bersikap (sementara hari ini).",
            answer = "Dia sedang bersikap sangat egois hari ini.",
            alts = listOf("Dia bersikap sangat egois hari ini", "Ia sedang bersikap sangat egois hari ini"),
            explanation = "'He is being selfish' berarti dia hanya bersikap egois saat ini/sementara (berbeda dengan sifat permanennya).",
            page = "hlm. 8", tags = listOf("is being", "selfish")
        ),
        q(
            id = "egi5_u4_tr8", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I don't know her telephone number.",
            hint = "'know' adalah stative verb.",
            answer = "Saya tidak tahu nomor teleponnya.",
            alts = listOf("Aku tidak tahu nomor teleponnya", "Saya tidak mengetahui nomor teleponnya"),
            explanation = "'Know' termasuk stative verb sehingga selalu dipakai dalam Present simple.",
            page = "hlm. 8", tags = listOf("know", "telephone number")
        ),
        q(
            id = "egi5_u4_tr20", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Anna doesn't seem very happy right now.",
            hint = "'seem' = terlihat / tampak (stative verb).",
            answer = "Anna tidak terlihat terlalu bahagia sekarang.",
            alts = listOf("Anna tidak tampak sangat senang saat ini", "Anna terlihat tidak terlalu bahagia sekarang", "Anna tidak tampak terlalu bahagia saat ini"),
            explanation = "Meskipun ada 'right now', kata kerja 'seem' tidak lazim memakai bentuk continuous, sehingga memakai 'doesn't seem'.",
            page = "hlm. 8", tags = listOf("seem", "happy", "right now")
        ),
        q(
            id = "egi5_u4_tr21", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I think Mary is Canadian, but I'm not sure.",
            hint = "'I think' = menurut saya / saya rasa.",
            answer = "Menurut saya Mary orang Kanada, tetapi saya tidak yakin.",
            alts = listOf("Saya kira Mary orang Kanada, tetapi saya tidak yakin", "Saya rasa Mary warga Kanada, tapi aku tidak yakin", "Menurutku Mary orang Kanada, tapi aku tidak yakin"),
            explanation = "Saat 'think' bermakna pendapat atau dugaan ('I think'), selalu gunakan Present simple (hlm. 8 bagian B).",
            page = "hlm. 8", tags = listOf("think", "Canadian", "sure")
        ),
        q(
            id = "egi5_u4_tr22", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "This room smells. Let's open a window.",
            hint = "'smells' = berbau.",
            answer = "Ruangan ini bau. Ayo buka jendela.",
            alts = listOf("Ruangan ini berbau. Mari kita buka jendela", "Kamar ini bau. Ayo buka jendela", "Ruangan ini bau, ayo kita buka jendelanya"),
            explanation = "Kata kerja indra 'smell' umumnya digunakan dalam Present simple ('smells') untuk menyatakan bau ruangan saat ini.",
            page = "hlm. 8", tags = listOf("room", "smells", "window")
        ),
        q(
            id = "egi5_u4_tr23", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "You look well today.",
            hint = "'look well' = terlihat sehat / baik.",
            answer = "Kamu terlihat sehat hari ini.",
            alts = listOf("Kamu tampak sehat hari ini", "Anda terlihat sehat hari ini", "Kamu terlihat baik hari ini"),
            explanation = "Menurut Unit 4 bagian D (hlm. 8), untuk penampilan/kondisi saat ini kita boleh memakai Present simple ('You look well today') maupun continuous ('You're looking well today').",
            page = "hlm. 8", tags = listOf("look well", "today")
        ),
        q(
            id = "egi5_u4_tr24", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "How are you feeling now?",
            hint = "'feeling' di sini merujuk pada kondisi saat ini.",
            answer = "Bagaimana perasaanmu sekarang?",
            alts = listOf("Apa kabarmu sekarang", "Bagaimana perasaan Anda sekarang", "Bagaimana kamu merasa sekarang"),
            explanation = "Kata kerja 'feel' bersifat fleksibel untuk kondisi saat ini: 'How are you feeling now?' dan 'How do you feel now?' sama-sama benar.",
            page = "hlm. 8", tags = listOf("feeling", "now")
        ),
        q(
            id = "egi5_u4_tr25", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Air consists mainly of nitrogen and oxygen.",
            hint = "'consists of' = terdiri dari.",
            answer = "Udara sebagian besar terdiri dari nitrogen dan oksigen.",
            alts = listOf("Udara terdiri terutama dari nitrogen dan oksigen", "Udara utamanya terdiri dari nitrogen dan oksigen"),
            explanation = "'Consist' adalah stative verb yang menyatakan komposisi/fakta ilmiah sehingga selalu memakai Present simple ('consists').",
            page = "hlm. 9", tags = listOf("air", "consists", "nitrogen", "oxygen")
        ),
        q(
            id = "egi5_u4_tr26", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "Alan says he's 90 years old, but nobody believes him.",
            hint = "'nobody' = tidak ada seorang pun (tunggal).",
            answer = "Alan bilang dia berusia 90 tahun, tetapi tidak ada yang mempercayainya.",
            alts = listOf("Alan mengatakan dia berumur 90 tahun, tetapi tidak ada seorang pun yang percaya padanya", "Alan berkata usianya 90 tahun, tapi tidak ada yang percaya dia"),
            explanation = "'Believe' adalah stative verb yang memakai Present simple, dan subjek 'nobody' bersifat tunggal sehingga kata kerjanya ditambah '-s' ('believes').",
            page = "hlm. 9", tags = listOf("nobody", "believes", "years old")
        ),
        q(
            id = "egi5_u4_tr27", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "That bottle contains two litres of water.",
            hint = "'contains' = berisi / mengandung.",
            answer = "Botol itu berisi dua liter air.",
            alts = listOf("Botol tersebut mengandung dua liter air", "Botol itu memuat dua liter air"),
            explanation = "'Contain' termasuk stative verb untuk isi/kandungan dan memakai Present simple ('contains').",
            page = "hlm. 8", tags = listOf("bottle", "contains", "litres")
        ),
        q(
            id = "egi5_u4_tr28", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "He doesn't recognise me with my new glasses.",
            hint = "'recognise' = mengenali.",
            answer = "Dia tidak mengenali saya dengan kacamata baru saya.",
            alts = listOf("Dia tidak mengenaliku dengan kacamata baruku", "Ia tidak mengenali saya dengan kacamata baru saya"),
            explanation = "'Recognise' (mengenali) adalah stative verb yang tidak lazim memakai bentuk continuous, sehingga memakai negatif Present simple ('doesn't recognise').",
            page = "hlm. 8", tags = listOf("recognise", "glasses")
        ),
        q(
            id = "egi5_u4_tr29", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "I can't understand why he's being so selfish. He isn't usually like that.",
            hint = "Kontras perilaku sementara ('is being') dengan sifat asli ('usually').",
            answer = "Saya tidak mengerti mengapa dia sedang bersikap begitu egois. Dia biasanya tidak seperti itu.",
            alts = listOf("Aku tidak mengerti kenapa dia bersikap begitu egois. Biasanya dia tidak seperti itu", "Saya tidak paham mengapa ia sedang bersikap sangat egois. Dia biasanya tidak begitu"),
            explanation = "Kalimat ini menggabungkan stative verb ('understand' dalam simple) dan perilaku sementara yang bisa dikontrol ('he's being so selfish').",
            page = "hlm. 8", tags = listOf("understand", "being", "selfish", "usually")
        ),
        q(
            id = "egi5_u4_tr30", type = QuestionType.TRANSLATE_EN_TO_ID,
            prompt = "She usually prefers juice, and right now she is drinking orange juice.",
            hint = "'prefers' (stative verb) vs 'is drinking' (aksi berlangsung sekarang).",
            answer = "Dia biasanya lebih suka jus, dan sekarang dia sedang minum jus jeruk.",
            alts = listOf("Dia biasanya lebih menyukai jus, dan saat ini dia sedang meminum jus jeruk", "Ia biasanya lebih suka jus, dan saat ini ia sedang minum jus jeruk"),
            explanation = "Kalimat ini memperlihatkan kontras inti Unit 4: stative verb 'prefer' memakai Present simple ('prefers'), sedangkan aksi fisik 'drink' memakai Present continuous ('is drinking').",
            page = "hlm. 8", tags = listOf("prefers", "drinking", "orange juice")
        )
    )
}
