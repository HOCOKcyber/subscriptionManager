package com.hocok.subscriptionmanager.domain.model.entities

import androidx.room.Embedded
import androidx.room.Relation

data class SubscriptionWithIcon(
    @Embedded
    val subscription: SubscriptionEntity,

    @Relation(
        parentColumn = "id",
        entityColumn = "subscriptionId"
    )
    val icon: SubscriptionIconEntity
)

