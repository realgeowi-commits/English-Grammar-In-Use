package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.ui.audio.LocalFeedbackController
import com.example.ui.state.LessonTutorMessage
import com.example.ui.state.LessonTutorState
import com.example.ui.theme.BrandBlue
import com.example.ui.theme.BrandTeal
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.GamificationBooster

@Composable
fun LessonReaderAskAiCard(
    unitNumber: Int,
    unitTitle: String,
    accentColor: Color,
    tutorState: LessonTutorState,
    onAskQuestion: (String) -> Unit,
    onClearChat: () -> Unit,
    modifier: Modifier = Modifier
) {
    val feedback = LocalFeedbackController.current
    var inputText by remember(tutorState.unitKey) { mutableStateOf("") }
    val keyboardController = LocalSoftwareKeyboardController.current

    val quickPrompts = remember(unitNumber) {
        listOf(
            "Jelaskan lebih sederhana",
            "Beri 3 contoh kalimat lain",
            "Kesalahan umum di unit ini?"
        )
    }

    val sendAction: (String) -> Unit = { raw ->
        val clean = raw.trim()
        if (clean.isNotBlank() && !tutorState.isLoading) {
            onAskQuestion(clean)
            inputText = ""
            keyboardController?.hide()
        }
    }

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.97f)
        ),
        border = BorderStroke(1.5.dp, GamificationBooster.copy(alpha = 0.32f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier
            .fillMaxWidth()
            .testTag("lesson_ask_ai_card")
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header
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
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(
                                Brush.linearGradient(
                                    listOf(GamificationBooster, BrandBlue)
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Rounded.AutoAwesome,
                            contentDescription = "AI Tutor",
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Column {
                        Text(
                            text = "Tanya AI Tutor",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Konteks aktif: Unit $unitNumber • $unitTitle",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1
                        )
                    }
                }

                if (tutorState.messages.isNotEmpty() && !tutorState.isLoading) {
                    IconButton(
                        onClick = {
                            feedback.click()
                            onClearChat()
                        },
                        modifier = Modifier.testTag("lesson_ask_ai_clear_button")
                    ) {
                        Icon(
                            Icons.Rounded.DeleteOutline,
                            contentDescription = "Hapus riwayat tanya jawab",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Quick prompt chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                quickPrompts.forEachIndexed { idx, prompt ->
                    SuggestionChip(
                        onClick = {
                            feedback.select()
                            sendAction(prompt)
                        },
                        enabled = !tutorState.isLoading,
                        label = {
                            Text(
                                text = prompt,
                                style = MaterialTheme.typography.labelMedium
                            )
                        },
                        colors = SuggestionChipDefaults.suggestionChipColors(
                            containerColor = GamificationBooster.copy(alpha = 0.08f),
                            labelColor = GamificationBooster
                        ),
                        border = BorderStroke(1.dp, GamificationBooster.copy(alpha = 0.25f)),
                        modifier = Modifier.testTag("lesson_ask_ai_quick_$idx")
                    )
                }
            }

            // Conversation messages
            AnimatedVisibility(visible = tutorState.messages.isNotEmpty()) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    tutorState.messages.forEachIndexed { idx, msg ->
                        TutorMessageBubble(
                            message = msg,
                            accentColor = accentColor,
                            onRetry = if (msg.isError) {
                                val prevUserMsg = tutorState.messages
                                    .take(idx)
                                    .lastOrNull { it.isUser }?.text
                                if (!prevUserMsg.isNullOrBlank()) {
                                    { sendAction(prevUserMsg) }
                                } else null
                            } else null
                        )
                    }
                }
            }

            // Input Box + Kirim Button
            OutlinedTextField(
                value = inputText,
                onValueChange = { inputText = it },
                placeholder = {
                    Text(
                        text = "Ada yang kurang paham di Unit ini? Tanya AI Tutor...",
                        style = MaterialTheme.typography.bodyMedium
                    )
                },
                enabled = !tutorState.isLoading,
                minLines = 2,
                maxLines = 4,
                shape = RoundedCornerShape(16.dp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                keyboardActions = KeyboardActions(onSend = { sendAction(inputText) }),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("lesson_ask_ai_input")
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Dijawab langsung oleh Gemini AI Tutor",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
                Spacer(Modifier.width(8.dp))
                Button(
                    onClick = {
                        feedback.click()
                        sendAction(inputText)
                    },
                    enabled = inputText.isNotBlank() && !tutorState.isLoading,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = GamificationBooster
                    ),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("lesson_ask_ai_send_button")
                ) {
                    if (tutorState.isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp,
                            color = Color.White
                        )
                        Spacer(Modifier.width(8.dp))
                        Text("Menjawab...", color = Color.White)
                    } else {
                        Text("Kirim", color = Color.White)
                        Spacer(Modifier.width(6.dp))
                        Icon(
                            Icons.AutoMirrored.Rounded.Send,
                            contentDescription = "Kirim pertanyaan",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TutorMessageBubble(
    message: LessonTutorMessage,
    accentColor: Color,
    onRetry: (() -> Unit)?
) {
    val feedback = LocalFeedbackController.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isUser) Arrangement.End else Arrangement.Start
    ) {
        val bubbleColor = when {
            message.isUser -> accentColor.copy(alpha = 0.14f)
            message.isError -> ErrorRed.copy(alpha = 0.10f)
            else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.72f)
        }
        val borderColor = when {
            message.isUser -> accentColor.copy(alpha = 0.35f)
            message.isError -> ErrorRed.copy(alpha = 0.4f)
            else -> GamificationBooster.copy(alpha = 0.25f)
        }

        Surface(
            shape = RoundedCornerShape(
                topStart = 16.dp,
                topEnd = 16.dp,
                bottomStart = if (message.isUser) 16.dp else 4.dp,
                bottomEnd = if (message.isUser) 4.dp else 16.dp
            ),
            color = bubbleColor,
            border = BorderStroke(1.dp, borderColor),
            modifier = Modifier.widthIn(max = 560.dp)
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (!message.isUser) {
                        Box(
                            modifier = Modifier
                                .size(20.dp)
                                .clip(CircleShape)
                                .background(if (message.isError) ErrorRed else GamificationBooster),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (message.isError) Icons.Rounded.ErrorOutline else Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(12.dp)
                            )
                        }
                    }
                    Text(
                        text = when {
                            message.isUser -> "Pertanyaan Kamu"
                            message.isError -> "Gagal Memuat Jawaban"
                            else -> "AI Tutor"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = when {
                            message.isUser -> accentColor
                            message.isError -> ErrorRed
                            else -> GamificationBooster
                        }
                    )
                    if (message.isStreaming) {
                        Spacer(Modifier.width(4.dp))
                        CircularProgressIndicator(
                            modifier = Modifier.size(12.dp),
                            strokeWidth = 1.8.dp,
                            color = BrandTeal
                        )
                    }
                }

                if (message.isStreaming && message.text.isBlank()) {
                    Text(
                        text = "AI Tutor sedang membaca materi unit & menyusun penjelasan...",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    Text(
                        text = message.text,
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (message.isError) ErrorRed else MaterialTheme.colorScheme.onSurface
                    )
                }

                if (message.isError && onRetry != null) {
                    TextButton(
                        onClick = {
                            feedback.click()
                            onRetry()
                        },
                        modifier = Modifier.height(48.dp)
                    ) {
                        Icon(
                            Icons.Rounded.Refresh,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = ErrorRed
                        )
                        Spacer(Modifier.width(4.dp))
                        Text("Coba Lagi", color = ErrorRed)
                    }
                }
            }
        }
    }
}
