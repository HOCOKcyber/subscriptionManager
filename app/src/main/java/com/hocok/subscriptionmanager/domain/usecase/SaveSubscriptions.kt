package com.hocok.subscriptionmanager.domain.usecase

import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.model.mappers.SubscriptionEntitiesMapper
import com.hocok.subscriptionmanager.domain.repository.DbRepository

/**
 * Usecase для сохранения списка Subscription в бд
 * */
class SaveSubscriptions(
    private val repository: DbRepository,
    private val entityMapper: SubscriptionEntitiesMapper = SubscriptionEntitiesMapper,
) {
    suspend operator fun invoke(subs: List<Subscription>){

        val subEntities = subs.map { sub ->
            entityMapper.subscriptionToSubscriptionEntity(sub)
        }
        val subIds =  repository.insertSubscriptions(subEntities).map { it.toInt() }

        val iconEntities = subs.mapIndexed{ i, sub ->
            entityMapper.iconToIconEntity(sub.icon, subIds[i])
        }
        repository.insertSubscriptionIcons(iconEntities)
    }
}

