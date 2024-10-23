package com.example.goldenyearsdemo.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.goldenyearsdemo.data.repository.AuthRepository
import com.example.goldenyearsdemo.navigation.AppRoutes
import com.example.goldenyearsdemo.ui.customComposable.AppButton
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryGreen
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack
import com.example.goldenyearsdemo.ui.theme.primaryWhite

@Composable
fun SettingsPage(navController: NavController) {
    val authRepo: AuthRepository = AuthRepository()

    Scaffold(
        Modifier.padding(top = 36.dp),
        bottomBar = { BottomNavigationBar(navController = navController) },
        content = { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(start = 26.dp, end = 26.dp)
                    .background(primaryWhite),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Spacer(modifier = Modifier.padding(100.dp))

                Text(
                    text = "Setting Page",
                    fontWeight = FontWeight.Bold,
                    fontSize = 36.sp,
                    fontFamily = poppinsFontFamily,
                    color = primaryTextBlack
                )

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