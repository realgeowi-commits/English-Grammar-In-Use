package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AcUnit
import androidx.compose.material.icons.rounded.AllInclusive
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Diamond
import androidx.compose.material.icons.rounded.ElectricBolt
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Filter2
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.MonetizationOn
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.domain.model.CurrencyType
import com.example.domain.model.GamificationConstants
import com.example.domain.model.GamificationEngine
import com.example.domain.model.ShopItemId
import com.example.domain.model.UserProfileData
import com.example.ui.audio.LocalFeedbackController
import com.example.ui.state.ShopClaimBanner
import com.example.ui.theme.BrandBlue
import com.example.ui.theme.BrandTeal
import com.example.ui.theme.GamificationBooster
import com.example.ui.theme.GamificationCoin
import com.example.ui.theme.GamificationFreeze
import com.example.ui.theme.GamificationGem
import com.example.ui.theme.GamificationHeart
import com.example.ui.theme.SuccessGreen

@Composable
fun ShopScreen(
    profile: UserProfileData,
    isUnlimitedHearts: Boolean,
    unlimitedRemainingMillis: Long,
    nextRegenInMillis: Long,
    dailyBonusClaimed: Boolean,
    freeTopUpClaimed: Boolean,
    nextDailyResetInMillis: Long,
    claimBanner: ShopClaimBanner?,
    onOpenSoundSettings: () -> Unit,
    onClaimDailyBonus: () -> Unit,
    onFreeTopUpCoins: () -> Unit,
    onExchangeCoinsToGems: () -> Unit,
    onBuyItem: (ShopItemId) -> Unit
) {
    val feedback = LocalFeedbackController.current
    val coinPulseScale = remember { Animatable(1f) }
    LaunchedEffect(claimBanner?.triggerId, feedback.animationsEnabled) {
        if (claimBanner != null && feedback.animationsEnabled) {
            coinPulseScale.snapTo(1.22f)
            coinPulseScale.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessMedium
                )
            )
        } else {
            coinPulseScale.snapTo(1f)
        }
    }
    val heartItems = listOf(ShopItemId.REFILL_HEARTS, ShopItemId.UNLIMITED_HEARTS)
    val streakItems = listOf(ShopItemId.STREAK_FREEZE)
    val boosterItems = listOf(
        ShopItemId.DOUBLE_COINS,
        ShopItemId.FIFTY_FIFTY,
        ShopItemId.SECOND_CHANCE,
        ShopItemId.GRAMMAR_HINT
    )

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header + Wallet Summary Card
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Toko & Booster",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.weight(1f)
                        )
                        val anySoundOn = feedback.uiClickEnabled || feedback.quizSoundEnabled
                        IconButton(
                            onClick = {
                                feedback.click()
                                onOpenSoundSettings()
                            },
                            modifier = Modifier.testTag("shop_sound_settings_button")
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
                    }
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f)),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.linearGradient(
                                        listOf(
                                            BrandBlue.copy(alpha = 0.12f),
                                            GamificationGem.copy(alpha = 0.10f)
                                        )
                                    )
                                )
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                WalletMetric(
                                    label = "Koin",
                                    value = "${profile.coins}",
                                    icon = Icons.Rounded.MonetizationOn,
                                    color = GamificationCoin,
                                    scale = coinPulseScale.value
                                )
                                WalletMetric(
                                    label = "Gems",
                                    value = "${profile.gems}",
                                    icon = Icons.Rounded.Diamond,
                                    color = GamificationGem,
                                    scale = if ((claimBanner?.gemsAdded ?: 0) > 0) coinPulseScale.value else 1f
                                )
                                WalletMetric(
                                    label = if (isUnlimitedHearts) "Unlimited" else "Hati",
                                    value = if (isUnlimitedHearts) "∞" else "${profile.hearts}/${GamificationConstants.MAX_HEARTS}",
                                    icon = if (isUnlimitedHearts) Icons.Rounded.AllInclusive else Icons.Rounded.Favorite,
                                    color = if (isUnlimitedHearts) GamificationGem else GamificationHeart
                                )
                            }
                            if (isUnlimitedHearts) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = GamificationGem.copy(alpha = 0.14f),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.Center
                                    ) {
                                        Icon(Icons.Rounded.Timer, null, tint = GamificationGem, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text(
                                            text = "Unlimited Hearts aktif: ${GamificationEngine.formatCountdown(unlimitedRemainingMillis)}",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = GamificationGem
                                        )
                                    }
                                }
                            } else if (profile.hearts < GamificationConstants.MAX_HEARTS) {
                                Text(
                                    text = "Regenerasi +1 hati berikutnya dalam ${GamificationEngine.formatCountdown(nextRegenInMillis)}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // Daily Bonus, Free Top-Up & Exchange Section
            item {
                Text(
                    text = "Bonus & Top-Up Koin",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            item {
                val resetCountdownText = GamificationEngine.formatDailyResetCountdown(nextDailyResetInMillis)
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    AnimatedVisibility(
                        visible = claimBanner != null,
                        enter = fadeIn() + expandVertically(),
                        exit = fadeOut() + shrinkVertically()
                    ) {
                        claimBanner?.let { banner ->
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = SuccessGreen.copy(alpha = 0.14f),
                                border = BorderStroke(1.dp, SuccessGreen.copy(alpha = 0.4f)),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("shop_claim_success_banner")
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = "Klaim berhasil",
                                        tint = SuccessGreen,
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Text(
                                        text = banner.message,
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                        color = SuccessGreen
                                    )
                                }
                            }
                        }
                    }

                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f)),
                        border = BorderStroke(1.dp, GamificationCoin.copy(alpha = 0.4f))
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            DailyRewardPackageRow(
                                icon = Icons.Rounded.CardGiftcard,
                                title = "Bonus Harian Gratis",
                                subtitle = "+${GamificationConstants.DAILY_BONUS_COINS} Koin & +${GamificationConstants.DAILY_BONUS_GEMS} Gems setiap hari",
                                claimButtonText = "Klaim",
                                claimed = dailyBonusClaimed,
                                resetCountdownText = resetCountdownText,
                                buttonTestTag = "shop_daily_bonus_button",
                                timerTestTag = "shop_daily_bonus_reset_timer",
                                onClaim = {
                                    feedback.click()
                                    onClaimDailyBonus()
                                }
                            )

                            HorizontalDivider(
                                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)
                            )

                            DailyRewardPackageRow(
                                icon = Icons.Rounded.MonetizationOn,
                                title = "Top-Up Koin Gratis",
                                subtitle = "+${GamificationConstants.FREE_TOPUP_COINS} Koin reward harian (1x per hari)",
                                claimButtonText = "Klaim +${GamificationConstants.FREE_TOPUP_COINS}",
                                claimed = freeTopUpClaimed,
                                resetCountdownText = resetCountdownText,
                                buttonTestTag = "shop_free_topup_button",
                                timerTestTag = "shop_free_topup_reset_timer",
                                onClaim = {
                                    feedback.click()
                                    onFreeTopUpCoins()
                                }
                            )

                            HorizontalDivider(
                                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)
                            )

                            OutlinedButton(
                                onClick = {
                                    feedback.click()
                                    onExchangeCoinsToGems()
                                },
                                enabled = profile.coins >= GamificationConstants.EXCHANGE_COINS_COST,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("shop_exchange_gems_button")
                            ) {
                                Icon(Icons.Rounded.SwapHoriz, null, tint = GamificationGem, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Tukar ${GamificationConstants.EXCHANGE_COINS_COST} Koin → ${GamificationConstants.EXCHANGE_GEMS_REWARD} Gems")
                            }
                        }
                    }
                }
            }

            // Hearts Section
            item {
                Text(
                    text = "Pemulihan Nyawa (Hearts)",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            items(heartItems, key = { it.name }) { item ->
                val isRefillDisabled = item == ShopItemId.REFILL_HEARTS && profile.hearts >= GamificationConstants.MAX_HEARTS
                val balance = if (item.currency == CurrencyType.COINS) profile.coins else profile.gems
                ShopItemCard(
                    item = item,
                    icon = if (item == ShopItemId.REFILL_HEARTS) Icons.Rounded.Favorite else Icons.Rounded.AllInclusive,
                    accent = if (item == ShopItemId.REFILL_HEARTS) GamificationHeart else GamificationGem,
                    stockLabel = if (item == ShopItemId.REFILL_HEARTS) "${profile.hearts}/5" else if (isUnlimitedHearts) "Aktif" else null,
                    enabled = balance >= item.price && !isRefillDisabled,
                    buttonLabel = if (isRefillDisabled) "Penuh" else null,
                    onBuy = { onBuyItem(item) }
                )
            }

            // Streak Protection Section
            item {
                Text(
                    text = "Pelindung Runtutan (Streak)",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            items(streakItems, key = { it.name }) { item ->
                val full = profile.streakFreezeCount >= GamificationConstants.MAX_STREAK_FREEZE
                ShopItemCard(
                    item = item,
                    icon = Icons.Rounded.AcUnit,
                    accent = GamificationFreeze,
                    stockLabel = "${profile.streakFreezeCount}/${GamificationConstants.MAX_STREAK_FREEZE}",
                    enabled = profile.gems >= item.price && !full,
                    buttonLabel = if (full) "Maks" else null,
                    onBuy = { onBuyItem(item) }
                )
            }

            // Quiz Boosters Section
            item {
                Text(
                    text = "Item Booster Kuis",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            items(boosterItems, key = { it.name }) { item ->
                val (icon, accent, stock) = when (item) {
                    ShopItemId.DOUBLE_COINS -> Triple(Icons.Rounded.ElectricBolt, GamificationCoin, profile.doubleCoinsCount)
                    ShopItemId.FIFTY_FIFTY -> Triple(Icons.Rounded.Filter2, BrandBlue, profile.fiftyFiftyCount)
                    ShopItemId.SECOND_CHANCE -> Triple(Icons.Rounded.Replay, SuccessGreen, profile.secondChanceCount)
                    ShopItemId.GRAMMAR_HINT -> Triple(Icons.Rounded.MenuBook, GamificationBooster, profile.grammarHintCount)
                    else -> Triple(Icons.Rounded.ElectricBolt, BrandTeal, 0)
                }
                val balance = if (item.currency == CurrencyType.COINS) profile.coins else profile.gems
                ShopItemCard(
                    item = item,
                    icon = icon,
                    accent = accent,
                    stockLabel = "Stok: $stock",
                    enabled = balance >= item.price,
                    buttonLabel = null,
                    onBuy = { onBuyItem(item) }
                )
            }

            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun DailyRewardPackageRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    claimButtonText: String,
    claimed: Boolean,
    resetCountdownText: String,
    buttonTestTag: String,
    timerTestTag: String,
    onClaim: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(
                        if (claimed) {
                            MaterialTheme.colorScheme.surfaceVariant
                        } else {
                            GamificationCoin.copy(alpha = 0.16f)
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (claimed) MaterialTheme.colorScheme.onSurfaceVariant else GamificationCoin,
                    modifier = Modifier.size(26.dp)
                )
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Button(
                onClick = onClaim,
                enabled = !claimed,
                colors = ButtonDefaults.buttonColors(
                    containerColor = GamificationCoin,
                    contentColor = Color.White,
                    disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                    disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                modifier = Modifier.testTag(buttonTestTag)
            ) {
                Text(
                    text = if (claimed) "Sudah Diklaim ✓" else claimButtonText,
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    maxLines = 1,
                    softWrap = false
                )
            }
        }

        if (claimed) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag(timerTestTag)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Schedule,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(15.dp)
                    )
                    Text(
                        text = "Reset besok pukul 00:00 • Sisa $resetCountdownText",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun WalletMetric(
    label: String,
    value: String,
    icon: ImageVector,
    color: Color,
    scale: Float = 1f
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier.scale(scale)
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(color.copy(alpha = 0.14f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(22.dp))
        }
        Text(value, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = color)
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun ShopItemCard(
    item: ShopItemId,
    icon: ImageVector,
    accent: Color,
    stockLabel: String?,
    enabled: Boolean,
    buttonLabel: String?,
    onBuy: () -> Unit
) {
    val currencyColor = if (item.currency == CurrencyType.COINS) GamificationCoin else GamificationGem
    val currencyIcon = if (item.currency == CurrencyType.COINS) Icons.Rounded.MonetizationOn else Icons.Rounded.Diamond

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f)),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(28.dp))
            }

            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (stockLabel != null) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = accent.copy(alpha = 0.12f)
                        ) {
                            Text(
                                text = stockLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = accent,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
                Text(
                    text = item.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

    val feedback = LocalFeedbackController.current
    Button(
                onClick = {
                    feedback.click()
                    onBuy()
                },
                enabled = enabled,
                colors = ButtonDefaults.buttonColors(containerColor = currencyColor),
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                modifier = Modifier.testTag("shop_buy_${item.name.lowercase()}")
            ) {
                if (buttonLabel != null) {
                    Text(buttonLabel, style = MaterialTheme.typography.labelLarge)
                } else {
                    Icon(currencyIcon, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("${item.price}", style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold))
                }
            }
        }
    }
}
