package com.hocok.subscriptionmanager.domain.usecase

import android.util.Log
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import kotlinx.coroutines.flow.Flow
import java.util.Calendar
import javax.inject.Inject

class GetMonthlyAmount @Inject constructor(
    private val repository: DbRepository
)  {
    suspend operator fun invoke(): Flow<Double> {
        val calendar = Calendar.getInstance()
        val startOfMonthMillis = calendar.apply {
            set(Calendar.DAY_OF_MONTH, 1)
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis

        val endOfMonthMillis = calendar.apply {
            set(Calendar.DAY_OF_MONTH, getActualMaximum(Calendar.DAY_OF_MONTH))
            set(Calendar.HOUR_OF_DAY, 23)
            set(Calendar.MINUTE, 59)
            set(Calendar.SECOND, 59)
            set(Calendar.MILLISECOND, 999)
        }.timeInMillis

        Log.d("Monthly mils", "start: $startOfMonthMillis, end: $endOfMonthMillis")
        return repository.getMonthlyAmounts(startOfMonthMillis, endOfMonthMillis)
    }
}