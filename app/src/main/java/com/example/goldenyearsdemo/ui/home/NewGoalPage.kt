package com.example.goldenyearsdemo.ui.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.goldenyearsdemo.navigation.AppRoutes
import com.example.goldenyearsdemo.ui.auth.models.AuthViewModel
import com.example.goldenyearsdemo.ui.customComposable.AppAlertDialog
import com.example.goldenyearsdemo.ui.customComposable.AppButton
import com.example.goldenyearsdemo.ui.customComposable.AppCloseButton
import com.example.goldenyearsdemo.ui.customComposable.AppReturnButton
import com.example.goldenyearsdemo.ui.customComposable.AppTextField
import com.example.goldenyearsdemo.ui.customComposable.PeriodInputField
import com.example.goldenyearsdemo.ui.home.models.GoalState
import com.example.goldenyearsdemo.ui.home.models.GoalViewModel
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack
import com.example.goldenyearsdemo.ui.theme.primaryWhite
import com.example.goldenyearsdemo.ui.theme.secondaryGreen

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CreateNewGoal(
    navController: NavController,
    authViewModel: AuthViewModel = viewModel(),
    goalViewModel: GoalViewModel = GoalViewModel()
) {
    var showDialog by remember { mutableStateOf(false) }
    var goalDescription by remember { mutableStateOf("") }
    var goalDuration by remember { mutableStateOf("") }
    //var frequency by remember { mutableStateOf("1X") }
    var period by remember { mutableStateOf("Daily") }

    val goalState by goalViewModel.goalState.collectAsState()

    LaunchedEffect(goalState) {
        when (goalState) {
            is GoalState.Success -> {
                goalViewModel.resetState()
                navController.navigate(AppRoutes.HOME) {
                    popUpTo(navController.graph.startDestinationId) { inclusive = true }
                }
            } else -> { /* Handle rest of states */}
        }
    }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(primaryWhite)
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier
                .background(primaryWhite)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                modifier = Modifier
                    .background(secondaryGreen)
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "What Is Your Next Goal?",
                    fontFamily = poppinsFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = primaryTextBlack
                )

                Spacer(modifier = Modifier.weight(1f))

                AppCloseButton(
                    modifier = Modifier
                        .width(30.dp)
                        .height(30.dp),
                    onClick = { navController.navigate(AppRoutes.HOME) }
                )
            }

            Spacer(modifier = Modifier.height(2.dp))
            AppTextField(
                value = goalDescription,
                onValueChange = { goalDescription =  it },
                placeholder = "Goal Description, ex. running",
            )

            Spacer(modifier = Modifier.height(2.dp))
            AppTextField(
                value = goalDuration,
                onValueChange = { goalDuration =  it },
                placeholder = "Goal Duration in minutes, ex. 30",
            )

            /*
            Spacer(modifier = Modifier.height(2.dp))
            FrequencyInputField(
                selectedFrequency = frequency,
                onFrequencyChange = { newFrequency ->
                    frequency = newFrequency
                }
            ) */

            Spacer(modifier = Modifier.height(2.dp))
            PeriodInputField(
                selectedPeriod = period,
                onPeriodChange = { newPeriod ->
                    period = newPeriod
                }
            )

            Spacer(modifier = Modifier.height(24.dp))
            AppButton(
                onClick = {
                    goalViewModel.save(goalDuration.toInt(), goalDescription, period)
                },
                text = "CREATE NEW GOAL"
            )

            if (showDialog) {
                AppAlertDialog(
                    showDialog = true,
                    title = "😊",
                    confirmButtonText = "OK",
                    onDismiss = { showDialog = false },
                    onConfirm = { showDialog = false },
                    message = "Goal is successfully added to your diary."
                )
            }
        }
    }
}
