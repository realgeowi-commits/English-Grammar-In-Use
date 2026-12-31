package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.domain.model.AppearanceSettings
import com.example.domain.model.AvatarPreset
import com.example.domain.model.BackgroundPreset
import com.example.domain.model.DailyRewardPackageId
import com.example.domain.model.GamificationEngine
import com.example.domain.model.ReminderSettings
import com.example.domain.model.SoundAnimationSettings
import com.example.domain.model.ThemeMode
import com.example.domain.model.UserProfileData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import org.json.JSONObject

private val Context.appDataStore: DataStore<Preferences> by preferencesDataStore(name = "english_grammar_prefs")

class PreferencesManager(private val context: Context) {

    private object Keys {
        val GUEST_MODE = booleanPreferencesKey("guest_mode")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val BACKGROUND_PRESET = stringPreferencesKey("background_preset")
        val CUSTOM_BACKGROUND_PATH = stringPreferencesKey("custom_background_path")
        val SCRIM_OPACITY = floatPreferencesKey("scrim_opacity")
        val REMINDER_ENABLED = booleanPreferencesKey("reminder_enabled")
        val REMINDER_HOUR = intPreferencesKey("reminder_hour")
        val REMINDER_MINUTE = intPreferencesKey("reminder_minute")
        val STREAK_SAVER_ENABLED = booleanPreferencesKey("streak_saver_enabled")
        val STREAK_SAVER_HOUR = intPreferencesKey("streak_saver_hour")
        val STREAK_SAVER_MINUTE = intPreferencesKey("streak_saver_minute")
        val DISPLAY_NAME = stringPreferencesKey("profile_display_name")
        val USERNAME = stringPreferencesKey("profile_username")
        val EMAIL = stringPreferencesKey("profile_email")
        val AVATAR_PRESET = stringPreferencesKey("profile_avatar_preset")
        val CUSTOM_PHOTO_PATH = stringPreferencesKey("profile_custom_photo_path")
        val STREAK_DAYS = intPreferencesKey("streak_days")
        val LAST_STUDY_DATE = stringPreferencesKey("last_study_date")
        val LAST_SYNCED_MILLIS = longPreferencesKey("last_synced_millis")
        // Gamification keys
        val HEARTS = intPreferencesKey("gam_hearts")
        val LAST_HEART_REGEN_MILLIS = longPreferencesKey("gam_last_heart_regen_millis")
        val UNLIMITED_HEARTS_UNTIL_MILLIS = longPreferencesKey("gam_unlimited_hearts_until_millis")
        val COINS = intPreferencesKey("gam_coins")
        val GEMS = intPreferencesKey("gam_gems")
        val STREAK_FREEZE_COUNT = intPreferencesKey("gam_streak_freeze_count")
        val DOUBLE_COINS_COUNT = intPreferencesKey("gam_double_coins_count")
        val FIFTY_FIFTY_COUNT = intPreferencesKey("gam_fifty_fifty_count")
        val SECOND_CHANCE_COUNT = intPreferencesKey("gam_second_chance_count")
        val GRAMMAR_HINT_COUNT = intPreferencesKey("gam_grammar_hint_count")
        val ACTIVE_STUDY_DATES = stringPreferencesKey("gam_active_study_dates")
        val FROZEN_DATES = stringPreferencesKey("gam_frozen_dates")
        val LAST_DAILY_BONUS_DATE = stringPreferencesKey("gam_last_daily_bonus_date")
        val DAILY_CLAIM_DATES = stringPreferencesKey("gam_daily_claim_dates")
        val DAILY_CLAIM_DATES_BY_ACCOUNT = stringPreferencesKey("gam_daily_claim_dates_by_account")
        val READ_LESSON_KEYS = stringPreferencesKey("read_lesson_keys")
        val SOUND_EFFECTS_ENABLED = booleanPreferencesKey("quiz_sound_effects_enabled")
        val UI_CLICK_SOUND_ENABLED = booleanPreferencesKey("ui_click_sound_enabled")
        val QUIZ_REWARD_SOUND_ENABLED = booleanPreferencesKey("quiz_reward_sound_enabled")
        val VISUAL_ANIMATIONS_ENABLED = booleanPreferencesKey("visual_animations_enabled")
        val HAPTIC_FEEDBACK_ENABLED = booleanPreferencesKey("haptic_feedback_enabled")
    }

