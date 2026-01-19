package com.hocok.subscriptionmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.hocok.subscriptionmanager.presentation.navigation.SubscriptionManagerNavigator
import com.hocok.subscriptionmanager.presentation.theme.SubscriptionManagerTheme
import com.hocok.subscriptionmanager.service.DailyPaymentCheckWorker
import dagger.hilt.android.AndroidEntryPoint
import java.time.Duration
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
        val now = LocalDateTime.now()
        var timeAtSeven = LocalDateTime.now()
            .withHour(7)
            .withMinute(0)

        timeAtSeven =
            if (now > timeAtSeven) timeAtSeven.plusDays(1)
            else timeAtSeven

        val delay = Duration.between(now, timeAtSeven).toMillis()

        val dailyPaymentCheckWorkerRequest =
            PeriodicWorkRequestBuilder<DailyPaymentCheckWorker>(
                24, TimeUnit.HOURS,
                23, TimeUnit.HOURS
            )
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            .build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "daily_checker",
            ExistingPeriodicWorkPolicy.UPDATE,
            dailyPaymentCheckWorkerRequest
        )
    }
}
