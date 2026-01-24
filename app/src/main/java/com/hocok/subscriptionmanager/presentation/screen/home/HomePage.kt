package com.hocok.subscriptionmanager.presentation.screen.home

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hocok.subscriptionmanager.R
import com.hocok.subscriptionmanager.domain.model.Subscription
import com.hocok.subscriptionmanager.presentation.components.SubscriptionBottomBar
import com.hocok.subscriptionmanager.presentation.components.SubscriptionCard
import com.hocok.subscriptionmanager.presentation.components.UpcomingSubscriptionCard
import com.hocok.subscriptionmanager.presentation.navigation.Route
import com.hocok.subscriptionmanager.presentation.theme.SubscriptionManagerTheme


@Composable
fun HomePage(
    toCreateSubscription: () -> Unit,
    toDetail: (id: Int) -> Unit,
    toSetting: () -> Unit,
){
    val viewmodel = hiltViewModel<HomeViewModel>()
    val state by viewmodel.state.collectAsStateWithLifecycle()

    HomePageWrapper(
        state = state,
        toDetail = toDetail,
        toCreateSubscription = toCreateSubscription,
        toSetting = toSetting
    )
}

@Composable
private fun HomePageWrapper(
    state: HomeState,
    toDetail: (id: Int) -> Unit,
    toCreateSubscription: () -> Unit,
    toSetting: () -> Unit,
){
//    Анимация bottomBar
    val lazyState = rememberLazyListState()

    val lastVisibleIndex = remember { mutableIntStateOf(0) }
    val isShowBottom = remember { mutableStateOf(true) }

    LaunchedEffect(lazyState.isScrollInProgress) {
        if (lazyState.firstVisibleItemIndex < lastVisibleIndex.intValue){
            isShowBottom.value = true
        }
        else if (lazyState.firstVisibleItemIndex > lastVisibleIndex.intValue){
            isShowBottom.value = false
        }

        lastVisibleIndex.intValue = lazyState.firstVisibleItemIndex
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        floatingActionButton = {
            SubscriptionFloatingButton(toCreateSubscription)
        },
        bottomBar = {
            SubscriptionBottomBar(
                toHome = {},
                toSetting = toSetting,
                selectedRoute = Route.Home,
                isShow = isShowBottom.value,
            )
        }
    ) { innerPadding ->

        when(state){
            is HomeState.EmptyDB -> {
                EmptyHome()
            }
            is HomeState.HomeContent -> {
                HomeContent(
                    innerPadding = innerPadding,
                    state = state,
                    toDetail = toDetail,
                    lazyState = lazyState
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
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
    }
}

@Composable
private fun HomeContent(
    state: HomeState.HomeContent,
    toDetail: (id: Int) -> Unit,
    lazyState: LazyListState,
    innerPadding: PaddingValues = PaddingValues(0.dp),
){
    LazyColumn(
        state = lazyState,
        modifier = Modifier
            .padding(innerPadding)
            .padding(horizontal = 16.dp)
    ) {
        item{
            MonthlyAmountCard(
                amount = state.monthlyAmount
            )
        }
        item {
            Text(
                text = stringResource(R.string.upcoming_payments),
                modifier = Modifier.padding(bottom = 18.dp),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            LazyRow(
                modifier = Modifier.padding(bottom = 24.dp)
            ) {
                items(state.upcomingPayments) {
                    UpcomingSubscriptionCard(
                        it,
                        modifier = Modifier.padding(end = 16.dp).clickable {
                            toDetail(it.id)
                        },
                    )
                }
            }
        }

        item{
            Text(
                text = stringResource(R.string.my_subscriptions),
                modifier = Modifier.padding(bottom = 16.dp),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }

        items(state.allSubscription, key = {it.id}){
            SubscriptionCard(
                it,
                modifier = Modifier.padding(bottom = 16.dp).clickable{
                    toDetail(it.id)
                }
            )
        }
    }
}

@Composable
private fun MonthlyAmountCard(
    amount: Double,
    modifier: Modifier = Modifier
){
    Card(
        modifier = modifier.fillMaxWidth().padding(bottom = 24.dp),
        colors = CardDefaults.cardColors(
            contentColor = MaterialTheme.colorScheme.onSecondary,
            containerColor = MaterialTheme.colorScheme.secondary,
        ),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(vertical = 24.dp).fillMaxWidth()
        ) {
            Image(
                painter = painterResource(R.drawable.money),
                contentDescription = null,
                modifier = Modifier.padding(bottom = 16.dp)
                    .size(40.dp)
                    .border(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.tertiary,
                        shape = CircleShape
                    )
            )
            Text(
                text = amount.toString(),
                style = MaterialTheme.typography.headlineMedium,
                fontSize = 24.sp,
                modifier = Modifier.padding(bottom = 8.dp),
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = stringResource(R.string.monthly_amount),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun SubscriptionFloatingButton(
    toCreateSubscription: () -> Unit,
    modifier: Modifier = Modifier
){
    IconButton(
        onClick = toCreateSubscription,
        modifier = modifier.size(50.dp)
            .background(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = CircleShape
            )
    ){
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary
        )
    }
}

@Preview(
    showBackground = true,
    heightDp = 1700,
    name = "defaultLightTheme"
)
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    heightDp = 1700,
    name = "defaultDarkTheme"
)
@Preview(
    heightDp = 1700,
    locale = "en",
    name = "EnglishLightTheme"
)
@Composable
private fun HomePagePreview(){
    SubscriptionManagerTheme {
        val homeWithContent = HomeState.HomeContent(
            allSubscription = Subscription.EXAMPLE_DATA,
            upcomingPayments = Subscription.EXAMPLE_DATA.subList(0,1),
            monthlyAmount = 1400.0
        )
        val homeWithoutContent = HomeState.EmptyDB
        Column{
            Box(modifier = Modifier.height(850.dp)) {
                HomePageWrapper(
                    toCreateSubscription = {},
                    toDetail = {},
                    state = homeWithoutContent,
                    toSetting = {}
                )
            }
            Box(Modifier.height(16.dp).fillMaxWidth().background(Color.Green))
            Box(modifier = Modifier.height(850.dp)) {
                HomePageWrapper(
                    toCreateSubscription = {},
                    toDetail = {},
                    state = homeWithContent,
                    toSetting = {}
                )
            }
        }
    }
}
