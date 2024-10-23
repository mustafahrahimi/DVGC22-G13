package com.example.goldenyearsdemo.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.goldenyearsdemo.navigation.AppRoutes
import com.example.goldenyearsdemo.ui.auth.models.AuthState
import com.example.goldenyearsdemo.ui.auth.models.AuthViewModel
import com.example.goldenyearsdemo.ui.customComposable.AuthenticationDialog
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack
import com.example.goldenyearsdemo.ui.theme.primaryWhite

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
