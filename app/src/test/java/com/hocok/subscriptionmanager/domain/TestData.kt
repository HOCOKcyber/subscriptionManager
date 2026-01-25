package com.hocok.subscriptionmanager.domain

import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.model.SubscriptionIcon
import com.hocok.subscriptionmanager.domain.model.SubscriptionPeriod
import com.hocok.subscriptionmanager.domain.model.SubscriptionReminder
import com.hocok.subscriptionmanager.domain.model.entities.SubscriptionEntity
import com.hocok.subscriptionmanager.domain.model.entities.SubscriptionIconEntity
import java.time.Instant
import java.time.ZoneId

object TestData {

    val SUBSCRIPTION_ENTITY = SubscriptionEntity(
        id = 0, cost = 10.0, category = "YouTube", lastPayment = 1769299200000,
        nextPayment = 1769299200000, period = SubscriptionPeriod.MONTH, reminder = SubscriptionReminder.DAY_BEFORE
    )

    val SUBSCRIPTION_ICON_ENTITY = SubscriptionIconEntity(
        id = 0, subscriptionId = 0, type = SubscriptionIconEntity.Companion.IconType.STANDARD, resId = 12,
    )

    val SUBSCRIPTION_ICON = SubscriptionIcon.StandardIcon(
        _id = 0, resId = 12,
    )

    val SUBSCRIPTION = Subscription(
        id = 0, cost = 10.0, category = "YouTube",
        lastPaymentDate = Instant.ofEpochMilli(1769299200000).atZone(ZoneId.systemDefault()).toLocalDate(),
        nextPaymentDate = Instant.ofEpochMilli(1769299200000).atZone(ZoneId.systemDefault()).toLocalDate(),
        period = SubscriptionPeriod.MONTH, reminder = SubscriptionReminder.DAY_BEFORE,
        icon = SubscriptionIcon.StandardIcon(_id = 0, resId = 12)
    )
}