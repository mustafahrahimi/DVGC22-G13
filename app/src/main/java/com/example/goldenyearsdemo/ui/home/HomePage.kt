package com.example.goldenyearsdemo.ui.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.goldenyearsdemo.data.models.User
import com.example.goldenyearsdemo.data.repository.AuthRepository
import com.example.goldenyearsdemo.ui.customComposable.AppAlertDialog
import com.example.goldenyearsdemo.ui.customComposable.ProgressBox
import com.example.goldenyearsdemo.ui.customComposable.ActivityFocusList
import com.example.goldenyearsdemo.ui.theme.primaryWhite

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomePage(navController: NavController) {
    val authRepo: AuthRepository = AuthRepository()
    val userModel: User = remember { User(authRepo.getUserId()) }
    var isHabitCompleted by remember { mutableStateOf(false) }
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        Modifier.padding(top = 36.dp),
        bottomBar = { BottomNavigationBar(navController = navController) },
        content = { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(primaryWhite),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                HeaderSection(navController  = navController, userModel = userModel)

                Spacer(modifier = Modifier.padding(8.dp))
                ProgressBox(completedHabits = 3, totalHabits = 5)

                Spacer(modifier = Modifier.padding(8.dp))

                /*GoalActivityComponentBox(
                    name = "Meditating",
                    isHabitCompleted = isHabitCompleted,
                    onCheckChange = {
                        isHabitCompleted = it
                    },
                    onEdit = {},
                    onDelete = {
                        showDialog = true
                    }
                )*/

                ActivityFocusList()

                if (showDialog) {
                    AppAlertDialog(
                        showDialog = showDialog,
                        showDismissButton = true,
                        title = "😔",
                        message = "Are you sure you want to delete this item?",
                        confirmButtonText = "DELETE",
                        onConfirm = { showDialog = false },
                        onDismiss = { showDialog = false }
                    )
                }
            }
        }
    )
}


