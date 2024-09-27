package com.example.goldenyearsdemo.data.repository

import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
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
            val result = fireBaseInstance.createUserWithEmailAndPassword(email, password).await()
            result.user
        } catch (e: Exception) {
            Log.e("SIGN_UP ERROR", e.message.toString())
            null
        }
    }

    fun isAuthenticated(): Boolean {
        return (fireBaseInstance.currentUser != null)
    }

    fun firebaseSignOut() {
        fireBaseInstance.signOut()
    }
}