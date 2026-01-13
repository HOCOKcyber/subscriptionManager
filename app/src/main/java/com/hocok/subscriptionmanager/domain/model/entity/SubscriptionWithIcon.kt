package com.hocok.subscriptionmanager.domain.model.entity

import androidx.room.Embedded
import androidx.room.Relation
import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.model.SubscriptionIcon

data class SubscriptionWithIcon(
    @Embedded
    val subscription: SubscriptionEntity,

    @Relation(
        parentColumn = "iconId",
        entityColumn = "id"
    )
    val icon: SubscriptionIconEntity
)

fun SubscriptionWithIcon.toSubscription(): Subscription{

    val mappedIcon =
        if (icon.type == SubscriptionIconEntity.Companion.IconType.STANDARD)
            SubscriptionIcon.StandardIcon(_id = icon.id, resId = icon.resId!!)
        else
            SubscriptionIcon.GenerateIcon(_id = icon.id, background = icon.background!!, letter = icon.letter!!.first())

    return Subscription(
        id = subscription.id,
        category = subscription.category,
        coast = subscription.coast,
        lastPayment = subscription.lastPayment,
        nextPayment = subscription.nextPayment,
        period = subscription.period,
        reminder = subscription.reminder,
        icon = mappedIcon
    )
}

