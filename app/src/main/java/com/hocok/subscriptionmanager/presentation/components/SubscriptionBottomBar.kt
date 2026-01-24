package com.hocok.subscriptionmanager.presentation.components

import android.content.res.Configuration
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hocok.subscriptionmanager.R
import com.hocok.subscriptionmanager.presentation.navigation.Route
import com.hocok.subscriptionmanager.presentation.theme.SubscriptionManagerTheme

@Composable
fun SubscriptionBottomBar(
    toHome: () -> Unit,
    toSetting: () -> Unit,
    selectedRoute: Route,
    modifier: Modifier = Modifier,
    isShow: Boolean = true,
){
    AnimatedVisibility(
        visible = isShow,
        enter = scaleIn() + fadeIn() + expandVertically(),
        exit = scaleOut() + fadeOut() + shrinkVertically(),
        modifier = modifier,
    ) {
        NavigationBar(
            modifier = Modifier.shadow(8.dp)
        ) {
            NavigationBarItem(
                selected = selectedRoute is Route.Home,
                onClick = toHome,
                icon = {
                    Icon(Icons.Default.Home,
                        contentDescription = stringResource(R.string.home))
                       },
                label = { Text(stringResource(R.string.home)) }
            )
            NavigationBarItem(
                selected = selectedRoute is Route.Settings,
                onClick = toSetting,
                icon = {
                    Icon(Icons.Default.Settings,
                        contentDescription = stringResource(R.string.settings))
                       },
                label = { Text(stringResource(R.string.settings)) }
            )
        }
    }
}

@Preview(
    name = "defaultLightTheme"
)
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "defaultDarkTheme"
)
@Preview(
    locale = "en",
    name = "englishLightTheme"
)
@Composable
private fun SubscriptionBottomBarPreview(){
    SubscriptionManagerTheme {
        SubscriptionBottomBar(
            toSetting = {},
            toHome = {},
            selectedRoute = Route.Home,
            isShow = true,
        )
    }
}