package com.hocok.subscriptionmanager.domain.model

import com.hocok.subscriptionmanager.domain.model.entity.SubscriptionEntity
import com.hocok.subscriptionmanager.presentation.screen.create.CreateState
import com.hocok.subscriptionmanager.presentation.screen.detail.DetailState

fun Subscription.toDetailState() =
    DetailState(
        coast = coast,
        category = category,
        lastPayment = DateMilsManager.convertMillisToDate(lastPayment),
        nextPayment = DateMilsManager.convertMillisToDate(nextPayment),
        period = period,
        reminder = reminder,
        icon = icon
    )

fun Subscription.toCreateState() =
    CreateState(
        id = id,
        iconId = icon.id,
        category = category,
        date = lastPayment,
        coast = coast.toString(),
        cycle = period,
        reminder = reminder
    )

fun Subscription.toSubscriptionEntity(iconId: Int) =
    SubscriptionEntity(
        id = id,
        category = category,
        coast = coast,
        lastPayment = lastPayment,
        nextPayment = nextPayment,
        period = period,
        reminder = reminder,
        iconId = iconId,
    )