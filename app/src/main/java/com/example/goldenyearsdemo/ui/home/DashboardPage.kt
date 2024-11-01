package com.example.goldenyearsdemo.ui.home

import android.text.TextPaint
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.goldenyearsdemo.data.repository.AuthRepository
import com.example.goldenyearsdemo.ui.theme.primaryGreen
import com.example.goldenyearsdemo.ui.theme.primaryWhite
import com.example.goldenyearsdemo.ui.theme.secondaryTextBlack
import kotlin.random.Random

@Composable
fun DashboardPage(navController: NavController) {
    val authRepo: AuthRepository = AuthRepository()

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

                Spacer(modifier = Modifier.padding(4.dp))

                HorizontalDivider(
                    modifier = Modifier,
                    thickness = 0.4.dp
                )

                Spacer(modifier = Modifier.padding(8.dp))

                WeeklyData()
            }
        }
    )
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
        )

        Spacer(modifier = Modifier.height(8.dp))

        MoodGraph(
            graphTitle = "Mood over the week",
            xAxisList =  listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"),
            yAxisList = List(7) { Random.nextFloat() * 100 }
        )

        Spacer(modifier = Modifier.height(8.dp))

        TasksBarChart(
            graphTitle = "Tasks Completed over the week",
            xAxisList = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"),
            yAxisList = listOf(5, 6, 7, 2, 1, 3, 10)
        )
    }
}


@Composable
fun ActivitySummary(
    successRate: Int,
    completed: Int,
    pointsEarned: Int,
    bestDailyStreak: Int,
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
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
        ) {
            Text(
                text = "All Activities Summary",
                style = MaterialTheme.typography.displaySmall
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row (
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(76.dp)
            ) {
                Column() {
                    Text(
                        text = "SUCCESS RATE",
                        style = MaterialTheme.typography.bodySmall,
                        color = secondaryTextBlack,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Normal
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
                        fontWeight = FontWeight.Normal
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
                horizontalArrangement = Arrangement.spacedBy(72.dp)
            ) {
                Column() {
                    Text(
                        text = "POINTS EARNED",
                        style = MaterialTheme.typography.bodySmall,
                        color = secondaryTextBlack,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Normal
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
                        fontWeight = FontWeight.Normal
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
    xLabels: List<String>,
    yList: List<Float>,
    modifier: Modifier = Modifier
) {
    if (xLabels.size != yList.size || xLabels.isEmpty()) {
        return
    }

    Canvas(modifier = modifier) {
        val canvasWidth = size.width
        val canvasHeight = size.height

        val minY = yList.minOrNull() ?: 0f
        val maxY = yList.maxOrNull() ?: 0f

        val path = Path()

        val xSpacing = canvasWidth / (xLabels.size - 0.6f)

        for (i in yList.indices) {
            val x = xSpacing * i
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
            textSize = 32f
        }

        for (i in xLabels.indices) {
            val x = xSpacing * i
            val label = xLabels[i]

            drawContext.canvas.nativeCanvas.drawText(
                label,
                x,
                canvasHeight + 30f,
                textPaint
            )
        }
    }
}


@Composable
fun MoodGraph(
    graphTitle: String,
    xAxisList: List<String>,
    yAxisList: List<Float>
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp),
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
            modifier = Modifier
                .padding(horizontal = 8.dp, vertical = 16.dp)
        ) {
            Text(
                text = graphTitle,
                style = MaterialTheme.typography.displaySmall
            )

            Spacer(modifier = Modifier.height(16.dp))

            LinearGraph(
                xLabels = xAxisList,
                yList = yAxisList,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            )
        }
    }
}

@Composable
fun BarChart(
    xLabels: List<String>,
    yValues: List<Int>,
    modifier: Modifier = Modifier
) {
    if (xLabels.size != yValues.size || xLabels.isEmpty()) {
        return
    }

    Canvas(modifier = modifier) {
        val canvasWidth = size.width
        val canvasHeight = size.height

        val maxY = yValues.maxOrNull()?.toFloat() ?: 1f

        val xSpacing = canvasWidth / xLabels.size
        val barWidth = xSpacing * 0.6f

        val xValueTextPaint = TextPaint().apply {
            color = android.graphics.Color.BLACK
            textSize = 32f
        }

        val barValueTextPaint = TextPaint().apply {
            color = android.graphics.Color.BLACK
            textSize = 30f
            textAlign = android.graphics.Paint.Align.CENTER
        }

        for (i in xLabels.indices) {
            val barHeight = (yValues[i] / maxY) * (canvasHeight * 0.8f)
            val x = xSpacing * i + xSpacing / 2 - barWidth / 2

            drawRect(
                color = primaryGreen,
                topLeft = Offset(x, canvasHeight - barHeight - 40f),
                size = Size(barWidth, barHeight)
            )

            val label = xLabels[i]
            drawContext.canvas.nativeCanvas.drawText(
                label,
                x + barWidth / 6,
                canvasHeight + 20f,
                xValueTextPaint
            )

            val valueLabel = yValues[i].toString()
            drawContext.canvas.nativeCanvas.drawText(
                valueLabel,
                x + barWidth / 2,
                canvasHeight - barHeight - 50f,
                barValueTextPaint
            )

        }
    }
}

@Composable
fun TasksBarChart(
    graphTitle: String,
    xAxisList: List<String>,
    yAxisList: List<Int>
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp),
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
            modifier = Modifier
                .padding(horizontal = 8.dp, vertical = 16.dp)
        ) {
            Text(
                text = graphTitle,
                style = MaterialTheme.typography.displaySmall
            )

            Spacer(modifier = Modifier.height(16.dp))

            BarChart(
                xLabels = xAxisList,
                yValues = yAxisList,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            )
        }
    }
}


