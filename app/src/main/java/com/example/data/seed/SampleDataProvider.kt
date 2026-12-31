package com.example.data.seed

import com.example.domain.model.BookInfo
import com.example.domain.model.GrammarUnit
import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

object SampleDataProvider {

    const val BOOK_EGI5 = "egi5"
    const val BOOK_EGI4 = "egi4"
    const val BOOK_VOCAB = "vocab_builder"

    val books: List<BookInfo> = listOf(
        BookInfo(
            id = BOOK_EGI5,
            title = "English Grammar in Use – 5th Edition",
            shortTitle = "Grammar in Use 5th Ed.",
            author = "Raymond Murphy",
            description = "Panduan grammar tingkat menengah dengan 145 unit lengkap. Seluruh Unit 1–145 sudah siap dimainkan (8.344 soal pilihan ganda, isian, & terjemahan).",
            totalUnits = 145,
            sampleUnitsAvailable = 145,
            accentColorHex = 0xFF1A6CF0,
            badgeText = "Unit 1–145 Aktif"
        ),
        BookInfo(
            id = BOOK_EGI4,
            title = "English Grammar in Use – 4th Edition",
            shortTitle = "Grammar in Use 4th Ed.",
            author = "Raymond Murphy",
            description = "Edisi klasik dengan struktur 145 unit setara. Dilengkapi latihan pemanasan awal pada Unit 1 & Unit 2.",
            totalUnits = 145,
            sampleUnitsAvailable = 2,
            accentColorHex = 0xFF00A896,
            badgeText = "Sampel Unit 1–2"
        ),
        BookInfo(
            id = BOOK_VOCAB,
            title = "Kosakata / Vocabulary Builder",
            shortTitle = "Vocabulary Builder",
            author = "Tim English Grammar Learn",
            description = "Kumpulan latihan kosakata Inggris–Indonesia kontekstual untuk aktivitas harian, belajar, dan dunia kerja.",
            totalUnits = 12,
            sampleUnitsAvailable = 2,
            accentColorHex = 0xFFF59E0B,
            badgeText = "2 Unit Aktif"
        )
    )

    fun getBookById(bookId: String): BookInfo =
        books.firstOrNull { it.id == bookId } ?: books.first()

