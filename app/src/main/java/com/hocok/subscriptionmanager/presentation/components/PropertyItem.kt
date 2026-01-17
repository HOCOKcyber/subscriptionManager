package com.hocok.subscriptionmanager.presentation.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun PropertyItem(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
){
    Row(
        modifier = modifier
    ) {
        Text(
            text = title
        )
        Spacer(Modifier.weight(1f))
        content()
    }
}