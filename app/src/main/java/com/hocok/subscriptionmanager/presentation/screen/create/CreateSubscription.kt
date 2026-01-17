package com.hocok.subscriptionmanager.presentation.screen.create

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.hocok.subscriptionmanager.R
import com.hocok.subscriptionmanager.domain.model.DateHelper
import com.hocok.subscriptionmanager.domain.model.Displayable
import com.hocok.subscriptionmanager.domain.model.SubscriptionPeriod
import com.hocok.subscriptionmanager.domain.model.SubscriptionReminder
import com.hocok.subscriptionmanager.presentation.components.PropertyItem
import com.hocok.subscriptionmanager.presentation.theme.SubscriptionManagerTheme


@Composable
fun CreateSubscription(
    onBack: () -> Unit,
    id: Int?
) {
    val viewModel = hiltViewModel<CreateViewModel>()
    val state by viewModel.state.collectAsState()

    id?.let {
        LaunchedEffect(true) {
            viewModel.event(CreateEvent.LoadSubscriptionById(it))
        }
    }

    CreateSubscriptionContent(
        state = state,
        onChangeCategory = {viewModel.event(CreateEvent.ChangeCategory(it))},
        onCostChange = {viewModel.event(CreateEvent.ChangeCoast(it))},
        onDateConfirm = {viewModel.event(CreateEvent.ChangeDate(it))},
        onChangePeriod = {viewModel.event(CreateEvent.ChangePeriod(it))},
        onChangeReminder = {viewModel.event(CreateEvent.ChangeReminder(it))},
        onBack = onBack,
        onSave = {
            viewModel.event(CreateEvent.OnSave)
            onBack()
        }
    )
}

@Composable
private fun CreateSubscriptionContent(
    state: CreateState,
    onChangeCategory: (String) -> Unit,
    onCostChange: (String) -> Unit,
    onDateConfirm: (Long?) -> Unit,
    onChangePeriod: (SubscriptionPeriod) -> Unit,
    onChangeReminder: (SubscriptionReminder) -> Unit,
    onBack: () -> Unit,
    onSave: () -> Unit,
){
    Scaffold {innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            val paddingModifier = Modifier.padding(bottom = 16.dp)
                .padding(horizontal = 16.dp)
                .fillMaxWidth()

            Row{
                Button(
                    onClick = onBack,
                    modifier = Modifier.padding(end = 16.dp)
                ) {
                    Box(Modifier.size(30.dp).background(Color.Green))
                }
                Text(
                    text = stringResource(R.string.create_subscription)
                )
            }

            TextField(
                value = state.category,
                onValueChange = onChangeCategory,
                placeholder = {
                    Text(text = stringResource(R.string.enter_category))
                },
                modifier = paddingModifier
            )
            TextField(
                value = state.cost,
                onValueChange = onCostChange,
                placeholder = {
                    Text(text = stringResource(R.string.enter_coast))
                },
                modifier = paddingModifier
            )
            PropertyItem(
                title = stringResource(R.string.date),
                modifier = paddingModifier
            ) {
                val selectedDate = state.pikedDate?.let { DateHelper.convertDateToString(it) }
                    ?: stringResource(R.string.choose_date)

                DatePickerModal(
                    selectedDate = selectedDate,
                    onConfirm = onDateConfirm
                )
            }
            PropertyItem(
                title = stringResource(R.string.period),
                modifier = paddingModifier
            ) {
                DropdownPicker(
                    options = SubscriptionPeriod.entries,
                    selectedOption = state.period,
                    onSelect = onChangePeriod
                )
            }
            PropertyItem(
                title = stringResource(R.string.remind),
                modifier = paddingModifier
            ) {
                DropdownPicker(
                    options = SubscriptionReminder.entries,
                    selectedOption = state.reminder,
                    onSelect = onChangeReminder
                )
            }
            Spacer(Modifier.weight(1f))
            Button(
                onClick = onSave,
                modifier = paddingModifier
            ) {
                Text(
                    text = stringResource(R.string.save)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DatePickerModal(
    selectedDate: String,
    onConfirm: (mils: Long?) -> Unit,
){
    val datePickerState = rememberDatePickerState()
    var showModal by remember { mutableStateOf(false) }

    TextButton(
        onClick = { showModal = !showModal }
    ) {
        Text(
            text = selectedDate
        )
    }

    if (showModal)
        DatePickerDialog(
            onDismissRequest = { showModal = false },
            confirmButton = {
                TextButton(onClick = {
                    onConfirm(datePickerState.selectedDateMillis)
                    showModal = false
                }) {
                    Text(text = stringResource(R.string.ok))
                }
            },
            dismissButton = {
                TextButton(onClick = { showModal = false }) {
                    Text(text = stringResource(R.string.cancel))
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
}

// Принимает список значений в виде stringRes (int)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun <T: Displayable> DropdownPicker(
    options: List<T>,
    selectedOption: T,
    onSelect: (T) -> Unit,
){
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = {
        expanded = it
        Log.d("CREATE EXPAND", expanded.toString())
    }) {
        TextButton(
            onClick = {expanded = !expanded}
        ) {
            Text(
                text = stringResource(selectedOption.displayResId)
            )
        }
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = {expanded = false}) {
            options.forEach {option ->
                DropdownMenuItem(
                    onClick = {
                        onSelect(option)
                        expanded = false
                              },
                    text = {
                        Text(text = stringResource(option.displayResId))
                    }
                )
            }
        }
    }
}

@Preview
@Composable
private fun CreateSubscriptionPreview(){
    SubscriptionManagerTheme {
        CreateSubscriptionContent(
            state = CreateState(),
            onBack = {},
            onChangeCategory = {},
            onSave = {},
            onCostChange = {},
            onDateConfirm = {},
            onChangePeriod = {},
            onChangeReminder = {}
        )
    }
}