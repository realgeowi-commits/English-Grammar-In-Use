package com.example.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.ui.audio.LocalFeedbackController

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TappableEnglishText(
    text: String,
    onWordTap: (word: String, fullSentence: String) -> Unit,
    onTranslateSentenceTap: ((fullSentence: String) -> Unit)? = null,
    style: TextStyle = MaterialTheme.typography.titleMedium,
    showTranslateHintChip: Boolean = false,
    enabled: Boolean = true,
    disabledHintText: String? = null,
    onDisabledTap: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val feedback = LocalFeedbackController.current
    val tokens = text.split(" ").filter { it.isNotBlank() }

    Column(modifier = modifier.fillMaxWidth()) {
        val disabledClickModifier = if (!enabled && onDisabledTap != null) {
            Modifier
                .testTag("tappable_text_disabled_area")
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onDisabledTap
                )
        } else {
            Modifier
        }

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp),
            modifier = Modifier
                .fillMaxWidth()
                .then(disabledClickModifier)
        ) {
            tokens.forEach { token ->
                val isBlankMarker = token.contains("___")
                val hasLetters = token.any { it.isLetter() }
                if (enabled && hasLetters && !isBlankMarker) {
                    Text(
                        text = token,
                        style = style.copy(
                            color = MaterialTheme.colorScheme.onSurface,
                            textDecoration = TextDecoration.Underline
                        ),
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .clickable {
                                feedback.select()
                                onWordTap(token, text)
                            }
                            .padding(horizontal = 2.dp, vertical = 2.dp)
                    )
                } else {
                    Text(
                        text = token,
                        style = style.copy(
                            color = if (isBlankMarker) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                        ),
                        modifier = Modifier.padding(horizontal = 2.dp, vertical = 2.dp)
                    )
                }
            }
        }

        if (showTranslateHintChip) {
            if (enabled && onTranslateSentenceTap != null) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
                    ) {
                        Text(
                            text = "Ketuk kata untuk arti instan",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    TextButton(
                        onClick = {
                            feedback.click()
                            onTranslateSentenceTap(text)
                        },
                        modifier = Modifier.testTag("translate_sentence_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Translate,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text("Terjemahkan kalimat", style = MaterialTheme.typography.labelMedium)
                    }
                }
            } else if (!enabled && !disabledHintText.isNullOrBlank()) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                        modifier = Modifier.testTag("translate_disabled_hint_chip")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Lock,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(13.dp)
                            )
                            Text(
                                text = disabledHintText,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}
