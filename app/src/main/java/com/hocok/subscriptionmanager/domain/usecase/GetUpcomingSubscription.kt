package com.hocok.subscriptionmanager.domain.usecase

import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.model.entity.toSubscription
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetUpcomingSubscription @Inject constructor(
    private val repository: DbRepository
) {
    operator fun invoke(): Flow<List<Subscription>> {
        return repository.getUpcomingPayments().map { subsList ->
            subsList.map { it.toSubscription() }
        }
    }
}