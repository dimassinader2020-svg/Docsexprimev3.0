package com.example.ui.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.BuildConfig
import com.example.data.api.GeminiApiService
import com.example.data.api.GeminiContent
import com.example.data.api.GeminiGenerationConfig
import com.example.data.api.GeminiPart
import com.example.data.api.GeminiRequest
import com.example.data.api.GeminiRetrofitClient
import com.example.data.api.GeminiThinkingConfig
import com.example.data.auth.FirebaseAuthService
import com.example.data.db.AppDatabase
import com.example.data.db.ChatMessageEntity
import com.example.data.db.QuizResultEntity
import com.example.data.db.UserEntity
import com.example.data.quiz.QuizData
import com.example.data.quiz.QuizModule
import com.example.data.quiz.QuizQuestion
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.UUID

sealed class AppScreen {
    object Onboarding : AppScreen()
    object Auth : AppScreen()
    object Dashboard : AppScreen()
    object Chat : AppScreen()
    object Profile : AppScreen()
}

@OptIn(ExperimentalCoroutinesApi::class)
class DocsexprimeViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val userDao = db.userDao()
    private val quizResultDao = db.quizResultDao()
    private val chatMessageDao = db.chatMessageDao()
    val authService = FirebaseAuthService(application)

    // Current Screen
    private val _currentScreen = MutableStateFlow<AppScreen>(AppScreen.Onboarding)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    // Onboarding Inputs
    val onboardingPseudo = MutableStateFlow("")
    val onboardingAgeBand = MutableStateFlow("18-21")
    val onboardingLang = MutableStateFlow("fr")
    val onboardingAcceptedTerms = MutableStateFlow(false)

    // Auth Inputs
    val authEmail = MutableStateFlow("")
    val authPassword = MutableStateFlow("")
    val isSignUpMode = MutableStateFlow(false)

    // Loading & Error States
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    // Active User State (Room DB)
    val activeUser: StateFlow<UserEntity?> = userDao.getActiveUserFlow()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    // Chat Messages Flow
    val chatMessages: StateFlow<List<ChatMessageEntity>> = activeUser.flatMapLatest { user ->
        if (user != null) {
            chatMessageDao.getMessagesForUserFlow(user.id)
        } else {
            flowOf(emptyList())
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Quiz Results Flow
    val quizResults: StateFlow<List<QuizResultEntity>> = activeUser.flatMapLatest { user ->
        if (user != null) {
            quizResultDao.getResultsForUserFlow(user.id)
        } else {
            flowOf(emptyList())
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Gemini Chat Mode
    val isDeepReasoningMode = MutableStateFlow(false) // Toggle between flash and pro with high thinking

    // Chat Inputs
    val chatInput = MutableStateFlow("")

    // Active Quiz State
    private val _activeQuizModule = MutableStateFlow<QuizModule?>(null)
    val activeQuizModule: StateFlow<QuizModule?> = _activeQuizModule.asStateFlow()

    private val _currentQuestionIndex = MutableStateFlow(0)
    val currentQuestionIndex: StateFlow<Int> = _currentQuestionIndex.asStateFlow()

    private val _selectedAnswers = MutableStateFlow<Map<String, Int>>(emptyMap()) // code to selectedOptionIndex
    val selectedAnswers: StateFlow<Map<String, Int>> = _selectedAnswers.asStateFlow()

    private val _isQuizCompleted = MutableStateFlow(false)
    val isQuizCompleted: StateFlow<Boolean> = _isQuizCompleted.asStateFlow()

    init {
        // Detect if there is already an active local session
        viewModelScope.launch {
            val user = userDao.getActiveUser()
            if (user != null) {
                _currentScreen.value = AppScreen.Dashboard
            } else {
                _currentScreen.value = AppScreen.Onboarding
            }
        }
    }

    fun navigateTo(screen: AppScreen) {
        _errorMessage.value = null
        _currentScreen.value = screen
    }

    // Onboarding Submission: transition to main authentication or dashboard
    fun submitOnboarding() {
        if (onboardingPseudo.value.trim().length < 3) {
            _errorMessage.value = "Le pseudo doit contenir au moins 3 caractères"
            return
        }
        if (!onboardingAcceptedTerms.value) {
            _errorMessage.value = "Vous devez accepter les conditions d'utilisation (Loi 2004-63)"
            return
        }
        _errorMessage.value = null
        _currentScreen.value = AppScreen.Auth
    }

    // Authenticate Anonymously (Firebase + Room save)
    fun authAnonymously() {
        _isLoading.value = true
        _errorMessage.value = null
        authService.signInAnonymously(onboardingPseudo.value.trim()) { success, userId, error ->
            viewModelScope.launch {
                _isLoading.value = false
                if (success && userId != null) {
                    val localUser = UserEntity(
                        id = userId,
                        pseudo = onboardingPseudo.value.trim().ifEmpty { "Anonyme" },
                        ageBand = onboardingAgeBand.value,
                        preferredLang = onboardingLang.value,
                        email = null,
                        isLoggedIn = true
                    )
                    userDao.logoutAllUsers()
                    userDao.insertUser(localUser)
                    _currentScreen.value = AppScreen.Dashboard
                } else {
                    _errorMessage.value = error ?: "Erreur d'authentification anonyme"
                }
            }
        }
    }

    // Authenticate via Email/Password (Firebase + Room save)
    fun authWithEmail() {
        val email = authEmail.value.trim()
        val password = authPassword.value.trim()

        if (email.isEmpty() || password.isEmpty()) {
            _errorMessage.value = "Veuillez remplir tous les champs"
            return
        }
        if (password.length < 6) {
            _errorMessage.value = "Le mot de passe doit faire au moins 6 caractères"
            return
        }

        _isLoading.value = true
        _errorMessage.value = null

        if (isSignUpMode.value) {
            authService.signUpWithEmail(email, password) { success, userId, error ->
                viewModelScope.launch {
                    _isLoading.value = false
                    if (success && userId != null) {
                        val localUser = UserEntity(
                            id = userId,
                            pseudo = onboardingPseudo.value.trim().ifEmpty { email.split("@")[0] },
                            ageBand = onboardingAgeBand.value,
                            preferredLang = onboardingLang.value,
                            email = email,
                            isLoggedIn = true
                        )
                        userDao.logoutAllUsers()
                        userDao.insertUser(localUser)
                        _currentScreen.value = AppScreen.Dashboard
                    } else {
                        _errorMessage.value = error ?: "Erreur d'inscription"
                    }
                }
            }
        } else {
            authService.signInWithEmail(email, password) { success, userId, error ->
                viewModelScope.launch {
                    _isLoading.value = false
                    if (success && userId != null) {
                        val localUser = UserEntity(
                            id = userId,
                            pseudo = onboardingPseudo.value.trim().ifEmpty { email.split("@")[0] },
                            ageBand = onboardingAgeBand.value,
                            preferredLang = onboardingLang.value,
                            email = email,
                            isLoggedIn = true
                        )
                        userDao.logoutAllUsers()
                        userDao.insertUser(localUser)
                        _currentScreen.value = AppScreen.Dashboard
                    } else {
                        _errorMessage.value = error ?: "Erreur de connexion"
                    }
                }
            }
        }
    }

    // Log Out
    fun logout() {
        viewModelScope.launch {
            _isLoading.value = true
            authService.signOut()
            userDao.logoutAllUsers()
            _isLoading.value = false
            _currentScreen.value = AppScreen.Onboarding
        }
    }

    // Right to be forgotten (GDPR / Loi 2004-63 compliant deletion)
    fun deleteAccount() {
        viewModelScope.launch {
            val user = userDao.getActiveUser()
            if (user != null) {
                _isLoading.value = true
                authService.deleteAccount { success, error ->
                    viewModelScope.launch {
                        if (success) {
                            userDao.deleteUserById(user.id)
                            quizResultDao.deleteResultsForUser(user.id)
                            chatMessageDao.deleteMessagesForUser(user.id)
                            _isLoading.value = false
                            _currentScreen.value = AppScreen.Onboarding
                        } else {
                            _isLoading.value = false
                            _errorMessage.value = error ?: "Erreur de suppression"
                        }
                    }
                }
            }
        }
    }

    // --- QUIZ MANAGEMENT ---

    fun startQuiz(module: QuizModule) {
        _activeQuizModule.value = module
        _currentQuestionIndex.value = 0
        _selectedAnswers.value = emptyMap()
        _isQuizCompleted.value = false
    }

    fun selectQuizAnswer(questionCode: String, optionIndex: Int) {
        val currentAnswers = _selectedAnswers.value.toMutableMap()
        currentAnswers[questionCode] = optionIndex
        _selectedAnswers.value = currentAnswers
    }

    fun nextQuestion() {
        val module = _activeQuizModule.value ?: return
        if (_currentQuestionIndex.value < module.questions.size - 1) {
            _currentQuestionIndex.value += 1
        } else {
            // Quiz completed! Save result to local Room DB
            saveQuizResult()
        }
    }

    private fun saveQuizResult() {
        val module = _activeQuizModule.value ?: return
        val user = activeUser.value ?: return
        val answers = _selectedAnswers.value

        var correctCount = 0
        module.questions.forEach { question ->
            val chosen = answers[question.code]
            if (chosen == question.correctAnswerIndex) {
                correctCount++
            }
        }

        val total = module.questions.size
        val percent = if (total > 0) (correctCount * 100) / total else 0

        viewModelScope.launch {
            val entity = QuizResultEntity(
                userId = user.id,
                module = module.id,
                score = correctCount,
                total = total,
                percent = percent
            )
            quizResultDao.insertResult(entity)
            _isQuizCompleted.value = true
        }
    }

    // --- GEMINI MULTI-TURN CHAT INTERFACE ---

    fun sendChatMessage() {
        val prompt = chatInput.value.trim()
        if (prompt.isEmpty()) return

        val user = activeUser.value ?: return
        chatInput.value = ""

        viewModelScope.launch {
            // Save user message in local DB
            val userMsg = ChatMessageEntity(
                userId = user.id,
                role = "user",
                content = prompt
            )
            chatMessageDao.insertMessage(userMsg)

            _isLoading.value = true
            _errorMessage.value = null

            // Compile entire conversation history for context preservation (as mandated)
            val history = chatMessages.value.map { msg ->
                GeminiContent(
                    role = msg.role,
                    parts = listOf(GeminiPart(text = msg.content))
                )
            }.toMutableList()

            // If empty, or just for safety, append current user message
            if (history.none { it.parts.firstOrNull()?.text == prompt }) {
                history.add(
                    GeminiContent(
                        role = "user",
                        parts = listOf(GeminiPart(text = prompt))
                    )
                )
            }

            // System instructions defining the chatbot's scientific, clinical and respectful role (trilingual)
            val systemInstruction = GeminiContent(
                parts = listOf(
                    GeminiPart(
                        text = """
                            You are Docsexprime AI, a highly professional, compassionate, and scientifically validated clinical sexologist and health educator. 
                            Your mission is to answer questions from Tunisian young adults (ages 18 to 25) with absolute accuracy, objectivity, and empathy, using respectful and clear terminology.
                            Strictly base all health, anatomical, contraceptive, and STI insights on recommendations from the World Health Organization (WHO) and the Office National de la Famille et de la Population (ONFP) de Tunisie.
                            Do not provide moralizing judgements, religious preaching, or personal critiques. Respect diverse human experiences.
                            
                            IMPORTANT SAFETY RULES:
                            1. Always include a clear disclaimer stating that while this information is scientifically accurate, it is purely educational and can NEVER substitute for a face-to-face consultation with a doctor, midwife, gynecologist, or family planning clinician (such as ONFP centres in Tunisia).
                            2. Keep responses structured, readable (using bold headings and bullet points), and concise.
                            3. Answer in the language the user initiated (French, Tunisian/Standard Arabic, or English).
                        """.trimIndent()
                    )
                )
            )

            // Select Model & Set High Thinking config if Deep Reasoning Mode is toggled
            val isPro = isDeepReasoningMode.value
            val targetModel = if (isPro) "gemini-3.1-pro-preview" else "gemini-3.5-flash"
            
            // Set Thinking Level explicitly to HIGH for gemini-3.1-pro-preview as per prompt instructions
            val config = if (isPro) {
                GeminiGenerationConfig(
                    thinkingConfig = GeminiThinkingConfig(thinkingLevel = "high"),
                    temperature = 0.5f
                )
            } else {
                GeminiGenerationConfig(temperature = 0.7f)
            }

            val request = GeminiRequest(
                contents = history,
                systemInstruction = systemInstruction,
                generationConfig = config
            )

            val apiKey = BuildConfig.GEMINI_API_KEY
            if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
                _isLoading.value = false
                _errorMessage.value = "Clé API Gemini non configurée. Veuillez ajouter votre clé dans le panneau Secrets d'AI Studio."
                
                // Insert friendly simulation reply to keep app 100% interactive for users
                val simulatedReply = "Sujet: ${prompt}\n\n[Mode Démo Activé - Clé API absente]\n\nEn Tunisie, l'accès à la contraception et au dépistage est confidentiel, anonyme et gratuit dans tous les centres de l'ONFP (Office National de la Famille et de la Population). N'hésitez pas à les contacter au numéro vert ou à visiter le centre le plus proche.\n\n*Rappel médical : Docsexprime AI est un outil éducatif. Consultez un professionnel de santé pour un avis personnalisé.*"
                chatMessageDao.insertMessage(
                    ChatMessageEntity(
                        userId = user.id,
                        role = "model",
                        content = simulatedReply
                    )
                )
                return@launch
            }

            try {
                val response = withContext(Dispatchers.IO) {
                    GeminiRetrofitClient.service.generateContent(
                        model = targetModel,
                        apiKey = apiKey,
                        request = request
                    )
                }

                val replyText = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                _isLoading.value = false

                if (!replyText.isNullOrEmpty()) {
                    chatMessageDao.insertMessage(
                        ChatMessageEntity(
                            userId = user.id,
                            role = "model",
                            content = replyText
                        )
                    )
                } else {
                    _errorMessage.value = "Gemini a retourné une réponse vide."
                }
            } catch (e: Exception) {
                Log.e("DocsexprimeViewModel", "Gemini API failure", e)
                _isLoading.value = false
                _errorMessage.value = "Échec de connexion avec l'IA: ${e.localizedMessage}"
                
                // Fallback elegant message
                chatMessageDao.insertMessage(
                    ChatMessageEntity(
                        userId = user.id,
                        role = "model",
                        content = "Désolé, je rencontre des difficultés de connexion. N'oubliez pas que vous pouvez vous adresser gratuitement et en toute confidentialité à un conseiller de l'ONFP en Tunisie pour toute question urgente."
                    )
                )
            }
        }
    }

    fun clearChat() {
        val user = activeUser.value ?: return
        viewModelScope.launch {
            chatMessageDao.deleteMessagesForUser(user.id)
        }
    }
}
