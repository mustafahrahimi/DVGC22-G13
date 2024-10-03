package com.example.goldenyearsdemo.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.goldenyearsdemo.navigation.AppRoutes
import com.example.goldenyearsdemo.ui.customComposable.AuthenticationDialog
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryGreen
import com.example.goldenyearsdemo.ui.theme.primaryGrey
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack
import com.example.goldenyearsdemo.ui.theme.primaryWhite
import com.example.goldenyearsdemo.ui.theme.secondaryWhite

@Composable
fun ConfirmEmailPage (
    navController: NavController,
    authViewModel: AuthViewModel = viewModel()
) {

    val showPassConfirmationDialog by remember { mutableStateOf(false) }
    val verificationState by authViewModel.verificationState.collectAsState()

    LaunchedEffect(verificationState) {
        when (verificationState) {
            is AuthState.Success -> {
                navController.navigate(AppRoutes.SIGN_IN) {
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
                .background(primaryWhite)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "A verification link has been sent to your " +
                        "email. Please verify your email to proceed.",
                fontFamily = poppinsFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = primaryTextBlack
            )

            if (verificationState is AuthState.Success) {
                Text(
                    text = "Verification Done"
                )
            }

            if (verificationState is AuthState.Loading || verificationState is AuthState.Error) {
                AuthenticationDialog(
                    showDialog = true,
                    authState = verificationState,
                    titles = listOf("Waiting For Verification", "Verification Failed"),
                    onConfirm = {
                        navController.navigate(AppRoutes.CONFIRM_EMAIL)
                    }
                )
            }
        }
    }
}
