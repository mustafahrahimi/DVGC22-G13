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

    private val _signInState = MutableStateFlow<AuthState>(AuthState.Idle)
    private val _signUpState = MutableStateFlow<AuthState>(AuthState.Idle)
    val signInState = _signInState.asStateFlow()
    val signUpState = _signUpState.asStateFlow()

    fun signIn(email: String, password: String) {
        Log.d("AuthViewModel", "Here is $email and $password")
        viewModelScope.launch {
            _signInState.value = AuthState.Loading

            try {
                val user = authRepository.firebaseSignIn(email, password)
                if (user != null) {
                    _signInState.value = AuthState.Success
                } else {
                    _signInState.value = AuthState.Error("Authentication failed. Please check your credentials again.")
                }
            } catch (e: Exception) {
                Log.e("AuthViewModel", "Error signing in: ${e.message}")
                _signInState.value = AuthState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun signUp(email: String, password: String, password_confirm: String) {
        viewModelScope.launch {
            _signUpState.value = AuthState.Loading

            if (password_confirm.toString() != password.toString()) {
                _signUpState.value = AuthState.Error("Password missmatch. Please make sure both password fields are matching")
            } else {
                try {
                    val user = authRepository.firebaseSignUp(email, password)
                    if (user != null) {
                        _signUpState.value = AuthState.Success
                    } else {
                        _signUpState.value = AuthState.Error("Authentication failed. Please check your credentials again.")
                    }
                } catch (e: Exception) {
                    Log.e("AuthViewModel", "Error signing in: ${e.message}")
                    _signUpState.value = AuthState.Error(e.message ?: "Unknown error")
                }
            }

        }
    }

    /* fun isUserLoggedIn(): Boolean {
        return authRepository.getCurrentUser() != null
    } */
}
