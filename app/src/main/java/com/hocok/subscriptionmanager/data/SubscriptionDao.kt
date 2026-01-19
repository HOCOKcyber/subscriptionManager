package com.hocok.subscriptionmanager.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.hocok.subscriptionmanager.domain.model.entities.SubscriptionEntity
import com.hocok.subscriptionmanager.domain.model.entities.SubscriptionIconEntity
import com.hocok.subscriptionmanager.domain.model.entities.SubscriptionWithIcon
import kotlinx.coroutines.flow.Flow

@Dao
interface SubscriptionDao {

    @Transaction
    @Query("SELECT * FROM subscriptionentity")
    fun getAllSubscription(): Flow<List<SubscriptionWithIcon>>

    @Transaction
    @Query("SELECT * FROM subscriptionentity WHERE id = :id")
    fun getSubscriptionById(id: Int): Flow<SubscriptionWithIcon?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSubscriptions(subscription: List<SubscriptionEntity>): List<Long>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSubscriptionIcons(icon: List<SubscriptionIconEntity>)

    @Query("DELETE FROM SubscriptionEntity WHERE id = :id")
    suspend fun deleteSubscriptionById(id: Int)

    @Transaction
    @Query("""
        SELECT * FROM SubscriptionEntity 
        WHERE nextPayment = (
            SELECT MIN(nextPayment) FROM SubscriptionEntity
        )
    """)
    fun getUpcomingPayments() : Flow<List<SubscriptionWithIcon>>

    @Query("""
        SELECT COALESCE(SUM(cost), 0) 
            FROM SubscriptionEntity
            WHERE nextPayment BETWEEN :startMonth AND :endMonth
    """)
    fun getMonthlyAmounts(startMonth: Long, endMonth: Long): Flow<Double>
}