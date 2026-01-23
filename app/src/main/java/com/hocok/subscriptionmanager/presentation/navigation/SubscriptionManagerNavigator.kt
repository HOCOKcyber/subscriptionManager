package com.hocok.subscriptionmanager.presentation.navigation

import androidx.compose.animation.Crossfade
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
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
import com.hocok.subscriptionmanager.presentation.screen.setting.SettingPage
import com.hocok.subscriptionmanager.presentation.theme.SubscriptionManagerTheme

@Composable
fun SubscriptionManagerNavigator(){
    val viewModel = hiltViewModel<NavigationViewModel>()
    val state by viewModel.state.collectAsStateWithLifecycle()

    NavigatorContent(
        state = state
    )

}

@Composable
private fun NavigatorContent(
    state: NavigationState
){
    val backstack = rememberNavBackStack(Route.Home)

    Crossfade(
        targetState = state.isDarkTheme!!
    ) {
        SubscriptionManagerTheme(darkTheme = it) {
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
                            toDetail = { id -> backstack.add(Route.Detail(id)) },
                            toSetting = {backstack.add(Route.Settings)}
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

                    entry<Route.Settings>{
                        SettingPage(
                            onBack = { backstack.saveOnBack() }
                        )
                    }
                }
            )
        }
    }
}

private fun NavBackStack<NavKey>.saveOnBack(): NavKey?{
    return  if (size > 1) removeLastOrNull()
    else null
}
