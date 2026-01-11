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

    @Query("""
        SELECT * FROM subscription 
        WHERE nextPayment = (
            SELECT MIN(nextPayment) FROM subscription
        )
    """)
    fun getUpcomingPayments() : Flow<List<Subscription>>

    @Query("""
        SELECT COALESCE(SUM(coast), 0) 
            FROM subscription
            WHERE nextPayment >= :startMonthMils 
              AND nextPayment <= :endMonthMils
    """)
    fun getMonthlyAmounts(startMonthMils: Long, endMonthMils: Long): Flow<Double>

    @Query("SELECT * FROM subscription WHERE id = :id")
    fun getSubscriptionById(id: Int): Flow<Subscription>
}