package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.repository.PrefetchStatus
import com.example.data.repository.UnitPrefetchInfo
import com.example.data.seed.SampleDataProvider
import com.example.domain.model.GamificationConstants
import com.example.domain.model.GrammarUnit
import com.example.domain.model.QuizQuestion
import com.example.domain.model.QuizQuestionMode
import com.example.ui.audio.LocalFeedbackController
import com.example.ui.theme.GamificationCoin
import com.example.ui.theme.GamificationGem
import com.example.ui.theme.GamificationHeart
import com.example.ui.theme.SuccessGreen

private val PRESET_COUNTS = listOf(1, 5, 10, 15, 20, 25)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun QuizQuestionCountSheet(
    unit: GrammarUnit,
    accentColor: Color,
    currentHearts: Int,
    isUnlimitedHearts: Boolean,
    isOnline: Boolean = false,
    prefetchInfo: UnitPrefetchInfo? = null,
    extraRoomAiCount: Int = 0,
    loadCombinedQuestions: suspend () -> List<QuizQuestion> = {
        SampleDataProvider.getQuestionsForUnit(unit.bookId, unit.unitNumber)
    },
    onPrefetchSettingsChanged: (QuizQuestionMode, Int?) -> Unit = { _, _ -> },
    onDismiss: () -> Unit,
    onOpenLesson: (() -> Unit)?,
    onStartQuiz: (selectedCount: Int?, selectedMode: QuizQuestionMode) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val feedback = LocalFeedbackController.current
    val seedQuestions = remember(unit.bookId, unit.unitNumber) {
        SampleDataProvider.getQuestionsForUnit(unit.bookId, unit.unitNumber)
    }
    val allUnitQuestions by produceState(
        initialValue = seedQuestions,
        key1 = unit.bookId,
        key2 = unit.unitNumber,
        key3 = extraRoomAiCount
    ) {
        value = loadCombinedQuestions()
    }

    var selectedMode by remember(unit.bookId, unit.unitNumber) {
        mutableStateOf(QuizQuestionMode.ALL)
    }

    val countsByMode = remember(allUnitQuestions) {
        QuizQuestionMode.entries.associateWith { mode ->
            allUnitQuestions.count { mode.matches(it.type) }
        }
    }

    val maxAvailable = countsByMode[selectedMode] ?: 0
    val isReadyOnlineEmpty = maxAvailable <= 0 && isOnline

    // null means "Semua Soal Tersedia"
    var selectedOption by remember(unit.bookId, unit.unitNumber) {
        mutableStateOf<Int?>(if (seedQuestions.size >= 10 || isOnline) 10 else null)
    }

    LaunchedEffect(unit.bookId, unit.unitNumber, selectedMode, selectedOption) {
        if (isOnline) {
            onPrefetchSettingsChanged(selectedMode, selectedOption)
        }
    }

    val effectiveCount = when {
        isReadyOnlineEmpty -> (selectedOption ?: 10).coerceIn(1, 15)
        maxAvailable <= 0 -> 0
        selectedOption == null -> maxAvailable
        isOnline -> selectedOption!!.coerceAtMost(maxAvailable + 10)
        else -> selectedOption!!.coerceAtMost(maxAvailable)
    }
    val wasCapped = !isOnline && maxAvailable > 0 && selectedOption != null && selectedOption!! > maxAvailable
    val maxCoinsEstimate = effectiveCount * GamificationConstants.COINS_PER_CORRECT

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "UNIT ${unit.unitNumber} • ${unit.sectionName}",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = accentColor
                )
                Text(
                    text = unit.title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        Icons.Rounded.Shuffle,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = if (extraRoomAiCount > 0) {
                            "Total bank soal lokal: ${allUnitQuestions.size} soal (+$extraRoomAiCount AI tersimpan)"
                        } else {
                            "Total bank soal unit: ${allUnitQuestions.size} soal (diacak otomatis)"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Compact live hybrid pre-generation status badge
                val badgeStatus = prefetchInfo?.status
                val isBadgeReady = isOnline && badgeStatus == PrefetchStatus.READY
                val isBadgePreparing = isOnline && badgeStatus == PrefetchStatus.PREPARING
                val badgeColor = when {
                    isBadgeReady -> SuccessGreen
                    isBadgePreparing -> accentColor
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                }
                val badgeBg = when {
                    isBadgeReady -> SuccessGreen.copy(alpha = 0.12f)
                    isBadgePreparing -> accentColor.copy(alpha = 0.12f)
                    else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
                }
                val badgeLabel = when {
                    isBadgeReady -> "Paket soal AI segar siap (${prefetchInfo?.readyAiCount ?: 0} soal • instan 0 dtk)"
                    isBadgePreparing -> "Menyiapkan soal segar AI di latar belakang..."
                    isOnline -> "Online • Soal segar disiapkan otomatis & dicadangkan ke Room"
                    else -> "Mode Offline • Pengacakan segar dari bank soal lokal"
                }
                Spacer(Modifier.height(4.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = badgeBg,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (isBadgePreparing) {
                            CircularProgressIndicator(
                                strokeWidth = 2.dp,
                                color = badgeColor,
                                modifier = Modifier.size(13.dp)
                            )
                        } else {
                            Icon(
                                imageVector = when {
                                    isBadgeReady -> Icons.Rounded.AutoAwesome
                                    !isOnline -> Icons.Rounded.CloudOff
                                    else -> Icons.Rounded.Shuffle
                                },
                                contentDescription = null,
                                tint = badgeColor,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                        Text(
                            text = badgeLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = badgeColor,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            // 1. Mode / Tipe Soal Kuis selector
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "1. Pilih Mode / Tipe Soal",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    QuizQuestionMode.entries.forEach { mode ->
                        val modeCount = countsByMode[mode] ?: 0
                        val isSelected = selectedMode == mode
                        val enabled = modeCount > 0 || isOnline
                        val modeIcon = when (mode) {
                            QuizQuestionMode.ALL -> Icons.Rounded.AutoAwesome
                            QuizQuestionMode.MULTIPLE_CHOICE -> Icons.Rounded.Quiz
                            QuizQuestionMode.FILL_IN_BLANK -> Icons.Rounded.Edit
                            QuizQuestionMode.TRANSLATE_ID_TO_EN,
                            QuizQuestionMode.TRANSLATE_EN_TO_ID -> Icons.Rounded.Translate
                        }

                        Surface(
                            onClick = {
                                if (enabled) {
                                    feedback.select()
                                    selectedMode = mode
                                }
                            },
                            enabled = enabled,
                            shape = RoundedCornerShape(14.dp),
                            color = when {
                                isSelected -> accentColor.copy(alpha = 0.14f)
                                enabled -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                                else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.25f)
                            },
                            border = BorderStroke(
                                width = if (isSelected) 1.5.dp else 1.dp,
                                color = if (isSelected) accentColor else MaterialTheme.colorScheme.outlineVariant
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("quiz_mode_option_${mode.name.lowercase()}")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = modeIcon,
                                    contentDescription = null,
                                    tint = when {
                                        isSelected -> accentColor
                                        enabled -> MaterialTheme.colorScheme.onSurfaceVariant
                                        else -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
                                    },
                                    modifier = Modifier.size(20.dp)
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = mode.label,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        color = if (enabled) {
                                            MaterialTheme.colorScheme.onSurface
                                        } else {
                                            MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                                        }
                                    )
                                    if (mode == QuizQuestionMode.FILL_IN_BLANK ||
                                        mode == QuizQuestionMode.TRANSLATE_ID_TO_EN ||
                                        mode == QuizQuestionMode.TRANSLATE_EN_TO_ID
                                    ) {
                                        Text(
                                            text = "Dilengkapi penilaian cerdas & toleransi typo ringan",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (isSelected) accentColor else MaterialTheme.colorScheme.surface
                                ) {
                                    Text(
                                        text = "$modeCount soal",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                                if (isSelected) {
                                    Icon(
                                        Icons.Rounded.CheckCircle,
                                        contentDescription = null,
                                        tint = accentColor,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            // 2. Question count options
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "2. Pilih Jumlah Soal",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    PRESET_COUNTS.forEach { count ->
                        val isSelected = selectedOption == count
                        val exceedsPool = count > maxAvailable && maxAvailable > 0
                        FilterChip(
                            selected = isSelected,
                            onClick = {
                                feedback.select()
                                selectedOption = count
                            },
                            enabled = maxAvailable > 0,
                            label = {
                                Text(
                                    text = if (exceedsPool) "$count (maks $maxAvailable)" else "$count Soal",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = accentColor.copy(alpha = 0.16f),
                                selectedLabelColor = accentColor
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = maxAvailable > 0,
                                selected = isSelected,
                                selectedBorderColor = accentColor,
                                selectedBorderWidth = 1.5.dp
                            ),
                            modifier = Modifier.testTag("quiz_count_chip_$count")
                        )
                    }

                    val allSelected = selectedOption == null
                    FilterChip(
                        selected = allSelected,
                        onClick = {
                            feedback.select()
                            selectedOption = null
                        },
                        enabled = maxAvailable > 0,
                        label = {
                            Text(
                                text = "Semua ($maxAvailable Soal)",
                                style = MaterialTheme.typography.labelLarge
                            )
                        },
                        leadingIcon = if (allSelected) {
                            {
                                Icon(
                                    Icons.Rounded.AutoAwesome,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        } else null,
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = accentColor.copy(alpha = 0.16f),
                            selectedLabelColor = accentColor,
                            selectedLeadingIconColor = accentColor
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = maxAvailable > 0,
                            selected = allSelected,
                            selectedBorderColor = accentColor,
                            selectedBorderWidth = 1.5.dp
                        ),
                        modifier = Modifier.testTag("quiz_count_chip_all")
                    )
                }

                if (wasCapped) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Mode '${selectedMode.shortLabel}' memiliki $maxAvailable soal. Sesi otomatis disesuaikan menjadi $maxAvailable soal.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            // Reward & Hearts summary strip
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "Potensi Hadiah",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "🪙 +$maxCoinsEstimate",
                                style = MaterialTheme.typography.labelLarge,
                                color = GamificationCoin
                            )
                            Text(
                                text = "💎 +${GamificationConstants.GEMS_UNIT_PASS}",
                                style = MaterialTheme.typography.labelLarge,
                                color = GamificationGem
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            Icons.Rounded.Favorite,
                            contentDescription = "Sisa hati",
                            tint = GamificationHeart,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = if (isUnlimitedHearts) "Unlimited" else "$currentHearts/5",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (!isUnlimitedHearts && currentHearts <= 0) GamificationHeart else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (onOpenLesson != null) {
                    OutlinedButton(
                        onClick = {
                            feedback.click()
                            onDismiss()
                            onOpenLesson()
                        },
                        modifier = Modifier
                            .height(50.dp)
                            .testTag("quiz_sheet_open_lesson_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(Icons.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Materi")
                    }
                }

                Button(
                    onClick = {
                        feedback.click()
                        onDismiss()
                        onStartQuiz(selectedOption, selectedMode)
                    },
                    enabled = effectiveCount > 0,
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .testTag("quiz_sheet_start_button"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = accentColor)
                ) {
                    Icon(Icons.Rounded.PlayArrow, contentDescription = null, tint = Color.White)
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "Mulai ($effectiveCount • ${selectedMode.shortLabel})",
                        style = MaterialTheme.typography.titleSmall,
                        color = Color.White
                    )
                }
            }

            if (!isUnlimitedHearts && currentHearts <= 0) {
                Text(
                    text = "Hati kamu sedang 0/5. Kamu bisa isi ulang di Toko atau latihan Vocab Bank gratis saat menekan Mulai.",
                    style = MaterialTheme.typography.bodySmall,
                    color = GamificationHeart
                )
            }
        }
    }
}
