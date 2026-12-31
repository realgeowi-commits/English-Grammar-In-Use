package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.seed.LessonDataProvider
import com.example.data.seed.SampleDataProvider
import com.example.domain.model.BookInfo
import com.example.domain.model.UnitProgress
import com.example.domain.model.UserProfileData
import com.example.ui.audio.LocalFeedbackController
import com.example.ui.components.HeroStatIcons
import com.example.ui.components.HeroStatItem
import com.example.ui.components.HomeHeroDashboardCard
import com.example.ui.components.UserAvatar
import com.example.ui.state.BookSectionMode
import com.example.ui.theme.BrandBlue
import com.example.ui.theme.BrandTeal

@Composable
fun BooksHomeScreen(
    mode: BookSectionMode,
    profile: UserProfileData,
    isUnlimitedHearts: Boolean,
    isDarkTheme: Boolean,
    unitProgress: List<UnitProgress>,
    readLessonKeys: Set<String>,
    vocabCount: Int,
    onToggleTheme: () -> Unit,
    onOpenBackgroundSheet: () -> Unit,
    onOpenSoundSettings: () -> Unit,
    onSelectBook: (String) -> Unit,
    onStartVocabQuiz: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenProgress: () -> Unit,
    onOpenShop: () -> Unit,
    onOpenHeartDialog: () -> Unit,
    onContinueLearning: (bookId: String, unitNumber: Int) -> Unit = { bookId, _ -> onSelectBook(bookId) }
) {
    val feedback = LocalFeedbackController.current

    val masteredCount = unitProgress.count { it.mastered }
    val totalReadLessons = readLessonKeys.size
    val totalAvailableLessons = SampleDataProvider.books.sumOf { LessonDataProvider.getAvailableLessonCount(it.id) }
    val totalAvailableQuizUnits = SampleDataProvider.books.sumOf { it.sampleUnitsAvailable }
    val isMateriMode = mode == BookSectionMode.MATERI

    // Determine active book & last studied unit without altering any underlying stats
    val latestProgress = remember(unitProgress) {
        unitProgress.maxByOrNull { it.lastAttemptMillis }
    }
    val latestReadLesson = remember(readLessonKeys) {
        readLessonKeys.mapNotNull { key ->
            val idx = key.lastIndexOf("_u")
            if (idx > 0) {
                val bId = key.substring(0, idx)
                val uNum = key.substring(idx + 2).toIntOrNull()
                if (uNum != null) bId to uNum else null
            } else {
                null
            }
        }.maxByOrNull { it.second }
    }
    val activeBookId = latestProgress?.bookId
        ?: latestReadLesson?.first
        ?: SampleDataProvider.BOOK_EGI5
    val activeBook = remember(activeBookId) {
        SampleDataProvider.getBookById(activeBookId)
    }
    val activeBookShortTitle = remember(activeBook) {
        activeBook.title.substringBefore(" – ").substringBefore(" - ")
    }
    val targetUnitNumber = remember(latestProgress, latestReadLesson, activeBookId) {
        when {
            isMateriMode && latestReadLesson?.first == activeBookId -> latestReadLesson.second
            !isMateriMode && latestProgress?.bookId == activeBookId -> latestProgress.unitNumber
            latestProgress != null -> latestProgress.unitNumber
            latestReadLesson != null -> latestReadLesson.second
            else -> 1
        }
    }
    val activeBookReadLessons = readLessonKeys.count { it.startsWith("${activeBook.id}_u") }
    val activeBookAvailableLessons = LessonDataProvider.getAvailableLessonCount(activeBook.id)
    val activeBookMastered = unitProgress.count { it.bookId == activeBook.id && it.mastered }
    val activeBookProgressFraction = if (isMateriMode) {
        if (activeBookAvailableLessons > 0) {
            (activeBookReadLessons.toFloat() / activeBookAvailableLessons).coerceIn(0f, 1f)
        } else 0f
    } else {
        (activeBookMastered.toFloat() / activeBook.sampleUnitsAvailable.coerceAtLeast(1)).coerceIn(0f, 1f)
    }
    val hasAnyProgress = if (isMateriMode) totalReadLessons > 0 else masteredCount > 0 || unitProgress.isNotEmpty()
    val heroHeadline = if (hasAnyProgress) "Lanjutkan Belajarmu" else "Target Belajar Hari Ini"
    val heroProgressSummary = if (isMateriMode) {
        "$activeBookReadLessons/$activeBookAvailableLessons unit dibaca • Unit $targetUnitNumber"
    } else {
        "$activeBookMastered/${activeBook.sampleUnitsAvailable} unit dikuasai • Unit $targetUnitNumber"
    }
    val heroTargetLabel = if (hasAnyProgress) "Progres buku aktif" else "Mulai dari Unit $targetUnitNumber"
    val heroStats = if (isMateriMode) {
        listOf(
            HeroStatItem(
                label = "Sudah Dibaca",
                numberText = "$totalReadLessons",
                unitSuffix = "unit",
                icon = HeroStatIcons.readLessons,
                accent = HeroStatIcons.tealAccent
            ),
            HeroStatItem(
                label = "Materi Siap",
                numberText = "$totalAvailableLessons",
                unitSuffix = "unit",
                icon = HeroStatIcons.readyLessons,
                accent = HeroStatIcons.skyAccent
            ),
            HeroStatItem(
                label = "Vocab Bank",
                numberText = "$vocabCount",
                unitSuffix = "kata",
                icon = HeroStatIcons.vocabBank,
                accent = HeroStatIcons.amberAccent
            )
        )
    } else {
        listOf(
            HeroStatItem(
                label = "Unit Dikuasai",
                numberText = "$masteredCount",
                unitSuffix = "unit",
                icon = HeroStatIcons.masteredUnits,
                accent = HeroStatIcons.skyAccent
            ),
            HeroStatItem(
                label = "Vocab Bank",
                numberText = "$vocabCount",
                unitSuffix = "kata",
                icon = HeroStatIcons.vocabBank,
                accent = HeroStatIcons.tealAccent
            ),
            HeroStatItem(
                label = "Siap Latihan",
                numberText = "$totalAvailableQuizUnits",
                unitSuffix = "unit",
                icon = HeroStatIcons.readyQuiz,
                accent = HeroStatIcons.amberAccent
            )
        )
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Greeting & Quick Theme Controls Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(14.dp))
                            .clickable {
                                feedback.click()
                                onOpenProfile()
                            }
                            .padding(vertical = 4.dp)
                    ) {
                        UserAvatar(
                            photoUriOrUrl = profile.photoUriOrUrl,
                            avatarPresetId = profile.avatarPresetId,
                            size = 44.dp
                        )
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Halo, ${profile.displayName.substringBefore(" ")} 👋",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = if (profile.isGuest) "Mode Tamu • Lokal" else "Tersinkronisasi Cloud",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        val anySoundOn = feedback.uiClickEnabled || feedback.quizSoundEnabled
                        IconButton(
                            onClick = {
                                feedback.click()
                                onOpenSoundSettings()
                            },
                            modifier = Modifier.testTag("open_sound_settings_button")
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
                        IconButton(
                            onClick = {
                                feedback.click()
                                onToggleTheme()
                            },
                            modifier = Modifier.testTag("quick_theme_toggle_button")
                        ) {
                            Icon(
                                imageVector = if (isDarkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                                contentDescription = "Ganti mode terang/gelap",
                                tint = MaterialTheme.colorScheme.onBackground
                            )
                        }
                        IconButton(
                            onClick = {
                                feedback.click()
                                onOpenBackgroundSheet()
                            },
                            modifier = Modifier.testTag("open_background_picker_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Palette,
                                contentDescription = "Ganti background belajar",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            // Gamification Status Bar (Streak, Gems, Coins, Hearts)
            item {
                com.example.ui.components.GamificationStatsBar(
                    profile = profile,
                    isUnlimitedHearts = isUnlimitedHearts,
                    onStreakClick = onOpenProgress,
                    onShopClick = onOpenShop,
                    onHeartClick = onOpenHeartDialog
                )
            }

            // Hero Streak & Stats Dashboard Banner Card
            item {
                HomeHeroDashboardCard(
                    headline = heroHeadline,
                    bookTitle = activeBookShortTitle,
                    progressSummary = heroProgressSummary,
                    progressFraction = activeBookProgressFraction,
                    targetUnitLabel = heroTargetLabel,
                    streakDays = profile.streakDays,
                    isDarkTheme = isDarkTheme,
                    stats = heroStats,
                    onStreakClick = {
                        feedback.click()
                        onOpenProgress()
                    },
                    onContinueClick = {
                        feedback.click()
                        onContinueLearning(activeBook.id, targetUnitNumber)
                    }
                )
            }

            // Section Header: Books
            item {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isMateriMode) "Materi Pelajaran" else "Kuis & Latihan",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = if (isMateriMode) {
                                "Pilih buku lalu baca penjelasan grammar per unit"
                            } else {
                                "Pilih buku lalu tentukan jumlah soal sebelum mulai"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = (if (isMateriMode) BrandTeal else BrandBlue).copy(alpha = 0.14f)
                    ) {
                        Text(
                            text = if (isMateriMode) "Baca" else "Latihan",
                            style = MaterialTheme.typography.labelMedium,
                            color = if (isMateriMode) BrandTeal else BrandBlue,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            // Book Selection Cards
            items(SampleDataProvider.books, key = { "${mode.name}_${it.id}" }) { book ->
                val bookMastered = unitProgress.count { it.bookId == book.id && it.mastered }
                val bookLessonsAvailable = LessonDataProvider.getAvailableLessonCount(book.id)
                val bookLessonsRead = readLessonKeys.count { it.startsWith("${book.id}_u") }
                BookSelectionCard(
                    book = book,
                    mode = mode,
                    masteredUnits = bookMastered,
                    readLessons = bookLessonsRead,
                    availableLessons = bookLessonsAvailable,
                    onClick = {
                        feedback.click()
                        onSelectBook(book.id)
                    }
                )
            }

            // Quick Vocabulary Quiz shortcut card
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .clickable {
                            feedback.click()
                            onStartVocabQuiz()
                        }
                        .testTag("home_vocab_quiz_card"),
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.25f))
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    Brush.linearGradient(listOf(BrandTeal, BrandBlue))
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Rounded.Quiz, null, tint = Color.White, modifier = Modifier.size(24.dp))
                        }
                        Spacer(Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Kuis Vocabulary Bank",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (vocabCount >= 2) {
                                    "Latih $vocabCount kata sulit yang sudah kamu simpan!"
                                } else {
                                    "Ketuk kata saat kuis untuk menyimpan & membuka mode ini."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = "Mulai kuis vocabulary",
                            tint = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }

            item { Spacer(Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun BookSelectionCard(
    book: BookInfo,
    mode: BookSectionMode,
    masteredUnits: Int,
    readLessons: Int,
    availableLessons: Int,
    onClick: () -> Unit
) {
    val accent = Color(book.accentColorHex)
    val isMateriMode = mode == BookSectionMode.MATERI
    val progressFraction = if (isMateriMode) {
        if (availableLessons > 0) (readLessons.toFloat() / availableLessons).coerceIn(0f, 1f) else 0f
    } else {
        (masteredUnits.toFloat() / book.sampleUnitsAvailable.coerceAtLeast(1)).coerceIn(0f, 1f)
    }

    val badgeLabel = if (isMateriMode) {
        if (availableLessons > 0) "Materi Unit 1–$availableLessons" else "Struktur Siap"
    } else {
        book.badgeText
    }

    val progressLabel = if (isMateriMode) {
        if (availableLessons > 0) "$readLessons/$availableLessons materi dibaca" else "Materi segera ditambahkan"
    } else {
        "$masteredUnits/${book.sampleUnitsAvailable} unit dikuasai"
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("book_card_${mode.name.lowercase()}_${book.id}")
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f)),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(verticalAlignment = Alignment.Top) {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(accent.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (book.id == SampleDataProvider.BOOK_VOCAB) Icons.Rounded.School else Icons.Rounded.AutoStories,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(28.dp)
                    )
                }
                Spacer(Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = accent.copy(alpha = 0.12f)
                        ) {
                            Text(
                                text = badgeLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = accent,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        Text(
                            text = "${book.totalUnits} Unit",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = book.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = book.author,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Text(
                text = book.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                LinearProgressIndicator(
                    progress = { progressFraction },
                    modifier = Modifier
                        .weight(1f)
                        .height(7.dp)
                        .clip(CircleShape),
                    color = accent,
                    trackColor = accent.copy(alpha = 0.15f)
                )
                Text(
                    text = progressLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
