package com.hocok.subscriptionmanager.data.db

import com.hocok.subscriptionmanager.domain.model.entities.SubscriptionEntity
import com.hocok.subscriptionmanager.domain.model.entities.SubscriptionIconEntity
import com.hocok.subscriptionmanager.domain.model.entities.SubscriptionWithIcon
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import kotlinx.coroutines.flow.Flow

class dbRepositoryImp(
    private val dao: SubscriptionDao
): DbRepository {
//    ПОЛУЧЕНИЕ
    override fun getSubscriptions(): Flow<List<SubscriptionWithIcon>> {
        return dao.getAllSubscription()
    }

    override fun getSubscriptionById(id: Int): Flow<SubscriptionWithIcon?> {
        return dao.getSubscriptionById(id)
    }

//    ВСТАВКА

    override suspend fun insertSubscriptions(subscriptions: List<SubscriptionEntity>): List<Long> {
        return dao.insertSubscriptions(subscriptions)
    }

    override suspend fun insertSubscriptionIcons(icons: List<SubscriptionIconEntity>) {
        dao.insertSubscriptionIcons(icons)
    }

//    УДАЛЕНИЕ

    override suspend fun deleteSubscriptionById(id: Int) {
        dao.deleteSubscriptionById(id)
    }

//    БИЗНЕС ЛОГИКА

    override fun getUpcomingPayments(): Flow<List<SubscriptionWithIcon>> {
        return dao.getUpcomingPayments()
    }

    override fun getMonthlyAmounts(startMonthMils: Long, endMonthMils: Long): Flow<Double> {
        return dao.getMonthlyAmounts(startMonthMils, endMonthMils)
    }
}