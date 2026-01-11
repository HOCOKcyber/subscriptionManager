package com.hocok.subscriptionmanager.domain.model

import com.hocok.subscriptionmanager.presentation.screen.create.CreateState
import com.hocok.subscriptionmanager.presentation.screen.detail.DetailState

fun Subscription.toDetailState() =
    DetailState(
        coast = coast,
        category = category,
        lastPayment = DateMilsManager.convertMillisToDate(lastPayment),
        nextPayment = DateMilsManager.convertMillisToDate(nextPayment),
        period = period,
        reminder = reminder
    )

fun Subscription.toCreateState() =
    CreateState(
        id = id,
        category = category,
        date = lastPayment,
        coast = coast.toString(),
        cycle = period,
        reminder = reminder
    )

fun CreateState.toSubscription(): Subscription{

    val nextPayment = DateMilsManager.calculateNextPayMils(date ?: 0, cycle)

    return Subscription(
        id = id ?: 0,
        category = category,
        coast = coast.toDouble(),
        period = cycle,
        reminder = reminder,
        lastPayment = date ?: 0,
        nextPayment = nextPayment
    )
}
