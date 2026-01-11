package com.hocok.subscriptionmanager.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.hocok.subscriptionmanager.domain.model.Subscription

@Database(
    entities = [Subscription::class],
    version = 1,
    exportSchema = false
)
abstract class SubscriptionDb: RoomDatabase() {
    abstract fun getDao(): SubscriptionDao

    companion object{
        const val SUBSCRIPTION_DATABASE_NAME = "SubscriptionDatabase"

        private val instance: SubscriptionDb? = null
        fun getInstance(context: Context) = instance ?:
                    Room.databaseBuilder(
                        context = context,
                        SubscriptionDb::class.java,
                        SUBSCRIPTION_DATABASE_NAME
                        ).build()
    }
}