package com.example.goldenyearsdemo.ui.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import com.example.goldenyearsdemo.data.models.User
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryGreen
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack
import com.example.goldenyearsdemo.ui.theme.primaryWhite
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HeaderSection(userModel: User) {
    val user by userModel.attributes.collectAsState()
    val reminderMessages = listOf(
        "Doctor's appointment at 3:00 PM",
        "Pick up dry cleaning",
        "Call mom",
        "Water the plants",
        "Finish reading the book",
        "Workout session at 7:00 PM",
        "Renew car insurance",
        "Walk the dog",
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = getCurrentDate(),
            fontFamily = poppinsFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp,
            color = primaryTextBlack
        )

        Row (
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Hello, ",
                fontFamily = poppinsFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                color = primaryTextBlack
            )
            Text(
                text = "${user["name"]}!",
                fontFamily = poppinsFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                color = primaryGreen
            )

            Spacer(modifier = Modifier.weight(1f))

            NotificationBell(notificationCount = 8, reminderMessages = reminderMessages)
        }
    }
}

@Composable
fun NotificationBell(
    notificationCount: Int,
    reminderMessages: List<String>,
) {
    var menuExpanded by remember { mutableStateOf(false) }

    Box {
        BadgedBox(
            badge = {
                if (notificationCount > 0) {
                    Badge (
                        containerColor = primaryGreen,
                        contentColor = primaryWhite,
                        modifier = Modifier
                            .size(20.dp)
                            .align(Alignment.Center)
                    ) {
                        Text(
                            text = notificationCount.toString(),
                            fontFamily = poppinsFontFamily,
                            fontSize = 13.sp,
                        )
                    }
                }
            }
        ) {
            IconButton(
                onClick = { menuExpanded = !menuExpanded },
                modifier = Modifier.size(42.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = "Notification Bell"
                )
            }
        }

        DropdownMenu(
            modifier = Modifier.background(primaryWhite),
            expanded = menuExpanded,
            onDismissRequest = { menuExpanded = false }
        ) {
            reminderMessages.forEach { message ->
                DropdownMenuItem(
                    onClick = { menuExpanded = false },
                    text = { Text(
                        text = message,
                        fontFamily = poppinsFontFamily,
                        fontWeight = FontWeight.Medium,
                        fontSize = 16.sp,
                        color = primaryTextBlack
                    ) }
                )
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
fun getCurrentDate(): String {
    val formatter = DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy")
    val now = LocalDateTime.now()
    return formatter.format(now)
}



