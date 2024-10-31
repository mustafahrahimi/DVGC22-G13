package com.example.goldenyearsdemo.ui.customComposable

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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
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
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.goldenyearsdemo.R
import com.example.goldenyearsdemo.data.models.Activity
import com.example.goldenyearsdemo.ui.home.models.GoalState
import com.example.goldenyearsdemo.ui.home.models.HomeViewModel
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryButtonGrey
import com.example.goldenyearsdemo.ui.theme.primaryGreen
import com.example.goldenyearsdemo.ui.theme.primaryGrey
import com.example.goldenyearsdemo.ui.theme.primaryRed
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack
import com.example.goldenyearsdemo.ui.theme.primaryWhite
import com.example.goldenyearsdemo.ui.theme.secondaryGreen
import com.example.goldenyearsdemo.ui.theme.secondaryTextBlack
import com.example.goldenyearsdemo.ui.theme.secondaryWhite

@Composable
fun AppTextField(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    leadingIcon: @Composable (() -> Unit)? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    colors: TextFieldColors = TextFieldDefaults.colors(
        unfocusedContainerColor = Color.Transparent,
        focusedContainerColor = Color.Transparent,
        disabledContainerColor = Color.Transparent,
        cursorColor = primaryGreen,
        focusedIndicatorColor = Color.Transparent,
        unfocusedIndicatorColor = Color.Transparent,
        disabledIndicatorColor = Color.Transparent,
        errorIndicatorColor = Color.Transparent,
        errorCursorColor = primaryGreen
    ),
    textStyle: TextStyle = MaterialTheme.typography.bodySmall,
    readOnly: Boolean = false,
    enabled: Boolean = true
) {

    val focusManager = LocalFocusManager.current
    TextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .fillMaxWidth()
            .background(color = secondaryWhite)
            .padding(vertical = 8.dp)
            .clickable { focusManager.clearFocus() },
        placeholder = {
            Text(
                text = placeholder,
                style = MaterialTheme.typography.bodySmall,
                color = secondaryTextBlack,
                fontWeight = FontWeight.Normal
            )
        },
        leadingIcon = leadingIcon,
        keyboardOptions = keyboardOptions,
        colors = colors,
        textStyle = textStyle
    )
}

@Composable
fun AppPasswordField(
    value: String,
    onValueChange: (String) -> Unit,
    isPasswordVisible: Boolean,
    onTogglePasswordVisibility: () -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "Password",
    colors: TextFieldColors = TextFieldDefaults.colors(
        unfocusedContainerColor = Color.Transparent,
        focusedContainerColor = Color.Transparent,
        disabledContainerColor = Color.Transparent,
        cursorColor = primaryGreen,
        focusedIndicatorColor = Color.Transparent,
        unfocusedIndicatorColor = Color.Transparent,
        disabledIndicatorColor = Color.Transparent,
        errorIndicatorColor = Color.Transparent,
        errorCursorColor = primaryGreen
    ),
    textStyle: TextStyle = MaterialTheme.typography.bodySmall
) {

    val focusManager = LocalFocusManager.current
    TextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .fillMaxWidth()
            .background(color = secondaryWhite)
            .padding(vertical = 8.dp)
            .clickable { focusManager.clearFocus() },
        placeholder = {
            Text(
                text = placeholder,
                style = MaterialTheme.typography.bodySmall,
                color = secondaryTextBlack,
                fontWeight = FontWeight.Medium
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Filled.Lock,
                contentDescription = "Password Icon"
            )
        },
        trailingIcon = {
            val visibilityToggleImage: Painter = if (isPasswordVisible) {
                painterResource(id = R.drawable.eye_regular)
            } else {
                painterResource(id = R.drawable.eye_slash_regular)
            }
            IconButton(onClick = onTogglePasswordVisibility) {
                Icon(
                    painter = visibilityToggleImage,
                    contentDescription = if (isPasswordVisible) "Hide password" else "Show password",
                    modifier = Modifier
                        .size(36.dp)
                        .padding(8.dp),
                    tint = if (isPasswordVisible) primaryGreen else primaryGrey
                )
            }
        },
        visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
            imeAction = androidx.compose.ui.text.input.ImeAction.Done
        ),
        colors = colors,
        textStyle = textStyle
    )
}

