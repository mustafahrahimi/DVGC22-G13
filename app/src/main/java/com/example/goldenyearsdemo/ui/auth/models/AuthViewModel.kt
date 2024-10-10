package com.example.goldenyearsdemo.ui.auth.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldenyearsdemo.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel() : ViewModel() {

    private val authRepository = AuthRepository()

    private val _signInState = MutableStateFlow<AuthState>(AuthState.Idle)
    private val _signUpState = MutableStateFlow<AuthState>(AuthState.Idle)
    private val _verificationState = MutableStateFlow<AuthState>(AuthState.Idle)

    val signInState = _signInState.asStateFlow()
    val signUpState = _signUpState.asStateFlow()
    val verificationState = _verificationState.asStateFlow()

    fun signIn(email: String, password: String) {
        viewModelScope.launch {
            _signInState.value = AuthState.Loading

            try {
                val user = authRepository.firebaseSignIn(email, password)
                if (user != null) {
                    _signInState.value = AuthState.Success
                } else {
                    _signInState.value =
                        AuthState.Error("Please check your credentials and try again.")
                }
            } catch (e: Exception) {
                _signInState.value = AuthState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun signUp(email: String, password: String) {
        viewModelScope.launch {
            _signUpState.value = AuthState.Loading

            try {
                val user = authRepository.firebaseSignUp(email, password)
                if (user != null) {
                    _signUpState.value = AuthState.Success
                } else {
                    _signUpState.value = AuthState.Error(
                        "Account creation failed. \nPlease ensure " +
                                "that all fields are completed properly."
                    )
                }
            } catch (e: Exception) {
                _signUpState.value = AuthState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun isEmailVerified() {
        viewModelScope.launch {
           _verificationState.value = AuthState.Loading

            try {
                val verificationResult = authRepository.firebaseEmailVerification()
                if (verificationResult) {
                    _verificationState.value = AuthState.Success
                } else {
                    _verificationState.value = AuthState.Error("Email verification failed.")
                }
            } catch (e: Exception) {
                _verificationState.value = AuthState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun isUserAuthenticated(): Boolean {
        return authRepository.isAuthenticated()
    }

    fun getCurrentUserEmail(): String? {
        return authRepository.getCurrentUserEmail()
    }
}
