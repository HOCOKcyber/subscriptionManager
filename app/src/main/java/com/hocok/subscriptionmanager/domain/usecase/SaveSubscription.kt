package com.hocok.subscriptionmanager.domain.usecase

import android.util.Log
import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.model.SubscriptionPeriod
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import com.hocok.subscriptionmanager.presentation.screen.create.CreateState
import java.text.SimpleDateFormat
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.Calendar
import java.util.Date
import java.util.GregorianCalendar
import java.util.Locale

class SaveSubscription(
    private val repository: DbRepository
) {
    suspend operator fun invoke(item: CreateState){
        Log.d("Save", "Start")
        repository.insertSubscription(item.mapToSubscription())
        Log.d("Save", "OK")
    }
}

private fun CreateState.mapToSubscription(): Subscription{

    val nextPayment = calculateNextPayMils(date ?: 0, cycle)

    return Subscription(
        category = category,
        coast = coast.toDouble(),
        period = cycle,
        reminder = reminder,
        lastPayment = date ?: 0,
        nextPayment = nextPayment
    )
}

fun calculateNextPayMils(milliseconds: Long, period: SubscriptionPeriod): Long {
    val calendar = GregorianCalendar().apply {
        timeInMillis = milliseconds
    }
    val days = if (period == SubscriptionPeriod.MONTH) calendar.getActualMaximum(Calendar.DAY_OF_MONTH)
            else if (calendar.isLeapYear(calendar.get(Calendar.YEAR))) 366 else 365
    return days.toLong() * 24 * 60 * 60 * 1000 + milliseconds
}