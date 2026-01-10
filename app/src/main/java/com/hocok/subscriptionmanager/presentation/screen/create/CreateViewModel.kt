package com.hocok.subscriptionmanager.presentation.screen.create

import androidx.lifecycle.ViewModel
import com.hocok.subscriptionmanager.domain.model.SubscriptionPeriod
import com.hocok.subscriptionmanager.domain.model.SubscriptionReminder
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CreateViewModel: ViewModel() {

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
                val newDate = event.mils?.let { convertMillisToDate(it) } ?: ""
                _state.value = _state.value.copy(date = newDate)
            }
            is CreateEvent.ChangeCycle -> {
                _state.value = _state.value.copy(cycle = event.newCycle)
            }
            is CreateEvent.ChangeReminder -> {
                _state.value = _state.value.copy(reminder = event.newReminder)
            }
            is CreateEvent.OnSave -> {

            }
        }
    }

}

data class CreateState(
    val category: String = "",
    val date: String = "",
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
    object OnSave : CreateEvent()
}

fun convertMillisToDate(millis: Long): String {
    val formatter = SimpleDateFormat("MM/dd/yyyy", Locale.getDefault())
    return formatter.format(Date(millis))
}