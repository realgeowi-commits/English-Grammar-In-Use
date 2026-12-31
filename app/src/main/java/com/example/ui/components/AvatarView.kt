package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.domain.model.AvatarPreset
import java.io.File

@Composable
fun UserAvatar(
    photoUriOrUrl: String,
    avatarPresetId: String,
    size: Dp,
    modifier: Modifier = Modifier
) {
    val preset = AvatarPreset.fromId(avatarPresetId)
    val model: Any? = when {
        photoUriOrUrl.startsWith("http") -> photoUriOrUrl
        photoUriOrUrl.isNotBlank() -> File(photoUriOrUrl).takeIf { it.exists() }
        else -> null
    }

    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(Color(preset.colorHex))
            .border(2.dp, MaterialTheme.colorScheme.surface, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        if (model != null) {
            AsyncImage(
                model = model,
                contentDescription = "Foto profil pengguna",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Text(
                text = preset.emojiSymbol,
                fontSize = (size.value * 0.48f).sp
            )
        }
    }
}
