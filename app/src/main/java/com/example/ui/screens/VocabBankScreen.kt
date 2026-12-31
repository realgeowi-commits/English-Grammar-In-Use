package com.example.ui.screens

import android.speech.tts.TextToSpeech
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.export.ExportFormat
import com.example.data.export.ExportHelper
import com.example.domain.model.VocabSource
import com.example.domain.model.VocabularyItem
import com.example.ui.audio.LocalFeedbackController
import com.example.ui.theme.BrandTeal
import com.example.ui.theme.SuccessGreen
import java.util.Locale

private enum class VocabFilter(val label: String) {
    ALL("Semua"),
    LEARNING("Sedang Dihafal"),
    MASTERED("Dikuasai")
}

@Composable
fun VocabBankScreen(
    items: List<VocabularyItem>,
    onOpenSoundSettings: () -> Unit,
    onToggleMastered: (VocabularyItem) -> Unit,
    onDelete: (VocabularyItem) -> Unit,
    onAddManual: (word: String, translation: String, context: String) -> Unit,
    onStartVocabQuiz: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val feedback = LocalFeedbackController.current
    var searchQuery by remember { mutableStateOf("") }
    var filter by remember { mutableStateOf(VocabFilter.ALL) }
    var showAddDialog by remember { mutableStateOf(false) }

    var ttsReady by remember { mutableStateOf(false) }
    val tts = remember(context) {
        var engine: TextToSpeech? = null
        engine = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                engine?.language = Locale.UK
                ttsReady = true
            }
        }
        engine
    }
    DisposableEffect(Unit) {
        onDispose {
            tts.stop()
            tts.shutdown()
        }
    }

    val saveCsvLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("text/csv")
    ) { uri ->
        if (uri != null) {
            try {
                context.contentResolver.openOutputStream(uri)?.use { out ->
                    out.write(ExportHelper.buildVocabCsv(items).toByteArray(Charsets.UTF_8))
                }
                onShowMessage("Vocabulary Bank CSV berhasil disimpan.")
            } catch (_: Exception) {
                onShowMessage("Gagal menyimpan file CSV.")
            }
        }
    }

    val saveHtmlLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("text/html")
    ) { uri ->
        if (uri != null) {
            try {
                context.contentResolver.openOutputStream(uri)?.use { out ->
                    out.write(ExportHelper.buildVocabHtml(items).toByteArray(Charsets.UTF_8))
                }
                onShowMessage("Vocabulary Bank HTML berhasil disimpan.")
            } catch (_: Exception) {
                onShowMessage("Gagal menyimpan file HTML.")
            }
        }
    }

    val filtered = remember(items, searchQuery, filter) {
        items.filter { v ->
            val matchFilter = when (filter) {
                VocabFilter.ALL -> true
                VocabFilter.LEARNING -> !v.mastered
                VocabFilter.MASTERED -> v.mastered
            }
            val q = searchQuery.trim().lowercase()
            val matchSearch = q.isBlank() ||
                v.wordOrPhrase.lowercase().contains(q) ||
                v.translationId.lowercase().contains(q) ||
                v.bookTitle.lowercase().contains(q)
            matchFilter && matchSearch
        }
    }

    val previewEmpty = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_empty_vocab)
    } else {
        null
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Vocabulary Bank", style = MaterialTheme.typography.headlineLarge)
                    Text(
                        text = "${items.size} tersimpan • ${items.count { it.mastered }} dikuasai",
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
                    modifier = Modifier.testTag("vocab_sound_settings_button")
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
                Spacer(Modifier.width(4.dp))
                Button(
                    onClick = {
                        feedback.click()
                        onStartVocabQuiz()
                    },
                    enabled = items.size >= 2,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.testTag("start_vocab_quiz_button")
                ) {
                    Icon(Icons.Rounded.Quiz, null, Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Kuis")
                }
            }

            if (items.isNotEmpty()) {
                // Export Actions Row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            feedback.click()
                            saveCsvLauncher.launch("vocabulary_bank.csv")
                        },
                        modifier = Modifier.weight(1f).testTag("export_vocab_csv_button")
                    ) {
                        Icon(Icons.Rounded.Download, null, Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("CSV", style = MaterialTheme.typography.labelMedium)
                    }
                    OutlinedButton(
                        onClick = {
                            feedback.click()
                            saveHtmlLauncher.launch("vocabulary_bank.html")
                        },
                        modifier = Modifier.weight(1f).testTag("export_vocab_html_button")
                    ) {
                        Icon(Icons.Rounded.Download, null, Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("HTML", style = MaterialTheme.typography.labelMedium)
                    }
                    OutlinedButton(
                        onClick = {
                            feedback.click()
                            ExportHelper.shareExportedFile(
                                context,
                                "vocabulary_bank.csv",
                                ExportHelper.buildVocabCsv(items),
                                ExportFormat.CSV
                            )
                        },
                        modifier = Modifier.weight(1f).testTag("share_vocab_csv_button")
                    ) {
                        Icon(Icons.Rounded.Share, null, Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Share", style = MaterialTheme.typography.labelMedium)
                    }
                }

                Spacer(Modifier.height(10.dp))

                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Cari kata, arti, atau asal buku...") },
                    leadingIcon = { Icon(Icons.Rounded.Search, null) },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .testTag("vocab_search_input")
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    VocabFilter.entries.forEach { f ->
                        FilterChip(
                            selected = filter == f,
                            onClick = {
                                feedback.select()
                                filter = f
                            },
                            label = { Text(f.label) }
                        )
                    }
                }
            }

            if (items.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
                    ) {
                        AsyncImage(
                            model = R.drawable.img_empty_vocab,
                            contentDescription = "Ilustrasi Vocabulary Bank kosong",
                            placeholder = previewEmpty,
                            error = previewEmpty,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.size(180.dp)
                        )
                    }
                    Spacer(Modifier.height(18.dp))
                    Text(
                        text = "Vocabulary Bank Masih Kosong",
                        style = MaterialTheme.typography.titleLarge,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "Ketuk kata atau kalimat bahasa Inggris saat mengerjakan kuis atau pembahasan untuk melihat arti dan menyimpannya di sini.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(18.dp))
                    Button(
                        onClick = {
                            feedback.click()
                            showAddDialog = true
                        },
                        modifier = Modifier.testTag("empty_add_vocab_button")
                    ) {
                        Icon(Icons.Rounded.Add, null, Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Tambah Kata Manual")
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 88.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filtered, key = { it.id }) { entry ->
                        VocabEntryCard(
                            item = entry,
                            onPronounce = {
                                feedback.click()
                                if (ttsReady) {
                                    tts.speak(entry.wordOrPhrase, TextToSpeech.QUEUE_FLUSH, null, "vb_${entry.id}")
                                }
                            },
                            onToggleMastered = {
                                feedback.toggle(!entry.mastered)
                                onToggleMastered(entry)
                            },
                            onDelete = {
                                feedback.click()
                                onDelete(entry)
                            }
                        )
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = {
                feedback.click()
                showAddDialog = true
            },
            containerColor = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp)
                .testTag("add_vocab_fab")
        ) {
            Icon(Icons.Rounded.Add, contentDescription = "Tambah kata ke Vocabulary Bank")
        }
    }

    if (showAddDialog) {
        AddManualVocabDialog(
            onDismiss = { showAddDialog = false },
            onSave = { word, trans, ctx ->
                onAddManual(word, trans, ctx)
                showAddDialog = false
            }
        )
    }
}

