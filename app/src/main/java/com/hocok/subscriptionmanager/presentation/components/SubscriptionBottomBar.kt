package com.hocok.subscriptionmanager.presentation.components

import android.content.res.Configuration
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.hocok.subscriptionmanager.presentation.theme.SubscriptionManagerTheme

@Composable
fun SubscriptionBottomBar(
    toHome: () -> Unit,
    toSetting: () -> Unit,
){
    BottomAppBar(
        actions = {
            IconButton(
                onClick = toHome
            ) {
                Icon(Icons.Filled.Home, contentDescription = "Localized description")
            }
            IconButton(
                onClick = toSetting
            ) {
                Icon(Icons.Filled.Settings, contentDescription = "Localized description")
            }
        }
    )
}

@Preview(
    name = "defaultLightTheme"
)
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "defaultDarkTheme"
)
@Composable
private fun SubscriptionBottomBarPreview(){
    SubscriptionManagerTheme {
        SubscriptionBottomBar(
            toSetting = {},
            toHome = {}
        )
    }
}