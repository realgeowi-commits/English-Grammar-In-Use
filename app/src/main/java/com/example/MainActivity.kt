package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.data.ai.GrammarTutorAiService
import com.example.data.ai.HybridTranslationService
import com.example.data.firebase.configureAppCheck
import com.example.data.local.AppDatabase
import com.example.data.local.PreferencesManager
import com.example.data.remote.FirestoreRepository
import com.example.data.reminder.DailyReminderScheduler
import com.example.data.repository.LearningRepository
import com.example.ui.AppRoot
import com.example.ui.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Configure Firebase App Check with launch intent before any UI, ViewModels, or Firebase calls.
        configureAppCheck(this, intent)

        // Prepare notification channel for daily study reminders.
        DailyReminderScheduler.ensureNotificationChannel(this)

        enableEdgeToEdge()

        val appContext = applicationContext
        val database = AppDatabase.getInstance(appContext)
        val prefs = PreferencesManager(appContext)
        val firestore = FirestoreRepository(appContext)
        val repository = LearningRepository(database, prefs, firestore)
        val translationService = HybridTranslationService()
        val tutorAiService = GrammarTutorAiService()

        setContent {
            val mainViewModel: MainViewModel = viewModel(
                factory = viewModelFactory {
                    initializer {
                        MainViewModel(appContext, repository, translationService, tutorAiService)
                    }
                }
            )
            AppRoot(viewModel = mainViewModel)
        }
    }
}
