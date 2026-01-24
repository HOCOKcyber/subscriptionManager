package com.hocok.subscriptionmanager.domain.usecase

import com.hocok.subscriptionmanager.R
import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.model.mappers.CreateStateMapper
import com.hocok.subscriptionmanager.presentation.screen.create.CreateState
import java.time.LocalDate

/**
 * Валидатор для CreateState
 *
 * Проверяет category на пустоту
 *
 * Проверяет cost на пустоту и верное написание
 *
 * Проверяет date на пустоту
 *
 * При успехе возвращает Subscription с исправленной датой
 * */
class CreateStateDataValidation {

    operator fun invoke(state: CreateState): CreateStateDataValidationResult{
        var categoryErrorResId: Int? = null
        var costErrorResId: Int? = null
        var dateErrorResId: Int? = null

//        Проверка категории
        if (state.category.isEmpty())
            categoryErrorResId = R.string.need_fill_category

//        Проверка стоимости
        val regexCost = Regex("""\d*([.,]\d*)?""")
        if (!regexCost.matches(state.cost))
            costErrorResId = R.string.cost_error_format
        if (state.cost.isEmpty())
            costErrorResId = R.string.need_fill_cost

//        Проверка даты
        if (state.pikedDate == null)
            dateErrorResId = R.string.need_choose_date

        return if (categoryErrorResId != null ||
                    costErrorResId != null ||
                    dateErrorResId != null)
                    CreateStateDataValidationResult.Error(
                        categoryErrorResId= categoryErrorResId,
                        costErrorResId= costErrorResId,
                        dateErrorResId = dateErrorResId
                    )
                else {
                    val dateNow = LocalDate.now()
                    var sub = CreateStateMapper.mapToSubscription(state)
                    while (sub.nextPaymentDate < dateNow){
                        sub = sub.updateDate()
                    }
                    CreateStateDataValidationResult.Success(
                        validSubscription = sub
                    )
                }
    }
}

sealed class CreateStateDataValidationResult{
    data class Success(
        val validSubscription: Subscription
    ): CreateStateDataValidationResult()
    data class Error(
        val categoryErrorResId: Int? = null,
        val costErrorResId: Int? = null,
        val dateErrorResId: Int? = null,
    ): CreateStateDataValidationResult()
}