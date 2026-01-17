package com.hocok.subscriptionmanager.domain.model.entities

import androidx.room.Embedded
import androidx.room.Relation

data class SubscriptionWithIcon(
    @Embedded
    val subscription: SubscriptionEntity,

    @Relation(
        parentColumn = "iconId",
        entityColumn = "id"
    )
    val icon: SubscriptionIconEntity
)