@Composable
fun AppButton(
    onClick: () -> Unit,
    text: String,
    modifier: Modifier = Modifier,
    colors: ButtonColors = ButtonDefaults.buttonColors(containerColor = primaryGreen),
    shape: Shape = RoundedCornerShape(8.dp),
    textStyle: TextStyle = MaterialTheme.typography.labelSmall,
    leadingIcon: (() -> Unit)? = null
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp),
        colors = colors,
        shape = shape
    ) {
        Text(
            text = text,
            style = textStyle,
            fontSize = 18.sp
        )
    }
}

@Composable
fun AppCloseButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = primaryRed,
    iconTint: Color = primaryWhite
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .height(34.dp)
            .width(34.dp),
        contentPadding = PaddingValues(vertical = 0.dp),
        colors = ButtonDefaults.buttonColors(containerColor = containerColor),
        shape = RoundedCornerShape(4.dp)
    ) {
        Icon(
            imageVector = Icons.Rounded.Close,
            contentDescription = "Close",
            tint = iconTint,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
fun AppReturnButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = primaryGreen,
    iconTint: Color = primaryWhite
) {
    Button(
        onClick = {
           onClick()
        },
        modifier = modifier
            .height(30.dp)
            .width(36.dp),
        contentPadding = PaddingValues(vertical = 0.dp),
        colors = ButtonDefaults.buttonColors(containerColor = containerColor),
        shape = RoundedCornerShape(4.dp),
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
            contentDescription = "Close",
            tint = iconTint,
            modifier = Modifier.size(26.dp)
        )
    }
}

@Composable
fun FrequencyInputField(
    selectedFrequency: String,
    onFrequencyChange: (String) -> Unit
) {
    var frequency by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxWidth(),
    ) {
        AppTextField(
            value = "",
            onValueChange = {  },
            placeholder = "Set Frequency",
            modifier = Modifier
                .fillMaxWidth(),
            readOnly = true,
            enabled = false
        )

        Row (
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 8.dp),
            horizontalArrangement =  Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            FrequencyIcon(isSelected = selectedFrequency == "1X", onClick = {onFrequencyChange("1X")}, value = "1X")
            FrequencyIcon(isSelected = selectedFrequency == "2X", onClick = {onFrequencyChange("2X")}, value = "2X")
            FrequencyIcon(isSelected = selectedFrequency == "3X", onClick = {onFrequencyChange("3X")}, value = "3X")
        }
    }
}

@Composable
fun TypeInputField(
    selectedType: String,
    onTypeChange: (String) -> Unit
) {
    var isSelected by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth(),
    ) {
        AppTextField(
            value = "",
            onValueChange = {  },
            placeholder = "TYPE",
            modifier = Modifier
                .fillMaxWidth(),
            readOnly = true,
            enabled = false
        )
        Row (
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 8.dp),
            horizontalArrangement =  Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TypePeriodIcon(isSelected = selectedType == "Social", onClick = {onTypeChange("Social")}, value = "Social")
            TypePeriodIcon(isSelected = selectedType == "Mental", onClick = {onTypeChange("Mental")}, value = "Mental")
            TypePeriodIcon(isSelected = selectedType == "Hobby", onClick = {onTypeChange("Hobby")}, value = "Hobby")
        }
    }
}

@Composable
fun PeriodInputField(
    selectedPeriod: String,
    onPeriodChange: (String) -> Unit
) {
    var isSelected by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth(),
    ) {
        AppTextField(
            value = "",
            onValueChange = {  },
            placeholder = "PERIOD",
            modifier = Modifier
                .fillMaxWidth(),
            readOnly = true,
            enabled = false
        )
        Row (
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 8.dp),
            horizontalArrangement =  Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TypePeriodIcon(isSelected = selectedPeriod == "Daily", onClick = {onPeriodChange("Daily")}, value = "Daily")
            TypePeriodIcon(isSelected = selectedPeriod == "Weekly", onClick = {onPeriodChange("Weekly")}, value = "Weekly")
            TypePeriodIcon(isSelected = selectedPeriod == "Monthly", onClick = {onPeriodChange("Monthly")}, value = "Monthly")
        }
    }
}

