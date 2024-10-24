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
import com.example.goldenyearsdemo.ui.customComposable.AppTextField
import com.example.goldenyearsdemo.ui.customComposable.PeriodInputField
import com.example.goldenyearsdemo.ui.customComposable.TypeInputField
import com.example.goldenyearsdemo.ui.home.models.ActivityViewModel
import com.example.goldenyearsdemo.ui.home.models.GoalState
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack
import com.example.goldenyearsdemo.ui.theme.primaryWhite
import com.example.goldenyearsdemo.ui.theme.secondaryGreen


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CreateNewActivity(
    navController: NavController,
    authViewModel: AuthViewModel = viewModel(),
    activityViewModel: ActivityViewModel = ActivityViewModel()
) {
    var showAddedSuccessfullyDialog by remember { mutableStateOf(false) }
    var showFailedToAddDialog by remember { mutableStateOf(false) }
    var activityDescription by remember { mutableStateOf("") }
    var activityDuration by remember { mutableStateOf("") }
    var activityType by remember { mutableStateOf("Social") }
    var period by remember { mutableStateOf("Daily") }

    val activityState by activityViewModel.activityState.collectAsState()

    LaunchedEffect(activityState) {
        when (activityState) {
            is GoalState.Success -> {
                activityViewModel.resetState()
                showAddedSuccessfullyDialog = true
            }

            is GoalState.Error -> {
                activityViewModel.resetState()
                showFailedToAddDialog = false
            }

            else -> {
                /* Handle error loading... */
            }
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
                    text = "Plan Your Next Activity",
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
                value = activityDescription,
                onValueChange = { activityDescription = it },
                placeholder = "Activity Description, ex. reading",
            )

            Spacer(modifier = Modifier.height(2.dp))
            AppTextField(
                value = activityDuration,
                onValueChange = { activityDuration = it },
                placeholder = "Activity Duration in minutes, ex. 30",
            )

            Spacer(modifier = Modifier.height(2.dp))
            TypeInputField(
                selectedType = activityType,
                onTypeChange = { newActivityType ->
                    activityType = newActivityType
                }
            )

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
                    activityViewModel.save(
                        activityDescription,
                        activityDuration,
                        activityType,
                        period
                    )
                },
                text = "PLAN NEW ACTIVITY"
            )

            if (showAddedSuccessfullyDialog) {
                AppAlertDialog(
                    showDialog = showAddedSuccessfullyDialog,
                    showButton = false,
                    title = "😊",
                    confirmButtonText = "OK",
                    onDismiss = { showAddedSuccessfullyDialog = false },
                    onConfirm = {
                        navController.navigate(AppRoutes.HOME) {
                            popUpTo(navController.graph.startDestinationId) { inclusive = true }
                        }
                        showAddedSuccessfullyDialog = false
                    },
                    message = "Activity is successfully added to your diary."
                )
            }
            if (showFailedToAddDialog) {
                AppAlertDialog(
                    showDialog = showFailedToAddDialog,
                    title = "😊",
                    confirmButtonText = "OK",
                    onDismiss = { showFailedToAddDialog = false },
                    onConfirm = { showFailedToAddDialog = false },
                    message = "Please fill out the form properly to proceed."
                )
            }
        }
    }
}

fun isFormValid(description: String, duration: String) :Boolean {
    return description.isNotEmpty() && duration.isNotEmpty()
}