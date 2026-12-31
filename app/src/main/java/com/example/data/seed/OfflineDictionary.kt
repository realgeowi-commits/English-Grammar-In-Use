package com.example.data.seed

import com.example.domain.model.OfflineDictEntry

object OfflineDictionary {

    private val entries: Map<String, OfflineDictEntry> = listOf(
        OfflineDictEntry("please", "tolong / silakan", "interjection", "Memperhalus permintaan atau instruksi."),
        OfflineDictEntry("be", "menjadi / berada", "verb", "Kata kerja bantu (am, is, are, was, were)."),
        OfflineDictEntry("quiet", "tenang / diam", "adjective", "Contoh: 'Please be quiet' = Tolong tenang."),
        OfflineDictEntry("try", "mencoba / berusaha", "verb", "Bentuk -ing: trying."),
        OfflineDictEntry("trying", "sedang mencoba", "verb", "Present continuous dari 'try'."),
        OfflineDictEntry("concentrate", "berkonsentrasi / memusatkan pikiran", "verb", "Sering diikuti preposisi 'on'."),
        OfflineDictEntry("look", "lihat / melihat", "verb", "Frasa 'look after' berarti merawat."),
        OfflineDictEntry("outside", "di luar", "adverb", "Lawan katanya adalah 'inside' (di dalam)."),
        OfflineDictEntry("should", "sebaiknya / seharusnya", "modal verb", "Selalu diikuti kata kerja dasar (V1)."),
        OfflineDictEntry("take", "mengambil / membawa", "verb", "Contoh: 'take an umbrella'."),
        OfflineDictEntry("umbrella", "payung", "noun", "Memakai artikel 'an' karena diawali bunyi vokal."),
        OfflineDictEntry("rain", "hujan", "verb/noun", "Bentuk sedang berlangsung: is raining."),
        OfflineDictEntry("raining", "sedang hujan", "verb", "Present continuous dari 'rain'."),
        OfflineDictEntry("working", "sedang bekerja", "verb", "Bentuk -ing dari 'work'."),
        OfflineDictEntry("work", "bekerja / pekerjaan", "verb/noun", "Bisa sebagai kata kerja atau kata benda."),
        OfflineDictEntry("hard", "dengan giat / keras / sulit", "adverb/adj", "Pada 'working hard', bermakna giat."),
        OfflineDictEntry("today", "hari ini", "adverb", "Penanda waktu yang sering dipakai dengan Present Continuous."),
        OfflineDictEntry("wants", "ingin / mau", "verb", "Bentuk tunggal orang ketiga dari 'want'."),
        OfflineDictEntry("want", "ingin / mau", "verb", "Jarang dipakai dalam bentuk -ing."),
        OfflineDictEntry("italy", "Italia", "noun", "Nama negara; selalu diawali huruf kapital."),
        OfflineDictEntry("italian", "bahasa Italia / orang Italia", "noun/adj", "Nama bahasa selalu diawali huruf kapital."),
        OfflineDictEntry("learn", "belajar", "verb", "Bentuk -ing: learning."),
        OfflineDictEntry("learning", "sedang belajar", "verb", "Menggambarkan proses belajar yang berlangsung."),
        OfflineDictEntry("population", "populasi / jumlah penduduk", "noun", "Kata benda tunggal (singular)."),
        OfflineDictEntry("world", "dunia", "noun", "Biasanya memakai artikel 'the world'."),
        OfflineDictEntry("increase", "meningkat / bertambah", "verb", "Bentuk -ing: increasing."),
        OfflineDictEntry("increasing", "sedang meningkat", "verb", "Cocok untuk menggambarkan tren perubahan."),
        OfflineDictEntry("very", "sangat", "adverb", "Memperkuat kata sifat atau adverb."),
        OfflineDictEntry("fast", "cepat", "adverb/adj", "Bentuk adj dan adv-nya sama (tidak pakai -ly)."),
        OfflineDictEntry("let's", "ayo / mari kita", "expression", "Singkatan dari 'let us' + V1."),
        OfflineDictEntry("go", "pergi", "verb", "Bentuk tunggal: goes."),
        OfflineDictEntry("goes", "pergi (subjek tunggal)", "verb", "Present Simple untuk he/she/it."),
        OfflineDictEntry("out", "keluar", "adverb", "'Go out' berarti pergi keluar."),
        OfflineDictEntry("now", "sekarang", "adverb", "Penanda waktu utama Present Continuous."),
        OfflineDictEntry("any", "lagi / apa pun", "determiner", "Dalam 'not ... any more' = tidak ... lagi."),
        OfflineDictEntry("more", "lebih / lagi", "adverb", "Kombinasi 'any more' = lagi."),
        OfflineDictEntry("excuse", "maaf / permisi", "verb", "'Excuse me' digunakan untuk menyapa dengan sopan."),
        OfflineDictEntry("standing", "sedang berdiri", "verb", "Bentuk -ing dari 'stand'."),
        OfflineDictEntry("stand", "berdiri", "verb", "Bentuk lampau: stood."),
        OfflineDictEntry("foot", "kaki (tunggal)", "noun", "Bentuk jamaknya adalah 'feet'."),
        OfflineDictEntry("step", "melangkah / langkah", "verb/noun", "'Step aside' = bergeser ke samping."),
        OfflineDictEntry("aside", "ke samping", "adverb", "Menunjukkan arah menjauh ke sisi."),
        OfflineDictEntry("home", "rumah", "noun/adverb", "Frasa tetap: 'at home'."),
        OfflineDictEntry("right", "tepat / kanan / benar", "adverb/adj", "'Right now' = detik ini juga."),
        OfflineDictEntry("tennis", "tenis", "noun", "Nama olahraga tanpa artikel 'the'."),
        OfflineDictEntry("friends", "teman-teman", "noun", "Bentuk jamak dari 'friend'."),
        OfflineDictEntry("first", "pertama", "ordinal/adv", "'At first' = pada awalnya."),
        OfflineDictEntry("beginning", "mulai / permulaan", "verb/noun", "Ganda huruf 'n' sebelum -ing: beginning."),
        OfflineDictEntry("enjoy", "menikmati", "verb", "Biasanya diikuti noun atau verb-ing."),
        OfflineDictEntry("job", "pekerjaan", "noun", "Kata benda dapat dihitung (countable)."),
        OfflineDictEntry("english", "bahasa Inggris", "noun/adj", "Selalu ditulis dengan huruf kapital."),
        OfflineDictEntry("improving", "sedang membaik / meningkat", "verb", "Dari kata kerja dasar 'improve'."),
        OfflineDictEntry("improve", "membaik / meningkatkan", "verb", "Contoh: 'improve your grammar'."),
        OfflineDictEntry("slowly", "perlahan-lahan", "adverb", "Terbentuk dari 'slow' + -ly."),
        OfflineDictEntry("speak", "berbicara", "verb", "Bentuk tunggal: speaks."),
        OfflineDictEntry("speaks", "berbicara (subjek tunggal)", "verb", "Present Simple untuk he/she/it."),
        OfflineDictEntry("confidently", "dengan percaya diri", "adverb", "Dari kata sifat 'confident'."),
        OfflineDictEntry("week", "minggu / pekan", "noun", "'This week' = minggu ini."),
        OfflineDictEntry("really", "sungguh / benar-benar", "adverb", "Menekankan kata sifat seperti 'interesting'."),
        OfflineDictEntry("interesting", "menarik", "adjective", "Menjelaskan sesuatu yang membangkitkan rasa ingin tahu."),
        OfflineDictEntry("book", "buku", "noun", "Bentuk jamak: books."),
        OfflineDictEntry("about", "tentang", "preposition", "Menunjukkan topik pembicaraan."),
        OfflineDictEntry("astronomy", "astronomi / ilmu perbintangan", "noun", "Kata benda tak terhitung."),
        OfflineDictEntry("reading", "sedang membaca / membaca", "verb/noun", "Bentuk -ing dari 'read'."),
        OfflineDictEntry("brother", "saudara laki-laki", "noun", "Subjek tunggal (he)."),
        OfflineDictEntry("sister", "saudara perempuan", "noun", "Subjek tunggal (she)."),
        OfflineDictEntry("new", "baru", "adjective", "Lawan kata: old (lama)."),
        OfflineDictEntry("bridge", "jembatan", "noun", "Kata benda dapat dihitung."),
        OfflineDictEntry("near", "dekat", "preposition", "Menunjukkan jarak yang tidak jauh."),
        OfflineDictEntry("river", "sungai", "noun", "Contoh: 'near the river'."),
        OfflineDictEntry("year", "tahun", "noun", "'This year' = tahun ini."),
        OfflineDictEntry("building", "sedang membangun / gedung", "verb/noun", "Bentuk -ing dari 'build'."),
        OfflineDictEntry("build", "membangun", "verb", "Kata kerja tidak beraturan (built)."),
        OfflineDictEntry("hurry", "buru-buru / cepat", "verb", "'Hurry up!' = Cepatlah!"),
        OfflineDictEntry("everybody", "semua orang", "pronoun", "Selalu diperlakukan sebagai subjek tunggal."),
        OfflineDictEntry("waiting", "sedang menunggu", "verb", "Sering diikuti preposisi 'for'."),
        OfflineDictEntry("nurses", "perawat (jamak)", "noun", "Bentuk jamak dari 'nurse'."),
        OfflineDictEntry("after", "setelah", "preposition", "Dalam 'look after' berarti 'merawat'."),
        OfflineDictEntry("patients", "pasien (jamak)", "noun", "Jangan tertukar dengan 'patient' (sabar)."),
        OfflineDictEntry("hospitals", "rumah sakit (jamak)", "noun", "Bentuk jamak dari 'hospital'."),
        OfflineDictEntry("earth", "bumi", "noun", "Memakai artikel 'the earth'."),
        OfflineDictEntry("round", "mengelilingi / bulat", "preposition/adj", "Mengelilingi orbit matahari."),
        OfflineDictEntry("sun", "matahari", "noun", "Hanya satu di tata surya: 'the sun'."),
        OfflineDictEntry("time", "waktu / jam", "noun", "'What time...?' = Jam berapa...?"),
        OfflineDictEntry("banks", "bank-bank", "noun", "Bentuk jamak sehingga memakai 'do'."),
        OfflineDictEntry("close", "tutup / menutup", "verb", "Lawan kata: open."),
        OfflineDictEntry("here", "di sini", "adverb", "Lawan kata: there (di sana)."),
        OfflineDictEntry("promise", "berjanji / janji", "verb/noun", "Performative verb: pakai Present Simple."),
        OfflineDictEntry("promises", "janji-janji", "noun", "Bentuk jamak dari 'promise'."),
        OfflineDictEntry("late", "terlambat", "adjective/adv", "Bisa adj maupun adv tanpa -ly."),
        OfflineDictEntry("never", "tidak pernah", "adverb", "Penanda frekuensi 0%."),
        OfflineDictEntry("break", "melanggar / mematahkan", "verb", "'Break a promise' = mengingkari janji."),
        OfflineDictEntry("rice", "beras / nasi / padi", "noun", "Uncountable noun (selalu tunggal)."),
        OfflineDictEntry("cold", "dingin", "adjective", "Lawan kata: hot / warm."),
        OfflineDictEntry("climates", "iklim (jamak)", "noun", "Bentuk jamak dari 'climate'."),
        OfflineDictEntry("climate", "iklim", "noun", "Kondisi cuaca khas jangka panjang."),
        OfflineDictEntry("grow", "tumbuh / menanam", "verb", "Setelah 'doesn't', selalu V1."),
        OfflineDictEntry("often", "sering", "adverb", "Diletakkan sebelum kata kerja utama."),
        OfflineDictEntry("where", "di mana / ke mana", "adverb", "Kata tanya lokasi."),
        OfflineDictEntry("three", "tiga", "number", "Bilangan pokok."),
        OfflineDictEntry("languages", "bahasa-bahasa", "noun", "Bentuk jamak dari 'language'."),
        OfflineDictEntry("fluently", "dengan lancar / fasih", "adverb", "Menjelaskan kemahiran berbicara."),
        OfflineDictEntry("sentence", "kalimat", "noun", "Sekumpulan kata bermakna lengkap."),
        OfflineDictEntry("suggest", "menyarankan", "verb", "Performative verb dalam Present Simple."),
        OfflineDictEntry("apologise", "meminta maaf", "verb", "Ejaan UK; ejaan US adalah 'apologize'."),
        OfflineDictEntry("apologize", "meminta maaf", "verb", "Ejaan US dari 'apologise'."),
        OfflineDictEntry("advise", "menasihati", "verb", "Kata bendanya adalah 'advice'."),
        OfflineDictEntry("agree", "setuju", "verb", "Lawan kata: disagree."),
        OfflineDictEntry("delay", "keterlambatan / menunda", "noun/verb", "Contoh: 'apologise for the delay'."),
        OfflineDictEntry("tea", "teh", "noun", "Uncountable noun."),
        OfflineDictEntry("coffee", "kopi", "noun", "Uncountable noun."),
        OfflineDictEntry("prefers", "lebih menyukai", "verb", "Bentuk tunggal dari 'prefer'."),
        OfflineDictEntry("drink", "minum / minuman", "verb/noun", "Setelah 'doesn't', gunakan V1."),
        OfflineDictEntry("usually", "biasanya", "adverb", "Adverb frekuensi untuk kebiasaan."),
        OfflineDictEntry("away", "pergi jauh / menjauh", "adverb", "'Go away' = pergi berlibur/menjauh."),
        OfflineDictEntry("weekends", "akhir pekan", "noun", "Sabtu dan Minggu."),
        OfflineDictEntry("visit", "mengunjungi", "verb", "Bentuk dasar tanpa 'to'."),
        OfflineDictEntry("grandparents", "kakek-nenek", "noun", "Bentuk jamak (grandfather & grandmother)."),
        OfflineDictEntry("dentist", "dokter gigi", "noun", "Memakai 'the dentist' untuk kunjungan rutin."),
        OfflineDictEntry("cafe", "kafe / kedai kopi", "noun", "Subjek tunggal."),
        OfflineDictEntry("open", "buka / membuka", "verb/adj", "Bentuk tunggal: opens."),
        OfflineDictEntry("opens", "buka (subjek tunggal)", "verb", "Jadwal rutin memakai Present Simple."),
        OfflineDictEntry("morning", "pagi hari", "noun", "Frasa waktu: 'in the morning'."),
        OfflineDictEntry("every", "setiap", "determiner", "Diikuti kata benda tunggal: 'every day'."),
        OfflineDictEntry("day", "hari", "noun", "Bentuk jamak: days."),
        OfflineDictEntry("habit", "kebiasaan", "noun", "Rutinitas yang dilakukan berulang."),
        OfflineDictEntry("playing", "sedang bermain", "verb", "Bentuk -ing dari 'play'."),
        OfflineDictEntry("mean", "berarti / bermakna", "verb", "Dipakai untuk menanyakan arti kata."),
        OfflineDictEntry("correct", "benar / tepat", "adjective", "Lawan kata: incorrect / wrong."),
        OfflineDictEntry("meaning", "arti / makna", "noun", "Bentuk noun dari 'mean'."),
        OfflineDictEntry("choose", "pilih / memilih", "verb", "Bentuk perintah: 'Choose the best answer.'"),
        OfflineDictEntry("should", "sebaiknya", "modal verb", "Untuk memberikan saran."),
        OfflineDictEntry("like", "suka / seperti", "verb/prep", "Jarang memakai bentuk -ing untuk arti 'suka'."),
        OfflineDictEntry("didn't", "tidak (lampau)", "auxiliary", "Singkatan dari 'did not'."),
        OfflineDictEntry("does", "kata bantu (tunggal)", "auxiliary", "Untuk pertanyaan/negatif he/she/it."),
        OfflineDictEntry("doesn't", "tidak (tunggal)", "auxiliary", "Singkatan dari 'does not'."),
        OfflineDictEntry("don't", "tidak (jamak/I/you)", "auxiliary", "Singkatan dari 'do not'."),
        OfflineDictEntry("isn't", "tidak sedang / bukan", "auxiliary", "Singkatan dari 'is not'."),
        OfflineDictEntry("aren't", "tidak sedang / bukan", "auxiliary", "Singkatan dari 'are not'."),
        OfflineDictEntry("won't", "tidak akan", "modal verb", "Singkatan dari 'will not'."),
        OfflineDictEntry("you're", "kamu sedang / adalah", "contraction", "Singkatan dari 'you are'."),
        OfflineDictEntry("what", "apa", "pronoun", "Kata tanya informasi."),
        OfflineDictEntry("how", "bagaimana / seberapa", "adverb", "'How often' = seberapa sering."),
        OfflineDictEntry("with", "dengan / bersama", "preposition", "Contoh: 'with friends'."),
        OfflineDictEntry("for", "untuk / selama", "preposition", "Contoh: 'waiting for you'."),
        OfflineDictEntry("from", "dari", "preposition", "Menunjukkan asal."),
        OfflineDictEntry("that", "itu / bahwa", "determiner", "Kata tunjuk atau penghubung."),
        OfflineDictEntry("this", "ini", "determiner", "Kata tunjuk benda/waktu dekat."),
        OfflineDictEntry("they", "mereka", "pronoun", "Selalu memakai 'are' atau 'do'."),
        OfflineDictEntry("she", "dia (perempuan)", "pronoun", "Selalu memakai 'is' atau 'does'."),
        OfflineDictEntry("he", "dia (laki-laki)", "pronoun", "Selalu memakai 'is' atau 'does'."),
        OfflineDictEntry("we", "kami / kita", "pronoun", "Selalu memakai 'are' atau 'do'."),
        OfflineDictEntry("you", "kamu / Anda", "pronoun", "Selalu memakai 'are' atau 'do'."),
        OfflineDictEntry("my", "milik saya", "determiner", "Kata ganti kepunyaan."),
        OfflineDictEntry("your", "milik kamu", "determiner", "Kata ganti kepunyaan."),
        OfflineDictEntry("i'm", "saya sedang / adalah", "contraction", "Singkatan dari 'I am'."),
        OfflineDictEntry("it", "itu / ia (benda)", "pronoun", "Subjek tunggal."),
        OfflineDictEntry("in", "di dalam / pada", "preposition", "Preposisi tempat/waktu."),
        OfflineDictEntry("on", "di atas / pada", "preposition", "Contoh: 'on my foot'."),
        OfflineDictEntry("at", "di / pada (jam)", "preposition", "Contoh: 'at 7.30'."),
        OfflineDictEntry("to", "ke / untuk", "preposition", "Diikuti V1 pada infinitive.")
    ).associateBy { it.word.lowercase() }

