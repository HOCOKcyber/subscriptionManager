package com.hocok.subscriptionmanager.domain.usecase

import com.hocok.subscriptionmanager.domain.TestData
import com.hocok.subscriptionmanager.domain.model.entities.SubscriptionWithIcon
import com.hocok.subscriptionmanager.domain.model.mappers.SubscriptionEntitiesMapper
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class GetSubscriptionByIdTest {

    @Test
    fun `should return subscription with id`() = runTest {
        val testEntity = SubscriptionWithIcon(
            subscription = TestData.SUBSCRIPTION_ENTITY,
            icon = TestData.SUBSCRIPTION_ICON_ENTITY
        )

        val testId = 12

        val mockRep = mockk<DbRepository>()
        val mockMapper = mockk<SubscriptionEntitiesMapper>()

        val useCase = GetSubscriptionById(repository = mockRep, entityMapper = mockMapper)

        every { mockRep.getSubscriptionById(testId) } returns flowOf( testEntity )
        every { mockMapper.subscriptionFromSubscriptionWithIcon(testEntity) } returns TestData.SUBSCRIPTION

        val actual = useCase(testId).first()

        assertEquals(TestData.SUBSCRIPTION, actual)
    }

}