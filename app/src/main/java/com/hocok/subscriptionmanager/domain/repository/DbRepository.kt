package com.hocok.subscriptionmanager.domain.repository

import com.hocok.subscriptionmanager.domain.model.entity.SubscriptionEntity
import com.hocok.subscriptionmanager.domain.model.entity.SubscriptionIconEntity
import com.hocok.subscriptionmanager.domain.model.entity.SubscriptionWithIcon
import kotlinx.coroutines.flow.Flow

interface DbRepository {
    fun getSubscriptions(): Flow<List<SubscriptionWithIcon>>
    fun getSubscriptionById(id: Int): Flow<SubscriptionWithIcon>

    suspend fun insertSubscriptions(subscriptions: List<SubscriptionEntity>)
    suspend fun insertSubscriptionIcons(icons: List<SubscriptionIconEntity>): List<Long>

    fun getUpcomingPayments(): Flow<List<SubscriptionWithIcon>>
    fun getMonthlyAmounts(startMonthMils: Long, endMonthMils: Long): Flow<Double>
}