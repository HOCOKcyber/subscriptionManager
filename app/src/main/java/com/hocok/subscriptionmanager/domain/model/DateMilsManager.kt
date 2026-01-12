package com.hocok.subscriptionmanager.domain.model

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.GregorianCalendar
import java.util.Locale

object DateMilsManager {
    fun convertMillisToDate(millis: Long): String {
        val formatter = SimpleDateFormat("MM/dd/yyyy", Locale.getDefault())
        return formatter.format(Date(millis))
    }

    fun calculateNextPayMils(milliseconds: Long, period: SubscriptionPeriod): Long {
        val calendar = GregorianCalendar().apply {
            timeInMillis = milliseconds
        }
        val days = if (period == SubscriptionPeriod.MONTH) calendar.getActualMaximum(Calendar.DAY_OF_MONTH)
        else if (calendar.isLeapYear(calendar.get(Calendar.YEAR))) 366 else 365
        return days.toLong() * 24 * 60 * 60 * 1000 + milliseconds
    }

    fun getStartAndEndOfTheMonth(): Pair<Long, Long>{
        val calendar = Calendar.getInstance()
        val startOfMonthMillis = calendar.apply {
            set(Calendar.DAY_OF_MONTH, 1)
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis

        val endOfMonthMillis = calendar.apply {
            set(Calendar.DAY_OF_MONTH, getActualMaximum(Calendar.DAY_OF_MONTH))
            set(Calendar.HOUR_OF_DAY, 23)
            set(Calendar.MINUTE, 59)
            set(Calendar.SECOND, 59)
            set(Calendar.MILLISECOND, 999)
        }.timeInMillis

        return Pair(startOfMonthMillis, endOfMonthMillis)
    }
}