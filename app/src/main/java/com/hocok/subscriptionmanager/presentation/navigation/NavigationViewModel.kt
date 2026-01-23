package com.hocok.subscriptionmanager.presentation.navigation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hocok.subscriptionmanager.core.IS_DARK_THEME
import com.hocok.subscriptionmanager.domain.repository.DataStoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class NavigationViewModel @Inject constructor(
    dataStoreRep: DataStoreRepository,
): ViewModel() {

    val state = dataStoreRep.getPreference().map { preferences ->
        NavigationState(
            isDarkTheme = preferences[IS_DARK_THEME] ?: false
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        NavigationState()
    )
}

data class NavigationState(
    val isDarkTheme: Boolean? = false
)