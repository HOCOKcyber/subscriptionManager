package com.hocok.subscriptionmanager.domain.usecase

import com.hocok.subscriptionmanager.domain.model.DateMilsManager
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMonthlyAmount @Inject constructor(
    private val repository: DbRepository
)  {
    operator fun invoke(): Flow<Double> {
        val startAndEndOfMonth = DateMilsManager.getStartAndEndOfTheMonth()

        return repository.getMonthlyAmounts(startAndEndOfMonth.first, startAndEndOfMonth.second)
    }
}