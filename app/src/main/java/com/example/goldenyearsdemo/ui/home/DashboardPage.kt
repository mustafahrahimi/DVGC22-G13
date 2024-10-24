package com.example.goldenyearsdemo.ui.home

import android.os.Build
import android.text.TextPaint
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.goldenyearsdemo.data.repository.AuthRepository
import com.example.goldenyearsdemo.ui.customComposable.FrequencyButton
import com.example.goldenyearsdemo.ui.theme.poppinsFontFamily
import com.example.goldenyearsdemo.ui.theme.primaryGreen
import com.example.goldenyearsdemo.ui.theme.primaryTextBlack
import com.example.goldenyearsdemo.ui.theme.primaryWhite
import com.example.goldenyearsdemo.ui.theme.secondaryGreen
import com.example.goldenyearsdemo.ui.theme.secondaryTextBlack
import kotlin.random.Random

@Composable
fun DashboardPage(navController: NavController) {
    val authRepo: AuthRepository = AuthRepository()

    var selectedFrequency by remember { mutableStateOf("Weekly") }

    Scaffold(
        Modifier
            .padding(top = 36.dp)
            .background(primaryWhite),
        bottomBar = { BottomNavigationBar(navController = navController) },
        content = { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(primaryWhite)
                    .padding(start = 26.dp, end = 26.dp, top = 52.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Dashboard",
                    modifier = Modifier
                        .align(Alignment.Start)
                        .padding(start = 4.dp),
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(modifier = Modifier.padding(8.dp))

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

                Spacer(modifier = Modifier.padding(8.dp))

                when(selectedFrequency) {
                    "Daily" -> Text(text = "Daily Composable", style = MaterialTheme.typography.bodyLarge)
                    "Weekly" -> WeeklyData()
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

@Composable
fun WeeklyData() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding()
            .background(primaryWhite),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ActivitySummary(
            successRate = 98,
            completed = 125,
            pointsEarned = 544,
            bestDailyStreak = 12,
            favoriteActivity = "Running"
        )

        Spacer(modifier = Modifier.height(8.dp))

        SuccessRateGraph(
            graphTitle = "Weekly Success Rate Graph",
            xAxisList = (1..7).map { it.toFloat() },
            yAxisList = List(7) { Random.nextFloat() * 100 }
        )

        Spacer(modifier = Modifier.height(8.dp))

        MoodData()
    }
}


@Composable
fun ActivitySummary(
    successRate: Int,
    completed: Int,
    pointsEarned: Int,
    bestDailyStreak: Int,
    favoriteActivity: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(2.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        ),
        colors =  CardDefaults.cardColors(
            containerColor = primaryWhite
        ),

    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "All Activities Summary",
                style = MaterialTheme.typography.displaySmall
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row (
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(72.dp)
            ) {
                Column() {
                    Text(
                        text = "SUCCESS RATE",
                        style = MaterialTheme.typography.bodySmall,
                        color = secondaryTextBlack,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = "% $successRate",
                        style = MaterialTheme.typography.titleSmall,
                        color = primaryGreen
                    )
                }
                Column() {
                    Text(
                        text = "COMPLETED",
                        style = MaterialTheme.typography.bodySmall,
                        color = secondaryTextBlack,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = "$completed",
                        style = MaterialTheme.typography.titleSmall,
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row (
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(60.dp)
            ) {
                Column() {
                    Text(
                        text = "POINTS EARNED",
                        style = MaterialTheme.typography.bodySmall,
                        color = secondaryTextBlack,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = "$pointsEarned",
                        style = MaterialTheme.typography.titleSmall,
                        color = primaryGreen
                    )
                }
                Column() {
                    Text(
                        text = "BEST DAILY STREAK",
                        style = MaterialTheme.typography.bodySmall,
                        color = secondaryTextBlack,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = "$bestDailyStreak",
                        style = MaterialTheme.typography.titleSmall,
                    )
                }
            }
        }
    }
}


@Composable
fun LinearGraph(
    xList: List<Float>,
    yList: List<Float>,
    modifier: Modifier = Modifier
) {
    if (xList.size != yList.size || xList.isEmpty()) {
        return
    }

    Canvas(modifier = modifier) {
        val canvasWidth = size.width
        val canvasHeight = size.height

        val minX = xList.minOrNull() ?: 0f
        val maxX = xList.maxOrNull() ?: 0f
        val minY = yList.minOrNull() ?: 0f
        val maxY = yList.maxOrNull() ?: 0f

        val path = Path()

        for (i in xList.indices) {
            val x = ((xList[i] - minX) / (maxX - minX)) * canvasWidth
            val y = canvasHeight - ((yList[i] - minY) / (maxY - minY)) * canvasHeight

            if (i == 0) {
                path.moveTo(x, y)
            } else {
                path.lineTo(x, y)
            }
        }

        drawPath(
            path = path,
            color = primaryGreen,
            style = androidx.compose.ui.graphics.drawscope.Stroke(width = 5f)
        )

        val textPaint = TextPaint().apply {
            color = android.graphics.Color.BLACK
            textSize = 30f
        }

        for (i in xList.indices) {
            val x = ((xList[i] - minX) / (maxX - minX)) * canvasWidth
            val label = xList[i].toInt().toString()

            drawContext.canvas.nativeCanvas.drawText(
                label,
                x,
                canvasHeight + 30f,
                textPaint
            )
        }

        val yLabels = listOf(0f, 25f, 50f, 75f, 100f)

        for (i in yLabels.indices) {
            val y = size.height - ((yLabels[i] - minY) / (maxY - minY)) * canvasHeight

            drawContext.canvas.nativeCanvas.drawText(
                yLabels[i].toInt().toString(),
                canvasWidth - 40f,
                y,
                textPaint
            )
        }
    }
}

@Composable
fun SuccessRateGraph(
    graphTitle: String,
    xAxisList: List<Float>,
    yAxisList: List<Float>
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(2.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        ),
        colors =  CardDefaults.cardColors(
            containerColor = primaryWhite
        ),
        )
    {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 16.dp)
        ) {
            Text(
                text = graphTitle,
                style = MaterialTheme.typography.displaySmall
            )

            Spacer(modifier = Modifier.height(16.dp))

            LinearGraph(
                xList = xAxisList,
                yList = yAxisList,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            )
        }
    }
}

@Composable
fun MoodData(

) {
    Card(
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        ),
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(2.dp),
        colors =  CardDefaults.cardColors(
            containerColor = primaryWhite
        ),
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Most Frequent Mood", style = MaterialTheme.typography.titleSmall)
            Spacer(modifier = Modifier.weight(1f))
            Text(text = "😊", fontSize = 24.sp)
        }
    }
}


