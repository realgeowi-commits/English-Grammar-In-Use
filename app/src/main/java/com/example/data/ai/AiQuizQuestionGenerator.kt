package com.example.data.ai

import android.util.Log
import com.example.data.seed.SampleDataProvider
import com.example.domain.model.GrammarUnit
import com.example.domain.model.LessonContent
import com.example.domain.model.QuestionType
import com.example.domain.model.QuizQuestion
import com.example.domain.model.QuizQuestionMode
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
import java.util.UUID

private const val TAG = "AiQuizGenerator"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_PHRASES = listOf(
    "unavailable", "overloaded", "high demand", "resource exhausted",
    "resource_exhausted", "quota", "rate limit", "too many requests", "deadline exceeded"
)

/**
 * Generates fresh, book-accurate English grammar & vocabulary quiz questions
 * using Firebase AI Logic (Gemini) with structured JSON schema output,
 * streaming, explicit thinkingConfig, and automatic transient failover.
 */
class AiQuizQuestionGenerator {

    private val questionItemSchema = Schema.obj(
        properties = mapOf(
            "type" to Schema.enumeration(
                values = listOf(
                    QuestionType.MULTIPLE_CHOICE.name,
                    QuestionType.FILL_IN_BLANK.name,
                    QuestionType.TRANSLATE_ID_TO_EN.name,
                    QuestionType.TRANSLATE_EN_TO_ID.name
                ),
                description = "Tipe soal kuis."
            ),
            "prompt" to Schema.string(
                description = "Teks pertanyaan atau kalimat soal (gunakan ___ untuk rumpang pada MC/FILL_IN_BLANK)."
            ),
            "hint" to Schema.string(
                description = "Petunjuk singkat dalam bahasa Indonesia tanpa membocorkan jawaban."
            ),
            "options" to Schema.array(
                items = Schema.string(),
                description = "Wajib tepat 4 pilihan jawaban unik untuk MULTIPLE_CHOICE; array kosong [] untuk tipe lain."
            ),
            "correctAnswer" to Schema.string(
                description = "Kunci jawaban utama yang tepat dan sesuai materi buku."
            ),
            "acceptedAlternatives" to Schema.array(
                items = Schema.string(),
                description = "Variasi jawaban benar yang sah (misal kontraksi/bentuk panjang atau padanan alami)."
            ),
            "explanationId" to Schema.string(
                description = "Pembahasan detail dalam bahasa Indonesia yang menjelaskan aturan grammar dan alasan kunci jawaban benar."
            ),
            "pageNumber" to Schema.string(
                description = "Referensi halaman buku (contoh: 'hlm. 2' atau 'Modul 1')."
            ),
            "vocabTags" to Schema.array(
                items = Schema.string(),
                description = "2-4 kata kunci penting bahasa Inggris dari soal."
            )
        ),
        optionalProperties = listOf("acceptedAlternatives", "vocabTags")
    )

    private val batchSchema = Schema.obj(
        properties = mapOf(
            "questions" to Schema.array(
                items = questionItemSchema,
                description = "Daftar soal kuis segar yang 100% sesuai buku, unit, dan topik."
            )
        )
    )

    private val systemInstructionContent = content {
        text(
            "Kamu adalah penyusun soal Bahasa Inggris profesional setara standar Cambridge University Press " +
                "(English Grammar in Use oleh Raymond Murphy) untuk pelajar Indonesia. " +
                "Buat soal yang 100% akurat sesuai Buku, Nomor Unit, Topik Grammar/Kosakata, dan Mode Kuis yang diminta. " +
                "Pastikan hanya ada SATU jawaban paling benar secara tata bahasa. " +
                "Untuk MULTIPLE_CHOICE, berikan tepat 4 opsi berbeda tanpa duplikat dan salah satunya harus sama persis dengan correctAnswer. " +
                "Untuk FILL_IN_BLANK, gunakan tepat satu celah '___' dan cantumkan alternatif kontraksi jika relevan (misal isn't / is not). " +
                "Untuk TRANSLATE_ID_TO_EN, prompt harus dalam bahasa Indonesia alami dan correctAnswer dalam bahasa Inggris yang menerapkan grammar unit tersebut. " +
                "Untuk TRANSLATE_EN_TO_ID, prompt harus dalam bahasa Inggris yang menerapkan grammar unit tersebut dan correctAnswer dalam bahasa Indonesia yang alami. " +
                "Selalu sertakan penjelasan detail bahasa Indonesia dan referensi halaman buku yang akurat."
        )
    }

