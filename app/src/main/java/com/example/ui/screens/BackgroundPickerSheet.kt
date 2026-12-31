package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddPhotoAlternate
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.domain.model.AppearanceSettings
import com.example.domain.model.BackgroundPreset
import com.example.domain.model.ThemeMode
import com.example.ui.audio.LocalFeedbackController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BackgroundPickerSheet(
    settings: AppearanceSettings,
    onDismiss: () -> Unit,
    onThemeModeChange: (ThemeMode) -> Unit,
    onPresetSelected: (BackgroundPreset) -> Unit,
    onCustomPhotoPicked: (android.net.Uri) -> Unit,
    onScrimChange: (Float) -> Unit
) {
    val feedback = LocalFeedbackController.current
    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) onCustomPhotoPicked(uri)
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "Tema & Background Belajar",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Theme toggle row
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = settings.themeMode == ThemeMode.LIGHT,
                    onClick = {
                        feedback.select()
                        onThemeModeChange(ThemeMode.LIGHT)
                    },
                    label = { Text("Terang") },
                    leadingIcon = { Icon(Icons.Rounded.LightMode, null, Modifier.size(18.dp)) },
                    modifier = Modifier.testTag("theme_light_chip")
                )
                FilterChip(
                    selected = settings.themeMode == ThemeMode.DARK,
                    onClick = {
                        feedback.select()
                        onThemeModeChange(ThemeMode.DARK)
                    },
                    label = { Text("Gelap") },
                    leadingIcon = { Icon(Icons.Rounded.DarkMode, null, Modifier.size(18.dp)) },
                    modifier = Modifier.testTag("theme_dark_chip")
                )
                FilterChip(
                    selected = settings.themeMode == ThemeMode.SYSTEM,
                    onClick = {
                        feedback.select()
                        onThemeModeChange(ThemeMode.SYSTEM)
                    },
                    label = { Text("Sistem") },
                    modifier = Modifier.testTag("theme_system_chip")
                )
            }

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(vertical = 4.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(270.dp)
            ) {
                items(BackgroundPreset.entries) { preset ->
                    val selected = settings.backgroundPreset == preset
                    val swatchBrush = when (preset) {
                        BackgroundPreset.DEFAULT_CLEAN -> Brush.verticalGradient(listOf(Color(0xFFEDF4FF), Color(0xFFFFFFFF)))
                        BackgroundPreset.OCEAN_BREEZE -> Brush.linearGradient(listOf(Color(0xFFD6E9FF), Color(0xFFE0F7FA)))
                        BackgroundPreset.MINT_DEW -> Brush.linearGradient(listOf(Color(0xFFCCF5EC), Color(0xFFE6F4FA)))
                        BackgroundPreset.WARM_SUNRISE -> Brush.linearGradient(listOf(Color(0xFFFFEAD0), Color(0xFFFFF8EC)))
                        BackgroundPreset.DOT_GRID -> Brush.verticalGradient(listOf(Color(0xFFF3F6FA), Color(0xFFE2E9F2)))
                        BackgroundPreset.LINED_PAPER -> Brush.verticalGradient(listOf(Color(0xFFFFFDF7), Color(0xFFF7EEDB)))
                        BackgroundPreset.LIBRARY_DESK -> Brush.linearGradient(listOf(Color(0xFFD7C2A8), Color(0xFF9E7F5E)))
                        BackgroundPreset.CUSTOM_PHOTO -> Brush.linearGradient(listOf(Color(0xFF1A6CF0), Color(0xFF00A896)))
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .border(
                                width = if (selected) 2.dp else 1.dp,
                                color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
                                shape = RoundedCornerShape(14.dp)
                            )
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f))
                            .clickable {
                                feedback.select()
                                if (preset == BackgroundPreset.CUSTOM_PHOTO) {
                                    photoPicker.launch(
                                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                    )
                                } else {
                                    onPresetSelected(preset)
                                }
                            }
                            .padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(swatchBrush),
                            contentAlignment = Alignment.Center
                        ) {
                            if (selected) {
                                Box(
                                    modifier = Modifier
                                        .size(22.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.primary),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Rounded.Check, null, tint = Color.White, modifier = Modifier.size(14.dp))
                                }
                            } else if (preset == BackgroundPreset.CUSTOM_PHOTO) {
                                Icon(Icons.Rounded.AddPhotoAlternate, null, tint = Color.White, modifier = Modifier.size(18.dp))
                            }
                        }
                        Spacer(Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = preset.label,
                                style = MaterialTheme.typography.labelLarge,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = preset.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            // Custom Photo quick upload button
            OutlinedButton(
                onClick = {
                    feedback.click()
                    photoPicker.launch(
                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("pick_custom_background_button")
            ) {
                Icon(Icons.Rounded.AddPhotoAlternate, null, Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Unggah Foto Background Sendiri")
            }

            if (settings.backgroundPreset == BackgroundPreset.LIBRARY_DESK ||
                settings.backgroundPreset == BackgroundPreset.CUSTOM_PHOTO
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "Keterbacaan Teks (Overlay ${(settings.scrimOpacity * 100).toInt()}%)",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Slider(
                        value = settings.scrimOpacity,
                        onValueChange = onScrimChange,
                        valueRange = 0.35f..0.92f
                    )
                }
            }
        }
    }
}
