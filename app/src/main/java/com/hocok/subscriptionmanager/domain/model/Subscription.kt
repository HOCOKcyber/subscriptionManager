package com.hocok.subscriptionmanager.domain.model

import android.graphics.Color
import androidx.annotation.StringRes
import com.hocok.subscriptionmanager.R
import java.util.Calendar

data class Subscription(
    val id: Int = 0,
    val coast: Double,
    val icon: SubscriptionIcon,
    val category: String,
    val period: SubscriptionPeriod,
    val lastPayment: Long,
    val nextPayment: Long,
    val reminder: SubscriptionReminder,
){
    val nextPaymentInDay: Int
        get() = calculateNextPayment()

    private fun calculateNextPayment() = ((nextPayment - Calendar.getInstance().timeInMillis) / 1000 / 60 / 60 / 24).toInt() + 1
    companion object{
        val EXAMPLE_DATA = listOf<Subscription>(
            Subscription(id = 0, coast = 100.0, category = "Netflix", icon = SubscriptionIcon.StandardIcon(R.drawable.money),
                period = SubscriptionPeriod.MONTH, lastPayment = 0, reminder = SubscriptionReminder.DAY_BEFORE, nextPayment = 0),
            Subscription(id = 1, coast = 20.0, category = "Spotify", icon = SubscriptionIcon.GenerateIcon('T', Color.YELLOW),
                period = SubscriptionPeriod.YEAR, lastPayment = 0, reminder = SubscriptionReminder.THREE_DAY_BEFORE, nextPayment = 0),
        )
    }

    fun getTextIdNextPayment(): Int{
        return when(nextPaymentInDay){
            0 -> R.string.payment_today
            1 -> R.string.payment_tomorrow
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


