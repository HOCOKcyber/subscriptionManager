package com.hocok.subscriptionmanager.domain.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode
import com.hocok.subscriptionmanager.R
import java.util.Date

data class Subscription(
    val id: Int,
    val coast: Double,
    @DrawableRes val icon: Int,
    val category: String,
    val period: SubscriptionPeriod,
    val lastPayment: Date,
    val nextPaymentInDay: Int,
    val reminder: SubscriptionReminder
){
    companion object{
        val EXAMPLE_DATA = listOf<Subscription>(
            Subscription(id = 0, coast = 100.0, icon = R.drawable.money, category = "Netflix",
                period = SubscriptionPeriod.MONTH, nextPaymentInDay = 1, lastPayment = Date(), reminder = SubscriptionReminder.DAY_BEFORE),
            Subscription(id = 1, coast = 20.0, icon = R.drawable.money, category = "Spotify",
                period = SubscriptionPeriod.YEAR, nextPaymentInDay = 20, lastPayment = Date(), reminder = SubscriptionReminder.THREE_DAY_BEFORE),
        )
    }

    fun getTextIdNextPayment(): Int{
        return when(nextPaymentInDay){
            1 -> R.string.payment_today
            2 -> R.string.payment_tomorrow
            else -> R.string.payment_other
        }
    }
}

interface Displayable {
    @get:StringRes
    val displayResId: Int
}

enum class SubscriptionPeriod(
    override val displayResId: Int
): Displayable{
    MONTH(displayResId = R.string.month),
    YEAR(displayResId = R.string.year)
}

enum class SubscriptionReminder(
    override val displayResId: Int
): Displayable{
    DAY_BEFORE(displayResId = R.string.day_before),
    THREE_DAY_BEFORE(displayResId = R.string.three_day_before),
    WEEK_BEFORE(displayResId = R.string.week_before),
}


