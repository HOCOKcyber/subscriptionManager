package com.hocok.subscriptionmanager.presentation.screen.setting

import android.content.res.Configuration
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hocok.subscriptionmanager.R
import com.hocok.subscriptionmanager.presentation.components.BackButton
import com.hocok.subscriptionmanager.presentation.components.SubscriptionBottomBar
import com.hocok.subscriptionmanager.presentation.navigation.Route
import com.hocok.subscriptionmanager.presentation.theme.SubscriptionManagerTheme

@Composable
fun SettingPage(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val viewModel = hiltViewModel<SettingViewModel>()
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    SettingPageContent(
        onBack = onBack,
        isDarkTheme = state.isDarkTheme,
        selectedLocale = state.selectedLocale,
        modifier = modifier,
        changeTheme = {viewModel.event(SettingEvent.ChangeTheme(it))},
        changeLocale = {
            viewModel.event(SettingEvent.ChangeLocale(it))
            Toast.makeText(context, R.string.reboot_app, Toast.LENGTH_SHORT).show()
        },
    )
}

@Composable
private fun SettingPageContent(
    onBack: () -> Unit,
    isDarkTheme: Boolean,
    selectedLocale: String,
    changeLocale: (String) -> Unit,
    changeTheme: (Boolean) -> Unit,
    modifier: Modifier = Modifier
){
    Scaffold(
        bottomBar = {
            SubscriptionBottomBar(
                toHome = onBack,
                toSetting = {},
                selectedRoute = Route.Settings,
            )
        }
    ) {innerPadding ->
        Column(
            modifier = modifier.padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            BackButton(
                onBack = onBack,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            SettingChooseOption(
                title = stringResource(R.string.change_theme),
                options = listOf(
                    Pair(R.string.ligth_theme, false),
                    Pair(R.string.dark_theme, true),
                ),
                selectedOption = isDarkTheme,
                changeOption = changeTheme,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            SettingChooseOption(
                title = stringResource(R.string.change_locale),
                options = listOf(
                    Pair(R.string.english_language, "en"),
                    Pair(R.string.russian_language, "ru"),
                ),
                selectedOption = selectedLocale,
                changeOption = changeLocale,
            )
        }
    }
}

@Composable
private fun <T> SettingChooseOption(
    title: String,
    options: List<Pair<Int, T>>,
    selectedOption: T,
    changeOption: (T) -> Unit,
    modifier: Modifier = Modifier,
){
    Column(
        modifier = modifier
    ){
        Text(
            text = title,
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.titleMedium,
        )
        LazyRow(
            modifier = Modifier.fillMaxWidth()
        ) {
            items(items = options, key = { it.second!! }){
                val isSelected = it.second == selectedOption
                FilterChip(
                    selected = isSelected,
                    onClick = { changeOption(it.second) },
                    label = {
                        Text(
                            text = stringResource(it.first),
                            color = MaterialTheme.colorScheme.primary,
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    },
                    modifier = Modifier.padding(end = 8.dp),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedLabelColor = MaterialTheme.colorScheme.secondary,
                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                    )
                )
            }
        }
    }
}

@Preview(
    showBackground = true,
    name = "defaultLightTheme"
)
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "defaultDarkTheme"
)
@Preview(
    locale = "en",
    name = "EnglishLightTheme"
)
@Composable
private fun SettingPagePreview(){
    SubscriptionManagerTheme {
        SettingPageContent(
            isDarkTheme = false,
            selectedLocale = "en",
            onBack = {},
            changeTheme = {},
            changeLocale = {}
        )
    }
}