package com.hocok.subscriptionmanager.core

import androidx.datastore.preferences.core.booleanPreferencesKey

// DataStore
const val DATA_STORE_NAME = "data_store_settings"
val IS_DARK_THEME = booleanPreferencesKey("isDarkTheme")

// ROOM
const val SUBSCRIPTION_DATABASE_NAME = "SubscriptionDatabase"

// SharedPreferences
const val SHARED_PREFERENCES_NAME = "shared_preferences_settings"
const val SELECTED_LOCALE = "selectedLocale"
