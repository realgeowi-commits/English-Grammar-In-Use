package com.example.domain.model

enum class ThemeMode {
    LIGHT, DARK, SYSTEM;

    companion object {
        fun fromRaw(raw: String?): ThemeMode =
            entries.firstOrNull { it.name == raw } ?: LIGHT
    }
}

enum class BackgroundPreset(val id: String, val label: String, val description: String) {
    DEFAULT_CLEAN("default_clean", "Bersih Modern", "Latar terang/gelap minimalis"),
    OCEAN_BREEZE("ocean_breeze", "Biru Samudra", "Gradien biru segar menenangkan"),
    MINT_DEW("mint_dew", "Mint Tenang", "Gradien hijau toska lembut"),
    WARM_SUNRISE("warm_sunrise", "Fajar Hangat", "Gradien krem & amber nyaman"),
    DOT_GRID("dot_grid", "Kertas Titik", "Pola titik buku catatan belajar"),
    LINED_PAPER("lined_paper", "Garis Catatan", "Pola kertas belajar minimalis"),
    LIBRARY_DESK("library_desk", "Meja Perpustakaan", "Foto meja belajar hangat"),
    CUSTOM_PHOTO("custom_photo", "Foto Sendiri", "Gunakan gambar dari galeri");

    companion object {
        fun fromId(id: String?): BackgroundPreset =
            entries.firstOrNull { it.id == id } ?: DEFAULT_CLEAN
    }
}

enum class AvatarPreset(val id: String, val label: String, val colorHex: Long, val emojiSymbol: String) {
    OWL("avatar_owl", "Burung Hantu", 0xFF1A6CF0, "🦉"),
    BOOK("avatar_book", "Pembaca", 0xFF00A896, "📚"),
    ROCKET("avatar_rocket", "Penjelajah", 0xFFF59E0B, "🚀"),
    STAR("avatar_star", "Bintang", 0xFF4F46E5, "⭐"),
    CAT("avatar_cat", "Kucing Pintar", 0xFFEF6C57, "🐱"),
    LEAF("avatar_leaf", "Segar", 0xFF10B981, "🌿");

    companion object {
        fun fromId(id: String?): AvatarPreset =
            entries.firstOrNull { it.id == id } ?: OWL
    }
}

enum class QuestionType(val labelId: String) {
    MULTIPLE_CHOICE("Pilihan Ganda"),
    FILL_IN_BLANK("Isi Bagian Kosong"),
    TRANSLATE_ID_TO_EN("Terjemahkan ID → EN"),
    TRANSLATE_EN_TO_ID("Terjemahkan EN → ID");

    val isTranslationMode: Boolean
        get() = this == TRANSLATE_ID_TO_EN || this == TRANSLATE_EN_TO_ID
}

enum class QuizQuestionMode(val label: String, val shortLabel: String) {
    ALL("Semua Mode (Campuran)", "Campuran"),
    MULTIPLE_CHOICE("Pilihan Ganda", "Pilihan Ganda"),
    FILL_IN_BLANK("Isi Bagian yang Kosong", "Isian Kosong"),
    TRANSLATE_ID_TO_EN("Terjemahkan Indonesia → Inggris", "ID → EN"),
    TRANSLATE_EN_TO_ID("Terjemahkan Inggris → Indonesia", "EN → ID");

    fun matches(type: QuestionType): Boolean = when (this) {
        ALL -> true
        MULTIPLE_CHOICE -> type == QuestionType.MULTIPLE_CHOICE
        FILL_IN_BLANK -> type == QuestionType.FILL_IN_BLANK
        TRANSLATE_ID_TO_EN -> type == QuestionType.TRANSLATE_ID_TO_EN
        TRANSLATE_EN_TO_ID -> type == QuestionType.TRANSLATE_EN_TO_ID
    }
}

enum class QuizMode {
    UNIT_QUIZ,
    VOCAB_QUIZ;

    companion object {
        fun fromRaw(raw: String?): QuizMode =
            entries.firstOrNull { it.name == raw } ?: UNIT_QUIZ
    }
}

enum class VocabSource {
    OFFLINE_DICT,
    AI_CONTEXT,
    USER;

    companion object {
        fun fromRaw(raw: String?): VocabSource =
            entries.firstOrNull { it.name == raw } ?: OFFLINE_DICT
    }
}

data class BookInfo(
    val id: String,
    val title: String,
    val shortTitle: String,
    val author: String,
    val description: String,
    val totalUnits: Int,
    val sampleUnitsAvailable: Int,
    val accentColorHex: Long,
    val badgeText: String
)

data class LessonExample(
    val english: String,
    val indonesian: String
)

data class LessonSection(
    val code: String,
    val heading: String,
    val explanationId: String,
    val formulas: List<String> = emptyList(),
    val examples: List<LessonExample> = emptyList(),
    val noteId: String = ""
)

