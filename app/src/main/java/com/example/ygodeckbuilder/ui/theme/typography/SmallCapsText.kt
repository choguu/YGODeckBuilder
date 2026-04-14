package com.example.ygodeckbuilder.ui.theme.typography

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.LocalTextStyle
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SmallCapsText(
    text: String,
    color: Color = Color.Unspecified,
    fontSize: TextUnit,
    fontStyle: FontStyle? = null,
    fontWeight: FontWeight? = null,
    fontFamily: FontFamily = MatrixII,
    textDecoration: TextDecoration? = null,
    style: androidx.compose.ui.text.TextStyle = LocalTextStyle.current,
    modifier: Modifier = Modifier,
) {
    Row(
        verticalAlignment = Alignment.Bottom,
        modifier = modifier,
    ) {
        text.forEach {
            val lowerCaseLetter = it.isLowerCase()
            val adjustedFontSize = if (lowerCaseLetter) fontSize * 0.8f else fontSize
            Text(
                text = it.uppercase(),
                color = color,
                fontSize = adjustedFontSize,
                lineHeight = adjustedFontSize,
                fontWeight = fontWeight,
                fontStyle = fontStyle,
                fontFamily = fontFamily,
                textDecoration = textDecoration,
                style = style,
                modifier = Modifier.padding(bottom = if (lowerCaseLetter) 1.5.dp else 0.dp)
            )
        }
    }
}

@Preview
@Composable
fun SmallCapsTextPreview() {
    SmallCapsText(
        text = "Blue-Eyes White Dragon",
        fontSize = 25.sp,
        modifier = Modifier.background(Color.White),
    )
}