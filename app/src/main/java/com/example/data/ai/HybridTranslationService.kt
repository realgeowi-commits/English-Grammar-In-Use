package com.example.data.ai

import android.util.Log
import com.example.data.seed.OfflineDictionary
import com.example.domain.model.TranslationResult
import com.example.domain.model.VocabSource
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "HybridTranslation"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_PHRASES = listOf(
    "unavailable", "overloaded", "high demand", "resource exhausted",
    "resource_exhausted", "quota", "rate limit", "too many requests", "deadline exceeded"
)

class HybridTranslationService {

    private val translationSchema = Schema.obj(
        properties = mapOf(
            "translationId" to Schema.string(
                description = "Terjemahan alami bahasa Indonesia sesuai konteks kalimat."
            ),
            "partOfSpeech" to Schema.string(
                description = "Kelas kata singkat dalam bahasa Inggris/Indonesia (misal: verb, noun, phrase, sentence)."
            ),
            "grammarNote" to Schema.string(
                description = "Penjelasan singkat nuansa tata bahasa atau penggunaan (1-2 kalimat bahasa Indonesia)."
            ),
            "exampleUsage" to Schema.string(
                description = "Satu contoh kalimat Inggris singkat + arti Indonesia."
            )
        )
    )

    private fun buildConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = translationSchema
        maxOutputTokens = 4096
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val systemInstructionContent = content {
        text(
            "Kamu adalah guru bahasa Inggris ramah untuk pelajar Indonesia. " +
                "Terjemahkan kata, frasa, atau kalimat bahasa Inggris ke bahasa Indonesia yang natural dan akurat sesuai konteks kalimat."
        )
    }

    private val primaryModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = buildConfig(ThinkingLevel.LOW),
            systemInstruction = systemInstructionContent
        )
    }

    private val fallbackModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = buildConfig(ThinkingLevel.MINIMAL),
            systemInstruction = systemInstructionContent
        )
    }

    fun lookupOffline(wordOrPhrase: String): TranslationResult? {
        val entry = OfflineDictionary.lookup(wordOrPhrase) ?: return null
        return TranslationResult(
            query = OfflineDictionary.cleanToken(wordOrPhrase).ifBlank { wordOrPhrase },
            translationId = entry.translationId,
            partOfSpeech = entry.partOfSpeech,
            grammarNote = entry.grammarNote,
            source = VocabSource.OFFLINE_DICT
        )
    }

    suspend fun translateWithAi(
        query: String,
        contextSentence: String,
        isFullSentence: Boolean
    ): Result<TranslationResult> {
        val prompt = if (isFullSentence) {
            "Terjemahkan kalimat bahasa Inggris berikut ke bahasa Indonesia yang alami dan jelaskan pola grammar utamanya secara ringkas:\n\"$query\""
        } else {
            "Terjemahkan kata/frasa \"$query\" sesuai konteks kalimat berikut:\n\"$contextSentence\""
        }

        return try {
            val jsonString = runWithFallback { model ->
                val buffer = StringBuilder()
                model.generateContentStream(prompt).collect { chunk ->
                    buffer.append(chunk.text.orEmpty())
                }
                buffer.toString()
            }
            if (jsonString.isBlank()) {
                return Result.failure(IllegalStateException("Respons terjemahan AI kosong. Silakan coba lagi."))
            }
            val json = JSONObject(jsonString)
            val result = TranslationResult(
                query = query.trim(),
                translationId = json.getString("translationId"),
                partOfSpeech = json.optString("partOfSpeech", if (isFullSentence) "sentence" else "phrase"),
                grammarNote = json.optString("grammarNote", ""),
                exampleUsage = json.optString("exampleUsage", ""),
                source = VocabSource.AI_CONTEXT
            )
            Result.success(result)
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "AI translation timed out after fallback attempt", e)
            Result.failure(Exception("Waktu tunggu terjemahan AI habis. Periksa koneksi lalu coba lagi."))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "AI translation failed", e)
            Result.failure(e)
        }
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) return true
        if (e is ServerException) {
            val msg = e.message.orEmpty().lowercase()
            if ("app check" in msg || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(msg)) return false
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(msg) ||
                TRANSIENT_PHRASES.any { it in msg }
        }
        return false
    }

    private suspend fun <T> runWithFallback(block: suspend (GenerativeModel) -> T): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primaryModel) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out; falling back to gemini-3.5-flash-lite", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) throw e
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallbackModel) }
    }
}
