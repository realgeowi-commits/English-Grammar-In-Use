package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 99 (Bagian 1) — English Grammar in Use - Fifth Edition, hlm. 198–199.
 * Adjectives: a nice new house, you look tired
 * Berisi 15 Pilihan Ganda + 15 Isi Bagian Kosong = 30 soal.
 */
internal object Egi5Unit99Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // --- 15 MULTIPLE CHOICE ---
        QuizQuestion(
            id = "egi5_u99_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the correct adjective order:",
            hint = "Opinion adjective ('nice') diletakkan di depan fact adjective ('new').",
            options = listOf("a nice new house", "a new nice house", "nice a new house", "a house nice new"),
            correctAnswer = "a nice new house",
            explanationId = "Opinion adjective ('nice') selalu di depan fact adjective ('new'). Sumber: English Grammar in Use - Fifth Edition, hlm. 198.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 198",
            vocabTags = listOf("adjective order")
        ),
        QuizQuestion(
            id = "egi5_u99_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "There is ___ in the dining room.",
            hint = "Urutan: Size → Shape → Material.",
            options = listOf(
                "a large round wooden table",
                "a wooden round large table",
                "a round wooden large table",
                "a large wooden round table"
            ),
            correctAnswer = "a large round wooden table",
            explanationId = "Urutan baku fact adjectives: Size (large) → Shape (round) → Material (wooden). Sumber: English Grammar in Use - Fifth Edition, hlm. 198.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 198",
            vocabTags = listOf("fact adjectives")
        ),
        QuizQuestion(
            id = "egi5_u99_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "He carried ___ to the conference.",
            hint = "Urutan: Size → Colour → Material.",
            options = listOf(
                "a small black leather briefcase",
                "a black leather small briefcase",
                "a leather small black briefcase",
                "a small leather black briefcase"
            ),
            correctAnswer = "a small black leather briefcase",
            explanationId = "Urutan baku: Size (small) → Colour (black) → Material (leather). Sumber: English Grammar in Use - Fifth Edition, hlm. 198.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 198",
            vocabTags = listOf("adjective order")
        ),
        QuizQuestion(
            id = "egi5_u99_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "We saw ___ at the antique auction.",
            hint = "Urutan: Age → Origin → Material.",
            options = listOf(
                "an old Japanese ceramic vase",
                "a Japanese old ceramic vase",
                "a ceramic old Japanese vase",
                "an old ceramic Japanese vase"
            ),
            correctAnswer = "an old Japanese ceramic vase",
            explanationId = "Urutan baku: Age (old) → Origin (Japanese) → Material (ceramic). Sumber: English Grammar in Use - Fifth Edition, hlm. 198.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 198",
            vocabTags = listOf("adjective order")
        ),
        QuizQuestion(
            id = "egi5_u99_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "They bought ___ by the river.",
            hint = "Opinion → Age → Material.",
            options = listOf(
                "a charming old stone cottage",
                "an old charming stone cottage",
                "a stone old charming cottage",
                "a charming stone old cottage"
            ),
            correctAnswer = "a charming old stone cottage",
            explanationId = "Opinion (charming) di depan Age (old) dan Material (stone). Sumber: English Grammar in Use - Fifth Edition, hlm. 198.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 198",
            vocabTags = listOf("opinion adjective")
        ),
        QuizQuestion(
            id = "egi5_u99_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "This fresh bread smells ___.",
            hint = "Setelah linking verb 'smell', gunakan adjective (bukan adverb).",
            options = listOf("wonderful", "wonderfully", "wonder", "wonders"),
            correctAnswer = "wonderful",
            explanationId = "Setelah linking verb 'smell', gunakan adjective: 'smells wonderful'. Sumber: English Grammar in Use - Fifth Edition, hlm. 199.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 199",
            vocabTags = listOf("linking verb")
        ),
        QuizQuestion(
            id = "egi5_u99_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "You look ___ today. Did you sleep well?",
            hint = "Setelah 'look' gunakan adjective.",
            options = listOf("tired", "tiredly", "tiringly", "tire"),
            correctAnswer = "tired",
            explanationId = "'Look' adalah linking verb sehingga diikuti adjective: 'You look tired.' Sumber: English Grammar in Use - Fifth Edition, hlm. 199.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 199",
            vocabTags = listOf("look tired")
        ),
        QuizQuestion(
            id = "egi5_u99_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "That plan sounds very ___.",
            hint = "Setelah 'sound' gunakan adjective.",
            options = listOf("practical", "practically", "practice", "practise"),
            correctAnswer = "practical",
            explanationId = "Setelah linking verb 'sound', gunakan adjective: 'sounds very practical'. Sumber: English Grammar in Use - Fifth Edition, hlm. 199.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 199",
            vocabTags = listOf("sound practical")
        ),
        QuizQuestion(
            id = "egi5_u99_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the correct phrase:",
            hint = "Letakkan 'the first' sebelum angka.",
            options = listOf("the first two days", "the two first days", "first the two days", "two the first days"),
            correctAnswer = "the first two days",
            explanationId = "Urutan yang benar adalah 'the first/last/next' sebelum angka: 'the first two days'. Sumber: English Grammar in Use - Fifth Edition, hlm. 199.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 199",
            vocabTags = listOf("the first two")
        ),
        QuizQuestion(
            id = "egi5_u99_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I will be travelling for ___.",
            hint = "Letakkan 'the next' sebelum 'few weeks'.",
            options = listOf("the next few weeks", "the few next weeks", "next the few weeks", "few the next weeks"),
            correctAnswer = "the next few weeks",
            explanationId = "Urutan baku adalah 'the next few weeks'. Sumber: English Grammar in Use - Fifth Edition, hlm. 199.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 199",
            vocabTags = listOf("the next few")
        ),
        QuizQuestion(
            id = "egi5_u99_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "She wore ___ to the wedding.",
            hint = "Opinion → Size/Length → Material.",
            options = listOf(
                "a lovely long silk scarf",
                "a silk long lovely scarf",
                "a long lovely silk scarf",
                "a lovely silk long scarf"
            ),
            correctAnswer = "a lovely long silk scarf",
            explanationId = "Opinion (lovely) → Size/Length (long) → Material (silk). Sumber: English Grammar in Use - Fifth Edition, hlm. 198.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 198",
            vocabTags = listOf("adjective order")
        ),
        QuizQuestion(
            id = "egi5_u99_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The chef served ___ as a starter.",
            hint = "Opinion → Temperature/Condition.",
            options = listOf("a delicious hot soup", "a hot delicious soup", "delicious a hot soup", "a soup delicious hot"),
            correctAnswer = "a delicious hot soup",
            explanationId = "Opinion ('delicious') selalu sebelum fact ('hot'). Sumber: English Grammar in Use - Fifth Edition, hlm. 198.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 198",
            vocabTags = listOf("opinion adjective")
        ),
        QuizQuestion(
            id = "egi5_u99_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "This mango tastes really ___.",
            hint = "Linking verb 'taste' diikuti adjective.",
            options = listOf("sweet", "sweetly", "sweetness", "sweets"),
            correctAnswer = "sweet",
            explanationId = "Setelah 'taste', gunakan adjective 'sweet' (bukan 'sweetly'). Sumber: English Grammar in Use - Fifth Edition, hlm. 199.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 199",
            vocabTags = listOf("taste sweet")
        ),
        QuizQuestion(
            id = "egi5_u99_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the correct order:",
            hint = "Urutan: Size → Age → Colour.",
            options = listOf("a big old white house", "a white old big house", "an old big white house", "a big white old house"),
            correctAnswer = "a big old white house",
            explanationId = "Urutan baku: Size (big) → Age (old) → Colour (white). Sumber: English Grammar in Use - Fifth Edition, hlm. 198.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 198",
            vocabTags = listOf("adjective order")
        ),
        QuizQuestion(
            id = "egi5_u99_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the correct order:",
            hint = "Age → Origin.",
            options = listOf("a young Spanish engineer", "a Spanish young engineer", "young a Spanish engineer", "an engineer young Spanish"),
            correctAnswer = "a young Spanish engineer",
            explanationId = "Urutan baku: Age (young) → Origin (Spanish). Sumber: English Grammar in Use - Fifth Edition, hlm. 198.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 198",
            vocabTags = listOf("age origin")
        ),

        // --- 15 FILL IN THE BLANK ---
        QuizQuestion(
            id = "egi5_u99_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Reorder: a (new / nice) bicycle → a ___ bicycle.",
            hint = "Opinion di depan fact (2 kata).",
            correctAnswer = "nice new",
            explanationId = "Opinion ('nice') mendahului fact ('new'). Sumber: English Grammar in Use - Fifth Edition, hlm. 198.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 198",
            vocabTags = listOf("nice new")
        ),
        QuizQuestion(
            id = "egi5_u99_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Reorder: a (wooden / large) desk → a ___ desk.",
            hint = "Size di depan Material (2 kata).",
            correctAnswer = "large wooden",
            explanationId = "Size ('large') mendahului Material ('wooden'). Sumber: English Grammar in Use - Fifth Edition, hlm. 198.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 198",
            vocabTags = listOf("large wooden")
        ),
        QuizQuestion(
            id = "egi5_u99_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Reorder: a (leather / black) jacket → a ___ jacket.",
            hint = "Colour di depan Material (2 kata).",
            correctAnswer = "black leather",
            explanationId = "Colour ('black') mendahului Material ('leather'). Sumber: English Grammar in Use - Fifth Edition, hlm. 198.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 198",
            vocabTags = listOf("black leather")
        ),
        QuizQuestion(
            id = "egi5_u99_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Reorder: an (Italian / old) song → an ___ song.",
            hint = "Age di depan Origin (2 kata).",
            correctAnswer = "old Italian",
            explanationId = "Age ('old') mendahului Origin ('Italian'). Sumber: English Grammar in Use - Fifth Edition, hlm. 198.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 198",
            vocabTags = listOf("old Italian")
        ),
        QuizQuestion(
            id = "egi5_u99_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Reorder: a (round / small) mirror → a ___ mirror.",
            hint = "Size di depan Shape (2 kata).",
            correctAnswer = "small round",
            explanationId = "Size ('small') mendahului Shape ('round'). Sumber: English Grammar in Use - Fifth Edition, hlm. 198.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 198",
            vocabTags = listOf("small round")
        ),
        QuizQuestion(
            id = "egi5_u99_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "This coffee tastes ___. (bitter / bitterly)",
            hint = "Setelah linking verb 'taste', gunakan adjective.",
            correctAnswer = "bitter",
            explanationId = "Gunakan adjective 'bitter' setelah 'taste'. Sumber: English Grammar in Use - Fifth Edition, hlm. 199.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 199",
            vocabTags = listOf("linking verb")
        ),
        QuizQuestion(
            id = "egi5_u99_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "The silk scarf feels very ___. (soft / softly)",
            hint = "Setelah 'feel', gunakan adjective.",
            correctAnswer = "soft",
            explanationId = "'Feel' adalah linking verb → diikuti adjective 'soft'. Sumber: English Grammar in Use - Fifth Edition, hlm. 199.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 199",
            vocabTags = listOf("feels soft")
        ),
        QuizQuestion(
            id = "egi5_u99_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Your idea sounds ___. (great / greatly)",
            hint = "Setelah 'sound', gunakan adjective.",
            correctAnswer = "great",
            explanationId = "'Sound' diikuti adjective: 'sounds great'. Sumber: English Grammar in Use - Fifth Edition, hlm. 199.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 199",
            vocabTags = listOf("sounds great")
        ),
        QuizQuestion(
            id = "egi5_u99_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Reorder: the (two / first) chapters → the ___ chapters.",
            hint = "Kata urutan sebelum angka (2 kata).",
            correctAnswer = "first two",
            explanationId = "Gunakan 'the first two chapters'. Sumber: English Grammar in Use - Fifth Edition, hlm. 199.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 199",
            vocabTags = listOf("first two")
        ),
        QuizQuestion(
            id = "egi5_u99_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Reorder: the (few / next) days → the ___ days.",
            hint = "'the next' sebelum 'few' (2 kata).",
            correctAnswer = "next few",
            explanationId = "Urutan baku adalah 'the next few days'. Sumber: English Grammar in Use - Fifth Edition, hlm. 199.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 199",
            vocabTags = listOf("next few")
        ),
        QuizQuestion(
            id = "egi5_u99_q26",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Reorder: a (red / cotton) shirt → a ___ shirt.",
            hint = "Colour di depan Material (2 kata).",
            correctAnswer = "red cotton",
            explanationId = "Colour ('red') mendahului Material ('cotton'). Sumber: English Grammar in Use - Fifth Edition, hlm. 198.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 198",
            vocabTags = listOf("red cotton")
        ),
        QuizQuestion(
            id = "egi5_u99_q27",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Reorder: a (lovely / warm) sweater → a ___ sweater.",
            hint = "Opinion di depan fact (2 kata).",
            correctAnswer = "lovely warm",
            explanationId = "Opinion ('lovely') mendahului fact ('warm'). Sumber: English Grammar in Use - Fifth Edition, hlm. 198.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 198",
            vocabTags = listOf("lovely warm")
        ),
        QuizQuestion(
            id = "egi5_u99_q28",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Reorder: a (tall / glass) building → a ___ building.",
            hint = "Size di depan Material (2 kata).",
            correctAnswer = "tall glass",
            explanationId = "Size ('tall') mendahului Material ('glass'). Sumber: English Grammar in Use - Fifth Edition, hlm. 198.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 198",
            vocabTags = listOf("tall glass")
        ),
        QuizQuestion(
            id = "egi5_u99_q29",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "He seemed very ___ after hearing the result. (calm / calmly)",
            hint = "Setelah 'seem', gunakan adjective.",
            correctAnswer = "calm",
            explanationId = "'Seem' adalah linking verb → diikuti adjective 'calm'. Sumber: English Grammar in Use - Fifth Edition, hlm. 199.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 199",
            vocabTags = listOf("seemed calm")
        ),
        QuizQuestion(
            id = "egi5_u99_q30",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 99,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Reorder: an (old / green) suitcase → an ___ suitcase.",
            hint = "Age di depan Colour (2 kata).",
            correctAnswer = "old green",
            explanationId = "Age ('old') mendahului Colour ('green'). Sumber: English Grammar in Use - Fifth Edition, hlm. 198.",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 198",
            vocabTags = listOf("old green")
        )
    )
}
