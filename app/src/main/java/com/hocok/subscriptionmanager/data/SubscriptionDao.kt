package com.hocok.subscriptionmanager.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.hocok.subscriptionmanager.domain.model.entity.SubscriptionEntity
import com.hocok.subscriptionmanager.domain.model.entity.SubscriptionIconEntity
import com.hocok.subscriptionmanager.domain.model.entity.SubscriptionWithIcon
import kotlinx.coroutines.flow.Flow

@Dao
interface SubscriptionDao {

    @Transaction
    @Query("SELECT * FROM subscriptionentity")
    fun getAllSubscription(): Flow<List<SubscriptionWithIcon>>

    @Transaction
    @Query("SELECT * FROM subscriptionentity WHERE id = :id")
    fun getSubscriptionById(id: Int): Flow<SubscriptionWithIcon>


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSubscriptions(subscription: List<SubscriptionEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSubscriptionIcons(icon: List<SubscriptionIconEntity>): List<Long>

    @Transaction
    @Query("""
        SELECT * FROM SubscriptionEntity 
        WHERE nextPayment = (
            SELECT MIN(nextPayment) FROM SubscriptionEntity
        )
    """)
    fun getUpcomingPayments() : Flow<List<SubscriptionWithIcon>>

    @Query("""
        SELECT COALESCE(SUM(coast), 0) 
            FROM SubscriptionEntity
            WHERE nextPayment >= :startMonthMils 
              AND nextPayment <= :endMonthMils
    """)
    fun getMonthlyAmounts(startMonthMils: Long, endMonthMils: Long): Flow<Double>
}