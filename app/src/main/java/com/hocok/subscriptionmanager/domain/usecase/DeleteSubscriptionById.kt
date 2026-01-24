package com.hocok.subscriptionmanager.domain.usecase

import com.hocok.subscriptionmanager.domain.repository.DbRepository
import javax.inject.Inject

/**
 * Usecase для удаления Subscription из бд по его id
 * */
class DeleteSubscriptionById @Inject constructor(
    private val repository: DbRepository
) {
    suspend operator fun invoke(id: Int){
        repository.deleteSubscriptionById(id)
    }
}