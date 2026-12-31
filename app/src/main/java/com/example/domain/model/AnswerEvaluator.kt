package com.example.domain.model

import java.util.Locale

enum class AnswerStatus {
    EXACT_CORRECT,
    TYPO_CORRECT,
    WRONG
}

data class AnswerEvaluation(
    val status: AnswerStatus,
    val matchedTarget: String,
    val normalizedUserAnswer: String,
    val editDistance: Int = 0,
    val similarity: Float = 0f
) {
    val isCorrect: Boolean get() = status != AnswerStatus.WRONG
    val isTypoAccepted: Boolean get() = status == AnswerStatus.TYPO_CORRECT
}

/**
 * Smart answer evaluator with normalization, English contraction equivalence,
 * grammar-critical token protection, and Levenshtein fuzzy matching for light typos.
 */
object AnswerEvaluator {

    private val CONTRACTION_MAP: List<Pair<Regex, String>> = listOf(
        Regex("\\bi'm\\b") to "i am",
        Regex("\\byou're\\b") to "you are",
        Regex("\\bwe're\\b") to "we are",
        Regex("\\bthey're\\b") to "they are",
        Regex("\\bhe's\\b") to "he is",
        Regex("\\bshe's\\b") to "she is",
        Regex("\\bit's\\b") to "it is",
        Regex("\\bthat's\\b") to "that is",
        Regex("\\bthere's\\b") to "there is",
        Regex("\\bhere's\\b") to "here is",
        Regex("\\bwhat's\\b") to "what is",
        Regex("\\bwho's\\b") to "who is",
        Regex("\\bwhere's\\b") to "where is",
        Regex("\\bisn't\\b") to "is not",
        Regex("\\baren't\\b") to "are not",
        Regex("\\bwasn't\\b") to "was not",
        Regex("\\bweren't\\b") to "were not",
        Regex("\\bdon't\\b") to "do not",
        Regex("\\bdoesn't\\b") to "does not",
        Regex("\\bdidn't\\b") to "did not",
        Regex("\\bhaven't\\b") to "have not",
        Regex("\\bhasn't\\b") to "has not",
        Regex("\\bhadn't\\b") to "had not",
        Regex("\\bwon't\\b") to "will not",
        Regex("\\bwouldn't\\b") to "would not",
        Regex("\\bcan't\\b") to "cannot",
        Regex("\\bcannot\\b") to "can not",
        Regex("\\bcouldn't\\b") to "could not",
        Regex("\\bshouldn't\\b") to "should not",
        Regex("\\bi've\\b") to "i have",
        Regex("\\byou've\\b") to "you have",
        Regex("\\bwe've\\b") to "we have",
        Regex("\\bthey've\\b") to "they have",
        Regex("\\bi'll\\b") to "i will",
        Regex("\\byou'll\\b") to "you will",
        Regex("\\bhe'll\\b") to "he will",
        Regex("\\bshe'll\\b") to "she will",
        Regex("\\bwe'll\\b") to "we will",
        Regex("\\bthey'll\\b") to "they will",
        Regex("\\bi'd\\b") to "i would",
        Regex("\\b's\\b") to "is",
        Regex("\\b're\\b") to "are",
        Regex("\\b've\\b") to "have",
        Regex("\\b'm\\b") to "am"
    )

    /**
     * Short or grammar-critical tokens where a 1–2 char substitution changes the tense/agreement
     * (e.g., "is" vs "am", "do" vs "does", "was" vs "were", "has" vs "have", "for" vs "from").
     */
    private val PROTECTED_GRAMMAR_TOKENS: Set<String> = setOf(
        "am", "is", "are", "was", "were", "be", "been", "being",
        "do", "does", "did", "done",
        "have", "has", "had",
        "will", "would", "can", "could", "may", "might", "shall", "should", "must",
        "not", "no", "never",
        "i", "you", "he", "she", "it", "we", "they", "me", "him", "her", "us", "them",
        "my", "your", "his", "its", "our", "their",
        "a", "an", "the",
        "in", "on", "at", "to", "for", "since", "from", "by", "with", "ago", "yet", "already",
        "this", "that", "these", "those",
        "saya", "aku", "kamu", "anda", "dia", "kami", "kita", "mereka", "tidak", "belum", "sudah", "sedang", "telah", "bukan"
    )

