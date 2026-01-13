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

        val dailyPaymentCheckWorkerRequest = PeriodicWorkRequestBuilder<DailyPaymentCheckWorker>(
            24, TimeUnit.HOURS,
        ).build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "daily_checker",
            ExistingPeriodicWorkPolicy.KEEP,
            dailyPaymentCheckWorkerRequest
        )
    }
}