    private val egiUnitTitles: List<Triple<Int, String, String>> = listOf(
        Triple(1, "Present continuous (I am doing)", "Present and past"),
        Triple(2, "Present simple (I do)", "Present and past"),
        Triple(3, "Present continuous and present simple 1", "Present and past"),
        Triple(4, "Present continuous and present simple 2", "Present and past"),
        Triple(5, "Past simple (I did)", "Present and past"),
        Triple(6, "Past continuous (I was doing)", "Present and past"),
        Triple(7, "Present perfect 1 (I have done)", "Present perfect and past"),
        Triple(8, "Present perfect 2 (I have done)", "Present perfect and past"),
        Triple(9, "Present perfect continuous (I have been doing)", "Present perfect and past"),
        Triple(10, "Present perfect continuous and simple", "Present perfect and past"),
        Triple(11, "how long have you (been) ... ?", "Present perfect and past"),
        Triple(12, "for and since / when ... ? and how long ... ?", "Present perfect and past"),
        Triple(13, "Present perfect and past 1", "Present perfect and past"),
        Triple(14, "Present perfect and past 2", "Present perfect and past"),
        Triple(15, "Past perfect (I had done)", "Present perfect and past"),
        Triple(16, "Past perfect continuous (I had been doing)", "Present perfect and past"),
        Triple(17, "have and have got", "Present perfect and past"),
        Triple(18, "used to (do)", "Present perfect and past"),
        Triple(19, "Present tenses (I am doing / I do) for the future", "Future"),
        Triple(20, "I'm going to (do)", "Future"),
        Triple(21, "will and shall 1", "Future"),
        Triple(22, "will and shall 2", "Future"),
        Triple(23, "I will and I'm going to", "Future"),
        Triple(24, "will be doing and will have done", "Future"),
        Triple(25, "when I do and when I've done / if and when", "Future"),
        Triple(26, "can, could and (be) able to", "Modals"),
        Triple(27, "could (do) and could have (done)", "Modals"),
        Triple(28, "must and can't", "Modals"),
        Triple(29, "may and might 1", "Modals"),
        Triple(30, "may and might 2", "Modals"),
        Triple(31, "have to and must", "Modals"),
        Triple(32, "must mustn't needn't", "Modals"),
        Triple(33, "should 1", "Modals"),
        Triple(34, "should 2", "Modals"),
        Triple(35, "I'd better ... / it's time ...", "Modals"),
        Triple(36, "would", "Modals"),
        Triple(37, "can/could/would you ... ? (Requests & offers)", "Modals"),
        Triple(38, "if I do ... and if I did ...", "If and wish"),
        Triple(39, "if I knew ... / I wish I knew ...", "If and wish"),
        Triple(40, "if I had known ... / I wish I had known ...", "If and wish"),
        Triple(41, "wish", "If and wish"),
        Triple(42, "Passive 1 (is done / was done)", "Passive"),
        Triple(43, "Passive 2 (be done / been done / being done)", "Passive"),
        Triple(44, "Passive 3", "Passive"),
        Triple(45, "it is said that ... / he is said to ...", "Passive"),
        Triple(46, "have something done", "Passive"),
        Triple(47, "Reported speech 1 (he said that ...)", "Reported speech"),
        Triple(48, "Reported speech 2", "Reported speech"),
        Triple(49, "Questions 1", "Questions and auxiliary verbs"),
        Triple(50, "Questions 2 (do you know where ... ?)", "Questions and auxiliary verbs"),
        Triple(51, "Auxiliary verbs (have/do/can etc.)", "Questions and auxiliary verbs"),
        Triple(52, "Question tags (do you? isn't it? etc.)", "Questions and auxiliary verbs"),
        Triple(53, "Verb + -ing (enjoy doing / stop doing)", "-ing and to ..."),
        Triple(54, "Verb + to ... (decide to ... / forget to ...)", "-ing and to ..."),
        Triple(55, "Verb (+ object) + to ...", "-ing and to ..."),
        Triple(56, "Verb + -ing or to ... 1", "-ing and to ..."),
        Triple(57, "Verb + -ing or to ... 2", "-ing and to ..."),
        Triple(58, "Verb + -ing or to ... 3", "-ing and to ..."),
        Triple(59, "prefer and would rather", "-ing and to ..."),
        Triple(60, "Preposition + -ing", "-ing and to ..."),
        Triple(61, "be/get used to ...", "-ing and to ..."),
        Triple(62, "Verb + preposition + -ing", "-ing and to ..."),
        Triple(63, "there's no point in -ing ...", "-ing and to ..."),
        Triple(64, "to ..., for ... and so that ...", "-ing and to ..."),
        Triple(65, "Adjective + to ...", "-ing and to ..."),
        Triple(66, "to ... (afraid to do) and preposition + -ing", "-ing and to ..."),
        Triple(67, "see somebody do and see somebody doing", "-ing and to ..."),
        Triple(68, "-ing clauses", "-ing and to ..."),
        Triple(69, "Countable and uncountable 1", "Articles and nouns"),
        Triple(70, "Countable and uncountable 2", "Articles and nouns"),
        Triple(71, "Countable nouns with a/an and some", "Articles and nouns"),
        Triple(72, "a/an and the", "Articles and nouns"),
        Triple(73, "the 1", "Articles and nouns"),
        Triple(74, "the 2 (school / the school etc.)", "Articles and nouns"),
        Triple(75, "the 3 (children / the children)", "Articles and nouns"),
        Triple(76, "the 4 (the giraffe / the telephone)", "Articles and nouns"),
        Triple(77, "Names with and without the 1", "Articles and nouns"),
        Triple(78, "Names with and without the 2", "Articles and nouns"),
        Triple(79, "Singular and plural", "Articles and nouns"),
        Triple(80, "Noun + noun (a tennis ball)", "Articles and nouns"),
        Triple(81, "-'s and of ...", "Articles and nouns"),
        Triple(82, "myself/yourself/themselves", "Pronouns and determiners"),
        Triple(83, "a friend of mine / my own house", "Pronouns and determiners"),
        Triple(84, "there ... and it ...", "Pronouns and determiners"),
        Triple(85, "some and any", "Pronouns and determiners"),
        Triple(86, "no/none/any / nothing/nobody", "Pronouns and determiners"),
        Triple(87, "much, many, little, few, a lot, plenty", "Pronouns and determiners"),
        Triple(88, "all / all of / most / most of", "Pronouns and determiners"),
        Triple(89, "both / both of / neither / either", "Pronouns and determiners"),
        Triple(90, "all / every / whole", "Pronouns and determiners"),
        Triple(91, "each and every", "Pronouns and determiners"),
        Triple(92, "Relative clauses 1: who/that/which", "Relative clauses"),
        Triple(93, "Relative clauses 2: with and without who/that/which", "Relative clauses"),
        Triple(94, "Relative clauses 3: whose/whom/where", "Relative clauses"),
        Triple(95, "Relative clauses 4: extra information clauses 1", "Relative clauses"),
        Triple(96, "Relative clauses 5: extra information clauses 2", "Relative clauses"),
        Triple(97, "-ing and -ed clauses", "Relative clauses"),
        Triple(98, "Adjectives ending in -ing and -ed", "Adjectives and adverbs"),
        Triple(99, "Adjectives: a nice new house", "Adjectives and adverbs"),
        Triple(100, "Adjectives and adverbs 1 (quick/quickly)", "Adjectives and adverbs"),
        Triple(101, "Adjectives and adverbs 2 (well/fast/late)", "Adjectives and adverbs"),
        Triple(102, "so and such", "Adjectives and adverbs"),
        Triple(103, "enough and too", "Adjectives and adverbs"),
        Triple(104, "quite, pretty, rather and fairly", "Adjectives and adverbs"),
        Triple(105, "Comparative 1 (cheaper, more expensive)", "Adjectives and adverbs"),
        Triple(106, "Comparative 2 (much better / any better)", "Adjectives and adverbs"),
        Triple(107, "Comparative 3 (as ... as / than)", "Adjectives and adverbs"),
        Triple(108, "Superlative (the longest / the most enjoyable)", "Adjectives and adverbs"),
        Triple(109, "Word order 1: verb + object; place and time", "Adjectives and adverbs"),
        Triple(110, "Word order 2: adverbs with the verb", "Adjectives and adverbs"),
        Triple(111, "still / any more / yet / already", "Adjectives and adverbs"),
        Triple(112, "even", "Adjectives and adverbs"),
        Triple(113, "although / though / even though / in spite of", "Conjunctions and prepositions"),
        Triple(114, "in case", "Conjunctions and prepositions"),
        Triple(115, "unless / as long as / provided", "Conjunctions and prepositions"),
        Triple(116, "as (as I walked ... / as I was ...)", "Conjunctions and prepositions"),
        Triple(117, "like and as", "Conjunctions and prepositions"),
        Triple(118, "like / as if", "Conjunctions and prepositions"),
        Triple(119, "during / for / while", "Conjunctions and prepositions"),
        Triple(120, "by and until / by the time ...", "Conjunctions and prepositions"),
        Triple(121, "at/on/in (time)", "Prepositions"),
        Triple(122, "on time and in time / at the end and in the end", "Prepositions"),
        Triple(123, "in/at/on (position) 1", "Prepositions"),
        Triple(124, "in/at/on (position) 2", "Prepositions"),
        Triple(125, "in/at/on (position) 3", "Prepositions"),
        Triple(126, "to, at, in and into", "Prepositions"),
        Triple(127, "in/on/at (other uses)", "Prepositions"),
        Triple(128, "by", "Prepositions"),
        Triple(129, "Noun + preposition", "Prepositions"),
        Triple(130, "Adjective + preposition 1", "Prepositions"),
        Triple(131, "Adjective + preposition 2", "Prepositions"),
        Triple(132, "Verb + preposition 1", "Prepositions"),
        Triple(133, "Verb + preposition 2", "Prepositions"),
        Triple(134, "Verb + preposition 3", "Prepositions"),
        Triple(135, "Verb + preposition 4", "Prepositions"),
        Triple(136, "Verb + preposition 5", "Prepositions"),
        Triple(137, "Phrasal verbs 1: Introduction", "Phrasal verbs"),
        Triple(138, "Phrasal verbs 2: in/out", "Phrasal verbs"),
        Triple(139, "Phrasal verbs 3: out", "Phrasal verbs"),
        Triple(140, "Phrasal verbs 4: on/off 1", "Phrasal verbs"),
        Triple(141, "Phrasal verbs 5: on/off 2", "Phrasal verbs"),
        Triple(142, "Phrasal verbs 6: up/down", "Phrasal verbs"),
        Triple(143, "Phrasal verbs 7: up 1", "Phrasal verbs"),
        Triple(144, "Phrasal verbs 8: up 2", "Phrasal verbs"),
        Triple(145, "Phrasal verbs 9: away/back", "Phrasal verbs")
    )