data class LessonContent(
    val bookId: String,
    val unitNumber: Int,
    val title: String,
    val pageReference: String,
    val summaryId: String,
    val sections: List<LessonSection>,
    val keyTakeaways: List<String> = emptyList()
)

data class GrammarUnit(
    val bookId: String,
    val unitNumber: Int,
    val title: String,
    val subtitle: String,
    val pageRange: String,
    val sectionName: String,
    val availableQuestions: Int,
    val plannedCapacity: Int = 50,
    val lessonContent: LessonContent? = null
)

data class QuizQuestion(
    val id: String,
    val bookId: String,
    val unitNumber: Int,
    val type: QuestionType,
    val prompt: String,
    val hint: String = "",
    val options: List<String> = emptyList(),
    val correctAnswer: String,
    val acceptedAlternatives: List<String> = emptyList(),
    val explanationId: String,
    val bookReference: String,
    val pageNumber: String,
    val vocabTags: List<String> = emptyList()
)

data class AnswerRecord(
    val questionId: String,
    val prompt: String,
    val userAnswer: String,
    val correctAnswer: String,
    val isCorrect: Boolean,
    val explanation: String,
    val bookReference: String,
    val pageNumber: String,
    val isTypoAccepted: Boolean = false
)

data class UnitProgress(
    val bookId: String,
    val unitNumber: Int,
    val bestScore: Int,
    val lastScore: Int,
    val attemptsCount: Int,
    val totalQuestions: Int,
    val mastered: Boolean,
    val lastAttemptMillis: Long
) {
    val docId: String get() = "${bookId}_u${unitNumber}"
}

data class QuizAttempt(
    val id: String,
    val bookId: String,
    val bookTitle: String,
    val unitNumber: Int,
    val unitTitle: String,
    val mode: QuizMode,
    val scorePercent: Int,
    val correctCount: Int,
    val totalQuestions: Int,
    val durationSeconds: Int,
    val answers: List<AnswerRecord>,
    val createdAtMillis: Long
)

data class VocabularyItem(
    val id: String,
    val wordOrPhrase: String,
    val translationId: String,
    val contextSentence: String,
    val grammarNote: String = "",
    val partOfSpeech: String = "",
    val bookId: String,
    val bookTitle: String,
    val unitNumber: Int,
    val source: VocabSource,
    val mastered: Boolean = false,
    val correctStreak: Int = 0,
    val createdAtMillis: Long = System.currentTimeMillis()
)

data class UserProfileData(
    val uid: String? = null,
    val isGuest: Boolean = true,
    val displayName: String = "Pelajar Tamu",
    val username: String = "tamu_belajar",
    val email: String = "",
    val avatarPresetId: String = AvatarPreset.OWL.id,
    val photoUriOrUrl: String = "",
    val streakDays: Int = 0,
    val lastStudyDate: String = "",
    val lastSyncedMillis: Long = 0L,
    // Gamification state
    val hearts: Int = GamificationConstants.MAX_HEARTS,
    val lastHeartRegenMillis: Long = 0L,
    val unlimitedHeartsUntilMillis: Long = 0L,
    val coins: Int = 120,
    val gems: Int = 15,
    val streakFreezeCount: Int = 0,
    val doubleCoinsCount: Int = 1,
    val fiftyFiftyCount: Int = 1,
    val secondChanceCount: Int = 1,
    val grammarHintCount: Int = 1,
    val activeStudyDates: List<String> = emptyList(),
    val frozenDates: List<String> = emptyList(),
    val lastDailyBonusDate: String = "",
    val dailyClaimDates: Map<String, String> = emptyMap()
) {
    fun isDailyRewardClaimed(packageId: DailyRewardPackageId, todayKey: String): Boolean {
        if (dailyClaimDates[packageId.id] == todayKey) return true
        if (packageId == DailyRewardPackageId.DAILY_BONUS && lastDailyBonusDate == todayKey) return true
        return false
    }
}

data class AppearanceSettings(
    val themeMode: ThemeMode = ThemeMode.LIGHT,
    val backgroundPreset: BackgroundPreset = BackgroundPreset.DEFAULT_CLEAN,
    val customBackgroundPath: String = "",
    val scrimOpacity: Float = 0.72f
)

data class ReminderSettings(
    val enabled: Boolean = false,
    val hour: Int = 19,
    val minute: Int = 30,
    val streakSaverEnabled: Boolean = true,
    val streakSaverHour: Int = 20,
    val streakSaverMinute: Int = 30
)

data class SoundAnimationSettings(
    val uiClickSoundEnabled: Boolean = true,
    val quizRewardSoundEnabled: Boolean = true,
    val visualAnimationsEnabled: Boolean = true,
    val hapticFeedbackEnabled: Boolean = true
)

data class OfflineDictEntry(
    val word: String,
    val translationId: String,
    val partOfSpeech: String,
    val grammarNote: String
)

data class TranslationResult(
    val query: String,
    val translationId: String,
    val partOfSpeech: String,
    val grammarNote: String,
    val exampleUsage: String = "",
    val source: VocabSource
)
