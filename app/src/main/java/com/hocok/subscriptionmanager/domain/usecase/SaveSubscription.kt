package com.hocok.subscriptionmanager.domain.usecase

import android.graphics.Color
import com.hocok.subscriptionmanager.domain.model.DateMilsManager
import com.hocok.subscriptionmanager.domain.model.SubscriptionIcon
import com.hocok.subscriptionmanager.domain.model.entity.SubscriptionEntity
import com.hocok.subscriptionmanager.domain.model.entity.SubscriptionIconEntity
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import com.hocok.subscriptionmanager.presentation.screen.create.CreateState

class SaveSubscription(
    private val repository: DbRepository
) {
    suspend operator fun invoke(state: CreateState){

        val resId = SubscriptionIcon.availableIcons.getOrDefault(state.category, null)
        val iconEntity =
            if ( resId == null)
                SubscriptionIconEntity(
                    type = SubscriptionIconEntity.Companion.IconType.GENERATE,
                    letter = state.category.first().toString(),
                    background = SubscriptionIcon.availableColors.random()
                )
            else
                SubscriptionIconEntity(
                    type = SubscriptionIconEntity.Companion.IconType.STANDARD,
                    resId = resId,
                )
        val iconId = repository.insertSubscriptionIcon(iconEntity).toInt()

        repository.insertSubscription(state.toSubscriptionEntity(iconId))
    }
}

fun CreateState.toSubscriptionEntity(iconId: Int): SubscriptionEntity{
    return SubscriptionEntity(
        id = id ?: 0,
        coast = coast.toDouble(),
        iconId = iconId,
        category = category,
        lastPayment = date!!,
        nextPayment = DateMilsManager.calculateNextPayMils(date, cycle),
        period = cycle,
        reminder = reminder
    )
}