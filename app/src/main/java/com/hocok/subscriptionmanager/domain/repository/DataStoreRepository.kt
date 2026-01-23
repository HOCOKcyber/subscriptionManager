package com.hocok.subscriptionmanager.domain.repository

import androidx.datastore.preferences.core.Preferences
import kotlinx.coroutines.flow.Flow

interface DataStoreRepository {
    suspend fun editTheme(isDarkTheme: Boolean)
    fun getPreference(): Flow<Preferences>
}