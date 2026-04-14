package com.example.ygodeckbuilder.ui.theme.colors

import androidx.compose.ui.graphics.Color

/* Primary colors. */
val PrimaryAccent = Color(0xFFFF3A5C)
val PrimaryAccent100 = Color(0xFFFFEDF0)
val PrimaryAccent200 = Color(0xFFFFCED6)

/* Secondary colors. */
val SecondaryLightBlue100 = Color(0xFFDFF2FF)
val SecondaryRed = Color(0xFFFF002C)
val SecondaryYellow = Color(0xFFFFCD0C)
val SecondaryGreen = Color(0xFF24c765)
val SecondaryYellowAlternative = Color(0xFFFFD51E)

/* Illustrations colors. */
val IllustrationOnlyLightYellow = Color(0xFFFFE2B8)
val IllustrationOnlyMint = Color(0xFF9BEBC3)
val IllustrationOnlySalmon = Color(0xFFF98078)
val IllustrationOnlyPink = Color(0xFFEEA6AF)
val IllustrationOnlyLightPurple = Color(0xFFD4B2FF)
val IllustrationOnlyVeryLightPink = Color(0xFFFFDCE2)
val IllustrationOnlyLightBlue = Color(0xFFBDECFF)

/* Neutrals colors. */
val NeutralsGray50 = Color(0xFFFAFAFE)
val NeutralsGray100 = Color(0xFFEDEBF3)
val NeutralsGray200 = Color(0xFFD7D8E2)
val NeutralsGray300 = Color(0xFFB1B1B8)
val NeutralsGray400 = Color(0xFF79797E)
val NeutralsGray425 = Color(0xFF4C4C4C)
val NeutralsGray450 = Color(0xFF313138)
val NeutralsGray500 = Color(0xFF29292F)
val NeutralsGray550 = Color(0xFF1B1B1F)
val NeutralsGray600 = Color(0xFF121216)

/* Overlays colors. */
val OverlaysBlackOp10 = Color.Black.copy(alpha = 0.1f)
val OverlaysBlackOp20 = Color.Black.copy(alpha = 0.2f)
val OverlaysBlackOp20NoAlpha = Color(0xFFCCCCCC)
val OverlaysBlackOp30 = Color.Black.copy(alpha = 0.3f)
val OverlaysBlackOp40 = Color.Black.copy(alpha = 0.4f)
val OverlaysBlackOp50 = Color.Black.copy(alpha = 0.5f)
val OverlaysBlackOp60 = Color.Black.copy(alpha = 0.6f)
val OverlaysBlackOp80 = Color.Black.copy(alpha = 0.8f)
val OverlaysBlackOp85 = Color.Black.copy(alpha = 0.85f)
val OverlaysWhiteOp0 = Color.White.copy(alpha = 0.0f)
val OverlaysWhiteOp10 = Color.White.copy(alpha = 0.1f)
val OverlaysWhiteOp15 = Color.White.copy(alpha = 0.15f)
val OverlaysWhiteOp20 = Color.White.copy(alpha = 0.2f)
val OverlaysWhiteOp30 = Color.White.copy(alpha = 0.3f)
val OverlaysWhiteOp40 = Color.White.copy(alpha = 0.4f)
val OverlaysWhiteOp5 = Color.White.copy(alpha = 0.05f)
val OverlaysWhiteOp50 = Color.White.copy(alpha = 0.5f)
val OverlaysWhiteOp60 = Color.White.copy(alpha = 0.6f)
val OverlaysWhiteOp70 = Color.White.copy(alpha = 0.7f)
val OverlaysWhiteOp90 = Color.White.copy(alpha = 0.9f)

/* Shadows colors. */
val ShadowsAccent = Color(0xFFDC5C51)
val ShadowButtonLight = Color.White.copy(alpha = 0.65F)
val ShadowButtonDark = Color.Black.copy(alpha = 0.05F)

