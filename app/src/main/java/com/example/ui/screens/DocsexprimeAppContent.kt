package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.border
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.ChatMessageEntity
import com.example.data.db.QuizResultEntity
import com.example.data.db.UserEntity
import com.example.data.quiz.QuizData
import com.example.data.quiz.QuizModule
import com.example.data.quiz.QuizQuestion
import com.example.ui.theme.*
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.DocsexprimeViewModel
import kotlinx.coroutines.launch

// Simple dictionary for dynamic multilingual translations
object Dictionary {
    private val translations = mapOf(
        "fr" to mapOf(
            "title" to "Docsexprime.tn",
            "subtitle" to "L'éducation sexuelle, simplement.",
            "onboarding_title" to "Bienvenue sur Docsexprime.tn",
            "onboarding_desc" to "Une plateforme éducative gratuite, anonyme et scientifique validée par des professionnels de santé en Tunisie.",
            "choose_pseudo" to "Choisissez un pseudonyme",
            "choose_lang" to "Sélectionnez votre langue",
            "age_band" to "Votre tranche d'âge",
            "accept_terms" to "J'accepte les conditions d'utilisation et la politique de confidentialité (conforme à la loi tunisienne 2004-63).",
            "btn_start" to "Continuer",
            "auth_title" to "Authentification",
            "auth_desc" to "Pour sauvegarder vos scores de quiz en toute sécurité, connectez-vous ou continuez anonymement.",
            "email" to "Adresse Email",
            "password" to "Mot de passe",
            "btn_login" to "Se connecter",
            "btn_signup" to "Créer un compte",
            "btn_anon" to "Accès Anonyme direct",
            "switch_signup" to "Pas de compte ? S'inscrire",
            "switch_login" to "Déjà un compte ? Se connecter",
            "tab_dashboard" to "Modules",
            "tab_chat" to "Consultation IA",
            "tab_profile" to "Profil & Droits",
            "welcome" to "Bonjour",
            "keep_learning" to "Découvre nos conseils médicaux scientifiquement validés.",
            "completed_modules" to "Modules terminés",
            "average_score" to "Score moyen",
            "quiz_taken" to "Quiz réalisés",
            "modules_title" to "Les 6 Modules Pédagogiques",
            "summary_tab" to "RÉSUMÉ MÉDICAL",
            "quiz_tab" to "QUIZ DE CONNAISSANCES",
            "btn_next" to "Suivant",
            "btn_finish" to "Terminer le Quiz",
            "quiz_success" to "Quiz Terminé !",
            "quiz_congrats" to "Félicitations pour avoir complété ce module !",
            "score_label" to "Votre score :",
            "btn_back_modules" to "Retour aux modules",
            "chat_title" to "Sexologue Conseil IA",
            "chat_placeholder" to "Posez une question en toute confidentialité...",
            "chat_disclaimer" to "Rappel : Les réponses de l'IA sont purement éducatives et basées sur l'OMS/ONFP. Elles ne remplacent pas un médecin.",
            "toggle_thinking" to "Raisonnement Profond (Thinking Mode)",
            "btn_clear_chat" to "Effacer l'historique",
            "profile_title" to "Mon Espace Personnel",
            "profile_pseudo" to "Pseudonyme :",
            "profile_lang" to "Langue préférée :",
            "profile_age" to "Tranche d'âge :",
            "privacy_compliance" to "Protection de la vie privée (Loi 2004-63)",
            "privacy_desc" to "Toutes vos données sont stockées de manière cryptée et sécurisée. Conformément à la législation tunisienne, vous disposez d'un droit absolu de suppression définitive de votre compte et de tout votre historique de quiz.",
            "btn_logout" to "Se déconnecter",
            "btn_delete_all" to "Supprimer mon compte et mes données",
            "correct" to "Correct !",
            "incorrect" to "Incorrect",
            "explanation_label" to "Explication scientifique :",
            "source_label" to "Source médicale :"
        ),
        "ar" to mapOf(
            "title" to "ثقّف نفسك.تونس",
            "subtitle" to "التربية الجنسية، ببساطة.",
            "onboarding_title" to "مرحباً بكم في ثقّف نفسك.تونس",
            "onboarding_desc" to "منصة تعليمية مجانية، مجهولة الهوية وعلمية معتمدة من قبل أخصائيي الصحة في تونس.",
            "choose_pseudo" to "اختر اسماً مستعاراً",
            "choose_lang" to "اختر لغتك المفضلة",
            "age_band" to "فئتك العمرية",
            "accept_terms" to "أوافق على شروط الاستخدام وسياسة الخصوصية (طبقاً للقانون التونسي عدد 63 لسنة 2004).",
            "btn_start" to "متابعة",
            "auth_title" to "تسجيل الدخول",
            "auth_desc" to "لحفظ نتائج اختباراتك بشكل آمن، يمكنك تسجيل الدخول أو المتابعة مجهول الهوية.",
            "email" to "البريد الإلكتروني",
            "password" to "كلمة المرور",
            "btn_login" to "تسجيل الدخول",
            "btn_signup" to "إنشاء حساب",
            "btn_anon" to "المتابعة دون حساب (مجهول)",
            "switch_signup" to "ليس لديك حساب؟ التسجيل الآن",
            "switch_login" to "لديك حساب بالفعل؟ تسجيل الدخول",
            "tab_dashboard" to "المحاور",
            "tab_chat" to "استشارة ذكية",
            "tab_profile" to "ملفي الخاص",
            "welcome" to "مرحباً",
            "keep_learning" to "اكتشف نصائحنا الطبية المعتمدة علمياً.",
            "completed_modules" to "المحاور المكتملة",
            "average_score" to "معدل النقاط",
            "quiz_taken" to "الاختبارات المجراة",
            "modules_title" to "المحاور التعليمية الستة",
            "summary_tab" to "ملخص طبي",
            "quiz_tab" to "اختبار المعارف",
            "btn_next" to "التالي",
            "btn_finish" to "إنهاء الاختبار",
            "quiz_success" to "اكتمل الاختبار!",
            "quiz_congrats" to "تهانينا على إكمال هذا المحور التعليمي!",
            "score_label" to "نتيجتك:",
            "btn_back_modules" to "العودة للمحاور",
            "chat_title" to "أخصائي علاقات ذكي",
            "chat_placeholder" to "اطرح سؤالاً في كنف السرية التامة...",
            "chat_disclaimer" to "تذكير: إجابات الذكاء الاصطناعي تعليمية فقط ومبنية على توصيات منظمة الصحة العالمية والديوان الوطني للأسرة. لا تعوض الطبيب.",
            "toggle_thinking" to "تفكير معمق ومفصل (Thinking Mode)",
            "btn_clear_chat" to "مسح المحادثة",
            "profile_title" to "مساحتي الخاصة",
            "profile_pseudo" to "الاسم المستعار:",
            "profile_lang" to "اللغة المفضلة:",
            "profile_age" to "الفئة العمرية:",
            "privacy_compliance" to "حماية المعطيات الشخصية (قانون 2004-63)",
            "privacy_desc" to "جميع بياناتك مخزنة ومحمية بشكل مشفر. طبقاً للقوانين التونسية، لديك الحق الكامل والمطلق في حذف حسابك نهائياً وحذف جميع نتائج اختباراتك في أي وقت.",
            "btn_logout" to "تسجيل الخروج",
            "btn_delete_all" to "حذف حسابي وبياناتي نهائياً",
            "correct" to "إجابة صحيحة !",
            "incorrect" to "إجابة خاطئة",
            "explanation_label" to "الشرح العلمي :",
            "source_label" to "المصدر الطبي :"
        ),
        "en" to mapOf(
            "title" to "Docsexprime.tn",
            "subtitle" to "Sex education, made simple.",
            "onboarding_title" to "Welcome to Docsexprime.tn",
            "onboarding_desc" to "A free, anonymous, and scientific educational platform validated by healthcare professionals in Tunisia.",
            "choose_pseudo" to "Choose a pseudonym",
            "choose_lang" to "Select your language",
            "age_band" to "Your age group",
            "accept_terms" to "I accept the terms of use and privacy policy (compliant with Tunisian Law 2004-63).",
            "btn_start" to "Continue",
            "auth_title" to "Authentication",
            "auth_desc" to "To save your quiz scores securely, sign in or continue anonymously.",
            "email" to "Email Address",
            "password" to "Password",
            "btn_login" to "Log In",
            "btn_signup" to "Create Account",
            "btn_anon" to "Direct Anonymous Access",
            "switch_signup" to "Don't have an account? Sign Up",
            "switch_login" to "Already have an account? Log In",
            "tab_dashboard" to "Modules",
            "tab_chat" to "AI Consult",
            "tab_profile" to "Profile & Rights",
            "welcome" to "Hello",
            "keep_learning" to "Discover our scientifically validated medical guidance.",
            "completed_modules" to "Completed modules",
            "average_score" to "Average score",
            "quiz_taken" to "Quizzes taken",
            "modules_title" to "The 6 Educational Modules",
            "summary_tab" to "MEDICAL SUMMARY",
            "quiz_tab" to "KNOWLEDGE QUIZ",
            "btn_next" to "Next",
            "btn_finish" to "Finish Quiz",
            "quiz_success" to "Quiz Completed!",
            "quiz_congrats" to "Congratulations on completing this educational module!",
            "score_label" to "Your score:",
            "btn_back_modules" to "Back to modules",
            "chat_title" to "AI Sexologist Consultant",
            "chat_placeholder" to "Ask any question in total confidentiality...",
            "chat_disclaimer" to "Reminder: AI answers are purely educational, based on WHO/ONFP. They do not replace a healthcare provider.",
            "toggle_thinking" to "Deep Reasoning (Thinking Mode)",
            "btn_clear_chat" to "Clear chat thread",
            "profile_title" to "My Personal Space",
            "profile_pseudo" to "Pseudonym:",
            "profile_lang" to "Preferred language:",
            "profile_age" to "Age group:",
            "privacy_compliance" to "Privacy Protection (Law 2004-63)",
            "privacy_desc" to "All your data is securely encrypted and stored. Under Tunisian law, you have an absolute right to permanently delete your account and all quiz scores.",
            "btn_logout" to "Log Out",
            "btn_delete_all" to "Delete my account & data forever",
            "correct" to "Correct !",
            "incorrect" to "Incorrect",
            "explanation_label" to "Scientific Explanation:",
            "source_label" to "Medical Source:"
        )
    )