    fun evaluate(question: QuizQuestion, rawUserAnswer: String): AnswerEvaluation {
        val normUser = normalizeText(rawUserAnswer)
        if (normUser.isBlank()) {
            return AnswerEvaluation(
                status = AnswerStatus.WRONG,
                matchedTarget = question.correctAnswer,
                normalizedUserAnswer = ""
            )
        }

        val candidates = (listOf(question.correctAnswer) + question.acceptedAlternatives)
            .map { it.trim() }
            .filter { it.isNotBlank() }

        // Multiple choice always requires exact selection
        if (question.type == QuestionType.MULTIPLE_CHOICE) {
            val matched = candidates.firstOrNull {
                it.lowercase(Locale.ROOT) == rawUserAnswer.trim().lowercase(Locale.ROOT)
            }
            return if (matched != null) {
                AnswerEvaluation(AnswerStatus.EXACT_CORRECT, matched, normUser, 0, 1f)
            } else {
                AnswerEvaluation(AnswerStatus.WRONG, question.correctAnswer, normUser, 0, 0f)
            }
        }

        // 1. Exact normalized match or contraction-expanded exact match
        val expandedUser = expandContractions(normUser)
        for (candidate in candidates) {
            val normCand = normalizeText(candidate)
            val expandedCand = expandContractions(normCand)
            if (normUser == normCand || expandedUser == expandedCand) {
                return AnswerEvaluation(
                    status = AnswerStatus.EXACT_CORRECT,
                    matchedTarget = candidate,
                    normalizedUserAnswer = normUser,
                    editDistance = 0,
                    similarity = 1f
                )
            }
        }

        // 2. Fuzzy typo-tolerant evaluation for typed answers (FILL_IN_BLANK & TRANSLATION)
        var bestEvaluation: AnswerEvaluation? = null
        val isSentenceMode = question.type == QuestionType.TRANSLATE_ID_TO_EN ||
            question.type == QuestionType.TRANSLATE_EN_TO_ID

        for (candidate in candidates) {
            val normCand = normalizeText(candidate)
            val expandedCand = expandContractions(normCand)

            val candidateEval = evaluateFuzzyPair(
                userExpanded = expandedUser,
                targetExpanded = expandedCand,
                displayTarget = candidate,
                normUser = normUser,
                isSentenceMode = isSentenceMode
            )
            if (candidateEval != null) {
                if (bestEvaluation == null || candidateEval.similarity > bestEvaluation.similarity) {
                    bestEvaluation = candidateEval
                }
            }
        }

        return bestEvaluation ?: AnswerEvaluation(
            status = AnswerStatus.WRONG,
            matchedTarget = question.correctAnswer,
            normalizedUserAnswer = normUser
        )
    }

    private fun evaluateFuzzyPair(
        userExpanded: String,
        targetExpanded: String,
        displayTarget: String,
        normUser: String,
        isSentenceMode: Boolean
    ): AnswerEvaluation? {
        val userTokens = userExpanded.split(" ").filter { it.isNotBlank() }
        val targetTokens = targetExpanded.split(" ").filter { it.isNotBlank() }

        if (userTokens.isEmpty() || targetTokens.isEmpty()) return null

        val maxLen = maxOf(userExpanded.length, targetExpanded.length)
        val totalDist = levenshtein(userExpanded, targetExpanded)
        val similarity = if (maxLen > 0) 1f - (totalDist.toFloat() / maxLen.toFloat()) else 0f

        // Protect against wrong auxiliary/tense/pronoun substitutions in grammar sentences
        if (userTokens.size != targetTokens.size) {
            // Only allow missing/extra word if it's a very long sentence with near-identical content
            if (!isSentenceMode || targetTokens.size < 5) return null
            if (kotlin.math.abs(userTokens.size - targetTokens.size) > 1) return null
            val allowedSentenceDist = maxOf(2, (targetExpanded.length * 0.12f).toInt())
            return if (totalDist <= allowedSentenceDist && similarity >= 0.88f) {
                // Ensure critical grammar tokens match
                val targetProtected = targetTokens.filter { it in PROTECTED_GRAMMAR_TOKENS }.toSet()
                val userProtected = userTokens.filter { it in PROTECTED_GRAMMAR_TOKENS }.toSet()
                if (targetProtected == userProtected) {
                    AnswerEvaluation(AnswerStatus.TYPO_CORRECT, displayTarget, normUser, totalDist, similarity)
                } else null
            } else null
        }

        // Same word count: inspect token by token!
        var mismatchedTokens = 0
        var totalTokenDist = 0

        for (i in targetTokens.indices) {
            val u = userTokens[i]
            val t = targetTokens[i]
            if (u == t) continue

            // Any mismatch involving a short or grammar-critical word is treated as a real grammar error, not a typo
            if (t in PROTECTED_GRAMMAR_TOKENS || t.length <= 3) {
                // Exception: swapped adjacent chars on length >= 3 like "teh" vs "the" (only for non-verb/pronoun)
                val isArticleSwap = (t == "the" && u == "teh") || (t == "and" && u == "adn")
                if (!isArticleSwap) return null
            }

            // Don't treat tense inflection changes (-ing, -ed, -s) on the exact same short stem as a light typo
            if (isLikelyTenseChange(u, t)) return null

            val d = levenshtein(u, t)
            val maxAllowedForWord = when {
                t.length <= 5 -> 1
                t.length <= 10 -> 2
                else -> 2
            }
            if (d > maxAllowedForWord) return null

            mismatchedTokens++
            totalTokenDist += d
        }

        val maxMismatchedWords = when {
            !isSentenceMode -> 1
            targetTokens.size <= 4 -> 1
            else -> 2
        }
        val maxTotalDist = when {
            !isSentenceMode -> if (targetExpanded.length >= 9) 2 else 1
            targetTokens.size <= 5 -> 2
            else -> 3
        }

        return if (mismatchedTokens in 1..maxMismatchedWords && totalTokenDist <= maxTotalDist && similarity >= 0.78f) {
            AnswerEvaluation(
                status = AnswerStatus.TYPO_CORRECT,
                matchedTarget = displayTarget,
                normalizedUserAnswer = normUser,
                editDistance = totalTokenDist,
                similarity = similarity
            )
        } else null
    }

