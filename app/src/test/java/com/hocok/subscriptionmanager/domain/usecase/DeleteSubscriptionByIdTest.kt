package com.hocok.subscriptionmanager.domain.usecase

import com.hocok.subscriptionmanager.domain.repository.DbRepository
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test

class DeleteSubscriptionByIdTest {

    @Test
    fun `should delete subscription when invoked`() = runTest {
        val mockRep = mockk<DbRepository>(relaxed = true)
        val useCase = DeleteSubscriptionById(mockRep)
        val deletedId = 12

        useCase(deletedId)

        coVerify { mockRep.deleteSubscriptionById(deletedId) }
    }
}