package com.example.goldenyearsdemo.ui.auth

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.goldenyearsdemo.navigation.AppRoutes
import com.example.goldenyearsdemo.ui.auth.models.AuthState
import com.example.goldenyearsdemo.ui.auth.models.AuthViewModel
import com.example.goldenyearsdemo.ui.customComposable.AppButton
import com.example.goldenyearsdemo.ui.customComposable.AppPasswordField
import com.example.goldenyearsdemo.ui.customComposable.AppTextField
import com.example.goldenyearsdemo.ui.customComposable.AuthenticationDialog
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryGreen
import com.example.goldenyearsdemo.ui.theme.primaryGrey
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack

@Composable
fun SignInPage(
    navController: NavController,
    authViewModel: AuthViewModel = viewModel()
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isPasswordVisible by remember { mutableStateOf(false) }
    var forgetMe by remember { mutableStateOf(false) }

    val signInState by authViewModel.signInState.collectAsState()

    LaunchedEffect(signInState) {
        when (signInState) {
            is AuthState.Success -> {
                navController.navigate(AppRoutes.MOOD_PAGE) {
                    popUpTo(navController.graph.startDestinationId) { inclusive = true }
                }
            }
            else -> { /* Idle and Error state cases handled separately below */ }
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

            // Title
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = "Sign in to your account",
                fontFamily = poppinsFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
                color = primaryTextBlack
            )

            Spacer(modifier = Modifier.height(36.dp))

            // Email Input
            AppTextField(
                value = email,
                onValueChange = { email = it },
                placeholder = "Email",
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Email,
                        contentDescription = "Email Icon"
                    )
                },
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Password Input
            AppPasswordField(
                value = password,
                onValueChange = { password = it },
                isPasswordVisible = isPasswordVisible,
                onTogglePasswordVisibility = { isPasswordVisible = !isPasswordVisible }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Forget Me & Forgot Password
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = forgetMe,
                        onCheckedChange = { forgetMe = it },
                        colors = CheckboxDefaults.colors(
                            checkedColor = primaryGreen,
                            uncheckedColor = primaryGrey,
                            checkmarkColor = Color.White
                        )
                    )
                    Text(
                        text = "Forget me",
                        fontFamily = poppinsFontFamily,
                        fontSize = 14.sp,
                        color = primaryGrey
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                TextButton(onClick = {
                    navController.navigate(AppRoutes.FORGOT_PASSWORD)
                }) {
                    Text(
                        text = "Forgot Password?",
                        fontFamily = poppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = primaryGreen
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Sign In Button
            AppButton(
                onClick = {
                    authViewModel.signIn(email, password)
                },
                text = "SIGN IN"
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Sign Up Option
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Don’t have an account?",
                    fontFamily = poppinsFontFamily,
                    fontSize = 16.sp,
                    color = primaryGrey
                )

                TextButton(
                    onClick = {
                        navController.navigate(AppRoutes.SIGN_UP_1)
                    },
                ) {
                    Text(
                        text = "SIGN UP",
                        fontFamily = poppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = primaryGreen
                    )
                }
            }

            if (signInState is AuthState.Loading || signInState is AuthState.Error) {
                AuthenticationDialog(
                    showDialog = true,
                    authState = signInState,
                    titles = listOf( "Sign In Failed", "Signing In"),
                    onConfirm = { navController.navigate(AppRoutes.SIGN_IN) }
                )
            }

            Spacer(modifier = Modifier.padding(24.dp))
        }
    }

    forgetMyData(forgetMe)
}

fun forgetMyData(forgetMe: Boolean): Boolean {
    return forgetMe
}

