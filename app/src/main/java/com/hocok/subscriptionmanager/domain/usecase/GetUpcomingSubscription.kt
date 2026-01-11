package com.hocok.subscriptionmanager.domain.usecase

import android.util.Log
import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import java.util.Calendar

class GetUpcomingSubscription @Inject constructor(
    private val repository: DbRepository
) {
    suspend operator fun invoke(): Flow<List<Subscription>> {
        return repository.getUpcomingPayments()
    }
}