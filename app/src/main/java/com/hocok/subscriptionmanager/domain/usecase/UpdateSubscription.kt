package com.hocok.subscriptionmanager.domain.usecase

import com.hocok.subscriptionmanager.domain.model.DateMilsManager
import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.model.toSubscriptionEntity
import com.hocok.subscriptionmanager.domain.model.toSubscriptionIconEntity
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import com.hocok.subscriptionmanager.presentation.components.SubscriptionIconView
import javax.inject.Inject

class UpdateSubscriptions @Inject constructor(
    private val repository: DbRepository
) {
    suspend operator fun invoke(updateSubs: List<Subscription>){
        val subIcons = updateSubs.map { it.icon.toSubscriptionIconEntity() }

        val iconIsd = repository.insertSubscriptionIcons(subIcons)

        val mappedUpdateSubs = updateSubs.mapIndexed { index, subscription ->
            subscription.updateDate().toSubscriptionEntity(iconIsd[index].toInt())
        }

        repository.insertSubscriptions(mappedUpdateSubs)
    }
}

fun Subscription.updateDate() =
    copy(
        lastPayment = nextPayment,
        nextPayment = DateMilsManager.calculateNextPayMils(nextPayment, period)
    )