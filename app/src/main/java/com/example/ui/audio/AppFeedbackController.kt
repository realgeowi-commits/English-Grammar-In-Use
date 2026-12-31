package com.example.ui.audio

import android.os.Build
import android.view.HapticFeedbackConstants
import android.view.View
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.hapticfeedback.HapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalView
import com.example.domain.model.SoundAnimationSettings

/**
 * Centralized UI feedback helper respecting the user's independent Sound, Animation,
 * and Haptic toggles from DataStore / Firestore profile.
 */
class AppFeedbackController(
    val settings: SoundAnimationSettings = SoundAnimationSettings(),
    private val view: View? = null,
    private val haptic: HapticFeedback? = null
) {
    val uiClickEnabled: Boolean get() = settings.uiClickSoundEnabled
    val quizSoundEnabled: Boolean get() = settings.quizRewardSoundEnabled
    val animationsEnabled: Boolean get() = settings.visualAnimationsEnabled
    val hapticsEnabled: Boolean get() = settings.hapticFeedbackEnabled

    fun click() {
        QuizSoundEffects.playUiClick(enabled = uiClickEnabled)
        performLightHaptic()
    }

    fun navTab() {
        QuizSoundEffects.playNavTab(enabled = uiClickEnabled)
        performLightHaptic()
    }

    fun select() {
        QuizSoundEffects.playSelect(enabled = uiClickEnabled)
        performLightHaptic()
    }

    fun toggle(turnedOn: Boolean) {
        QuizSoundEffects.playToggle(enabled = uiClickEnabled, turnedOn = turnedOn)
        performLightHaptic()
    }

    fun hapticTap() {
        performLightHaptic()
    }

    fun hapticSuccess() {
        if (!hapticsEnabled) return
        if (view != null) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                view.performHapticFeedback(HapticFeedbackConstants.CONFIRM)
            } else {
                view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
            }
        } else {
            haptic?.performHapticFeedback(HapticFeedbackType.TextHandleMove)
        }
    }

    fun hapticError() {
        if (!hapticsEnabled) return
        if (view != null) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                view.performHapticFeedback(HapticFeedbackConstants.REJECT)
            } else {
                view.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS)
            }
        } else {
            haptic?.performHapticFeedback(HapticFeedbackType.LongPress)
        }
    }

    fun quizCorrect(isTypoAccepted: Boolean = false) {
        QuizSoundEffects.playCorrect(enabled = quizSoundEnabled, isTypoAccepted = isTypoAccepted)
    }

    fun quizWrong() {
        QuizSoundEffects.playWrong(enabled = quizSoundEnabled)
    }

    fun combo(comboCount: Int) {
        QuizSoundEffects.playCombo(enabled = quizSoundEnabled, comboCount = comboCount)
    }

    fun streakCelebration() {
        QuizSoundEffects.playStreakCelebration(enabled = quizSoundEnabled)
    }

    fun quizComplete() {
        QuizSoundEffects.playQuizComplete(enabled = quizSoundEnabled)
    }

    fun shopPurchase() {
        QuizSoundEffects.playShopPurchase(enabled = quizSoundEnabled)
        hapticSuccess()
    }

    fun coinReward() {
        QuizSoundEffects.playCoinReward(enabled = quizSoundEnabled)
        hapticSuccess()
    }

    private fun performLightHaptic() {
        if (!hapticsEnabled) return
        if (view != null) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) {
                view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
            } else {
                view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
            }
        } else {
            haptic?.performHapticFeedback(HapticFeedbackType.TextHandleMove)
        }
    }
}

val LocalFeedbackController = staticCompositionLocalOf {
    AppFeedbackController()
}

@Composable
fun ProvideAppFeedback(
    settings: SoundAnimationSettings,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val view = LocalView.current
    val haptic = LocalHapticFeedback.current

    LaunchedEffect(Unit) {
        QuizSoundEffects.initialize(context)
    }

    val controller = remember(settings, view, haptic) {
        AppFeedbackController(settings = settings, view = view, haptic = haptic)
    }

    CompositionLocalProvider(LocalFeedbackController provides controller) {
        content()
    }
}
