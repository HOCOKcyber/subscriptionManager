package com.hocok.subscriptionmanager.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.hocok.subscriptionmanager.core.SUBSCRIPTION_DATABASE_NAME
import com.hocok.subscriptionmanager.domain.model.entities.SubscriptionEntity
import com.hocok.subscriptionmanager.domain.model.entities.SubscriptionIconEntity

@Database(
    entities = [SubscriptionEntity::class, SubscriptionIconEntity::class],
    version = 1,
    exportSchema = false
)
abstract class SubscriptionDb: RoomDatabase() {
    abstract fun getDao(): SubscriptionDao

    companion object{
        private val instance: SubscriptionDb? = null
        fun getInstance(context: Context) = instance ?:
                    Room.databaseBuilder(
                        context = context,
                        SubscriptionDb::class.java,
                        SUBSCRIPTION_DATABASE_NAME
                        ).build()
    }
}