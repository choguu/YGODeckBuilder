package com.example.ygodeckbuilder.ui.duel.assistant.components

import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import com.example.ygodeckbuilder.ui.theme.typography.SquealerEmbossed
import kotlin.math.abs

@Composable
fun EdgyText(
    text: String,
    color: Color,
    strokeWidth: Float,
    fontSize: TextUnit,
    modifier: Modifier = Modifier,
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
    ) {
        Text(
            text = text,
            fontFamily = SquealerEmbossed,
            fontSize = fontSize,
            color = Color.Black,
            style = TextStyle(
                drawStyle = Stroke(
                    width = strokeWidth,
                    join = StrokeJoin.Round
                )
            ),
            textAlign = TextAlign.Center
        )

        Text(
            text = text,
            fontFamily = SquealerEmbossed,
            fontSize = fontSize,
            color = color,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun AnimatedLifePoints(
    targetValue: Float,
    color: Color,
    strokeWidth: Float,
    fontSize: TextUnit,
    modifier: Modifier = Modifier
) {
    var previousValue by remember { mutableFloatStateOf(targetValue) }

    val duration = remember(targetValue) {
        val diff = abs(targetValue - previousValue)
        previousValue = targetValue

        (diff * 10).toInt().coerceIn(300, 1200)
    }

    val animatedValue by animateFloatAsState(
        targetValue = targetValue,
        animationSpec = tween(durationMillis = duration, easing = LinearOutSlowInEasing),
        label = "PointsCounter"
    )

    val textToDisplay = animatedValue.toInt().toString()

    EdgyText(
        text = textToDisplay,
        color = color,
        strokeWidth = strokeWidth,
        fontSize = fontSize,
        modifier = modifier
    )
}
