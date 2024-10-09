package com.example.goldenyearsdemo.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import com.example.goldenyearsdemo.ui.auth.AuthViewModel
import com.example.goldenyearsdemo.ui.customComposable.AppAlertDialog
import com.example.goldenyearsdemo.ui.customComposable.AppButton
import com.example.goldenyearsdemo.ui.customComposable.AppReturnButton
import com.example.goldenyearsdemo.ui.customComposable.AppTextField
import com.example.goldenyearsdemo.ui.customComposable.FrequencyInputField
import com.example.goldenyearsdemo.ui.customComposable.PeriodInputField
import com.example.goldenyearsdemo.ui.customComposable.TypeInputField
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryGreen
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack
import com.example.goldenyearsdemo.ui.theme.primaryWhite
import com.example.goldenyearsdemo.ui.theme.secondaryGreen


@Composable
fun CreateNewActivity(
    navController: NavController,
    authViewModel: AuthViewModel = viewModel()
) {
    var showDialog by remember { mutableStateOf(false) }
    var activityDescription by remember { mutableStateOf("") }
    var activityDuration by remember { mutableStateOf("") }
    var activityType by remember { mutableStateOf("Social") }
    var frequency by remember { mutableStateOf("1X") }
    var period by remember { mutableStateOf("Daily") }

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

                AppReturnButton(
                    onClick = { navController.navigate(AppRoutes.GOAL_ACTIVITY_SETUP_PAGE) }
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

            /*
            Spacer(modifier = Modifier.height(2.dp))
            FrequencyInputField(
                selectedFrequency = frequency,
                onFrequencyChange = { newFrequency ->
                    frequency = newFrequency
                }
            ) */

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
                    showDialog = true
                },
                text = "PLAN NEW ACTIVITY"
            )

            if (showDialog) {
                AppAlertDialog(
                    showDialog = true,
                    title = "😊",
                    confirmButtonText = "OK",
                    onDismiss = { showDialog = false },
                    onConfirm = { showDialog = false },
                    message = "Activity is successfully added to your diary."
                )
            }
        }
    }
}