    private val vocabUnitTitles: List<Triple<Int, String, String>> = listOf(
        Triple(1, "Daily Routines & Study Life", "Kehidupan Sehari-hari"),
        Triple(2, "Workplace & Communication", "Karier & Komunikasi"),
        Triple(3, "Travel & Transportation", "Perjalanan"),
        Triple(4, "Food, Cooking & Dining", "Kuliner"),
        Triple(5, "Health, Fitness & Wellbeing", "Kesehatan"),
        Triple(6, "Technology & Digital World", "Teknologi"),
        Triple(7, "Shopping & Finance", "Belanja & Keuangan"),
        Triple(8, "Weather, Nature & Environment", "Alam & Lingkungan"),
        Triple(9, "Home, Furniture & Neighborhood", "Rumah"),
        Triple(10, "Emotions, Opinions & Habits", "Ekspresi Diri"),
        Triple(11, "Academic Verbs & Writing", "Akademik"),
        Triple(12, "Common Phrasal Verbs", "Phrasal Verbs")
    )

    fun getUnitsForBook(bookId: String): List<GrammarUnit> {
        return when (bookId) {
            BOOK_VOCAB -> vocabUnitTitles.map { (num, title, section) ->
                val count = getQuestionsForUnit(bookId, num).size
                val lesson = LessonDataProvider.getLesson(bookId, num)
                GrammarUnit(
                    bookId = bookId,
                    unitNumber = num,
                    title = title,
                    subtitle = if (count > 0) "Kosakata praktis Inggris–Indonesia" else "Bank soal segera ditambahkan",
                    pageRange = "Modul $num",
                    sectionName = section,
                    availableQuestions = count,
                    plannedCapacity = 50,
                    lessonContent = lesson
                )
            }
            else -> egiUnitTitles.map { (num, title, section) ->
                val startPage = num * 2
                val count = getQuestionsForUnit(bookId, num).size
                val lesson = LessonDataProvider.getLesson(bookId, num)
                GrammarUnit(
                    bookId = bookId,
                    unitNumber = num,
                    title = title,
                    subtitle = if (count > 0) "Sampel soal siap dikerjakan" else "Struktur siap untuk 50–100 soal",
                    pageRange = "hlm. $startPage–${startPage + 1}",
                    sectionName = section,
                    availableQuestions = count,
                    plannedCapacity = 100,
                    lessonContent = lesson
                )
            }
        }
    }

    fun getUnitTitle(bookId: String, unitNumber: Int): String =
        getUnitsForBook(bookId).firstOrNull { it.unitNumber == unitNumber }?.title
            ?: "Unit $unitNumber"