@Composable
private fun VocabEntryCard(
    item: VocabularyItem,
    onPronounce: () -> Unit,
    onToggleMastered: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f)),
        border = BorderStroke(
            width = 1.dp,
            color = if (item.mastered) SuccessGreen.copy(alpha = 0.45f) else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = item.wordOrPhrase,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (item.partOfSpeech.isNotBlank()) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant
                            ) {
                                Text(
                                    text = item.partOfSpeech,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                    Text(
                        text = item.translationId,
                        style = MaterialTheme.typography.bodyMedium,
                        color = BrandTeal
                    )
                }

                IconButton(onClick = onPronounce) {
                    Icon(Icons.Rounded.VolumeUp, contentDescription = "Dengarkan", tint = MaterialTheme.colorScheme.primary)
                }
                IconButton(onClick = onToggleMastered) {
                    Icon(
                        imageVector = if (item.mastered) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                        contentDescription = if (item.mastered) "Tandai belum dikuasai" else "Tandai dikuasai",
                        tint = if (item.mastered) SuccessGreen else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = onDelete) {
                    Icon(Icons.Rounded.DeleteOutline, contentDescription = "Hapus kata", tint = MaterialTheme.colorScheme.error)
                }
            }

            if (item.contextSentence.isNotBlank()) {
                Text(
                    text = "\"${item.contextSentence}\"",
                    style = MaterialTheme.typography.bodySmall,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = if (item.source == VocabSource.AI_CONTEXT) Icons.Rounded.AutoAwesome else Icons.Rounded.MenuBook,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(13.dp)
                )
                Text(
                    text = "${item.bookTitle}${if (item.unitNumber > 0) " • Unit ${item.unitNumber}" else ""}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun AddManualVocabDialog(
    onDismiss: () -> Unit,
    onSave: (word: String, translation: String, context: String) -> Unit
) {
    var word by remember { mutableStateOf("") }
    var translation by remember { mutableStateOf("") }
    var contextSentence by remember { mutableStateOf("") }
    val feedback = LocalFeedbackController.current

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Tambah Kosakata Baru") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = word,
                    onValueChange = { word = it },
                    label = { Text("Kata / Frasa Inggris") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("manual_vocab_word_input")
                )
                OutlinedTextField(
                    value = translation,
                    onValueChange = { translation = it },
                    label = { Text("Arti Bahasa Indonesia") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("manual_vocab_translation_input")
                )
                OutlinedTextField(
                    value = contextSentence,
                    onValueChange = { contextSentence = it },
                    label = { Text("Contoh Kalimat (opsional)") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    feedback.click()
                    onSave(word, translation, contextSentence)
                },
                enabled = word.isNotBlank() && translation.isNotBlank(),
                modifier = Modifier.testTag("manual_vocab_save_button")
            ) {
                Text("Simpan")
            }
        },
        dismissButton = {
            TextButton(onClick = {
                feedback.click()
                onDismiss()
            }) { Text("Batal") }
        }
    )
}
