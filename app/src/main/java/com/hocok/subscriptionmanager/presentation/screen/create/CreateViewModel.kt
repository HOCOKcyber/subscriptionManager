package com.hocok.subscriptionmanager.presentation.screen.create

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hocok.subscriptionmanager.domain.model.SubscriptionPeriod
import com.hocok.subscriptionmanager.domain.model.SubscriptionReminder
import com.hocok.subscriptionmanager.domain.model.toCreateState
import com.hocok.subscriptionmanager.domain.usecase.GetSubscriptionById
import com.hocok.subscriptionmanager.domain.usecase.SaveSubscription
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.compose
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class CreateViewModel @Inject constructor(
    private val saveSubscription: SaveSubscription,
    private val getSubscriptionById: GetSubscriptionById
): ViewModel() {

    private val _state = MutableStateFlow(CreateState())
    val state = _state.asStateFlow()

    fun event(event: CreateEvent){
        when(event){
            is CreateEvent.ChangeCategory -> {
                _state.value = _state.value.copy(category = event.newCategory)
            }
            is CreateEvent.ChangeCoast -> {
                _state.value = _state.value.copy(coast = event.newCoast)
            }
            is CreateEvent.ChangeDate -> {
                _state.value = _state.value.copy(date = event.mils)
            }
            is CreateEvent.ChangeCycle -> {
                _state.value = _state.value.copy(cycle = event.newCycle)
            }
            is CreateEvent.ChangeReminder -> {
                _state.value = _state.value.copy(reminder = event.newReminder)
            }
            is CreateEvent.OnSave -> {
                viewModelScope.launch {
                    saveSubscription(_state.value)
                }
            }
            is CreateEvent.LoadSubscriptionById -> {
                viewModelScope.launch {
                    getSubscriptionById(event.id).collect {
                        _state.value = it.toCreateState()
                    }
                }
            }
        }
    }
}

data class CreateState(
    val id: Int? = null,
    val category: String = "",
    val date: Long? = null,
    val coast: String = "",
    val cycle: SubscriptionPeriod = SubscriptionPeriod.MONTH,
    val reminder: SubscriptionReminder = SubscriptionReminder.DAY_BEFORE,
)

sealed class CreateEvent(){
    data class ChangeCategory(val newCategory: String): CreateEvent()
    data class ChangeDate(val mils: Long?): CreateEvent()
    data class ChangeCoast(val newCoast: String): CreateEvent()
    data class ChangeCycle(val newCycle: SubscriptionPeriod): CreateEvent()
    data class ChangeReminder(val newReminder: SubscriptionReminder): CreateEvent()
    data class LoadSubscriptionById(val id: Int): CreateEvent()
    object OnSave : CreateEvent()
}