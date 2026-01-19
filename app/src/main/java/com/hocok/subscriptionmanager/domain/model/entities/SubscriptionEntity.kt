package com.hocok.subscriptionmanager.domain.model.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.hocok.subscriptionmanager.domain.model.SubscriptionPeriod
import com.hocok.subscriptionmanager.domain.model.SubscriptionReminder

@Entity
data class SubscriptionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val cost: Double,
    val category: String,
    val lastPayment: Long,
    val nextPayment: Long,
    val period: SubscriptionPeriod,
    val reminder: SubscriptionReminder,
)