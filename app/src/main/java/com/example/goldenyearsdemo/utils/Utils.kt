package com.example.goldenyearsdemo.utils

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import com.google.firebase.Timestamp
import java.time.DayOfWeek
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.temporal.TemporalAdjusters
import java.time.temporal.WeekFields
import java.util.Date
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
class Utils {
    companion object {
        fun getStartOfWeeklyPeriod(date: Timestamp): Timestamp {
            val today = LocalDate.now()
            val creationDate = LocalDate.ofInstant(date.toDate().toInstant(), ZoneId.systemDefault())
            val weeksPassed = ChronoUnit.WEEKS.between(creationDate, today)
            val localDate =creationDate.plusWeeks(weeksPassed)
            val localDateTime = localDate.atStartOfDay()
            val startDate = Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant())
            return Timestamp(startDate)
        }

        fun getStartOfMonthlyPeriod(date: Timestamp, currentDate: LocalDate = LocalDate.now()): Timestamp {
            val creationDate = LocalDate.ofInstant(date.toDate().toInstant(), ZoneId.systemDefault())
            val monthsSinceCreation = ChronoUnit.MONTHS.between(creationDate.withDayOfMonth(1), currentDate.withDayOfMonth(1))

            val localDate = creationDate.plusMonths(monthsSinceCreation)
            val localDateTime = localDate.atStartOfDay()
            val startDate = Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant())
            return Timestamp(startDate)
        }

        fun getStartOfCurrentWeek(): Timestamp {
            val now = LocalDateTime.now()
            val startOfWeek = now.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
            val zoneId = ZoneId.systemDefault()
            val date = Date.from(startOfWeek.atZone(zoneId).toInstant())
            return Timestamp(date)
        }

        fun getCurrentWeekNumber(): Int {
            val currentDate = LocalDate.now()
            val weekFields = WeekFields.of(Locale.getDefault())
            return currentDate.get(weekFields.weekOfWeekBasedYear())
        }

        fun convertStringToTimestamp(dateString: String): Timestamp {
            val formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd")
            val localDate = LocalDate.parse(dateString, formatter)
            val localDateTime = localDate.atStartOfDay()
            val date = Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant())
            return Timestamp(date)
        }

        fun getCurrentTime(): String {
            val currentDateTime = LocalDateTime.now(ZoneId.systemDefault())
            val formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd")
            return currentDateTime.format(formatter)
        }
    }
}