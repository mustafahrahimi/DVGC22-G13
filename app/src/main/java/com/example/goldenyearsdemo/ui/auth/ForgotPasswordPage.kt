package com.example.goldenyearsdemo.ui.auth

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.goldenyearsdemo.navigation.AppRoutes
import com.example.goldenyearsdemo.ui.auth.models.AuthState
import com.example.goldenyearsdemo.ui.customComposable.AppAlertDialog
import com.example.goldenyearsdemo.ui.customComposable.AppButton
import com.example.goldenyearsdemo.ui.customComposable.AppTextField
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack

@Composable
fun ForgotPasswordPage(
    forgotPasswordViewModel: ForgotPasswordViewModel,
    navController: NavController
) {
    var email by remember { mutableStateOf(forgotPasswordViewModel.forgotEmail) }
    var isEmailValid by remember { mutableStateOf(true) }
    var showAppAlertDialog by remember { mutableStateOf(false) }
    var submitButtonClicked by remember { mutableStateOf(false) }

    Surface(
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

            Text(
                modifier = Modifier.fillMaxWidth(),
                text = "Please input your email address, and we will send you " +
                        "instructions to reset your password.",
                fontFamily = poppinsFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = primaryTextBlack
            )

            Spacer(modifier = Modifier.height(36.dp))

            // Email Input
            AppTextField(
                value = email,
                onValueChange = { input ->
                    email = input
                    isEmailValid = isEmailValid(email = email)
                },
                placeholder = "Email",
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Email,
                        contentDescription = "Email Icon"
                    )
                },
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            AppButton(
                onClick = {
                    submitButtonClicked = true
                    showAppAlertDialog = true
                    forgotPasswordViewModel.forgotPassword(email)
                },
                text = "SUBMIT"
            )
        }
    }

    when {
        submitButtonClicked && (!isEmailValid(email) || email.isEmpty()) -> {
            val message = "To proceed, please provide a valid email address."

            AppAlertDialog(
                showDialog = showAppAlertDialog,
                title = "!",
                confirmButtonText = "OK",
                message = message,
                onConfirm = {
                    showAppAlertDialog = false
                    submitButtonClicked = false
                },
                onDismiss = {}
            )
        }

        submitButtonClicked && (isEmailValid(email) && email.isNotEmpty()) -> {
            val dialogMessage =
                "We’ve sent a password reset link to this email. \n\n" +
                "Please check your inbox (and spam/junk folder) and follow the " +
                "instructions to reset your password."

            AppAlertDialog(
                showDialog = true,
                title = "",
                message = dialogMessage,
                confirmButtonText = "OK",
                onConfirm = {
                    navController.navigate(AppRoutes.SIGN_IN)
                },
                onDismiss = {}
            )
        }
    }
}



