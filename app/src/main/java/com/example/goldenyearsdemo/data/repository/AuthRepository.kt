package com.example.goldenyearsdemo.data.repository

import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.delay
import kotlinx.coroutines.tasks.await

class AuthRepository {

    private val fireBaseInstance = FirebaseAuth.getInstance()

    suspend fun firebaseSignIn(email: String, password: String): FirebaseUser? {
        return try {
            val authResult = fireBaseInstance.signInWithEmailAndPassword(email, password).await()
            authResult.user
        } catch (e: Exception) {
            Log.e("SIGN_IN ERROR", e.message.toString())
            null
        }
    }

    suspend fun firebaseSignUp(email: String, password: String): FirebaseUser? {
        return try {
            val authResult = fireBaseInstance.createUserWithEmailAndPassword(email, password).await()
            authResult.user
        } catch (e: Exception) {
            Log.e("SIGN_UP ERROR", e.message.toString())
            null
        }
    }

    suspend fun firebaseEmailVerification(): Boolean {
        val currentUser = fireBaseInstance.currentUser
        return if (currentUser != null) {
            if (!currentUser.isEmailVerified) {
                try {
                    currentUser.sendEmailVerification().await()

                    while (!currentUser.isEmailVerified)  {
                        currentUser.reload().await()
                        if (currentUser.isEmailVerified) {
                            break
                        }
                        delay(3000)
                    }
                    true
                } catch (e: Exception) {
                    false
                }
            } else {
                true
            }
        } else {
            false
        }
    }

    fun getCurrentUserEmail(): String? {
        return fireBaseInstance.currentUser?.email
    }

    fun isAuthenticated(): Boolean {
        return (fireBaseInstance.currentUser != null)
    }

    fun firebaseSignOut() {
        fireBaseInstance.signOut()
    }

    fun getUserId(): String {
        val userId = fireBaseInstance.currentUser!!.uid
        return userId
    }

    fun sendEmailPassword(forgotEmail: String) {
        fireBaseInstance.sendPasswordResetEmail(forgotEmail)
    }
}