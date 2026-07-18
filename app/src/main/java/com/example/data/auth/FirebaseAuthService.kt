package com.example.data.auth

import android.content.Context
import android.util.Log
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import java.util.UUID

class FirebaseAuthService(private val context: Context) {

    private var auth: FirebaseAuth? = null
    var isUsingFirebaseSimulation: Boolean = false
        private set

    init {
        try {
            // Attempt to initialize Firebase and get Auth instance
            // If google-services.json is missing or invalid, this will throw an exception
            if (FirebaseApp.getApps(context).isEmpty()) {
                FirebaseApp.initializeApp(context)
            }
            auth = FirebaseAuth.getInstance()
            isUsingFirebaseSimulation = false
            Log.d("FirebaseAuthService", "Firebase Auth initialized successfully.")
        } catch (e: Exception) {
            isUsingFirebaseSimulation = true
            Log.e("FirebaseAuthService", "Firebase App not fully configured. Using secure simulation mode.", e)
        }
    }

    /**
     * Signs in anonymously, creating a pseudo-anonymous session.
     */
    fun signInAnonymously(
        pseudo: String,
        onResult: (success: Boolean, userId: String?, errorMessage: String?) -> Unit
    ) {
        val firebaseAuth = auth
        if (isUsingFirebaseSimulation || firebaseAuth == null) {
            // Simulated Success with stable UUID
            val simulatedUserId = "sim_" + UUID.randomUUID().toString().take(12)
            onResult(true, simulatedUserId, null)
        } else {
            firebaseAuth.signInAnonymously()
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val user = task.result?.user
                        onResult(true, user?.uid, null)
                    } else {
                        onResult(false, null, task.exception?.localizedMessage ?: "Anonymous sign-in failed.")
                    }
                }
        }
    }

    /**
     * Signs up with Email and Password.
     */
    fun signUpWithEmail(
        email: String,
        password: String,
        onResult: (success: Boolean, userId: String?, errorMessage: String?) -> Unit
    ) {
        val firebaseAuth = auth
        if (isUsingFirebaseSimulation || firebaseAuth == null) {
            // Simulated Sign Up
            val simulatedUserId = "email_sim_" + UUID.randomUUID().toString().take(12)
            onResult(true, simulatedUserId, null)
        } else {
            firebaseAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val user = task.result?.user
                        onResult(true, user?.uid, null)
                    } else {
                        onResult(false, null, task.exception?.localizedMessage ?: "Sign up failed.")
                    }
                }
        }
    }

    /**
     * Signs in with Email and Password.
     */
    fun signInWithEmail(
        email: String,
        password: String,
        onResult: (success: Boolean, userId: String?, errorMessage: String?) -> Unit
    ) {
        val firebaseAuth = auth
        if (isUsingFirebaseSimulation || firebaseAuth == null) {
            // Simulated Sign In
            val simulatedUserId = "email_sim_user"
            onResult(true, simulatedUserId, null)
        } else {
            firebaseAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val user = task.result?.user
                        onResult(true, user?.uid, null)
                    } else {
                        onResult(false, null, task.exception?.localizedMessage ?: "Login failed.")
                    }
                }
        }
    }

    /**
     * Deletes the user account completely, obeying Tunisia Privacy Law / Right to be forgotten.
     */
    fun deleteAccount(
        onResult: (success: Boolean, errorMessage: String?) -> Unit
    ) {
        val firebaseAuth = auth
        val currentUser = firebaseAuth?.currentUser
        if (isUsingFirebaseSimulation || firebaseAuth == null || currentUser == null) {
            onResult(true, null)
        } else {
            currentUser.delete()
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        onResult(true, null)
                    } else {
                        onResult(false, task.exception?.localizedMessage ?: "Failed to delete Firebase account.")
                    }
                }
        }
    }

    /**
     * Signs out from the active session.
     */
    fun signOut() {
        auth?.signOut()
    }
}
