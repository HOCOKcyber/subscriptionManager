package com.hocok.subscriptionmanager.domain.usecase

import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.model.entity.toSubscription
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetSubscriptionById(
    private val repository: DbRepository
) {
    operator fun invoke(id: Int): Flow<Subscription>{
        return repository.getSubscriptionById(id).map { it.toSubscription() }
    }
}
