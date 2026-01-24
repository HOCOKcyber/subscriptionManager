package com.hocok.subscriptionmanager.domain.model

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

/**
* Объект для всей работы со временем
 * */
object DateHelper {

    /**
     * Конвертирует миллисекунды в дату (LocalDate)
     *
     * @param mills время в миллисекундах типа Long
     * */
    fun convertMillsToDate(mills: Long): LocalDate =
        Instant.ofEpochMilli(mills)
            .atZone(ZoneId.systemDefault())
            .toLocalDate()

    /**
     * Конвертирует дату (LocalDate) в миллисекунды
     *
     * @param date время LocalDate
     * */
    fun convertDateToMills(date: LocalDate) =
        date.atStartOfDay(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()

    /**
     * Конвертирует дату (LocalDate) в строку
     *
     * @param date время LocalDate
     * @return String типа "dd.MM.yyyy"
     * */
    fun convertDateToString(date: LocalDate): String {
        val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")
        return date.format(formatter)
    }

    /**
     * Вычисляет дату через определенный период
     *
     * @param date дата (LocalDate) отчета
     * @param period период, который нужно прибавить к дате
     * @return дата (LocalDate), через определенный период
     * */
    fun calculateNextPaymentDate(date: LocalDate, period: SubscriptionPeriod): LocalDate {
        val daysToAdd = when (period) {
            SubscriptionPeriod.MONTH -> date.lengthOfMonth()
            SubscriptionPeriod.YEAR -> if (date.isLeapYear) 366 else 365
        }
        return date.plusDays(daysToAdd.toLong())
    }

    /**
     * Возвращает Pair с датой начала и конеца текущего месяца
     *
     * @return Pair<LocalDate, LocalDate>
     * */
    fun getStartAndEndOfTheMonth(): Pair<LocalDate, LocalDate>{
        val date = LocalDate.now()
        val startOfMonthMillis = date.withDayOfMonth(1)
        val endOfMonthMillis = date.withDayOfMonth(date.lengthOfMonth())
        return Pair(startOfMonthMillis, endOfMonthMillis)
    }

    /**
     * Вычисляет количество дней между сегодняшней датой и данной
     *
     * @param nextPayment конечная дата
     * @return Количество дней (Int)
     * */
    fun calculateDaysBetweenTodayAndNextPayment(nextPayment: LocalDate) =
        ChronoUnit.DAYS.between(LocalDate.now(), nextPayment).toInt()
}