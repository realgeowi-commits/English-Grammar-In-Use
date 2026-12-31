package com.example.data.seed

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion

/**
 * Bank soal Unit 10 — English Grammar in Use (Fifth Edition), hlm. 20–21 & kunci hlm. 338.
 * Present perfect continuous and simple (I have been doing and I have done).
 * Total: 25 soal (18 Pilihan Ganda + 7 Isian Singkat).
 */
internal object Egi5Unit10Questions {

    private const val BOOK_REF = "English Grammar in Use - Fifth Edition"

    val questions: List<QuizQuestion> = listOf(
        // 1 (MC)
        QuizQuestion(
            id = "egi5_u10_q1",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "There is paint on Kate's clothes. She ___ her bedroom.",
            hint = "Fokus pada aktivitas yang masih berlangsung atau efek prosesnya (bukan hasil akhir selesai).",
            options = listOf("has painted", "has been painting", "paints", "painted"),
            correctAnswer = "has been painting",
            explanationId = "Noda cat di baju Kate menyoroti aktivitas mengecat yang sedang atau baru berlangsung (tidak peduli selesai atau belum), jadi pakai Present perfect continuous: \"She has been painting her bedroom.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 20",
            vocabTags = listOf("paint", "clothes", "painting", "bedroom")
        ),
        // 2 (MC)
        QuizQuestion(
            id = "egi5_u10_q2",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "The bedroom was green. Now it is yellow. She ___ her bedroom.",
            hint = "Fokus pada hasil akhir tindakan yang sudah selesai.",
            options = listOf("has been painting", "is painting", "has painted", "was painting"),
            correctAnswer = "has painted",
            explanationId = "Perubahan warna dari hijau ke kuning menunjukkan hasil akhir yang sudah tuntas. Untuk hasil selesai, gunakan Present perfect simple: \"She has painted her bedroom.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 20",
            vocabTags = listOf("green", "yellow", "painted")
        ),
        // 3 (FIB)
        QuizQuestion(
            id = "egi5_u10_q3",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "My hands are very dirty. I ___ my bike. (repair)",
            hint = "Fokus pada aktivitas yang membuat tangan kotor (continuous).",
            correctAnswer = "have been repairing",
            acceptedAlternatives = listOf("'ve been repairing"),
            explanationId = "Tangan yang kotor menunjukkan aktivitas memperbaiki sepeda yang baru saja dikerjakan: \"I've been repairing my bike.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 20",
            vocabTags = listOf("dirty", "repairing", "bike")
        ),
        // 4 (MC)
        QuizQuestion(
            id = "egi5_u10_q4",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "My bike is OK again now. I ___ it.",
            hint = "Hasil akhir sudah selesai: sepeda sudah beres kembali.",
            options = listOf("'ve been repairing", "'ve repaired", "'m repairing", "repaired been"),
            correctAnswer = "'ve repaired",
            explanationId = "Karena fokusnya adalah hasil akhir ('my bike is OK again now'), gunakan Present perfect simple: \"I've repaired it.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 20",
            vocabTags = listOf("OK again", "repaired", "bike")
        ),
        // 5 (MC)
        QuizQuestion(
            id = "egi5_u10_q5",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Somebody ___ all the chocolates. The box is empty.",
            hint = "Kotak kosong menunjukkan tindakan telah selesai sepenuhnya.",
            options = listOf("has been eating", "is eating", "has eaten", "eats"),
            correctAnswer = "has eaten",
            explanationId = "Karena semua cokelat sudah habis (kotaknya kosong = hasil selesai), gunakan Present perfect simple: \"Somebody has eaten all the chocolates.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 20",
            vocabTags = listOf("chocolates", "empty", "eaten")
        ),
        // 6 (MC)
        QuizQuestion(
            id = "egi5_u10_q6",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "How long ___ you ___ that book?",
            hint = "Menanyakan durasi proses ('how long') → continuous.",
            options = listOf("have / read", "have / been reading", "are / reading", "did / read"),
            correctAnswer = "have / been reading",
            explanationId = "Pertanyaan 'how long' yang menekankan durasi proses memakai Present perfect continuous: \"How long have you been reading that book?\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 20",
            vocabTags = listOf("how long", "reading", "book")
        ),
        // 7 (FIB)
        QuizQuestion(
            id = "egi5_u10_q7",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "How many pages of that book ___? (you / read)",
            hint = "Menanyakan jumlah hasil ('how many') → Present perfect simple.",
            correctAnswer = "have you read",
            acceptedAlternatives = listOf(),
            explanationId = "Dengan 'how many' (jumlah halaman yang sudah selesai dibaca), gunakan Present perfect simple: \"How many pages of that book have you read?\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 20",
            vocabTags = listOf("how many", "pages", "read")
        ),
        // 8 (MC)
        QuizQuestion(
            id = "egi5_u10_q8",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Amy is writing emails. She ___ emails all morning.",
            hint = "Proses yang berlangsung sepanjang pagi ('all morning').",
            options = listOf("'s written", "'s been writing", "wrote", "writes"),
            correctAnswer = "'s been writing",
            explanationId = "Karena fokusnya pada durasi aktivitas menulis email sepanjang pagi, gunakan continuous: \"She's been writing emails all morning.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 20",
            vocabTags = listOf("writing emails", "all morning")
        ),
        // 9 (MC)
        QuizQuestion(
            id = "egi5_u10_q9",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Amy ___ lots of emails this morning.",
            hint = "Menekankan jumlah hasil selesai ('lots of emails').",
            options = listOf("has been sending", "has sent", "is sending", "sends"),
            correctAnswer = "has sent",
            explanationId = "Ketika menyebutkan seberapa banyak hasil yang telah selesai ('lots of emails'), gunakan Present perfect simple: \"Amy has sent lots of emails this morning.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 20",
            vocabTags = listOf("lots of emails", "sent", "this morning")
        ),
        // 10 (MC)
        QuizQuestion(
            id = "egi5_u10_q10",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "They ___ tennis three times this week.",
            hint = "Menyebutkan frekuensi hasil ('three times') → simple.",
            options = listOf("'ve been playing", "'ve played", "are playing", "play"),
            correctAnswer = "'ve played",
            explanationId = "Dengan penanda jumlah kali ('how many times' → 'three times'), gunakan Present perfect simple: \"They've played tennis three times this week.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 20",
            vocabTags = listOf("three times", "this week", "played")
        ),
        // 11 (FIB)
        QuizQuestion(
            id = "egi5_u10_q11",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I ___ about the problem for a long time. (know)",
            hint = "'Know' adalah kata kerja keadaan (stative verb), tidak memakai -ing.",
            correctAnswer = "have known",
            acceptedAlternatives = listOf("'ve known"),
            explanationId = "Kata kerja keadaan seperti 'know' tidak digunakan dalam bentuk continuous (-ing). Gunakan Present perfect simple: \"I've known about the problem for a long time.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 20",
            vocabTags = listOf("know", "stative verb", "problem")
        ),
        // 12 (MC)
        QuizQuestion(
            id = "egi5_u10_q12",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "How long ___ you ___ that camera?",
            hint = "'Have' untuk kepemilikan tidak dipakai dalam bentuk -ing.",
            options = listOf("have / been having", "have / had", "are / having", "do / have"),
            correctAnswer = "have / had",
            explanationId = "Kata kerja 'have' yang bermakna kepemilikan tidak dipakai dalam bentuk continuous (-ing). Jadi gunakan Present perfect simple: \"How long have you had that camera?\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 20",
            vocabTags = listOf("have", "camera", "possession")
        ),
        // 13 (MC)
        QuizQuestion(
            id = "egi5_u10_q13",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I ___ to phone Anna, but I keep forgetting.",
            hint = "Pengecualian Unit 10: kata kerja 'mean' dan 'want' boleh memakai continuous.",
            options = listOf("'ve been meaning", "'m mean", "have been meant", "meaned"),
            correctAnswer = "'ve been meaning",
            explanationId = "Walaupun banyak kata kerja pikiran tidak memakai -ing, 'want' dan 'mean' dapat dipakai dalam Present perfect continuous: \"I've been meaning to phone Anna, but I keep forgetting.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 20",
            vocabTags = listOf("mean", "phone", "keep forgetting")
        ),
        // 14 (MC)
        QuizQuestion(
            id = "egi5_u10_q14",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Tom has been reading for two hours. He ___ 53 pages so far.",
            hint = "Ada jumlah spesifik hasil bacaan ('53 pages so far').",
            options = listOf("has been reading", "is reading", "has read", "reads"),
            correctAnswer = "has read",
            explanationId = "Kalimat pertama berfokus pada durasi proses ('for two hours' → continuous), sedangkan kalimat kedua menyoroti hasil jumlah halaman ('53 pages so far' → simple): \"He has read 53 pages so far.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 21 & 338",
            vocabTags = listOf("53 pages", "so far", "read")
        ),
        // 15 (FIB)
        QuizQuestion(
            id = "egi5_u10_q15",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Rachel ___ for three months. She's visited six countries so far. (travel)",
            hint = "Bagian pertama menekankan durasi perjalanan ('for three months').",
            correctAnswer = "has been travelling",
            acceptedAlternatives = listOf("'s been travelling", "has been traveling", "'s been traveling"),
            explanationId = "Untuk durasi proses perjalanan selama tiga bulan, gunakan Present perfect continuous: \"Rachel has been travelling for three months.\". (Hasilnya memakai simple: 'She's visited six countries so far.').",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 21 & 338",
            vocabTags = listOf("travelling", "three months", "six countries")
        ),
        // 16 (MC)
        QuizQuestion(
            id = "egi5_u10_q16",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Rachel has been travelling for three months. She ___ six countries so far.",
            hint = "Jumlah negara yang telah dikunjungi ('six countries').",
            options = listOf("'s been visiting", "'s visited", "visits", "visited"),
            correctAnswer = "'s visited",
            explanationId = "Menyebutkan jumlah hasil selesai ('six countries so far') mewajibkan Present perfect simple: \"She's visited six countries so far.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 21 & 338",
            vocabTags = listOf("visited", "six countries", "so far")
        ),
        // 17 (MC)
        QuizQuestion(
            id = "egi5_u10_q17",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Patrick ___ the national championship four times.",
            hint = "Jumlah kemenangan ('four times') → simple.",
            options = listOf("has been winning", "has won", "is winning", "wins"),
            correctAnswer = "has won",
            explanationId = "Karena menyebutkan berapa kali pencapaian diraih ('four times'), gunakan Present perfect simple: \"Patrick has won the national championship four times.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 21 & 338",
            vocabTags = listOf("championship", "four times", "won")
        ),
        // 18 (FIB)
        QuizQuestion(
            id = "egi5_u10_q18",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Patrick has won the national championship four times. He ___ tennis since he was ten. (play)",
            hint = "Menekankan aktivitas berulang sejak umur sepuluh hingga sekarang.",
            correctAnswer = "has been playing",
            acceptedAlternatives = listOf("'s been playing"),
            explanationId = "Aktivitas bermain tenis yang berulang sejak usia 10 tahun sampai sekarang memakai Present perfect continuous: \"He's been playing tennis since he was ten.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 21 & 338",
            vocabTags = listOf("playing tennis", "since he was ten")
        ),
        // 19 (MC)
        QuizQuestion(
            id = "egi5_u10_q19",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Look! Somebody ___ that window.",
            hint = "Peristiwa selesai dengan hasil jendela sudah pecah sekarang.",
            options = listOf("'s broken", "'s been breaking", "breaks", "breaking"),
            correctAnswer = "'s broken",
            explanationId = "Memecahkan jendela adalah tindakan tunggal yang sudah selesai dan hasilnya terlihat sekarang: \"Look! Somebody's broken that window.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 21 & 338",
            vocabTags = listOf("broken", "window", "look")
        ),
        // 20 (MC)
        QuizQuestion(
            id = "egi5_u10_q20",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "Have you ever ___ in a factory?",
            hint = "Menanyakan pengalaman hidup ('ever') → Present perfect simple.",
            options = listOf("been working", "worked", "work", "working"),
            correctAnswer = "worked",
            explanationId = "Untuk menanyakan apakah seseorang pernah mengalami sesuatu ('Have you ever ...?'), gunakan Present perfect simple: \"Have you ever worked in a factory?\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 21 & 338",
            vocabTags = listOf("ever", "worked", "factory")
        ),
        // 21 (MC)
        QuizQuestion(
            id = "egi5_u10_q21",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I ___ this old book since I was a child.",
            hint = "Kepemilikan ('have') tidak dipakai dalam bentuk continuous.",
            options = listOf("'ve been having", "'ve had", "have", "am having"),
            correctAnswer = "'ve had",
            explanationId = "Karena 'have' menyatakan kepemilikan buku, gunakan bentuk simple: \"I've had this old book since I was a child.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 21 & 338",
            vocabTags = listOf("old book", "since", "had")
        ),
        // 22 (FIB)
        QuizQuestion(
            id = "egi5_u10_q22",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "I ___ the book you lent me, but I haven't finished it yet. (read)",
            hint = "Belum selesai membaca → fokus pada proses (continuous).",
            correctAnswer = "have been reading",
            acceptedAlternatives = listOf("'ve been reading"),
            explanationId = "Kalimat 'haven't finished it yet' menegaskan aktivitas masih dalam proses, jadi pakai continuous: \"I've been reading the book you lent me, but I haven't finished it yet.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 21 & 338",
            vocabTags = listOf("reading", "lent", "not finished yet")
        ),
        // 23 (MC)
        QuizQuestion(
            id = "egi5_u10_q23",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "I ___ the book you lent me, so you can have it back now.",
            hint = "Sudah selesai dibaca sehingga bukunya bisa dikembalikan.",
            options = listOf("'ve been reading", "'ve read", "'m reading", "read been"),
            correctAnswer = "'ve read",
            explanationId = "Buku sudah boleh dikembalikan karena selesai dibaca (hasil tuntas). Gunakan Present perfect simple: \"I've read the book you lent me, so you can have it back now.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 21 & 338",
            vocabTags = listOf("read", "have it back")
        ),
        // 24 (MC)
        QuizQuestion(
            id = "egi5_u10_q24",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.MULTIPLE_CHOICE,
            prompt = "How much coffee ___ you ___ today?",
            hint = "'How much' menanyakan jumlah → Present perfect simple.",
            options = listOf("have / been drinking", "have / drunk", "are / drinking", "do / drink"),
            correctAnswer = "have / drunk",
            explanationId = "Pertanyaan 'how much' (seberapa banyak kopi yang sudah diminum) fokus pada jumlah/hasil, jadi gunakan Present perfect simple: \"How much coffee have you drunk today?\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 20",
            vocabTags = listOf("how much", "coffee", "drunk")
        ),
        // 25 (FIB)
        QuizQuestion(
            id = "egi5_u10_q25",
            bookId = SampleDataProvider.BOOK_EGI5,
            unitNumber = 10,
            type = QuestionType.FILL_IN_BLANK,
            prompt = "Tom ___ for two hours. He has read 53 pages so far. (read)",
            hint = "Menekankan durasi 'for two hours' → continuous.",
            correctAnswer = "has been reading",
            acceptedAlternatives = listOf("'s been reading"),
            explanationId = "Untuk menyatakan durasi proses ('for two hours'), gunakan Present perfect continuous: \"Tom has been reading for two hours.\".",
            bookReference = BOOK_REF,
            pageNumber = "hlm. 21 & 338",
            vocabTags = listOf("reading", "for two hours", "53 pages")
        )
    )
}
