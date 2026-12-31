package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.BrandAmberLight
import com.example.ui.theme.BrandBlueLight
import com.example.ui.theme.GamificationFlame
import com.example.ui.theme.HeroAccentAmber
import com.example.ui.theme.HeroAccentSky
import com.example.ui.theme.HeroAccentTeal
import com.example.ui.theme.HeroGlowCyan
import com.example.ui.theme.HeroGradientDarkEnd
import com.example.ui.theme.HeroGradientDarkMid
import com.example.ui.theme.HeroGradientDarkStart
import com.example.ui.theme.HeroGradientLightEnd
import com.example.ui.theme.HeroGradientLightMid
import com.example.ui.theme.HeroGradientLightStart
import com.example.ui.theme.PlusJakartaSans

data class HeroStatItem(
    val label: String,
    val numberText: String,
    val unitSuffix: String,
    val icon: ImageVector,
    val accent: Color
)

@Composable
fun HomeHeroDashboardCard(
    headline: String,
    bookTitle: String,
    progressSummary: String,
    progressFraction: Float,
    targetUnitLabel: String,
    streakDays: Int,
    isDarkTheme: Boolean,
    stats: List<HeroStatItem>,
    onStreakClick: () -> Unit,
    onContinueClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val cardShape = RoundedCornerShape(24.dp)
    val gradientColors = if (isDarkTheme) {
        listOf(HeroGradientDarkStart, HeroGradientDarkMid, HeroGradientDarkEnd)
    } else {
        listOf(HeroGradientLightStart, HeroGradientLightMid, HeroGradientLightEnd)
    }
    val outerBorderColor = if (isDarkTheme) {
        BrandBlueLight.copy(alpha = 0.24f)
    } else {
        Color.White.copy(alpha = 0.26f)
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("home_hero_dashboard_card"),
        shape = cardShape,
        color = Color.Transparent,
        shadowElevation = if (isDarkTheme) 6.dp else 8.dp,
        border = BorderStroke(1.dp, outerBorderColor)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = gradientColors,
                        start = Offset.Zero,
                        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                    )
                )
        ) {
            // Subtle layered glass/geometric light accents
            HeroBackgroundAccents(
                isDarkTheme = isDarkTheme,
                modifier = Modifier.matchParentSize()
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Header Row: Dynamic Call-to-Action & Glowing Streak Pill
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(HeroAccentTeal)
                            )
                            Text(
                                text = bookTitle,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontFamily = PlusJakartaSans,
                                    fontWeight = FontWeight.SemiBold,
                                    letterSpacing = 0.2.sp
                                ),
                                color = Color.White.copy(alpha = 0.84f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Text(
                            text = headline,
                            style = MaterialTheme.typography.headlineSmall.copy(
                                fontFamily = PlusJakartaSans,
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                                lineHeight = 25.sp,
                                letterSpacing = (-0.25).sp
                            ),
                            color = Color.White,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = progressSummary,
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontSize = 12.sp,
                                lineHeight = 16.sp
                            ),
                            color = Color.White.copy(alpha = 0.78f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    StreakGlowPill(
                        streakDays = streakDays,
                        isDarkTheme = isDarkTheme,
                        onClick = onStreakClick
                    )
                }

                // Active Book Progress Strip + Quick "Lanjut Belajar →" Shortcut
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = targetUnitLabel,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = PlusJakartaSans,
                                    fontWeight = FontWeight.Medium,
                                    fontSize = 11.sp
                                ),
                                color = Color.White.copy(alpha = 0.82f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${(progressFraction * 100).toInt()}%",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = PlusJakartaSans,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp
                                ),
                                color = Color.White
                            )
                        }
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = if (isDarkTheme) 0.12f else 0.22f))
                        ) {
                            if (progressFraction > 0f) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(progressFraction.coerceIn(0.04f, 1f))
                                        .fillMaxHeight()
                                        .clip(CircleShape)
                                        .background(
                                            Brush.horizontalGradient(
                                                listOf(HeroAccentTeal, HeroAccentSky)
                                            )
                                        )
                                )
                            }
                        }
                    }

                    ContinueShortcutPill(
                        isDarkTheme = isDarkTheme,
                        onClick = onContinueClick
                    )
                }

                // 3-Column Symmetric Glass Stats Panel
                HeroStatsPanel(
                    stats = stats,
                    isDarkTheme = isDarkTheme
                )
            }
        }
    }
}

