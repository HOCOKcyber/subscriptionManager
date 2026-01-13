package com.hocok.subscriptionmanager.domain.model

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.GregorianCalendar
import java.util.Locale

object DateMilsManager {

    const val SECONDS_IN_MILS = 1000
    const val MINUTES_IN_MILS = 60 * SECONDS_IN_MILS
    const val HOURS_IN_MILS = 60 * MINUTES_IN_MILS
    const val DAYS_IN_MILS = 24 * HOURS_IN_MILS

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
        return days.toLong() * DAYS_IN_MILS + startDay(milliseconds)
    }

    fun getStartAndEndOfTheMonth(): Pair<Long, Long>{
        val calendar = Calendar.getInstance()
        val startOfMonthMillis = startDay(
//            Первый день месяца
            calendar.apply {
                set(Calendar.DAY_OF_MONTH, 1)
            }.timeInMillis
        )

        val endOfMonthMillis = startDay(
//            Последний день месяца
            calendar.apply {
                set(Calendar.DAY_OF_MONTH, getActualMaximum(Calendar.DAY_OF_MONTH))
            }.timeInMillis
        )

        return Pair(startOfMonthMillis, endOfMonthMillis)
    }

    fun calculateDaysBetweenTodayAndNextPayment(nextPaymentInMils: Long) =
        ((nextPaymentInMils - startDay(Calendar.getInstance().timeInMillis)) / DAYS_IN_MILS).toInt()

    fun startDay(timeInMills: Long) =
         Calendar.getInstance().apply {
            timeInMillis = timeInMills
            set(Calendar.HOUR_OF_DAY, 0)
            clear(Calendar.MINUTE)
            clear(Calendar.SECOND)
            clear(Calendar.MILLISECOND)
        }.timeInMillis

}