package com.example.ygodeckbuilder.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.example.ygodeckbuilder.ui.theme.colors.IllustrationOnlySalmon
import com.example.ygodeckbuilder.ui.theme.colors.IllustrationOnlyVeryLightPink
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray100
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray300
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray550
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray600
import com.example.ygodeckbuilder.ui.theme.colors.OverlaysBlackOp80
import com.example.ygodeckbuilder.ui.theme.colors.OverlaysWhiteOp90
import com.example.ygodeckbuilder.ui.theme.colors.PrimaryAccent
import com.example.ygodeckbuilder.ui.theme.colors.YugiohColors
import com.example.ygodeckbuilder.ui.theme.typography.MatrixII
import com.example.ygodeckbuilder.ui.theme.typography.YugiohTypography

private val DarkColorScheme = darkColorScheme(
    primary = Color.White,
    onPrimary = Color.Black,
    secondary = Color.White,
    onSecondary = Color.Black,
    surface = NeutralsGray600,
    onSurface = Color.White,
    background = Color.Black,
    onBackground = Color.White,
)

private val YugiohColorPalette = YugiohColors(
    androidNavigationBar = Color.Black,
    dialogBackground = Color.White,
    dialogText = NeutralsGray550,
    dialogTitle = Color.Black,
    baseHeaderIcon = Color.White,
    illustrationOnlySalmon = IllustrationOnlySalmon,
    illustrationOnlyVeryLightPink = IllustrationOnlyVeryLightPink,
    inverseBackground = Color.White,
    inverseHeaderIcon = NeutralsGray300,
    inverseMainContent = Color.Black,
    inverseSecondaryContent = NeutralsGray550,
    loadingOverlay = OverlaysBlackOp80,
    baseMainContent = Color.White,
    mainProgressIndicator = PrimaryAccent,
    modalBackground = NeutralsGray600,
    modalHeaderIcon = NeutralsGray300,
    modalMainContent = Color.White,
    modalSurface = NeutralsGray550,
    outlineButtonBorder = NeutralsGray100,
    baseSecondaryContent = NeutralsGray300,
    settingsItemText = OverlaysWhiteOp90,
    tooltipBackground = Color.White,
    tooltipContent = Color.Black,
    isLight = false,
)

//private val LightColorScheme = lightColorScheme(
//    primary = Color.White,
//    onPrimary = Color.Black,
//    secondary = Color.White,
//    onSecondary = Color.Black,
//    surface = NeutralsGray500,
//    onSurface = Color.White,
//    background = Color.Black,
//    onBackground = Color.White,
//)

@Composable
fun YugiohTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
//    val colorScheme = when {
//        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
//            val context = LocalContext.current
//            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
//        }
//
//        darkTheme -> DarkColorScheme
//        else -> LightColorScheme
//    }
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = DarkColorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = darkTheme
        }
    }

    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}

object YugiohTheme {
    val typography: YugiohTypography
        @Composable
        get() = LocalYugiohTypography.current

    val colors: YugiohColors
        @Composable
        get() = LocalYugiohColors.current
}

private val LocalYugiohTypography = staticCompositionLocalOf { YugiohTypography(MatrixII) }

private val LocalYugiohColors = staticCompositionLocalOf { YugiohColorPalette }