package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AcUnit
import androidx.compose.material.icons.rounded.AllInclusive
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Diamond
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.MonetizationOn
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.domain.model.GamificationConstants
import com.example.domain.model.GamificationEngine
import com.example.domain.model.ShopItemId
import com.example.domain.model.UserProfileData
import com.example.domain.model.WeeklyDayStatus
import com.example.ui.audio.LocalFeedbackController
import com.example.ui.state.StreakCelebrationData
import com.example.ui.theme.BrandTeal
import com.example.ui.theme.GamificationCoin
import com.example.ui.theme.GamificationFlame
import com.example.ui.theme.GamificationFreeze
import com.example.ui.theme.GamificationGem
import com.example.ui.theme.GamificationHeart
import com.example.ui.theme.SuccessGreen

@Composable
fun GamificationStatsBar(
    profile: UserProfileData,
    isUnlimitedHearts: Boolean,
    onStreakClick: () -> Unit,
    onShopClick: () -> Unit,
    onHeartClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shadowElevation = 1.dp,
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            StatPill(
                icon = Icons.Rounded.LocalFireDepartment,
                text = "${profile.streakDays}",
                tint = if (profile.streakDays > 0) GamificationFlame else MaterialTheme.colorScheme.onSurfaceVariant,
                contentDesc = "Runtutan harian ${profile.streakDays} hari",
                testTag = "top_bar_streak_pill",
                onClick = onStreakClick
            )
            StatPill(
                icon = Icons.Rounded.Diamond,
                text = "${profile.gems}",
                tint = GamificationGem,
                contentDesc = "Saldo ${profile.gems} Gems",
                testTag = "top_bar_gems_pill",
                onClick = onShopClick
            )
            StatPill(
                icon = Icons.Rounded.MonetizationOn,
                text = "${profile.coins}",
                tint = GamificationCoin,
                contentDesc = "Saldo ${profile.coins} Koin",
                testTag = "top_bar_coins_pill",
                onClick = onShopClick
            )
            HeartPillBadge(
                hearts = profile.hearts,
                isUnlimited = isUnlimitedHearts,
                pulseTrigger = 0,
                onClick = onHeartClick,
                testTag = "top_bar_hearts_pill"
            )
        }
    }
}

@Composable
private fun StatPill(
    icon: ImageVector,
    text: String,
    tint: Color,
    contentDesc: String,
    testTag: String,
    onClick: () -> Unit
) {
    val feedback = LocalFeedbackController.current
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable {
                feedback.click()
                onClick()
            }
            .padding(horizontal = 10.dp, vertical = 10.dp)
            .testTag(testTag),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDesc,
            tint = tint,
            modifier = Modifier.size(20.dp)
        )
        Text(
            text = text,
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
            color = tint
        )
    }
}

@Composable
fun HeartPillBadge(
    hearts: Int,
    isUnlimited: Boolean,
    pulseTrigger: Int,
    onClick: () -> Unit,
    testTag: String = "quiz_hearts_badge",
    modifier: Modifier = Modifier
) {
    val feedback = LocalFeedbackController.current
    val shakeX = remember { Animatable(0f) }
    val scaleAnim = remember { Animatable(1f) }

    LaunchedEffect(pulseTrigger, feedback.animationsEnabled) {
        if (pulseTrigger > 0 && feedback.animationsEnabled) {
            scaleAnim.snapTo(1.28f)
            scaleAnim.animateTo(1f, spring(stiffness = Spring.StiffnessMediumLow))
        } else {
            scaleAnim.snapTo(1f)
        }
    }
    LaunchedEffect(pulseTrigger, feedback.animationsEnabled) {
        if (pulseTrigger > 0 && feedback.animationsEnabled) {
            listOf(-10f, 10f, -7f, 7f, -4f, 0f).forEach { target ->
                shakeX.animateTo(target, tween(45))
            }
        } else {
            shakeX.snapTo(0f)
        }
    }

    val tint = when {
        isUnlimited -> GamificationGem
        hearts > 0 -> GamificationHeart
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }

    Row(
        modifier = modifier
            .graphicsLayer {
                translationX = shakeX.value
                scaleX = scaleAnim.value
                scaleY = scaleAnim.value
            }
            .clip(RoundedCornerShape(14.dp))
            .background(tint.copy(alpha = 0.12f))
            .clickable {
                feedback.click()
                onClick()
            }
            .padding(horizontal = 10.dp, vertical = 8.dp)
            .testTag(testTag),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(
            imageVector = if (hearts > 0 || isUnlimited) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
            contentDescription = if (isUnlimited) "Unlimited Hearts aktif" else "Sisa $hearts hati",
            tint = tint,
            modifier = Modifier.size(19.dp)
        )
        if (isUnlimited) {
            Icon(
                imageVector = Icons.Rounded.AllInclusive,
                contentDescription = "Tak terbatas",
                tint = tint,
                modifier = Modifier.size(18.dp)
            )
        } else {
            Text(
                text = "$hearts",
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = tint
            )
        }
    }
}

