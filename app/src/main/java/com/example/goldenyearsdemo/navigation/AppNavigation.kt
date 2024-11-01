package com.example.goldenyearsdemo.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.goldenyearsdemo.ui.auth.models.AuthViewModel
import com.example.goldenyearsdemo.ui.auth.ConfirmEmailPage
import com.example.goldenyearsdemo.ui.auth.ForgotPasswordPage
import com.example.goldenyearsdemo.ui.auth.ForgotPasswordViewModel
import com.example.goldenyearsdemo.ui.auth.SignInPage
import com.example.goldenyearsdemo.ui.auth.SignUpSecondPage
import com.example.goldenyearsdemo.ui.auth.SignUpFirstPage
import com.example.goldenyearsdemo.ui.auth.models.SignUpViewModel
import com.example.goldenyearsdemo.ui.auth.TermsOfServicePage
import com.example.goldenyearsdemo.ui.cover.CoverPage
import com.example.goldenyearsdemo.ui.home.AccessibilityPage
import com.example.goldenyearsdemo.ui.home.CreateNewActivity
import com.example.goldenyearsdemo.ui.home.DashboardPage
import com.example.goldenyearsdemo.ui.home.FromTemplate
import com.example.goldenyearsdemo.ui.home.HomePage
import com.example.goldenyearsdemo.ui.home.LeaderboardPage
import com.example.goldenyearsdemo.ui.home.MoodPage
import com.example.goldenyearsdemo.ui.home.SettingsPage
import com.example.goldenyearsdemo.ui.home.StandardActivityPage
import com.example.goldenyearsdemo.ui.home.models.ActivityViewModel
import com.example.goldenyearsdemo.ui.home.models.HomeViewModel
import com.example.goldenyearsdemo.ui.home.models.LeaderboardViewModel
import com.example.goldenyearsdemo.ui.home.models.MoodViewModel
import com.example.goldenyearsdemo.ui.home.models.TemplateViewModel

object AppRoutes {
    const val COVER = "cover"
    const val AUTH = "auth"
    const val SIGN_IN = "sign_in"
    const val SIGN_UP_1 = "sign_up_1"
    const val SIGN_UP_2 = "sign_up_2"
    const val CONFIRM_EMAIL = "confirm_email"
    const val FORGOT_PASSWORD = "forgot_password"
    const val TERMS_OF_SERVICE = "terms_of_service"
    const val HOME_PAGES = "home_pages"
    const val MOOD_PAGE = "mode_page"
    const val SETTINGS = "settings"
    const val HOME = "home"
    const val DASHBOARD = "dashboard"
    const val LEADERBOARD = "leaderboard"
    const val CREATE_USING_TEMPLATE = "use_template"
    const val CREATE_NEW_ACTIVITY = "create_new_activity"
    const val ACCESSIBILITY_PAGE = "accessibility_page"
    const val STANDARD_ACTIVITY_PAGE = "standard_activity_page"
}

@RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
@Composable
fun AppNavigation(
    navController: NavHostController,
    textSizeToggled: Boolean,
    onTextSizeToggleChange: (Boolean) -> Unit,
) {

    val authViewModel: AuthViewModel = AuthViewModel()
    val signUpViewModel: SignUpViewModel = SignUpViewModel()
    val moodViewModel: MoodViewModel = MoodViewModel()
    val homeViewModel = HomeViewModel()
    val activityViewModel: ActivityViewModel = ActivityViewModel()
    val templateViewModel: TemplateViewModel = TemplateViewModel()
    val forgotPasswordViewModel  = ForgotPasswordViewModel()
    val leaderboardViewModel = LeaderboardViewModel()

    val appStartPage = if (authViewModel.isUserAuthenticated()) AppRoutes.HOME_PAGES else AppRoutes.COVER

    NavHost(navController = navController, startDestination = appStartPage) {
        composable(AppRoutes.COVER) {
            CoverPage(navController = navController)
        }

        navigation(startDestination = AppRoutes.SIGN_IN, route = AppRoutes.AUTH) {
            composable(AppRoutes.SIGN_IN) {
                SignInPage(navController = navController)
            }

            composable(AppRoutes.SIGN_UP_1) {
                SignUpFirstPage(navController = navController, signUpViewModel = signUpViewModel)
            }

            composable(AppRoutes.SIGN_UP_2) {
                SignUpSecondPage(navController = navController, signUpViewModel = signUpViewModel)
            }

            composable(AppRoutes.CONFIRM_EMAIL) {
                ConfirmEmailPage(navController = navController)
            }

            composable(AppRoutes.FORGOT_PASSWORD) {
                ForgotPasswordPage(navController = navController, forgotPasswordViewModel = forgotPasswordViewModel)
            }

            composable(AppRoutes.TERMS_OF_SERVICE) {
                TermsOfServicePage(navController = navController)
            }
        }

        navigation(startDestination = AppRoutes.MOOD_PAGE, route = AppRoutes.HOME_PAGES) {
            composable(AppRoutes.MOOD_PAGE) {
                MoodPage(navController = navController, moodViewModel = moodViewModel)
            }
            composable(AppRoutes.SETTINGS) {
                SettingsPage(navController = navController)
            }
            composable(AppRoutes.HOME) {
                homeViewModel.reload()
                HomePage(navController = navController, homeViewModel = homeViewModel)
            }
            composable(AppRoutes.DASHBOARD) {
                DashboardPage(navController = navController)
            }
            composable(AppRoutes.LEADERBOARD) {
                LeaderboardPage(navController = navController, leaderboardViewModel = leaderboardViewModel)
            }
            composable(AppRoutes.CREATE_USING_TEMPLATE) {
                FromTemplate(navController = navController, templateViewModel = templateViewModel)
            }
            composable(AppRoutes.CREATE_NEW_ACTIVITY) {
                CreateNewActivity(navController = navController, activityViewModel = activityViewModel)
            }
            composable(AppRoutes.ACCESSIBILITY_PAGE) {
                AccessibilityPage(
                    navController = navController,
                    textSizeToggled = textSizeToggled,
                    onTextSizeToggleChange = onTextSizeToggleChange
                )
            }
            composable(AppRoutes.STANDARD_ACTIVITY_PAGE) {
                StandardActivityPage(navController = navController)
            }
        }
    }

    LaunchedEffect(Unit) {
        if (authViewModel.isUserAuthenticated()) {
            navController.navigate(AppRoutes.MOOD_PAGE) {
                popUpTo(navController.graph.startDestinationId) {
                    inclusive = true
                }
            }
        }
        else {
            navController.navigate(AppRoutes.COVER) {
                popUpTo(navController.graph.startDestinationId) {
                    inclusive = true
                }
            }
        }
    }
}


