package com.hocok.subscriptionmanager.presentation.screen.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hocok.subscriptionmanager.R
import com.hocok.subscriptionmanager.domain.model.SubscriptionIcon
import com.hocok.subscriptionmanager.domain.model.SubscriptionPeriod
import com.hocok.subscriptionmanager.domain.model.SubscriptionReminder
import com.hocok.subscriptionmanager.domain.model.mappers.DetailStateMapper
import com.hocok.subscriptionmanager.domain.usecase.DeleteSubscriptionById
import com.hocok.subscriptionmanager.domain.usecase.GetSubscriptionById
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel(assistedFactory = DetailViewModel.Factory::class)
class DetailViewModel @AssistedInject constructor(
    private val getSubscriptionById: GetSubscriptionById,
    private val deleteSubscriptionById: DeleteSubscriptionById,
    @Assisted private val subscriptionId: Int,
): ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(subscriptionId: Int): DetailViewModel
    }

    private val mapper = DetailStateMapper

    private val _navigationBackEvent = MutableSharedFlow<Boolean>()
    val navigationBackEvent = _navigationBackEvent.asSharedFlow()

    val state = getSubscriptionById(subscriptionId)
        .map { subscription ->
            subscription?.let { mapper.mapFromSubscription(it) }
                    ?: DetailState()
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000),
            DetailState()
        )


    fun event(event: DetailEvent){
        when(event){
            is DetailEvent.DeleteSubscription -> {
                viewModelScope.launch {
                    deleteSubscriptionById(event.id)
                    _navigationBackEvent.emit(true)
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
    data class DeleteSubscription(val id: Int): DetailEvent()
}