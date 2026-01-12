package com.hocok.subscriptionmanager.domain.model.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.hocok.subscriptionmanager.domain.model.DateMilsManager
import com.hocok.subscriptionmanager.domain.model.SubscriptionPeriod
import com.hocok.subscriptionmanager.domain.model.SubscriptionReminder
import com.hocok.subscriptionmanager.presentation.screen.create.CreateState

@Entity(
    foreignKeys = [
        ForeignKey(
            entity = SubscriptionIconEntity::class,
            parentColumns = ["id"],
            childColumns = ["iconId"],
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE
        )
    ]
)
data class SubscriptionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val coast: Double,
    val iconId: Int,
    val category: String,
    val lastPayment: Long,
    val nextPayment: Long,
    val period: SubscriptionPeriod,
    val reminder: SubscriptionReminder,
)