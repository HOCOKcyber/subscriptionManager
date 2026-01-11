package com.hocok.subscriptionmanager.domain.usecase

import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import kotlinx.coroutines.flow.Flow

class GetAllSubscription(
    private val repository: DbRepository
) {
    suspend operator fun invoke(): Flow<List<Subscription>> {
        return repository.getAllSubscription()
    }
}