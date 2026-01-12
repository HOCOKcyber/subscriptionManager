package com.hocok.subscriptionmanager.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import com.hocok.subscriptionmanager.domain.model.SubscriptionIcon

@Composable
fun SubscriptionIconView(
    icon: SubscriptionIcon,
    modifier: Modifier = Modifier,
){
    when(icon){
        is SubscriptionIcon.StandardIcon -> {
            Image(
                painter = painterResource(icon.resId),
                contentDescription = null,
                modifier = modifier
            )
        }
        is SubscriptionIcon.GenerateIcon -> {
            GenerateIconCanvas(
                icon = icon,
                modifier = modifier
            )
        }
    }
}

@Composable
private fun GenerateIconCanvas(
    icon: SubscriptionIcon.GenerateIcon,
    modifier: Modifier = Modifier
){
    val textMeasurer = rememberTextMeasurer()

    Canvas(modifier = modifier.aspectRatio(1f)) {
        val canvasSize = size
        val centerX = canvasSize.width / 2f
        val centerY = canvasSize.height / 2f
        val center = Offset(centerX, centerY)

        val radius = minOf(canvasSize.width, canvasSize.height) / 2f

        drawCircle(
            color = Color(icon.background),
            radius = radius,
            center = center
        )

        val text = icon.letter.uppercase()
        val fontSize = radius * 0.8f

        val textStyle = TextStyle(
            color = Color.Black,
            fontSize = fontSize.toSp(),
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Default,
            textAlign = TextAlign.Center
        )

        val textLayoutResult = textMeasurer.measure(
            text = text,
            style = textStyle
        )

        drawText(
            textMeasurer = textMeasurer,
            text = text,
            style = textStyle,
            topLeft = Offset(
                x = center.x - textLayoutResult.size.width / 2f,
                y = center.y - textLayoutResult.size.height / 2f
            )
        )
    }
}
