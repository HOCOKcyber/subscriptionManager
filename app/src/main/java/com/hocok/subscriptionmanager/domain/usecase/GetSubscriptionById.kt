package com.hocok.subscriptionmanager.domain.usecase

import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.model.mappers.SubscriptionEntitiesMapper
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Usecase для получения Subscription по его id
 *
 * return Flow<Subscription?>
 * */
class GetSubscriptionById(
    private val repository: DbRepository,
    private val entityMapper: SubscriptionEntitiesMapper = SubscriptionEntitiesMapper,
) {
    operator fun invoke(id: Int): Flow<Subscription?>{
        return repository.getSubscriptionById(id).map {
            subs -> subs?.let{entityMapper.subscriptionFromSubscriptionWithIcon(subs) }
        }
    }
}
