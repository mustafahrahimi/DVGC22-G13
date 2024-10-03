package com.example.goldenyearsdemo.ui.auth

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.goldenyearsdemo.navigation.AppRoutes
import com.example.goldenyearsdemo.ui.customComposable.AppAlertDialog
import com.example.goldenyearsdemo.ui.customComposable.AppButton
import com.example.goldenyearsdemo.ui.customComposable.AppPasswordField
import com.example.goldenyearsdemo.ui.customComposable.AppTextField
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryGreen
import com.example.goldenyearsdemo.ui.theme.primaryGrey
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack

@Composable
fun SignUpFirstPage(
    navController: NavController,
    signUpViewModel: SignUpViewModel
) {
    var email by remember { mutableStateOf(signUpViewModel.signUpEmail) }
    var password by remember { mutableStateOf(signUpViewModel.signUpPassword) }
    var confirmPassword by remember { mutableStateOf(signUpViewModel.signUpPasswordConfirmation) }

    var isEmailValid by remember { mutableStateOf(true) }
    var isPasswordVisible by remember { mutableStateOf(false) }
    var isConfirmationPasswordVisible by remember { mutableStateOf(false) }
    var isPasswordValid by remember { mutableStateOf(true) }
    var isPasswordConfirmationFieldActive by remember { mutableStateOf(false) }

    var showAppAlertDialog by remember { mutableStateOf(false) }
    var isDataFilledCorrectly by remember { mutableStateOf(true) }

    val signUpState by signUpViewModel.signUpState.collectAsState()

    LaunchedEffect(signUpState) {
        when (signUpState) {
            is AuthState.FirstStepSuccess -> {
                navController.navigate(AppRoutes.SIGN_UP_2) {
                    popUpTo(navController.graph.startDestinationId) { inclusive = true }
                }
            }
            else -> { /* Idle and Error state cases handled separately below */ }
        }
    }

    Surface (
        modifier = Modifier
            .fillMaxSize(),
        color = Color.White
    ) {
        Column (
            modifier = Modifier
                .padding(start = 26.dp, end = 26.dp, top = 154.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Title
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = "Create a new account",
                fontFamily = poppinsFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
                color = primaryTextBlack
            )

            Spacer(modifier = Modifier.height(36.dp))

            // Email Input
            AppTextField(
                value = email,
                onValueChange = {
                    input ->
                    email = input
                    isEmailValid = isEmailValid(input)
                },
                placeholder = "Email",
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Email,
                        contentDescription = "Email"
                    )
                }
            )

            if (!isEmailValid) {
                Text(
                    text = "Please input a valid email address to proceed.",
                    color = primaryGreen,
                    fontFamily = poppinsFontFamily,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Password Input
            AppPasswordField(
                value = password,
                onValueChange = {
                    input ->
                    password = input
                    isPasswordValid = validPassword(input)
                },
                isPasswordVisible = isPasswordVisible,
                onTogglePasswordVisibility = { isPasswordVisible = !isPasswordVisible }
            )

            if (!isPasswordValid) {
                Text(
                    text = "Password must contain at least 6 characters.",
                    color = primaryGreen,
                    fontFamily = poppinsFontFamily,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Confirm Password Input
            AppPasswordField(
                value = confirmPassword,
                onValueChange = {
                    confirmPassword = it
                    isPasswordConfirmationFieldActive = true
                },
                placeholder = "Confirm Password",
                isPasswordVisible = isConfirmationPasswordVisible,
                onTogglePasswordVisibility = { isConfirmationPasswordVisible = !isConfirmationPasswordVisible }
            )

            if (
                confirmPassword != password
                && isPasswordConfirmationFieldActive
            ) {
                Text(
                    text = "Password mismatch. Please check both entries.",
                    color = primaryGreen,
                    fontFamily = poppinsFontFamily,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Continue Button
            AppButton(
                onClick = {
                    signUpViewModel.createAuthUser(email, password)
                },
                text = "CONTINUE",
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Already have an account?",
                    fontFamily = poppinsFontFamily,
                    fontSize = 16.sp,
                    color = primaryGrey
                )

                TextButton(
                    onClick = {
                        navController.navigate(AppRoutes.SIGN_IN)
                    },
                ) {
                    Text(
                        text = "SIGN IN",
                        fontFamily = poppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = primaryGreen
                    )
                }
            }


            if (!isDataFilledCorrectly) {
                val dialogMessage: String = "Please make sure each filed is " +
                                            "completed correctly before proceeding."
                AppAlertDialog(
                    showDialog = showAppAlertDialog,
                    title = "!",
                    message = dialogMessage,
                    confirmButtonText = "OK",
                    onConfirm = {
                        showAppAlertDialog = false
                    },
                    onDismiss = { }
                )
            }
        }
    }
}

fun validPassword(password: String): Boolean {
    return password.length >= 6
}




