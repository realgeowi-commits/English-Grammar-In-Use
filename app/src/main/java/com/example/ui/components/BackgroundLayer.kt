package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.domain.model.AppearanceSettings
import com.example.domain.model.BackgroundPreset
import java.io.File

@Composable
fun StudyBackgroundLayer(
    settings: AppearanceSettings,
    isDarkTheme: Boolean,
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val baseColor = MaterialTheme.colorScheme.background
    val previewLibrary = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_bg_library)
    } else {
        null
    }

    Box(modifier = modifier.fillMaxSize().background(baseColor)) {
        when (settings.backgroundPreset) {
            BackgroundPreset.DEFAULT_CLEAN -> {
                val topTint = if (isDarkTheme) Color(0xFF152440) else Color(0xFFECF4FF)
                Box(
                    Modifier
                        .fillMaxSize()
                        .background(Brush.verticalGradient(listOf(topTint, baseColor)))
                )
            }
            BackgroundPreset.OCEAN_BREEZE -> {
                val colors = if (isDarkTheme) {
                    listOf(Color(0xFF0A223D), Color(0xFF0E1D34), Color(0xFF0A1424))
                } else {
                    listOf(Color(0xFFDCEEFF), Color(0xFFEEF6FF), Color(0xFFE0F7FA))
                }
                Box(Modifier.fillMaxSize().background(Brush.linearGradient(colors)))
            }
            BackgroundPreset.MINT_DEW -> {
                val colors = if (isDarkTheme) {
                    listOf(Color(0xFF0B2926), Color(0xFF0F1F26), Color(0xFF0E1626))
                } else {
                    listOf(Color(0xFFD4F6EE), Color(0xFFF0FDF9), Color(0xFFE6F4FA))
                }
                Box(Modifier.fillMaxSize().background(Brush.linearGradient(colors)))
            }
            BackgroundPreset.WARM_SUNRISE -> {
                val colors = if (isDarkTheme) {
                    listOf(Color(0xFF2B1F16), Color(0xFF1E1A26), Color(0xFF0E1626))
                } else {
                    listOf(Color(0xFFFFF0D9), Color(0xFFFFF9F0), Color(0xFFFEF3E2))
                }
                Box(Modifier.fillMaxSize().background(Brush.linearGradient(colors)))
            }
            BackgroundPreset.DOT_GRID -> {
                val dotColor = if (isDarkTheme) Color(0xFF294063) else Color(0xFFC5D5E8)
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val spacing = 26.dp.toPx()
                    var y = spacing / 2f
                    while (y < size.height) {
                        var x = spacing / 2f
                        while (x < size.width) {
                            drawCircle(color = dotColor, radius = 1.6.dp.toPx(), center = Offset(x, y))
                            x += spacing
                        }
                        y += spacing
                    }
                }
            }
            BackgroundPreset.LINED_PAPER -> {
                val paperBg = if (isDarkTheme) Color(0xFF121A2B) else Color(0xFFFFFDF7)
                val lineColor = if (isDarkTheme) Color(0xFF22314F) else Color(0xFFE3ECFA)
                val marginColor = if (isDarkTheme) Color(0xFF5A2A32) else Color(0xFFF2C9CE)
                Canvas(modifier = Modifier.fillMaxSize().background(paperBg)) {
                    val step = 30.dp.toPx()
                    var y = step
                    while (y < size.height) {
                        drawLine(lineColor, Offset(0f, y), Offset(size.width, y), strokeWidth = 1.dp.toPx())
                        y += step
                    }
                    drawLine(marginColor, Offset(42.dp.toPx(), 0f), Offset(42.dp.toPx(), size.height), strokeWidth = 1.5.dp.toPx())
                }
            }
            BackgroundPreset.LIBRARY_DESK -> {
                AsyncImage(
                    model = R.drawable.img_bg_library,
                    contentDescription = null,
                    placeholder = previewLibrary,
                    error = previewLibrary,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    Modifier
                        .fillMaxSize()
                        .background(baseColor.copy(alpha = settings.scrimOpacity))
                )
            }
            BackgroundPreset.CUSTOM_PHOTO -> {
                val customFile = settings.customBackgroundPath.takeIf { it.isNotBlank() }?.let { File(it) }
                if (customFile != null && customFile.exists()) {
                    AsyncImage(
                        model = customFile,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    AsyncImage(
                        model = R.drawable.img_bg_library,
                        contentDescription = null,
                        placeholder = previewLibrary,
                        error = previewLibrary,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                Box(
                    Modifier
                        .fillMaxSize()
                        .background(baseColor.copy(alpha = settings.scrimOpacity))
                )
            }
        }
        content()
    }
}
