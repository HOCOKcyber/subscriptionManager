package com.hocok.subscriptionmanager

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.hocok.subscriptionmanager.core.SELECTED_LOCALE
import com.hocok.subscriptionmanager.core.SHARED_PREFERENCES_NAME
import com.hocok.subscriptionmanager.presentation.navigation.SubscriptionManagerNavigator
import com.hocok.subscriptionmanager.service.DailyPaymentCheckWorker
import dagger.hilt.android.AndroidEntryPoint
import java.time.Duration
import java.time.LocalDateTime
import java.util.Locale
import java.util.concurrent.TimeUnit


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun attachBaseContext(base: Context) {
        val sharedPref = base.getSharedPreferences(SHARED_PREFERENCES_NAME, MODE_PRIVATE)
        val language = sharedPref.getString(SELECTED_LOCALE, "ru") ?: "ru"

        super.attachBaseContext(updateResources(base, language))
    }

// Ну не работает у меня при 12 и ниже AppCompatDelegate.setApplicationLocales
//    Можно навеное написать какой-то метод вместо stringReourse чтобы самому доставать строки
//    Но уже потом
    fun updateResources(context: Context, language: String): Context {
        var context = context
        val locale = Locale(language)
        Locale.setDefault(locale)

        val res = context.resources
        val config = Configuration(res.configuration)

        config.setLocale(locale)
        context = context.createConfigurationContext(config)
        return context
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SubscriptionManagerNavigator()
        }

//       Обновнение БД с 00:00 до 7 утра и уведомлений
        val now = LocalDateTime.now()
        var timeAtSeven = LocalDateTime.now()
            .withHour(7)
            .withMinute(0)

        timeAtSeven =
            if (now >= timeAtSeven) timeAtSeven.plusDays(1)
            else timeAtSeven

        val delay = Duration.between(now, timeAtSeven).toMillis()

        val dailyPaymentCheckWorkerRequest =
            PeriodicWorkRequestBuilder<DailyPaymentCheckWorker>(
                24, TimeUnit.HOURS,
                7, TimeUnit.HOURS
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