    fun get(lang: String, key: String): String {
        return translations[lang]?.get(key) ?: translations["fr"]?.get(key) ?: key
    }
}

@Composable
fun DocsexprimeAppContent(viewModel: DocsexprimeViewModel) {
    val screen by viewModel.currentScreen.collectAsState()
    val userLang by viewModel.onboardingLang.collectAsState()

    // Dynamically apply RTL or LTR depending on the selected preferred language (Arabic/French/English)
    val layoutDirection = if (userLang == "ar") LayoutDirection.Rtl else LayoutDirection.Ltr

    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            when (screen) {
                is AppScreen.Onboarding -> OnboardingScreen(viewModel)
                is AppScreen.Auth -> AuthScreen(viewModel)
                else -> MainNavigationContainer(viewModel)
            }
        }
    }
}

// --- ONBOARDING SCREEN ---
@Composable
fun OnboardingScreen(viewModel: DocsexprimeViewModel) {
    val pseudo by viewModel.onboardingPseudo.collectAsState()
    val ageBand by viewModel.onboardingAgeBand.collectAsState()
    val lang by viewModel.onboardingLang.collectAsState()
    val acceptedTerms by viewModel.onboardingAcceptedTerms.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        
        // Brand Clinical Header with overlapping depth
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(96.dp)
                .background(
                    Brush.radialGradient(listOf(TealLight, Color.Transparent)),
                    CircleShape
                )
        ) {
            Icon(
                imageVector = Icons.Filled.HealthAndSafety,
                contentDescription = "Clinique Logo",
                tint = TealPrimary,
                modifier = Modifier.size(56.dp)
            )
        }

        Text(
            text = Dictionary.get(lang, "onboarding_title"),
            style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold),
            color = TealPrimary,
            textAlign = TextAlign.Center
        )

        Text(
            text = Dictionary.get(lang, "onboarding_desc"),
            style = MaterialTheme.typography.bodyLarge,
            color = SlateLight,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 8.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Language selector pills
        Text(
            text = Dictionary.get(lang, "choose_lang"),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = SlateText,
            modifier = Modifier.align(Alignment.Start)
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            listOf("fr" to "Français 🇫🇷", "ar" to "العربية 🇹🇳", "en" to "English 🇬🇧").forEach { (code, label) ->
                val selected = lang == code
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(if (selected) TealPrimary else Color.White)
                        .border(
                            width = 1.5.dp,
                            color = if (selected) TealPrimary else Color(0xFFE2E8F0),
                            shape = RoundedCornerShape(16.dp)
                        )
                        .clickable { viewModel.onboardingLang.value = code }
                        .wrapContentSize(Alignment.Center)
                ) {
                    Text(
                        text = label,
                        color = if (selected) Color.White else SlateText,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                    )
                }
            }
        }

        // Pseudo Input
        Text(
            text = Dictionary.get(lang, "choose_pseudo"),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = SlateText,
            modifier = Modifier.align(Alignment.Start)
        )
        OutlinedTextField(
            value = pseudo,
            onValueChange = { viewModel.onboardingPseudo.value = it },
            placeholder = { Text("ex: tunis_jeune_2026") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = TealPrimary,
                focusedLabelColor = TealPrimary,
                unfocusedBorderColor = Color(0xFFE2E8F0),
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            )
        )

        // Age group selector pills
        Text(
            text = Dictionary.get(lang, "age_band"),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = SlateText,
            modifier = Modifier.align(Alignment.Start)
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("18-21", "22-25", "26-30", "31+").forEach { age ->
                val selected = ageBand == age
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (selected) TealPrimary else Color.White)
                        .border(
                            width = 1.5.dp,
                            color = if (selected) TealPrimary else Color(0xFFE2E8F0),
                            shape = RoundedCornerShape(14.dp)
                        )
                        .clickable { viewModel.onboardingAgeBand.value = age }
                        .wrapContentSize(Alignment.Center)
                ) {
                    Text(
                        text = age,
                        color = if (selected) Color.White else SlateText,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Terms and conditions checklist
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Checkbox(
                checked = acceptedTerms,
                onCheckedChange = { viewModel.onboardingAcceptedTerms.value = it },
                colors = CheckboxDefaults.colors(checkedColor = TealPrimary)
            )
            Text(
                text = Dictionary.get(lang, "accept_terms"),
                style = MaterialTheme.typography.bodySmall,
                color = SlateText,
                modifier = Modifier.weight(1f)
            )
        }

        if (errorMessage != null) {
            Text(
                text = errorMessage!!,
                color = ErrorRed,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        // Submit button
        Button(
            onClick = { viewModel.submitOnboarding() },
            colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                text = Dictionary.get(lang, "btn_start"),
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))
    }
}