@Composable
private fun HeroBackgroundAccents(
    isDarkTheme: Boolean,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Top-right soft luminous orb
        drawCircle(
            brush = Brush.radialGradient(
                colors = if (isDarkTheme) {
                    listOf(
                        BrandBlueLight.copy(alpha = 0.24f),
                        BrandBlueLight.copy(alpha = 0.06f),
                        Color.Transparent
                    )
                } else {
                    listOf(
                        Color.White.copy(alpha = 0.22f),
                        HeroAccentSky.copy(alpha = 0.09f),
                        Color.Transparent
                    )
                },
                center = Offset(w * 0.90f, h * 0.08f),
                radius = w * 0.56f
            ),
            radius = w * 0.56f,
            center = Offset(w * 0.90f, h * 0.08f)
        )

        // Bottom-left cool cyan/teal ambient mist
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    HeroGlowCyan.copy(alpha = if (isDarkTheme) 0.12f else 0.16f),
                    Color.Transparent
                ),
                center = Offset(w * 0.08f, h * 0.96f),
                radius = w * 0.48f
            ),
            radius = w * 0.48f,
            center = Offset(w * 0.08f, h * 0.96f)
        )

        // Concentric geometric rings anchored near top-right corner
        val ringAlpha = if (isDarkTheme) 0.09f else 0.11f
        val ringCenter = Offset(w * 0.96f, h * 0.04f)
        val strokeWidth = 1.dp.toPx()
        drawCircle(
            color = Color.White.copy(alpha = ringAlpha),
            radius = w * 0.24f,
            center = ringCenter,
            style = Stroke(width = strokeWidth)
        )
        drawCircle(
            color = Color.White.copy(alpha = ringAlpha * 0.72f),
            radius = w * 0.37f,
            center = ringCenter,
            style = Stroke(width = strokeWidth)
        )
        drawCircle(
            color = Color.White.copy(alpha = ringAlpha * 0.45f),
            radius = w * 0.50f,
            center = ringCenter,
            style = Stroke(width = strokeWidth)
        )

        // Subtle diagonal light sheen band
        val sheenPath = Path().apply {
            moveTo(w * 0.28f, 0f)
            lineTo(w * 0.54f, 0f)
            lineTo(w * 0.20f, h)
            lineTo(-w * 0.04f, h)
            close()
        }
        drawPath(
            path = sheenPath,
            brush = Brush.linearGradient(
                colors = listOf(
                    Color.White.copy(alpha = if (isDarkTheme) 0.045f else 0.075f),
                    Color.Transparent
                ),
                start = Offset(w * 0.35f, 0f),
                end = Offset(w * 0.2f, h)
            )
        )

        // Minimal editorial dot-grid accent on mid-right edge
        val dotColor = Color.White.copy(alpha = if (isDarkTheme) 0.10f else 0.13f)
        val dotRadius = 1.3.dp.toPx()
        val spacing = 11.dp.toPx()
        val startX = w * 0.76f
        val startY = h * 0.34f
        for (row in 0..3) {
            for (col in 0..4) {
                val x = startX + col * spacing
                val y = startY + row * spacing
                if (x < w - 8.dp.toPx() && y < h * 0.68f) {
                    drawCircle(
                        color = dotColor,
                        radius = dotRadius,
                        center = Offset(x, y)
                    )
                }
            }
        }
    }
}

