package com.example.data.export

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import com.example.domain.model.QuizAttempt
import com.example.domain.model.VocabSource
import com.example.domain.model.VocabularyItem
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class ExportFormat(val extension: String, val mimeType: String, val label: String) {
    CSV("csv", "text/csv", "CSV (Google Sheets / Excel)"),
    HTML("html", "text/html", "HTML (Google Docs / Cetak)")
}

object ExportHelper {

    private fun csvCell(value: String): String {
        val escaped = value.replace("\"", "\"\"")
        return "\"$escaped\""
    }

    private fun htmlEsc(value: String): String =
        value.replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")

    private fun formatDate(millis: Long): String =
        SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.forLanguageTag("id-ID")).format(Date(millis))

    fun buildQuizCsv(attempt: QuizAttempt): String {
        val sb = StringBuilder()
        // UTF-8 BOM ensures Indonesian characters open cleanly in Google Sheets & Excel
        sb.append('\uFEFF')
        sb.appendLine("No,Pertanyaan,Jawaban Pengguna,Jawaban Benar,Status,Penjelasan Detail,Referensi Buku,Nomor Halaman")
        attempt.answers.forEachIndexed { idx, a ->
            val status = if (a.isCorrect) "Benar" else "Salah"
            sb.appendLine(
                listOf(
                    (idx + 1).toString(),
                    csvCell(a.prompt),
                    csvCell(a.userAnswer.ifBlank { "(Kosong)" }),
                    csvCell(a.correctAnswer),
                    csvCell(status),
                    csvCell(a.explanation),
                    csvCell(a.bookReference),
                    csvCell(a.pageNumber)
                ).joinToString(",")
            )
        }
        return sb.toString()
    }

    fun buildQuizHtml(attempt: QuizAttempt): String {
        val rows = attempt.answers.mapIndexed { idx, a ->
            val badgeBg = if (a.isCorrect) "#DCFCE7" else "#FEE2E2"
            val badgeFg = if (a.isCorrect) "#166534" else "#991B1B"
            val statusText = if (a.isCorrect) "Benar" else "Salah"
            """
            <tr>
              <td style="text-align:center;font-weight:600;">${idx + 1}</td>
              <td>${htmlEsc(a.prompt)}</td>
              <td>${htmlEsc(a.userAnswer.ifBlank { "(Kosong)" })}</td>
              <td style="font-weight:600;color:#15803D;">${htmlEsc(a.correctAnswer)}</td>
              <td style="text-align:center;">
                <span style="background:$badgeBg;color:$badgeFg;padding:4px 10px;border-radius:12px;font-weight:600;font-size:12px;">$statusText</span>
              </td>
              <td>${htmlEsc(a.explanation)}</td>
              <td>${htmlEsc(a.bookReference)}<br><small style="color:#475569;">${htmlEsc(a.pageNumber)}</small></td>
            </tr>
            """.trimIndent()
        }.joinToString("\n")

        return """
        <!DOCTYPE html>
        <html lang="id">
        <head>
          <meta charset="UTF-8" />
          <title>Laporan Hasil Kuis - ${htmlEsc(attempt.unitTitle)}</title>
          <style>
            body { font-family: Arial, sans-serif; color: #0F172A; margin: 28px; background: #F8FAFC; }
            .card { background: #FFFFFF; border-radius: 14px; padding: 22px; margin-bottom: 18px; border: 1px solid #E2E8F0; }
            h1 { margin: 0 0 6px 0; color: #1A6CF0; font-size: 22px; }
            .meta { color: #475569; font-size: 13px; margin: 2px 0; }
            .summary { display: flex; gap: 16px; margin-top: 14px; flex-wrap: wrap; }
            .stat { background: #EFF6FF; padding: 10px 16px; border-radius: 10px; }
            .stat b { display: block; font-size: 20px; color: #1A6CF0; }
            table { width: 100%; border-collapse: collapse; background: #FFFFFF; font-size: 13px; }
            th, td { border: 1px solid #CBD5E1; padding: 10px; vertical-align: top; text-align: left; }
            th { background: #1A6CF0; color: #FFFFFF; font-weight: 600; }
            tr:nth-child(even) { background: #F8FAFC; }
          </style>
        </head>
        <body>
          <div class="card">
            <h1>English Grammar Learn — Laporan Hasil Kuis</h1>
            <p class="meta"><strong>Buku:</strong> ${htmlEsc(attempt.bookTitle)}</p>
            <p class="meta"><strong>Materi:</strong> ${if (attempt.unitNumber > 0) "Unit ${attempt.unitNumber}: " else ""}${htmlEsc(attempt.unitTitle)}</p>
            <p class="meta"><strong>Waktu:</strong> ${formatDate(attempt.createdAtMillis)}</p>
            <div class="summary">
              <div class="stat"><b>${attempt.scorePercent}%</b>Skor Akhir</div>
              <div class="stat"><b>${attempt.correctCount}/${attempt.totalQuestions}</b>Jawaban Benar</div>
              <div class="stat"><b>${attempt.durationSeconds} dtk</b>Durasi</div>
            </div>
          </div>
          <table>
            <thead>
              <tr>
                <th>No</th>
                <th>Pertanyaan</th>
                <th>Jawaban Anda</th>
                <th>Jawaban Benar</th>
                <th>Status</th>
                <th>Penjelasan Detail</th>
                <th>Referensi &amp; Halaman</th>
              </tr>
            </thead>
            <tbody>
              $rows
            </tbody>
          </table>
        </body>
        </html>
        """.trimIndent()
    }

    fun buildVocabCsv(items: List<VocabularyItem>): String {
        val sb = StringBuilder()
        sb.append('\uFEFF')
        sb.appendLine("No,Kata / Kalimat Inggris,Terjemahan Indonesia,Kelas Kata,Contoh Kalimat,Catatan Grammar,Buku Asal,Unit,Sumber Terjemahan,Status Hafalan")
        items.forEachIndexed { idx, v ->
            val sourceLabel = when (v.source) {
                VocabSource.OFFLINE_DICT -> "Kamus Offline"
                VocabSource.AI_CONTEXT -> "AI Kontekstual"
                VocabSource.USER -> "Manual"
            }
            sb.appendLine(
                listOf(
                    (idx + 1).toString(),
                    csvCell(v.wordOrPhrase),
                    csvCell(v.translationId),
                    csvCell(v.partOfSpeech),
                    csvCell(v.contextSentence),
                    csvCell(v.grammarNote),
                    csvCell(v.bookTitle),
                    if (v.unitNumber > 0) "Unit ${v.unitNumber}" else "-",
                    csvCell(sourceLabel),
                    if (v.mastered) "Dikuasai" else "Sedang Dihafal"
                ).joinToString(",")
            )
        }
        return sb.toString()
    }

    fun buildVocabHtml(items: List<VocabularyItem>): String {
        val rows = items.mapIndexed { idx, v ->
            val statusBg = if (v.mastered) "#DCFCE7" else "#FEF3C7"
            val statusFg = if (v.mastered) "#166534" else "#92400E"
            val statusText = if (v.mastered) "Dikuasai" else "Belajar"
            """
            <tr>
              <td style="text-align:center;">${idx + 1}</td>
              <td style="font-weight:600;color:#1E3A8A;">${htmlEsc(v.wordOrPhrase)}</td>
              <td>${htmlEsc(v.translationId)}</td>
              <td>${htmlEsc(v.partOfSpeech)}</td>
              <td>${htmlEsc(v.contextSentence)}</td>
              <td>${htmlEsc(v.grammarNote)}</td>
              <td>${htmlEsc(v.bookTitle)}${if (v.unitNumber > 0) "<br><small>Unit ${v.unitNumber}</small>" else ""}</td>
              <td style="text-align:center;">
                <span style="background:$statusBg;color:$statusFg;padding:3px 10px;border-radius:12px;font-size:12px;font-weight:600;">$statusText</span>
              </td>
            </tr>
            """.trimIndent()
        }.joinToString("\n")

        return """
        <!DOCTYPE html>
        <html lang="id">
        <head>
          <meta charset="UTF-8" />
          <title>Vocabulary Bank - English Grammar Learn</title>
          <style>
            body { font-family: Arial, sans-serif; color: #0F172A; margin: 28px; background: #F8FAFC; }
            h1 { margin: 0 0 6px 0; color: #00A896; font-size: 22px; }
            .meta { color: #475569; font-size: 13px; margin-bottom: 16px; }
            table { width: 100%; border-collapse: collapse; background: #FFFFFF; font-size: 13px; }
            th, td { border: 1px solid #CBD5E1; padding: 10px; vertical-align: top; text-align: left; }
            th { background: #00A896; color: #FFFFFF; font-weight: 600; }
            tr:nth-child(even) { background: #F0FDFA; }
          </style>
        </head>
        <body>
          <h1>Vocabulary Bank — English Grammar Learn</h1>
          <p class="meta">Diekspor pada ${formatDate(System.currentTimeMillis())} • Total ${items.size} kata/kalimat tersimpan</p>
          <table>
            <thead>
              <tr>
                <th>No</th>
                <th>Kata / Kalimat</th>
                <th>Terjemahan</th>
                <th>Kelas Kata</th>
                <th>Kalimat Konteks</th>
                <th>Catatan Grammar</th>
                <th>Buku &amp; Unit</th>
                <th>Status</th>
              </tr>
            </thead>
            <tbody>
              $rows
            </tbody>
          </table>
        </body>
        </html>
        """.trimIndent()
    }

    fun shareExportedFile(
        context: Context,
        fileName: String,
        content: String,
        format: ExportFormat
    ) {
        val exportsDir = File(context.cacheDir, "exports").apply { mkdirs() }
        val file = File(exportsDir, fileName)
        file.writeText(content, Charsets.UTF_8)

        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = format.mimeType
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, fileName)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(shareIntent, "Bagikan ke Google Drive / Docs / Sheets"))
    }
}
