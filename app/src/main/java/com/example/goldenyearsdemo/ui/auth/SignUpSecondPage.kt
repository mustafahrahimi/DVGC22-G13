package com.example.goldenyearsdemo.ui.auth

import android.icu.text.SimpleDateFormat
import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.goldenyearsdemo.navigation.AppRoutes
import com.example.goldenyearsdemo.ui.customComposable.AppAlertDialog
import com.example.goldenyearsdemo.ui.customComposable.AppButton
import com.example.goldenyearsdemo.ui.customComposable.AppTextField
import com.example.goldenyearsdemo.ui.customComposable.AuthenticationDialog
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryGreen
import com.example.goldenyearsdemo.ui.theme.primaryGrey
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack
import java.util.Locale

@Composable

fun SignUpSecondPage(
    navController: NavController,
    authViewModel: AuthViewModel = viewModel(),
    signUpViewModel: SignUpViewModel
) {

    val email by remember { mutableStateOf(signUpViewModel.signUpEmail) }
    val password by remember { mutableStateOf(signUpViewModel.signUpPassword) }
    var fullName by remember { mutableStateOf(signUpViewModel.fullName) }
    var contactNumber by remember { mutableStateOf(signUpViewModel.contactNumber) }
    var dateOfBirth by remember { mutableStateOf(signUpViewModel.dateOfBirth) }
    var identity by remember { mutableStateOf(signUpViewModel.identity) }
    var isDataCompletionValid by remember { mutableStateOf(true) }
    var isDateFormatValid by remember { mutableStateOf(true) }

    var showAuthenticationDialog by remember { mutableStateOf(false) }

    val signUpState by authViewModel.signUpState.collectAsState()

    LaunchedEffect(signUpState) {
        when (signUpState) {
            is AuthState.Success -> {
                //authViewModel.isEmailVerified()
                navController.navigate(AppRoutes.MOOD_PAGE) {
                    popUpTo(navController.graph.startDestinationId) { inclusive = true }
                }
            }
            is AuthState.Error -> {
                Log.e("SignUp", "Error during sign up: ${(signUpState as AuthState.Error).message}")
            }
            else -> {  }
        }
    }

    Surface(
        modifier = Modifier
            .fillMaxSize(),
        color = Color.White
    ) {
        Column(
            modifier = Modifier
                .padding(start = 26.dp, end = 26.dp, top = 154.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Full name Input
            AppTextField(
                value = fullName,
                onValueChange = { fullName = it },
                placeholder = "Full name",
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Person,
                        contentDescription = "Person Icon"
                    )
                }
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Date Of Birth
            AppTextField(
                value = dateOfBirth,
                onValueChange = {
                        input ->
                    dateOfBirth = input
                    isDateFormatValid = validateDate(input)
                },
                placeholder = "Date Of Birth",
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.DateRange,
                        contentDescription = "Date of birth Icon"
                    )
                },
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                )
            )

            if (!isDateFormatValid) {
                val dateFormatMsg: String = "Please input the date in yyyy/mm/dd format."
                Text(
                    text = dateFormatMsg,
                    color = primaryGreen,
                    fontFamily = poppinsFontFamily,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.padding(8.dp))

            // Gender
            AppTextField(
                value = identity,
                onValueChange = { identity = it },
                placeholder = "Identity",
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Favorite,
                        contentDescription = "Gender Icon"
                    )
                },
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Phone Number
            AppTextField(
                value = contactNumber,
                onValueChange = { contactNumber = it },
                placeholder = "Phone Number",
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Phone,
                        contentDescription = "Phone number Icon"
                    )
                },
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Sign-up Button
            AppButton(
                onClick = {
                    if (validDataCompletion(fullName, contactNumber, dateOfBirth, identity)
                    ) {
                        authViewModel.signUp(email, password)
                    } else {
                        isDataCompletionValid = !isDataCompletionValid
                    }
                },
                text = "SIGN UP"
            )

            if (!isDataCompletionValid) {
                val dialogMessage: String = "Please ensure all fields are filled out correctly before proceeding."
                AppAlertDialog(
                    showDialog = true,
                    title = "!",
                    message = dialogMessage,
                    confirmButtonText = "OK",
                    onConfirm = {
                        navController.navigate(AppRoutes.SIGN_UP_2)
                    },
                    onDismiss = {}
                )
            }

            Spacer(modifier = Modifier.height(32.dp))



           if (signUpState is AuthState.Loading || signUpState is AuthState.Error) {
               AuthenticationDialog(
                   showDialog = showAuthenticationDialog,
                   authState = signUpState,
                   titles = listOf("Sign Up Failed", "Signing Up"),
                   onConfirm = { showAuthenticationDialog = false }
               )
           }


            Spacer(modifier = Modifier.height(48.dp))

            Column(
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = "By signing up, you consent to our ",
                    fontSize = 16.sp,
                    color = primaryGrey
                )

                Spacer(modifier = Modifier.padding(4.dp))

                Row(

                ) {
                    Text(
                        text = "Terms of Service",
                        fontSize = 16.sp,
                        color = primaryGreen,
                        modifier = Modifier.clickable {
                            navController.navigate(AppRoutes.TERMS_OF_SERVICE)
                        }
                    )
                    Text(
                        text = " and ",
                        fontSize = 16.sp,
                        color = primaryGrey
                    )
                    Text(
                        text = "Privacy Policy",
                        fontSize = 16.sp,
                        color = primaryGreen,
                        modifier = Modifier.clickable {
                            navController.navigate(AppRoutes.TERMS_OF_SERVICE)
                        }
                    )
                    Text(
                        text = ".",
                        color = primaryGrey
                    )
                }
            }
        }
    }
}

fun validDataCompletion(
    fullName: String, contactNumber: String,
    dateOfBirth: String, identity: String
): Boolean {
    return (
            fullName.isNotEmpty() && contactNumber.isNotEmpty()
            && (dateOfBirth.isNotEmpty() && validateDate(dateOfBirth)) && identity.isNotEmpty()
    )
}

fun validateDate(date: String): Boolean {
    return try {
        val sdf = SimpleDateFormat("yyyy/MM/dd", Locale.getDefault())
        sdf.isLenient = false
        sdf.parse(date) != null
    } catch (e: Exception) {
        false
    }
}