    fun cleanToken(raw: String): String =
        raw.trim()
            .trimStart('"', '\'', '(', '[', '—', '-', '“', '‘')
            .trimEnd('.', ',', '!', '?', ';', ':', '"', '\'', ')', ']', '—', '-', '”', '’')
            .lowercase()

    fun lookup(rawWord: String): OfflineDictEntry? {
        val cleaned = cleanToken(rawWord)
        if (cleaned.isBlank()) return null
        entries[cleaned]?.let { return it }
        // Try basic singular/stem fallback
        if (cleaned.endsWith("s") && cleaned.length > 3) {
            entries[cleaned.dropLast(1)]?.let { return it }
        }
        if (cleaned.endsWith("es") && cleaned.length > 4) {
            entries[cleaned.dropLast(2)]?.let { return it }
        }
        if (cleaned.endsWith("ing") && cleaned.length > 5) {
            entries[cleaned.dropLast(3)]?.let { return it }
            entries[cleaned.dropLast(3) + "e"]?.let { return it }
        }
        return null
    }

    private val excludedBasicWords = setOf(
        "be", "in", "on", "at", "to", "it", "he", "she", "we", "you", "they",
        "my", "your", "i'm", "you're", "this", "that", "for", "from", "with",
        "any", "more", "out", "what", "how", "where", "does", "didn't",
        "doesn't", "don't", "isn't", "aren't", "won't", "three", "trying",
        "raining", "working", "learning", "increasing", "goes", "standing",
        "beginning", "improving", "speaks", "reading", "building", "waiting",
        "prefers", "opens", "playing", "wants", "apologize"
    )

    fun getBasicVocabEntries(): List<OfflineDictEntry> =
        entries.values
            .filter { entry ->
                val key = entry.word.lowercase()
                key.length >= 3 && key !in excludedBasicWords && entry.translationId.isNotBlank()
            }
            .distinctBy { it.word.lowercase() }
}
