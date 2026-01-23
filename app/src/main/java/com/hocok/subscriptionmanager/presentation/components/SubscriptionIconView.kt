package com.hocok.subscriptionmanager.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hocok.subscriptionmanager.R
import com.hocok.subscriptionmanager.domain.model.SubscriptionIcon
import com.hocok.subscriptionmanager.presentation.theme.NUNITO_FONT
import com.hocok.subscriptionmanager.presentation.theme.SubscriptionManagerTheme

@Composable
fun SubscriptionIconView(
    icon: SubscriptionIcon,
    modifier: Modifier = Modifier,
){
    val borderModifier = modifier.border(
        width = 1.dp,
        color = MaterialTheme.colorScheme.tertiary,
        shape = CircleShape
    )
    when(icon){
        is SubscriptionIcon.StandardIcon -> {
            Image(
                painter = painterResource(icon.resId),
                contentDescription = null,
                modifier = borderModifier
            )
        }
        is SubscriptionIcon.GenerateIcon -> {
            GenerateIconCanvas(
                icon = icon,
                modifier = borderModifier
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
    val textColor = Color.Black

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
            color = textColor,
            fontSize = fontSize.toSp(),
            fontWeight = FontWeight.Bold,
            fontFamily = NUNITO_FONT,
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

@Preview
@Composable
private fun SubscriptionIconViewPreview(){
    SubscriptionManagerTheme {
        Column{
            SubscriptionIconView(
                icon = SubscriptionIcon.StandardIcon(
                    _id = 0,
                    resId = R.drawable.icon_youtube
                )
            )
            Spacer(Modifier.height(16.dp))
            SubscriptionIconView(
                icon = SubscriptionIcon.GenerateIcon(
                    _id = 0,
                    letter = 'T',
                    background = android.graphics.Color.YELLOW
                )
            )
        }
    }
}