    val isGuestMode: Flow<Boolean> = context.appDataStore.data.map { prefs ->
        prefs[Keys.GUEST_MODE] ?: false
    }

    val appearanceSettings: Flow<AppearanceSettings> = context.appDataStore.data.map { prefs ->
        AppearanceSettings(
            themeMode = ThemeMode.fromRaw(prefs[Keys.THEME_MODE]),
            backgroundPreset = BackgroundPreset.fromId(prefs[Keys.BACKGROUND_PRESET]),
            customBackgroundPath = prefs[Keys.CUSTOM_BACKGROUND_PATH].orEmpty(),
            scrimOpacity = (prefs[Keys.SCRIM_OPACITY] ?: 0.72f).coerceIn(0.25f, 0.95f)
        )
    }

    val reminderSettings: Flow<ReminderSettings> = context.appDataStore.data.map { prefs ->
        ReminderSettings(
            enabled = prefs[Keys.REMINDER_ENABLED] ?: false,
            hour = (prefs[Keys.REMINDER_HOUR] ?: 19).coerceIn(0, 23),
            minute = (prefs[Keys.REMINDER_MINUTE] ?: 30).coerceIn(0, 59),
            streakSaverEnabled = prefs[Keys.STREAK_SAVER_ENABLED] ?: true,
            streakSaverHour = (prefs[Keys.STREAK_SAVER_HOUR] ?: 20).coerceIn(0, 23),
            streakSaverMinute = (prefs[Keys.STREAK_SAVER_MINUTE] ?: 30).coerceIn(0, 59)
        )
    }

    val localProfile: Flow<UserProfileData> = context.appDataStore.data.map { prefs ->
        UserProfileData(
            uid = null,
            isGuest = true,
            displayName = prefs[Keys.DISPLAY_NAME] ?: "Pelajar Tamu",
            username = prefs[Keys.USERNAME] ?: "tamu_belajar",
            email = prefs[Keys.EMAIL].orEmpty(),
            avatarPresetId = prefs[Keys.AVATAR_PRESET] ?: AvatarPreset.OWL.id,
            photoUriOrUrl = prefs[Keys.CUSTOM_PHOTO_PATH].orEmpty(),
            streakDays = prefs[Keys.STREAK_DAYS] ?: 0,
            lastStudyDate = prefs[Keys.LAST_STUDY_DATE].orEmpty(),
            lastSyncedMillis = prefs[Keys.LAST_SYNCED_MILLIS] ?: 0L,
            hearts = (prefs[Keys.HEARTS] ?: 5).coerceIn(0, 5),
            lastHeartRegenMillis = prefs[Keys.LAST_HEART_REGEN_MILLIS] ?: 0L,
            unlimitedHeartsUntilMillis = prefs[Keys.UNLIMITED_HEARTS_UNTIL_MILLIS] ?: 0L,
            coins = (prefs[Keys.COINS] ?: 120).coerceAtLeast(0),
            gems = (prefs[Keys.GEMS] ?: 15).coerceAtLeast(0),
            streakFreezeCount = (prefs[Keys.STREAK_FREEZE_COUNT] ?: 0).coerceIn(0, 2),
            doubleCoinsCount = (prefs[Keys.DOUBLE_COINS_COUNT] ?: 1).coerceAtLeast(0),
            fiftyFiftyCount = (prefs[Keys.FIFTY_FIFTY_COUNT] ?: 1).coerceAtLeast(0),
            secondChanceCount = (prefs[Keys.SECOND_CHANCE_COUNT] ?: 1).coerceAtLeast(0),
            grammarHintCount = (prefs[Keys.GRAMMAR_HINT_COUNT] ?: 1).coerceAtLeast(0),
            activeStudyDates = decodeDates(prefs[Keys.ACTIVE_STUDY_DATES]),
            frozenDates = decodeDates(prefs[Keys.FROZEN_DATES]),
            lastDailyBonusDate = run {
                val legacy = prefs[Keys.LAST_DAILY_BONUS_DATE].orEmpty()
                val claims = GamificationEngine.mergeDailyClaimDates(
                    first = decodeClaimDates(prefs[Keys.DAILY_CLAIM_DATES]),
                    second = emptyMap(),
                    legacyDailyBonusDate = legacy
                )
                claims[DailyRewardPackageId.DAILY_BONUS.id] ?: legacy
            },
            dailyClaimDates = GamificationEngine.mergeDailyClaimDates(
                first = decodeClaimDates(prefs[Keys.DAILY_CLAIM_DATES]),
                second = emptyMap(),
                legacyDailyBonusDate = prefs[Keys.LAST_DAILY_BONUS_DATE].orEmpty()
            )
        )
    }