// --- AUTHENTICATION SCREEN ---
@Composable
fun AuthScreen(viewModel: DocsexprimeViewModel) {
    val email by viewModel.authEmail.collectAsState()
    val password by viewModel.authPassword.collectAsState()
    val isSignUp by viewModel.isSignUpMode.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    val lang by viewModel.onboardingLang.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        Icon(
            imageVector = Icons.Filled.Lock,
            contentDescription = "Auth Logo",
            tint = TealPrimary,
            modifier = Modifier.size(64.dp)
        )

        Text(
            text = Dictionary.get(lang, "auth_title"),
            style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold),
            color = TealPrimary,
            textAlign = TextAlign.Center
        )

        Text(
            text = Dictionary.get(lang, "auth_desc"),
            style = MaterialTheme.typography.bodyMedium,
            color = SlateLight,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { viewModel.authEmail.value = it },
            label = { Text(Dictionary.get(lang, "email")) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = TealPrimary,
                focusedLabelColor = TealPrimary,
                unfocusedBorderColor = Color(0xFFE2E8F0),
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            )
        )

        OutlinedTextField(
            value = password,
            onValueChange = { viewModel.authPassword.value = it },
            label = { Text(Dictionary.get(lang, "password")) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = TealPrimary,
                focusedLabelColor = TealPrimary,
                unfocusedBorderColor = Color(0xFFE2E8F0),
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            )
        )

        if (errorMessage != null) {
            Text(
                text = errorMessage!!,
                color = ErrorRed,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (isLoading) {
            CircularProgressIndicator(color = TealPrimary)
        } else {
            // Main login button
            Button(
                onClick = { viewModel.authWithEmail() },
                colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(
                    text = if (isSignUp) Dictionary.get(lang, "btn_signup") else Dictionary.get(lang, "btn_login"),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            }

            // direct anonymous access button
            OutlinedButton(
                onClick = { viewModel.authAnonymously() },
                colors = ButtonDefaults.outlinedButtonColors(contentColor = TealPrimary),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, TealPrimary)
            ) {
                Text(
                    text = Dictionary.get(lang, "btn_anon"),
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                )
            }

            // Mode switch text
            TextButton(
                onClick = { viewModel.isSignUpMode.value = !isSignUp }
            ) {
                Text(
                    text = if (isSignUp) Dictionary.get(lang, "switch_login") else Dictionary.get(lang, "switch_signup"),
                    color = TealPrimary,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
    }
}

// --- DESIGN SYSTEM CUSTOM COMPONENT: HEADER ---
@Composable
fun DocsexprimeHeader(viewModel: DocsexprimeViewModel) {
    val lang by viewModel.onboardingLang.collectAsState()
    
    Surface(
        color = Color.White,
        tonalElevation = 0.dp,
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFF1F5F9)), // border-slate-100
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Left side: Logo & Title
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(TealPrimary, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "🩺", fontSize = 20.sp)
                }
                
                Row {
                    Text(
                        text = "Docsexprime",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = (-0.5).sp
                        ),
                        color = TealPrimary
                    )
                    Text(
                        text = ".tn",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = (-0.5).sp
                        ),
                        color = GoldSecondary
                    )
                }
            }
            
            // Right side: Quick Indicators/Actions (Tunisian flag and User Profile avatar indicator)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .clickable { /* Language indicator visual tap */ }
                        .padding(4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "🇹🇳", fontSize = 18.sp)
                }
                
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .clickable { viewModel.navigateTo(AppScreen.Profile) }
                        .padding(4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "👤", fontSize = 18.sp)
                }
            }
        }
    }
}

