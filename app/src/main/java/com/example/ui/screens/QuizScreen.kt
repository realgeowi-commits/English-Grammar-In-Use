package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ElectricBolt
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Filter2
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.MonetizationOn
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.model.AnswerEvaluation
import com.example.domain.model.AnswerEvaluator
import com.example.domain.model.BoosterType
import com.example.domain.model.GamificationEngine
import com.example.domain.model.QuestionType
import com.example.domain.model.QuizMode
import com.example.domain.model.UserProfileData
import com.example.ui.audio.LocalFeedbackController
import com.example.ui.components.HeartPillBadge
import com.example.ui.components.OutOfHeartsDialog
import com.example.ui.components.TappableEnglishText
import com.example.ui.state.ActiveQuizState
import com.example.ui.theme.BrandAmber
import com.example.ui.theme.BrandBlue
import com.example.ui.theme.BrandTeal
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.GamificationBooster
import com.example.ui.theme.GamificationCoin
import com.example.ui.theme.GamificationHeart
import com.example.ui.theme.SuccessGreen
import kotlin.math.roundToInt

@Composable
fun QuizScreen(
    state: ActiveQuizState,
    profile: UserProfileData,
    isUnlimitedHearts: Boolean,
    nextRegenInMillis: Long,
    soundEffectsEnabled: Boolean,
    onToggleSoundEffects: () -> Unit,
    onOpenSoundSettings: () -> Unit,
    onBack: () -> Unit,
    onOpenHeartDialog: () -> Unit,
    onOpenBackgroundSheet: () -> Unit,
    onSelectAnswer: (String) -> Unit,
    onToggleHint: () -> Unit,
    onActivateBooster: (BoosterType) -> Unit,
    onRefillHeartsInQuiz: () -> Unit,
    onBuyUnlimitedInQuiz: () -> Unit,
    onPracticeVocabFromQuiz: () -> Unit,
    onCheckAnswer: () -> Unit,
    onNextOrFinish: () -> Unit,
    onPrevious: () -> Unit,
    onWordTap: (word: String, fullSentence: String) -> Unit,
    onTranslateSentence: (fullSentence: String) -> Unit,
    onTranslationDisabledTap: () -> Unit = {}
) {
    var showExitConfirmDialog by remember { mutableStateOf(false) }

    // Intercept system back press — show confirmation dialog instead of closing immediately
    BackHandler {
        showExitConfirmDialog = true
    }

    val feedback = LocalFeedbackController.current
    val question = state.currentQuestion ?: return
    val progress = ((state.currentIndex + 1).toFloat() / state.questions.size.coerceAtLeast(1)).coerceIn(0f, 1f)
    val userAns = state.currentAnswer
    val checked = state.isAnswerSubmitted
    val currentEval: AnswerEvaluation? = if (checked) {
        state.currentEvaluation ?: AnswerEvaluator.evaluate(question, userAns)
    } else null
    val isCorrect = if (checked) {
        state.isCorrect ?: (currentEval?.isCorrect == true)
    } else {
        false
    }

    // Trigger haptic feedback & animations strictly for the active question
    val shakeOffset = remember(question.id, state.currentIndex) { Animatable(0f) }
    LaunchedEffect(question.id, state.currentIndex) {
        shakeOffset.snapTo(0f)
    }
    LaunchedEffect(question.id, state.currentIndex, state.lastFeedbackTrigger, checked, isCorrect, feedback.animationsEnabled, feedback.hapticsEnabled) {
        if (state.lastFeedbackTrigger > 0) {
            if (checked && isCorrect) {
                feedback.hapticSuccess()
            } else if ((checked && !isCorrect) || state.lastAnswerProtected) {
                feedback.hapticError()
                if (feedback.animationsEnabled) {
                    shakeOffset.snapTo(0f)
                    shakeOffset.animateTo(
                        targetValue = 0f,
                        animationSpec = keyframes {
                            durationMillis = 360
                            (-14f) at 50
                            14f at 110
                            (-10f) at 170
                            10f at 230
                            (-5f) at 290
                            0f at 360
                        }
                    )
                } else {
                    shakeOffset.snapTo(0f)
                }
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .imePadding(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
        ) {
            // Top bar with Exit, Sound Toggle, Background, Hearts & Progress
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = {
                            feedback.click()
                            showExitConfirmDialog = true
                        },
                        modifier = Modifier.testTag("quiz_close_button")
                    ) {
                        Icon(Icons.Rounded.Close, contentDescription = "Keluar kuis")
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (state.unitNumber > 0) "Unit ${state.unitNumber}: ${state.unitTitle}" else state.unitTitle,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 1
                        )
                        Text(
                            text = buildString {
                                append("Soal ${state.currentIndex + 1} dari ${state.questions.size} • ${state.questionMode.shortLabel}")
                                if (state.sourceLabel.isNotBlank()) {
                                    append(" • ${state.sourceLabel}")
                                }
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1
                        )
                    }
                    val anySoundOn = soundEffectsEnabled || feedback.uiClickEnabled
                    IconButton(
                        onClick = {
                            feedback.click()
                            onOpenSoundSettings()
                        },
                        modifier = Modifier.testTag("quiz_sound_toggle_button")
                    ) {
                        Icon(
                            imageVector = if (anySoundOn) {
                                Icons.AutoMirrored.Rounded.VolumeUp
                            } else {
                                Icons.AutoMirrored.Rounded.VolumeOff
                            },
                            contentDescription = "Pengaturan suara dan animasi",
                            tint = if (soundEffectsEnabled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(
                        onClick = {
                            feedback.click()
                            onOpenBackgroundSheet()
                        }
                    ) {
                        Icon(Icons.Rounded.Palette, contentDescription = "Ganti background")
                    }
                    HeartPillBadge(
                        hearts = profile.hearts,
                        isUnlimited = isUnlimitedHearts,
                        pulseTrigger = state.heartLostPulse,
                        onClick = onOpenHeartDialog,
                        testTag = "quiz_top_hearts_badge"
                    )
                }
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp)
                        .height(9.dp)
                        .clip(CircleShape),
                    color = SuccessGreen,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
            }

            // Question Body & Feedback Banner isolated per question via key()
            // so Compose discards the previous question's colors/animations immediately on Next.
            key(question.id, state.currentIndex) {
                val q = question
                val qChecked = state.isAnswerSubmitted
                val qEval = currentEval
                val qCorrect = qChecked && (state.isCorrect ?: (qEval?.isCorrect == true))

                val bounceScale by animateFloatAsState(
                    targetValue = if (feedback.animationsEnabled && qChecked && qCorrect) 1.02f else 1f,
                    animationSpec = if (qChecked && feedback.animationsEnabled) {
                        spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessMedium
                        )
                    } else {
                        snap()
                    },
                    label = "answer_card_bounce"
                )

                val cardBorderColor by animateColorAsState(
                    targetValue = when {
                        qChecked && qCorrect -> SuccessGreen
                        qChecked && !qCorrect -> ErrorRed
                        else -> MaterialTheme.colorScheme.outlineVariant
                    },
                    animationSpec = if (qChecked && feedback.animationsEnabled) tween(260) else snap(),
                    label = "question_card_border"
                )

                val cardBgColor by animateColorAsState(
                    targetValue = when {
                        qChecked && qCorrect -> SuccessGreen.copy(alpha = 0.08f)
                        qChecked && !qCorrect -> ErrorRed.copy(alpha = 0.08f)
                        else -> MaterialTheme.colorScheme.surface.copy(alpha = 0.96f)
                    },
                    animationSpec = if (qChecked && feedback.animationsEnabled) tween(260) else snap(),
                    label = "question_card_bg"
                )

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Question Type Badge & Hint trigger
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val badgeAccent = when (q.type) {
                            QuestionType.MULTIPLE_CHOICE -> BrandBlue
                            QuestionType.FILL_IN_BLANK -> BrandTeal
                            QuestionType.TRANSLATE_ID_TO_EN -> GamificationBooster
                            QuestionType.TRANSLATE_EN_TO_ID -> BrandAmber
                        }
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = badgeAccent.copy(alpha = 0.14f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                if (q.type == QuestionType.TRANSLATE_ID_TO_EN || q.type == QuestionType.TRANSLATE_EN_TO_ID) {
                                    Icon(
                                        Icons.Rounded.Translate,
                                        contentDescription = null,
                                        tint = badgeAccent,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                                Text(
                                    text = q.type.labelId,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = badgeAccent
                                )
                            }
                        }
                        if (q.hint.isNotBlank()) {
                            TextButton(
                                onClick = {
                                    feedback.click()
                                    onToggleHint()
                                },
                                modifier = Modifier.testTag("quiz_hint_button")
                            ) {
                                Icon(Icons.Rounded.Lightbulb, null, tint = BrandAmber, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(4.dp))
                                Text(if (state.showHint) "Tutup Petunjuk" else "Petunjuk")
                            }
                        }
                    }

                    AnimatedVisibility(visible = state.showHint) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = q.hint,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    // Active Booster Status Pills
                    AnimatedVisibility(visible = state.doubleCoinsRemaining > 0 || state.isSecondChanceArmedCurrent) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            if (state.doubleCoinsRemaining > 0) {
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = GamificationCoin.copy(alpha = 0.16f),
                                    border = BorderStroke(1.dp, GamificationCoin.copy(alpha = 0.4f))
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(Icons.Rounded.ElectricBolt, null, tint = GamificationCoin, modifier = Modifier.size(15.dp))
                                        Text(
                                            text = "2x Koin (${state.doubleCoinsRemaining} soal)",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                            color = GamificationCoin
                                        )
                                    }
                                }
                            }
                            if (state.isSecondChanceArmedCurrent) {
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = SuccessGreen.copy(alpha = 0.14f),
                                    border = BorderStroke(1.dp, SuccessGreen.copy(alpha = 0.4f))
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(Icons.Rounded.Shield, null, tint = SuccessGreen, modifier = Modifier.size(15.dp))
                                        Text(
                                            text = "Second Chance Aktif",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                            color = SuccessGreen
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Second Chance Saved Banner
                    AnimatedVisibility(visible = state.lastAnswerProtected && !qChecked) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = SuccessGreen.copy(alpha = 0.12f),
                            border = BorderStroke(1.dp, SuccessGreen.copy(alpha = 0.4f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Rounded.Shield, null, tint = SuccessGreen, modifier = Modifier.size(20.dp))
                                Text(
                                    text = "Kesempatan Kedua melindungi hatimu! Coba pilih jawaban lain.",
                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = SuccessGreen
                                )
                            }
                        }
                    }

                    // Grammar Hint Formula Card (revealed by booster)
                    AnimatedVisibility(visible = q.id in state.revealedGrammarHintIds) {
                        val formulaText = GamificationEngine.extractGrammarFormula(q)
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = GamificationBooster.copy(alpha = 0.10f),
                            border = BorderStroke(1.dp, GamificationBooster.copy(alpha = 0.35f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("grammar_hint_formula_card")
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(Icons.Rounded.MenuBook, null, tint = GamificationBooster, modifier = Modifier.size(16.dp))
                                    Text(
                                        text = "Petunjuk Rumus Grammar",
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = GamificationBooster
                                    )
                                }
                                Text(
                                    text = formulaText,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    // Main Question Card (bounces green on correct, shakes red on wrong!)
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = cardBgColor),
                        border = BorderStroke(if (qChecked) 2.dp else 1.dp, cardBorderColor),
                        elevation = CardDefaults.cardElevation(defaultElevation = if (qChecked) 4.dp else 2.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .scale(bounceScale)
                            .offset { IntOffset(if (q.id == question.id) shakeOffset.value.roundToInt() else 0, 0) }
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            val canTapToTranslate = state.isTapToTranslateEnabled
                            val disabledHint = stringResource(R.string.tap_to_translate_disabled_hint)
                            if (q.type == QuestionType.TRANSLATE_ID_TO_EN) {
                                Text(
                                    text = "🇮🇩 → 🇬🇧 Terjemahkan kalimat ini ke Bahasa Inggris:",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = GamificationBooster
                                )
                                TappableEnglishText(
                                    text = q.prompt,
                                    style = MaterialTheme.typography.titleLarge,
                                    onWordTap = onWordTap,
                                    onTranslateSentenceTap = onTranslateSentence,
                                    showTranslateHintChip = true,
                                    enabled = canTapToTranslate,
                                    disabledHintText = disabledHint,
                                    onDisabledTap = onTranslationDisabledTap
                                )
                            } else {
                                if (q.type == QuestionType.TRANSLATE_EN_TO_ID) {
                                    Text(
                                        text = "🇬🇧 → 🇮🇩 Terjemahkan kalimat ini ke Bahasa Indonesia:",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.SemiBold,
                                        color = BrandAmber
                                    )
                                }
                                TappableEnglishText(
                                    text = q.prompt,
                                    style = MaterialTheme.typography.titleLarge,
                                    onWordTap = onWordTap,
                                    onTranslateSentenceTap = onTranslateSentence,
                                    showTranslateHintChip = true,
                                    enabled = canTapToTranslate,
                                    disabledHintText = disabledHint,
                                    onDisabledTap = onTranslationDisabledTap
                                )
                            }
                        }
                    }

                    // Answer Input Area
                    when (q.type) {
                        QuestionType.MULTIPLE_CHOICE -> {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                q.options.forEachIndexed { idx, option ->
                                    val eliminated = option in state.activeEliminatedOptions
                                    val selected = state.selectedOption == option
                                    val optionCorrect = option.equals(q.correctAnswer, ignoreCase = true)

                                    val optScale by animateFloatAsState(
                                        targetValue = if (feedback.animationsEnabled && qChecked && selected && optionCorrect) 1.03f else 1f,
                                        animationSpec = if (qChecked && feedback.animationsEnabled) {
                                            spring(
                                                dampingRatio = Spring.DampingRatioMediumBouncy,
                                                stiffness = Spring.StiffnessMedium
                                            )
                                        } else {
                                            snap()
                                        },
                                        label = "option_bounce_$idx"
                                    )

                                    val borderColor by animateColorAsState(
                                        targetValue = when {
                                            eliminated -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)
                                            qChecked && optionCorrect -> SuccessGreen
                                            qChecked && selected && !optionCorrect -> ErrorRed
                                            selected -> MaterialTheme.colorScheme.primary
                                            else -> MaterialTheme.colorScheme.outlineVariant
                                        },
                                        animationSpec = if (qChecked && feedback.animationsEnabled) tween(220) else snap(),
                                        label = "opt_border_$idx"
                                    )

                                    val bgColor by animateColorAsState(
                                        targetValue = when {
                                            eliminated -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                                            qChecked && optionCorrect -> SuccessGreen.copy(alpha = 0.16f)
                                            qChecked && selected && !optionCorrect -> ErrorRed.copy(alpha = 0.16f)
                                            selected -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                                            else -> MaterialTheme.colorScheme.surface.copy(alpha = 0.94f)
                                        },
                                        animationSpec = if (qChecked && feedback.animationsEnabled) tween(220) else snap(),
                                        label = "opt_bg_$idx"
                                    )

                                    val labelLetter = ('A' + idx).toString()

                                    Surface(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .scale(optScale)
                                            .offset {
                                                IntOffset(
                                                    if (q.id == question.id && qChecked && selected && !optionCorrect) {
                                                        shakeOffset.value.roundToInt()
                                                    } else 0,
                                                    0
                                                )
                                            }
                                            .testTag("quiz_option_$idx")
                                            .clip(RoundedCornerShape(16.dp))
                                            .clickable(enabled = !qChecked && !eliminated) {
                                                feedback.select()
                                                onSelectAnswer(option)
                                            },
                                        shape = RoundedCornerShape(16.dp),
                                        color = bgColor,
                                        border = BorderStroke(
                                            if (selected || (qChecked && optionCorrect)) 2.dp else 1.dp,
                                            borderColor
                                        )
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(30.dp)
                                                    .clip(CircleShape)
                                                    .background(borderColor.copy(alpha = if (selected || (qChecked && optionCorrect)) 1f else 0.16f)),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Text(
                                                    text = labelLetter,
                                                    style = MaterialTheme.typography.labelMedium,
                                                    color = when {
                                                        eliminated -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.45f)
                                                        selected || (qChecked && optionCorrect) -> Color.White
                                                        else -> MaterialTheme.colorScheme.onSurface
                                                    }
                                                )
                                            }
                                            Spacer(Modifier.width(12.dp))
                                            Text(
                                                text = option,
                                                style = MaterialTheme.typography.bodyLarge.copy(
                                                    textDecoration = if (eliminated) TextDecoration.LineThrough else TextDecoration.None
                                                ),
                                                color = if (eliminated) {
                                                    MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.45f)
                                                } else {
                                                    MaterialTheme.colorScheme.onSurface
                                                },
                                                modifier = Modifier.weight(1f)
                                            )
                                            if (qChecked && optionCorrect) {
                                                Icon(
                                                    Icons.Rounded.CheckCircle,
                                                    contentDescription = "Benar",
                                                    tint = SuccessGreen,
                                                    modifier = Modifier.size(22.dp)
                                                )
                                            } else if (qChecked && selected && !optionCorrect) {
                                                Icon(
                                                    Icons.Rounded.Cancel,
                                                    contentDescription = "Salah",
                                                    tint = ErrorRed,
                                                    modifier = Modifier.size(22.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        QuestionType.FILL_IN_BLANK,
                        QuestionType.TRANSLATE_ID_TO_EN,
                        QuestionType.TRANSLATE_EN_TO_ID -> {
                            val isTranslation = q.type != QuestionType.FILL_IN_BLANK
                            val labelText = when (q.type) {
                                QuestionType.TRANSLATE_ID_TO_EN -> "Ketik terjemahan dalam bahasa Inggris"
                                QuestionType.TRANSLATE_EN_TO_ID -> "Ketik terjemahan dalam bahasa Indonesia"
                                else -> "Ketik jawaban bahasa Inggris"
                            }
                            val placeholderText = when (q.type) {
                                QuestionType.TRANSLATE_ID_TO_EN -> "Contoh: I am studying English now."
                                QuestionType.TRANSLATE_EN_TO_ID -> "Contoh: Saya sedang belajar bahasa Inggris sekarang."
                                else -> "Contoh: is raining"
                            }

                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedTextField(
                                    value = state.userTextInput,
                                    onValueChange = { if (!qChecked) onSelectAnswer(it) },
                                    label = { Text(labelText) },
                                    placeholder = { Text(placeholderText) },
                                    singleLine = !isTranslation,
                                    minLines = if (isTranslation) 2 else 1,
                                    maxLines = if (isTranslation) 4 else 1,
                                    readOnly = qChecked,
                                    shape = RoundedCornerShape(16.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = when {
                                            qChecked && qCorrect -> SuccessGreen
                                            qChecked && !qCorrect -> ErrorRed
                                            else -> MaterialTheme.colorScheme.primary
                                        },
                                        unfocusedBorderColor = when {
                                            qChecked && qCorrect -> SuccessGreen
                                            qChecked && !qCorrect -> ErrorRed
                                            else -> MaterialTheme.colorScheme.outline
                                        },
                                        focusedContainerColor = when {
                                            qChecked && qCorrect -> SuccessGreen.copy(alpha = 0.08f)
                                            qChecked && !qCorrect -> ErrorRed.copy(alpha = 0.08f)
                                            else -> MaterialTheme.colorScheme.surface.copy(alpha = 0.94f)
                                        },
                                        unfocusedContainerColor = when {
                                            qChecked && qCorrect -> SuccessGreen.copy(alpha = 0.08f)
                                            qChecked && !qCorrect -> ErrorRed.copy(alpha = 0.08f)
                                            else -> MaterialTheme.colorScheme.surface.copy(alpha = 0.94f)
                                        }
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .scale(bounceScale)
                                        .offset {
                                            IntOffset(
                                                if (q.id == question.id && qChecked && !qCorrect) shakeOffset.value.roundToInt() else 0,
                                                0
                                            )
                                        }
                                        .testTag("quiz_fill_blank_input")
                                )
                                if (!qChecked) {
                                    Text(
                                        text = "✨ Toleransi typo aktif: salah ketik ringan tetap dinilai benar tanpa mengurangi hati.",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(16.dp))
                }

                // Bottom Feedback Banner (inside key() so it is disposed immediately on Next)
                AnimatedVisibility(
                    visible = checked,
                    enter = slideInVertically(initialOffsetY = { it / 2 }) + fadeIn(tween(220)),
                    exit = slideOutVertically(targetOffsetY = { it / 2 }) + fadeOut(tween(150))
                ) {
                    DuolingoFeedbackBanner(
                        question = q,
                        evaluation = currentEval,
                        coinBonus = state.lastAnswerCoinBonus,
                        isLastQuestion = state.isLastQuestion,
                        heartLost = !isCorrect && state.mode == QuizMode.UNIT_QUIZ && !isUnlimitedHearts,
                        enabled = !state.isPausedOutOfHearts,
                        onWordTap = onWordTap,
                        onTranslateSentence = onTranslateSentence,
                        onContinue = onNextOrFinish
                    )
                }
            }

            if (!checked) {
                Surface(
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
                    shadowElevation = 6.dp
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        // Horizontal Booster Strip
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState())
                                .padding(horizontal = 12.dp, vertical = 6.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            QuizBoosterChip(
                                label = "2x Koin",
                                count = profile.doubleCoinsCount,
                                icon = Icons.Rounded.ElectricBolt,
                                accent = GamificationCoin,
                                active = state.doubleCoinsRemaining > 0,
                                enabled = profile.doubleCoinsCount > 0 || state.doubleCoinsRemaining > 0,
                                testTag = "booster_double_coins",
                                onClick = {
                                    feedback.select()
                                    onActivateBooster(BoosterType.DOUBLE_COINS)
                                }
                            )
                            QuizBoosterChip(
                                label = "50:50",
                                count = profile.fiftyFiftyCount,
                                icon = Icons.Rounded.Filter2,
                                accent = BrandBlue,
                                active = state.currentEliminatedOptions.isNotEmpty(),
                                enabled = question.type == QuestionType.MULTIPLE_CHOICE && profile.fiftyFiftyCount > 0 && state.currentEliminatedOptions.isEmpty(),
                                testTag = "booster_fifty_fifty",
                                onClick = {
                                    feedback.select()
                                    onActivateBooster(BoosterType.FIFTY_FIFTY)
                                }
                            )
                            QuizBoosterChip(
                                label = "2nd Chance",
                                count = profile.secondChanceCount,
                                icon = Icons.Rounded.Replay,
                                accent = SuccessGreen,
                                active = state.isSecondChanceArmedCurrent,
                                enabled = state.mode == QuizMode.UNIT_QUIZ && profile.secondChanceCount > 0 && !state.isSecondChanceArmedCurrent,
                                testTag = "booster_second_chance",
                                onClick = {
                                    feedback.select()
                                    onActivateBooster(BoosterType.SECOND_CHANCE)
                                }
                            )
                            QuizBoosterChip(
                                label = "Rumus",
                                count = profile.grammarHintCount,
                                icon = Icons.Rounded.MenuBook,
                                accent = GamificationBooster,
                                active = state.isGrammarHintRevealedCurrent,
                                enabled = profile.grammarHintCount > 0 && !state.isGrammarHintRevealedCurrent,
                                testTag = "booster_grammar_hint",
                                onClick = {
                                    feedback.select()
                                    onActivateBooster(BoosterType.GRAMMAR_HINT)
                                }
                            )
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (state.currentIndex > 0) {
                                OutlinedButton(
                                    onClick = {
                                        feedback.click()
                                        onPrevious()
                                    },
                                    modifier = Modifier.height(50.dp)
                                ) {
                                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Sebelumnya")
                                }
                            }

                            Button(
                                onClick = onCheckAnswer,
                                enabled = userAns.isNotBlank() && !state.isPausedOutOfHearts,
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(52.dp)
                                    .testTag("quiz_check_button")
                            ) {
                                Text(
                                    text = "PERIKSA JAWABAN",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // Exit Confirmation Dialog (triggered by X button or System Back)
    if (showExitConfirmDialog) {
        AlertDialog(
            onDismissRequest = { showExitConfirmDialog = false },
            icon = {
                Icon(
                    Icons.Rounded.Close,
                    contentDescription = null,
                    tint = ErrorRed,
                    modifier = Modifier.size(28.dp)
                )
            },
            title = {
                Text(
                    text = "Keluar dari Kuis?",
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text("Yakin ingin keluar dari kuis? Progres pada sesi kuis ini tidak akan tersimpan.")
            },
            confirmButton = {
                Button(
                    onClick = {
                        feedback.click()
                        showExitConfirmDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
                    modifier = Modifier.testTag("quiz_exit_continue_button")
                ) {
                    Text("Lanjutkan Kuis", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        feedback.click()
                        showExitConfirmDialog = false
                        onBack()
                    },
                    modifier = Modifier.testTag("quiz_exit_confirm_button")
                ) {
                    Text("Keluar Kuis", color = ErrorRed, fontWeight = FontWeight.SemiBold)
                }
            }
        )
    }

    if (state.isPausedOutOfHearts) {
        OutOfHeartsDialog(
            coins = profile.coins,
            gems = profile.gems,
            nextRegenInMillis = nextRegenInMillis,
            onRefillWithCoins = onRefillHeartsInQuiz,
            onBuyUnlimitedWithGems = onBuyUnlimitedInQuiz,
            onPracticeVocab = onPracticeVocabFromQuiz,
            onExitQuiz = onBack
        )
    }
}

@Composable
private fun DuolingoFeedbackBanner(
    question: com.example.domain.model.QuizQuestion,
    evaluation: AnswerEvaluation?,
    coinBonus: Int?,
    isLastQuestion: Boolean,
    heartLost: Boolean,
    enabled: Boolean,
    onWordTap: (word: String, fullSentence: String) -> Unit,
    onTranslateSentence: (fullSentence: String) -> Unit,
    onContinue: () -> Unit
) {
    val isCorrect = evaluation?.isCorrect == true
    val isTypo = evaluation?.isTypoAccepted == true
    val accent = if (isCorrect) SuccessGreen else ErrorRed
    val bgTint = if (isCorrect) {
        SuccessGreen.copy(alpha = 0.14f)
    } else {
        ErrorRed.copy(alpha = 0.14f)
    }

    val feedback = LocalFeedbackController.current
    val iconScale by animateFloatAsState(
        targetValue = if (evaluation != null) 1f else 0.3f,
        animationSpec = if (feedback.animationsEnabled) {
            spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessMedium
            )
        } else {
            tween(0)
        },
        label = "feedback_icon_pop"
    )

    Surface(
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 10.dp,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.45f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("quiz_feedback_banner")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(bgTint)
                .padding(horizontal = 18.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Header row with animated icon + headline + coin / heart badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .scale(iconScale)
                        .clip(CircleShape)
                        .background(accent),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Cancel,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = when {
                            isTypo -> "Benar! (Typo Ringan)"
                            isCorrect -> "Hebat! Jawaban Benar"
                            else -> "Kurang Tepat"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = accent
                    )
                    val englishRefSentence = if (question.type == QuestionType.TRANSLATE_ID_TO_EN) {
                        if (isTypo) (evaluation?.matchedTarget ?: question.correctAnswer) else question.correctAnswer
                    } else null

                    if (isTypo) {
                        Text(
                            text = "Perhatikan penulisan yang tepat:",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (englishRefSentence != null) {
                            TappableEnglishText(
                                text = englishRefSentence,
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                onWordTap = onWordTap,
                                onTranslateSentenceTap = onTranslateSentence,
                                showTranslateHintChip = false
                            )
                        } else {
                            Text(
                                text = evaluation?.matchedTarget ?: question.correctAnswer,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    } else if (!isCorrect) {
                        Text(
                            text = "Jawaban benar:",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold,
                            color = ErrorRed
                        )
                        if (englishRefSentence != null) {
                            TappableEnglishText(
                                text = englishRefSentence,
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                onWordTap = onWordTap,
                                onTranslateSentenceTap = onTranslateSentence,
                                showTranslateHintChip = false
                            )
                        } else {
                            Text(
                                text = question.correctAnswer,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = ErrorRed
                            )
                        }
                    } else if (englishRefSentence != null) {
                        Text(
                            text = "Ketuk kata untuk simpan kosakata:",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        TappableEnglishText(
                            text = englishRefSentence,
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                            onWordTap = onWordTap,
                            onTranslateSentenceTap = onTranslateSentence,
                            showTranslateHintChip = false
                        )
                    }
                }

                if (isCorrect && coinBonus != null && coinBonus > 0) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = GamificationCoin.copy(alpha = 0.22f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(Icons.Rounded.MonetizationOn, null, tint = GamificationCoin, modifier = Modifier.size(15.dp))
                            Text(
                                text = "+$coinBonus Koin",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = GamificationCoin
                            )
                        }
                    }
                } else if (!isCorrect && heartLost) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = GamificationHeart.copy(alpha = 0.18f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(Icons.Rounded.Favorite, null, tint = GamificationHeart, modifier = Modifier.size(14.dp))
                            Text(
                                text = "-1 Hati",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = GamificationHeart
                            )
                        }
                    }
                }
            }

            // Explanation
            Text(
                text = question.explanationId,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(Icons.Rounded.MenuBook, null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(14.dp))
                Text(
                    text = "${question.bookReference} • ${question.pageNumber}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Continue Button
            Button(
                onClick = {
                    feedback.click()
                    onContinue()
                },
                enabled = enabled,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = accent),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("quiz_next_button")
            ) {
                Text(
                    text = when {
                        isLastQuestion -> "LIHAT HASIL & PEMBAHASAN"
                        isCorrect -> "LANJUTKAN"
                        else -> "MENGERTI, LANJUTKAN"
                    },
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, null, tint = Color.White, modifier = Modifier.size(18.dp))
            }
        }
    }
}

@Composable
private fun QuizBoosterChip(
    label: String,
    count: Int,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accent: Color,
    active: Boolean,
    enabled: Boolean,
    testTag: String,
    onClick: () -> Unit
) {
    val bg = when {
        active -> accent
        enabled -> accent.copy(alpha = 0.12f)
        else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
    }
    val contentCol = when {
        active -> Color.White
        enabled -> accent
        else -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
    }
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = bg,
        border = BorderStroke(1.dp, if (enabled || active) accent.copy(alpha = 0.45f) else Color.Transparent),
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(enabled = enabled && !active, onClick = onClick)
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(icon, contentDescription = label, tint = contentCol, modifier = Modifier.size(16.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = contentCol
            )
            Surface(
                shape = CircleShape,
                color = if (active) Color.White.copy(alpha = 0.25f) else contentCol.copy(alpha = 0.16f)
            ) {
                Text(
                    text = if (active) "✓" else "$count",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = contentCol,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp)
                )
            }
        }
    }
}
