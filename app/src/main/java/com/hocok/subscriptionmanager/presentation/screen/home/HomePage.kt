package com.hocok.subscriptionmanager.presentation.screen.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.hocok.subscriptionmanager.R
import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.presentation.components.SubscriptionCard
import com.hocok.subscriptionmanager.presentation.components.UpcomingSubscriptionCard
import com.hocok.subscriptionmanager.presentation.theme.SubscriptionManagerTheme


@Composable
fun HomePage(
    toCreateSubscription: () -> Unit,
    toDetail: (id: Int) -> Unit,
){
    val viewmodel = hiltViewModel<HomeViewModel>()
    val state by viewmodel.state.collectAsState()

    HomePageWrapper(
        state = state,
        toDetail = toDetail,
        toCreateSubscription = toCreateSubscription
    )
}

@Composable
private fun HomePageWrapper(
    state: HomeState,
    toDetail: (id: Int) -> Unit,
    toCreateSubscription: () -> Unit,
){
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        floatingActionButton = {
            SubscriptionFloatingButton(toCreateSubscription)
        }
    ) { innerPadding ->

        when(state){
            is HomeState.Loading, is HomeState.EmptyDB -> {
                EmptyHome()
            }
            is HomeState.HomeContent -> {
                HomeContent(
                    innerPadding = innerPadding,
                    state = state,
                    toDetail = toDetail
                )
            }
        }
    }
}

@Composable
private fun EmptyHome(){
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(R.drawable.money),
            contentDescription = null
        )
        Text(
            text = stringResource(R.string.add_first_subscription),
            modifier = Modifier.padding(top = 16.dp),
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun HomeContent(
    state: HomeState.HomeContent,
    toDetail: (id: Int) -> Unit,
    innerPadding: PaddingValues = PaddingValues(0.dp),
){
    Column(
        modifier = Modifier
            .padding(innerPadding)
            .padding(horizontal = 24.dp)
    ) {
        MonthlyAmountCard(
            amount = state.monthlyAmount
        )
        Text(
            text = stringResource(R.string.upcoming_payments),
            modifier = Modifier.padding(bottom = 18.dp)
        )
        LazyRow(
            modifier = Modifier.padding(bottom = 24.dp)
        ){
            items(state.upcomingPayments){
                UpcomingSubscriptionCard(
                    it,
                    modifier = Modifier.padding(end = 16.dp).clickable{
                        toDetail(it.id)
                    },
                )
            }
        }
        Text(
            text = stringResource(R.string.my_subscriptions),
            modifier = Modifier.padding(bottom = 16.dp)
        )
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
        ) {
            items(state.allSubscription){
                SubscriptionCard(
                    it,
                    modifier = Modifier.padding(bottom = 16.dp).clickable{
                        toDetail(it.id)
                    }
                )
            }
        }
    }
}

@Composable
fun MonthlyAmountCard(
    amount: Double,
    modifier: Modifier = Modifier
){
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxWidth()
    ) {
        Text(
            text = amount.toString(),
        )
        Text(
            text = stringResource(R.string.monthly_amount)
        )
    }
}

@Composable
private fun SubscriptionFloatingButton(
    toCreateSubscription: () -> Unit,
){
    Box(
        modifier = Modifier.size(50.dp)
            .background(Color.Green)
            .clickable{toCreateSubscription()}
    )
}

@Preview
@Composable
private fun HomePagePreview(){
    SubscriptionManagerTheme {
        HomePageWrapper(
            toCreateSubscription = {},
            toDetail = {},
            state = HomeState.HomeContent(
                allSubscription = Subscription.EXAMPLE_DATA,
                upcomingPayments = Subscription.EXAMPLE_DATA.subList(0,1),
                monthlyAmount = 1400.0
            )
        )
    }
}
