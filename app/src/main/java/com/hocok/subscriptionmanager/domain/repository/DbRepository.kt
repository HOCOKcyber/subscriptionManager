package com.hocok.subscriptionmanager.domain.repository

import com.hocok.subscriptionmanager.domain.model.entities.SubscriptionEntity
import com.hocok.subscriptionmanager.domain.model.entities.SubscriptionIconEntity
import com.hocok.subscriptionmanager.domain.model.entities.SubscriptionWithIcon
import kotlinx.coroutines.flow.Flow

interface DbRepository {
    fun getSubscriptions(): Flow<List<SubscriptionWithIcon>>
    fun getSubscriptionById(id: Int): Flow<SubscriptionWithIcon?>

    suspend fun insertSubscriptions(subscriptions: List<SubscriptionEntity>): List<Long>
    suspend fun insertSubscriptionIcons(icons: List<SubscriptionIconEntity>)

    suspend fun deleteSubscriptionById(id: Int)

    fun getUpcomingPayments(): Flow<List<SubscriptionWithIcon>>
    fun getMonthlyAmounts(startMonthMils: Long, endMonthMils: Long): Flow<Double>
}