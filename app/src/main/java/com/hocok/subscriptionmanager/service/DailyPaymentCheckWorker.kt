package com.hocok.subscriptionmanager.service

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Context.NOTIFICATION_SERVICE
import androidx.core.app.NotificationCompat
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.hocok.subscriptionmanager.R
import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.usecase.GetAllSubscription
import com.hocok.subscriptionmanager.domain.usecase.SaveSubscriptions
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.flow.first


@HiltWorker
class DailyPaymentCheckWorker @AssistedInject constructor(
    @Assisted val appContext: Context,
    @Assisted val workerParams: WorkerParameters,
    private val getAllSubscription: GetAllSubscription,
    private val saveSubscription: SaveSubscriptions
): CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
//        Собираем данные
        val subscriptions = getAllSubscription().first()

        val todaySubs = mutableListOf<Subscription>()
        val updateSubs = mutableListOf<Subscription>()
//        За один проход собираем подписки на сегодня и те, которые нужно обновить
        subscriptions.forEach { sub ->
            when{
                sub.nextPaymentInDay == 0 -> todaySubs.add(sub)
                sub.nextPaymentInDay < 0 -> updateSubs.add(sub.updateDate())
            }
        }
        saveSubscription(updateSubs)
        createNotification(todaySubs)

        return Result.success()
    }

    private fun createNotification(todaySubs: List<Subscription>){

        if (todaySubs.isEmpty()) return
//        Создание канала
        val name = appContext.getString(R.string.channel_name)
        val descriptionText = appContext.getString(R.string.channel_description)
        val importance = NotificationManager.IMPORTANCE_DEFAULT
        val mChannel = NotificationChannel(CHANNEL_ID, name, importance)
        mChannel.description = descriptionText

        val notificationManager = appContext.getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.createNotificationChannel(mChannel)

//        Создание уведомления
        val myNotification = NotificationCompat.Builder(appContext, CHANNEL_ID).apply {
            setSmallIcon(R.drawable.ic_launcher_foreground)
            setContentTitle(appContext.getString(R.string.app_name))
            val message =
                if (todaySubs.size == 1)
                    appContext.getString(
                   R.string.one_subs_today_notification,
                   todaySubs[0].cost.toInt(),
                   todaySubs[0].category
               )
                else
                    appContext.getString(
                    R.string.many_subs_today_notification,
                    todaySubs.sumOf { it.cost }.toInt(),
                    todaySubs.size
                )

            setContentText(message)
        }.build()

        notificationManager.notify(1, myNotification)
    }

    companion object{
        const val CHANNEL_ID = "daily_checker_payment_id"
    }
}