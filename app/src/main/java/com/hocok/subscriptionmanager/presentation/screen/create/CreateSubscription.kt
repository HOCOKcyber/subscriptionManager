package com.hocok.subscriptionmanager.presentation.screen.create

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hocok.subscriptionmanager.R
import com.hocok.subscriptionmanager.domain.model.DateHelper
import com.hocok.subscriptionmanager.domain.model.Displayable
import com.hocok.subscriptionmanager.domain.model.SubscriptionPeriod
import com.hocok.subscriptionmanager.domain.model.SubscriptionReminder
import com.hocok.subscriptionmanager.presentation.components.ActiveButton
import com.hocok.subscriptionmanager.presentation.components.BackButton
import com.hocok.subscriptionmanager.presentation.components.PropertyItem
import com.hocok.subscriptionmanager.presentation.theme.SubscriptionManagerTheme

/**
 * Используется для создания Subscription
 * или же для его редактирования, но для этого нужно id
 * */
@Composable
fun CreateSubscription(
    onBack: () -> Unit,
    id: Int? = null,
) {
    val viewModel = hiltViewModel<CreateViewModel, CreateViewModel.Factory>{factory ->
        factory.create(id)
    }
    val state by viewModel.state.collectAsStateWithLifecycle()

    if (state.shouldBack) onBack()

    val titleTopBar = stringResource(
        id?.let { R.string.edit } ?: R.string.create_subscription
    )

    CreateSubscriptionContent(
        state = state,
        titleTopBar = titleTopBar,
        onChangeCategory = {viewModel.event(CreateEvent.ChangeCategory(it))},
        onCostChange = {viewModel.event(CreateEvent.ChangeCoast(it))},
        onDateConfirm = {viewModel.event(CreateEvent.ChangeDate(it))},
        onChangePeriod = {viewModel.event(CreateEvent.ChangePeriod(it))},
        onChangeReminder = {viewModel.event(CreateEvent.ChangeReminder(it))},
        onBack = onBack,
        onSave = { viewModel.event(CreateEvent.OnSave) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CreateSubscriptionContent(
    state: CreateState,
    titleTopBar: String,
    onChangeCategory: (String) -> Unit,
    onCostChange: (String) -> Unit,
    onDateConfirm: (Long?) -> Unit,
    onChangePeriod: (SubscriptionPeriod) -> Unit,
    onChangeReminder: (SubscriptionReminder) -> Unit,
    onBack: () -> Unit,
    onSave: () -> Unit,
){
    Scaffold(
        topBar = {
            CreateTopBar(
                onBack = onBack,
                title = titleTopBar
            )
        },
    ) {innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            val paddingModifier = Modifier.padding(bottom = 16.dp)
                .fillMaxWidth()

            CreateTextField(
                value = state.category,
                onValueChange = onChangeCategory,
                placeHolder = stringResource(R.string.enter_category),
                errorTextResId = state.categoryErrorResId,
                modifier = Modifier.fillMaxWidth()
            )

            CreateTextField(
                value = state.cost,
                onValueChange = onCostChange,
                placeHolder = stringResource(R.string.enter_coast),
                errorTextResId = state.costErrorResId,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            PropertyItem(
                title = stringResource(R.string.date),
                modifier = paddingModifier
            ) {
                val selectedDate = state.pikedDate?.let { DateHelper.convertDateToString(it) }
                    ?: stringResource(R.string.choose_date)

                DatePickerModal(
                    selectedDate = selectedDate,
                    dateErrorResId = state.pikedDateErrorResId,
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
            ActiveButton(
                onClick = onSave,
                title = stringResource(R.string.save),
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }
    }
}

@Composable
private fun CreateTextField(
    value: String,
    placeHolder: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    keyboardOptions: KeyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
    errorTextResId: Int?
){
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        singleLine = true,
        placeholder = {
            Text(
                text = placeHolder,
                style = MaterialTheme.typography.bodyMedium
            )
        },
        keyboardOptions = keyboardOptions,
        textStyle = MaterialTheme.typography.bodyMedium,
        colors = OutlinedTextFieldDefaults.colors(
            focusedPlaceholderColor = MaterialTheme.colorScheme.primary,
            unfocusedPlaceholderColor = MaterialTheme.colorScheme.primary,
            focusedTextColor = MaterialTheme.colorScheme.primary,
            unfocusedTextColor = MaterialTheme.colorScheme.primary,
            errorTextColor = MaterialTheme.colorScheme.error
        ),
        isError = errorTextResId?.let { true } ?: false,
        supportingText = {
            errorTextResId?.let {resId ->
                Text(
                    text = stringResource(resId)
                )
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CreateTopBar(
    title: String,
    onBack: () -> Unit,
){
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        },
        navigationIcon = {
            BackButton(
                onBack = onBack,
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background,
        )
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DatePickerModal(
    selectedDate: String,
    dateErrorResId: Int?,
    onConfirm: (mils: Long?) -> Unit,
){
    val myDatePickerColors = DatePickerDefaults.colors(
        containerColor = MaterialTheme.colorScheme.secondary, // Color(0xFF11111F)
        titleContentColor = MaterialTheme.colorScheme.primary, // Color(0xFFE4E4ED)
        headlineContentColor = MaterialTheme.colorScheme.primary, // Color(0xFFE4E4ED)
        weekdayContentColor = MaterialTheme.colorScheme.tertiary, // Color(0xFF60607A)
        subheadContentColor = MaterialTheme.colorScheme.tertiary, // Color(0xFF60607A)
        navigationContentColor = MaterialTheme.colorScheme.primary, // Color(0xFFE4E4ED)
        yearContentColor = MaterialTheme.colorScheme.primary, // Color(0xFFE4E4ED)
        disabledYearContentColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.5f), // Color(0xFF60607A) с прозрачностью
        currentYearContentColor = MaterialTheme.colorScheme.primaryContainer, // Color(0xFF4649E5)
        selectedYearContentColor = MaterialTheme.colorScheme.onPrimaryContainer, // Цвет текста на primaryContainer
        disabledSelectedYearContentColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.5f), // Color(0xFF60607A)
        selectedYearContainerColor = MaterialTheme.colorScheme.primaryContainer, // Color(0xFF4649E5)
        disabledSelectedYearContainerColor = Color.Transparent,
        dayContentColor = MaterialTheme.colorScheme.primary, // Color(0xFFE4E4ED)
        disabledDayContentColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.4f), // Color(0xFF60607A)
        selectedDayContentColor = MaterialTheme.colorScheme.onPrimaryContainer, // Цвет текста на primaryContainer
        disabledSelectedDayContentColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.5f), // Color(0xFF60607A)
        selectedDayContainerColor = MaterialTheme.colorScheme.primaryContainer, // Color(0xFF4649E5)
        disabledSelectedDayContainerColor = Color.Transparent,
        todayContentColor = MaterialTheme.colorScheme.primaryContainer, // Color(0xFF4649E5)
        todayDateBorderColor = MaterialTheme.colorScheme.primaryContainer, // Color(0xFF4649E5)
        dayInSelectionRangeContentColor = MaterialTheme.colorScheme.primary, // Color(0xFFE4E4ED)
        dayInSelectionRangeContainerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f), // Color(0xFF4649E5) с прозрачностью
        dividerColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f), // или Color(0xFF303050)
        dateTextFieldColors = TextFieldDefaults.colors(
            focusedPlaceholderColor = MaterialTheme.colorScheme.primary,
            unfocusedPlaceholderColor = MaterialTheme.colorScheme.primary,
            focusedTextColor = MaterialTheme.colorScheme.primary,
            unfocusedTextColor = MaterialTheme.colorScheme.primary,
            focusedContainerColor = MaterialTheme.colorScheme.secondary,
            unfocusedContainerColor = MaterialTheme.colorScheme.secondary
        )
    )
    val datePickerState = rememberDatePickerState()
    var showModal by remember { mutableStateOf(false) }


    Text(
        text = dateErrorResId?.let { stringResource(it) } ?: selectedDate,
        style = MaterialTheme.typography.bodyMedium,
        color = dateErrorResId?.let { MaterialTheme.colorScheme.error } ?:MaterialTheme.colorScheme.primary,
        modifier = Modifier.clickable{
            showModal = !showModal
        }
    )

    if (showModal)
        DatePickerDialog(
            onDismissRequest = { showModal = false },
            confirmButton = {
                TextButton(onClick = {
                    onConfirm(datePickerState.selectedDateMillis)
                    showModal = false
                }) {
                    Text(text = stringResource(R.string.save))
                }
            },
            dismissButton = {
                TextButton(onClick = { showModal = false }) {
                    Text(text = stringResource(R.string.cancel))
                }
            },
            colors = myDatePickerColors
        ) {
            DatePicker(
                state = datePickerState,
                colors = myDatePickerColors
            )
        }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun <T: Displayable> DropdownPicker(
    options: List<T>,
    selectedOption: T,
    onSelect: (T) -> Unit,
){
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        BasicTextField(
            value = stringResource(selectedOption.displayResId),
            onValueChange = {},
            readOnly = true,
            textStyle = MaterialTheme.typography.bodyMedium.copy(
                textAlign = TextAlign.End,
                color = MaterialTheme.colorScheme.primary
            ),
            singleLine = true,
            modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable)
        ){
            Row {
                it()
                Icon(
                    imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = stringResource(R.string.unwrap_list),
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = {expanded = false},
            containerColor = MaterialTheme.colorScheme.secondary,
            matchTextFieldWidth = true
        ) {
            options.forEach {option ->
                DropdownMenuItem(
                    onClick = {
                        onSelect(option)
                        expanded = false
                              },
                    text = {
                        Text(
                            text = stringResource(option.displayResId),
                            style = MaterialTheme.typography.bodyMedium.copy(
                                textAlign = TextAlign.End,
                            ),
                            modifier = Modifier.fillMaxWidth(),
                        )
                    },
                    colors = MenuDefaults.itemColors(
                        textColor = MaterialTheme.colorScheme.primary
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
    showBackground = true,
    name = "defaultDarkTheme"
)
@Preview(
    showBackground = true,
    locale = "en",
    name = "EnglishLightTheme"
)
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
            onChangeReminder = {},
            titleTopBar = stringResource(R.string.edit)
        )
    }
}