package com.example.goldenyearsdemo.data.repository

import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.tasks.await

class AuthRepository {

    private val fb_instance = FirebaseAuth.getInstance()

    suspend fun firebaseSignIn(email: String, password: String): FirebaseUser? {
        return try {
            val result = fb_instance.signInWithEmailAndPassword(email, password).await()
            result.user
        } catch (e: Exception) {
            Log.e("SIGN_IN ERROR", e.message.toString())
            null
        }
    }

    suspend fun firebaseSignUp(email: String, password: String): FirebaseUser? {
        return try {
            val result = fb_instance.createUserWithEmailAndPassword(email, password).await()
            result.user
        } catch (e: Exception) {
            Log.e("SIGN_UP ERROR", e.message.toString())
            null
        }
    }

    fun isAuthenticated(): Boolean {
        return (fb_instance.currentUser != null)
    }

    fun firebaseSignOut() {
        fb_instance.signOut()
    }
}