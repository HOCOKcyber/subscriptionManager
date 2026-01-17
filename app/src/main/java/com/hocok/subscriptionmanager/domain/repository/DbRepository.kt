package com.hocok.subscriptionmanager.domain.repository

import com.hocok.subscriptionmanager.domain.model.entities.SubscriptionEntity
import com.hocok.subscriptionmanager.domain.model.entities.SubscriptionIconEntity
import com.hocok.subscriptionmanager.domain.model.entities.SubscriptionWithIcon
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

interface DbRepository {
    fun getSubscriptions(): Flow<List<SubscriptionWithIcon>>
    fun getSubscriptionById(id: Int): Flow<SubscriptionWithIcon>

    suspend fun insertSubscriptions(subscriptions: List<SubscriptionEntity>)
    suspend fun insertSubscriptionIcons(icons: List<SubscriptionIconEntity>): List<Long>

    fun getUpcomingPayments(): Flow<List<SubscriptionWithIcon>>
    fun getMonthlyAmounts(startMonthMils: Long, endMonthMils: Long): Flow<Double>
}