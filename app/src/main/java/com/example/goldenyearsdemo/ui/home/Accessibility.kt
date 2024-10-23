package com.example.goldenyearsdemo.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryGreen
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack
import com.example.goldenyearsdemo.ui.theme.primaryWhite
import com.example.goldenyearsdemo.ui.theme.secondaryTextBlack
import com.example.goldenyearsdemo.ui.theme.secondaryWhite

@Composable
fun AccessibilityPage(
    textSizeToggled: Boolean,
    onTextSizeToggleChange: (Boolean) -> Unit,
    navController: NavController
) {
    var buttonSizeToggled by remember { mutableStateOf(false) }

    Scaffold (
        Modifier
            .padding(top = 36.dp)
            .background(primaryWhite),
        bottomBar = { BottomNavigationBar(navController = navController) },
        content = { padding ->
            Column (
                modifier = Modifier
                    .fillMaxSize()
                    .background(primaryWhite)
                    .padding(padding)
                    .padding(start = 26.dp, end = 26.dp, top = 52.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    modifier = Modifier
                        .align(Alignment.Start)
                        .padding(start = 4.dp),
                    text = "Accessibility",
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(modifier = Modifier.padding(16.dp))

                Card (
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 4.dp, end = 4.dp),
                    shape = RoundedCornerShape(2.dp),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 1.dp
                    ),
                    colors =  CardDefaults.cardColors(
                        containerColor = primaryWhite
                    ),
                ) {
                    Row (
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .padding(start = 16.dp, end = 16.dp)
                            .fillMaxWidth()
                    ) {
                        Text(
                            text = "Large Text",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Spacer(modifier = Modifier.weight(1f))
                        Switch(
                            checked = textSizeToggled,
                            onCheckedChange = { isChecked ->
                                onTextSizeToggleChange(isChecked)
                            },
                            colors = SwitchDefaults.colors(
                                checkedTrackColor = primaryGreen,
                                uncheckedTrackColor = secondaryWhite,
                                checkedIconColor = primaryGreen,
                                uncheckedIconColor = secondaryTextBlack,
                                checkedThumbColor = primaryWhite,
                                uncheckedThumbColor = secondaryTextBlack
                            )
                        )
                    }

                    Spacer(modifier = Modifier.padding(8.dp))

                    Row (
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .padding(start = 16.dp, end = 16.dp)
                            .fillMaxWidth()
                    ) {
                        Text(
                            text = "Large Button",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Spacer(modifier = Modifier.weight(1f))
                        Switch(
                            checked = buttonSizeToggled,
                            onCheckedChange = { buttonSizeToggled = it },
                            colors = SwitchDefaults.colors(
                                checkedTrackColor = primaryGreen,
                                uncheckedTrackColor = secondaryWhite,
                                checkedIconColor = primaryGreen,
                                uncheckedIconColor = secondaryTextBlack,
                                checkedThumbColor = primaryWhite,
                                uncheckedThumbColor = secondaryTextBlack
                            )
                        )
                    }
                }
            }
        }
    )

}


