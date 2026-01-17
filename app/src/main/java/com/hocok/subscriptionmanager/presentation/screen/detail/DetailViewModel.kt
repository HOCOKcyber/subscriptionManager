package com.hocok.subscriptionmanager.presentation.screen.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hocok.subscriptionmanager.R
import com.hocok.subscriptionmanager.domain.model.SubscriptionIcon
import com.hocok.subscriptionmanager.domain.model.SubscriptionPeriod
import com.hocok.subscriptionmanager.domain.model.SubscriptionReminder
import com.hocok.subscriptionmanager.domain.model.mappers.DetailStateMapper
import com.hocok.subscriptionmanager.domain.usecase.GetSubscriptionById
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val getSubscriptionById: GetSubscriptionById,
): ViewModel() {
    private val mapper = DetailStateMapper

    private val _state = MutableStateFlow(DetailState())
    val state = _state.asStateFlow()

    fun event(event: DetailEvent){
        when(event){
            is DetailEvent.LoadSubscriptionById -> {
                viewModelScope.launch {
                    getSubscriptionById(event.id).collect { _state.value = mapper.mapFromSubscription(it)}
                }
            }
        }
    }
}

data class DetailState(
    val cost: Double = .0,
    val category: String = "",
    val lastPayment: String = "",
    val nextPayment: String = "",
    val period: SubscriptionPeriod = SubscriptionPeriod.MONTH,
    val reminder: SubscriptionReminder = SubscriptionReminder.DAY_BEFORE,
    val icon: SubscriptionIcon = SubscriptionIcon.StandardIcon(_id = 0, resId = R.drawable.money),
)

sealed class DetailEvent(){
    data class LoadSubscriptionById(val id: Int): DetailEvent()
}