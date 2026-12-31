package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.export.ExportFormat
import com.example.data.export.ExportHelper
import com.example.domain.model.AnswerRecord
import com.example.domain.model.QuizAttempt
import com.example.ui.audio.LocalFeedbackController
import com.example.ui.components.TappableEnglishText
import com.example.ui.theme.BrandAmber
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.SuccessGreen

@Composable
fun QuizResultScreen(
    attempt: QuizAttempt,
    rewardSummary: com.example.ui.state.QuizRewardSummary? = null,
    onBack: () -> Unit,
    onRetryUnit: (() -> Unit)?,
    onWordTap: (word: String, fullSentence: String) -> Unit,
    onTranslateSentence: (fullSentence: String) -> Unit,
    onShowMessage: (String) -> Unit
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    val feedback = LocalFeedbackController.current

    var pendingExportFormat by remember { mutableStateOf<ExportFormat?>(null) }

    val saveCsvLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("text/csv")
    ) { uri ->
        if (uri != null) {
            try {
                context.contentResolver.openOutputStream(uri)?.use { out ->
                    out.write(ExportHelper.buildQuizCsv(attempt).toByteArray(Charsets.UTF_8))
                }
                onShowMessage("Laporan kuis CSV berhasil disimpan.")
            } catch (_: Exception) {
                onShowMessage("Gagal menyimpan file CSV.")
            }
        }
        pendingExportFormat = null
    }

    val saveHtmlLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("text/html")
    ) { uri ->
        if (uri != null) {
            try {
                context.contentResolver.openOutputStream(uri)?.use { out ->
                    out.write(ExportHelper.buildQuizHtml(attempt).toByteArray(Charsets.UTF_8))
                }
                onShowMessage("Laporan kuis HTML berhasil disimpan.")
            } catch (_: Exception) {
                onShowMessage("Gagal menyimpan file HTML.")
            }
        }
        pendingExportFormat = null
    }

    val baseFileName = remember(attempt) {
        val unitPart = if (attempt.unitNumber > 0) "unit_${attempt.unitNumber}" else "vocab_bank"
        "hasil_kuis_${attempt.bookId}_$unitPart"
    }

    val ringColor = when {
        attempt.scorePercent >= 80 -> SuccessGreen
        attempt.scorePercent >= 60 -> BrandAmber
        else -> ErrorRed
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
        ) {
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
                    modifier = Modifier.testTag("result_back_button")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Kembali")
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text("Hasil & Pembahasan", style = MaterialTheme.typography.titleLarge)
                    Text(
                        text = "${attempt.bookTitle}${if (attempt.unitNumber > 0) " • Unit ${attempt.unitNumber}" else ""}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Score Summary Ring Card
                item {
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f)),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(modifier = Modifier.size(124.dp), contentAlignment = Alignment.Center) {
                                Canvas(modifier = Modifier.fillMaxSize()) {
                                    val stroke = Stroke(width = 14.dp.toPx(), cap = StrokeCap.Round)
                                    drawArc(
                                        color = ringColor.copy(alpha = 0.16f),
                                        startAngle = 0f,
                                        sweepAngle = 360f,
                                        useCenter = false,
                                        style = stroke
                                    )
                                    drawArc(
                                        color = ringColor,
                                        startAngle = -90f,
                                        sweepAngle = (attempt.scorePercent / 100f) * 360f,
                                        useCenter = false,
                                        style = stroke
                                    )
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = "${attempt.scorePercent}%",
                                        style = MaterialTheme.typography.displayMedium,
                                        color = ringColor
                                    )
                                    Text(
                                        text = "${attempt.correctCount}/${attempt.totalQuestions} Benar",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            Text(
                                text = when {
                                    attempt.scorePercent >= 80 -> "Luar Biasa! Unit Dikuasai 🎉"
                                    attempt.scorePercent >= 60 -> "Bagus! Sedikit Lagi Sempurna 💪"
                                    else -> "Terus Berlatih, Kamu Pasti Bisa! 📚"
                                },
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                ResultStatChip("Benar", "${attempt.correctCount}", SuccessGreen)
                                ResultStatChip("Salah", "${attempt.totalQuestions - attempt.correctCount}", ErrorRed)
                                ResultStatChip("Durasi", "${attempt.durationSeconds} dtk", MaterialTheme.colorScheme.primary)
                            }

                            if (rewardSummary != null && (rewardSummary.coinsEarned > 0 || rewardSummary.gemsEarned > 0 || rewardSummary.heartRecovered)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
                                ) {
                                    if (rewardSummary.coinsEarned > 0) {
                                        ResultStatChip("Koin", "+${rewardSummary.coinsEarned}", com.example.ui.theme.GamificationCoin)
                                    }
                                    if (rewardSummary.gemsEarned > 0) {
                                        ResultStatChip("Gems", "+${rewardSummary.gemsEarned}", com.example.ui.theme.GamificationGem)
                                    }
                                    if (rewardSummary.heartRecovered) {
                                        ResultStatChip("Hati", "+1", com.example.ui.theme.GamificationHeart)
                                    }
                                }
                            }
                        }
                    }
                }

                // Export Card
                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "Export Laporan Evaluasi",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Simpan ke perangkat atau kirim langsung ke Google Drive, Google Sheets (CSV), atau Google Docs (HTML).",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Button(
                                    onClick = {
                                        feedback.click()
                                        saveCsvLauncher.launch("$baseFileName.csv")
                                    },
                                    modifier = Modifier.weight(1f).testTag("export_quiz_csv_button")
                                ) {
                                    Icon(Icons.Rounded.Download, null, Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("Simpan CSV")
                                }
                                Button(
                                    onClick = {
                                        feedback.click()
                                        saveHtmlLauncher.launch("$baseFileName.html")
                                    },
                                    modifier = Modifier.weight(1f).testTag("export_quiz_html_button")
                                ) {
                                    Icon(Icons.Rounded.Download, null, Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("Simpan HTML")
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                OutlinedButton(
                                    onClick = {
                                        feedback.click()
                                        ExportHelper.shareExportedFile(
                                            context,
                                            "$baseFileName.csv",
                                            ExportHelper.buildQuizCsv(attempt),
                                            ExportFormat.CSV
                                        )
                                    },
                                    modifier = Modifier.weight(1f).testTag("share_quiz_csv_button")
                                ) {
                                    Icon(Icons.Rounded.Share, null, Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("Bagikan CSV")
                                }
                                OutlinedButton(
                                    onClick = {
                                        feedback.click()
                                        ExportHelper.shareExportedFile(
                                            context,
                                            "$baseFileName.html",
                                            ExportHelper.buildQuizHtml(attempt),
                                            ExportFormat.HTML
                                        )
                                    },
                                    modifier = Modifier.weight(1f).testTag("share_quiz_html_button")
                                ) {
                                    Icon(Icons.Rounded.Share, null, Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("Bagikan HTML")
                                }
                            }
                        }
                    }
                }

                item {
                    Text(
                        text = "Pembahasan Detail (Ketuk Kata untuk Terjemahan)",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(top = 6.dp)
                    )
                }

                itemsIndexed(attempt.answers) { idx, rec ->
                    AnswerReviewCard(
                        number = idx + 1,
                        record = rec,
                        onWordTap = onWordTap,
                        onTranslateSentence = onTranslateSentence
                    )
                }

                if (onRetryUnit != null) {
                    item {
                        Button(
                            onClick = {
                                feedback.click()
                                onRetryUnit()
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("retry_unit_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(Icons.Rounded.Refresh, null, Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Ulangi Kuis Unit Ini")
                        }
                    }
                }

                item { Spacer(Modifier.height(20.dp)) }
            }
        }
    }
}

