package com.example.goldenyearsdemo.ui.auth

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.goldenyearsdemo.navigation.AppRoutes
import com.example.goldenyearsdemo.ui.customComposable.AppButton
import com.example.goldenyearsdemo.ui.customComposable.AppPasswordField
import com.example.goldenyearsdemo.ui.customComposable.AppTextField
import com.example.goldenyearsdemo.ui.customComposable.AuthenticationDialog
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryGreen
import com.example.goldenyearsdemo.ui.theme.primaryGrey
import com.example.goldenyearsdemo.ui.theme.primaryRed

@Composable
fun SignUpSecondPage(
    navController: NavController,
    authViewModel: AuthViewModel = viewModel(),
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

            // Sign-up Button
            AppButton(
                onClick = {
                    showAuthenticationDialog = true
                    authViewModel.signUp(email, password)
                },
                text = "SIGN UP",
            )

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

            // TODO: hide dialog instead of navigating back

            if (signUpState is AuthState.Loading || signUpState is AuthState.Error) {
                AuthenticationDialog(
                    showDialog = showAuthenticationDialog,
                    authState = signUpState,
                    titles = listOf("Sign Up Failed", "Signing Up"),
                    onConfirm = { showAuthenticationDialog = false }
                )
            }
        }
    }
}

fun validPassword(password: String): Boolean {
    return password.length >= 6
}




