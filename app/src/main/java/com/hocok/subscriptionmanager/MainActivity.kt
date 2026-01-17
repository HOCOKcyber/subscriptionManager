package com.hocok.subscriptionmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.hocok.subscriptionmanager.presentation.navigation.SubscriptionManagerNavigator
import com.hocok.subscriptionmanager.presentation.theme.SubscriptionManagerTheme
import com.hocok.subscriptionmanager.service.DailyPaymentCheckWorker
import dagger.hilt.android.AndroidEntryPoint
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.concurrent.TimeUnit

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SubscriptionManagerTheme {
                SubscriptionManagerNavigator()
            }
        }

//       Обновнение в 6-7 утра
        val nowDateAtSeven = LocalDateTime.now()
            .withHour(7)
            .withMinute(0)

        if (LocalDateTime.now() < nowDateAtSeven){
            nowDateAtSeven.plusDays(1)
        }
        val millis = nowDateAtSeven.atZone(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()

        val dailyPaymentCheckWorkerRequest =
            PeriodicWorkRequestBuilder<DailyPaymentCheckWorker>(
                24, TimeUnit.HOURS,
                23, TimeUnit.HOURS
            )
            .setInitialDelay(millis, TimeUnit.MILLISECONDS)
            .build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "daily_checker",
            ExistingPeriodicWorkPolicy.KEEP,
            dailyPaymentCheckWorkerRequest
        )
    }
}
