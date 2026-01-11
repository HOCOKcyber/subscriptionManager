package com.hocok.subscriptionmanager.presentation.screen.home

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.domain.usecase.GetAllSubscription
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getAllSubscriptionUseCase: GetAllSubscription
): ViewModel() {

    private val _state = MutableStateFlow<HomeState>(HomeState.Loading)
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            getAllSubscriptionUseCase().collect {subscriptions ->
                _state.value =  if (subscriptions.isEmpty()) HomeState.EmptyDB
                                else HomeState.HomeContent(subscriptions)
            }
        }
    }
}

sealed class HomeState{
    object Loading: HomeState()
    object EmptyDB: HomeState()
    data class HomeContent(val allSubscription: List<Subscription>): HomeState()
}