// --- DESIGN SYSTEM CUSTOM COMPONENT: BOTTOM BAR ---
@Composable
fun DocsexprimeBottomBar(activeTab: AppScreen, lang: String, onNavigate: (AppScreen) -> Unit) {
    Surface(
        color = Color.White,
        tonalElevation = 0.dp,
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding(),
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFF1F5F9))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Tab 1: Dashboard
            val tab1Selected = activeTab is AppScreen.Dashboard
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onNavigate(AppScreen.Dashboard) }
                    .padding(vertical = 8.dp, horizontal = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(width = 48.dp, height = 32.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(if (tab1Selected) TealLight else Color.Transparent),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "🏠", fontSize = 18.sp)
                    }
                    Text(
                        text = Dictionary.get(lang, "tab_dashboard"),
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = if (tab1Selected) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 10.sp,
                            letterSpacing = 0.5.sp
                        ),
                        color = if (tab1Selected) TealPrimary else SlateLight
                    )
                }
            }

            // Tab 2: AI Consult
            val tab2Selected = activeTab is AppScreen.Chat
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onNavigate(AppScreen.Chat) }
                    .padding(vertical = 8.dp, horizontal = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(width = 48.dp, height = 32.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(if (tab2Selected) TealLight else Color.Transparent),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "💬", fontSize = 18.sp)
                    }
                    Text(
                        text = Dictionary.get(lang, "tab_chat"),
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = if (tab2Selected) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 10.sp,
                            letterSpacing = 0.5.sp
                        ),
                        color = if (tab2Selected) TealPrimary else SlateLight
                    )
                }
            }

            // Tab 3: Profile
            val tab3Selected = activeTab is AppScreen.Profile
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onNavigate(AppScreen.Profile) }
                    .padding(vertical = 8.dp, horizontal = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(width = 48.dp, height = 32.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(if (tab3Selected) TealLight else Color.Transparent),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "👤", fontSize = 18.sp)
                    }
                    Text(
                        text = Dictionary.get(lang, "tab_profile"),
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = if (tab3Selected) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 10.sp,
                            letterSpacing = 0.5.sp
                        ),
                        color = if (tab3Selected) TealPrimary else SlateLight
                    )
                }
            }
        }
    }
}

// --- MAIN NAVIGATION CONTAINER ---
@Composable
fun MainNavigationContainer(viewModel: DocsexprimeViewModel) {
    val activeTab by viewModel.currentScreen.collectAsState()
    val lang by viewModel.onboardingLang.collectAsState()

    Scaffold(
        topBar = {
            DocsexprimeHeader(viewModel = viewModel)
        },
        bottomBar = {
            DocsexprimeBottomBar(
                activeTab = activeTab,
                lang = lang,
                onNavigate = { viewModel.navigateTo(it) }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundWarm)
                .padding(innerPadding)
        ) {
            when (activeTab) {
                is AppScreen.Dashboard -> DashboardTab(viewModel)
                is AppScreen.Chat -> ChatTab(viewModel)
                is AppScreen.Profile -> ProfileTab(viewModel)
                else -> DashboardTab(viewModel)
            }
        }
    }
}