@Composable
fun FrequencyIcon(
    isSelected: Boolean,
    onClick: () -> Unit,
    value: String
) {
    IconButton(
        onClick = {
            onClick()
        },
        modifier = Modifier
            .size(32.dp)
            .clip(CircleShape)
            .background(if (isSelected) primaryGreen else primaryButtonGrey)
            .padding(4.dp),
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineSmall
        )
    }
}

@Composable
fun TypePeriodIcon(
    isSelected: Boolean,
    onClick: () -> Unit,
    value: String
) {
    Surface (
        shape = RoundedCornerShape(2.dp),
    ) {
        IconButton(
            onClick = {
                onClick()
            },
            modifier = Modifier
                .width(74.dp)
                .height(32.dp)
                .border(width = 0.5.dp, color = if (isSelected) primaryGreen else secondaryTextBlack, shape = RectangleShape)
                .background(if (isSelected) primaryGreen else primaryWhite)
                .padding(horizontal = 4.dp),
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                color = if (isSelected) primaryWhite else primaryTextBlack
            )
        }
    }
}

@Composable
fun CircularProgressWithPercentage(
    percentage: Float,
    modifier: Modifier = Modifier
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
    ) {
        CircularProgressIndicator(
            progress = { 1f },
            modifier = modifier
                .size(116.dp),
            color = primaryGreen.copy(alpha = 0.35f),
            strokeWidth = 12.dp,
        )
        CircularProgressIndicator(
            progress = { percentage },
            modifier = modifier
                .size(116.dp),
            color = primaryGreen,
            strokeWidth = 12.dp,
        )
        Text(
            text = "${(percentage *  100).toInt()}%",
            fontFamily = poppinsFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp,
            color = primaryGreen
        )
    }
}

@Composable
fun ProgressBox(homeViewModel: HomeViewModel) {

    val todos by remember { homeViewModel.activities }
    val completed by remember { homeViewModel.completedActivities }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(164.dp)
            .padding(start = 16.dp, end = 16.dp)
            .background(secondaryGreen)
        //.border(width = 0.4.dp, color = primaryGreen)
    ) {
        Column (
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CircularProgressWithPercentage(
                percentage = (completed.size.toFloat() / (completed.size + todos.size) ),
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "${completed.size} of ${completed.size + todos.size} habits completed today!",
                style = MaterialTheme.typography.bodySmall
            )

        }
    }
}

