package com.hocok.subscriptionmanager.domain.usecase

import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.model.toDetailState
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import com.hocok.subscriptionmanager.presentation.screen.detail.DetailState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetSubscriptionById(
    private val repository: DbRepository
) {
    suspend operator fun invoke(id: Int): Flow<Subscription>{
        return repository.getSubscriptionById(id)
    }
}
