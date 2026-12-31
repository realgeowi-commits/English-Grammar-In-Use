package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.LockClock
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.repository.UnitPrefetchInfo
import com.example.data.seed.SampleDataProvider
import com.example.domain.model.GrammarUnit
import com.example.domain.model.QuizQuestion
import com.example.domain.model.QuizQuestionMode
import com.example.domain.model.UnitProgress
import com.example.ui.audio.LocalFeedbackController
import com.example.ui.state.BookSectionMode
import com.example.ui.theme.BrandAmber
import com.example.ui.theme.SuccessGreen

private enum class UnitRangeFilter(val label: String) {
    ALL("Semua"),
    AVAILABLE("Siap"),
    READ("Sudah Dibaca"),
    RANGE_1_50("Unit 1–50"),
    RANGE_51_100("Unit 51–100"),
    RANGE_101_145("Unit 101–145+")
}

@Composable
fun UnitListScreen(
    bookId: String,
    mode: BookSectionMode,
    preselectQuizUnit: Int? = null,
    unitProgress: List<UnitProgress>,
    readLessonKeys: Set<String>,
    currentHearts: Int,
    isUnlimitedHearts: Boolean,
    isOnline: Boolean = false,
    prefetchInfo: UnitPrefetchInfo = UnitPrefetchInfo(),
    aiCountsByUnit: Map<String, Int> = emptyMap(),
    onPrefetchUnit: (unitNumber: Int, mode: QuizQuestionMode, count: Int?) -> Unit = { _, _, _ -> },
    loadCombinedQuestions: suspend (unitNumber: Int) -> List<QuizQuestion> = { SampleDataProvider.getQuestionsForUnit(bookId, it) },
    onBack: () -> Unit,
    onOpenSoundSettings: () -> Unit,
    onOpenLesson: (Int) -> Unit,
    onStartQuizWithCount: (unitNumber: Int, selectedCount: Int?, selectedMode: QuizQuestionMode) -> Unit,
    onClearPreselectQuizUnit: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler(onBack = onBack)

    val feedback = LocalFeedbackController.current
    val book = remember(bookId) { SampleDataProvider.getBookById(bookId) }
    val allUnits = remember(bookId) { SampleDataProvider.getUnitsForBook(bookId) }
    val progressMap = remember(unitProgress, bookId) {
        unitProgress.filter { it.bookId == bookId }.associateBy { it.unitNumber }
    }
    val accentColor = Color(book.accentColorHex)
    val isMateriMode = mode == BookSectionMode.MATERI

    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember(mode) { mutableStateOf(UnitRangeFilter.ALL) }
    var quizPickerUnit by remember { mutableStateOf<GrammarUnit?>(null) }

    LaunchedEffect(preselectQuizUnit, mode, allUnits, aiCountsByUnit, isOnline) {
        if (!isMateriMode && preselectQuizUnit != null) {
            val target = allUnits.firstOrNull { it.unitNumber == preselectQuizUnit }
            val extraCount = aiCountsByUnit["${bookId}_u$preselectQuizUnit"] ?: 0
            if (target != null && (target.availableQuestions + extraCount > 0 || isOnline)) {
                quizPickerUnit = target
                onPrefetchUnit(target.unitNumber, QuizQuestionMode.ALL, 10)
            }
            onClearPreselectQuizUnit()
        }
    }

    val filteredUnits = remember(allUnits, searchQuery, selectedFilter, isMateriMode, readLessonKeys) {
        allUnits.filter { unit ->
            val key = "${unit.bookId}_u${unit.unitNumber}"
            val isRead = key in readLessonKeys
            val isAvailable = if (isMateriMode) unit.lessonContent != null else unit.availableQuestions > 0
            val matchesFilter = when (selectedFilter) {
                UnitRangeFilter.ALL -> true
                UnitRangeFilter.AVAILABLE -> isAvailable
                UnitRangeFilter.READ -> isRead
                UnitRangeFilter.RANGE_1_50 -> unit.unitNumber in 1..50
                UnitRangeFilter.RANGE_51_100 -> unit.unitNumber in 51..100
                UnitRangeFilter.RANGE_101_145 -> unit.unitNumber >= 101
            }
            val q = searchQuery.trim().lowercase()
            val matchesSearch = q.isBlank() ||
                unit.unitNumber.toString() == q ||
                "unit ${unit.unitNumber}".contains(q) ||
                unit.title.lowercase().contains(q) ||
                unit.sectionName.lowercase().contains(q)
            matchesFilter && matchesSearch
        }
    }

    val showRanges = book.totalUnits > 20

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
        ) {
            // Top bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = {
                        feedback.click()
                        onBack()
                    },
                    modifier = Modifier.testTag("unit_list_back_button")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Kembali")
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${if (isMateriMode) "Materi" else "Kuis"} • ${book.shortTitle}",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = if (isMateriMode) {
                            "${book.totalUnits} Unit • Ketuk unit untuk membaca pelajaran"
                        } else {
                            "${book.totalUnits} Unit • Pilih jumlah soal sebelum kuis dimulai"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                val anySoundOn = feedback.uiClickEnabled || feedback.quizSoundEnabled
                IconButton(
                    onClick = {
                        feedback.click()
                        onOpenSoundSettings()
                    },
                    modifier = Modifier.testTag("unit_list_sound_settings_button")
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

            // Search box
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Cari nomor unit atau topik grammar...") },
                leadingIcon = { Icon(Icons.Rounded.Search, null) },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .testTag("unit_search_input")
            )

            // Filter chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val options = buildList {
                    add(UnitRangeFilter.ALL)
                    add(UnitRangeFilter.AVAILABLE)
                    if (isMateriMode) add(UnitRangeFilter.READ)
                    if (showRanges) {
                        add(UnitRangeFilter.RANGE_1_50)
                        add(UnitRangeFilter.RANGE_51_100)
                        add(UnitRangeFilter.RANGE_101_145)
                    }
                }
                options.forEach { filter ->
                    val labelText = when (filter) {
                        UnitRangeFilter.AVAILABLE -> if (isMateriMode) "Materi Siap" else "Siap Dimainkan"
                        else -> filter.label
                    }
                    FilterChip(
                        selected = selectedFilter == filter,
                        onClick = {
                            feedback.select()
                            selectedFilter = filter
                        },
                        label = { Text(labelText) },
                        modifier = Modifier.testTag("unit_filter_${filter.name.lowercase()}")
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filteredUnits, key = { "${mode.name}_${it.bookId}_${it.unitNumber}" }) { unit ->
                    val key = "${unit.bookId}_u${unit.unitNumber}"
                    val isRead = key in readLessonKeys
                    val extraAiCount = aiCountsByUnit[key] ?: 0
                    val playableNow = unit.availableQuestions > 0 || extraAiCount > 0
                    UnitRowCard(
                        unit = unit,
                        mode = mode,
                        isRead = isRead,
                        extraAiCount = extraAiCount,
                        progress = progressMap[unit.unitNumber],
                        accentColor = accentColor,
                        onClick = {
                            feedback.click()
                            if (isMateriMode) {
                                onOpenLesson(unit.unitNumber)
                            } else {
                                if (playableNow || isOnline) {
                                    quizPickerUnit = unit
                                    onPrefetchUnit(unit.unitNumber, QuizQuestionMode.ALL, 10)
                                } else {
                                    onShowMessage("Bank soal Unit ${unit.unitNumber} belum tersedia offline. Hubungkan ke internet untuk membuat soal baru.")
                                }
                            }
                        }
                    )
                }
                item { Spacer(Modifier.height(16.dp)) }
            }
        }
    }

    // Question Count Selector Bottom Sheet (Tab Kuis)
    quizPickerUnit?.let { selectedUnit ->
        val unitKey = "${selectedUnit.bookId}_u${selectedUnit.unitNumber}"
        val activePrefetch = if (prefetchInfo.unitKey == unitKey) prefetchInfo else null
        QuizQuestionCountSheet(
            unit = selectedUnit,
            accentColor = accentColor,
            currentHearts = currentHearts,
            isUnlimitedHearts = isUnlimitedHearts,
            isOnline = isOnline,
            prefetchInfo = activePrefetch,
            extraRoomAiCount = aiCountsByUnit[unitKey] ?: 0,
            loadCombinedQuestions = { loadCombinedQuestions(selectedUnit.unitNumber) },
            onPrefetchSettingsChanged = { qMode, count ->
                onPrefetchUnit(selectedUnit.unitNumber, qMode, count)
            },
            onDismiss = { quizPickerUnit = null },
            onOpenLesson = if (selectedUnit.lessonContent != null) {
                { onOpenLesson(selectedUnit.unitNumber) }
            } else null,
            onStartQuiz = { count, qMode ->
                onStartQuizWithCount(selectedUnit.unitNumber, count, qMode)
            }
        )
    }
}

