package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        UnitProgressEntity::class,
        QuizAttemptEntity::class,
        VocabularyEntity::class,
        CachedQuizQuestionEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun unitProgressDao(): UnitProgressDao
    abstract fun quizAttemptDao(): QuizAttemptDao
    abstract fun vocabularyDao(): VocabularyDao
    abstract fun cachedQuizQuestionDao(): CachedQuizQuestionDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `cached_quiz_questions` (
                        `id` TEXT NOT NULL,
                        `bookId` TEXT NOT NULL,
                        `unitNumber` INTEGER NOT NULL,
                        `type` TEXT NOT NULL,
                        `prompt` TEXT NOT NULL,
                        `hint` TEXT NOT NULL,
                        `optionsJson` TEXT NOT NULL,
                        `correctAnswer` TEXT NOT NULL,
                        `acceptedAlternativesJson` TEXT NOT NULL,
                        `explanationId` TEXT NOT NULL,
                        `bookReference` TEXT NOT NULL,
                        `pageNumber` TEXT NOT NULL,
                        `vocabTagsJson` TEXT NOT NULL,
                        `source` TEXT NOT NULL,
                        `createdAtMillis` INTEGER NOT NULL,
                        PRIMARY KEY(`id`)
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_cached_quiz_questions_book_unit` ON `cached_quiz_questions` (`bookId`, `unitNumber`)"
                )
            }
        }

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "english_grammar_learn.db"
                )
                    .addMigrations(MIGRATION_1_2)
                    .build()
                    .also { INSTANCE = it }
            }
    }
}