@Composable
fun WeeklyStreakCalendarCard(
    streakDays: Int,
    freezeCount: Int,
    days: List<WeeklyDayStatus>,
    studiedToday: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f)),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(GamificationFlame.copy(alpha = 0.14f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Rounded.LocalFireDepartment,
                            contentDescription = null,
                            tint = if (streakDays > 0) GamificationFlame else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Column {
                        Text(
                            text = "$streakDays Hari Runtutan",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                        )
                        Text(
                            text = if (studiedToday) "Hebat! Target hari ini tercapai." else "Selesaikan 1 kuis hari ini untuk menyalakan api!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                if (freezeCount > 0) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = GamificationFreeze.copy(alpha = 0.14f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Icon(Icons.Rounded.AcUnit, null, tint = GamificationFreeze, modifier = Modifier.size(14.dp))
                            Text(
                                text = "$freezeCount",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = GamificationFreeze
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                days.forEach { day ->
                    val circleBg = when {
                        day.isCompleted -> GamificationFlame
                        day.isFrozen -> GamificationFreeze
                        day.isToday -> GamificationFlame.copy(alpha = 0.12f)
                        else -> MaterialTheme.colorScheme.surfaceVariant
                    }
                    val borderCol = when {
                        day.isToday && !day.isCompleted -> GamificationFlame
                        else -> Color.Transparent
                    }
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(circleBg)
                                .border(
                                    width = if (borderCol != Color.Transparent) 2.dp else 0.dp,
                                    color = borderCol,
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            when {
                                day.isCompleted -> Icon(
                                    Icons.Rounded.Check,
                                    contentDescription = "${day.shortLabel} selesai",
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                                day.isFrozen -> Icon(
                                    Icons.Rounded.AcUnit,
                                    contentDescription = "${day.shortLabel} dilindungi Streak Freeze",
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                                day.isToday -> Icon(
                                    Icons.Rounded.LocalFireDepartment,
                                    contentDescription = "Hari ini",
                                    tint = GamificationFlame,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                        Text(
                            text = day.shortLabel,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = if (day.isToday) FontWeight.Bold else FontWeight.Medium
                            ),
                            color = when {
                                day.isCompleted -> GamificationFlame
                                day.isFrozen -> GamificationFreeze
                                day.isToday -> MaterialTheme.colorScheme.onSurface
                                else -> MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun HeartDetailDialog(
    profile: UserProfileData,
    isUnlimited: Boolean,
    unlimitedRemainingMillis: Long,
    nextRegenInMillis: Long,
    onDismiss: () -> Unit,
    onStartVocabPractice: () -> Unit,
    onRefillWithCoins: () -> Unit,
    onOpenShop: () -> Unit
) {
    val feedback = LocalFeedbackController.current
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Favorite,
                    contentDescription = null,
                    tint = if (isUnlimited) GamificationGem else GamificationHeart
                )
                Text(
                    if (isUnlimited) "Unlimited Hearts Aktif!" else "Nyawa Belajar (${profile.hearts}/${GamificationConstants.MAX_HEARTS})"
                )
            }
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    repeat(GamificationConstants.MAX_HEARTS) { idx ->
                        val filled = isUnlimited || idx < profile.hearts
                        Icon(
                            imageVector = if (filled) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                            contentDescription = null,
                            tint = when {
                                isUnlimited -> GamificationGem
                                filled -> GamificationHeart
                                else -> MaterialTheme.colorScheme.outline
                            },
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }

                when {
                    isUnlimited -> {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = GamificationGem.copy(alpha = 0.14f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(Icons.Rounded.Timer, null, tint = GamificationGem, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = "Kebal habis hati selama ${GamificationEngine.formatCountdown(unlimitedRemainingMillis)}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = GamificationGem
                                )
                            }
                        }
                    }
                    profile.hearts < GamificationConstants.MAX_HEARTS -> {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = GamificationHeart.copy(alpha = 0.1f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(Icons.Rounded.Timer, null, tint = GamificationHeart, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = "Hati berikutnya terisi dalam ${GamificationEngine.formatCountdown(nextRegenInMillis)}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = GamificationHeart
                                )
                            }
                        }
                    }
                    else -> {
                        Text(
                            text = "Hati kamu penuh! Jawab kuis Unit dengan tenang.",
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center,
                            color = SuccessGreen
                        )
                    }
                }

                Text(
                    text = "Tiap jawaban salah pada kuis Unit mengurangi 1 Hati. Hati terisi otomatis +1 setiap 30 menit, atau jawab benar ${GamificationConstants.HEART_RECOVERY_TARGET_CORRECT} soal di Latihan Kosakata untuk dapat +1 Hati gratis.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                if (!isUnlimited && profile.hearts < GamificationConstants.MAX_HEARTS) {
                    Button(
                        onClick = {
                            feedback.click()
                            onDismiss()
                            onStartVocabPractice()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BrandTeal),
                        modifier = Modifier.fillMaxWidth().testTag("heart_dialog_vocab_button")
                    ) {
                        Icon(Icons.Rounded.Quiz, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = "Latihan Kosakata untuk Tambah Hati",
                            textAlign = TextAlign.Center
                        )
                    }
                } else {
                    Button(
                        onClick = {
                            feedback.click()
                            onDismiss()
                            onStartVocabPractice()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BrandTeal),
                        modifier = Modifier.fillMaxWidth().testTag("heart_dialog_vocab_button")
                    ) {
                        Icon(Icons.Rounded.Quiz, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Latihan Vocab (+1 Hati Gratis)")
                    }
                }

                if (!isUnlimited && profile.hearts < GamificationConstants.MAX_HEARTS) {
                    OutlinedButton(
                        onClick = {
                            feedback.click()
                            onRefillWithCoins()
                        },
                        enabled = profile.coins >= ShopItemId.REFILL_HEARTS.price,
                        modifier = Modifier.fillMaxWidth().testTag("heart_dialog_refill_button")
                    ) {
                        Icon(Icons.Rounded.MonetizationOn, null, tint = GamificationCoin, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Isi Penuh 5 Hati (${ShopItemId.REFILL_HEARTS.price} Koin)")
                    }
                }

                TextButton(
                    onClick = {
                        feedback.click()
                        onDismiss()
                        onOpenShop()
                    },
                    modifier = Modifier.testTag("heart_dialog_open_shop_button")
                ) {
                    Icon(Icons.Rounded.Storefront, null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Buka Toko & Unlimited Hearts")
                }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                feedback.click()
                onDismiss()
            }) {
                Text("Tutup")
            }
        }
    )
}

@Composable
fun OutOfHeartsDialog(
    coins: Int,
    gems: Int,
    nextRegenInMillis: Long,
    onRefillWithCoins: () -> Unit,
    onBuyUnlimitedWithGems: () -> Unit,
    onPracticeVocab: () -> Unit,
    onExitQuiz: () -> Unit
) {
    val feedback = LocalFeedbackController.current
    AlertDialog(
        onDismissRequest = { /* Keep modal choice clear */ },
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Rounded.FavoriteBorder, null, tint = GamificationHeart)
                Text("Hati Kamu Habis!")
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Kuis Unit dijeda sementara. Pulihkan hati untuk langsung melanjutkan nomor ini, atau jawab benar ${GamificationConstants.HEART_RECOVERY_TARGET_CORRECT} soal kosakata untuk +1 Hati gratis!",
                    style = MaterialTheme.typography.bodyMedium
                )
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Regenerasi +1 hati berikutnya: ${GamificationEngine.formatCountdown(nextRegenInMillis)}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(10.dp),
                        textAlign = TextAlign.Center
                    )
                }

                Button(
                    onClick = {
                        feedback.click()
                        onPracticeVocab()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BrandTeal),
                    modifier = Modifier.fillMaxWidth().testTag("out_of_hearts_vocab_button")
                ) {
                    Icon(Icons.Rounded.Quiz, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "Latihan Kosakata untuk Tambah Hati",
                        textAlign = TextAlign.Center
                    )
                }

                OutlinedButton(
                    onClick = {
                        feedback.click()
                        onRefillWithCoins()
                    },
                    enabled = coins >= ShopItemId.REFILL_HEARTS.price,
                    modifier = Modifier.fillMaxWidth().testTag("out_of_hearts_refill_button")
                ) {
                    Icon(Icons.Rounded.MonetizationOn, null, tint = GamificationCoin, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Isi Penuh 5 Hati (${ShopItemId.REFILL_HEARTS.price} Koin)")
                }

                Button(
                    onClick = {
                        feedback.click()
                        onBuyUnlimitedWithGems()
                    },
                    enabled = gems >= ShopItemId.UNLIMITED_HEARTS.price,
                    colors = ButtonDefaults.buttonColors(containerColor = GamificationGem),
                    modifier = Modifier.fillMaxWidth().testTag("out_of_hearts_unlimited_button")
                ) {
                    Icon(Icons.Rounded.Diamond, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Unlimited 30 Mnt (${ShopItemId.UNLIMITED_HEARTS.price} Gems)")
                }
            }
        },
        confirmButton = {},
        dismissButton = {
            TextButton(
                onClick = {
                    feedback.click()
                    onExitQuiz()
                },
                modifier = Modifier.testTag("out_of_hearts_exit_button")
            ) {
                Text("Keluar Kuis")
            }
        }
    )
}

@Composable
fun StreakCelebrationDialog(
    data: StreakCelebrationData,
    onDismiss: () -> Unit
) {
    val feedback = LocalFeedbackController.current
    val infinite = rememberInfiniteTransition(label = "streak_flame")
    val animatedPulse by infinite.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.12f,
        animationSpec = infiniteRepeatable(
            animation = tween(650),
            repeatMode = RepeatMode.Reverse
        ),
        label = "flame_scale"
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

    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .scale(entryScale.value)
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
                        .size(96.dp)
                        .scale(pulse)
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                listOf(
                                    GamificationFlame.copy(alpha = 0.35f),
                                    GamificationCoin.copy(alpha = 0.08f)
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.LocalFireDepartment,
                        contentDescription = null,
                        tint = GamificationFlame,
                        modifier = Modifier.size(62.dp)
                    )
                }

                Text(
                    text = "${data.streakDays}",
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 48.sp
                    ),
                    color = GamificationFlame
                )
                Text(
                    text = "Hari Runtutan Menyala! 🔥",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    textAlign = TextAlign.Center
                )

                Text(
                    text = if (data.usedFreeze) {
                        "Streak Freeze telah menyelamatkan runtutan belajarmu kemarin! Hebat sudah kembali berlatih."
                    } else {
                        "Konsistensi luar biasa! Teruskan belajar setiap hari agar api streak tetap menyala."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                if (data.milestoneGems > 0) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = GamificationGem.copy(alpha = 0.14f),
                        border = BorderStroke(1.dp, GamificationGem.copy(alpha = 0.35f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Rounded.Diamond, null, tint = GamificationGem, modifier = Modifier.size(18.dp))
                            Text(
                                text = "Bonus Target Streak: +${data.milestoneGems} Gems!",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = GamificationGem
                            )
                        }
                    }
                }

                Spacer(Modifier.height(4.dp))
                Button(
                    onClick = {
                        feedback.click()
                        onDismiss()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = GamificationFlame),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth().height(50.dp).testTag("streak_celebration_ok_button")
                ) {
                    Text("Lanjutkan Semangat!", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
