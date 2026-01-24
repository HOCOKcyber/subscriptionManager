package com.hocok.subscriptionmanager.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFE4E4ED),
    secondary = Color(0xFF11111F),
    tertiary = Color(0xFF60607A),
    background = Color(0xFF050511),
    primaryContainer = Color(0xFF4649E5),
    error = Color(0xFFF28B82),
    onError = Color(0xFF601410),
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF2A2A3D),
    secondary = Color(0xFFF0F0F7),
    tertiary = Color(0xFF4A4A64),
    background = Color(0xFFFAFAFF),
    primaryContainer = Color(0xFF5C5FEE),
    error = Color(0xFFC5221F),
    onError = Color(0xFFFFFFFF),
)

@Composable
fun SubscriptionManagerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = SubscriptionTypography,
        content = content
    )
}