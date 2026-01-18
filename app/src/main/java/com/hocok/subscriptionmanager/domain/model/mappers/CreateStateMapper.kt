package com.hocok.subscriptionmanager.domain.model.mappers

import com.hocok.subscriptionmanager.domain.model.DateHelper
import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.model.SubscriptionIcon
import com.hocok.subscriptionmanager.presentation.screen.create.CreateState

object CreateStateMapper {
    /**
     * Функция для преобразования CreateState в Subscription
     *
     * @param item CreateState
     * @return Subscription
     * */
    fun mapToSubscription(item: CreateState): Subscription {
        return with(item){
//            Смотрим есть ли у нас введенная категория
//            Если есть, то берем иконку из нее. Если нет, то создаем параметры для генерации

            val resId = SubscriptionIcon.availableIcons.keys
                .find { it.matches(category) }
                ?.let { SubscriptionIcon.availableIcons[it] }

            val icon =
                if (resId == null)
                    SubscriptionIcon.GenerateIcon(
                        _id = iconId ?: 0,
                        letter = category.first(),
                        background = SubscriptionIcon.availableColors.random()
                    )
                else
                    SubscriptionIcon.StandardIcon(
                        _id = iconId ?: 0,
                        resId = resId,
                    )

            val nextPaymentDate = DateHelper.calculateNextPaymentDate(pikedDate!!, period)
            val normCost = cost.replace(',', '.').toDouble()

            Subscription(
                id = id ?: 0,
                cost = normCost,
                icon = icon,
                category = category,
                lastPaymentDate = pikedDate,
                nextPaymentDate = nextPaymentDate,
                period = period,
                reminder = reminder
            )
        }
    }

    /**
     * Функция для преобразования Subscription в CreateState
     *
     * @param item Subscription
     * @return CreateState
     * */
    fun mapFromSubscription(item: Subscription): CreateState {
        return with(item){
            CreateState(
                id = id,
                iconId = icon.id,
                category = category,
                pikedDate = lastPaymentDate,
                cost = cost.toString(),
                period = period,
                reminder = reminder
            )
        }
    }
}