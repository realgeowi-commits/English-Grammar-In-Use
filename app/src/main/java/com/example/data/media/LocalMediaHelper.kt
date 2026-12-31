package com.example.data.media

import android.content.Context
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

object LocalMediaHelper {

    suspend fun copyPickedImageToInternal(
        context: Context,
        sourceUri: Uri,
        targetName: String
    ): String? = withContext(Dispatchers.IO) {
        try {
            val mediaDir = File(context.filesDir, "media").apply { mkdirs() }
            val destFile = File(mediaDir, "${targetName}_${System.currentTimeMillis()}.jpg")
            context.contentResolver.openInputStream(sourceUri)?.use { input ->
                destFile.outputStream().use { output ->
                    input.copyTo(output)
                }
            } ?: return@withContext null
            destFile.absolutePath
        } catch (_: Exception) {
            null
        }
    }
}
