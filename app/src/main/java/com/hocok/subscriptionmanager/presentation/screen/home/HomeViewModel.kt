package com.hocok.subscriptionmanager.presentation.screen.home

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.hocok.subscriptionmanager.domain.model.Subscription
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class HomeViewModel: ViewModel() {

    private val _state = MutableStateFlow(Subscription.EXAMPLE_DATA)
    val state = _state.asStateFlow()

}