@Composable
fun TodoActivityComponentBox(
    name: String,
    isHabitCompleted: Boolean,
    onCheckChange: (Boolean) -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    var showMenu by remember { mutableStateOf(false) }
    var isEditItemSelected by remember { mutableStateOf(false) }
    var isDeleteItemSelected by remember { mutableStateOf(false) }
    var isDescriptionItemSelected by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .height(50.dp)
            .fillMaxWidth()
            .background(if (isHabitCompleted) secondaryGreen else secondaryWhite),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(horizontal =  8.dp, vertical = 4.dp),
            color = if (isHabitCompleted) primaryGreen else primaryTextBlack
        )

        Spacer(modifier = Modifier.weight(1f))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = isHabitCompleted,
                onCheckedChange = { onCheckChange(it) },
                colors = CheckboxDefaults.colors(
                    checkedColor = primaryGreen,
                    uncheckedColor = primaryGrey,
                    checkmarkColor = Color.White
                )
            )

            Spacer(modifier = Modifier.width(2.dp))

            IconButton(onClick = {
                showMenu = true
                isEditItemSelected = false
                isDeleteItemSelected = false
                isDescriptionItemSelected = false
            }) {
                Icon(Icons.Default.MoreVert, contentDescription = "More options")
            }

            DropdownMenu(
                expanded = showMenu,
                onDismissRequest = {
                    showMenu = false
               },
                modifier = Modifier
                    .background(primaryWhite)
                    .padding(end = 4.dp)
            ) {
                DropdownMenuItem(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(if (isDescriptionItemSelected) primaryGreen else primaryWhite),
                    text = {
                        Text(
                            modifier = Modifier.fillMaxWidth(),
                            text = "Description",
                            fontFamily = poppinsFontFamily,
                            fontSize = 15.sp,
                            color = if (isDescriptionItemSelected) primaryWhite else primaryTextBlack
                        )
                    },
                    onClick = {
                        isDescriptionItemSelected = true
                        showMenu = false
                        onEdit()
                    }
                )
                DropdownMenuItem(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(if (isEditItemSelected) primaryGreen else primaryWhite),
                    text = {
                        Text(
                            modifier = Modifier.fillMaxWidth(),
                            text = "Edit",
                            fontFamily = poppinsFontFamily,
                            fontSize = 15.sp,
                            color = if (isEditItemSelected) primaryWhite else primaryTextBlack
                        )
                    },
                    onClick = {
                        isEditItemSelected = true
                        showMenu = false
                        onEdit()
                    }
                )
                DropdownMenuItem(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(if (isDeleteItemSelected) primaryGreen else primaryWhite),
                    text = {
                        Text(
                            modifier = Modifier.fillMaxWidth(),
                            text = "Delete",
                            fontFamily = poppinsFontFamily,
                            fontSize = 15.sp,
                            color = if (isDeleteItemSelected) primaryWhite else primaryTextBlack
                        )
                    },
                    onClick = {
                        isDeleteItemSelected = true
                        showMenu = false
                        onDelete()
                    }
                )
            }
        }
    }
}

@Composable
fun CompletedActivityComponentBox(
    name: String,
) {
    val isHabitCompleted = true
    Row(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .height(50.dp)
            .fillMaxWidth()
            .background(if (isHabitCompleted) secondaryGreen else secondaryWhite),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(horizontal =  8.dp, vertical = 4.dp),
            color = if (isHabitCompleted) primaryGreen else primaryTextBlack
        )

        Spacer(modifier = Modifier.weight(1f))

        Icon(
            imageVector = Icons.Default.Done,
            modifier = Modifier.padding(end = 8.dp),
            contentDescription = "",
            tint = primaryGreen,
        )
    }
}

@RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
@Composable
fun ActivityFocusList(homeViewModel: HomeViewModel = HomeViewModel()) {

    val habitNames by remember { homeViewModel.activities }
    var showAllHabits by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }
    var habitToDelete by remember { mutableStateOf("") }

    val todoState by homeViewModel.todoState.collectAsState()


    LaunchedEffect(todoState) {
        when(todoState) {
            is GoalState.Reload -> {
                homeViewModel.getActivities()
            }

            else -> { /* #TODO */}
        }
    }

    Card (
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 100.dp, max = 524.dp)
            .padding(horizontal = 16.dp, vertical = 24.dp),
        shape = RoundedCornerShape(0.dp),
        colors = CardColors(
            containerColor = primaryWhite,
            contentColor = primaryTextBlack,
            disabledContainerColor = primaryWhite,
            disabledContentColor = primaryTextBlack),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Today's Focus",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.weight(1f))

            if (habitNames.size > 5) {
                TextButton(onClick = { showAllHabits = !showAllHabits }) {
                    Text(
                        text = if (showAllHabits) "Show Less" else "Show All",
                        style = TextStyle(
                            textDecoration = TextDecoration.Underline,
                            fontFamily = poppinsFontFamily,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = primaryGreen
                        ),
                    )
                }
            }
        }

        HorizontalDivider(
            modifier = Modifier
                .padding(horizontal = 18.dp),
            thickness = 0.4.dp
        )

        LazyColumn () {
            val displayedHabits: MutableList<Activity> =  if (showAllHabits) habitNames.toMutableList()
                                                        else habitNames.take(6).toMutableList()
            if (displayedHabits.isNotEmpty()) {
                items(displayedHabits.size) { index ->
                    val activityModel = displayedHabits[index]
                    val activity by activityModel.attributes.collectAsState()

                   Column (
                       modifier = Modifier.padding(vertical = 0.dp)
                   ) {
                       TodoActivityComponentBox(
                           name = activity["desc"].toString(),
                           isHabitCompleted = false,
                           onCheckChange = {
                               activityModel.complete()
                               homeViewModel.reload()
                           },
                           onEdit = {

                           },
                           onDelete = {
                               showDeleteDialog = true
                               habitToDelete = activityModel.docId.toString()
                           }
                       )
                    }
                }
            }
        }
    }

    AppAlertDialog(
        showDialog = showDeleteDialog,
        showDismissButton = true,
        title = "😔",
        message = "Are you sure you want to delete this activity from the list?",
        confirmButtonText = "DELETE",
        onConfirm = {
            Activity.delete(habitToDelete)
            showDeleteDialog = false
            homeViewModel.reload()
        },
        onDismiss = { showDeleteDialog = false }
    )
}

@RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
@Composable
fun ActivityCompletedList(homeViewModel: HomeViewModel = HomeViewModel()) {

    val habitNames by remember { homeViewModel.completedActivities }
    var showAllHabits by remember { mutableStateOf(false) }

    val completedState by homeViewModel.completedState.collectAsState()


    LaunchedEffect(completedState) {
        when (completedState) {
            is GoalState.Reload -> {
                homeViewModel.getCompletedActivities()
            }

            else -> { /* #TODO */
            }
        }
    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 100.dp, max = 524.dp)
            .padding(horizontal = 16.dp, vertical = 24.dp),
        shape = RoundedCornerShape(0.dp),
        colors = CardColors(
            containerColor = primaryWhite,
            contentColor = primaryTextBlack,
            disabledContainerColor = primaryWhite,
            disabledContentColor = primaryTextBlack
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Completed This Period",
                style = MaterialTheme.typography.displaySmall
            )

            Spacer(modifier = Modifier.weight(1f))

            if (habitNames.size > 5) {
                TextButton(onClick = { showAllHabits = !showAllHabits }) {
                    Text(
                        text = if (showAllHabits) "Show Less" else "Show All",
                        style = TextStyle(
                            textDecoration = TextDecoration.Underline,
                            fontFamily = poppinsFontFamily,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = primaryGreen
                        ),
                    )
                }
            }
        }

        HorizontalDivider(
            modifier = Modifier
                .padding(horizontal = 18.dp),
            thickness = 0.4.dp
        )

        LazyColumn() {
            val displayedHabits: MutableList<Activity> =
                if (showAllHabits) habitNames.toMutableList()
                else habitNames.take(6).toMutableList()
            if (displayedHabits.isNotEmpty()) {
                items(displayedHabits.size) { index ->
                    val activityModel = displayedHabits[index]
                    val activity by activityModel.attributes.collectAsState()

                    Column(
                        modifier = Modifier.padding(vertical = 0.dp)
                    ) {
                        CompletedActivityComponentBox(
                            name = activity["desc"].toString()
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsTextButton(
    onClick: () -> Unit,
    icon: ImageVector,
    modifier: Modifier,
    textTitle: String
) {
    TextButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                imageVector = icon,
                contentDescription = "",
                tint = primaryTextBlack,
            )
            Spacer(modifier = Modifier.padding(6.dp))
            Text(
                text = textTitle,
                style = MaterialTheme.typography.titleSmall
            )
            Spacer(modifier = Modifier.weight(1f))
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "",
                tint = primaryTextBlack,
            )
        }
    }
}

@Composable
fun FrequencyButton(
    onClick: () -> Unit,
    buttonClicked: Boolean,
    text: String
) {
    Button(
        onClick = onClick,
        contentPadding = PaddingValues(horizontal = 16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = if (buttonClicked) primaryGreen else primaryWhite),
        shape = RoundedCornerShape(2.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleSmall,
            color = if (buttonClicked) primaryWhite else primaryTextBlack
        )
    }
}


/*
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
        modifier = Modifier
            .background(primaryWhite)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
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
 */
