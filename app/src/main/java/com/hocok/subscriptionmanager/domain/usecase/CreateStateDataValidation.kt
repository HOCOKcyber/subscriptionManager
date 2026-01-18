package com.hocok.subscriptionmanager.domain.usecase

import com.hocok.subscriptionmanager.R
import com.hocok.subscriptionmanager.presentation.screen.create.CreateState

class CreateStateDataValidation {

    operator fun invoke(state: CreateState): CreateStateDataValidationResult{
        var categoryErrorResId: Int? = null
        var costErrorResId: Int? = null
        var dateErrorResId: Int? = null
        var result: CreateStateDataValidationResult = CreateStateDataValidationResult.Success

//        Проверка категории
        if (state.category.isEmpty())
            categoryErrorResId = R.string.need_fill_category


//        Проверка стоимости
        val regexCost = Regex("""\d*([.,]\d*)?""")
        if (!regexCost.matches(state.cost))
            costErrorResId = R.string.cost_error_format


//        Проверка даты
        if (state.pikedDate == null)
            dateErrorResId = R.string.need_choose_date

        if (categoryErrorResId != null ||
            costErrorResId != null ||
            dateErrorResId != null)
            result = CreateStateDataValidationResult.Error(
                categoryErrorResId= categoryErrorResId,
                costErrorResId= costErrorResId,
                dateErrorResId = dateErrorResId
            )

        return result
    }
}

sealed class CreateStateDataValidationResult{
    data object Success: CreateStateDataValidationResult()
    data class Error(
        val categoryErrorResId: Int? = null,
        val costErrorResId: Int? = null,
        val dateErrorResId: Int? = null,
    ): CreateStateDataValidationResult()
}