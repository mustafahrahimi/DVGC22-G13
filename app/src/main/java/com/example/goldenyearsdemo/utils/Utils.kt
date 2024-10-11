package com.example.goldenyearsdemo.utils

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import com.google.firebase.Timestamp
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.Date

class Utils {
    companion object {
        @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
        fun getStartOfWeeklyPeriod(date: Timestamp): Timestamp {
            val today = LocalDate.now()
            val creationDate = LocalDate.ofInstant(date.toDate().toInstant(), ZoneId.systemDefault())
            val weeksPassed = ChronoUnit.WEEKS.between(creationDate, today)
            val localDate =creationDate.plusWeeks(weeksPassed)
            val localDateTime = localDate.atStartOfDay()
            val startDate = Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant())
            return Timestamp(startDate)
        }

        @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
        fun getStartOfMonthlyPeriod(date: Timestamp, currentDate: LocalDate = LocalDate.now()): Timestamp {
            val creationDate = LocalDate.ofInstant(date.toDate().toInstant(), ZoneId.systemDefault())
            val monthsSinceCreation = ChronoUnit.MONTHS.between(creationDate.withDayOfMonth(1), currentDate.withDayOfMonth(1))

            val localDate = creationDate.plusMonths(monthsSinceCreation)
            val localDateTime = localDate.atStartOfDay()
            val startDate = Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant())
            return Timestamp(startDate)
        }

        @RequiresApi(Build.VERSION_CODES.O)
        fun convertStringToTimestamp(dateString: String): Timestamp {
            val formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd")
            val localDate = LocalDate.parse(dateString, formatter)
            val localDateTime = localDate.atStartOfDay()
            val date = Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant())
            return Timestamp(date)
        }

        @RequiresApi(Build.VERSION_CODES.O)
        fun getCurrentTime(): String {
            val currentDateTime = LocalDateTime.now(ZoneId.systemDefault())
            val formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd")
            return currentDateTime.format(formatter)
        }
    }
}