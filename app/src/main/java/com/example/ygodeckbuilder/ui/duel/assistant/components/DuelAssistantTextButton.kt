package com.example.ygodeckbuilder.ui.duel.assistant.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import com.example.ygodeckbuilder.ui.duel.DuelAssistantTheme
import com.example.ygodeckbuilder.ui.extensions.noRippleClickable

@Composable
fun DuelAssistantTextButton(
    theme: DuelAssistantTheme,
    text: String,
    fontSize: TextUnit,
    strokeWidth: Float,
    backgroundWidth: Dp,
    backgroundHeight: Dp,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    textColor: Color = Color.Black,
    textOffset: Offset? = null,
) {
    Box(
        modifier = modifier.noRippleClickable(onClick = onClick),
    ) {
        Image(
            painter = painterResource(id = theme.buttonRes),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.Center)
                .width(backgroundWidth)
                .height(backgroundHeight)
        )

        EdgyText(
            text = text,
            color = textColor,
            strokeWidth = strokeWidth,
            fontSize = fontSize,
            modifier = Modifier
                .align(Alignment.Center)
                .then(textOffset?.let {
                    Modifier.offset(x = it.x.dp, y = it.y.dp)
                } ?: Modifier),
        )
    }
}
