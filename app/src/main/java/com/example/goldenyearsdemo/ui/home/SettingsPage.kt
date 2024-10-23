package com.example.goldenyearsdemo.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.goldenyearsdemo.data.repository.AuthRepository
import com.example.goldenyearsdemo.navigation.AppRoutes
import com.example.goldenyearsdemo.ui.customComposable.AccessibilityDialog
import com.example.goldenyearsdemo.ui.customComposable.AppButton
import com.example.goldenyearsdemo.ui.customComposable.SettingsTextButton
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryButtonGrey
import com.example.goldenyearsdemo.ui.theme.primaryGreen
import com.example.goldenyearsdemo.ui.theme.primaryGrey
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack
import com.example.goldenyearsdemo.ui.theme.primaryWhite
import com.example.goldenyearsdemo.ui.theme.secondaryWhite

@Composable
fun SettingsPage(navController: NavController) {
    val authRepo: AuthRepository = AuthRepository()

    Scaffold(
        Modifier
            .padding(top = 36.dp)
            .background(primaryWhite),
        bottomBar = { BottomNavigationBar(navController = navController) },
        content = { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(primaryWhite)
                    .padding(start = 26.dp, end = 26.dp, top = 52.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    modifier = Modifier
                        .align(Alignment.Start)
                        .padding(start = 4.dp),
                    text = "Settings",
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(modifier = Modifier.padding(16.dp))

                Card (
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 4.dp, end = 4.dp),
                    shape = RoundedCornerShape(2.dp),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 1.dp
                    ),
                    colors =  CardDefaults.cardColors(
                        containerColor = primaryWhite
                    ),
                ) {
                    SettingsTextButton(
                        onClick = {},
                        icon = Icons.Default.AccountCircle,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 8.dp)
                            .background(color = secondaryWhite),
                        textTitle = "Account"
                    )

                    Spacer(modifier = Modifier.padding(8.dp))

                    SettingsTextButton(
                        onClick = {
                            navController.navigate(AppRoutes.ACCESSIBILITY_PAGE) {
                                popUpTo(AppRoutes.SETTINGS)
                            }
                        },
                        icon = Icons.Default.Settings,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 8.dp)
                            .background(color = secondaryWhite),
                        textTitle = "Accessibility"
                    )

                    Spacer(modifier = Modifier.padding(8.dp))

                    SettingsTextButton(
                        onClick = {},
                        icon = Icons.Default.Info,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 8.dp)
                            .background(color = secondaryWhite),
                        textTitle = "User manual"
                    )

                }

                Spacer(modifier = Modifier.padding(16.dp))

                AppButton(
                    onClick = {
                        authRepo.firebaseSignOut()
                        navController.navigate(AppRoutes.SIGN_IN)
                    },
                    text = "SIGN OUT"
                )
            }
        }
    )
}
