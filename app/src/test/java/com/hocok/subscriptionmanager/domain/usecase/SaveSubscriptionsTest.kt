package com.hocok.subscriptionmanager.domain.usecase

import com.hocok.subscriptionmanager.domain.TestData
import com.hocok.subscriptionmanager.domain.model.mappers.SubscriptionEntitiesMapper
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test

class SaveSubscriptionsTest {

    @Test
    fun `should save subscription`() = runTest {
        val mockRep = mockk<DbRepository>()
        val mockMapper = mockk<SubscriptionEntitiesMapper>()

        val testData = listOf(TestData.SUBSCRIPTION)
        val useCase = SaveSubscriptions(repository = mockRep, entityMapper = mockMapper)

        every { mockMapper.subscriptionToSubscriptionEntity(TestData.SUBSCRIPTION) } returns TestData.SUBSCRIPTION_ENTITY
        coEvery { mockRep.insertSubscriptions(listOf(TestData.SUBSCRIPTION_ENTITY)) } returns listOf(0L)
        every { mockMapper.iconToIconEntity(TestData.SUBSCRIPTION_ICON, TestData.SUBSCRIPTION.id) } returns TestData.SUBSCRIPTION_ICON_ENTITY
        coEvery { mockRep.insertSubscriptionIcons(listOf(TestData.SUBSCRIPTION_ICON_ENTITY)) } returns Unit

        useCase(testData)

        coVerify { mockRep.insertSubscriptions(listOf(TestData.SUBSCRIPTION_ENTITY)) }
        coVerify { mockRep.insertSubscriptionIcons(listOf(TestData.SUBSCRIPTION_ICON_ENTITY)) }
    }
}