    suspend fun setGuestMode(enabled: Boolean) {
        context.appDataStore.edit { it[Keys.GUEST_MODE] = enabled }
    }

    suspend fun updateThemeMode(mode: ThemeMode) {
        context.appDataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun updateBackground(preset: BackgroundPreset, customPath: String? = null) {
        context.appDataStore.edit { prefs ->
            prefs[Keys.BACKGROUND_PRESET] = preset.id
            if (customPath != null) {
                prefs[Keys.CUSTOM_BACKGROUND_PATH] = customPath
            }
        }
    }

    suspend fun updateScrimOpacity(opacity: Float) {
        context.appDataStore.edit { it[Keys.SCRIM_OPACITY] = opacity.coerceIn(0.25f, 0.95f) }
    }

    suspend fun updateReminder(settings: ReminderSettings) {
        context.appDataStore.edit { prefs ->
            prefs[Keys.REMINDER_ENABLED] = settings.enabled
            prefs[Keys.REMINDER_HOUR] = settings.hour.coerceIn(0, 23)
            prefs[Keys.REMINDER_MINUTE] = settings.minute.coerceIn(0, 59)
            prefs[Keys.STREAK_SAVER_ENABLED] = settings.streakSaverEnabled
            prefs[Keys.STREAK_SAVER_HOUR] = settings.streakSaverHour.coerceIn(0, 23)
            prefs[Keys.STREAK_SAVER_MINUTE] = settings.streakSaverMinute.coerceIn(0, 59)
        }
    }

    suspend fun updateProfileFields(
        displayName: String,
        username: String,
        email: String? = null,
        avatarPresetId: String? = null,
        customPhotoPath: String? = null
    ) {
        context.appDataStore.edit { prefs ->
            prefs[Keys.DISPLAY_NAME] = displayName.trim().ifBlank { "Pelajar" }.take(80)
            prefs[Keys.USERNAME] = username.trim().ifBlank { "pelajar" }.take(40)
            if (email != null) prefs[Keys.EMAIL] = email.trim().take(120)
            if (avatarPresetId != null) prefs[Keys.AVATAR_PRESET] = avatarPresetId
            if (customPhotoPath != null) prefs[Keys.CUSTOM_PHOTO_PATH] = customPhotoPath
        }
    }

    suspend fun updateStreak(streakDays: Int, lastStudyDate: String) {
        context.appDataStore.edit { prefs ->
            prefs[Keys.STREAK_DAYS] = streakDays
            prefs[Keys.LAST_STUDY_DATE] = lastStudyDate
        }
    }

    suspend fun saveGamificationState(profile: UserProfileData) {
        context.appDataStore.edit { prefs ->
            prefs[Keys.STREAK_DAYS] = profile.streakDays.coerceIn(0, 10000)
            prefs[Keys.LAST_STUDY_DATE] = profile.lastStudyDate.take(20)
            prefs[Keys.HEARTS] = profile.hearts.coerceIn(0, 5)
            prefs[Keys.LAST_HEART_REGEN_MILLIS] = profile.lastHeartRegenMillis.coerceAtLeast(0L)
            prefs[Keys.UNLIMITED_HEARTS_UNTIL_MILLIS] = profile.unlimitedHeartsUntilMillis.coerceAtLeast(0L)
            prefs[Keys.COINS] = profile.coins.coerceAtLeast(0)
            prefs[Keys.GEMS] = profile.gems.coerceAtLeast(0)
            prefs[Keys.STREAK_FREEZE_COUNT] = profile.streakFreezeCount.coerceIn(0, 2)
            prefs[Keys.DOUBLE_COINS_COUNT] = profile.doubleCoinsCount.coerceAtLeast(0)
            prefs[Keys.FIFTY_FIFTY_COUNT] = profile.fiftyFiftyCount.coerceAtLeast(0)
            prefs[Keys.SECOND_CHANCE_COUNT] = profile.secondChanceCount.coerceAtLeast(0)
            prefs[Keys.GRAMMAR_HINT_COUNT] = profile.grammarHintCount.coerceAtLeast(0)
            prefs[Keys.ACTIVE_STUDY_DATES] = profile.activeStudyDates.distinct().takeLast(60).joinToString(",")
            prefs[Keys.FROZEN_DATES] = profile.frozenDates.distinct().takeLast(30).joinToString(",")
            val mergedClaims = GamificationEngine.mergeDailyClaimDates(
                first = decodeClaimDates(prefs[Keys.DAILY_CLAIM_DATES]),
                second = profile.dailyClaimDates,
                legacyDailyBonusDate = profile.lastDailyBonusDate.ifBlank {
                    prefs[Keys.LAST_DAILY_BONUS_DATE].orEmpty()
                }
            )
            val dailyBonusDate = mergedClaims[DailyRewardPackageId.DAILY_BONUS.id]
                ?: profile.lastDailyBonusDate.take(20)
            prefs[Keys.LAST_DAILY_BONUS_DATE] = dailyBonusDate.take(20)
            prefs[Keys.DAILY_CLAIM_DATES] = encodeClaimDates(mergedClaims)
        }
    }

    suspend fun getGuestDailyClaimDates(): Map<String, String> {
        val prefs = context.appDataStore.data.first()
        return GamificationEngine.mergeDailyClaimDates(
            first = decodeClaimDates(prefs[Keys.DAILY_CLAIM_DATES]),
            second = emptyMap(),
            legacyDailyBonusDate = prefs[Keys.LAST_DAILY_BONUS_DATE].orEmpty()
        )
    }

    suspend fun getAccountDailyClaimDates(uid: String): Map<String, String> {
        if (uid.isBlank()) return emptyMap()
        val prefs = context.appDataStore.data.first()
        val allByAccount = decodeAccountClaimDates(prefs[Keys.DAILY_CLAIM_DATES_BY_ACCOUNT])
        return allByAccount[uid].orEmpty()
    }

    suspend fun saveAccountDailyClaimDates(uid: String, claimDates: Map<String, String>) {
        if (uid.isBlank()) return
        context.appDataStore.edit { prefs ->
            val allByAccount = decodeAccountClaimDates(prefs[Keys.DAILY_CLAIM_DATES_BY_ACCOUNT]).toMutableMap()
            val merged = GamificationEngine.mergeDailyClaimDates(
                first = allByAccount[uid].orEmpty(),
                second = claimDates
            )
            allByAccount[uid] = merged
            prefs[Keys.DAILY_CLAIM_DATES_BY_ACCOUNT] = encodeAccountClaimDates(allByAccount)
        }
    }

    val readLessonKeys: Flow<Set<String>> = context.appDataStore.data.map { prefs ->
        decodeDates(prefs[Keys.READ_LESSON_KEYS]).toSet()
    }

    suspend fun markLessonRead(key: String) {
        if (key.isBlank()) return
        context.appDataStore.edit { prefs ->
            val current = decodeDates(prefs[Keys.READ_LESSON_KEYS]).toMutableSet()
            if (current.add(key)) {
                prefs[Keys.READ_LESSON_KEYS] = current.joinToString(",")
            }
        }
    }

    val soundAnimationSettings: Flow<SoundAnimationSettings> = context.appDataStore.data.map { prefs ->
        val legacyQuizSound = prefs[Keys.SOUND_EFFECTS_ENABLED] ?: true
        SoundAnimationSettings(
            uiClickSoundEnabled = prefs[Keys.UI_CLICK_SOUND_ENABLED] ?: true,
            quizRewardSoundEnabled = prefs[Keys.QUIZ_REWARD_SOUND_ENABLED] ?: legacyQuizSound,
            visualAnimationsEnabled = prefs[Keys.VISUAL_ANIMATIONS_ENABLED] ?: true,
            hapticFeedbackEnabled = prefs[Keys.HAPTIC_FEEDBACK_ENABLED] ?: true
        )
    }

    val soundEffectsEnabled: Flow<Boolean> = soundAnimationSettings.map { it.quizRewardSoundEnabled }

    suspend fun updateSoundAnimationSettings(settings: SoundAnimationSettings) {
        context.appDataStore.edit { prefs ->
            prefs[Keys.UI_CLICK_SOUND_ENABLED] = settings.uiClickSoundEnabled
            prefs[Keys.QUIZ_REWARD_SOUND_ENABLED] = settings.quizRewardSoundEnabled
            prefs[Keys.SOUND_EFFECTS_ENABLED] = settings.quizRewardSoundEnabled
            prefs[Keys.VISUAL_ANIMATIONS_ENABLED] = settings.visualAnimationsEnabled
            prefs[Keys.HAPTIC_FEEDBACK_ENABLED] = settings.hapticFeedbackEnabled
        }
    }

    suspend fun setSoundEffectsEnabled(enabled: Boolean) {
        context.appDataStore.edit { prefs ->
            prefs[Keys.QUIZ_REWARD_SOUND_ENABLED] = enabled
            prefs[Keys.SOUND_EFFECTS_ENABLED] = enabled
        }
    }

    suspend fun updateLastSynced(millis: Long) {
        context.appDataStore.edit { it[Keys.LAST_SYNCED_MILLIS] = millis }
    }

    private fun decodeDates(raw: String?): List<String> =
        raw?.split(",")?.map { it.trim() }?.filter { it.isNotBlank() }?.distinct().orEmpty()

    private fun encodeClaimDates(map: Map<String, String>): String {
        val obj = JSONObject()
        map.forEach { (k, v) ->
            if (k in DailyRewardPackageId.validIds && GamificationEngine.isValidDateKey(v)) {
                obj.put(k, v)
            }
        }
        return obj.toString()
    }

    private fun decodeClaimDates(raw: String?): Map<String, String> {
        if (raw.isNullOrBlank()) return emptyMap()
        return try {
            val obj = JSONObject(raw)
            buildMap {
                val keys = obj.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    val value = obj.optString(key, "").trim()
                    if (key in DailyRewardPackageId.validIds && GamificationEngine.isValidDateKey(value)) {
                        put(key, value)
                    }
                }
            }
        } catch (_: Exception) {
            emptyMap()
        }
    }

