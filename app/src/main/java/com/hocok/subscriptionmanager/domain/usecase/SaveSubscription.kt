package com.hocok.subscriptionmanager.domain.usecase

import android.util.Log
import com.hocok.subscriptionmanager.domain.model.DateMilsManager
import com.hocok.subscriptionmanager.domain.model.SubscriptionIcon
import com.hocok.subscriptionmanager.domain.model.entity.SubscriptionEntity
import com.hocok.subscriptionmanager.domain.model.entity.SubscriptionIconEntity
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import com.hocok.subscriptionmanager.presentation.screen.create.CreateState
import kotlin.collections.getOrDefault

class SaveSubscription(
    private val repository: DbRepository
) {
    suspend operator fun invoke(state: CreateState){
        val resId = SubscriptionIcon.availableIcons.getOrDefault(state.category, null)
        val iconEntity = if ( resId == null)
                            SubscriptionIconEntity(
                                id = state.id ?: 0,
                                type = SubscriptionIconEntity.Companion.IconType.GENERATE,
                                letter = state.category.first().toString(),
                                background = SubscriptionIcon.availableColors.random()
                            )
                        else
                            SubscriptionIconEntity(
                                id = state.id ?: 0,
                                type = SubscriptionIconEntity.Companion.IconType.STANDARD,
                                resId = resId,
                            )
        val iconId = repository.insertSubscriptionIcons(listOf(iconEntity))[0].toInt()

        repository.insertSubscriptions(listOf(state.toSubscriptionEntity(iconId)))
    }
}

fun CreateState.toSubscriptionEntity(iconId: Int): SubscriptionEntity{

    Log.d("TIME_IN_DAY", DateMilsManager.DAYS_IN_MILS.toString())

    val startDayInMils = DateMilsManager.startDay(date!!)
    val nextPaymentInMils = DateMilsManager.calculateNextPayMils(startDayInMils, cycle)
    return SubscriptionEntity(
        id = id ?: 0,
        coast = coast.toDouble(),
        iconId = iconId,
        category = category,
        lastPayment = startDayInMils,
        nextPayment = nextPaymentInMils,
        period = cycle,
        reminder = reminder
    )
}