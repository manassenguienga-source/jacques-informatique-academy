package com.example.data.repository

import android.util.Log
import com.example.domain.model.CourseLevel
import com.example.domain.model.Department
import com.example.domain.model.QuestionType
import com.example.domain.model.QuizExam
import com.example.domain.model.QuizQuestion
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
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

private const val TAG = "JiaAiRepository"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

class JiaAiRepository {

    private fun buildSystemInstruction(): Content = content {
        text(
            """
            Tu es JIA AI, le professeur virtuel officiel de Jacques Informatique Academy (JIA).
            Tu es un expert en :
            - Maintenance informatique matérielle et logicielle, diagnostic de pannes
            - Systèmes d'exploitation Windows 10/11 et Linux (Ubuntu, Zorin OS, Mint, Kali)
            - Réseaux informatiques (modèles OSI/TCP-IP, IPv4/IPv6, sous-réseaux CIDR, VLAN, routage, Cisco Packet Tracer, câblage RJ45 T568A/T568B)
            - Programmation (Algorithmique, Langage C, Python, HTML/CSS/JS, Android Kotlin & Jetpack Compose)
            - Séries techniques scolaires H3, H4 et H5 (Congo-Brazzaville) : tu aides sur les notions sans jamais prétendre inventer un arrêté officiel
            - Cybersécurité défensive et tests d'intrusion autorisés en laboratoire contrôlé uniquement.

            Règles pédagogiques :
            1. Réponds toujours en français clair, structuré, pédagogique et précis.
            2. Adapte ton niveau d'explication au profil indiqué par l'apprenant (Débutant H3, Intermédiaire H4, Avancé H5, Technicien/Pro).
            3. Donne des exemples concrets, des commandes exactes et des avertissements de sécurité avant toute manipulation risquée (BIOS, partitionnement, rm -rf, réseau).
            4. En cybersécurité, ne fournis jamais d'instructions pour attaquer des systèmes réels sans autorisation.
            """.trimIndent()
        )
    }

    private fun createChatModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            },
            systemInstruction = buildSystemInstruction()
        )

    private val primaryChatModel by lazy {
        createChatModel(modelName = "gemini-4-hydrogen", level = ThinkingLevel.LOW)
    }

    private val fallbackChatModel by lazy {
        createChatModel(modelName = "gemini-3.5-flash-lite", level = ThinkingLevel.MINIMAL)
    }

    private val quizSchema by lazy {
        Schema.obj(
            properties = mapOf(
                "title" to Schema.string(description = "Titre du quiz pédagogique en français"),
                "questions" to Schema.array(
                    description = "Liste de 4 questions QCM pédagogiques",
                    items = Schema.obj(
                        properties = mapOf(
                            "prompt" to Schema.string(description = "Énoncé clair de la question"),
                            "options" to Schema.array(
                                items = Schema.string(),
                                description = "Exactement 4 choix de réponse"
                            ),
                            "correctIndex" to Schema.integer(description = "Index 0 à 3 de la bonne réponse"),
                            "explanation" to Schema.string(description = "Explication détaillée de la bonne réponse"),
                            "topicTag" to Schema.string(description = "Thème technique court")
                        )
                    )
                )
            )
        )
    }

    private fun quizGenerationConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = quizSchema
        maxOutputTokens = 4096
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val primaryQuizModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = quizGenerationConfig(ThinkingLevel.LOW),
            systemInstruction = buildSystemInstruction()
        )
    }

    private val fallbackQuizModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = quizGenerationConfig(ThinkingLevel.MINIMAL),
            systemInstruction = buildSystemInstruction()
        )
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) return true
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel = primaryChatModel,
        fallback: GenerativeModel = fallbackChatModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) throw e
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    suspend fun streamChatTurn(
        historyPairs: List<Pair<String, String>>,
        userMessage: String,
        learnerLevel: String,
        onPartialText: (String) -> Unit
    ): String {
        val sdkHistory = historyPairs.takeLast(12).map { (role, msg) ->
            content(role = role) { text(msg) }
        }
        val contextualPrompt = "[Niveau de l'apprenant : $learnerLevel]\n$userMessage"
        return runWithFallback(primaryChatModel, fallbackChatModel) { model ->
            val chat = model.startChat(history = sdkHistory)
            val buffer = StringBuilder()
            chat.sendMessageStream(contextualPrompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                    onPartialText(buffer.toString())
                }
            }
            buffer.toString().also { finalText ->
                if (finalText.isBlank()) {
                    error("Le modèle JIA AI a retourné une réponse vide.")
                }
            }
        }
    }

    suspend fun generateStructuredQuiz(
        topic: String,
        learnerLevel: String
    ): QuizExam {
        val prompt = """
            Génère un quiz de 4 questions QCM (4 choix chacune) en français sur le sujet : "$topic".
            Adapte la difficulté au niveau : "$learnerLevel".
            Assure-toi que correctIndex est compris entre 0 et 3 et que l'explication est pédagogique.
        """.trimIndent()

        val jsonString = runWithFallback(primaryQuizModel, fallbackQuizModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (jsonString.isBlank()) {
            error("Le générateur de quiz JIA AI a retourné un JSON vide.")
        }

        val root = JSONObject(jsonString)
        val quizTitle = root.optString("title", "Quiz IA : $topic")
        val qArray = root.getJSONArray("questions")
        val parsedQuestions = mutableListOf<QuizQuestion>()
        for (i in 0 until qArray.length()) {
            val qObj = qArray.getJSONObject(i)
            val optsArray = qObj.getJSONArray("options")
            val options = (0 until optsArray.length()).map { optsArray.getString(it) }
            val safeCorrect = qObj.optInt("correctIndex", 0).coerceIn(0, (options.size - 1).coerceAtLeast(0))
            parsedQuestions.add(
                QuizQuestion(
                    id = "ai_q_${i}_${UUID.randomUUID().toString().take(6)}",
                    type = QuestionType.QCM,
                    prompt = qObj.getString("prompt"),
                    options = options,
                    correctOptionIndex = safeCorrect,
                    explanation = qObj.optString("explanation", ""),
                    topicTag = qObj.optString("topicTag", topic)
                )
            )
        }

        return QuizExam(
            id = "ai_quiz_${UUID.randomUUID().toString().take(8)}",
            title = quizTitle,
            department = Department.PROGRAMMATION,
            level = CourseLevel.INTERMEDIAIRE,
            timeLimitMinutes = 10,
            isCertificationPrep = false,
            questions = parsedQuestions
        )
    }
}
