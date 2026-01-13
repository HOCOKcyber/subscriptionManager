package com.hocok.subscriptionmanager.data

import com.hocok.subscriptionmanager.domain.model.entity.SubscriptionEntity
import com.hocok.subscriptionmanager.domain.model.entity.SubscriptionIconEntity
import com.hocok.subscriptionmanager.domain.model.entity.SubscriptionWithIcon
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import kotlinx.coroutines.flow.Flow

class DbRepositoryImp(
    private val dao: SubscriptionDao
): DbRepository {
//    ПОЛУЧЕНИЕ
    override fun getSubscriptions(): Flow<List<SubscriptionWithIcon>> {
        return dao.getAllSubscription()
    }

    override fun getSubscriptionById(id: Int): Flow<SubscriptionWithIcon> {
        return dao.getSubscriptionById(id)
    }

//    ВСТАВКА

    override suspend fun insertSubscriptions(subscriptions: List<SubscriptionEntity>) {
        return dao.insertSubscriptions(subscriptions)
    }

    override suspend fun insertSubscriptionIcons(icons: List<SubscriptionIconEntity>): List<Long> {
        return dao.insertSubscriptionIcons(icons)
    }

//    БИЗНЕС ЛОГИКА

    override fun getUpcomingPayments(): Flow<List<SubscriptionWithIcon>> {
        return dao.getUpcomingPayments()
    }

    override fun getMonthlyAmounts(startMonthMils: Long, endMonthMils: Long): Flow<Double> {
        return dao.getMonthlyAmounts(startMonthMils, endMonthMils)
    }
}