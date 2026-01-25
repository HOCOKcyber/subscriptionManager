package com.hocok.subscriptionmanager.domain.usecase

import com.hocok.subscriptionmanager.domain.TestData
import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.model.entities.SubscriptionWithIcon
import com.hocok.subscriptionmanager.domain.model.mappers.SubscriptionEntitiesMapper
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import io.mockk.clearMocks
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class GetUpcomingSubscriptionTest {
    private val mockRep = mockk<DbRepository>()
    private val mockMapper = mockk<SubscriptionEntitiesMapper>()

    @AfterEach
    fun `clear mock`(){
        clearMocks(mockRep, mockMapper)
    }

    @Test
    fun `should return subscriptions`() = runTest {
        val testEntity = SubscriptionWithIcon(
            subscription = TestData.SUBSCRIPTION_ENTITY,
            icon = TestData.SUBSCRIPTION_ICON_ENTITY
        )

        val useCase = GetUpcomingSubscription(repository = mockRep, entityMapper = mockMapper)

        every { mockRep.getUpcomingPayments() } returns flowOf(listOf(testEntity))
        every { mockMapper.subscriptionFromSubscriptionWithIcon(testEntity) } returns TestData.SUBSCRIPTION

        val actual = useCase().first()

        verify { mockRep.getUpcomingPayments() }
        assertEquals(listOf(TestData.SUBSCRIPTION), actual)
    }

    @Test
    fun `should return empty list`() = runTest {
        val useCase = GetUpcomingSubscription(repository = mockRep, entityMapper = mockMapper)

        val testEntity = listOf<SubscriptionWithIcon>()

        every { mockRep.getUpcomingPayments() } returns flowOf(testEntity)

        val actual = useCase().first()

        verify { mockRep.getUpcomingPayments() }
        assertEquals(emptyList<Subscription>(), actual)
    }

}