package com.hocok.subscriptionmanager.presentation.screen.setting

import android.content.SharedPreferences
import androidx.core.content.edit
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hocok.subscriptionmanager.core.IS_DARK_THEME
import com.hocok.subscriptionmanager.core.SELECTED_LOCALE
import com.hocok.subscriptionmanager.domain.repository.DataStoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingViewModel @Inject constructor(
    private val dataStoreRep: DataStoreRepository,
    private val sharedPreferences: SharedPreferences,
): ViewModel() {

    private val _state = MutableStateFlow(SettingState())
    val state = _state.asStateFlow()

    fun event(event: SettingEvent){
        when(event){
            is SettingEvent.ChangeLocale -> {
                _state.value = _state.value.copy(
                    selectedLocale = event.newLocale
                )
                sharedPreferences.edit {
                    putString(SELECTED_LOCALE, event.newLocale)
                }
            }
            is SettingEvent.ChangeTheme -> {
                viewModelScope.launch {
                    dataStoreRep.editTheme(event.isDarkTheme)
                }
            }
        }
    }

    init {
        viewModelScope.launch {
            dataStoreRep.getPreference().collect { preferences ->
                _state.value = _state.value.copy(
                    isDarkTheme = preferences[IS_DARK_THEME] ?: false
                )
            }
        }
        _state.value = _state.value.copy(
            selectedLocale = sharedPreferences.getString(SELECTED_LOCALE, "ru") ?: "ru"
        )
    }
}

sealed class SettingEvent(){
    data class ChangeTheme(val isDarkTheme: Boolean): SettingEvent()
    data class ChangeLocale(val newLocale: String): SettingEvent()
}

data class SettingState(
    val isDarkTheme: Boolean = false,
    val selectedLocale: String = "ru"
)