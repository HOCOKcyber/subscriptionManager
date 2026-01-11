package com.hocok.subscriptionmanager.domain.model

import android.graphics.Bitmap
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode
import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey
import com.hocok.subscriptionmanager.R
import java.util.Date

@Entity
data class Subscription(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val coast: Double,
//     TODO("Create norm icon")
//    val icon: Bitmap,
    val category: String,
    val period: SubscriptionPeriod,
    val lastPayment: Long,
    val nextPayment: Long,
    val reminder: SubscriptionReminder,
){
    val nextPaymentInDay: Int
        get() = calculateNextPayment()

    private fun calculateNextPayment() = 0
    companion object{
        val EXAMPLE_DATA = listOf<Subscription>(
            Subscription(id = 0, coast = 100.0, category = "Netflix",
                period = SubscriptionPeriod.MONTH, lastPayment = 0, reminder = SubscriptionReminder.DAY_BEFORE),
            Subscription(id = 1, coast = 20.0, category = "Spotify",
                period = SubscriptionPeriod.YEAR, lastPayment = 0, reminder = SubscriptionReminder.THREE_DAY_BEFORE),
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


