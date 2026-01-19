package com.hocok.subscriptionmanager.domain.model.mappers

import com.hocok.subscriptionmanager.domain.model.DateHelper
import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.model.SubscriptionIcon
import com.hocok.subscriptionmanager.domain.model.entities.SubscriptionEntity
import com.hocok.subscriptionmanager.domain.model.entities.SubscriptionIconEntity
import com.hocok.subscriptionmanager.domain.model.entities.SubscriptionWithIcon

object SubscriptionEntitiesMapper {

    /**
     * Функция для преобразования Subscription в SubscriptionEntity
     *
     * @param item параметры подписки
     * @param iconId id иконки этой подписки
     * @return SubscriptionIconEntity
     * */
    fun subscriptionToSubscriptionEntity(item: Subscription): SubscriptionEntity {
        return with(item){
            SubscriptionEntity(
                id = id,
                category = category,
                cost = cost,
                lastPayment = DateHelper.convertDateToMills(lastPaymentDate),
                nextPayment = DateHelper.convertDateToMills(nextPaymentDate),
                period = period,
                reminder = reminder,
            )
        }
    }

    /**
     * Функция для преобразования SubscriptionIcon в SubscriptionIconEntity
     *
     * @param icon иконка
     * @return SubscriptionIconEntity
     * */
    fun iconToIconEntity(icon: SubscriptionIcon, subscriptionId: Int): SubscriptionIconEntity {
        return with(icon){
            when(this){
                is SubscriptionIcon.StandardIcon -> {
                    SubscriptionIconEntity(
                        id = id,
                        subscriptionId = subscriptionId,
                        type = SubscriptionIconEntity.Companion.IconType.STANDARD,
                        resId = resId
                    )
                }
                is SubscriptionIcon.GenerateIcon -> {
                    SubscriptionIconEntity(
                        id = id,
                        subscriptionId = subscriptionId,
                        type = SubscriptionIconEntity.Companion.IconType.GENERATE,
                        letter = letter.toString(),
                        background = background
                    )
                }
            }
        }
    }

    /**
     * Функция для преобразования коомбинации записей из SubscriptionEntity и SubscriptionIconEntity
     * (или просто SubscriptionWithIcon) в Subscription
     *
     * @param item запись из БД
     * @return Subscription
     * */
    fun subscriptionFromSubscriptionWithIcon(item: SubscriptionWithIcon): Subscription {
        return with(item){
            val mappedIcon =
                if (icon.type == SubscriptionIconEntity.Companion.IconType.STANDARD)
//                    Никогда не null так как сохраняем в таком виде (CreateStateMapper)
                    SubscriptionIcon.StandardIcon(_id = icon.id, resId = icon.resId!!)
                else
//                    Никогда не null так как сохраняем в таком виде (CreateStateMapper)
                    SubscriptionIcon.GenerateIcon(_id = icon.id, background = icon.background!!, letter = icon.letter!!.first())

            Subscription(
                id = subscription.id,
                category = subscription.category,
                cost = subscription.cost,
                lastPaymentDate = DateHelper.convertMillsToDate(subscription.lastPayment),
                nextPaymentDate = DateHelper.convertMillsToDate(subscription.nextPayment),
                period = subscription.period,
                reminder = subscription.reminder,
                icon = mappedIcon
            )
        }
    }
}