// --- TAB 1: DASHBOARD ---
@Composable
fun DashboardTab(viewModel: DocsexprimeViewModel) {
    val user by viewModel.activeUser.collectAsState()
    val quizResults by viewModel.quizResults.collectAsState()
    val activeQuizModule by viewModel.activeQuizModule.collectAsState()
    val lang by viewModel.onboardingLang.collectAsState()

    if (activeQuizModule != null) {
        // Active Quiz details screen overrides standard list
        QuizDetailsScreen(viewModel, activeQuizModule!!)
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Welcome Card Hero Banner
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(28.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Brush.linearGradient(listOf(TealPrimary, TealDark)))
                            .padding(24.dp)
                    ) {
                        // Floating rotated background science emoji
                        Text(
                            text = "🧬",
                            fontSize = 110.sp,
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .offset(x = 16.dp, y = 24.dp)
                                .graphicsLayer(
                                    rotationZ = 15f,
                                    alpha = 0.12f
                                )
                        )

                        Column(
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "${Dictionary.get(lang, "welcome")} ${user?.pseudo ?: ""} 👋",
                                style = MaterialTheme.typography.headlineSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = (-0.5).sp
                                ),
                                color = Color.White
                            )
                            
                            Text(
                                text = Dictionary.get(lang, "keep_learning"),
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.85f),
                                lineHeight = 18.sp
                            )
                            
                            Spacer(modifier = Modifier.height(12.dp))

                            // Calculate progress percentage dynamically
                            val completed = quizResults.map { it.module }.distinct().size
                            val percentage = if (QuizData.modules.isNotEmpty()) (completed * 100) / QuizData.modules.size else 0

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                // Progress track
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(8.dp)
                                        .clip(CircleShape)
                                        .background(Color.White.copy(alpha = 0.2f))
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxHeight()
                                            .fillMaxWidth(fraction = percentage.toFloat() / 100f)
                                            .background(Color(0xFFFCD34D)) // Yellow accent
                                    )
                                }
                                
                                Text(
                                    text = "$percentage%",
                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                    color = Color.White
                                )
                            }
                            
                            Spacer(modifier = Modifier.height(8.dp))
                            
                            // Secure state indicator
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color.White.copy(alpha = 0.15f))
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = if (viewModel.authService.isUsingFirebaseSimulation) Icons.Filled.Shield else Icons.Filled.VerifiedUser,
                                        contentDescription = "Security Status",
                                        tint = Color.White,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = if (viewModel.authService.isUsingFirebaseSimulation) "Simulation Sécurisée Active" else "Firebase Auth Actif",
                                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                        color = Color.White
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Interactive Stats Row
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val completed = quizResults.map { it.module }.distinct().size
                    val avg = if (quizResults.isNotEmpty()) quizResults.map { it.percent }.average().toInt() else 0

                    StatCard(
                        modifier = Modifier.weight(1f),
                        icon = "📚",
                        value = "$completed/6",
                        label = Dictionary.get(lang, "completed_modules")
                    )
                    StatCard(
                        modifier = Modifier.weight(1f),
                        icon = "📊",
                        value = "$avg%",
                        label = Dictionary.get(lang, "average_score")
                    )
                    StatCard(
                        modifier = Modifier.weight(1f),
                        icon = "🏆",
                        value = "${quizResults.size}",
                        label = Dictionary.get(lang, "quiz_taken")
                    )
                }
            }

            // List Title with "Voir tout"
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp, bottom = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = Dictionary.get(lang, "modules_title"),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = SlateText
                    )
                    Text(
                        text = "Voir tout",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = TealPrimary
                        ),
                        modifier = Modifier.clickable { /* No action needed */ }
                    )
                }
            }

            // Grid elements (chunked in pairs of 2)
            val chunkedModules = QuizData.modules.chunked(2)
            items(chunkedModules) { rowModules ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowModules.forEach { module ->
                        val isCompleted = quizResults.any { it.module == module.id && it.percent >= 70 }
                        val bestScore = quizResults.filter { it.module == module.id }.maxOfOrNull { it.percent }

                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .clickable { viewModel.startQuiz(module) },
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFF1F5F9))
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                // Dynamic background for the icon container based on module colors
                                val baseColor = Color(android.graphics.Color.parseColor(module.colorHex))
                                val pastelBg = baseColor.copy(alpha = 0.1f)
                                
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .background(pastelBg, RoundedCornerShape(16.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(text = module.icon, fontSize = 24.sp)
                                }
                                
                                Spacer(modifier = Modifier.height(12.dp))
                                
                                Text(
                                    text = module.titles[lang] ?: module.titles["fr"]!!,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        lineHeight = 16.sp
                                    ),
                                    color = SlateText,
                                    textAlign = TextAlign.Center,
                                    maxLines = 1
                                )
                                
                                Spacer(modifier = Modifier.height(4.dp))
                                
                                val statusText = if (isCompleted) {
                                    "Terminé ✅"
                                } else {
                                    "${module.questions.size} Questions"
                                }
                                
                                Text(
                                    text = statusText,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontWeight = FontWeight.Medium,
                                        fontSize = 11.sp
                                    ),
                                    color = if (isCompleted) SuccessGreen else SlateLight,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                    
                    // If odd number of modules, add an empty placeholder block to balance row
                    if (rowModules.size < 2) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }

            // Tips Banner
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFCD34D).copy(alpha = 0.15f)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFCD34D).copy(alpha = 0.30f))
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(text = "💡", fontSize = 24.sp)
                        
                        val tipText = when (lang) {
                            "ar" -> "هل تعلم؟ في تونس، يقدم الديوان الوطني للأسرة والعمران البشري (ONFP) استشارات وخدمات مجانية وسرية للشباب."
                            "en" -> "Did you know? In Tunisia, the ONFP offers free, confidential consultations and services for youth."
                            else -> "Le savais-tu ? En Tunisie, l'ONFP offre des consultations gratuites et anonymes pour tous les jeunes."
                        }
                        
                        Text(
                            text = tipText,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = Color(0xFF78350F), // text-amber-900 equivalent
                                lineHeight = 18.sp,
                                fontWeight = FontWeight.Medium
                            ),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun StatCard(modifier: Modifier, icon: String, value: String, label: String) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFF1F5F9)), // border-slate-100
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp) // Flat border design looks incredibly premium
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(Color(0xFFF1F5F9), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(text = icon, fontSize = 20.sp)
            }
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = TealPrimary
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall.copy(
                    fontWeight = FontWeight.Medium,
                    fontSize = 10.sp,
                    lineHeight = 12.sp
                ),
                color = SlateLight,
                textAlign = TextAlign.Center
            )
        }
    }
}

