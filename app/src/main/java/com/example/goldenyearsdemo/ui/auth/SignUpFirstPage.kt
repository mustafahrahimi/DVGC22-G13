package com.example.goldenyearsdemo.ui.auth

import android.icu.text.SimpleDateFormat
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.goldenyearsdemo.navigation.AppRoutes
import com.example.goldenyearsdemo.ui.customComposable.AppAlertDialog
import com.example.goldenyearsdemo.ui.customComposable.AppButton
import com.example.goldenyearsdemo.ui.customComposable.AppTextField
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryGreen
import com.example.goldenyearsdemo.ui.theme.primaryGrey
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack
import java.util.Locale

@Composable

fun SignUpFirstPage(
    navController: NavController,
    authViewModel: AuthViewModel = viewModel(),
    signUpViewModel: SignUpViewModel
) {
    var fullName by remember { mutableStateOf(signUpViewModel.fullName) }
    var contactNumber by remember { mutableStateOf(signUpViewModel.contactNumber) }
    var dateOfBirth by remember { mutableStateOf(signUpViewModel.dateOfBirth) }
    var identity by remember { mutableStateOf(signUpViewModel.identity) }
    var isDataCompletionValid by remember { mutableStateOf(true) }
    var isDateFormatValid by remember { mutableStateOf(true) }

    Surface(
        modifier = Modifier
            .fillMaxSize(),
        color = Color.White
    ) {
        Column(
            modifier = Modifier
                .padding(start = 26.dp, end = 26.dp, top = 154.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Title
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = "Create a new account",
                fontFamily = poppinsFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
                color = primaryTextBlack
            )

            Spacer(modifier = Modifier.height(36.dp))

            // Full name Input
            AppTextField(
                value = fullName,
                onValueChange = { fullName = it },
                placeholder = "Full name",
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Person,
                        contentDescription = "Person Icon"
                    )
                }
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Date Of Birth
            AppTextField(
                value = dateOfBirth,
                onValueChange = {
                        input ->
                    dateOfBirth = input
                    isDateFormatValid = validateDate(input)
                },
                placeholder = "Date Of Birth",
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.DateRange,
                        contentDescription = "Date of birth Icon"
                    )
                },
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                )
            )

            if (!isDateFormatValid) {
                val dateFormatMsg: String = "Please input the date in yyyy/mm/dd format."
                Text(
                    text = dateFormatMsg,
                    color = primaryGreen,
                    fontFamily = poppinsFontFamily,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.padding(8.dp))

            // Gender
            AppTextField(
                value = identity,
                onValueChange = { identity = it },
                placeholder = "Identity",
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Favorite,
                        contentDescription = "Gender Icon"
                    )
                },
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Phone Number
            AppTextField(
                value = contactNumber,
                onValueChange = { contactNumber = it },
                placeholder = "Phone Number",
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Phone,
                        contentDescription = "Phone number Icon"
                    )
                },
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Continue Button
            AppButton(
                onClick = {
                    if (validDataCompletion(fullName, contactNumber, dateOfBirth, identity)
                    ) {
                        navController.navigate(AppRoutes.SIGN_UP_2)
                    } else {
                        isDataCompletionValid = !isDataCompletionValid
                    }
                },
                text = "CONTINUE"
            )

            if (!isDataCompletionValid) {
                val dialogMessage: String = "Please ensure all fields are filled out correctly before proceeding."
                AppAlertDialog(
                    showDialog = true,
                    title = "!",
                    message = dialogMessage,
                    confirmButtonText = "OK",
                    onConfirm = {
                               navController.navigate(AppRoutes.SIGN_UP_1)
                    },
                    onDismiss = {}
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Already have an account?",
                    fontFamily = poppinsFontFamily,
                    fontSize = 16.sp,
                    color = primaryGrey
                )

                TextButton(
                    onClick = {
                        navController.navigate(AppRoutes.SIGN_IN)
                    },
                ) {
                    Text(
                        text = "SIGN IN",
                        fontFamily = poppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = primaryGreen
                    )
                }
            }
        }
    }
}

fun validDataCompletion(
    fullName: String, contactNumber: String,
    dateOfBirth: String, identity: String
): Boolean {
    return (
            fullName.isNotEmpty() && contactNumber.isNotEmpty()
            && (dateOfBirth.isNotEmpty() && validateDate(dateOfBirth)) && identity.isNotEmpty()
    )
}

fun validateDate(date: String): Boolean {
    return try {
        val sdf = SimpleDateFormat("yyyy/MM/dd", Locale.getDefault())
        sdf.isLenient = false
        sdf.parse(date) != null
    } catch (e: Exception) {
        false
    }
}