@Composable
private fun StreakGlowPill(
    streakDays: Int,
    isDarkTheme: Boolean,
    onClick: () -> Unit
) {
    val pillShape = RoundedCornerShape(50)
    val glowBrush = Brush.horizontalGradient(
        colors = listOf(
            GamificationFlame.copy(alpha = if (isDarkTheme) 0.30f else 0.24f),
            BrandAmberLight.copy(alpha = if (isDarkTheme) 0.20f else 0.18f)
        )
    )
    val pillBg = if (isDarkTheme) {
        Color(0xFF1A2948).copy(alpha = 0.88f)
    } else {
        Color(0xFF0E3A8A).copy(alpha = 0.38f)
    }

    // Reserve >=48dp touch target without distorting the compact pill appearance
    Box(
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .clip(pillShape)
            .clickable(role = Role.Button, onClick = onClick)
            .testTag("hero_streak_pill"),
        contentAlignment = Alignment.CenterEnd
    ) {
        Box(
            modifier = Modifier
                .clip(pillShape)
                .background(glowBrush)
                .padding(1.5.dp)
        ) {
            Row(
                modifier = Modifier
                    .clip(pillShape)
                    .background(pillBg)
                    .border(
                        width = 0.8.dp,
                        color = BrandAmberLight.copy(alpha = if (isDarkTheme) 0.55f else 0.68f),
                        shape = pillShape
                    )
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(GamificationFlame.copy(alpha = 0.24f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.LocalFireDepartment,
                        contentDescription = null,
                        tint = BrandAmberLight,
                        modifier = Modifier.size(14.dp)
                    )
                }
                Text(
                    text = "$streakDays Hari Streak",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = PlusJakartaSans,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp
                    ),
                    color = Color.White,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
private fun ContinueShortcutPill(
    isDarkTheme: Boolean,
    onClick: () -> Unit
) {
    val pillShape = RoundedCornerShape(50)
    val bgColor = if (isDarkTheme) {
        Color.White.copy(alpha = 0.14f)
    } else {
        Color.White.copy(alpha = 0.22f)
    }
    val borderColor = Color.White.copy(alpha = if (isDarkTheme) 0.26f else 0.36f)

    Box(
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .clip(pillShape)
            .clickable(role = Role.Button, onClick = onClick)
            .testTag("hero_continue_learning_button"),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .clip(pillShape)
                .background(bgColor)
                .border(BorderStroke(1.dp, borderColor), pillShape)
                .padding(horizontal = 12.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "Lanjut Belajar",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = PlusJakartaSans,
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.5.sp
                ),
                color = Color.White,
                maxLines = 1
            )
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = "Lanjut belajar unit terakhir",
                tint = Color.White,
                modifier = Modifier.size(14.dp)
            )
        }
    }
}

@Composable
private fun HeroStatsPanel(
    stats: List<HeroStatItem>,
    isDarkTheme: Boolean
) {
    val panelShape = RoundedCornerShape(16.dp)
    val panelBg = if (isDarkTheme) {
        Color.White.copy(alpha = 0.06f)
    } else {
        Color.White.copy(alpha = 0.13f)
    }
    val panelBorder = if (isDarkTheme) {
        Color.White.copy(alpha = 0.11f)
    } else {
        Color.White.copy(alpha = 0.20f)
    }
    val dividerColor = Color.White.copy(alpha = if (isDarkTheme) 0.12f else 0.18f)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(panelShape)
            .background(panelBg)
            .border(BorderStroke(1.dp, panelBorder), panelShape)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min)
                .padding(horizontal = 6.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            stats.forEachIndexed { index, stat ->
                if (index > 0) {
                    Box(
                        modifier = Modifier
                            .width(1.dp)
                            .fillMaxHeight()
                            .padding(vertical = 8.dp)
                            .background(dividerColor)
                    )
                }
                HeroStatMiniCell(
                    stat = stat,
                    isDarkTheme = isDarkTheme,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun HeroStatMiniCell(
    stat: HeroStatItem,
    isDarkTheme: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White.copy(alpha = if (isDarkTheme) 0.04f else 0.07f))
            .padding(horizontal = 6.dp, vertical = 9.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(26.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(stat.accent.copy(alpha = 0.18f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = stat.icon,
                contentDescription = null,
                tint = stat.accent,
                modifier = Modifier.size(15.dp)
            )
        }
        Row(
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Text(
                text = stat.numberText,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontFamily = PlusJakartaSans,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    lineHeight = 20.sp
                ),
                color = Color.White,
                maxLines = 1
            )
            if (stat.unitSuffix.isNotBlank()) {
                Text(
                    text = stat.unitSuffix,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = PlusJakartaSans,
                        fontWeight = FontWeight.Medium,
                        fontSize = 10.5.sp,
                        lineHeight = 14.sp
                    ),
                    color = Color.White.copy(alpha = 0.78f),
                    maxLines = 1,
                    modifier = Modifier.padding(bottom = 1.dp)
                )
            }
        }
        Text(
            text = stat.label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontFamily = PlusJakartaSans,
                fontWeight = FontWeight.Medium,
                fontSize = 10.5.sp,
                lineHeight = 13.sp
            ),
            color = Color.White.copy(alpha = 0.76f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

object HeroStatIcons {
    val readLessons: ImageVector = Icons.AutoMirrored.Rounded.MenuBook
    val readyLessons: ImageVector = Icons.Rounded.AutoStories
    val vocabBank: ImageVector = Icons.Rounded.Translate
    val masteredUnits: ImageVector = Icons.Rounded.EmojiEvents
    val readyQuiz: ImageVector = Icons.Rounded.Quiz

    val tealAccent: Color = HeroAccentTeal
    val skyAccent: Color = HeroAccentSky
    val amberAccent: Color = HeroAccentAmber
}