    private fun buildConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = batchSchema
        maxOutputTokens = 8192
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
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

    suspend fun generateQuestions(
        bookId: String,
        unitNumber: Int,
        questionMode: QuizQuestionMode,
        count: Int,
        avoidPrompts: List<String> = emptyList(),
        preferFastModel: Boolean = false
    ): Result<List<QuizQuestion>> {
        val safeCount = count.coerceIn(1, 15)
        val book = SampleDataProvider.getBookById(bookId)
        val unit = SampleDataProvider.getUnitsForBook(bookId).firstOrNull { it.unitNumber == unitNumber }
        val lesson = unit?.lessonContent
        val prompt = buildPrompt(
            bookTitle = book.title,
            bookAuthor = book.author,
            unitNumber = unitNumber,
            unit = unit,
            lesson = lesson,
            questionMode = questionMode,
            count = safeCount,
            avoidPrompts = avoidPrompts
        )

        return try {
            val jsonString = if (preferFastModel) {
                withTimeout(FALLBACK_TIMEOUT_MS) {
                    val buffer = StringBuilder()
                    fallbackModel.generateContentStream(prompt).collect { chunk ->
                        buffer.append(chunk.text.orEmpty())
                    }
                    buffer.toString()
                }
            } else {
                runWithFallback { model ->
                    val buffer = StringBuilder()
                    model.generateContentStream(prompt).collect { chunk ->
                        buffer.append(chunk.text.orEmpty())
                    }
                    buffer.toString()
                }
            }

            if (jsonString.isBlank()) {
                return Result.failure(IllegalStateException("Respons soal AI kosong."))
            }

            val parsed = parseQuestions(
                rawJson = jsonString,
                bookId = bookId,
                bookReference = book.title,
                unitNumber = unitNumber,
                defaultPageRef = unit?.pageRange?.split("–")?.firstOrNull()?.trim().orEmpty()
                    .ifBlank { "hlm. ${unitNumber * 2}" },
                requestedMode = questionMode
            )

            if (parsed.isEmpty()) {
                Result.failure(IllegalStateException("Tidak ada soal valid yang berhasil dibuat AI."))
            } else {
                Result.success(parsed)
            }
        } catch (e: TimeoutCancellationException) {
            Log.w(TAG, "AI quiz generation timed out for $bookId u$unitNumber", e)
            Result.failure(e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "AI quiz generation failed for $bookId u$unitNumber", e)
            Result.failure(e)
        }
    }

    private fun buildPrompt(
        bookTitle: String,
        bookAuthor: String,
        unitNumber: Int,
        unit: GrammarUnit?,
        lesson: LessonContent?,
        questionMode: QuizQuestionMode,
        count: Int,
        avoidPrompts: List<String>
    ): String = buildString {
        appendLine("Buatkan TEPAT $count soal kuis baru yang segar, variatif, dan unik.")
        appendLine("Buku: $bookTitle ($bookAuthor)")
        appendLine("Unit: $unitNumber — ${unit?.title ?: "Unit $unitNumber"}")
        if (unit != null) {
            appendLine("Bagian/Topik: ${unit.sectionName}")
            appendLine("Rentang Halaman: ${unit.pageRange}")
        }
        val modeInstruction = when (questionMode) {
            QuizQuestionMode.ALL ->
                "Campurkan secara seimbang: MULTIPLE_CHOICE, FILL_IN_BLANK, TRANSLATE_ID_TO_EN, dan TRANSLATE_EN_TO_ID."
            QuizQuestionMode.MULTIPLE_CHOICE ->
                "SEMUA soal WAJIB bertipe MULTIPLE_CHOICE (tepat 4 pilihan jawaban unik)."
            QuizQuestionMode.FILL_IN_BLANK ->
                "SEMUA soal WAJIB bertipe FILL_IN_BLANK (satu bagian rumpang '___' yang harus diketik pengguna)."
            QuizQuestionMode.TRANSLATE_ID_TO_EN ->
                "SEMUA soal WAJIB bertipe TRANSLATE_ID_TO_EN (kalimat Indonesia -> Inggris)."
            QuizQuestionMode.TRANSLATE_EN_TO_ID ->
                "SEMUA soal WAJIB bertipe TRANSLATE_EN_TO_ID (kalimat Inggris -> Indonesia)."
        }
        appendLine("Mode Kuis: $modeInstruction")

        if (lesson != null) {
            appendLine()
            appendLine("=== RINGKASAN MATERI UNIT ===")
            appendLine("Referensi: ${lesson.pageReference}")
            appendLine("Ringkasan: ${lesson.summaryId}")
            lesson.sections.take(4).forEach { sec ->
                appendLine("[${sec.code}] ${sec.heading}: ${sec.explanationId.take(220)}")
                if (sec.formulas.isNotEmpty()) {
                    appendLine("Rumus: ${sec.formulas.joinToString(" | ")}")
                }
            }
        }

        if (avoidPrompts.isNotEmpty()) {
            appendLine()
            appendLine("JANGAN mengulangi atau menyalin kalimat soal berikut (buat konteks baru):")
            avoidPrompts.takeLast(12).forEach { p ->
                appendLine("- ${p.take(90)}")
            }
        }

        appendLine()
        appendLine("Seed variasi waktu: ${System.currentTimeMillis() % 100000}")
    }

