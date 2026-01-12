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
        reminder = reminder,
        icon = icon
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
