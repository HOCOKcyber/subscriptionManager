package com.hocok.subscriptionmanager.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.hocok.subscriptionmanager.R

val NUNITO_FONT = FontFamily(listOf(
    Font(R.font.nunito_regular, weight = FontWeight.Normal),
    Font(R.font.nunito_bold, weight = FontWeight.Bold),
    Font(R.font.nunito_light, weight = FontWeight.Light),
))

val SubscriptionTypography = Typography(
    headlineMedium = TextStyle(
        fontFamily = NUNITO_FONT,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
    ),
    titleMedium = TextStyle(
        fontFamily = NUNITO_FONT,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = NUNITO_FONT,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
    ),
)