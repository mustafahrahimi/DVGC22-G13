package com.example.goldenyearsdemo.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.goldenyearsdemo.data.repository.AuthRepository
import com.example.goldenyearsdemo.ui.auth.AuthViewModel
import com.example.goldenyearsdemo.ui.auth.ConfirmEmailPage
import com.example.goldenyearsdemo.ui.auth.ForgotPasswordPage
import com.example.goldenyearsdemo.ui.auth.ResetPasswordPage
import com.example.goldenyearsdemo.ui.auth.SignInPage
import com.example.goldenyearsdemo.ui.auth.SignUpPage
import com.example.goldenyearsdemo.ui.auth.VerificationCodePage
import com.example.goldenyearsdemo.ui.cover.CoverPage
import com.example.goldenyearsdemo.ui.home.HomePage

@Composable
fun AppNavigation(navController: NavHostController) {

    val authRepo: AuthRepository = AuthRepository()
    val startPage = if (authRepo.isAuthenticated()) "home" else "cover"

    val authRoutes = setOf(
        "cover", "sign_in", "sign_up", "confirm_email",
        "forgot_password", "verify_code", "reset_password"
    )

    NavHost(navController = navController, startDestination = startPage) {
        // CoverPage_Nav
        composable("cover") {
            CoverPage(navController = navController)
        }

        // AuthPages_Nav
        navigation(startDestination = "sign_in", route = "auth") {
            composable("sign_in") {
                val authViewModel: AuthViewModel = AuthViewModel()
                SignInPage(navController = navController, authViewModel)
            }

            composable("sign_up") {
                val authViewModel: AuthViewModel = AuthViewModel()
                SignUpPage(navController = navController, authViewModel)
            }

            composable("confirm_email") {
                ConfirmEmailPage(navController = navController)
            }

            composable("forgot_password") {
               ForgotPasswordPage(navController = navController)
            }

            composable(route = "verify_code") {
                VerificationCodePage(navController = navController)
            }

            composable("reset_password") {
                ResetPasswordPage(navController = navController)
            }
        }

        // HomePage_Nav
        composable("home") {
            HomePage(navController = navController)
        }
    }


    LaunchedEffect(navController) {
        navController.addOnDestinationChangedListener{_, destination, _ ->
            if (authRoutes.contains(destination.route) && authRepo.isAuthenticated()) {
                navController.navigate("home") {
                    popUpTo(navController.graph.startDestinationId) {
                        inclusive = true
                    }
                }
            } else if (!authRoutes.contains(destination.route) && !authRepo.isAuthenticated()) {
                navController.navigate("login") {
                    popUpTo(navController.graph.startDestinationId) {
                        inclusive = true
                    }
                }
            }
        }
    }
}
