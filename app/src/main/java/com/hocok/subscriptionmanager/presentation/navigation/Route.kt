package com.hocok.subscriptionmanager.presentation.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Route {
    @Serializable
    object Home: Route(), NavKey

    @Serializable
    data class Edit(val id: Int? = null): Route(), NavKey

    @Serializable
    data class Detail(val id: Int): Route(), NavKey

    @Serializable
    object Settings: Route(), NavKey
}