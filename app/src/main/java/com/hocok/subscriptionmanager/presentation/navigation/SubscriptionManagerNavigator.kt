package com.hocok.subscriptionmanager.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.hocok.subscriptionmanager.presentation.screen.create.CreateSubscription
import com.hocok.subscriptionmanager.presentation.screen.detail.DetailSubscription
import com.hocok.subscriptionmanager.presentation.screen.home.HomePage

@Composable
fun SubscriptionManagerNavigator(){
    val backstack = rememberNavBackStack(Route.Home)

    NavDisplay(
        backStack = backstack,
        onBack = {
            backstack.saveOnBack()
        },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<Route.Home> {
                HomePage(
                    toCreateSubscription = { backstack.add(Route.Edit()) },
                    toDetail = { id -> backstack.add(Route.Detail(id)) }
                )
            }
            entry<Route.Edit> {
                CreateSubscription(
                    onBack = { backstack.saveOnBack() },
                    id = it.id
                ) 
            }

            entry<Route.Detail>{
                DetailSubscription(
                    toEdit = { backstack.add(Route.Edit(it.id)) },
                    onBack = { backstack.saveOnBack() },
                    id = it.id
                )
            }
        }
    )
}

private fun NavBackStack<NavKey>.saveOnBack(): NavKey?{
    return  if (size > 1) removeLastOrNull()
    else null
}
