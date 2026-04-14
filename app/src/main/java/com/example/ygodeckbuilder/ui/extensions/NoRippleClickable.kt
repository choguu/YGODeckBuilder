package com.example.ygodeckbuilder.ui.extensions

import android.annotation.SuppressLint
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.input.pointer.pointerInput

@SuppressLint("UnnecessaryComposedModifier")
fun Modifier.noRippleClickable(
    enabled: Boolean = true,
    onClick: () -> Unit
): Modifier = composed {
    Modifier.pointerInput(enabled) {
        if (enabled) {
            detectTapGestures(onTap = { onClick() })
        }
    }.then(
        if (enabled) {
            this
        } else {
            Modifier
        }
    )
}
