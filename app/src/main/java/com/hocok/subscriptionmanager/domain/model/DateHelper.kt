package com.hocok.subscriptionmanager.domain.model

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

object DateHelper {
    fun convertMillsToDate(mills: Long): LocalDate =
        Instant.ofEpochMilli(mills)
            .atZone(ZoneId.systemDefault())  // или конкретный ZoneId
            .toLocalDate()

    fun convertDateToMills(date: LocalDate) =
        date.atStartOfDay(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()

    fun convertDateToString(date: LocalDate): String {
        val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")
        return date.format(formatter)
    }

    fun calculateNextPaymentDate(date: LocalDate, period: SubscriptionPeriod): LocalDate {
        val daysToAdd = when (period) {
            SubscriptionPeriod.MONTH -> date.lengthOfMonth()
            SubscriptionPeriod.YEAR -> if (date.isLeapYear) 366 else 365
        }
        return date.plusDays(daysToAdd.toLong())
    }

    fun getStartAndEndOfTheMonth(): Pair<LocalDate, LocalDate>{
        val date = LocalDate.now()
        val startOfMonthMillis = date.withDayOfMonth(1)
        val endOfMonthMillis = date.withDayOfMonth(date.lengthOfMonth())
        return Pair(startOfMonthMillis, endOfMonthMillis)
    }

    fun calculateDaysBetweenTodayAndNextPayment(nextPayment: LocalDate) =
        ChronoUnit.DAYS.between(LocalDate.now(), nextPayment).toInt()
}