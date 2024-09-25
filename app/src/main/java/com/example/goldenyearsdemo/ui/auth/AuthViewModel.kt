package com.example.goldenyearsdemo.ui.auth

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldenyearsdemo.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel() : ViewModel() {
    private val authRepository = AuthRepository()

    private val _signInState = MutableStateFlow<SignInState>(SignInState.Idle)
    val signInState = _signInState.asStateFlow()

    fun signIn(email: String, password: String) {
        Log.d("AuthViewModel", "Here is $email and $password")
        viewModelScope.launch {
            _signInState.value = SignInState.Loading

            try {
                val user = authRepository.signIn(email, password)
                if (user != null) {
                    _signInState.value = SignInState.Success
                } else {
                    _signInState.value = SignInState.Error("Authentication failed. Please check your credentials again.")
                }
            } catch (e: Exception) {
                Log.e("AuthViewModel", "Error signing in: ${e.message}")
                _signInState.value = SignInState.Error(e.message ?: "Unknown error")
            }
        }
    }

    /* fun isUserLoggedIn(): Boolean {
        return authRepository.getCurrentUser() != null
    } */
}
