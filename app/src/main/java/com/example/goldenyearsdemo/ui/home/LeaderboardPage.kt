package com.example.goldenyearsdemo.ui.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.goldenyearsdemo.data.repository.AuthRepository
import com.example.goldenyearsdemo.ui.home.models.LeaderboardViewModel
import com.example.goldenyearsdemo.ui.home.models.UserFacade
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryGreen
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack
import com.example.goldenyearsdemo.ui.theme.primaryWhite
import com.example.goldenyearsdemo.ui.theme.secondaryGreen
import com.example.goldenyearsdemo.utils.Utils

@RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
@Composable
fun LeaderboardPage(navController: NavController, leaderboardViewModel: LeaderboardViewModel) {

    val users = leaderboardViewModel.users
    val yourPoints by remember { leaderboardViewModel.yourPoints }

    LaunchedEffect(Unit) {
        leaderboardViewModel.getUsersPoints()
        leaderboardViewModel.getYourPoints()
    }


    val sortedUsers = (users.sortedByDescending { it.score }).take(10)

    val titleText = if (sortedUsers.size > 10) {
        "TOP 10 USERS | WEEK ${Utils.getCurrentWeekNumber()}"
    } else {
        "TOP ${sortedUsers.size} USERS | WEEK ${Utils.getCurrentWeekNumber()}"
    }

    Scaffold(
        Modifier.padding(top = 36.dp),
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
                    text = "Leaderboard",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier
                        .padding(8.dp)
                        .align(Alignment.Start)
                )

                Spacer(modifier = Modifier.size(16.dp))

                ScoreRow(yourPoints = yourPoints)

                Spacer(modifier = Modifier.size(16.dp))

                Text(
                    text = titleText,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier
                        .padding(8.dp)
                        .align(Alignment.Start)
                )

                HorizontalDivider(
                    thickness = 0.4.dp
                )

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    itemsIndexed(sortedUsers) { index, user ->
                        LeaderboardItem(user = user, rank = index + 1)
                    }
                }
            }
        }
    )
}

@Composable
fun ScoreRow(yourPoints: Number) {
    var showPoints by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .padding(8.dp)
            .background(primaryGreen)
            .clickable { showPoints = !showPoints }
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = if (showPoints) "$yourPoints \uD83E\uDE99" else "CLICK HERE TO SEE YOUR POINTS \uD83E\uDE99",
            modifier = Modifier.padding(10.dp),
            style = MaterialTheme.typography.titleSmall,
            color = primaryWhite
        )

        Spacer(modifier = Modifier.padding(2.dp))
    }
}


@Composable
fun LeaderboardItem(user: UserFacade, rank: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .border(width = 0.5.dp, color = primaryGreen, shape = CircleShape)
                    .background(if (rank == 1) primaryGreen else primaryWhite),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = rank.toString(),
                    style = MaterialTheme.typography.bodySmall,
                    color = if (rank == 1) primaryWhite else primaryGreen
                )
            }

            Spacer(modifier = Modifier.size(16.dp))

            Column {
                Text(
                    text = user.name,
                    style = MaterialTheme.typography.titleSmall
                )
                Text(
                    text = "${user.score} Points",
                    fontWeight = FontWeight.Normal,
                    fontSize = 15.sp,
                    color = Color.Gray
                )
            }
        }

        if (rank == 1) {
            Icon(
                imageVector = Icons.Filled.Star,
                contentDescription = "Trophy",
                tint = primaryGreen,
                modifier = Modifier.size(26.dp)
            )
        }
    }
}