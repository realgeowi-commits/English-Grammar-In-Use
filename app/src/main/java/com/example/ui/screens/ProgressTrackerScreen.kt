package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Alarm
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.TrendingUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.domain.model.QuizAttempt
import com.example.domain.model.ReminderSettings
import com.example.domain.model.UnitProgress
import com.example.ui.audio.LocalFeedbackController
import com.example.ui.theme.BrandAmber
import com.example.ui.theme.BrandBlue
import com.example.ui.theme.BrandTeal
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.SuccessGreen
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgressTrackerScreen(
    streakDays: Int,
    lastStudyDate: String,
    streakFreezeCount: Int,
    activeStudyDates: List<String>,
    frozenDates: List<String>,
    unitProgress: List<UnitProgress>,
    attempts: List<QuizAttempt>,
    reminder: ReminderSettings,
    onOpenSoundSettings: () -> Unit,
    onUpdateReminder: (enabled: Boolean, hour: Int, minute: Int) -> Unit,
    onUpdateStreakSaver: (enabled: Boolean, hour: Int, minute: Int) -> Unit,
    onOpenAttempt: (QuizAttempt) -> Unit,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val feedback = LocalFeedbackController.current
    var showTimePicker by remember { mutableStateOf(false) }

    val notifPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            onUpdateReminder(true, reminder.hour, reminder.minute)
        } else {
            onShowMessage("Izin notifikasi ditolak. Aktifkan di Pengaturan perangkat untuk menerima pengingat.")
        }
    }

    val weeklyDays = remember(activeStudyDates, frozenDates) {
        com.example.domain.model.GamificationEngine.buildWeeklyCalendar(activeStudyDates, frozenDates)
    }
    val studiedToday = remember(lastStudyDate) {
        lastStudyDate == com.example.domain.model.GamificationEngine.todayKey()
    }

    val masteredUnits = unitProgress.count { it.mastered }
    val avgScore = if (attempts.isEmpty()) 0 else attempts.map { it.scorePercent }.average().toInt()
    val totalQuestionsAnswered = attempts.sumOf { it.totalQuestions }

    val last7Days = remember(attempts) {
        val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val dayLabelFmt = SimpleDateFormat("EEE", Locale.forLanguageTag("id-ID"))
        (6 downTo 0).map { daysAgo ->
            val cal = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -daysAgo) }
            val key = fmt.format(cal.time)
            val count = attempts.count { fmt.format(Date(it.createdAtMillis)) == key }
            dayLabelFmt.format(cal.time).take(3) to count
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Pelacak Kemajuan", style = MaterialTheme.typography.headlineLarge)
                        Text(
                            text = "Pantau konsistensi dan penguasaan unit belajar Anda.",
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
                        modifier = Modifier.testTag("progress_sound_settings_button")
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
            }

            // Weekly Streak Calendar (Sen–Min)
            item {
                com.example.ui.components.WeeklyStreakCalendarCard(
                    streakDays = streakDays,
                    freezeCount = streakFreezeCount,
                    days = weeklyDays,
                    studiedToday = studiedToday
                )
            }

            // 2x2 Summary Stats Grid
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        ProgressMetricCard("Unit Dikuasai", "$masteredUnits", Icons.Rounded.CheckCircle, SuccessGreen, Modifier.weight(1f))
                        ProgressMetricCard("Rata-rata Skor", "$avgScore%", Icons.Rounded.TrendingUp, BrandBlue, Modifier.weight(1f))
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        ProgressMetricCard("Streak Harian", "$streakDays Hari", Icons.Rounded.LocalFireDepartment, BrandAmber, Modifier.weight(1f))
                        ProgressMetricCard("Total Soal", "$totalQuestionsAnswered", Icons.Rounded.EmojiEvents, BrandTeal, Modifier.weight(1f))
                    }
                }
            }

            // 7-Day Activity Bar Chart (Native Canvas)
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f)),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("Aktivitas 7 Hari Terakhir", style = MaterialTheme.typography.titleMedium)
                        val maxCount = (last7Days.maxOfOrNull { it.second } ?: 1).coerceAtLeast(1)
                        val barColor = MaterialTheme.colorScheme.primary
                        val trackColor = MaterialTheme.colorScheme.surfaceVariant
                        Canvas(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(110.dp)
                        ) {
                            val slotWidth = size.width / last7Days.size
                            val barWidth = (slotWidth * 0.48f).coerceAtMost(36.dp.toPx())
                            last7Days.forEachIndexed { idx, (_, count) ->
                                val x = idx * slotWidth + (slotWidth - barWidth) / 2f
                                drawRoundRect(
                                    color = trackColor,
                                    topLeft = Offset(x, 0f),
                                    size = Size(barWidth, size.height),
                                    cornerRadius = CornerRadius(10.dp.toPx(), 10.dp.toPx())
                                )
                                if (count > 0) {
                                    val barH = (count.toFloat() / maxCount) * size.height
                                    drawRoundRect(
                                        color = barColor,
                                        topLeft = Offset(x, size.height - barH),
                                        size = Size(barWidth, barH),
                                        cornerRadius = CornerRadius(10.dp.toPx(), 10.dp.toPx())
                                    )
                                }
                            }
                        }
                        Row(modifier = Modifier.fillMaxWidth()) {
                            last7Days.forEach { (label, count) ->
                                Column(
                                    modifier = Modifier.weight(1f),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text("$count", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurface)
                                }
                            }
                        }
                    }
                }
            }

            // Daily Reminder Settings Card
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f)),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Rounded.Alarm, null, tint = BrandAmber, modifier = Modifier.size(26.dp))
                                Column {
                                    Text("Pengingat Harian", style = MaterialTheme.typography.titleMedium)
                                    Text(
                                        text = if (reminder.enabled) {
                                            String.format("Aktif setiap hari pukul %02d:%02d", reminder.hour, reminder.minute)
                                        } else {
                                            "Nonaktif — atur jam belajar konsisten"
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Switch(
                                checked = reminder.enabled,
                                onCheckedChange = { enable ->
                                    feedback.toggle(enable)
                                    if (enable) {
                                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                            val granted = ContextCompat.checkSelfPermission(
                                                context,
                                                Manifest.permission.POST_NOTIFICATIONS
                                            ) == PackageManager.PERMISSION_GRANTED
                                            if (granted) {
                                                onUpdateReminder(true, reminder.hour, reminder.minute)
                                            } else {
                                                notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                            }
                                        } else {
                                            onUpdateReminder(true, reminder.hour, reminder.minute)
                                        }
                                    } else {
                                        onUpdateReminder(false, reminder.hour, reminder.minute)
                                    }
                                },
                                modifier = Modifier.testTag("daily_reminder_switch")
                            )
                        }

                        OutlinedButton(
                            onClick = {
                                feedback.click()
                                showTimePicker = true
                            },
                            modifier = Modifier.fillMaxWidth().testTag("pick_reminder_time_button")
                        ) {
                            Text(String.format("Atur Jam Belajar (%02d:%02d)", reminder.hour, reminder.minute))
                        }
                    }
                }
            }

            // Streak Saver Night Reminder Card
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f)),
                    border = BorderStroke(1.dp, com.example.ui.theme.GamificationFlame.copy(alpha = 0.35f))
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                Icons.Rounded.LocalFireDepartment,
                                null,
                                tint = com.example.ui.theme.GamificationFlame,
                                modifier = Modifier.size(26.dp)
                            )
                            Column {
                                Text("Pengingat Penyelamat Streak", style = MaterialTheme.typography.titleMedium)
                                Text(
                                    text = if (reminder.streakSaverEnabled) {
                                        String.format("Aktif otomatis pukul %02d:%02d jika belum kuis hari ini", reminder.streakSaverHour, reminder.streakSaverMinute)
                                    } else {
                                        "Nonaktif — nyalakan agar streak tidak padam"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Switch(
                            checked = reminder.streakSaverEnabled,
                            onCheckedChange = { enable ->
                                feedback.toggle(enable)
                                if (enable && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                    val granted = ContextCompat.checkSelfPermission(
                                        context,
                                        Manifest.permission.POST_NOTIFICATIONS
                                    ) == PackageManager.PERMISSION_GRANTED
                                    if (granted) {
                                        onUpdateStreakSaver(true, reminder.streakSaverHour, reminder.streakSaverMinute)
                                    } else {
                                        notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                        onUpdateStreakSaver(true, reminder.streakSaverHour, reminder.streakSaverMinute)
                                    }
                                } else {
                                    onUpdateStreakSaver(enable, reminder.streakSaverHour, reminder.streakSaverMinute)
                                }
                            },
                            modifier = Modifier.testTag("streak_saver_switch")
                        )
                    }
                }
            }

            // History Header
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(top = 4.dp)
                ) {
                    Icon(Icons.Rounded.History, null, tint = MaterialTheme.colorScheme.primary)
                    Text("Riwayat Belajar Terbaru", style = MaterialTheme.typography.titleLarge)
                }
            }

            if (attempts.isEmpty()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Belum ada riwayat kuis. Selesaikan Unit 1 atau Unit 2 untuk melihat statistik & ekspor hasil belajar Anda!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(18.dp)
                        )
                    }
                }
            } else {
                items(attempts, key = { it.id }) { attempt ->
                    val scoreColor = when {
                        attempt.scorePercent >= 80 -> SuccessGreen
                        attempt.scorePercent >= 60 -> BrandAmber
                        else -> ErrorRed
                    }
                    val dateStr = remember(attempt.createdAtMillis) {
                        SimpleDateFormat("dd MMM, HH:mm", Locale.forLanguageTag("id-ID")).format(Date(attempt.createdAtMillis))
                    }
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable {
                                feedback.click()
                                onOpenAttempt(attempt)
                            },
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (attempt.unitNumber > 0) "Unit ${attempt.unitNumber}: ${attempt.unitTitle}" else attempt.unitTitle,
                                    style = MaterialTheme.typography.titleSmall,
                                    maxLines = 1
                                )
                                Text(
                                    text = "${attempt.bookTitle} • $dateStr",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Spacer(Modifier.width(8.dp))
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = scoreColor.copy(alpha = 0.14f)
                            ) {
                                Text(
                                    text = "${attempt.scorePercent}%",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = scoreColor,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(16.dp)) }
        }
    }

    if (showTimePicker) {
        val state = rememberTimePickerState(
            initialHour = reminder.hour,
            initialMinute = reminder.minute,
            is24Hour = true
        )
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            title = { Text("Pilih Jam Belajar Harian") },
            text = { TimePicker(state = state) },
            confirmButton = {
                Button(onClick = {
                    feedback.click()
                    showTimePicker = false
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        val granted = ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.POST_NOTIFICATIONS
                        ) == PackageManager.PERMISSION_GRANTED
                        if (granted) {
                            onUpdateReminder(true, state.hour, state.minute)
                        } else {
                            onUpdateReminder(false, state.hour, state.minute)
                            notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                        }
                    } else {
                        onUpdateReminder(true, state.hour, state.minute)
                    }
                }) {
                    Text("Simpan")
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    feedback.click()
                    showTimePicker = false
                }) { Text("Batal") }
            }
        )
    }
}

@Composable
private fun ProgressMetricCard(
    label: String,
    value: String,
    icon: ImageVector,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f)),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = accent.copy(alpha = 0.14f),
                modifier = Modifier.size(40.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(icon, null, tint = accent, modifier = Modifier.size(22.dp))
                }
            }
            Column {
                Text(value, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
