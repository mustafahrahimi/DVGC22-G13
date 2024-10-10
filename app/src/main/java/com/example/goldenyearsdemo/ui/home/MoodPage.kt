package com.example.goldenyearsdemo.ui.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.goldenyearsdemo.data.models.User
import com.example.goldenyearsdemo.data.repository.AuthRepository
import com.example.goldenyearsdemo.navigation.AppRoutes
import com.example.goldenyearsdemo.ui.auth.models.AuthState
import com.example.goldenyearsdemo.ui.customComposable.AppAlertDialog
import com.example.goldenyearsdemo.ui.customComposable.AppCloseButton
import com.example.goldenyearsdemo.ui.home.models.MoodState
import com.example.goldenyearsdemo.ui.home.models.MoodViewModel
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryGreen
import com.example.goldenyearsdemo.ui.theme.primaryRed
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack
import com.example.goldenyearsdemo.ui.theme.primaryWhite
import com.example.goldenyearsdemo.ui.theme.secondaryGreen

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MoodPage(navController: NavController, moodViewModel: MoodViewModel) {
    val authRepo: AuthRepository = AuthRepository()
    val userModel: User = remember { User(authRepo.getUserId()) }

    val moodState by moodViewModel.moodState.collectAsState()


    LaunchedEffect(moodState) {
        when (moodState) {
            is MoodState.Success -> {
                moodViewModel.resetState()
                navController.navigate(AppRoutes.HOME) {
                    popUpTo(navController.graph.startDestinationId) { inclusive = true }
                }
            }
            else -> { /* Idle and Error state cases handled separately below */ }
        }
    }

    Scaffold(
        Modifier.padding(top = 36.dp),
        bottomBar = { BottomNavigationBar(navController = navController) },
        content = { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(primaryWhite)
            ) {
                HeaderSection(navController = navController, userModel = userModel)
                MoodSelection(navController = navController, moodViewModel = moodViewModel)
                Spacer(modifier = Modifier.padding(24.dp))
                MoodInputSection(navController = navController, moodViewModel = moodViewModel)
            }
        }
    )
}

data class Mood(
    val name: String,
    val emoji: String,
    val score: Int
)

val moods = listOf(
    Mood("Happy", "😊", 4),
    Mood("Active", "🤓", 2),
    Mood("Satisfied", "☺️", 2),
    Mood("Energetic", "🤩", 3),
    Mood("Relaxed", "😌", 1),
    Mood("Neutral", "😐", 0),
    Mood("Worried", "😟", -1),
    Mood("Frustrated", "😠", -2),
    Mood("Tired", "😴", -3),
    Mood("Sad", "😔", -4)
)

@Composable
fun MoodSelection(navController: NavController, moodViewModel: MoodViewModel) {

    var score by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(secondaryGreen)
            .height(396.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {

        Spacer(modifier = Modifier.padding(4.dp))

        AppCloseButton(
            onClick = { navController.navigate(AppRoutes.HOME) }
        )

        Spacer(modifier = Modifier.padding(48.dp))

        Text(
            text = "How are you feeling today?",
            fontFamily = poppinsFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            color = primaryTextBlack,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Spacer(modifier = Modifier.padding(8.dp))

        LazyHorizontalGrid(
            rows = GridCells.Fixed(2),
            modifier = Modifier.height(150.dp)
        ) {
            items(moods) { mood ->
                MoodIcon(
                    mood = mood,
                    onClick = { moodViewModel.setMood(mood.score)}
                )
            }
        }
    }
}

@Composable
fun MoodIcon(mood: Mood, onClick: (Int) -> Unit) {

    var moodClicked by remember { mutableStateOf(false) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(8.dp)
            .clickable {
                onClick(mood.score)
                moodClicked = !moodClicked
            }
    ) {
        Text(
            text = mood.emoji,
            fontSize = if (moodClicked) 42.sp else 30.sp,
        )
        Text(
            text = mood.name,
            fontSize = 13.sp,
            fontFamily = poppinsFontFamily,
            color = primaryTextBlack,
            modifier = Modifier
                .background(color = primaryWhite)
                .padding(2.dp)
        )
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MoodInputSection(navController: NavController, moodViewModel: MoodViewModel) {
    var moodMessage by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }

    Column (
        modifier = Modifier
            .padding(start = 16.dp, end = 16.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Describe how you feel today!",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = poppinsFontFamily,
            color = primaryTextBlack,
        )

        Spacer(modifier = Modifier.padding(4.dp))

        val focusManager = LocalFocusManager.current
        TextField(
            value = moodMessage,
            onValueChange = { moodMessage = it },
            placeholder = null,
            modifier = Modifier
                .height(96.dp)
                .border(0.2.dp, primaryGreen)
                .fillMaxSize()
                .background(primaryWhite)
                .clickable { focusManager.clearFocus() },

            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next
            ),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = primaryWhite,
                unfocusedContainerColor = primaryWhite,
                cursorColor = primaryGreen,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            textStyle = TextStyle(
                fontSize = 16.sp,
                fontFamily = poppinsFontFamily,
                color = primaryTextBlack,
            ),
        )

        Spacer(modifier = Modifier.padding(6.dp))

        Box(
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Button(
                onClick = {
                    //showDialog = true
                    moodViewModel.save(moodMessage)
                },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = primaryGreen),
                modifier = Modifier
                    .height(38.dp)
                    .width(94.dp)
            ) {
                Text(
                    text = "SEND",
                    style = TextStyle(
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = poppinsFontFamily,
                        color = primaryWhite,
                    )
                )
            }
        }

        if (showDialog) {
            AppAlertDialog(
                showDialog = true,
                title = "😊",
                confirmButtonText = "OK",
                onDismiss = { showDialog = false },
                onConfirm = { showDialog = false },
                message = "Message is successfully added to your mode diary."
            )
        }

        Spacer(modifier = Modifier.padding(12.dp))

        /*
        Box(
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Button(
                onClick = { navController.navigate(AppRoutes.HOME) },
                shape = CircleShape,
                contentPadding = PaddingValues(0.dp),
                colors = ButtonDefaults.buttonColors(containerColor = primaryGreen),
                modifier = Modifier.size(62.dp),
            ) {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = "Home",
                    tint = primaryWhite,
                    modifier = Modifier.size(32.dp)
                )
            }
        } */
    }
}
