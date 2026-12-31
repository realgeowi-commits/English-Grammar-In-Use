package com.example.data.ai

import android.util.Log
import com.example.domain.model.GrammarUnit
import com.example.domain.model.LessonContent
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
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

private const val TAG = "GrammarTutorAi"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_PHRASES = listOf(
    "unavailable", "overloaded", "high demand", "resource exhausted",
    "resource_exhausted", "quota", "rate limit", "too many requests", "deadline exceeded"
)

data class TutorChatTurn(
    val isUser: Boolean,
    val text: String
)

/**
 * Firebase AI Logic (Gemini) service for the in-lesson "Tanya AI Tutor" box.
 * Grounded with the open unit's title, formulas, explanations, and examples.
 */
class GrammarTutorAiService {

    private val systemInstructionContent = content {
        text(
            "Kamu adalah AI Tutor Bahasa Inggris yang sabar, jelas, dan ramah untuk pelajar Indonesia. " +
                "Jawablah pertanyaan pengguna secara akurat dalam bahasa Indonesia yang mudah dipahami, " +
                "berdasarkan konteks materi Unit grammar yang sedang dibuka. " +
                "Gunakan paragraf ringkas, contoh kalimat bahasa Inggris + terjemahan Indonesia bila membantu, " +
                "dan hindari tanda markdown berlebihan seperti tabel rumit atau blok kode. " +
                "Bila pengguna meminta contoh tambahan atau perbandingan tense, berikan dengan jelas dan praktis."
        )
    }

    private fun buildConfig(level: ThinkingLevel) = generationConfig {
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
        maxOutputTokens = 2048
    }

    private val primaryModel by lazy {
        // gemini-4-hydrogen defaults to HIGH and rejects MINIMAL with HTTP 400; LOW keeps latency snappy.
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

    suspend fun askTutorStream(
        bookTitle: String,
        unit: GrammarUnit?,
        lesson: LessonContent?,
        history: List<TutorChatTurn>,
        userQuestion: String,
        onPartialText: (String) -> Unit
    ): Result<String> {
        val cleanQuestion = userQuestion.trim()
        if (cleanQuestion.isBlank()) {
            return Result.failure(IllegalArgumentException("Pertanyaan tidak boleh kosong."))
        }

        val unitContext = buildUnitContextBlock(bookTitle, unit, lesson)
        val promptMessage = buildString {
            if (history.isEmpty()) {
                appendLine("=== KONTEKS MATERI YANG SEDANG DIBACA ===")
                appendLine(unitContext)
                appendLine("========================================")
                appendLine()
            }
            append("Pertanyaan siswa: ")
            append(cleanQuestion)
        }

        val sdkHistory: List<Content> = buildList {
            if (history.isNotEmpty()) {
                add(content("user") {
                    text("=== KONTEKS MATERI YANG SEDANG DIBACA ===\n$unitContext\n========================================\nHalo Tutor, saya sedang membaca materi unit ini.")
                })
                add(content("model") {
                    text("Halo! Saya siap membantu menjelaskan materi unit ini. Silakan tanyakan bagian mana yang masih kurang jelas.")
                })
                history.takeLast(8).forEach { turn ->
                    add(
                        content(if (turn.isUser) "user" else "model") {
                            text(turn.text)
                        }
                    )
                }
            }
        }

        return try {
            val fullText = runWithFallback { model ->
                val accumulated = StringBuilder()
                val chat = model.startChat(history = sdkHistory)
                chat.sendMessageStream(promptMessage).collect { chunk ->
                    val delta = chunk.text
                    if (!delta.isNullOrEmpty()) {
                        accumulated.append(delta)
                        onPartialText(accumulated.toString())
                    }
                }
                accumulated.toString()
            }
            if (fullText.isBlank()) {
                Result.failure(IllegalStateException("AI Tutor mengembalikan jawaban kosong. Silakan coba lagi."))
            } else {
                Result.success(fullText.trim())
            }
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Tutor AI timed out after fallback attempt", e)
            Result.failure(Exception("Waktu tunggu AI Tutor habis. Periksa koneksi internet lalu coba kirim ulang."))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Tutor AI request failed", e)
            Result.failure(e)
        }
    }

    private fun buildUnitContextBlock(
        bookTitle: String,
        unit: GrammarUnit?,
        lesson: LessonContent?
    ): String = buildString {
        appendLine("Buku: $bookTitle")
        if (unit != null) {
            appendLine("Unit ${unit.unitNumber}: ${unit.title}")
            appendLine("Bagian: ${unit.sectionName} (${unit.pageRange})")
        }
        if (lesson != null) {
            appendLine("Referensi Halaman: ${lesson.pageReference}")
            appendLine("Ringkasan: ${lesson.summaryId}")
            lesson.sections.forEach { sec ->
                appendLine("\n[${sec.code}] ${sec.heading}")
                appendLine(sec.explanationId)
                if (sec.formulas.isNotEmpty()) {
                    appendLine("Rumus: ${sec.formulas.joinToString(" | ")}")
                }
                if (sec.examples.isNotEmpty()) {
                    val sampleExamples = sec.examples.take(3).joinToString(" ; ") {
                        "\"${it.english}\" (${it.indonesian})"
                    }
                    appendLine("Contoh: $sampleExamples")
                }
                if (sec.noteId.isNotBlank()) {
                    appendLine("Catatan: ${sec.noteId}")
                }
            }
            if (lesson.keyTakeaways.isNotEmpty()) {
                appendLine("\nRingkasan Cepat: ${lesson.keyTakeaways.joinToString(" | ")}")
            }
        } else if (unit != null) {
            appendLine("Catatan: Materi detail unit ini belum dimasukkan ke aplikasi, jadi bantu jelaskan topik '${unit.title}' secara umum dengan bahasa Indonesia yang jelas sesuai buku Raymond Murphy.")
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
