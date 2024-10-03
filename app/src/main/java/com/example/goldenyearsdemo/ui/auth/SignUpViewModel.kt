package com.example.goldenyearsdemo.ui.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class SignUpViewModel : ViewModel() {
    var signUpEmail by mutableStateOf("")
    var signUpPassword by mutableStateOf("")
    var signUpPasswordConfirmation by mutableStateOf("")

    var fullName by mutableStateOf("")
    var contactNumber by mutableStateOf("")
    var dateOfBirth by mutableStateOf("")
    var identity by mutableStateOf("")
}