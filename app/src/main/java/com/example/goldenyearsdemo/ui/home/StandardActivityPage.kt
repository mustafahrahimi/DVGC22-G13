package com.example.goldenyearsdemo.ui.home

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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.goldenyearsdemo.navigation.AppRoutes
import com.example.goldenyearsdemo.ui.customComposable.AppButton
import com.example.goldenyearsdemo.ui.customComposable.AppCloseButton
import com.example.goldenyearsdemo.ui.customComposable.AppTextField
import com.example.goldenyearsdemo.ui.customComposable.PeriodInputField
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack
import com.example.goldenyearsdemo.ui.theme.primaryWhite

@Composable
fun StandardActivityPage(
    navController: NavController
) {

    var period by remember { mutableStateOf("") }
    var duration by remember { mutableStateOf("") }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(primaryWhite)
            .padding(top = 16.dp)
    ) {
        Column (
            modifier = Modifier
                .background(primaryWhite)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Row(
                modifier = Modifier
                    .background(primaryWhite)
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Plan Your Standard Activity",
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

            Spacer(modifier = Modifier.height(24.dp))

            AppTextField(
                value = duration,
                onValueChange = { duration = it },
                placeholder = "Activity Duration in minutes, ex. 30",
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
                    // Call the create activity function here?
                },
                text = "PLAN NEW ACTIVITY"
            )

        }
    }
}