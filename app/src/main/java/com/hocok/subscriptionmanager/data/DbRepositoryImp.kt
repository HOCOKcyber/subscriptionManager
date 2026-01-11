package com.hocok.subscriptionmanager.data

import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import kotlinx.coroutines.flow.Flow

class DbRepositoryImp(
    private val dao: SubscriptionDao
): DbRepository {
    override suspend fun getAllSubscription(): Flow<List<Subscription>> {
        return dao.getAllSubscription()
    }

    override suspend fun insertSubscription(item: Subscription) {
        return dao.insertSubscription(item)
    }

    override suspend fun getUpcomingPayments(): Flow<List<Subscription>> {
        return dao.getUpcomingPayments()
    }

    override suspend fun getMonthlyAmounts(startMonthMils: Long, endMonthMils: Long): Flow<Double> {
        return dao.getMonthlyAmounts(startMonthMils, endMonthMils)
    }

    override suspend fun getSubscriptionById(id: Int): Flow<Subscription> {
        return dao.getSubscriptionById(id)
    }
}