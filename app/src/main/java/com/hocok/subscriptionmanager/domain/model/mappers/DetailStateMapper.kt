package com.hocok.subscriptionmanager.domain.model.mappers

import com.hocok.subscriptionmanager.domain.model.DateHelper
import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.presentation.screen.detail.DetailState

object DetailStateMapper{
    /**
     * Функция для преобразования Subscription в DetailState
     *
     * @param item Subscription
     * @return DetailState
     * */
    fun mapFromSubscription(item: Subscription): DetailState {
        return with(item){
            DetailState(
                cost = cost,
                category = category,
                lastPayment = DateHelper.convertDateToString(lastPaymentDate),
                nextPayment = DateHelper.convertDateToString(nextPaymentDate),
                period = period,
                reminder = reminder,
                icon = icon
            )
        }
    }
}