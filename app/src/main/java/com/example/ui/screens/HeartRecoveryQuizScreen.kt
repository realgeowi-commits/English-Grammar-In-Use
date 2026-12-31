package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Book
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.domain.model.GamificationConstants
import com.example.ui.audio.LocalFeedbackController
import com.example.ui.state.HeartRecoveryQuestion
import com.example.ui.state.HeartRecoveryQuizState
import com.example.ui.state.RecoveryFeedbackStatus
import com.example.ui.theme.BrandAmber
import com.example.ui.theme.BrandBlue
import com.example.ui.theme.BrandTeal
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.GamificationBooster
import com.example.ui.theme.GamificationFlame
import com.example.ui.theme.GamificationHeart
import com.example.ui.theme.SuccessGreen
import kotlinx.coroutines.delay

@Composable
fun HeartRecoveryQuizScreen(
    state: HeartRecoveryQuizState,
    currentHearts: Int,
    onOpenSoundSettings: () -> Unit,
    onSelectOption: (String) -> Unit,
    onNextQuestion: () -> Unit,
    onContinueAfterAward: () -> Unit,
    onResumeUnitQuiz: () -> Unit,
    onExit: () -> Unit
) {
    BackHandler(onBack = onExit)

    val feedback = LocalFeedbackController.current
    val question = state.currentQuestion ?: return
    val isFullHearts = currentHearts >= GamificationConstants.MAX_HEARTS

    // Smooth Quizizz-style auto-advance timer bar once answered
    val autoAdvanceProgress = remember { Animatable(0f) }
    LaunchedEffect(state.questionSeq, state.feedbackStatus, state.showHeartAwardOverlay) {
        if (state.isAnswered && !state.showHeartAwardOverlay) {
            val durationMs = if (state.feedbackStatus == RecoveryFeedbackStatus.CORRECT) 1250 else 1900
            autoAdvanceProgress.snapTo(1f)
            autoAdvanceProgress.animateTo(
                targetValue = 0f,
                animationSpec = tween(durationMillis = durationMs, easing = LinearEasing)
            )
            onNextQuestion()
        } else {
            autoAdvanceProgress.snapTo(0f)
        }
    }

    // Subtle shake for wrong answer
    val cardShakeX = remember(question.id, state.questionSeq) { Animatable(0f) }
    LaunchedEffect(question.id, state.questionSeq) {
        cardShakeX.snapTo(0f)
    }
    LaunchedEffect(question.id, state.questionSeq, state.lastAnswerAnimTrigger, feedback.animationsEnabled, feedback.hapticsEnabled) {
        if (state.feedbackStatus == RecoveryFeedbackStatus.WRONG) {
            feedback.hapticError()
            if (feedback.animationsEnabled) {
                listOf(-14f, 14f, -10f, 10f, -6f, 6f, 0f).forEach { target ->
                    cardShakeX.animateTo(target, tween(40))
                }
            } else {
                cardShakeX.snapTo(0f)
            }
        } else if (state.feedbackStatus == RecoveryFeedbackStatus.CORRECT) {
            feedback.hapticSuccess()
        }
    }

    // Combo badge bounce scale
    val comboScale = remember { Animatable(1f) }
    LaunchedEffect(state.currentCombo, feedback.animationsEnabled) {
        if (state.currentCombo >= 2 && feedback.animationsEnabled) {
            comboScale.snapTo(1.38f)
            comboScale.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessMedium
                )
            )
        } else {
            comboScale.snapTo(1f)
        }
    }

    // Heart pill pulse when recovered
    val heartPulse = remember { Animatable(1f) }
    LaunchedEffect(currentHearts, feedback.animationsEnabled) {
        if (state.heartsRecoveredInSession > 0 && feedback.animationsEnabled) {
            heartPulse.snapTo(1.32f)
            heartPulse.animateTo(
                targetValue = 1f,
                animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy)
            )
        } else {
            heartPulse.snapTo(1f)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .testTag("heart_recovery_screen"),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .padding(horizontal = 14.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Top bar: Exit + Title/Source + Live Heart Pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                IconButton(
                    onClick = {
                        feedback.click()
                        onExit()
                    },
                    modifier = Modifier.testTag("recovery_close_button")
                ) {
                    Icon(
                        Icons.Rounded.Close,
                        contentDescription = "Keluar latihan pemulihan hati"
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Pemulihan Hati Cepat",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = if (state.usesUserVocabBank) {
                            "Vocabulary Bank (${state.userVocabWordCount} kata) + Kamus Dasar"
                        } else {
                            "Kamus Kosakata Dasar Bawaan"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                val anySoundOn = feedback.uiClickEnabled || feedback.quizSoundEnabled
                IconButton(
                    onClick = {
                        feedback.click()
                        onOpenSoundSettings()
                    },
                    modifier = Modifier.testTag("recovery_sound_settings_button")
                ) {
                    Icon(
                        imageVector = if (anySoundOn) {
                            Icons.AutoMirrored.Rounded.VolumeUp
                        } else {
                            Icons.AutoMirrored.Rounded.VolumeOff
                        },
                        contentDescription = "Pengaturan suara dan animasi",
                        tint = if (anySoundOn) {
                            MaterialTheme.colorScheme.onBackground
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                }

                // Live heart badge
                Surface(
                    shape = RoundedCornerShape(50),
                    color = GamificationHeart.copy(alpha = 0.14f),
                    border = BorderStroke(1.dp, GamificationHeart.copy(alpha = 0.35f)),
                    modifier = Modifier
                        .scale(heartPulse.value)
                        .testTag("recovery_heart_counter")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = "Jumlah hati saat ini",
                            tint = GamificationHeart,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "$currentHearts/${GamificationConstants.MAX_HEARTS}",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                            color = GamificationHeart
                        )
                    }
                }
            }

            // Heart Charge Progress Strip + Combo Flame Banner
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                shadowElevation = 1.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                Icons.Rounded.Bolt,
                                contentDescription = null,
                                tint = BrandAmber,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "Target +1 Hati: ${state.roundCorrectCount}/${state.targetCorrectPerHeart} Benar",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        // Combo badge with spring pop animation
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = if (state.currentCombo >= 2) {
                                GamificationFlame.copy(alpha = 0.16f)
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant
                            },
                            border = BorderStroke(
                                1.dp,
                                if (state.currentCombo >= 2) GamificationFlame.copy(alpha = 0.5f) else Color.Transparent
                            ),
                            modifier = Modifier
                                .scale(comboScale.value)
                                .testTag("recovery_combo_badge")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    Icons.Rounded.LocalFireDepartment,
                                    contentDescription = "Combo beruntun",
                                    tint = if (state.currentCombo >= 2) GamificationFlame else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = if (state.currentCombo >= 2) "${state.currentCombo}x Combo!" else "Combo ${state.currentCombo}",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                                    color = if (state.currentCombo >= 2) GamificationFlame else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    // 4-slot animated charge meter
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        repeat(state.targetCorrectPerHeart) { idx ->
                            val filled = idx < state.roundCorrectCount
                            val slotFill by animateFloatAsState(
                                targetValue = if (filled) 1f else 0f,
                                animationSpec = if (feedback.animationsEnabled) {
                                    spring(dampingRatio = Spring.DampingRatioMediumBouncy)
                                } else {
                                    tween(0)
                                },
                                label = "charge_slot_$idx"
                            )
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(10.dp)
                                    .clip(CircleShape)
                                    .background(GamificationHeart.copy(alpha = 0.14f))
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(slotFill)
                                        .height(10.dp)
                                        .clip(CircleShape)
                                        .background(
                                            Brush.horizontalGradient(
                                                listOf(GamificationHeart, GamificationFlame)
                                            )
                                        )
                                )
                            }
                        }
                        Icon(
                            imageVector = if (state.roundCorrectCount >= state.targetCorrectPerHeart) {
                                Icons.Rounded.Favorite
                            } else {
                                Icons.Rounded.FavoriteBorder
                            },
                            contentDescription = "Hadiah +1 hati",
                            tint = GamificationHeart,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            // Scrollable Question + Options Stage
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                key(question.id, state.questionSeq) {
                    val activeQuestion = question
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .graphicsLayer { translationX = cardShakeX.value },
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        // Quizizz-style Vibrant Question Card
                        RecoveryPromptCard(
                            question = activeQuestion,
                            feedbackStatus = state.feedbackStatus,
                            currentCombo = state.currentCombo
                        )

                        // 2x2 Vibrant Tile Grid (or stacked if long text)
                        val useStacked = activeQuestion.options.any { it.length > 26 }
                        if (useStacked) {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                activeQuestion.options.forEachIndexed { idx, opt ->
                                    QuizizzOptionTile(
                                        index = idx,
                                        text = opt,
                                        isSelected = state.selectedOption == opt,
                                        isCorrectOption = opt.equals(activeQuestion.correctAnswer, ignoreCase = true),
                                        feedbackStatus = state.feedbackStatus,
                                        enabled = !state.isAnswered,
                                        minHeight = 62.dp,
                                        onClick = { onSelectOption(opt) },
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                            }
                        } else {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    activeQuestion.options.getOrNull(0)?.let { opt ->
                                        QuizizzOptionTile(
                                            index = 0,
                                            text = opt,
                                            isSelected = state.selectedOption == opt,
                                            isCorrectOption = opt.equals(activeQuestion.correctAnswer, ignoreCase = true),
                                            feedbackStatus = state.feedbackStatus,
                                            enabled = !state.isAnswered,
                                            minHeight = 104.dp,
                                            onClick = { onSelectOption(opt) },
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                    activeQuestion.options.getOrNull(1)?.let { opt ->
                                        QuizizzOptionTile(
                                            index = 1,
                                            text = opt,
                                            isSelected = state.selectedOption == opt,
                                            isCorrectOption = opt.equals(activeQuestion.correctAnswer, ignoreCase = true),
                                            feedbackStatus = state.feedbackStatus,
                                            enabled = !state.isAnswered,
                                            minHeight = 104.dp,
                                            onClick = { onSelectOption(opt) },
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    activeQuestion.options.getOrNull(2)?.let { opt ->
                                        QuizizzOptionTile(
                                            index = 2,
                                            text = opt,
                                            isSelected = state.selectedOption == opt,
                                            isCorrectOption = opt.equals(activeQuestion.correctAnswer, ignoreCase = true),
                                            feedbackStatus = state.feedbackStatus,
                                            enabled = !state.isAnswered,
                                            minHeight = 104.dp,
                                            onClick = { onSelectOption(opt) },
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                    activeQuestion.options.getOrNull(3)?.let { opt ->
                                        QuizizzOptionTile(
                                            index = 3,
                                            text = opt,
                                            isSelected = state.selectedOption == opt,
                                            isCorrectOption = opt.equals(activeQuestion.correctAnswer, ignoreCase = true),
                                            feedbackStatus = state.feedbackStatus,
                                            enabled = !state.isAnswered,
                                            minHeight = 104.dp,
                                            onClick = { onSelectOption(opt) },
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Instant Feedback Banner with auto-advance bar (inside key() so discarded instantly on Next)
                    AnimatedVisibility(
                        visible = state.isAnswered && !state.showHeartAwardOverlay,
                        enter = slideInVertically(tween(220)) { it / 2 } + fadeIn(tween(180)) + scaleIn(initialScale = 0.95f),
                        exit = fadeOut(tween(140))
                    ) {
                        val isCorrect = state.feedbackStatus == RecoveryFeedbackStatus.CORRECT
                        val accent = if (isCorrect) SuccessGreen else ErrorRed
                        val comboCallout = when {
                            !isCorrect -> "Belum Tepat"
                            state.currentCombo >= 5 -> "UNSTOPPABLE! ${state.currentCombo}x Combo!"
                            state.currentCombo >= 3 -> "Luar Biasa! ${state.currentCombo}x Combo!"
                            state.currentCombo == 2 -> "Mantap! 2x Beruntun!"
                            else -> "Benar! +1 Progres Hati"
                        }
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = accent.copy(alpha = 0.14f),
                            border = BorderStroke(1.5.dp, accent.copy(alpha = 0.5f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("recovery_feedback_banner")
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Icon(
                                            imageVector = if (isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Cancel,
                                            contentDescription = null,
                                            tint = accent,
                                            modifier = Modifier.size(22.dp)
                                        )
                                        Text(
                                            text = comboCallout,
                                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                                            color = accent
                                        )
                                    }
                                    TextButton(
                                        onClick = {
                                            feedback.click()
                                            onNextQuestion()
                                        },
                                        modifier = Modifier.testTag("recovery_next_button")
                                    ) {
                                        Text(
                                            text = "Lanjut",
                                            fontWeight = FontWeight.Bold,
                                            color = accent
                                        )
                                        Spacer(Modifier.width(2.dp))
                                        Icon(
                                            Icons.AutoMirrored.Rounded.ArrowForward,
                                            contentDescription = "Soal berikutnya",
                                            tint = accent,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }

                                if (!isCorrect) {
                                    Text(
                                        text = "Jawaban benar: ${activeQuestion.correctAnswer}",
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                Text(
                                    text = activeQuestion.grammarNote,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                LinearProgressIndicator(
                                    progress = { autoAdvanceProgress.value },
                                    color = accent,
                                    trackColor = accent.copy(alpha = 0.16f),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(5.dp)
                                        .clip(CircleShape)
                                )
                            }
                        }
                    }
                }

                // Helpful hint footer when not answered yet
                if (!state.isAnswered) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Jawaban salah tidak mengurangi hati • Jawab cepat untuk membangun combo!",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))
            }

            // Bottom subtle session stats bar
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    MiniRecoveryStat(
                        label = "Benar",
                        value = "${state.totalCorrectInSession}",
                        color = SuccessGreen
                    )
                    MiniRecoveryStat(
                        label = "Combo Terbaik",
                        value = "${state.bestCombo}x",
                        color = GamificationFlame
                    )
                    MiniRecoveryStat(
                        label = "Hati Pulih",
                        value = "+${state.heartsRecoveredInSession}",
                        color = GamificationHeart
                    )
                }
            }
        }
    }

    if (state.showHeartAwardOverlay) {
        HeartRecoveredDialog(
            currentHearts = currentHearts,
            isFullHearts = isFullHearts,
            heartsRecoveredInSession = state.heartsRecoveredInSession,
            bestCombo = state.bestCombo,
            totalCorrect = state.totalCorrectInSession,
            hasPausedUnitQuiz = state.hasPausedUnitQuiz,
            onContinueMoreHearts = onContinueAfterAward,
            onResumeUnitQuiz = onResumeUnitQuiz,
            onFinish = onExit
        )
    }
}

@Composable
private fun RecoveryPromptCard(
    question: HeartRecoveryQuestion,
    feedbackStatus: RecoveryFeedbackStatus,
    currentCombo: Int
) {
    val feedback = LocalFeedbackController.current
    val cardScale = remember { Animatable(1f) }
    LaunchedEffect(feedbackStatus, currentCombo, feedback.animationsEnabled) {
        if (feedbackStatus == RecoveryFeedbackStatus.CORRECT && feedback.animationsEnabled) {
            cardScale.snapTo(1.035f)
            cardScale.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy))
        } else {
            cardScale.snapTo(1f)
        }
    }

    val borderCol = when (feedbackStatus) {
        RecoveryFeedbackStatus.CORRECT -> SuccessGreen
        RecoveryFeedbackStatus.WRONG -> ErrorRed
        RecoveryFeedbackStatus.NONE -> MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
    }

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.97f)
        ),
        border = BorderStroke(
            width = if (feedbackStatus != RecoveryFeedbackStatus.NONE) 2.dp else 1.dp,
            color = borderCol
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = Modifier
            .fillMaxWidth()
            .scale(cardScale.value)
            .testTag("recovery_prompt_card")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                            Color.Transparent
                        )
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = if (question.isEnglishToIndonesian) {
                            BrandBlue.copy(alpha = 0.14f)
                        } else {
                            GamificationBooster.copy(alpha = 0.14f)
                        }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                Icons.Rounded.Translate,
                                contentDescription = null,
                                tint = if (question.isEnglishToIndonesian) BrandBlue else GamificationBooster,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = if (question.isEnglishToIndonesian) "EN → ID" else "ID → EN",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = if (question.isEnglishToIndonesian) BrandBlue else GamificationBooster
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(50),
                        color = if (question.fromUserVocabBank) {
                            BrandTeal.copy(alpha = 0.14f)
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant
                        }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                Icons.Rounded.Book,
                                contentDescription = null,
                                tint = if (question.fromUserVocabBank) BrandTeal else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(13.dp)
                            )
                            Text(
                                text = if (question.fromUserVocabBank) "Vocab Bank" else "Kamus Dasar",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                color = if (question.fromUserVocabBank) BrandTeal else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                Text(
                    text = if (question.isEnglishToIndonesian) {
                        "Apa arti kata berikut?"
                    } else {
                        "Apa bahasa Inggris dari arti ini?"
                    },
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = question.promptWord,
                    style = MaterialTheme.typography.displayMedium.copy(
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = if (question.promptWord.length > 20) 22.sp else 28.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(vertical = 4.dp)
                )

                if (question.partOfSpeech.isNotBlank()) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.85f)
                    ) {
                        Text(
                            text = question.partOfSpeech,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }

                if (question.contextHint.isNotBlank() && question.isEnglishToIndonesian) {
                    Text(
                        text = "\"${question.contextHint}\"",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun QuizizzOptionTile(
    index: Int,
    text: String,
    isSelected: Boolean,
    isCorrectOption: Boolean,
    feedbackStatus: RecoveryFeedbackStatus,
    enabled: Boolean,
    minHeight: androidx.compose.ui.unit.Dp,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Playful Quizizz-style tile palette reusing existing theme color tokens
    val baseColor = when (index % 4) {
        0 -> BrandBlue
        1 -> BrandTeal
        2 -> BrandAmber
        else -> GamificationBooster
    }
    val shapeSymbol = when (index % 4) {
        0 -> "◆"
        1 -> "●"
        2 -> "■"
        else -> "▲"
    }

    val isAnswered = feedbackStatus != RecoveryFeedbackStatus.NONE
    val tileColor = when {
        !isAnswered -> baseColor
        isCorrectOption -> SuccessGreen
        isSelected && !isCorrectOption -> ErrorRed
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    val textColor = when {
        !isAnswered -> Color.White
        isCorrectOption || isSelected -> Color.White
        else -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
    }

    val targetScale = when {
        isAnswered && isCorrectOption -> 1.03f
        isAnswered && isSelected && !isCorrectOption -> 0.96f
        isAnswered -> 0.98f
        else -> 1f
    }
    val feedback = LocalFeedbackController.current
    val animScale by animateFloatAsState(
        targetValue = if (feedback.animationsEnabled) targetScale else 1f,
        animationSpec = if (isAnswered && feedback.animationsEnabled) {
            spring(dampingRatio = Spring.DampingRatioMediumBouncy)
        } else {
            snap()
        },
        label = "option_scale_$index"
    )

    val interactionSource = remember { MutableInteractionSource() }
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = tileColor,
        shadowElevation = if (!isAnswered || isCorrectOption || isSelected) 3.dp else 0.dp,
        border = if (isAnswered && isCorrectOption) {
            BorderStroke(2.5.dp, Color.White.copy(alpha = 0.85f))
        } else {
            null
        },
        modifier = modifier
            .scale(animScale)
            .heightIn(min = minHeight)
            .clip(RoundedCornerShape(18.dp))
            .clickable(
                enabled = enabled,
                interactionSource = interactionSource,
                indication = ripple(color = Color.White.copy(alpha = 0.35f)),
                onClick = {
                    feedback.select()
                    onClick()
                }
            )
            .testTag("recovery_option_$index")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp)
        ) {
            // Subtle top-left Quizizz shape badge
            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .size(22.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(Color.Black.copy(alpha = if (!isAnswered || isCorrectOption || isSelected) 0.16f else 0.06f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = shapeSymbol,
                    fontSize = 11.sp,
                    color = textColor,
                    fontWeight = FontWeight.Bold
                )
            }

            if (isAnswered && isCorrectOption) {
                Icon(
                    Icons.Rounded.CheckCircle,
                    contentDescription = "Jawaban benar",
                    tint = Color.White,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .size(20.dp)
                )
            } else if (isAnswered && isSelected && !isCorrectOption) {
                Icon(
                    Icons.Rounded.Cancel,
                    contentDescription = "Jawaban kurang tepat",
                    tint = Color.White,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .size(20.dp)
                )
            }

            Text(
                text = text,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Bold,
                    lineHeight = 19.sp
                ),
                color = textColor,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(top = 18.dp, bottom = 4.dp, start = 4.dp, end = 4.dp)
            )
        }
    }
}

@Composable
private fun MiniRecoveryStat(label: String, value: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
            color = color
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun HeartRecoveredDialog(
    currentHearts: Int,
    isFullHearts: Boolean,
    heartsRecoveredInSession: Int,
    bestCombo: Int,
    totalCorrect: Int,
    hasPausedUnitQuiz: Boolean,
    onContinueMoreHearts: () -> Unit,
    onResumeUnitQuiz: () -> Unit,
    onFinish: () -> Unit
) {
    val feedback = LocalFeedbackController.current
    val infinite = rememberInfiniteTransition(label = "award_heart_pulse")
    val animatedPulse by infinite.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.12f,
        animationSpec = infiniteRepeatable(
            animation = tween(600),
            repeatMode = RepeatMode.Reverse
        ),
        label = "heart_scale"
    )
    val pulse = if (feedback.animationsEnabled) animatedPulse else 1f
    val entryScale = remember { Animatable(if (feedback.animationsEnabled) 0.75f else 1f) }
    LaunchedEffect(feedback.animationsEnabled) {
        if (feedback.animationsEnabled) {
            entryScale.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy))
        } else {
            entryScale.snapTo(1f)
        }
    }

    Dialog(
        onDismissRequest = { /* Require explicit action */ },
        properties = DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false)
    ) {
        Card(
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
            modifier = Modifier
                .fillMaxWidth()
                .scale(entryScale.value)
                .testTag("heart_award_dialog")
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(92.dp)
                        .scale(pulse)
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                listOf(
                                    GamificationHeart.copy(alpha = 0.32f),
                                    GamificationFlame.copy(alpha = 0.08f)
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Favorite,
                        contentDescription = null,
                        tint = GamificationHeart,
                        modifier = Modifier.size(56.dp)
                    )
                }

                Surface(
                    shape = RoundedCornerShape(50),
                    color = GamificationHeart.copy(alpha = 0.14f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = GamificationHeart,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = if (isFullHearts) "Hati Penuh 5/5!" else "+1 Hati Gratis Diperoleh!",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                            color = GamificationHeart
                        )
                    }
                }

                Text(
                    text = if (isFullHearts) {
                        "Yeay! Hati Kamu Kembali Penuh!"
                    } else {
                        "Kerja Bagus! +1 Hati Pulih"
                    },
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    textAlign = TextAlign.Center
                )

                // Visual row of 5 hearts showing updated total
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    repeat(GamificationConstants.MAX_HEARTS) { idx ->
                        val filled = idx < currentHearts
                        Icon(
                            imageVector = if (filled) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                            contentDescription = null,
                            tint = if (filled) GamificationHeart else MaterialTheme.colorScheme.outline,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }

                Text(
                    text = if (isFullHearts) {
                        "Total $totalCorrect jawaban benar & combo terbaik ${bestCombo}x. Kamu siap menaklukkan kuis Unit!"
                    } else {
                        "Hati kamu sekarang $currentHearts/${GamificationConstants.MAX_HEARTS}. Lanjutkan 4 jawaban benar lagi untuk menambah +1 hati secara gratis!"
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(4.dp))

                if (!isFullHearts) {
                    Button(
                        onClick = {
                            feedback.click()
                            onContinueMoreHearts()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = GamificationHeart),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("award_continue_button")
                    ) {
                        Icon(Icons.Rounded.Favorite, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Lanjut (+1 Hati Lagi)", fontWeight = FontWeight.Bold)
                    }

                    if (hasPausedUnitQuiz) {
                        OutlinedButton(
                            onClick = {
                                feedback.click()
                                onResumeUnitQuiz()
                            },
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("award_resume_unit_button")
                        ) {
                            Icon(Icons.Rounded.PlayArrow, null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Kembali ke Kuis Unit", fontWeight = FontWeight.SemiBold)
                        }
                    }

                    TextButton(
                        onClick = {
                            feedback.click()
                            onFinish()
                        },
                        modifier = Modifier.testTag("award_finish_button")
                    ) {
                        Text("Selesai")
                    }
                } else {
                    Button(
                        onClick = {
                            feedback.click()
                            if (hasPausedUnitQuiz) onResumeUnitQuiz() else onFinish()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("award_full_done_button")
                    ) {
                        Icon(
                            if (hasPausedUnitQuiz) Icons.Rounded.PlayArrow else Icons.Rounded.CheckCircle,
                            null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            if (hasPausedUnitQuiz) "Kembali ke Kuis Unit" else "Selesai & Lanjut Belajar",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}
