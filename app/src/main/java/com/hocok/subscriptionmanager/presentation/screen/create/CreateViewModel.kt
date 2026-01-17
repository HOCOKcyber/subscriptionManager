package com.hocok.subscriptionmanager.presentation.screen.create

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hocok.subscriptionmanager.domain.model.DateHelper
import com.hocok.subscriptionmanager.domain.model.SubscriptionPeriod
import com.hocok.subscriptionmanager.domain.model.SubscriptionReminder
import com.hocok.subscriptionmanager.domain.model.mappers.CreateStateMapper
import com.hocok.subscriptionmanager.domain.usecase.GetSubscriptionById
import com.hocok.subscriptionmanager.domain.usecase.SaveSubscriptions
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel
class CreateViewModel @Inject constructor(
    private val saveSubscription: SaveSubscriptions,
    private val getSubscriptionById: GetSubscriptionById,
): ViewModel() {
    private val mapper = CreateStateMapper

    private val _state = MutableStateFlow(CreateState())
    val state = _state.asStateFlow()

    fun event(event: CreateEvent){
        when(event){
            is CreateEvent.ChangeCategory -> {
                _state.value = _state.value.copy(category = event.newCategory)
            }
            is CreateEvent.ChangeCoast -> {
                _state.value = _state.value.copy(cost = event.newCost)
            }
            is CreateEvent.ChangeDate -> {
                _state.value = _state.value.copy(pikedDate = DateHelper.convertMillsToDate(event.newPikedDateInMills!!))
            }
            is CreateEvent.ChangePeriod -> {
                _state.value = _state.value.copy(period = event.newPeriod)
            }
            is CreateEvent.ChangeReminder -> {
                _state.value = _state.value.copy(reminder = event.newReminder)
            }
            is CreateEvent.OnSave -> {
                viewModelScope.launch {
                    saveSubscription(listOf(mapper.mapToSubscription(_state.value)))
                }
            }

//            Если это edit, а не create
            is CreateEvent.LoadSubscriptionById -> {
                viewModelScope.launch {
                    getSubscriptionById(event.id).collect {
                        _state.value = mapper.mapFromSubscription(it)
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
    val pikedDate: LocalDate? = null,
    val cost: String = "",
    val period: SubscriptionPeriod = SubscriptionPeriod.MONTH,
    val reminder: SubscriptionReminder = SubscriptionReminder.DAY_BEFORE,
)

sealed class CreateEvent(){
    data class ChangeCategory(val newCategory: String): CreateEvent()
    data class ChangeDate(val newPikedDateInMills: Long?): CreateEvent()
    data class ChangeCoast(val newCost: String): CreateEvent()
    data class ChangePeriod(val newPeriod: SubscriptionPeriod): CreateEvent()
    data class ChangeReminder(val newReminder: SubscriptionReminder): CreateEvent()
    data class LoadSubscriptionById(val id: Int): CreateEvent()
    object OnSave : CreateEvent()
}