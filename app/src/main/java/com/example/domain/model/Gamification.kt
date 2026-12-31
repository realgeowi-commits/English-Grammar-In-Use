package com.example.domain.model

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

object GamificationConstants {
    const val MAX_HEARTS = 5
    const val HEART_REGEN_MINUTES = 30
    const val HEART_REGEN_MS = HEART_REGEN_MINUTES * 60_000L
    const val HEART_RECOVERY_TARGET_CORRECT = 4
    const val UNLIMITED_HEARTS_MINUTES = 30
    const val UNLIMITED_HEARTS_MS = UNLIMITED_HEARTS_MINUTES * 60_000L

    const val COINS_PER_CORRECT = 10
    const val GEMS_UNIT_PASS = 5       // Score >= 80%
    const val GEMS_UNIT_COMPLETE = 2   // Score < 80%
    const val GEMS_VOCAB_COMPLETE = 1

    const val MAX_STREAK_FREEZE = 2
    const val DOUBLE_COINS_QUESTIONS = 3

    const val DAILY_BONUS_COINS = 50
    const val DAILY_BONUS_GEMS = 3
    const val FREE_TOPUP_COINS = 30
    const val EXCHANGE_COINS_COST = 100
    const val EXCHANGE_GEMS_REWARD = 10

    val STREAK_MILESTONES: Map<Int, Int> = mapOf(
        3 to 15,
        7 to 30,
        14 to 50,
        30 to 100,
        60 to 180,
        100 to 300
    )

    fun milestoneGemsFor(streakDays: Int): Int = STREAK_MILESTONES[streakDays] ?: 0
}

enum class CurrencyType {
    COINS,
    GEMS
}

enum class DailyRewardPackageId(
    val id: String,
    val title: String,
    val coins: Int,
    val gems: Int = 0
) {
    DAILY_BONUS(
        id = "daily_bonus",
        title = "Bonus Harian Gratis",
        coins = GamificationConstants.DAILY_BONUS_COINS,
        gems = GamificationConstants.DAILY_BONUS_GEMS
    ),
    FREE_TOPUP_COINS(
        id = "free_topup_coins",
        title = "Top-Up Koin Gratis",
        coins = GamificationConstants.FREE_TOPUP_COINS,
        gems = 0
    );

    companion object {
        val validIds: Set<String> = entries.map { it.id }.toSet()
    }
}

enum class ShopItemId(
    val title: String,
    val subtitle: String,
    val currency: CurrencyType,
    val price: Int,
    val maxStock: Int? = null,
    val badge: String = ""
) {
    REFILL_HEARTS(
        title = "Refill Full Hearts",
        subtitle = "Pulihkan langsung seluruh hati menjadi 5/5.",
        currency = CurrencyType.COINS,
        price = 80,
        badge = "Instan"
    ),
    UNLIMITED_HEARTS(
        title = "Unlimited Hearts (30 Mnt)",
        subtitle = "Kebal pengurangan hati selama 30 menit belajar.",
        currency = CurrencyType.GEMS,
        price = 25,
        badge = "Favorit"
    ),
    STREAK_FREEZE(
        title = "Streak Freeze",
        subtitle = "Lindungi angka streak jika melewatkan 1 hari tanpa belajar.",
        currency = CurrencyType.GEMS,
        price = 20,
        maxStock = GamificationConstants.MAX_STREAK_FREEZE,
        badge = "Maks 2"
    ),
    DOUBLE_COINS(
        title = "Double Coins 2x",
        subtitle = "Gandakan perolehan koin 2x lipat untuk 3 soal berikutnya.",
        currency = CurrencyType.COINS,
        price = 40,
        badge = "3 Soal"
    ),
    FIFTY_FIFTY(
        title = "50:50 Hint",
        subtitle = "Hapus 2 pilihan jawaban salah pada soal Pilihan Ganda.",
        currency = CurrencyType.COINS,
        price = 30,
        badge = "Kuis"
    ),
    SECOND_CHANCE(
        title = "Second Chance",
        subtitle = "Kesempatan jawab ulang tanpa kehilangan hati jika salah.",
        currency = CurrencyType.COINS,
        price = 50,
        badge = "Perisai"
    ),
    GRAMMAR_HINT(
        title = "Grammar Hint",
        subtitle = "Tampilkan petunjuk rumus grammar khusus untuk soal aktif.",
        currency = CurrencyType.COINS,
        price = 25,
        badge = "Rumus"
    )
}