    /**
     * Prevents marking genuine grammar errors (e.g., "work" vs "works", "work" vs "worked",
     * "go" vs "goes", "live" vs "lives") as typos.
     */
    private fun isLikelyTenseChange(userWord: String, targetWord: String): Boolean {
        if (userWord == targetWord) return false
        val suffixes = listOf("s", "es", "ed", "ing", "d")
        for (s in suffixes) {
            if (targetWord == userWord + s || userWord == targetWord + s) {
                // Only flag as tense error on verbs/short-medium words if exact suffix difference
                if (targetWord.length <= 10 && userWord.length <= 10) return true
            }
        }
        // Irregular common verb pairs
        val verbPairs = setOf(
            setOf("go", "went"), setOf("go", "gone"), setOf("went", "gone"),
            setOf("see", "saw"), setOf("saw", "seen"), setOf("see", "seen"),
            setOf("do", "did"), setOf("did", "done"),
            setOf("buy", "bought"), setOf("eat", "ate"), setOf("ate", "eaten"),
            setOf("write", "wrote"), setOf("take", "took"), setOf("come", "came"),
            setOf("know", "knew"), setOf("make", "made"), setOf("give", "gave"),
            setOf("find", "found"), setOf("tell", "told"), setOf("get", "got"),
            setOf("run", "ran"), setOf("sit", "sat"), setOf("win", "won"),
            setOf("sleep", "slept"), setOf("feel", "felt"), setOf("leave", "left"),
            setOf("meet", "met"), setOf("read", "reads"), setOf("speak", "spoke"),
            setOf("drink", "drank"), setOf("swim", "swam"), setOf("drive", "drove")
        )
        return setOf(userWord, targetWord) in verbPairs
    }

    fun normalizeText(input: String): String {
        return input
            .trim()
            .lowercase(Locale.ROOT)
            .replace('’', '\'')
            .replace('‘', '\'')
            .replace('“', '"')
            .replace('”', '"')
            .replace(Regex("[.,!?;:\"]+"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    private fun expandContractions(normalized: String): String {
        var result = normalized
        for ((pattern, replacement) in CONTRACTION_MAP) {
            result = result.replace(pattern, replacement)
        }
        return result.replace(Regex("\\s+"), " ").trim()
    }

    fun levenshtein(a: String, b: String): Int {
        if (a == b) return 0
        if (a.isEmpty()) return b.length
        if (b.isEmpty()) return a.length

        var prev = IntArray(b.length + 1) { it }
        var curr = IntArray(b.length + 1)

        for (i in a.indices) {
            curr[0] = i + 1
            for (j in b.indices) {
                val cost = if (a[i] == b[j]) 0 else 1
                curr[j + 1] = minOf(
                    curr[j] + 1,
                    prev[j + 1] + 1,
                    prev[j] + cost
                )
            }
            val tmp = prev
            prev = curr
            curr = tmp
        }
        return prev[b.length]
    }
}
