package com.example.goldenyearsdemo.ui.auth

import android.provider.ContactsContract.CommonDataKinds.Email
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldenyearsdemo.data.repository.AuthRepository
import com.example.goldenyearsdemo.ui.auth.models.AuthState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class ForgotPasswordViewModel() : ViewModel() {
    private val authRepository = AuthRepository()
    private val _forgotState = MutableStateFlow<AuthState>(AuthState.Idle)
    val forgotState = _forgotState.asStateFlow()

    var forgotEmail by mutableStateOf("")

    fun forgotPassword(email: String){
        viewModelScope.launch {
            _forgotState.value = AuthState.Loading
            try {
                authRepository.sendEmailPassword(email)
                _forgotState.value = AuthState.Success
            } catch (e: Exception) {
                _forgotState.value = AuthState.Error(e.message ?: "Unknown error")
            }
        }

    }

}