enum class BoosterType {
    DOUBLE_COINS,
    FIFTY_FIFTY,
    SECOND_CHANCE,
    GRAMMAR_HINT
}

data class HeartRegenState(
    val hearts: Int,
    val lastHeartRegenMillis: Long,
    val nextRegenInMillis: Long
)

data class WeeklyDayStatus(
    val dateKey: String,
    val shortLabel: String, // Sen, Sel, ...
    val isToday: Boolean,
    val isCompleted: Boolean,
    val isFrozen: Boolean,
    val isFuture: Boolean
)

data class StreakUpdateResult(
    val newStreak: Int,
    val todayKey: String,
    val streakIncreased: Boolean,
    val usedFreeze: Boolean,
    val freezeRemaining: Int,
    val updatedActiveDates: List<String>,
    val updatedFrozenDates: List<String>,
    val milestoneGems: Int
)

object GamificationEngine {
    private val dateRegex = Regex("^\\d{4}-\\d{2}-\\d{2}$")

    private fun dateFormat(): SimpleDateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)

    fun todayKey(nowMillis: Long = System.currentTimeMillis()): String =
        dateFormat().format(Date(nowMillis))

    fun offsetDateKey(baseMillis: Long, dayOffset: Int): String {
        val cal = Calendar.getInstance().apply {
            timeInMillis = baseMillis
            add(Calendar.DAY_OF_YEAR, dayOffset)
        }
        return dateFormat().format(cal.time)
    }

    fun isValidDateKey(value: String): Boolean = dateRegex.matches(value.trim())

    /**
     * Merges two daily claim date maps by keeping the most recent YYYY-MM-DD date per package ID.
     * ISO-8601 YYYY-MM-DD strings compare lexicographically in exact chronological order.
     */
    fun mergeDailyClaimDates(
        first: Map<String, String>,
        second: Map<String, String>,
        legacyDailyBonusDate: String = ""
    ): Map<String, String> {
        val merged = mutableMapOf<String, String>()
        fun accept(id: String, rawDate: String) {
            val clean = rawDate.trim()
            if (id !in DailyRewardPackageId.validIds || !isValidDateKey(clean)) return
            val existing = merged[id]
            if (existing == null || clean > existing) {
                merged[id] = clean
            }
        }
        first.forEach { (k, v) -> accept(k, v) }
        second.forEach { (k, v) -> accept(k, v) }
        if (legacyDailyBonusDate.isNotBlank()) {
            accept(DailyRewardPackageId.DAILY_BONUS.id, legacyDailyBonusDate)
        }
        return merged
    }

    /**
     * Returns milliseconds remaining until next local calendar midnight (00:00:00).
     */
    fun millisUntilNextMidnight(nowMillis: Long = System.currentTimeMillis()): Long {
        val nextMidnight = Calendar.getInstance().apply {
            timeInMillis = nowMillis
            add(Calendar.DAY_OF_YEAR, 1)
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return (nextMidnight.timeInMillis - nowMillis).coerceAtLeast(0L)
    }

    /**
     * Formats countdown to next day's 00:00 reset (e.g. "05j 14m" or "00j 09m").
     */
    fun formatDailyResetCountdown(millis: Long): String {
        val totalSeconds = (millis / 1000L).coerceAtLeast(0L)
        val hours = totalSeconds / 3600L
        val minutes = (totalSeconds % 3600L) / 60L
        val seconds = totalSeconds % 60L
        return if (hours > 0L) {
            String.format(Locale.US, "%02dj %02dm", hours, minutes)
        } else {
            String.format(Locale.US, "%02dm %02dd", minutes, seconds)
        }
    }

    /**
     * Computes regenerated hearts (1 heart every 30 minutes) from the last regeneration anchor.
     */
    fun computeHeartRegen(
        currentHearts: Int,
        lastRegenMillis: Long,
        nowMillis: Long = System.currentTimeMillis()
    ): HeartRegenState {
        val clamped = currentHearts.coerceIn(0, GamificationConstants.MAX_HEARTS)
        if (clamped >= GamificationConstants.MAX_HEARTS) {
            return HeartRegenState(
                hearts = GamificationConstants.MAX_HEARTS,
                lastHeartRegenMillis = 0L,
                nextRegenInMillis = 0L
            )
        }
        val anchor = if (lastRegenMillis <= 0L) nowMillis else lastRegenMillis
        val elapsed = (nowMillis - anchor).coerceAtLeast(0L)
        val gained = (elapsed / GamificationConstants.HEART_REGEN_MS).toInt()
        val newHearts = (clamped + gained).coerceAtMost(GamificationConstants.MAX_HEARTS)
        return if (newHearts >= GamificationConstants.MAX_HEARTS) {
            HeartRegenState(
                hearts = GamificationConstants.MAX_HEARTS,
                lastHeartRegenMillis = 0L,
                nextRegenInMillis = 0L
            )
        } else {
            val newAnchor = anchor + gained * GamificationConstants.HEART_REGEN_MS
            val remaining = (GamificationConstants.HEART_REGEN_MS - (nowMillis - newAnchor))
                .coerceIn(1_000L, GamificationConstants.HEART_REGEN_MS)
            HeartRegenState(
                hearts = newHearts,
                lastHeartRegenMillis = newAnchor,
                nextRegenInMillis = remaining
            )
        }
    }

    fun isUnlimitedHeartsActive(unlimitedUntilMillis: Long, nowMillis: Long = System.currentTimeMillis()): Boolean =
        unlimitedUntilMillis > nowMillis

    /**
     * Updates daily streak upon completing any quiz session (Unit or Vocabulary Bank),
     * consuming a Streak Freeze if the user missed exactly 1 calendar day.
     */
    fun computeStreakOnQuizComplete(
        currentStreak: Int,
        lastStudyDate: String,
        freezeCount: Int,
        activeDates: List<String>,
        frozenDates: List<String>,
        nowMillis: Long = System.currentTimeMillis()
    ): StreakUpdateResult {
        val today = todayKey(nowMillis)
        val yesterday = offsetDateKey(nowMillis, -1)
        val twoDaysAgo = offsetDateKey(nowMillis, -2)

        val updatedActive = (activeDates + today).distinct().takeLast(60)
        var updatedFrozen = frozenDates.distinct().takeLast(30)
        var remainingFreeze = freezeCount.coerceIn(0, GamificationConstants.MAX_STREAK_FREEZE)
        var usedFreeze = false

        val newStreak: Int
        val increased: Boolean

        when {
            lastStudyDate == today -> {
                newStreak = maxOf(currentStreak, 1)
                increased = false
            }
            lastStudyDate == yesterday -> {
                newStreak = currentStreak.coerceAtLeast(0) + 1
                increased = true
            }
            lastStudyDate == twoDaysAgo && remainingFreeze > 0 && currentStreak > 0 -> {
                remainingFreeze -= 1
                usedFreeze = true
                updatedFrozen = (updatedFrozen + yesterday).distinct().takeLast(30)
                newStreak = currentStreak + 1
                increased = true
            }
            else -> {
                newStreak = 1
                increased = true
            }
        }

        val milestoneGems = if (increased) GamificationConstants.milestoneGemsFor(newStreak) else 0

        return StreakUpdateResult(
            newStreak = newStreak,
            todayKey = today,
            streakIncreased = increased,
            usedFreeze = usedFreeze,
            freezeRemaining = remainingFreeze,
            updatedActiveDates = updatedActive,
            updatedFrozenDates = updatedFrozen,
            milestoneGems = milestoneGems
        )
    }

    /**
     * Builds Mon–Sun (Sen–Min) calendar row for the current week.
     */
    fun buildWeeklyCalendar(
        activeDates: List<String>,
        frozenDates: List<String>,
        nowMillis: Long = System.currentTimeMillis()
    ): List<WeeklyDayStatus> {
        val labels = listOf("Sen", "Sel", "Rab", "Kam", "Jum", "Sab", "Min")
        val activeSet = activeDates.toSet()
        val frozenSet = frozenDates.toSet()
        val todayStr = todayKey(nowMillis)

        val todayCal = Calendar.getInstance().apply {
            timeInMillis = nowMillis
            firstDayOfWeek = Calendar.MONDAY
        }
        val dayOfWeek = todayCal.get(Calendar.DAY_OF_WEEK)
        val offsetFromMonday = when (dayOfWeek) {
            Calendar.MONDAY -> 0
            Calendar.TUESDAY -> 1
            Calendar.WEDNESDAY -> 2
            Calendar.THURSDAY -> 3
            Calendar.FRIDAY -> 4
            Calendar.SATURDAY -> 5
            Calendar.SUNDAY -> 6
            else -> 0
        }

        val mondayCal = Calendar.getInstance().apply {
            timeInMillis = nowMillis
            add(Calendar.DAY_OF_YEAR, -offsetFromMonday)
        }

        return (0..6).map { idx ->
            val cal = Calendar.getInstance().apply {
                timeInMillis = mondayCal.timeInMillis
                add(Calendar.DAY_OF_YEAR, idx)
            }
            val key = dateFormat().format(cal.time)
            WeeklyDayStatus(
                dateKey = key,
                shortLabel = labels[idx],
                isToday = key == todayStr,
                isCompleted = key in activeSet,
                isFrozen = key in frozenSet && key !in activeSet,
                isFuture = idx > offsetFromMonday
            )
        }
    }

    fun formatCountdown(millis: Long): String {
        val totalSeconds = (millis / 1000L).coerceAtLeast(0L)
        val minutes = totalSeconds / 60L
        val seconds = totalSeconds % 60L
        return String.format(Locale.US, "%02d:%02d", minutes, seconds)
    }

    fun extractGrammarFormula(question: QuizQuestion): String {
        val combined = "${question.prompt} ${question.explanationId}".lowercase(Locale.US)
        return when {
            question.bookId == "vocab_bank" ->
                "Pola Kosakata: Perhatikan kelas kata & konteks kalimat '${question.hint}'."
            "present continuous" in combined || "sedang berlangsung" in combined ->
                "Rumus Present Continuous:\n(+) S + am/is/are + V-ing\n(−) S + am/is/are + not + V-ing\n(?) Am/Is/Are + S + V-ing?"
            "present simple" in combined || "kebiasaan" in combined || "fakta" in combined ->
                "Rumus Present Simple:\n(+) I/You/We/They + V1 | He/She/It + V1-s/es\n(−) S + do/does + not + V1\n(?) Do/Does + S + V1?"
            "past continuous" in combined ->
                "Rumus Past Continuous:\n(+) S + was/were + V-ing\n(−) S + was/were + not + V-ing\n(?) Was/Were + S + V-ing?"
            "past simple" in combined || "lampau" in combined ->
                "Rumus Past Simple:\n(+) S + V2 (regular -ed / irregular)\n(−) S + did not + V1\n(?) Did + S + V1?"
            "present perfect" in combined ->
                "Rumus Present Perfect:\n(+) S + have/has + V3\n(−) S + have/has + not + V3\n(?) Have/Has + S + V3?"
            "am/is/are" in combined || "be " in combined ->
                "Pola To Be (Present):\nI → am | He/She/It → is | You/We/They → are\nPasangkan dengan kata benda, sifat, atau V-ing."
            question.hint.isNotBlank() ->
                "Rumus & Petunjuk Khusus:\n${question.hint}\n\nKata kunci jawaban merujuk pada ${question.bookReference} (${question.pageNumber})."
            else ->
                "Panduan Grammar:\nIdentifikasi subjek kalimat dan keterangan waktu (time signal) untuk menentukan bentuk kata kerja yang sesuai (${question.bookReference} • ${question.pageNumber})."
        }
    }
}
