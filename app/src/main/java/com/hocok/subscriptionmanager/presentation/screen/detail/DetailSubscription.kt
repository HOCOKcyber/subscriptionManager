package com.hocok.subscriptionmanager.presentation.screen.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.hocok.subscriptionmanager.R
import com.hocok.subscriptionmanager.domain.model.DateHelper
import com.hocok.subscriptionmanager.domain.model.SubscriptionIcon
import com.hocok.subscriptionmanager.domain.model.SubscriptionPeriod
import com.hocok.subscriptionmanager.domain.model.SubscriptionReminder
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
    val viewModel: DetailViewModel = hiltViewModel()
    val state by viewModel.state.collectAsState()

    LaunchedEffect(true) {
        viewModel.event(DetailEvent.LoadSubscriptionById(id))
    }

    DetailSubscriptionContent(
        state = state,
        onBack = onBack,
        toEdit = toEdit
    )
}

@Composable
private fun DetailSubscriptionContent(
    state: DetailState,
    toEdit: () -> Unit,
    onBack: () -> Unit,
){
    Scaffold {innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            Button(
                onClick = onBack
            ) {
                Text(
                    text = stringResource(R.string.back)
                )
            }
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
            Button(
                onClick = toEdit
            ) {
                Text(
                    text = stringResource(R.string.edit)
                )
            }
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
                modifier = Modifier.size(100.dp)
            )
            Text(
                text = category
            )
        }
        Text(
            text = stringResource(R.string.currency, coast)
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
    PropertyItem(
        title = stringResource(R.string.date_last_payment),
    ){
        Text(text = lastPayment)
    }

    PropertyItem(
        title = stringResource(R.string.date_next_payment)
    ){
        Text(text = nextPayment)
    }

    PropertyItem(
        title = stringResource(R.string.period),
    ){
        Text(stringResource(cycle.displayResId))
    }

    PropertyItem(
        title = stringResource(R.string.remind),
    ){
        Text(text = stringResource(reminder.displayResId))
    }
}

@Preview
@Composable
private fun DetailSubscriptionPreview(){
    SubscriptionManagerTheme {
        val nowDate = DateHelper.convertDateToString(LocalDate.now())
        val nextDate = DateHelper.convertDateToString(
            DateHelper.calculateNextPaymentDate(LocalDate.now(), SubscriptionPeriod.MONTH))
        DetailSubscriptionContent(
            toEdit = {},
            onBack = {},
            state = DetailState(
                category = "Category",
                lastPayment = nowDate,
                nextPayment = nextDate
            )
        )
    }
}