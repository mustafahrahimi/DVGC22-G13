package com.example.goldenyearsdemo.ui.customComposable

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavController
import com.example.goldenyearsdemo.navigation.AppRoutes
import com.example.goldenyearsdemo.ui.auth.models.AuthState
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryGreen
import com.example.goldenyearsdemo.ui.theme.primaryRed
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack
import com.example.goldenyearsdemo.ui.theme.primaryWhite


@Composable
fun AppAlertDialog(
    showDialog: Boolean,
    showDismissButton: Boolean = false,
    title: String = "!",
    message: String,
    confirmButtonText: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { onDismiss() },
            title = {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = title,
                        fontFamily = poppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 36.sp,
                        color = if (title == "!" || title == "😔")  primaryRed else primaryGreen
                    )
                }
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth(),
                        //.padding(start = 4.dp, end = 4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = message,
                        fontFamily = poppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = primaryTextBlack
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = onConfirm,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    colors = if (title == "!" || title == "😔") ButtonDefaults.buttonColors(containerColor = primaryRed)
                             else ButtonDefaults.buttonColors(containerColor = primaryGreen),
                    shape = RoundedCornerShape(8.dp),
                ) {
                    Text(
                        text = confirmButtonText,
                        fontFamily = poppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = primaryWhite
                    )
                }
            },
            dismissButton =  {
               if (showDismissButton) {
                   TextButton(
                       onClick = { onDismiss() },
                       modifier = Modifier
                   ) {
                       Text(
                           text = "CANCEL",
                           fontFamily = poppinsFontFamily,
                           fontWeight = FontWeight.Bold,
                           fontSize = 16.sp,
                           color = primaryTextBlack,
                           modifier = Modifier
                               .fillMaxWidth()
                               .wrapContentSize(Alignment.Center)
                       )
                   }
               }
            },
            containerColor = primaryWhite
        )
    }
}

@Composable
fun AuthenticationDialog(
    showDialog: Boolean,
    authState: AuthState,
    titles: List<String>,
    onConfirm: () -> Unit,
) {
    if (showDialog) {
        AlertDialog(
            onDismissRequest = {},
            title = {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (authState is AuthState.Error) titles[0] else titles[1],
                        fontFamily = poppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp,
                        color = if (authState is AuthState.Error) primaryRed else primaryGreen
                    )
                }
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth(),
                        //.padding(start = 12.dp, end = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (authState is AuthState.Loading) {
                        CircularProgressIndicator(color = primaryGreen)
                    } else if (authState is AuthState.Error) {
                        Text(
                            text = authState.message,
                            fontFamily = poppinsFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = primaryTextBlack
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = onConfirm,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    colors =
                    if (authState is AuthState.Error) ButtonDefaults.buttonColors(containerColor = primaryRed)
                    else ButtonDefaults.buttonColors(containerColor = primaryGreen),
                    shape = RoundedCornerShape(8.dp),
                ) {
                    Text(
                        text = "OK",
                        fontFamily = poppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = primaryWhite
                    )
                }
            },
            containerColor = primaryWhite
        )
    }
}

@Composable
fun AddActivityDialog(
    showDialog: Boolean,
    leftButtonText: String,
    rightButtonText: String,
    onLeftButtonClick: () -> Unit,
    onRightButtonClick: () -> Unit,
    onCancel: () -> Unit,
) {
    if (showDialog) {
        Dialog(
            onDismissRequest = { }
        ) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = Color.White,
            ) {
                Column(
                    modifier = Modifier
                        .padding(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 4.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {

                    Text(
                        text = "🤓",
                        fontFamily = poppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 46.sp,
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    AppButton(
                        onClick = {
                            onLeftButtonClick()
                        },
                        text = leftButtonText,
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    AppButton(
                        onClick = {
                            onRightButtonClick()
                        },
                        text = rightButtonText
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    TextButton(
                        onClick = { onCancel() }
                    ) {
                        Text(
                            text = "CANCEL",
                            style = TextStyle(
                                fontFamily = poppinsFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = primaryTextBlack
                            )
                        )
                    }
                }
            }
        }
    }
}

