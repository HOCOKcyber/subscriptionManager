package com.hocok.subscriptionmanager.domain.usecase

import com.hocok.subscriptionmanager.R
import com.hocok.subscriptionmanager.domain.model.SubscriptionPeriod
import com.hocok.subscriptionmanager.domain.model.SubscriptionReminder
import com.hocok.subscriptionmanager.domain.model.mappers.CreateStateMapper
import com.hocok.subscriptionmanager.presentation.screen.create.CreateState
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import java.time.Instant
import java.time.ZoneId

class CreateStateDataValidationTest {

    private val useCase = CreateStateDataValidation()
    private val validCreateState = CreateState(
        id = 1, iconId = 1, period = SubscriptionPeriod.MONTH, reminder = SubscriptionReminder.DAY_BEFORE,
        category = "YouTube",
        cost = "10.1",
        pikedDate = Instant.ofEpochMilli(1769299200000)
            .atZone(ZoneId.systemDefault())
            .toLocalDate()
    )

    @Test
    fun `should return empty category error`(){
        val testData = validCreateState.copy(category = "")

        val expected = CreateStateDataValidationResult.Error(categoryErrorResId = R.string.need_fill_category)

        val actual = useCase(testData)

        Assertions.assertEquals(expected, actual)
    }

    @Test
    fun `should return empty cost error`(){
        val testData = validCreateState.copy(cost = "")

        val expected = CreateStateDataValidationResult.Error(costErrorResId = R.string.need_fill_cost)

        val actual = useCase(testData)

        Assertions.assertEquals(expected, actual)
    }

    @Test
    fun `should return empty pikedDate error`(){
        val testData = validCreateState.copy(pikedDate = null)

        val expected = CreateStateDataValidationResult.Error(dateErrorResId = R.string.need_choose_date)

        val actual = useCase(testData)

        Assertions.assertEquals(expected, actual)
    }

    @Test
    fun `should return not valid cost error`(){
        val testData = validCreateState.copy(cost = "10.1.1")

        val expected = CreateStateDataValidationResult.Error(costErrorResId = R.string.cost_error_format)

        val actual = useCase(testData)

        Assertions.assertEquals(expected, actual)
    }

    @Test
    fun `should return valid data`(){
        val testData = validCreateState

        val expected = CreateStateDataValidationResult.Success(
            CreateStateMapper.mapToSubscription(validCreateState)
        )

        val actual = useCase(testData)

        Assertions.assertEquals(expected, actual)
    }

}