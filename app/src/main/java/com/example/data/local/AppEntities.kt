package com.example.data.local

import androidx.room.Dao
import androidx.room.Entity
import androidx.room.Index
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "unit_progress")
data class UnitProgressEntity(
    @PrimaryKey val docId: String,
    val bookId: String,
    val unitNumber: Int,
    val bestScore: Int,
    val lastScore: Int,
    val attemptsCount: Int,
    val totalQuestions: Int,
    val mastered: Boolean,
    val lastAttemptMillis: Long
)

@Entity(tableName = "quiz_attempts")
data class QuizAttemptEntity(
    @PrimaryKey val id: String,
    val bookId: String,
    val bookTitle: String,
    val unitNumber: Int,
    val unitTitle: String,
    val mode: String,
    val scorePercent: Int,
    val correctCount: Int,
    val totalQuestions: Int,
    val durationSeconds: Int,
    val answersJson: String,
    val createdAtMillis: Long
)

@Entity(tableName = "vocabulary_items")
data class VocabularyEntity(
    @PrimaryKey val id: String,
    val wordOrPhrase: String,
    val translationId: String,
    val contextSentence: String,
    val grammarNote: String,
    val partOfSpeech: String,
    val bookId: String,
    val bookTitle: String,
    val unitNumber: Int,
    val source: String,
    val mastered: Boolean,
    val correctStreak: Int,
    val createdAtMillis: Long
)

@Dao
interface UnitProgressDao {
    @Query("SELECT * FROM unit_progress ORDER BY bookId ASC, unitNumber ASC")
    fun observeAll(): Flow<List<UnitProgressEntity>>

    @Query("SELECT * FROM unit_progress")
    suspend fun getAllSnapshot(): List<UnitProgressEntity>

    @Query("SELECT * FROM unit_progress WHERE docId = :docId LIMIT 1")
    suspend fun getById(docId: String): UnitProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: UnitProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<UnitProgressEntity>)

    @Query("DELETE FROM unit_progress")
    suspend fun clearAll()
}

@Dao
interface QuizAttemptDao {
    @Query("SELECT * FROM quiz_attempts ORDER BY createdAtMillis DESC")
    fun observeAll(): Flow<List<QuizAttemptEntity>>

    @Query("SELECT * FROM quiz_attempts ORDER BY createdAtMillis DESC")
    suspend fun getAllSnapshot(): List<QuizAttemptEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(attempt: QuizAttemptEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(attempts: List<QuizAttemptEntity>)

    @Query("DELETE FROM quiz_attempts WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("DELETE FROM quiz_attempts")
    suspend fun clearAll()
}

@Dao
interface VocabularyDao {
    @Query("SELECT * FROM vocabulary_items ORDER BY createdAtMillis DESC")
    fun observeAll(): Flow<List<VocabularyEntity>>

    @Query("SELECT * FROM vocabulary_items ORDER BY createdAtMillis DESC")
    suspend fun getAllSnapshot(): List<VocabularyEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: VocabularyEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<VocabularyEntity>)

    @Query("UPDATE vocabulary_items SET mastered = :mastered WHERE id = :id")
    suspend fun updateMastered(id: String, mastered: Boolean)

    @Query("UPDATE vocabulary_items SET correctStreak = :streak, mastered = :mastered WHERE id = :id")
    suspend fun updateStreak(id: String, streak: Int, mastered: Boolean)

    @Query("DELETE FROM vocabulary_items WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("DELETE FROM vocabulary_items")
    suspend fun clearAll()
}

@Entity(
    tableName = "cached_quiz_questions",
    indices = [Index(value = ["bookId", "unitNumber"], name = "index_cached_quiz_questions_book_unit")]
)
data class CachedQuizQuestionEntity(
    @PrimaryKey val id: String,
    val bookId: String,
    val unitNumber: Int,
    val type: String,
    val prompt: String,
    val hint: String,
    val optionsJson: String,
    val correctAnswer: String,
    val acceptedAlternativesJson: String,
    val explanationId: String,
    val bookReference: String,
    val pageNumber: String,
    val vocabTagsJson: String,
    val source: String = "AI_GEMINI",
    val createdAtMillis: Long = System.currentTimeMillis()
)

@Dao
interface CachedQuizQuestionDao {
    @Query("SELECT * FROM cached_quiz_questions WHERE bookId = :bookId AND unitNumber = :unitNumber ORDER BY createdAtMillis DESC")
    suspend fun getForUnit(bookId: String, unitNumber: Int): List<CachedQuizQuestionEntity>

    @Query("SELECT * FROM cached_quiz_questions WHERE bookId = :bookId AND unitNumber = :unitNumber ORDER BY createdAtMillis DESC")
    fun observeForUnit(bookId: String, unitNumber: Int): Flow<List<CachedQuizQuestionEntity>>

    @Query("SELECT * FROM cached_quiz_questions WHERE bookId = :bookId AND unitNumber = :unitNumber AND type = :type ORDER BY createdAtMillis DESC")
    suspend fun getForUnitAndType(bookId: String, unitNumber: Int, type: String): List<CachedQuizQuestionEntity>

    @Query("SELECT COUNT(*) FROM cached_quiz_questions WHERE bookId = :bookId AND unitNumber = :unitNumber")
    suspend fun countForUnit(bookId: String, unitNumber: Int): Int

    @Query("SELECT bookId, unitNumber, COUNT(*) as count FROM cached_quiz_questions GROUP BY bookId, unitNumber")
    fun observeCountsByUnit(): Flow<List<UnitQuestionCountRow>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(items: List<CachedQuizQuestionEntity>)

    @Query("DELETE FROM cached_quiz_questions WHERE bookId = :bookId AND unitNumber = :unitNumber AND id NOT IN (SELECT id FROM cached_quiz_questions WHERE bookId = :bookId AND unitNumber = :unitNumber ORDER BY createdAtMillis DESC LIMIT :keepLimit)")
    suspend fun trimOldForUnit(bookId: String, unitNumber: Int, keepLimit: Int = 120)
}

data class UnitQuestionCountRow(
    val bookId: String,
    val unitNumber: Int,
    val count: Int
)

