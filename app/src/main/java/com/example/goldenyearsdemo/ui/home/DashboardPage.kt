package com.example.goldenyearsdemo.ui.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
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
import com.example.goldenyearsdemo.data.repository.AuthRepository
import com.example.goldenyearsdemo.ui.customComposable.FrequencyButton
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack
import com.example.goldenyearsdemo.ui.theme.primaryWhite

@Composable
fun DashboardPage(navController: NavController) {
    val authRepo: AuthRepository = AuthRepository()

    var selectedFrequency by remember { mutableStateOf("Weekly") }

    Scaffold(
        Modifier
            .background(primaryWhite)
            .padding(top = 36.dp),
        bottomBar = { BottomNavigationBar(navController = navController) },
        content = { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(start = 26.dp, end = 26.dp, top = 52.dp)
                    .background(primaryWhite),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Dashboard",
                    modifier = Modifier
                        .align(Alignment.Start)
                        .padding(start = 4.dp),
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(modifier = Modifier.padding(16.dp))

                FrequencyRow(
                    onDailyClick = {
                        selectedFrequency = "Daily"
                    },
                    onWeeklyClick = {
                        selectedFrequency = "Weekly"
                    },
                    onMonthlyClick = {
                        selectedFrequency = "Monthly"
                    }
                )

                Spacer(modifier = Modifier.padding(4.dp))

                HorizontalDivider(
                    modifier = Modifier,
                    thickness = 0.4.dp
                )

                Spacer(modifier = Modifier.padding(16.dp))

                when(selectedFrequency) {
                    "Daily" -> Text(text = "Daily Composable", style = MaterialTheme.typography.bodyLarge)
                    "Weekly" -> Text(text = "Weekly Composable", style = MaterialTheme.typography.bodyLarge)
                    "Monthly" -> Text(text = "Monthly Composable", style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    )
}

@Composable
fun FrequencyRow(
    onDailyClick: () -> Unit,
    onWeeklyClick: () -> Unit,
    onMonthlyClick: () -> Unit,
) {

    var dailyClicked by remember { mutableStateOf(false) }
    var weeklyClicked by remember { mutableStateOf(true) }
    var monthlyClicked by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier.fillMaxWidth()
    ) {
        FrequencyButton(
            onClick = {
                onDailyClick()
                dailyClicked = true
                weeklyClicked = false
                monthlyClicked = false
            },
            buttonClicked = dailyClicked,
            text = "Daily"
        )

        FrequencyButton(
            onClick = {
                onWeeklyClick()
                weeklyClicked = true
                dailyClicked = false
                monthlyClicked = false
            },
            buttonClicked = weeklyClicked,
            text = "Weekly"
        )

        FrequencyButton(
            onClick = {
                onMonthlyClick()
                monthlyClicked = true
                dailyClicked = false
                weeklyClicked = false
            },
            buttonClicked = monthlyClicked,
            text = "Monthly"
        )
    }
}