/* Gradients lists of colors. */
val GradientAccent = listOf(Color(0xFFFF3E32), Color(0xFFFF3370))
val GradientGreen = listOf(Color(0xFF9BEBC3), Color(0xFF63E7C7))
val GradientBlack = listOf(Color(0xFF1F1F1F), Color.Black)
val GradientsDarkOverlay = listOf(Color(0xFF3C3C3C).copy(alpha = 0.4f), OverlaysBlackOp40)
val GradientsLightOverlay = listOf(OverlaysWhiteOp0, OverlaysWhiteOp5)
val ScrollGradientsBlack = listOf(Color.Transparent, Color.Black.copy(alpha = 0.63f))
val ScrollGradientsGray500 = listOf(Color.Transparent, NeutralsGray600.copy(alpha = 0.8f))
val ScrollGradientsGray50 = listOf(Color.Transparent, NeutralsGray50.copy(alpha = 0.8f))
val ScrollGradientsWhite = listOf(Color.Transparent, Color.White.copy(alpha = 1f))
val BottomDarkGradientsOverlay = listOf(Color.Transparent, NeutralsGray600.copy(alpha = 0.9f))
val GradientPink = listOf(Color(0xFFFFDCE2), Color.White)
val GradientAccentTransparent = listOf(
    Color.Transparent,
    Color(0xFFFF3361).copy(alpha = 0.2f),
    Color(0xFFFF375E).copy(alpha = 0.82f),
    Color(0xFFFF3A5C)
)
val GradientGray = listOf(
    Color(0xFFFFFFFF),
    Color(0xFFF1F0F7)
)
val GradientCandle = listOf(
    Color(0xFF90914f),
    Color(0xFFE87313),
    Color(0xFF7C2E59),
)

val GradientBlackFriday = listOf(
    NeutralsGray550,
    Color(0xFF291E2D),
)
val GradientCyberMonday = listOf(
    NeutralsGray550,
    Color(0xFF192936),
)

/* Fade colors */
val StartFade = Color(0xFF323232)
val EndFade = Color(0xFF414141)

val ImageWhiteOverlay = Color(0xFF999999).copy(alpha = 0.30f)

val SaveColor = Color(0xFFB5DDD1)
val TrashColor = Color(0xFFFF3A5C)
val WhatsappColor = Color(0xFF0AB45F)

/** CARD COLORS */

val NormalMonster = Color(0xFFc5a45f)
val EffectMonster = Color(0xFFbb693c)
val RitualMonster = Color(0xFF6e88bc)
val FusionMonster = Color(0xFF93509b)
val SynchroMonster = Color(0xFFd4d5d0)
val XyzMonster = Color(0xFF000002)
val LinkMonster = Color(0xFF2680bd)

val GradientNormalPendulum = listOf(
    Color(0xFFc5a45f),
    Color(0xFFc5a45f),
    Color(0xFF008a75)
)
val GradientEffectPendulum = listOf(
    Color(0xFFbb693c),
    Color(0xFFbb693c),
    Color(0xFF008a75)
)
val GradientRitualPendulum = listOf(
    Color(0xFF6e88bc),
    Color(0xFF6e88bc),
    Color(0xFF008a75)
)
val GradientFusionPendulum = listOf(
    Color(0xFF93509b),
    Color(0xFF93509b),
    Color(0xFF008a75)
)
val GradientSynchroPendulum = listOf(
    Color(0xFFd4d5d0),
    Color(0xFFd4d5d0),
    Color(0xFF008a75)
)
val GradientXyzPendulum = listOf(
    Color(0xFF000002),
    Color(0xFF000002),
    Color(0xFF008a75)
)

val Spell = Color(0xFF008a75)
val Trap = Color(0xFFa51870)

val Token = Color(0xFF827569)

val Skill =  Color(0xFF06aeec)

val CardArtworkBorder = Color(0xFF36435f)