// --- MODULE DETAILS & QUIZ SCREEN ---
@Composable
fun QuizDetailsScreen(viewModel: DocsexprimeViewModel, module: QuizModule) {
    val lang by viewModel.onboardingLang.collectAsState()
    val currentQuestionIndex by viewModel.currentQuestionIndex.collectAsState()
    val selectedAnswers by viewModel.selectedAnswers.collectAsState()
    val isQuizCompleted by viewModel.isQuizCompleted.collectAsState()

    var activeTabIdx by remember { mutableStateOf(0) } // 0: summary text, 1: interactive quiz

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Module Header Banner
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            IconButton(onClick = { viewModel.startQuiz(module); viewModel.navigateTo(AppScreen.Dashboard) }) {
                Icon(imageVector = Icons.Filled.ArrowBack, contentDescription = "Back", tint = TealPrimary)
            }
            Text(
                text = module.icon,
                fontSize = 28.sp
            )
            Text(
                text = module.titles[lang] ?: module.titles["fr"]!!,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = SlateText,
                modifier = Modifier.weight(1f)
            )
        }

        // Tab selection (Summary vs Quiz)
        TabRow(
            selectedTabIndex = activeTabIdx,
            containerColor = Color.Transparent,
            contentColor = TealPrimary
        ) {
            Tab(
                selected = activeTabIdx == 0,
                onClick = { activeTabIdx = 0 },
                text = { Text(Dictionary.get(lang, "summary_tab")) }
            )
            Tab(
                selected = activeTabIdx == 1,
                onClick = { activeTabIdx = 1 },
                text = { Text(Dictionary.get(lang, "quiz_tab")) }
            )
        }

        if (activeTabIdx == 0) {
            // Tab 0: Summary text details
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                module.summaryPoints.forEach { point ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFF1F5F9))
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = point.titles[lang] ?: point.titles["fr"]!!,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = TealPrimary
                            )
                            Text(
                                text = point.details[lang] ?: point.details["fr"]!!,
                                style = MaterialTheme.typography.bodyMedium,
                                color = SlateText,
                                lineHeight = 20.sp
                            )
                        }
                    }
                }
            }
        } else {
            // Tab 1: Quiz interaction
            if (isQuizCompleted) {
                // Final score screen
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(imageVector = Icons.Filled.Stars, contentDescription = "Done", tint = GoldSecondary, modifier = Modifier.size(72.dp))
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = Dictionary.get(lang, "quiz_success"),
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                        color = TealPrimary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = Dictionary.get(lang, "quiz_congrats"),
                        style = MaterialTheme.typography.bodyMedium,
                        color = SlateLight,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(24.dp))

                    var correctCount = 0
                    module.questions.forEach { q ->
                        if (selectedAnswers[q.code] == q.correctAnswerIndex) correctCount++
                    }

                    Text(
                        text = "${Dictionary.get(lang, "score_label")} $correctCount / ${module.questions.size}",
                        style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold),
                        color = if (correctCount >= module.questions.size - 1) SuccessGreen else WarningAmber
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    Button(
                        onClick = { viewModel.startQuiz(module); viewModel.navigateTo(AppScreen.Dashboard) },
                        colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(text = Dictionary.get(lang, "btn_back_modules"), fontWeight = FontWeight.Bold)
                    }
                }
            } else {
                // Ongoing Quiz Q&A List
                val question = module.questions.getOrNull(currentQuestionIndex)
                if (question != null) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Question progression
                        LinearProgressIndicator(
                            progress = { (currentQuestionIndex + 1).toFloat() / module.questions.size },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp)),
                            color = TealPrimary,
                            trackColor = TealLight
                        )

                        Text(
                            text = "Question ${currentQuestionIndex + 1} / ${module.questions.size}",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                            color = SlateLight
                        )

                        Text(
                            text = question.texts[lang] ?: question.texts["fr"]!!,
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                            color = SlateText
                        )

                        val currentSelection = selectedAnswers[question.code]
                        val optionsList = question.options[lang] ?: question.options["fr"]!!

                        optionsList.forEachIndexed { idx, optionText ->
                            val isSelected = currentSelection == idx
                            val isCorrectAnswer = question.correctAnswerIndex == idx
                            
                            // Instantaneous correction visual feedback if answered
                            val cardColor = when {
                                currentSelection == null -> Color.White
                                isSelected && isCorrectAnswer -> SuccessGreen.copy(alpha = 0.15f)
                                isSelected && !isCorrectAnswer -> ErrorRed.copy(alpha = 0.15f)
                                isCorrectAnswer -> SuccessGreen.copy(alpha = 0.15f)
                                else -> Color.White
                            }
                            val borderCol = when {
                                currentSelection == null -> if (isSelected) TealPrimary else Color(0xFFE2E8F0)
                                isSelected && isCorrectAnswer -> SuccessGreen
                                isSelected && !isCorrectAnswer -> ErrorRed
                                isCorrectAnswer -> SuccessGreen
                                else -> Color(0xFFE2E8F0)
                            }

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable(enabled = currentSelection == null) {
                                        viewModel.selectQuizAnswer(question.code, idx)
                                    },
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = cardColor),
                                border = androidx.compose.foundation.BorderStroke(1.5.dp, borderCol)
                            ) {
                                Row(
                                    modifier = Modifier.padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(24.dp)
                                            .clip(CircleShape)
                                            .background(if (isSelected) TealPrimary else Color(0xFFF1F5F9))
                                            .wrapContentSize(Alignment.Center)
                                    ) {
                                        Text(
                                            text = ('A'.code + idx).toChar().toString(),
                                            color = if (isSelected) Color.White else SlateText,
                                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold)
                                        )
                                    }

                                    Text(
                                        text = optionText,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = SlateText,
                                        modifier = Modifier.weight(1f)
                                    )

                                    if (currentSelection != null) {
                                        if (isCorrectAnswer) {
                                            Icon(imageVector = Icons.Filled.Check, contentDescription = "Correct", tint = SuccessGreen)
                                        } else if (isSelected) {
                                            Icon(imageVector = Icons.Filled.Close, contentDescription = "Wrong", tint = ErrorRed)
                                        }
                                    }
                                }
                            }
                        }

                        // Medical/scientific correction and explanations display upon answering
                        if (currentSelection != null) {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(containerColor = TealLight.copy(alpha = 0.35f)),
                                border = androidx.compose.foundation.BorderStroke(1.dp, TealPrimary.copy(alpha = 0.25f))
                            ) {
                                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(
                                        text = Dictionary.get(lang, "explanation_label"),
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                        color = TealPrimary
                                    )
                                    Text(
                                        text = question.explanation[lang] ?: question.explanation["fr"]!!,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = SlateText
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "${Dictionary.get(lang, "source_label")} ${question.source}",
                                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                        color = SlateLight
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            // Next question navigation trigger
                            Button(
                                onClick = { viewModel.nextQuestion() },
                                colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text(
                                    text = if (currentQuestionIndex < module.questions.size - 1) Dictionary.get(lang, "btn_next") else Dictionary.get(lang, "btn_finish"),
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// --- TAB 2: AI CONSULTATION ---
@Composable
fun ChatTab(viewModel: DocsexprimeViewModel) {
    val messages by viewModel.chatMessages.collectAsState()
    val chatInput by viewModel.chatInput.collectAsState()
    val isDeepReasoning by viewModel.isDeepReasoningMode.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    val lang by viewModel.onboardingLang.collectAsState()

    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    // Autoscroll to bottom upon new message receipt
    LaunchedEffect(messages.size, isLoading) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Clinical Header Panel
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(TealLight, CircleShape)
                    .wrapContentSize(Alignment.Center)
            ) {
                Icon(imageVector = Icons.Filled.QuestionAnswer, contentDescription = "Sexologue Chat", tint = TealPrimary)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = Dictionary.get(lang, "chat_title"),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = SlateText
                )
                Text(
                    text = "WHO & ONFP Medical Guidelines",
                    style = MaterialTheme.typography.bodySmall,
                    color = SlateLight
                )
            }
            
            // Wipe chat button
            IconButton(onClick = { viewModel.clearChat() }) {
                Icon(imageVector = Icons.Outlined.DeleteSweep, contentDescription = "Clear Chat", tint = SlateLight)
            }
        }

        // Toggle button for Deep Reasoning Mode (Thinking Pro)
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = if (isDeepReasoning) TealLight.copy(alpha = 0.35f) else Color.White),
            border = androidx.compose.foundation.BorderStroke(
                width = 1.dp,
                color = if (isDeepReasoning) TealPrimary.copy(alpha = 0.25f) else Color(0xFFF1F5F9)
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(
                        imageVector = if (isDeepReasoning) Icons.Filled.AutoAwesome else Icons.Outlined.AutoAwesome,
                        contentDescription = "Thinking Mode",
                        tint = if (isDeepReasoning) TealPrimary else SlateLight
                    )
                    Column {
                        Text(
                            text = Dictionary.get(lang, "toggle_thinking"),
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                            color = if (isDeepReasoning) TealPrimary else SlateText
                        )
                        Text(
                            text = "Model: gemini-3.1-pro-preview with HIGH Thinking",
                            style = MaterialTheme.typography.bodySmall,
                            color = SlateLight,
                            fontSize = 10.sp
                        )
                    }
                }
                Switch(
                    checked = isDeepReasoning,
                    onCheckedChange = { viewModel.isDeepReasoningMode.value = it },
                    colors = SwitchDefaults.colors(checkedThumbColor = TealPrimary, checkedTrackColor = TealLight)
                )
            }
        }

        // Chat messages display area
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (messages.isEmpty()) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 48.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(imageVector = Icons.Filled.MedicalInformation, contentDescription = "Help", tint = TealLight, modifier = Modifier.size(64.dp))
                        Text(
                            text = "Comment puis-je vous aider aujourd'hui ?",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = SlateText
                        )
                        
                        // Fast suggested prompts chips
                        val prompts = listOf(
                            "Comment fonctionne le cycle menstruel ?",
                            "Où trouver un centre de planification ONFP ?",
                            "Quels sont les symptômes des IST ?"
                        )
                        prompts.forEach { prompt ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(20.dp))
                                    .background(Color.White)
                                    .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(20.dp))
                                    .clickable { viewModel.chatInput.value = prompt; viewModel.sendChatMessage() }
                                    .padding(horizontal = 16.dp, vertical = 10.dp)
                            ) {
                                Text(text = prompt, style = MaterialTheme.typography.bodySmall, color = TealPrimary, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            items(messages) { message ->
                ChatBubble(message)
            }

            if (isLoading) {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        horizontalArrangement = Arrangement.Start,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .background(Color.White)
                                .border(1.dp, Color(0xFFF1F5F9), RoundedCornerShape(20.dp))
                                .padding(12.dp)
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp, color = TealPrimary)
                                Text(
                                    text = if (isDeepReasoning) "Docsexprime analyse en profondeur (Thinking Mode)..." else "Docsexprime formule une réponse...",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = SlateText
                                )
                            }
                        }
                    }
                }
            }
        }

        if (errorMessage != null) {
            Text(
                text = errorMessage!!,
                color = ErrorRed,
                style = MaterialTheme.typography.bodySmall,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Input bottom bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = chatInput,
                onValueChange = { viewModel.chatInput.value = it },
                placeholder = { Text(Dictionary.get(lang, "chat_placeholder")) },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(28.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = TealPrimary,
                    focusedLabelColor = TealPrimary,
                    unfocusedBorderColor = Color(0xFFE2E8F0),
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )

            FloatingActionButton(
                onClick = { viewModel.sendChatMessage() },
                containerColor = TealPrimary,
                contentColor = Color.White,
                shape = CircleShape,
                modifier = Modifier.size(52.dp)
            ) {
                Icon(imageVector = Icons.Filled.Send, contentDescription = "Send", modifier = Modifier.size(22.dp))
            }
        }

        // Medical legal warning footer block
        Text(
            text = Dictionary.get(lang, "chat_disclaimer"),
            style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp),
            color = SlateLight,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
            lineHeight = 14.sp
        )
    }
}