    private fun parseQuestions(
        rawJson: String,
        bookId: String,
        bookReference: String,
        unitNumber: Int,
        defaultPageRef: String,
        requestedMode: QuizQuestionMode
    ): List<QuizQuestion> {
        val root = JSONObject(rawJson)
        val arr = root.optJSONArray("questions") ?: return emptyList()
        val result = mutableListOf<QuizQuestion>()
        val seenPrompts = mutableSetOf<String>()

        for (i in 0 until arr.length()) {
            val obj = arr.optJSONObject(i) ?: continue
            val rawType = obj.optString("type").trim()
            val parsedType = QuestionType.entries.firstOrNull { it.name == rawType }
                ?: when (requestedMode) {
                    QuizQuestionMode.MULTIPLE_CHOICE -> QuestionType.MULTIPLE_CHOICE
                    QuizQuestionMode.FILL_IN_BLANK -> QuestionType.FILL_IN_BLANK
                    QuizQuestionMode.TRANSLATE_ID_TO_EN -> QuestionType.TRANSLATE_ID_TO_EN
                    QuizQuestionMode.TRANSLATE_EN_TO_ID -> QuestionType.TRANSLATE_EN_TO_ID
                    QuizQuestionMode.ALL -> QuestionType.MULTIPLE_CHOICE
                }

            // Enforce requested mode strictly
            if (!requestedMode.matches(parsedType)) continue

            val prompt = obj.optString("prompt").trim()
            val correct = obj.optString("correctAnswer").trim()
            val explanation = obj.optString("explanationId").trim()
            if (prompt.isBlank() || correct.isBlank() || explanation.isBlank()) continue

            val normalizedPrompt = prompt.lowercase()
            if (!seenPrompts.add(normalizedPrompt)) continue

            val hint = obj.optString("hint").trim()
            val pageNumber = obj.optString("pageNumber").trim().ifBlank { defaultPageRef }

            val rawOptionsArr = obj.optJSONArray("options")
            val rawOptions = if (rawOptionsArr != null) {
                (0 until rawOptionsArr.length())
                    .map { rawOptionsArr.optString(it).trim() }
                    .filter { it.isNotBlank() }
                    .distinctBy { it.lowercase() }
            } else emptyList()

            val finalOptions = if (parsedType == QuestionType.MULTIPLE_CHOICE) {
                val ensured = if (rawOptions.any { it.equals(correct, ignoreCase = true) }) {
                    rawOptions
                } else {
                    (rawOptions.take(3) + correct)
                }
                if (ensured.size < 2) continue
                ensured.take(4).shuffled()
            } else {
                emptyList()
            }

            val altArr = obj.optJSONArray("acceptedAlternatives")
            val alternatives = if (altArr != null) {
                (0 until altArr.length())
                    .map { altArr.optString(it).trim() }
                    .filter { it.isNotBlank() && !it.equals(correct, ignoreCase = true) }
                    .distinct()
            } else emptyList()

            val tagsArr = obj.optJSONArray("vocabTags")
            val tags = if (tagsArr != null) {
                (0 until tagsArr.length())
                    .map { tagsArr.optString(it).trim() }
                    .filter { it.isNotBlank() }
                    .take(5)
            } else emptyList()

            val stableId = "ai_${bookId}_u${unitNumber}_${UUID.randomUUID().toString().replace("-", "").take(12)}"
            result.add(
                QuizQuestion(
                    id = stableId,
                    bookId = bookId,
                    unitNumber = unitNumber,
                    type = parsedType,
                    prompt = prompt,
                    hint = hint,
                    options = finalOptions,
                    correctAnswer = correct,
                    acceptedAlternatives = alternatives,
                    explanationId = explanation,
                    bookReference = bookReference,
                    pageNumber = pageNumber,
                    vocabTags = tags
                )
            )
        }
        return result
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