    fun getQuestionsForUnit(bookId: String, unitNumber: Int): List<QuizQuestion> = when (bookId) {
        BOOK_EGI5 -> when (unitNumber) {
            1 -> Egi5Unit1Questions.questions + Egi5TranslationQuestions1To6.unit1
            2 -> Egi5Unit2Questions.questions + Egi5TranslationQuestions1To6.unit2
            3 -> Egi5Unit3Questions.questions + Egi5TranslationQuestions1To6.unit3
            4 -> Egi5Unit4Questions.questions + Egi5TranslationQuestions1To6.unit4
            5 -> Egi5Unit5Questions.questions + Egi5TranslationQuestions1To6.unit5
            6 -> Egi5Unit6Questions.questions + Egi5TranslationQuestions1To6.unit6
            7 -> Egi5Unit7Questions.questions + Egi5TranslationQuestions7To12.unit7
            8 -> Egi5Unit8Questions.questions + Egi5TranslationQuestions7To12.unit8
            9 -> Egi5Unit9Questions.questions + Egi5TranslationQuestions7To12.unit9
            10 -> Egi5Unit10Questions.questions + Egi5TranslationQuestions7To12.unit10
            11 -> Egi5Unit11Questions.questions + Egi5TranslationQuestions7To12.unit11
            12 -> Egi5Unit12Questions.questions + Egi5TranslationQuestions7To12.unit12
            13 -> Egi5Unit13Questions.questions
            14 -> Egi5Unit14Questions.questions
            15 -> Egi5Unit15Questions.questions
            16 -> Egi5Unit16Questions.questions
            17 -> Egi5Unit17Questions.questions + Egi5Unit17TranslationQuestions.questions
            18 -> Egi5Unit18Questions.questions + Egi5Unit18TranslationQuestions.questions
            19 -> Egi5Unit19Questions.questions + Egi5Unit19TranslationQuestions.questions
            20 -> Egi5Unit20Questions.questions + Egi5Unit20TranslationQuestions.questions
            21 -> Egi5Unit21Questions.questions + Egi5Unit21TranslationQuestions.questions
            22 -> Egi5Unit22Questions.questions + Egi5Unit22TranslationQuestions.questions
            23 -> Egi5Unit23Questions.questions + Egi5Unit23TranslationQuestions.questions
            24 -> Egi5Unit24Questions.questions + Egi5Unit24TranslationQuestions.questions
            25 -> Egi5Unit25Questions.questions + Egi5Unit25TranslationQuestions.questions
            26 -> Egi5Unit26Questions.questions + Egi5Unit26TranslationQuestions.questions
            27 -> Egi5Unit27Questions.questions + Egi5Unit27TranslationQuestions.questions
            28 -> Egi5Unit28Questions.questions + Egi5Unit28TranslationQuestions.questions
            29 -> Egi5Unit29Questions.questions + Egi5Unit29TranslationQuestions.questions
            30 -> Egi5Unit30Questions.questions + Egi5Unit30TranslationQuestions.questions
            31 -> Egi5Unit31Questions.questions + Egi5Unit31TranslationQuestions.questions
            32 -> Egi5Unit32Questions.questions + Egi5Unit32TranslationQuestions.questions
            33 -> Egi5Unit33Questions.questions + Egi5Unit33TranslationQuestions.questions
            34 -> Egi5Unit34Questions.questions + Egi5Unit34TranslationQuestions.questions
            35 -> Egi5Unit35Questions.questions + Egi5Unit35TranslationQuestions.questions
            36 -> Egi5Unit36Questions.questions + Egi5Unit36TranslationQuestions.questions
            37 -> Egi5Unit37Questions.questions + Egi5Unit37TranslationQuestions.questions
            38 -> Egi5Unit38Questions.questions + Egi5Unit38TranslationQuestions.questions
            39 -> Egi5Unit39Questions.questions + Egi5Unit39TranslationQuestions.questions
            40 -> Egi5Unit40Questions.questions + Egi5Unit40TranslationQuestions.questions
            41 -> Egi5Unit41Questions.questions + Egi5Unit41TranslationQuestions.questions
            42 -> Egi5Unit42Questions.questions + Egi5Unit42TranslationQuestions.questions
            43 -> Egi5Unit43Questions.questions + Egi5Unit43TranslationQuestions.questions
            44 -> Egi5Unit44Questions.questions + Egi5Unit44TranslationQuestions.questions
            45 -> Egi5Unit45Questions.questions + Egi5Unit45TranslationQuestions.questions
            46 -> Egi5Unit46Questions.questions + Egi5Unit46TranslationQuestions.questions
            47 -> Egi5Unit47Questions.questions + Egi5Unit47TranslationQuestions.questions
            48 -> Egi5Unit48Questions.questions + Egi5Unit48TranslationQuestions.questions
            49 -> Egi5Unit49Questions.questions + Egi5Unit49TranslationQuestions.questions
            50 -> Egi5Unit50Questions.questions + Egi5Unit50TranslationQuestions.questions
            51 -> Egi5Unit51Questions.questions + Egi5Unit51TranslationQuestions.questions
            52 -> Egi5Unit52Questions.questions + Egi5Unit52TranslationQuestions.questions
            53 -> Egi5Unit53Questions.questions + Egi5Unit53TranslationQuestions.questions
            54 -> Egi5Unit54Questions.questions + Egi5Unit54TranslationQuestions.questions
            55 -> Egi5Unit55Questions.questions + Egi5Unit55TranslationQuestions.questions
            56 -> Egi5Unit56Questions.questions + Egi5Unit56TranslationQuestions.questions
            57 -> Egi5Unit57Questions.questions + Egi5Unit57TranslationQuestions.questions
            58 -> Egi5Unit58Questions.questions + Egi5Unit58TranslationQuestions.questions
            59 -> Egi5Unit59Questions.questions + Egi5Unit59TranslationQuestions.questions
            60 -> Egi5Unit60Questions.questions + Egi5Unit60TranslationQuestions.questions
            61 -> Egi5Unit61Questions.questions + Egi5Unit61TranslationQuestions.questions
            62 -> Egi5Unit62Questions.questions + Egi5Unit62TranslationQuestions.questions
            63 -> Egi5Unit63Questions.questions + Egi5Unit63TranslationQuestions.questions
            64 -> Egi5Unit64Questions.questions + Egi5Unit64TranslationQuestions.questions
            65 -> Egi5Unit65Questions.questions + Egi5Unit65TranslationQuestions.questions
            66 -> Egi5Unit66Questions.questions + Egi5Unit66TranslationQuestions.questions
            67 -> Egi5Unit67Questions.questions + Egi5Unit67TranslationQuestions.questions
            68 -> Egi5Unit68Questions.questions + Egi5Unit68TranslationQuestions.questions
            69 -> Egi5Unit69Questions.questions + Egi5Unit69TranslationQuestions.questions
            70 -> Egi5Unit70Questions.questions + Egi5Unit70TranslationQuestions.questions
            71 -> Egi5Unit71Questions.questions + Egi5Unit71TranslationQuestions.questions
            72 -> Egi5Unit72Questions.questions + Egi5Unit72TranslationQuestions.questions
            73 -> Egi5Unit73Questions.questions + Egi5Unit73TranslationQuestions.questions
            74 -> Egi5Unit74Questions.questions + Egi5Unit74TranslationQuestions.questions
            75 -> Egi5Unit75Questions.questions + Egi5Unit75TranslationQuestions.questions
            76 -> Egi5Unit76Questions.questions + Egi5Unit76TranslationQuestions.questions
            77 -> Egi5Unit77Questions.questions + Egi5Unit77TranslationQuestions.questions
            78 -> Egi5Unit78Questions.questions + Egi5Unit78TranslationQuestions.questions
            79 -> Egi5Unit79Questions.questions + Egi5Unit79TranslationQuestions.questions
            80 -> Egi5Unit80Questions.questions + Egi5Unit80TranslationQuestions.questions
            81 -> Egi5Unit81Questions.questions + Egi5Unit81TranslationQuestions.questions
            82 -> Egi5Unit82Questions.questions + Egi5Unit82TranslationQuestions.questions
            83 -> Egi5Unit83Questions.questions + Egi5Unit83TranslationQuestions.questions
            84 -> Egi5Unit84Questions.questions + Egi5Unit84TranslationQuestions.questions
            85 -> Egi5Unit85Questions.questions + Egi5Unit85TranslationQuestions.questions
            86 -> Egi5Unit86Questions.questions + Egi5Unit86TranslationQuestions.questions
            87 -> Egi5Unit87Questions.questions + Egi5Unit87TranslationQuestions.questions
            88 -> Egi5Unit88Questions.questions + Egi5Unit88TranslationQuestions.questions
            89 -> Egi5Unit89Questions.questions + Egi5Unit89TranslationQuestions.questions
            90 -> Egi5Unit90Questions.questions + Egi5Unit90TranslationQuestions.questions
            91 -> Egi5Unit91Questions.questions + Egi5Unit91TranslationQuestions.questions
            92 -> Egi5Unit92Questions.questions + Egi5Unit92TranslationQuestions.questions
            93 -> Egi5Unit93Questions.questions + Egi5Unit93TranslationQuestions.questions
            94 -> Egi5Unit94Questions.questions + Egi5Unit94TranslationQuestions.questions
            95 -> Egi5Unit95Questions.questions + Egi5Unit95TranslationQuestions.questions
            96 -> Egi5Unit96Questions.questions + Egi5Unit96TranslationQuestions.questions
            97 -> Egi5Unit97Questions.questions + Egi5Unit97TranslationQuestions.questions
            98 -> Egi5Unit98Questions.questions + Egi5Unit98TranslationQuestions.questions
            99 -> Egi5Unit99Questions.questions + Egi5Unit99TranslationQuestions.questions
            100 -> Egi5Unit100Questions.questions + Egi5Unit100TranslationQuestions.questions
            101 -> Egi5Unit101Questions.questions + Egi5Unit101TranslationQuestions.questions
            102 -> Egi5Unit102Questions.questions + Egi5Unit102TranslationQuestions.questions
            103 -> Egi5Unit103Questions.questions + Egi5Unit103TranslationQuestions.questions
            104 -> Egi5Unit104Questions.questions + Egi5Unit104TranslationQuestions.questions
            105 -> Egi5Unit105Questions.questions + Egi5Unit105TranslationQuestions.questions
            106 -> Egi5Unit106Questions.questions + Egi5Unit106TranslationQuestions.questions
            107 -> Egi5Unit107Questions.questions + Egi5Unit107TranslationQuestions.questions
            108 -> Egi5Unit108Questions.questions + Egi5Unit108TranslationQuestions.questions
            109 -> Egi5Unit109Questions.questions + Egi5Unit109TranslationQuestions.questions
            110 -> Egi5Unit110Questions.questions + Egi5Unit110TranslationQuestions.questions
            111 -> Egi5Unit111Questions.questions + Egi5Unit111TranslationQuestions.questions
            112 -> Egi5Unit112Questions.questions + Egi5Unit112TranslationQuestions.questions
            113 -> Egi5Unit113Questions.questions + Egi5Unit113TranslationQuestions.questions
            114 -> Egi5Unit114Questions.questions + Egi5Unit114TranslationQuestions.questions
            115 -> Egi5Unit115Questions.questions + Egi5Unit115TranslationQuestions.questions
            116 -> Egi5Unit116Questions.questions + Egi5Unit116TranslationQuestions.questions
            117 -> Egi5Unit117Questions.questions + Egi5Unit117TranslationQuestions.questions
            118 -> Egi5Unit118Questions.questions + Egi5Unit118TranslationQuestions.questions
            119 -> Egi5Unit119Questions.questions + Egi5Unit119TranslationQuestions.questions
            120 -> Egi5Unit120Questions.questions + Egi5Unit120TranslationQuestions.questions
            121 -> Egi5Unit121Questions.questions + Egi5Unit121TranslationQuestions.questions
            122 -> Egi5Unit122Questions.questions + Egi5Unit122TranslationQuestions.questions
            123 -> Egi5Unit123Questions.questions + Egi5Unit123TranslationQuestions.questions
            124 -> Egi5Unit124Questions.questions + Egi5Unit124TranslationQuestions.questions
            125 -> Egi5Unit125Questions.questions + Egi5Unit125TranslationQuestions.questions
            126 -> Egi5Unit126Questions.questions + Egi5Unit126TranslationQuestions.questions
            127 -> Egi5Unit127Questions.questions + Egi5Unit127TranslationQuestions.questions
            128 -> Egi5Unit128Questions.questions + Egi5Unit128TranslationQuestions.questions
            129 -> Egi5Unit129Questions.questions + Egi5Unit129TranslationQuestions.questions
            130 -> Egi5Unit130Questions.questions + Egi5Unit130TranslationQuestions.questions
            131 -> Egi5Unit131Questions.questions + Egi5Unit131TranslationQuestions.questions
            132 -> Egi5Unit132Questions.questions + Egi5Unit132TranslationQuestions.questions
            133 -> Egi5Unit133Questions.questions + Egi5Unit133TranslationQuestions.questions
            134 -> Egi5Unit134Questions.questions + Egi5Unit134TranslationQuestions.questions
            135 -> Egi5Unit135Questions.questions + Egi5Unit135TranslationQuestions.questions
            136 -> Egi5Unit136Questions.questions + Egi5Unit136TranslationQuestions.questions
            137 -> Egi5Unit137Questions.questions + Egi5Unit137TranslationQuestions.questions
            138 -> Egi5Unit138Questions.questions + Egi5Unit138TranslationQuestions.questions
            139 -> Egi5Unit139Questions.questions + Egi5Unit139TranslationQuestions.questions
            140 -> Egi5Unit140Questions.questions + Egi5Unit140TranslationQuestions.questions
            141 -> Egi5Unit141Questions.questions + Egi5Unit141TranslationQuestions.questions
            142 -> Egi5Unit142Questions.questions + Egi5Unit142TranslationQuestions.questions
            143 -> Egi5Unit143Questions.questions + Egi5Unit143TranslationQuestions.questions
            144 -> Egi5Unit144Questions.questions + Egi5Unit144TranslationQuestions.questions
            145 -> Egi5Unit145Questions.questions + Egi5Unit145TranslationQuestions.questions
            else -> emptyList()
        }
        BOOK_EGI4 -> when (unitNumber) {
            1 -> egi4Unit1Questions
            2 -> egi4Unit2Questions
            else -> emptyList()
        }
        BOOK_VOCAB -> when (unitNumber) {
            1 -> vocabUnit1Questions
            2 -> vocabUnit2Questions
            else -> emptyList()
        }
        else -> emptyList()
    }