@Composable
fun ChatBubble(message: ChatMessageEntity) {
    val isUser = message.role == "user"
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
    ) {
        val bubbleColor = if (isUser) TealPrimary else Color.White
        val textCol = if (isUser) Color.White else SlateText
        val shape = if (isUser) {
            RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp, bottomStart = 20.dp)
        } else {
            RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp, bottomEnd = 20.dp)
        }

        Box(
            modifier = Modifier
                .widthIn(max = 290.dp)
                .clip(shape)
                .background(bubbleColor)
                .then(
                    if (!isUser) {
                        Modifier.border(1.dp, Color(0xFFF1F5F9), shape)
                    } else {
                        Modifier
                    }
                )
                .padding(14.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = message.content,
                    color = textCol,
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = 20.sp
                )
            }
        }
    }
}

// --- TAB 3: PROFILE & RIGHTS ---
@Composable
fun ProfileTab(viewModel: DocsexprimeViewModel) {
    val user by viewModel.activeUser.collectAsState()
    val quizResults by viewModel.quizResults.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val lang by viewModel.onboardingLang.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Account Profile Header Banner
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFF1F5F9))
        ) {
            Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .background(TealLight, CircleShape)
                        .wrapContentSize(Alignment.Center)
                ) {
                    Text(text = "🩺", fontSize = 36.sp)
                }

                Text(
                    text = user?.pseudo ?: "Anonyme",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = SlateText
                )

                if (user?.email != null) {
                    Text(
                        text = user!!.email!!,
                        style = MaterialTheme.typography.bodyMedium,
                        color = SlateLight
                    )
                }
            }
        }

        // Details details grid
        Text(
            text = Dictionary.get(lang, "profile_title"),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = SlateText
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFF1F5F9))
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                ProfileRow(label = Dictionary.get(lang, "profile_pseudo"), value = user?.pseudo ?: "")
                ProfileRow(label = Dictionary.get(lang, "profile_lang"), value = if (lang == "ar") "العربية" else if (lang == "en") "English" else "Français")
                ProfileRow(label = Dictionary.get(lang, "profile_age"), value = user?.ageBand ?: "")
            }
        }

        // Privacy rights legal section complying with Law 2004-63 (absolute right to forget)
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = WarningAmber.copy(alpha = 0.08f)),
            border = androidx.compose.foundation.BorderStroke(1.dp, WarningAmber.copy(alpha = 0.3f))
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(imageVector = Icons.Filled.Gavel, contentDescription = "Legal", tint = WarningAmber)
                    Text(
                        text = Dictionary.get(lang, "privacy_compliance"),
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                        color = WarningAmber
                    )
                }
                Text(
                    text = Dictionary.get(lang, "privacy_desc"),
                    style = MaterialTheme.typography.bodySmall,
                    color = SlateText,
                    lineHeight = 16.sp
                )
            }
        }

        // Action Buttons with standard sizes
        Spacer(modifier = Modifier.weight(1f))

        if (isLoading) {
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = TealPrimary)
            }
        } else {
            // Standard disconnect button
            Button(
                onClick = { viewModel.logout() },
                colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(text = Dictionary.get(lang, "btn_logout"), fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Legal right to be forgotten absolute delete account button
            Button(
                onClick = { viewModel.deleteAccount() },
                colors = ButtonDefaults.buttonColors(containerColor = ErrorRed),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(text = Dictionary.get(lang, "btn_delete_all"), fontWeight = FontWeight.Bold)
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun ProfileRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium, color = SlateLight)
        Text(text = value, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = SlateText)
    }
}
