package com.hocok.subscriptionmanager.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hocok.subscriptionmanager.R
import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.presentation.theme.SubscriptionManagerTheme

@Composable
fun SubscriptionCard(
    subscription: Subscription,
    modifier: Modifier = Modifier
){
    Card(
        modifier = modifier,
        border = BorderStroke(1.dp, Color.Green)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            Image(
//                TODO("Create norm icon")
                painter = painterResource(R.drawable.money),
                contentDescription = null,
                modifier = Modifier.size(70.dp)
                    .padding(end = 12.dp)
            )
            Column {
                Text(
                    text = subscription.category,
                    modifier = Modifier.padding(bottom = 6.dp)
                )
                Text(
                    text = stringResource(subscription.getTextIdNextPayment(), subscription.nextPaymentInDay)
                )
            }
            Spacer(Modifier.weight(1f))
            Column {
                Text(
                    text = stringResource(R.string.currency, subscription.coast)
                )
                Text(
                    text = stringResource(R.string.period_string, stringResource(subscription.period.displayResId))
                )
            }
        }
    }
}

@Preview
@Composable
private fun SubscriptionCardPreview(){
    SubscriptionManagerTheme {
        SubscriptionCard(
            subscription = Subscription.EXAMPLE_DATA.first()
        )
    }
}