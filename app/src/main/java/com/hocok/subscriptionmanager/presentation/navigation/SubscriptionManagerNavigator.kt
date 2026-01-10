package com.hocok.subscriptionmanager.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.hocok.subscriptionmanager.presentation.screen.create.CreateSubscription
import com.hocok.subscriptionmanager.presentation.screen.home.HomePage

@Composable
fun SubscriptionManagerNavigator(){
    val backstack = rememberNavBackStack(Route.Home)

    NavDisplay(
        backStack = backstack,
        entryProvider = entryProvider {
            entry<Route.Home> {
                HomePage(
                    toCreateSubscription = { backstack.add(Route.Create) }
                )
            }
            entry<Route.Create> {
                CreateSubscription(
                    onBack = { backstack.removeLastOrNull() }
                ) 
            }
        }
    )
}
