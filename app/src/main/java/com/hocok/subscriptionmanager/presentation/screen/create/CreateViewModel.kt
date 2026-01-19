package com.hocok.subscriptionmanager.presentation.screen.create

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hocok.subscriptionmanager.domain.model.DateHelper
import com.hocok.subscriptionmanager.domain.model.SubscriptionPeriod
import com.hocok.subscriptionmanager.domain.model.SubscriptionReminder
import com.hocok.subscriptionmanager.domain.model.mappers.CreateStateMapper
import com.hocok.subscriptionmanager.domain.usecase.CreateStateDataValidation
import com.hocok.subscriptionmanager.domain.usecase.CreateStateDataValidationResult
import com.hocok.subscriptionmanager.domain.usecase.GetSubscriptionById
import com.hocok.subscriptionmanager.domain.usecase.SaveSubscriptions
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel(assistedFactory = CreateViewModel.Factory::class)
class CreateViewModel @AssistedInject constructor(
    private val saveSubscription: SaveSubscriptions,
    private val getSubscriptionById: GetSubscriptionById,
    private val dataValidation: CreateStateDataValidation = CreateStateDataValidation(),
    @Assisted private val subscriptionId: Int?
): ViewModel() {

    @AssistedFactory
    interface Factory{
        fun create(subscriptionId: Int?): CreateViewModel
    }

    private val mapper = CreateStateMapper

    private val _state = MutableStateFlow( CreateState())
    val state = _state.asStateFlow()

    init {
        if (subscriptionId != null)
            viewModelScope.launch {
                val subscription = getSubscriptionById(subscriptionId).first()
                _state.value = subscription?.let {  mapper.mapFromSubscription(it) } ?: CreateState()
            }
    }

    fun event(event: CreateEvent){
        when(event){
            is CreateEvent.ChangeCategory -> {
                _state.value = _state.value.copy(category = event.newCategory, categoryErrorResId = null)
            }
            is CreateEvent.ChangeCoast -> {
                _state.value = _state.value.copy(cost = event.newCost, costErrorResId = null)
            }
            is CreateEvent.ChangeDate -> {
                if (event.newPikedDateInMills != null)
                    _state.value = _state.value.copy(
                        pikedDate = DateHelper.convertMillsToDate(event.newPikedDateInMills!!),
                        pikedDateErrorResId = null
                    )
            }
            is CreateEvent.ChangePeriod -> {
                _state.value = _state.value.copy(period = event.newPeriod)
            }
            is CreateEvent.ChangeReminder -> {
                _state.value = _state.value.copy(reminder = event.newReminder)
            }
            is CreateEvent.OnSave -> {
                val validationResult = dataValidation(_state.value)

                when(validationResult){
                    is CreateStateDataValidationResult.Success -> {
                        viewModelScope.launch {
                            saveSubscription(listOf(validationResult.validSubscription))
                            _state.value = _state.value.copy(shouldBack = true)
                        }
                    }
                    is CreateStateDataValidationResult.Error -> {
                        _state.value = _state.value.copy(
                            categoryErrorResId = validationResult.categoryErrorResId,
                            costErrorResId = validationResult.costErrorResId,
                            pikedDateErrorResId = validationResult.dateErrorResId
                        )
                    }
                }

            }
        }
    }
}

data class CreateState(
    val id: Int? = null,
    val iconId: Int? = null,
    val category: String = "",
    val categoryErrorResId: Int? = null,
    val pikedDate: LocalDate? = null,
    val pikedDateErrorResId: Int? = null,
    val cost: String = "",
    val costErrorResId: Int? = null,
    val shouldBack: Boolean = false,
    val period: SubscriptionPeriod = SubscriptionPeriod.MONTH,
    val reminder: SubscriptionReminder = SubscriptionReminder.DAY_BEFORE,
)

sealed class CreateEvent(){
    data class ChangeCategory(val newCategory: String): CreateEvent()
    data class ChangeDate(val newPikedDateInMills: Long?): CreateEvent()
    data class ChangeCoast(val newCost: String): CreateEvent()
    data class ChangePeriod(val newPeriod: SubscriptionPeriod): CreateEvent()
    data class ChangeReminder(val newReminder: SubscriptionReminder): CreateEvent()
    object OnSave : CreateEvent()
}