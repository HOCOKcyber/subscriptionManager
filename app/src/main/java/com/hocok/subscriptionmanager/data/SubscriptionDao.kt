package com.hocok.subscriptionmanager.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.hocok.subscriptionmanager.domain.model.Subscription
import kotlinx.coroutines.flow.Flow

@Dao
interface SubscriptionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSubscription(item: Subscription)

    @Query("SELECT * FROM subscription")
    fun getAllSubscription(): Flow<List<Subscription>>
}