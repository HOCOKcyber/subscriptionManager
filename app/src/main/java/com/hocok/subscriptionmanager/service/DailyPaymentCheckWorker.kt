package com.hocok.subscriptionmanager.service

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Context.NOTIFICATION_SERVICE
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.hocok.subscriptionmanager.MainActivity
import com.hocok.subscriptionmanager.R
import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.model.SubscriptionReminder
import com.hocok.subscriptionmanager.domain.usecase.GetAllSubscription
import com.hocok.subscriptionmanager.domain.usecase.SaveSubscriptions
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.flow.first

/**
 *
 * */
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


//        За один проход собираем подписки на сегодня, те, которые нужно обновить и о которых нужно напомнить
        val todaySubs = mutableSetOf<Subscription>()
        val needRemind = mutableSetOf<Subscription>()
        val updateSubs = mutableListOf<Subscription>()
        subscriptions.forEach { sub ->
            when{
                sub.nextPaymentInDay == 0 -> todaySubs.add(sub)
                sub.nextPaymentInDay < 0 -> updateSubs.add(sub.updateDate())
                (sub.nextPaymentInDay == 1 && sub.reminder == SubscriptionReminder.DAY_BEFORE) ||
                    (sub.nextPaymentInDay <= 3 && sub.reminder == SubscriptionReminder.THREE_DAY_BEFORE) ||
                    (sub.nextPaymentInDay <= 7 && sub.reminder == SubscriptionReminder.WEEK_BEFORE) -> needRemind.add(sub)
            }
        }
        saveSubscription(updateSubs)

        if (todaySubs.isNotEmpty() || needRemind.isNotEmpty())
            createNotification(todaySubs, needRemind)

        return Result.success()
    }

    private fun createNotification(todaySubs: Set<Subscription>, needRemind: Set<Subscription>){
//        Создание канала
        val name = appContext.getString(R.string.channel_name)
        val descriptionText = appContext.getString(R.string.channel_description)
        val importance = NotificationManager.IMPORTANCE_DEFAULT
        val mChannel = NotificationChannel(CHANNEL_ID, name, importance)
        mChannel.description = descriptionText

        val notificationManager = appContext.getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.createNotificationChannel(mChannel)

//        Создание Intent для захода в приложение по клику на уведомление
        val openAppIntent  = Intent(appContext, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }

        val openAppPendingIntent = PendingIntent.getActivity(
            appContext, 0, openAppIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

//        Создание уведомления о подписках на сегодняшний день
        if (todaySubs.isNotEmpty()){
            val todayNotification = NotificationCompat.Builder(appContext, CHANNEL_ID).apply {
                setSmallIcon(R.drawable.ic_launcher_foreground)
                setContentTitle(appContext.getString(R.string.paying_today_subscriptions))
                val message =
                        appContext.getString(
                        R.string.today_notification_text,
                        todaySubs.sumOf { it.cost }.toInt(),
                            todaySubs.joinToString(" ") { it.category }
                        )
                setStyle(NotificationCompat.BigTextStyle().bigText(message))
                setContentIntent(openAppPendingIntent)
                setAutoCancel(true)
            }.build()

            notificationManager.notify(TODAY_NOTIFICATION_ID, todayNotification)
        }

//        Создание уведомления о подписках, о которых нужно напомнить
        if (needRemind.isNotEmpty()){
            val remindNotification = NotificationCompat.Builder(appContext, CHANNEL_ID).apply {
                setSmallIcon(R.drawable.ic_launcher_foreground)
                setContentTitle(appContext.getString(R.string.subscription_reminder_notification))
                val message = appContext.getString(
                    R.string.remind_notification_text,
                    needRemind.joinToString(" ") { it.category }
                )
                setStyle(NotificationCompat.BigTextStyle().bigText(message))
                setContentIntent(openAppPendingIntent)
                setAutoCancel(true)
            }.build()

            notificationManager.notify(REMIND_NOTIFICATION_ID, remindNotification)
        }
    }

    companion object{
        const val CHANNEL_ID = "daily_checker_payment_id"
        const val TODAY_NOTIFICATION_ID = 1
        const val REMIND_NOTIFICATION_ID = 2
    }
}