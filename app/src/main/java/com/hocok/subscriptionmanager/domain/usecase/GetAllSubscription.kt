package com.hocok.subscriptionmanager.domain.usecase

import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.model.entity.toSubscription
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetAllSubscription(
    private val repository: DbRepository
) {
    operator fun invoke(): Flow<List<Subscription>> {
        return repository.getSubscriptions().map { subsList ->
            subsList.map {subs -> subs.toSubscription()
            }}
    }
}