    private fun encodeAccountClaimDates(map: Map<String, Map<String, String>>): String {
        val root = JSONObject()
        map.forEach { (uid, claims) ->
            if (uid.isNotBlank()) {
                val inner = JSONObject()
                claims.forEach { (k, v) ->
                    if (k in DailyRewardPackageId.validIds && GamificationEngine.isValidDateKey(v)) {
                        inner.put(k, v)
                    }
                }
                root.put(uid, inner)
            }
        }
        return root.toString()
    }

    private fun decodeAccountClaimDates(raw: String?): Map<String, Map<String, String>> {
        if (raw.isNullOrBlank()) return emptyMap()
        return try {
            val root = JSONObject(raw)
            buildMap {
                val uidKeys = root.keys()
                while (uidKeys.hasNext()) {
                    val uid = uidKeys.next()
                    val inner = root.optJSONObject(uid) ?: continue
                    val claims = buildMap {
                        val pkgKeys = inner.keys()
                        while (pkgKeys.hasNext()) {
                            val pkg = pkgKeys.next()
                            val date = inner.optString(pkg, "").trim()
                            if (pkg in DailyRewardPackageId.validIds && GamificationEngine.isValidDateKey(date)) {
                                put(pkg, date)
                            }
                        }
                    }
                    if (uid.isNotBlank()) {
                        put(uid, claims)
                    }
                }
            }
        } catch (_: Exception) {
            emptyMap()
        }
    }
}
