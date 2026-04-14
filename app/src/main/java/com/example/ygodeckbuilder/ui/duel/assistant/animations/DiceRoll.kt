package com.example.ygodeckbuilder.ui.duel.assistant.animations

import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import com.example.ygodeckbuilder.ui.duel.DuelAssistantTheme
import kotlinx.coroutines.delay

@Composable
fun DiceRoller(
    theme: DuelAssistantTheme,
    modifier: Modifier = Modifier,
) {
    val initialValue = (1..6).random()
    var result by remember { mutableIntStateOf(initialValue) }
    var displayResult by remember { mutableIntStateOf(initialValue) }
    var rolling by remember { mutableStateOf(false) }

    LaunchedEffect(rolling) {
        if (rolling) {
            while (rolling) {
                displayResult = (1..6).random()
                delay(80)
            }
            displayResult = result
        }
    }

    val rotation by animateFloatAsState(
        targetValue = if (rolling) 360f * 4 else 0f,
        animationSpec = tween(durationMillis = 600, easing = LinearOutSlowInEasing),
        finishedListener = {
            rolling = false
        },
        label = "DiceRotation"
    )

    val scale by animateFloatAsState(
        targetValue = if (rolling) 0.8f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "DiceScale"
    )

    BoxWithConstraints(
        modifier = modifier.clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = null,
        ) {
            if (!rolling) {
                result = (1..6).random()
                rolling = true
            }
        },
        contentAlignment = Alignment.Center
    ) {
        val diceSize = minOf(maxWidth, maxHeight)
        val cornerSize = diceSize * 0.1f
        val borderWidth = diceSize * 0.04f

        Box(
            modifier = Modifier
                .size(diceSize)
                .graphicsLayer {
                    rotationZ = rotation
                    scaleX = scale
                    scaleY = scale
                }
                .background(
                    theme.color,
                    CutCornerShape(cornerSize)
                )
                .border(borderWidth, Color.Black, CutCornerShape(cornerSize)),
            contentAlignment = Alignment.Center
        ) {
            DiceFace(
                number = displayResult,
                parentSize = diceSize
            )
        }
    }
}

@Composable
private fun DiceFace(number: Int, parentSize: Dp) {
    Canvas(modifier = Modifier.size(parentSize * 0.65f)) {
        val canvasSize = size.width
        val center = canvasSize / 2
        val start = canvasSize * 0.2f
        val end = canvasSize * 0.8f

        val sideLength = canvasSize * 0.22f

        val dotPositions = when (number) {
            1 -> listOf(Offset(center, center))
            2 -> listOf(Offset(start, start), Offset(end, end))
            3 -> listOf(Offset(start, start), Offset(center, center), Offset(end, end))
            4 -> listOf(Offset(start, start), Offset(end, start), Offset(start, end), Offset(end, end))
            5 -> listOf(Offset(start, start), Offset(end, start), Offset(center, center), Offset(start, end), Offset(end, end))
            else -> listOf(Offset(start, start), Offset(end, start), Offset(start, center), Offset(end, center), Offset(start, end), Offset(end, end))
        }

        dotPositions.forEach { pos ->
            withTransform({
                rotate(degrees = 45f, pivot = pos)
            }) {
                drawRect(
                    color = Color.Black,
                    topLeft = Offset(pos.x - sideLength / 2, pos.y - sideLength / 2),
                    size = Size(sideLength, sideLength)
                )
            }
        }
    }
}
