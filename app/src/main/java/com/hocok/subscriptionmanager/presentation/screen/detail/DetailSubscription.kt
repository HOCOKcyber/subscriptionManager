package com.hocok.subscriptionmanager.presentation.screen.detail

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hocok.subscriptionmanager.R
import com.hocok.subscriptionmanager.domain.model.DateHelper
import com.hocok.subscriptionmanager.domain.model.SubscriptionIcon
import com.hocok.subscriptionmanager.domain.model.SubscriptionPeriod
import com.hocok.subscriptionmanager.domain.model.SubscriptionReminder
import com.hocok.subscriptionmanager.presentation.components.ActiveButton
import com.hocok.subscriptionmanager.presentation.components.BackButton
import com.hocok.subscriptionmanager.presentation.components.PropertyItem
import com.hocok.subscriptionmanager.presentation.components.SubscriptionIconView
import com.hocok.subscriptionmanager.presentation.theme.SubscriptionManagerTheme
import java.time.LocalDate

@Composable
fun DetailSubscription(
    toEdit: () -> Unit,
    onBack: () -> Unit,
    id: Int,
){
    val viewModel = hiltViewModel<DetailViewModel, DetailViewModel.Factory>{ factory ->
        factory.create(id)
    }
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.navigationBackEvent.collect { if (it) onBack() }
    }

    DetailSubscriptionContent(
        state = state,
        onBack = onBack,
        toEdit = toEdit,
        onDelete = {viewModel.event(DetailEvent.DeleteSubscription(id))}
    )
}

@Composable
private fun DetailSubscriptionContent(
    state: DetailState,
    toEdit: () -> Unit,
    onBack: () -> Unit,
    onDelete: () -> Unit,
){
    Scaffold{ innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            BackButton(
                onBack = onBack,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            SubscriptionPreview(
                category = state.category,
                coast = state.cost,
                icon = state.icon,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            SubscriptionDetail(
                lastPayment = state.lastPayment,
                nextPayment = state.nextPayment,
                cycle = state.period,
                reminder = state.reminder
            )
            Spacer(Modifier.weight(1f))
            ActiveButton(
                onClick = toEdit,
                title = stringResource(R.string.edit),
                modifier = Modifier.padding(bottom = 8.dp)
            )
            ActiveButton(
                onClick = onDelete,
                title = stringResource(R.string.delete),
                containerColor = MaterialTheme.colorScheme.errorContainer,
                textColor = MaterialTheme.colorScheme.onErrorContainer,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }
    }
}

@Composable
private fun SubscriptionPreview(
    category: String,
    coast: Double,
    icon: SubscriptionIcon,
    modifier: Modifier = Modifier
){
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            SubscriptionIconView(
                icon = icon,
                modifier = Modifier.padding(bottom = 16.dp)
                    .size(70.dp)
            )
            Text(
                text = category,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
                fontSize = 25.sp,
            )
        }
        Text(
            text = stringResource(R.string.currency, coast),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            fontSize = 25.sp
        )
    }
}

@Composable
private fun SubscriptionDetail(
    lastPayment: String,
    nextPayment: String,
    cycle: SubscriptionPeriod,
    reminder: SubscriptionReminder,
){
    val bottomPaddingModifier = Modifier.padding(bottom = 16.dp)

    DetailProperty(
        title = stringResource(R.string.date_last_payment),
        text = lastPayment,
        modifier = bottomPaddingModifier
    )
    DetailProperty(
        title = stringResource(R.string.date_next_payment),
        text = nextPayment,
        modifier = bottomPaddingModifier
    )
    DetailProperty(
        title = stringResource(R.string.period),
        text = stringResource(cycle.displayResId),
        modifier = bottomPaddingModifier
    )
    DetailProperty(
        title = stringResource(R.string.remind),
        text = stringResource(reminder.displayResId),
        modifier = bottomPaddingModifier
    )
}

@Composable
private fun DetailProperty(
    title: String,
    text: String,
    modifier: Modifier = Modifier,
){
    PropertyItem(
        title = title,
        modifier = modifier
    ){
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.primary,
        )
    }
}

@Preview(
    showBackground = true,
    name = "defaultLightTheme"
)
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    name = "defaultDarkTheme"
)
@Preview(
    showBackground = true,
    locale = "en",
    name = "EnglishLightTheme"
)
@Composable
private fun DetailSubscriptionPreview(){
    SubscriptionManagerTheme {
        val nowDate = DateHelper.convertDateToString(LocalDate.now())
        val nextDate = DateHelper.convertDateToString(
            DateHelper.calculateNextPaymentDate(LocalDate.now(), SubscriptionPeriod.MONTH))
        DetailSubscriptionContent(
            toEdit = {},
            onBack = {},
            onDelete = {},
            state = DetailState(
                category = "Category",
                lastPayment = nowDate,
                nextPayment = nextDate,
            )
        )
    }
}