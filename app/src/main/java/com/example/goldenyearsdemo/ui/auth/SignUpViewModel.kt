package com.example.goldenyearsdemo.ui.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.goldenyearsdemo.data.models.User
import com.example.goldenyearsdemo.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SignUpViewModel : ViewModel() {

    private val authRepository = AuthRepository()
    private val _signUpState = MutableStateFlow<AuthState>(AuthState.Idle)
    val signUpState = _signUpState.asStateFlow()

    var signUpEmail by mutableStateOf("")
    var signUpPassword by mutableStateOf("")
    var signUpPasswordConfirmation by mutableStateOf("")

    var fullName by mutableStateOf("")
    var contactNumber by mutableStateOf("")
    var dateOfBirth by mutableStateOf("")
    var identity by mutableStateOf("")

    fun createAuthUser(email: String, password: String) {
        viewModelScope.launch {
            _signUpState.value = AuthState.Loading

            try {
                val user = authRepository.firebaseSignUp(email, password)
                if (user != null) {
                    _signUpState.value = AuthState.FirstStepSuccess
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

    fun createUserData(
        testfullName: String,
        testcontactNumber: String,
        testdateOfBirth: String,
        testidentity: String
    ) {
        _signUpState.value = AuthState.Loading

        val userModel = User(authRepository.getUserId())

        userModel.updateAttribute("name", testfullName)
        userModel.updateAttribute("date_of_birth", testdateOfBirth)
        userModel.updateAttribute("contact_number", testcontactNumber)
        userModel.updateAttribute("gender", testidentity)

        userModel.save(
            onSuccess = {
                _signUpState.value = AuthState.Success
            },
            onFailure = {
                _signUpState.value = AuthState.Error("Error creating user in firestore database")
            }
        )
    }
}