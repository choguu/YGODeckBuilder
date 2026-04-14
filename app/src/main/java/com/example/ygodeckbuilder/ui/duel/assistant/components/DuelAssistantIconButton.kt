package com.example.ygodeckbuilder.ui.duel.assistant.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import com.example.ygodeckbuilder.ui.duel.DuelAssistantTheme
import com.example.ygodeckbuilder.ui.extensions.noRippleClickable

@Composable
fun DuelAssistantIconButton(
    theme: DuelAssistantTheme,
    @DrawableRes iconRes: Int,
    iconSize: Dp,
    iconTint: Color,
    backgroundWidth: Dp,
    backgroundHeight: Dp,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.noRippleClickable(onClick = onClick),
    ) {
        Image(
            painter = painterResource(id = theme.buttonRes),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier
                .align(Alignment.Center)
                .width(backgroundWidth)
                .height(backgroundHeight)
        )
        Icon(
            painter = painterResource(id = iconRes),
            tint = iconTint,
            contentDescription = null,
            modifier = Modifier
                .size(iconSize)
                .align(Alignment.Center)
        )
    }
}