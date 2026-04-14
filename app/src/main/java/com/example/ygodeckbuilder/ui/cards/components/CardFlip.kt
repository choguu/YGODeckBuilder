package com.example.ygodeckbuilder.ui.cards.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import com.example.ygodeckbuilder.ui.extensions.noRippleClickable

@Composable
fun CardFlipAnimation(
    isFlipped: Boolean,
    onClicked: () -> Unit,
    frontContent: @Composable () -> Unit,
    backContent: @Composable () -> Unit,
) {
    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween(durationMillis = 600, easing = FastOutSlowInEasing),
        label = "Card Rotation",
    )

    Box(
        modifier = Modifier.noRippleClickable { onClicked() },
        contentAlignment = Alignment.Center
    ) {
        if (rotation > 90f) {
            Box(
                modifier = Modifier
                    .graphicsLayer {
                        rotationY = rotation - 180f
                        cameraDistance = 12f * density
                    },
                contentAlignment = Alignment.Center
            ) {
                backContent()
            }
        } else {
            Box(
                modifier = Modifier
                    .graphicsLayer {
                        rotationY = rotation
                        cameraDistance = 12f * density
                    },
                contentAlignment = Alignment.Center
            ) {
                frontContent()
            }
        }
    }
}
