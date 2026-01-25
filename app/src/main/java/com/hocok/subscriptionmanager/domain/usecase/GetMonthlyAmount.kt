package com.hocok.subscriptionmanager.domain.usecase

import com.hocok.subscriptionmanager.domain.model.DateHelper
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Usecase для получения общей цены подписок за месяц
 *
 * return Flow<Double>
 * */
class GetMonthlyAmount @Inject constructor(
    private val repository: DbRepository
)  {
    operator fun invoke(): Flow<Double> {
        val startAndEndOfMonth = DateHelper.getStartAndEndOfTheMonth()
        val startMonthInMills = DateHelper.convertDateToMills(startAndEndOfMonth.first)
        val endMonthInMills = DateHelper.convertDateToMills(startAndEndOfMonth.second)
        return repository.getMonthlyAmounts(startMonthInMills, endMonthInMills)
    }
}