    private val egi4Unit1Questions: List<QuizQuestion> =
        (Egi5Unit1Questions.questions.take(10) +
            Egi5TranslationQuestions1To6.unit1.filter { q ->
                q.id.substringAfter("_tr").toIntOrNull() in 1..8
            }).mapIndexed { i, q ->
            q.copy(
                id = "egi4_u1_q${i + 1}",
                bookId = BOOK_EGI4,
                bookReference = "English Grammar in Use – 4th Edition"
            )
        }

    private val egi4Unit2Questions: List<QuizQuestion> =
        (Egi5Unit2Questions.questions.take(10) +
            Egi5TranslationQuestions1To6.unit2.filter { q ->
                q.id.substringAfter("_tr").toIntOrNull() in 1..8
            }).mapIndexed { i, q ->
            q.copy(
                id = "egi4_u2_q${i + 1}",
                bookId = BOOK_EGI4,
                bookReference = "English Grammar in Use – 4th Edition"
            )
        }

    private val vocabUnit1Questions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "voc_u1_q1",
            bookId = BOOK_VOCAB,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "What is the Indonesian meaning of 'concentrate'?",
            hint = "Kata kerja yang sering digunakan saat belajar.",
            options = listOf("berkonsentrasi", "melupakan", "membeli", "berlari"),
            correctAnswer = "berkonsentrasi",
            explanationId = "'Concentrate' berarti memusatkan pikiran/berkonsentrasi. Contoh: 'I am trying to concentrate on my grammar exercise.'",
            bookReference = "Vocabulary Builder",
            pageNumber = "Modul 1",
            vocabTags = listOf("concentrate", "exercise")
        ),
        QuizQuestion(
            id = "voc_u1_q2",
            bookId = BOOK_VOCAB,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the best translation for 'habit'.",
            hint = "Sesuatu yang dilakukan berulang setiap hari.",
            options = listOf("kebiasaan", "keinginan", "hadiah", "jadwal"),
            correctAnswer = "kebiasaan",
            explanationId = "'Habit' adalah kata benda (noun) yang berarti 'kebiasaan'. Contoh: 'Daily reading is a great habit.'",
            bookReference = "Vocabulary Builder",
            pageNumber = "Modul 1",
            vocabTags = listOf("habit", "daily")
        ),
        QuizQuestion(
            id = "voc_u1_q3",
            bookId = BOOK_VOCAB,
            unitNumber = 1,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Complete the English word for 'meningkat / membaik': i___ove",
            hint = "Dimulai dengan 'impr...'",
            correctAnswer = "improve",
            explanationId = "'Improve' berarti meningkatkan atau membaik. Sering dipakai dalam kalimat 'My English is improving.'",
            bookReference = "Vocabulary Builder",
            pageNumber = "Modul 1",
            vocabTags = listOf("improve")
        ),
        QuizQuestion(
            id = "voc_u1_q4",
            bookId = BOOK_VOCAB,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "'Confidently' in 'speak confidently' means:",
            hint = "Adverb dari 'confident'.",
            options = listOf("dengan percaya diri", "dengan ragu", "dengan cepat", "dengan pelan"),
            correctAnswer = "dengan percaya diri",
            explanationId = "'Confidently' adalah kata keterangan cara yang berarti 'dengan percaya diri'.",
            bookReference = "Vocabulary Builder",
            pageNumber = "Modul 1",
            vocabTags = listOf("confidently", "speak")
        ),
        QuizQuestion(
            id = "voc_u1_q5",
            bookId = BOOK_VOCAB,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "What does 'umbrella' mean?",
            hint = "Dibawa saat hujan.",
            options = listOf("payung", "jaket", "sepatu", "tas"),
            correctAnswer = "payung",
            explanationId = "'Umbrella' adalah 'payung'. Contoh: 'Take an umbrella because it is raining.'",
            bookReference = "Vocabulary Builder",
            pageNumber = "Modul 1",
            vocabTags = listOf("umbrella", "raining")
        ),
        QuizQuestion(
            id = "voc_u1_q6",
            bookId = BOOK_VOCAB,
            unitNumber = 1,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Write the English word for 'minggu ini': ___ week",
            hint = "Kata penunjuk waktu dekat.",
            correctAnswer = "this",
            explanationId = "'This week' berarti 'minggu ini' dan sering digunakan bersama Present Continuous.",
            bookReference = "Vocabulary Builder",
            pageNumber = "Modul 1",
            vocabTags = listOf("this week")
        ),
        QuizQuestion(
            id = "voc_u1_q7",
            bookId = BOOK_VOCAB,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Translate 'fluently' into Indonesian.",
            hint = "Sering menjelaskan cara berbicara bahasa asing.",
            options = listOf("dengan lancar / fasih", "dengan marah", "dengan diam", "dengan susah"),
            correctAnswer = "dengan lancar / fasih",
            explanationId = "'Fluently' berarti 'dengan lancar atau fasih'. Contoh: 'She speaks English fluently.'",
            bookReference = "Vocabulary Builder",
            pageNumber = "Modul 1",
            vocabTags = listOf("fluently", "languages")
        ),
        QuizQuestion(
            id = "voc_u1_q8",
            bookId = BOOK_VOCAB,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "What is the meaning of 'weekends'?",
            hint = "Hari Sabtu dan Minggu.",
            options = listOf("akhir pekan", "hari kerja", "tengah malam", "pagi hari"),
            correctAnswer = "akhir pekan",
            explanationId = "'Weekends' berarti 'akhir pekan' (Sabtu dan Minggu).",
            bookReference = "Vocabulary Builder",
            pageNumber = "Modul 1",
            vocabTags = listOf("weekends")
        ),
        QuizQuestion(
            id = "voc_u1_q9",
            bookId = BOOK_VOCAB,
            unitNumber = 1,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the meaning of 'enjoy'.",
            hint = "Perasaan senang saat melakukan sesuatu.",
            options = listOf("menikmati", "menghindari", "mengubah", "meminjam"),
            correctAnswer = "menikmati",
            explanationId = "'Enjoy' adalah kata kerja yang berarti 'menikmati'. Biasanya diikuti verb-ing (enjoy reading).",
            bookReference = "Vocabulary Builder",
            pageNumber = "Modul 1",
            vocabTags = listOf("enjoy")
        ),
        QuizQuestion(
            id = "voc_u1_q10",
            bookId = BOOK_VOCAB,
            unitNumber = 1,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Type the English word for 'keterlambatan': ___",
            hint = "Dimulai dengan huruf 'd', 5 huruf.",
            correctAnswer = "delay",
            explanationId = "'Delay' berarti 'keterlambatan' atau 'penundaan'. Contoh: 'I apologise for the delay.'",
            bookReference = "Vocabulary Builder",
            pageNumber = "Modul 1",
            vocabTags = listOf("delay")
        )
    )

    private val vocabUnit2Questions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "voc_u2_q1",
            bookId = BOOK_VOCAB,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "What does 'apologise' mean in Indonesian?",
            hint = "Ungkapan sopan saat melakukan kesalahan.",
            options = listOf("meminta maaf", "memerintah", "menjelaskan", "menerima"),
            correctAnswer = "meminta maaf",
            explanationId = "'Apologise' (UK) / 'apologize' (US) berarti 'meminta maaf'.",
            bookReference = "Vocabulary Builder",
            pageNumber = "Modul 2",
            vocabTags = listOf("apologise")
        ),
        QuizQuestion(
            id = "voc_u2_q2",
            bookId = BOOK_VOCAB,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the best meaning of 'promise'.",
            hint = "Komitmen untuk melakukan sesuatu.",
            options = listOf("janji / berjanji", "pertanyaan", "laporan", "alasan"),
            correctAnswer = "janji / berjanji",
            explanationId = "'Promise' bisa menjadi kata benda (janji) atau kata kerja (berjanji).",
            bookReference = "Vocabulary Builder",
            pageNumber = "Modul 2",
            vocabTags = listOf("promise")
        ),
        QuizQuestion(
            id = "voc_u2_q3",
            bookId = BOOK_VOCAB,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "What is the meaning of 'suggest'?",
            hint = "Memberikan ide kepada rekan kerja.",
            options = listOf("menyarankan", "melarang", "memaksa", "menunggu"),
            correctAnswer = "menyarankan",
            explanationId = "'Suggest' berarti 'menyarankan'. Contoh: 'I suggest we start at nine.'",
            bookReference = "Vocabulary Builder",
            pageNumber = "Modul 2",
            vocabTags = listOf("suggest")
        ),
        QuizQuestion(
            id = "voc_u2_q4",
            bookId = BOOK_VOCAB,
            unitNumber = 2,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Type the English word for 'setuju': ___",
            hint = "Dimulai dengan 'ag...', 5 huruf.",
            correctAnswer = "agree",
            explanationId = "'Agree' berarti 'setuju'. Lawannya adalah 'disagree' (tidak setuju).",
            bookReference = "Vocabulary Builder",
            pageNumber = "Modul 2",
            vocabTags = listOf("agree")
        ),
        QuizQuestion(
            id = "voc_u2_q5",
            bookId = BOOK_VOCAB,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "What does 'patients' mean in 'Nurses look after patients'?",
            hint = "Orang yang dirawat di rumah sakit.",
            options = listOf("pasien", "dokter", "tamu", "pegawai"),
            correctAnswer = "pasien",
            explanationId = "'Patients' (plural noun) berarti 'pasien'. Hati-hati jangan tertukar dengan kata sifat 'patient' (sabar).",
            bookReference = "Vocabulary Builder",
            pageNumber = "Modul 2",
            vocabTags = listOf("patients", "nurses")
        ),
        QuizQuestion(
            id = "voc_u2_q6",
            bookId = BOOK_VOCAB,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Translate 'advise' into Indonesian.",
            hint = "Mirip dengan 'suggest', memberi nasihat.",
            options = listOf("menasihati", "mengundang", "mengkritik", "menghitung"),
            correctAnswer = "menasihati",
            explanationId = "'Advise' adalah kata kerja (menasihati), sedangkan 'advice' adalah kata benda (nasihat).",
            bookReference = "Vocabulary Builder",
            pageNumber = "Modul 2",
            vocabTags = listOf("advise")
        ),
        QuizQuestion(
            id = "voc_u2_q7",
            bookId = BOOK_VOCAB,
            unitNumber = 2,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Write the English word for 'penduduk / populasi': ___",
            hint = "Dimulai dengan 'popul...'",
            correctAnswer = "population",
            explanationId = "'Population' berarti jumlah penduduk atau populasi.",
            bookReference = "Vocabulary Builder",
            pageNumber = "Modul 2",
            vocabTags = listOf("population")
        ),
        QuizQuestion(
            id = "voc_u2_q8",
            bookId = BOOK_VOCAB,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "What is the meaning of 'climate'?",
            hint = "Kondisi cuaca jangka panjang suatu wilayah.",
            options = listOf("iklim", "gunung", "lautan", "musim"),
            correctAnswer = "iklim",
            explanationId = "'Climate' berarti 'iklim'. Contoh: 'Rice doesn't grow in cold climates.'",
            bookReference = "Vocabulary Builder",
            pageNumber = "Modul 2",
            vocabTags = listOf("climate")
        ),
        QuizQuestion(
            id = "voc_u2_q9",
            bookId = BOOK_VOCAB,
            unitNumber = 2,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Choose the Indonesian translation of 'prefers'.",
            hint = "Memilih sesuatu daripada yang lain.",
            options = listOf("lebih menyukai", "kurang suka", "membenci", "membeli"),
            correctAnswer = "lebih menyukai",
            explanationId = "'Prefer' berarti 'lebih menyukai'. Contoh: 'She prefers coffee to tea.'",
            bookReference = "Vocabulary Builder",
            pageNumber = "Modul 2",
            vocabTags = listOf("prefers")
        ),
        QuizQuestion(
            id = "voc_u2_q10",
            bookId = BOOK_VOCAB,
            unitNumber = 2,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Type the English word for 'menarik': ___",
            hint = "Dimulai dengan 'intere...'",
            correctAnswer = "interesting",
            explanationId = "'Interesting' berarti 'menarik' (untuk buku, topik, atau pengalaman).",
            bookReference = "Vocabulary Builder",
            pageNumber = "Modul 2",
            vocabTags = listOf("interesting")
        )
    )
}
