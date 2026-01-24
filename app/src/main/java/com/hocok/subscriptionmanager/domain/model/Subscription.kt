package com.hocok.subscriptionmanager.domain.model

import android.graphics.Color
import androidx.annotation.StringRes
import com.hocok.subscriptionmanager.R
import java.time.LocalDate

data class Subscription(
    val id: Int = 0,
    val cost: Double,
    val icon: SubscriptionIcon,
    val category: String,
    val period: SubscriptionPeriod,
    val lastPaymentDate: LocalDate,
    val nextPaymentDate: LocalDate,
    val reminder: SubscriptionReminder,
){
    val nextPaymentInDay: Int
        get() = DateHelper.calculateDaysBetweenTodayAndNextPayment(nextPaymentDate)

    /**
     * Конвертирует nextPaymentInDay в stringResId  для красивого вывода на экран
     * */
    fun getTextIdNextPayment(): Int{
        return when(nextPaymentInDay){
            0 -> R.string.payment_today
            1 -> R.string.payment_tomorrow
            else -> R.string.payment_other
        }
    }

    /**
    * Обновляет даты платежей:
     * lastPaymentDate приравнивается к nextPaymentDate
     * nextPaymentDate вычисляется с помощью периода
     *
     * @return Subscription с обновленной датой
    * */
    fun updateDate() =
        copy(
            lastPaymentDate = nextPaymentDate,
            nextPaymentDate = DateHelper.calculateNextPaymentDate(nextPaymentDate, period)
        )

    companion object{
//      Данные для preview
        val EXAMPLE_DATA = listOf<Subscription>(
            Subscription(id = 0, cost = 100.0, category = "Youtube Premium", icon = SubscriptionIcon.StandardIcon(_id = 0,R.drawable.icon_youtube),
                period = SubscriptionPeriod.MONTH, lastPaymentDate = LocalDate.now(), reminder = SubscriptionReminder.DAY_BEFORE, nextPaymentDate = LocalDate.now().plusDays(1)),
            Subscription(id = 1, cost = 20.0, category = "T-bank", icon = SubscriptionIcon.GenerateIcon(_id = 0,'T', Color.YELLOW),
                period = SubscriptionPeriod.YEAR, lastPaymentDate = LocalDate.now(), reminder = SubscriptionReminder.THREE_DAY_BEFORE, nextPaymentDate = LocalDate.now().plusMonths(1),)
        )
    }
}

/**
 * Интерфейс для enum классов, чтобы получать их stringResId представление
 * */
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