@Composable
private fun UnitRowCard(
    unit: GrammarUnit,
    mode: BookSectionMode,
    isRead: Boolean,
    extraAiCount: Int = 0,
    progress: UnitProgress?,
    accentColor: Color,
    onClick: () -> Unit
) {
    val isMateriMode = mode == BookSectionMode.MATERI
    val isAvailable = if (isMateriMode) unit.lessonContent != null else (unit.availableQuestions + extraAiCount) > 0
    val isMastered = progress?.mastered == true

    val highlightGreen = if (isMateriMode) isRead else isMastered

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("unit_card_${mode.name.lowercase()}_${unit.unitNumber}")
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = if (isAvailable) 0.96f else 0.72f),
        border = BorderStroke(
            width = if (highlightGreen) 1.5.dp else 1.dp,
            color = if (highlightGreen) SuccessGreen.copy(alpha = 0.6f) else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(
                        when {
                            highlightGreen -> SuccessGreen.copy(alpha = 0.14f)
                            isAvailable -> accentColor.copy(alpha = 0.14f)
                            else -> MaterialTheme.colorScheme.surfaceVariant
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${unit.unitNumber}",
                    style = MaterialTheme.typography.titleMedium,
                    color = when {
                        highlightGreen -> SuccessGreen
                        isAvailable -> accentColor
                        else -> MaterialTheme.colorScheme.onSurfaceVariant
                    }
                )
            }

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = unit.sectionName,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isAvailable) accentColor else MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false)
                    )
                    if (isMateriMode && isRead) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = SuccessGreen.copy(alpha = 0.14f)
                        ) {
                            Text(
                                text = "Sudah Dibaca ✓",
                                style = MaterialTheme.typography.labelSmall,
                                color = SuccessGreen,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp)
                            )
                        }
                    }
                }
                Text(
                    text = unit.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = unit.pageRange,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    val metaText = if (isMateriMode) {
                        if (unit.lessonContent != null) {
                            "${unit.lessonContent.sections.size} poin materi"
                        } else {
                            "Materi segera hadir"
                        }
                    } else {
                        val totalBank = unit.availableQuestions + extraAiCount
                        if (totalBank > 0) {
                            if (extraAiCount > 0) "$totalBank soal (+$extraAiCount AI)" else "$totalBank soal tersedia"
                        } else {
                            "Siap online • AI"
                        }
                    }
                    Text(
                        text = "• $metaText",
                        style = MaterialTheme.typography.bodySmall,
                        color = if (isAvailable) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(Modifier.width(8.dp))

            if (isMateriMode) {
                when {
                    isRead -> {
                        Icon(
                            Icons.Rounded.CheckCircle,
                            contentDescription = "Sudah dibaca",
                            tint = SuccessGreen,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    isAvailable -> {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(accentColor),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Rounded.MenuBook,
                                contentDescription = "Baca materi",
                                tint = Color.White,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                    else -> {
                        Icon(
                            Icons.Rounded.LockClock,
                            contentDescription = "Segera hadir",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            } else {
                when {
                    isMastered -> {
                        Column(horizontalAlignment = Alignment.End) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = "Dikuasai", tint = SuccessGreen, modifier = Modifier.size(22.dp))
                            Text("${progress!!.bestScore}%", style = MaterialTheme.typography.labelSmall, color = SuccessGreen)
                        }
                    }
                    progress != null -> {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = BrandAmber.copy(alpha = 0.16f)
                        ) {
                            Text(
                                text = "${progress.bestScore}%",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFB45309),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                    isAvailable -> {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(accentColor),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = "Pilih jumlah soal & mulai kuis", tint = Color.White, modifier = Modifier.size(20.dp))
                        }
                    }
                    else -> {
                        Icon(
                            Icons.Rounded.LockClock,
                            contentDescription = "Segera hadir",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}
