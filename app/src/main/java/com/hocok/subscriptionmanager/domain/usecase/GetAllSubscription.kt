package com.hocok.subscriptionmanager.domain.usecase

import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.model.mappers.SubscriptionEntitiesMapper
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Usecase для получения всех Subscription из БД
 *
 * return Flow<List<Subscription>>
 * */
class GetAllSubscription(
    private val repository: DbRepository,
    private val entityMapper: SubscriptionEntitiesMapper = SubscriptionEntitiesMapper,
) {
    operator fun invoke(): Flow<List<Subscription>> {
        return repository.getSubscriptions().map { subsList ->
            subsList.map {sub -> entityMapper.subscriptionFromSubscriptionWithIcon(sub)
            }}
    }
}