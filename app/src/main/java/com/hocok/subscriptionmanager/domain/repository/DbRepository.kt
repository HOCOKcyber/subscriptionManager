package com.hocok.subscriptionmanager.domain.repository

import com.hocok.subscriptionmanager.domain.model.Subscription
import kotlinx.coroutines.flow.Flow

interface DbRepository {
    suspend fun getAllSubscription(): Flow<List<Subscription>>
    suspend fun insertSubscription(item: Subscription)
    suspend fun getUpcomingPayments(): Flow<List<Subscription>>
    suspend fun getMonthlyAmounts(startMonthMils: Long, endMonthMils: Long): Flow<Double>
    suspend fun getSubscriptionById(id: Int): Flow<Subscription>
}