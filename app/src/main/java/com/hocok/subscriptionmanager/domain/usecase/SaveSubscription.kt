package com.hocok.subscriptionmanager.domain.usecase

import android.util.Log
import com.hocok.subscriptionmanager.domain.model.DateMilsManager
import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.model.SubscriptionPeriod
import com.hocok.subscriptionmanager.domain.model.toSubscription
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
        repository.insertSubscription(item.toSubscription())
        Log.d("Save", "OK")
    }
}