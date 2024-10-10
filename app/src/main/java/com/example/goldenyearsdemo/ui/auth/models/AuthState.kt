package com.example.goldenyearsdemo.ui.auth.models

sealed class AuthState {
    data object Idle : AuthState()
    data object Loading : AuthState()
    data object Success : AuthState()
    data object FirstStepSuccess: AuthState()
    data class Error(val message: String) : AuthState()
}
