package com.example.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.firebase.NetworkMonitor
import com.example.core.preferences.UserPreferencesDataStore
import com.example.data.local.AiChatMessageEntity
import com.example.data.local.JiaDao
import com.example.data.repository.JiaAiRepository
import com.example.domain.model.QuizExam
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface AiGenerationState {
    data object Idle : AiGenerationState
    data object Loading : AiGenerationState
    data class Streaming(val partialText: String) : AiGenerationState
    data class Error(val message: String) : AiGenerationState
}

sealed interface AiQuizGenState {
    data object Idle : AiQuizGenState
    data object Loading : AiQuizGenState
    data class Ready(val quiz: QuizExam) : AiQuizGenState
    data class Error(val message: String) : AiQuizGenState
}

class JiaAiViewModel(
    private val aiRepo: JiaAiRepository,
    private val jiaDao: JiaDao,
    private val networkMonitor: NetworkMonitor,
    private val prefs: UserPreferencesDataStore,
    private val currentUserId: String
) : ViewModel() {

    private val sessionId = "default_jia_mentor"

    val messages: StateFlow<List<AiChatMessageEntity>> = jiaDao.observeAiMessages(currentUserId, sessionId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    val isOnline: StateFlow<Boolean> = networkMonitor.isOnlineFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), networkMonitor.isCurrentlyOnline())

    val learnerLevel: StateFlow<String> = prefs.aiLearnerLevel
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), "Intermédiaire (H4 / Tech)")

    private val _genState = MutableStateFlow<AiGenerationState>(AiGenerationState.Idle)
    val genState: StateFlow<AiGenerationState> = _genState.asStateFlow()

    private val _quizGenState = MutableStateFlow<AiQuizGenState>(AiQuizGenState.Idle)
    val quizGenState: StateFlow<AiQuizGenState> = _quizGenState.asStateFlow()

    fun setLearnerLevel(level: String) {
        viewModelScope.launch { prefs.setAiLearnerLevel(level) }
    }

    fun sendMessage(prompt: String, modeLabel: String = "Professeur JIA AI") {
        val trimmed = prompt.trim()
        if (trimmed.isBlank()) return
        if (!networkMonitor.isCurrentlyOnline()) {
            _genState.value = AiGenerationState.Error(
                "Vous êtes actuellement hors connexion. JIA AI nécessite une connexion Internet active pour interroger Gemini."
            )
            return
        }

        viewModelScope.launch {
            _genState.value = AiGenerationState.Loading
            val existingHistory = messages.value.map { it.role to it.text }
            jiaDao.insertAiMessage(
                AiChatMessageEntity(
                    userId = currentUserId,
                    sessionId = sessionId,
                    role = "user",
                    text = trimmed,
                    modeLabel = modeLabel
                )
            )
            try {
                val reply = aiRepo.streamChatTurn(
                    historyPairs = existingHistory,
                    userMessage = trimmed,
                    learnerLevel = learnerLevel.value,
                    onPartialText = { partial ->
                        _genState.value = AiGenerationState.Streaming(partial)
                    }
                )
                jiaDao.insertAiMessage(
                    AiChatMessageEntity(
                        userId = currentUserId,
                        sessionId = sessionId,
                        role = "model",
                        text = reply,
                        modeLabel = modeLabel
                    )
                )
                _genState.value = AiGenerationState.Idle
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "JIA AI streaming timed out", e)
                _genState.value = AiGenerationState.Error(
                    "Le délai de réponse de JIA AI a expiré. Vérifiez votre connexion et réessayez."
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "JIA AI generation failed", e)
                _genState.value = AiGenerationState.Error(
                    e.localizedMessage ?: "Erreur lors de la communication avec JIA AI."
                )
            }
        }
    }

    fun generateAiQuiz(topic: String) {
        val trimmed = topic.trim()
        if (trimmed.isBlank()) return
        if (!networkMonitor.isCurrentlyOnline()) {
            _quizGenState.value = AiQuizGenState.Error(
                "Connexion Internet requise pour générer un quiz avec JIA AI."
            )
            return
        }
        viewModelScope.launch {
            _quizGenState.value = AiQuizGenState.Loading
            try {
                val quiz = aiRepo.generateStructuredQuiz(trimmed, learnerLevel.value)
                _quizGenState.value = AiQuizGenState.Ready(quiz)
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Quiz AI generation timed out", e)
                _quizGenState.value = AiQuizGenState.Error("Délai expiré lors de la génération du quiz IA.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Quiz AI generation failed", e)
                _quizGenState.value = AiQuizGenState.Error(
                    e.localizedMessage ?: "Impossible de générer le quiz IA."
                )
            }
        }
    }

    fun dismissQuizGen() {
        _quizGenState.value = AiQuizGenState.Idle
    }

    fun clearHistory() {
        viewModelScope.launch {
            jiaDao.clearAiSession(currentUserId, sessionId)
            _genState.value = AiGenerationState.Idle
        }
    }

    private companion object {
        const val TAG = "JiaAiVM"
    }
}
