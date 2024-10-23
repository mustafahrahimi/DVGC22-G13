package com.example.goldenyearsdemo.ui.home

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack
import com.example.goldenyearsdemo.ui.theme.primaryWhite
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.toObject


data class User(
    val name: String = "",
    val value: Int = 0
)

fun fetchUsers(onUsersFetched: (List<User>) -> Unit) {
    val firestore = FirebaseFirestore.getInstance()

    firestore.collection("gpdr_data")
        .get()
        .addOnSuccessListener { gpdrResult ->
            val nameMap = gpdrResult.documents.associate { document ->
                val userId = document.id
                val name = document.getString("name") ?: ""
                userId to name
            }

            firestore.collection("mood_logs")
                .get()
                .addOnSuccessListener { moodLogsResult ->
                    val users = moodLogsResult.documents.mapNotNull { document ->
                        val userId = document.getString("user_id")
                        val value = document.getLong("value")?.toInt() ?: 0

                        val name = nameMap[userId]
                        if (name != null) {
                            User(name, value)
                        } else {
                            null
                        }
                    }
                    val sortedUsers = users.sortedByDescending { it.value }
                    onUsersFetched(sortedUsers)
                }
        }
}

@Composable
fun LeaderboardPage(navController: NavController) {

    var users by remember { mutableStateOf<List<User>>(emptyList()) }

    LaunchedEffect(Unit) {
        fetchUsers(
            onUsersFetched = {
                users = it
            })
    }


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

                Text(
                    text = "Leaderboard Page",
                    style = MaterialTheme.typography.bodyLarge
                )


                Spacer(modifier = Modifier.size(30.dp))

                Text(
                    text = "TOP 10 LEADERS",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    fontFamily = poppinsFontFamily,
                    color = primaryTextBlack,
                    textAlign = TextAlign.Left
                )

                Spacer(modifier = Modifier.size(20.dp))

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    itemsIndexed(users) { index, user ->
                        LeaderboardItem(user = user, rank = index + 1)
                    }
                }
            }
        }
    )
}

@Composable
fun LeaderboardItem(user: User, rank: Int) {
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
                    .background(if (rank == 1) Color.Green else Color.LightGray),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = rank.toString(),
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = if (rank == 1) Color.White else Color.Black
                )
            }

            Spacer(modifier = Modifier.size(16.dp))

            Column {
                Text(
                    text = user.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    fontFamily = poppinsFontFamily,
                    color = primaryTextBlack
                )

                Text(
                    text = "${user.value} Points",
                    fontWeight = FontWeight.Normal,
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }
        }


        if (rank == 1) {
            Icon(
                imageVector = Icons.Filled.Star,
                contentDescription = "Trophy",
                tint = Color.Green,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}