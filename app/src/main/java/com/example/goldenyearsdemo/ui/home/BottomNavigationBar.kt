package com.example.goldenyearsdemo.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.goldenyearsdemo.R
import com.example.goldenyearsdemo.navigation.AppRoutes
import com.example.goldenyearsdemo.ui.customComposable.AddActivityDialog
import com.example.goldenyearsdemo.ui.theme.primaryGreen
import com.example.goldenyearsdemo.ui.theme.primaryGrey
import com.example.goldenyearsdemo.ui.theme.primaryWhite
import com.example.goldenyearsdemo.ui.theme.secondaryGreen

@Composable
fun BottomNavigationBar(navController: NavController) {
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
    var addButtonClicked by remember { mutableStateOf(false) }
    var showActivityDialog by remember { mutableStateOf(false) }


    NavigationBar(
        containerColor = primaryWhite,
        contentColor = primaryGrey,
    ) {
        NavigationBarItem(
            icon = {
                Icon(
                    Icons.Default.Home,
                    contentDescription = "Home",
                    modifier = Modifier.size(26.dp),
                    tint = if (currentRoute == AppRoutes.HOME) primaryGreen else primaryGrey
                )
            },
            selected = false,
            onClick = {
                navController.navigate(AppRoutes.HOME) {
                    popUpTo(AppRoutes.HOME) { inclusive = true }
                }
            }
        )
        NavigationBarItem(
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.chart_line_solid),
                    contentDescription = "Dashboard",
                    modifier = Modifier.size(24.dp),
                    tint = if (currentRoute == AppRoutes.DASHBOARD) primaryGreen else primaryGrey
                )
            },
            selected = false,
            onClick = {
                navController.navigate(AppRoutes.DASHBOARD) {
                    popUpTo(AppRoutes.HOME) { inclusive = false }
                }
            }
        )

        NavigationBarItem(
            icon = {
                Box(
                    modifier = Modifier
                        .background(
                            if (addButtonClicked) secondaryGreen else Color.Transparent,
                            shape = RoundedCornerShape(50)
                        )
                        .padding(12.dp)
                ) {
                    Icon(
                        Icons.Default.AddCircle,
                        contentDescription = "Add",
                        tint = primaryGreen,
                        modifier = Modifier.size(48.dp)
                    )
                }
            },
            selected = false,
            onClick = {
                addButtonClicked = true
                showActivityDialog = true
            }
        )
        NavigationBarItem(
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.trophy_solid),
                    contentDescription = "Leaderboard",
                    modifier = Modifier.size(24.dp),
                    tint = if (currentRoute == AppRoutes.LEADERBOARD) primaryGreen else primaryGrey
                )
            },
            selected = false,
            onClick = {
                navController.navigate(AppRoutes.LEADERBOARD)
            }
        )
        NavigationBarItem(
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.user_check_solid),
                    contentDescription = "Settings",
                    modifier = Modifier.size(26.dp),
                    tint = if (currentRoute == AppRoutes.SETTINGS) primaryGreen else primaryGrey
                )
            },
            selected = false,
            onClick = {
                navController.navigate(AppRoutes.SETTINGS) {
                    popUpTo(AppRoutes.HOME) { inclusive = false }
                }
            }
        )
    }

    AddActivityDialog(
        onCancel = { showActivityDialog = false },
        showDialog = showActivityDialog,
        leftButtonText = "Create new goal",
        rightButtonText = "Plan new activity",
        onLeftButtonClick = {
            showActivityDialog = false
            navController.navigate(AppRoutes.CREATE_NEW_GOAL) {
                popUpTo(AppRoutes.HOME)
            }
        },
        onRightButtonClick = {
            showActivityDialog = false
            navController.navigate(AppRoutes.CREATE_NEW_ACTIVITY) {
                popUpTo(AppRoutes.HOME)
            }
        }
    )
}

// TODO: Fix the unnecessary back navigation