@Composable
private fun ResultStatChip(label: String, value: String, color: androidx.compose.ui.graphics.Color) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = color.copy(alpha = 0.12f)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, style = MaterialTheme.typography.titleSmall, color = color)
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun AnswerReviewCard(
    number: Int,
    record: AnswerRecord,
    onWordTap: (String, String) -> Unit,
    onTranslateSentence: (String) -> Unit
) {
    val statusColor = if (record.isCorrect) SuccessGreen else ErrorRed
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
        border = BorderStroke(1.dp, statusColor.copy(alpha = 0.35f)),
        modifier = Modifier.fillMaxWidth()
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
                Text(
                    text = "No. $number",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = statusColor.copy(alpha = 0.14f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = if (record.isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Cancel,
                            contentDescription = null,
                            tint = statusColor,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = when {
                                record.isCorrect && record.isTypoAccepted -> "Benar (Typo ringan)"
                                record.isCorrect -> "Benar"
                                else -> "Salah"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = statusColor
                        )
                    }
                }
            }

            TappableEnglishText(
                text = record.prompt,
                style = MaterialTheme.typography.bodyLarge,
                onWordTap = onWordTap,
                onTranslateSentenceTap = onTranslateSentence,
                showTranslateHintChip = true
            )

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Jawaban Anda: ${record.userAnswer.ifBlank { "(Kosong)" }}",
                        style = MaterialTheme.typography.bodySmall,
                        color = statusColor
                    )
                    Text(
                        text = "Jawaban Benar: ${record.correctAnswer}",
                        style = MaterialTheme.typography.bodySmall,
                        color = SuccessGreen
                    )
                }
            }

            Text(
                text = record.explanation,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(Icons.Rounded.MenuBook, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(14.dp))
                Text(
                    text = "${record.bookReference} • ${record.pageNumber}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
