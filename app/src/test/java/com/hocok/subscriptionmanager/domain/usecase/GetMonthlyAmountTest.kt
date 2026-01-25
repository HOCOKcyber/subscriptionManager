package com.hocok.subscriptionmanager.domain.usecase

import com.hocok.subscriptionmanager.domain.repository.DbRepository
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class GetMonthlyAmountTest {

    @Test
    fun `should return 3 different amount`() = runTest {
        val mockRep = mockk<DbRepository>()

        val useCase = GetMonthlyAmount(repository = mockRep)

        val expectedAmounts = flowOf(150.0, 200.0, 250.0)
        every { mockRep.getMonthlyAmounts(any(), any()) } returns expectedAmounts

        val actual = useCase()

        actual.collect { amount ->
            assertTrue(amount in listOf(150.0, 200.0, 250.0))
        }

        verify {mockRep.getMonthlyAmounts(any(), any()) }
    }


}