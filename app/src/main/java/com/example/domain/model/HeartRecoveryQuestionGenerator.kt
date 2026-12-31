package com.example.domain.model

import com.example.data.seed.OfflineDictionary
import com.example.ui.state.HeartRecoveryQuestion
import java.util.UUID

object HeartRecoveryQuestionGenerator {

    private data class WordCandidate(
        val key: String,
        val english: String,
        val indonesian: String,
        val partOfSpeech: String,
        val contextHint: String,
        val grammarNote: String,
        val fromUserVocabBank: Boolean,
        val mastered: Boolean = false
    )

    fun buildNextQuestion(
        userVocabulary: List<VocabularyItem>,
        usedWordKeys: Set<String>,
        questionSeq: Int
    ): Pair<HeartRecoveryQuestion, Set<String>> {
        val userCandidates = userVocabulary
            .filter { it.wordOrPhrase.isNotBlank() && it.translationId.isNotBlank() }
            .map { item ->
                WordCandidate(
                    key = "user_${item.wordOrPhrase.trim().lowercase()}",
                    english = item.wordOrPhrase.trim(),
                    indonesian = item.translationId.trim(),
                    partOfSpeech = item.partOfSpeech.trim(),
                    contextHint = item.contextSentence.trim(),
                    grammarNote = item.grammarNote.trim(),
                    fromUserVocabBank = true,
                    mastered = item.mastered
                )
            }
            .distinctBy { it.key }

        val basicCandidates = OfflineDictionary.getBasicVocabEntries()
            .filter { entry ->
                val lowerWord = entry.word.trim().lowercase()
                userCandidates.none { it.english.lowercase() == lowerWord }
            }
            .map { entry ->
                WordCandidate(
                    key = "dict_${entry.word.trim().lowercase()}",
                    english = entry.word.trim().replaceFirstChar { it.uppercase() },
                    indonesian = entry.translationId.trim(),
                    partOfSpeech = entry.partOfSpeech.trim(),
                    contextHint = "",
                    grammarNote = entry.grammarNote.trim(),
                    fromUserVocabBank = false
                )
            }

        val combinedPool = (userCandidates + basicCandidates)
        val unmasteredUserUnused = userCandidates.filter { !it.mastered && it.key !in usedWordKeys }
        val anyUserUnused = userCandidates.filter { it.key !in usedWordKeys }
        val basicUnused = basicCandidates.filter { it.key !in usedWordKeys }

        val chosen: WordCandidate
        val nextUsed: Set<String>
        when {
            unmasteredUserUnused.isNotEmpty() -> {
                chosen = unmasteredUserUnused.random()
                nextUsed = usedWordKeys + chosen.key
            }
            anyUserUnused.isNotEmpty() -> {
                chosen = anyUserUnused.random()
                nextUsed = usedWordKeys + chosen.key
            }
            basicUnused.isNotEmpty() -> {
                chosen = basicUnused.random()
                nextUsed = usedWordKeys + chosen.key
            }
            else -> {
                // Recycle pool smoothly so user can keep practicing infinitely
                val recycled = (userCandidates.ifEmpty { basicCandidates }).random()
                chosen = recycled
                nextUsed = setOf(recycled.key)
            }
        }

        // Quizizz rhythm: mostly EN -> ID, every 3rd question is ID -> EN for active recall
        val isEnToId = (questionSeq % 3) != 2
        val correctText = if (isEnToId) chosen.indonesian else chosen.english
        val promptText = if (isEnToId) chosen.english else chosen.indonesian

        val distractorSource = (combinedPool.map { if (isEnToId) it.indonesian else it.english })
            .map { it.trim() }
            .filter { it.isNotBlank() && !it.equals(correctText, ignoreCase = true) }
            .distinctBy { it.lowercase() }
            .shuffled()

        val wrongOptions = distractorSource.take(3)
        val allOptions = (wrongOptions + correctText).shuffled()

        val question = HeartRecoveryQuestion(
            id = "hrq_${UUID.randomUUID().toString().replace("-", "").take(10)}",
            sourceWord = chosen.english,
            promptWord = promptText,
            isEnglishToIndonesian = isEnToId,
            partOfSpeech = chosen.partOfSpeech,
            contextHint = chosen.contextHint,
            grammarNote = chosen.grammarNote.ifBlank {
                "\"${chosen.english}\" artinya \"${chosen.indonesian}\"."
            },
            options = allOptions,
            correctAnswer = correctText,
            fromUserVocabBank = chosen.fromUserVocabBank
        )

        return question to nextUsed
    }
}
