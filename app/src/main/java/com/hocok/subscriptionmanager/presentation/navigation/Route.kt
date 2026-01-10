package com.hocok.subscriptionmanager.presentation.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Route {
    @Serializable
    object Home: Route(), NavKey

    @Serializable
    object Create: Route(), NavKey

    @Serializable
    data class Detail(val id: Int): Route(), NavKey

    @Serializable
    object Error: Route(), NavKey
}