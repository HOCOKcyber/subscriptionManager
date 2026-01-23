package com.hocok.subscriptionmanager.presentation.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hocok.subscriptionmanager.R
import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.presentation.theme.SubscriptionManagerTheme

@Composable
fun UpcomingSubscriptionCard(
    subscription: Subscription,
    modifier: Modifier = Modifier
){
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondary,
            contentColor = MaterialTheme.colorScheme.onSecondary,
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.padding(bottom = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                SubscriptionIconView(
                    icon = subscription.icon,
                    modifier = Modifier.padding(end = 12.dp)
                        .size(55.dp)
                )
                Column {
                    Text(
                        text = stringResource(R.string.currency, subscription.cost),
                        style = MaterialTheme.typography.titleMedium,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = stringResource(R.string.period_string, stringResource(subscription.period.displayResId)),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
            }
            Text(
                text = subscription.category,
                style = MaterialTheme.typography.titleMedium,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = stringResource(
                    subscription.getTextIdNextPayment(),
                    subscription.nextPaymentInDay
                ),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary,
            )
        }
    }
}

@Preview(
    name = "lightTheme"
)
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "darkTheme"
)
@Preview(
    locale="en",
    name = "english"
)
@Composable
private fun UpcomingSubscriptionCardPreview(){
    SubscriptionManagerTheme {
        UpcomingSubscriptionCard(
            subscription = Subscription.EXAMPLE_DATA.first()
        )
    }
}
