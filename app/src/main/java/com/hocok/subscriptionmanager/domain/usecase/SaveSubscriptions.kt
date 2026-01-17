package com.hocok.subscriptionmanager.domain.usecase

import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.model.mappers.SubscriptionEntitiesMapper
import com.hocok.subscriptionmanager.domain.repository.DbRepository

class SaveSubscriptions(
    private val repository: DbRepository,
    private val entityMapper: SubscriptionEntitiesMapper = SubscriptionEntitiesMapper,
) {
    suspend operator fun invoke(subs: List<Subscription>){

        val iconEntities = subs.map{ sub -> entityMapper.iconToIconEntity(sub.icon) }
        val iconId = repository.insertSubscriptionIcons(iconEntities).map { it.toInt() }

        val subEntities = subs.mapIndexed { i, sub ->
            entityMapper.subscriptionToSubscriptionEntity(sub, iconId[i])
        }


        repository.insertSubscriptions(subEntities)
    }
}

