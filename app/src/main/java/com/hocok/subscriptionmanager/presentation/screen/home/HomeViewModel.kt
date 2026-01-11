package com.hocok.subscriptionmanager.presentation.screen.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.usecase.GetAllSubscription
import com.hocok.subscriptionmanager.domain.usecase.GetMonthlyAmount
import com.hocok.subscriptionmanager.domain.usecase.GetUpcomingSubscription
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getAllSubscriptionUseCase: GetAllSubscription,
    private val getUpcomingSubscription: GetUpcomingSubscription,
    private val getMonthlyAmount: GetMonthlyAmount,
): ViewModel() {

    private val _state = MutableStateFlow<HomeState>(HomeState.Loading)
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            viewModelScope.launch {
                val allSubscriptionsFlow = getAllSubscriptionUseCase()
                val monthlyAmountFlow = getMonthlyAmount()
                val upcomingFlow = getUpcomingSubscription()

                combine(
                    allSubscriptionsFlow,
                    monthlyAmountFlow,
                    upcomingFlow
                ) { subscriptions, monthlyAmount, upcomingPayments ->
                    Triple(subscriptions, monthlyAmount, upcomingPayments)
                }.collect { (subscriptions, monthlyAmount, upcomingPayments) ->
                    if (subscriptions.isEmpty()) {
                        _state.value = HomeState.EmptyDB
                    } else {
                        Log.d("HOME PAGE UPDATE", "Update")
                        Log.d("HOME PAGE UPDATE", "$monthlyAmount")
                        _state.value = HomeState.HomeContent(
                            allSubscription = subscriptions,
                            monthlyAmount = monthlyAmount,
                            upcomingPayments = upcomingPayments
                        )
                    }
                }
            }
        }
    }
}

sealed class HomeState{
    object Loading: HomeState()
    object EmptyDB: HomeState()
    data class HomeContent(
        val allSubscription: List<Subscription>,
        val upcomingPayments: List<Subscription> = listOf(),
        val monthlyAmount: Double = 0.0,
    ): HomeState()
}
