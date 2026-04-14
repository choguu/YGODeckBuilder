package com.example.ygodeckbuilder.ui.duel.assistant.animations

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.ui.duel.DuelAssistantTheme
import com.example.ygodeckbuilder.ui.extensions.noRippleClickable
import kotlinx.coroutines.launch

enum class CoinSide {
    Heads, Tails
}
@Composable
fun CoinTossAnimation(
    theme: DuelAssistantTheme,
    size: Dp,
    modifier: Modifier = Modifier,
) {
    var isFlipping by remember { mutableStateOf(false) }

    val rotation = remember { Animatable(0f) }
    val jumpProgress = remember { Animatable(0f) }

    val scope = rememberCoroutineScope()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier,
    ) {
        Box(
            modifier = Modifier
                .size(size)
                .graphicsLayer {
                    rotationY = rotation.value
                    cameraDistance = 12f * density

                    val scale = 1f + (jumpProgress.value * 0.4f)
                    scaleX = scale
                    scaleY = scale

                    translationY = -jumpProgress.value * 100f
                }
                .noRippleClickable(enabled = !isFlipping) {
                    scope.launch {
                        isFlipping = true
                        val targetSide = if (Math.random() > 0.5) CoinSide.Heads else CoinSide.Tails
                        val targetRotation = 1800f + if (targetSide == CoinSide.Tails) 180f else 0f

                        // Reset rotation logic
                        if (rotation.value % 360f == 0f) rotation.snapTo(0f) else rotation.snapTo(180f)

                        launch {
                            jumpProgress.animateTo(
                                targetValue = 1f,
                                animationSpec = tween(1000, easing = FastOutSlowInEasing)
                            )
                            jumpProgress.animateTo(
                                targetValue = 0f,
                                animationSpec = tween(1000, easing = FastOutSlowInEasing)
                            )
                        }

                        rotation.animateTo(
                            targetValue = targetRotation,
                            animationSpec = tween(
                                durationMillis = 2000,
                                easing = FastOutSlowInEasing
                            )
                        )

                        isFlipping = false
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            val angle = rotation.value % 360
            if (angle > 90f && angle < 270f) {
                CoinTails(theme, size, Modifier.matchParentSize())
            } else {
                CoinHeads(theme, size, Modifier.matchParentSize())
            }
        }
    }
}

@Composable
private fun CoinTails(
    theme: DuelAssistantTheme,
    size: Dp,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .graphicsLayer { rotationY = 180f }
            .background(
                color = when (theme) {
                    DuelAssistantTheme.SLIFER -> Color(0xFF6F232A)
                    DuelAssistantTheme.OBELISK -> Color(0xFF35538B)
                    DuelAssistantTheme.RA -> Color(0xFFCAA347)
                },
                shape = CircleShape
            )
            .border(5.dp, Color.Black.copy(alpha = 0.2f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.millennium_puzzle),
            contentDescription = null,
            colorFilter = ColorFilter.tint(
                color = Color.White,
                blendMode = BlendMode.SrcIn
            ),
            modifier = Modifier
                .align(Alignment.Center)
                .matchParentSize()
                .padding((size.value / 12 + 5).dp)
                .alpha(0.3f)
        )
    }
}

@Composable
private fun CoinHeads(
    theme: DuelAssistantTheme,
    size: Dp,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .border((size.value / 70 + 2).dp, Color.Black.copy(alpha = 0.4f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(
                when (theme) {
                    DuelAssistantTheme.SLIFER -> R.drawable.slifer_the_sky_dragon_icon
                    DuelAssistantTheme.OBELISK -> R.drawable.obelisk_the_tormenor_icon
                    DuelAssistantTheme.RA -> R.drawable.the_winged_dragon_of_ra_icon
                }
            ),
            contentDescription = null,
            modifier = Modifier
                .matchParentSize()
                .clip(CircleShape)
        )
    }
}


@Preview
@Composable
private fun CoinTossAnimationPreview() {
    CoinTossAnimation(
        theme = DuelAssistantTheme.SLIFER,
        size = 300.dp,
    )
}