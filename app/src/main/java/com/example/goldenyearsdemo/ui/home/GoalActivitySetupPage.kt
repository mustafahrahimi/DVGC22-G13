package com.example.goldenyearsdemo.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.goldenyearsdemo.R
import com.example.goldenyearsdemo.navigation.AppRoutes
import com.example.goldenyearsdemo.ui.customComposable.AddActivityDialog

@Composable
fun GoalActivitySetupPage(navController: NavController) {

    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
    var showActivityDialog by remember { mutableStateOf(false) }

    Surface (
        modifier = Modifier
            .fillMaxSize(),
        color = Color.Transparent
    ) {
        Box (
            modifier = Modifier.fillMaxSize()
        ) {
            Image(
                painter = painterResource(id = R.drawable.activity_bg),
                contentDescription = "Background Image",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { alpha = 1f }
                    .align(Alignment.TopCenter)
            )
        }

        if (currentRoute == AppRoutes.GOAL_ACTIVITY_SETUP_PAGE)  {
            showActivityDialog = true
        }

        if (showActivityDialog) {
            AddActivityDialog(
                navController = navController,
                showDialog = true,
                leftButtonText = "CREATE GOAL",
                rightButtonText = "PLAN ACTIVITY",
                onLeftButtonClick = {
                    showActivityDialog = false
                    navController.navigate(AppRoutes.CREATE_NEW_GOAL) {
                        popUpTo(AppRoutes.GOAL_ACTIVITY_SETUP_PAGE)
                    }
                },
                onRightButtonClick = {
                    showActivityDialog = false
                    navController.navigate(AppRoutes.CREATE_NEW_ACTIVITY) {
                        popUpTo(AppRoutes.GOAL_ACTIVITY_SETUP_PAGE)
                    }
                }
            )
        }
    }
}