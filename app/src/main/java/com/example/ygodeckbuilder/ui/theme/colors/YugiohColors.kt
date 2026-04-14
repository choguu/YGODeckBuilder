package com.example.ygodeckbuilder.ui.theme.colors

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color

class YugiohColors(
    androidNavigationBar: Color,
    baseHeaderIcon: Color,
    baseMainContent: Color,
    baseSecondaryContent: Color,
    dialogBackground: Color,
    dialogText: Color,
    dialogTitle: Color,
    illustrationOnlySalmon: Color,
    illustrationOnlyVeryLightPink: Color,
    inverseBackground: Color,
    inverseHeaderIcon: Color,
    inverseMainContent: Color,
    inverseSecondaryContent: Color,
    loadingOverlay: Color,
    mainProgressIndicator: Color,
    modalBackground: Color,
    modalHeaderIcon: Color,
    modalMainContent: Color,
    modalSurface: Color,
    outlineButtonBorder: Color,
    settingsItemText: Color,
    tooltipBackground: Color,
    tooltipContent: Color,
    isLight: Boolean,
) {
    var androidNavigationBar by mutableStateOf(androidNavigationBar)
        internal set
    var baseHeaderIcon by mutableStateOf(baseHeaderIcon)
        internal set
    var baseMainContent by mutableStateOf(baseMainContent)
        internal set
    var baseSecondaryContent by mutableStateOf(baseSecondaryContent)
        internal set
    var dialogBackground by mutableStateOf(dialogBackground)
        internal set
    var dialogText by mutableStateOf(dialogText)
        internal set
    var dialogTitle by mutableStateOf(dialogTitle)
        internal set
    var illustrationOnlySalmon by mutableStateOf(illustrationOnlySalmon)
        internal set
    var illustrationOnlyVeryLightPink by mutableStateOf(illustrationOnlyVeryLightPink)
        internal set
    var inverseBackground by mutableStateOf(inverseBackground)
        internal set
    var inverseHeaderIcon by mutableStateOf(inverseHeaderIcon)
        internal set
    var inverseMainContent by mutableStateOf(inverseMainContent)
        internal set
    var inverseSecondaryContent by mutableStateOf(inverseSecondaryContent)
        internal set
    var loadingOverlay by mutableStateOf(loadingOverlay)
        internal set
    var mainProgressIndicator by mutableStateOf(mainProgressIndicator)
        internal set
    var modalBackground by mutableStateOf(modalBackground)
        internal set
    var modalHeaderIcon by mutableStateOf(modalHeaderIcon)
        internal set
    var modalMainContent by mutableStateOf(modalMainContent)
        internal set
    var modalSurface by mutableStateOf(modalSurface)
        internal set
    var outlineButtonBorder by mutableStateOf(outlineButtonBorder)
        internal set
    var settingsItemText by mutableStateOf(settingsItemText)
        internal set
    var tooltipBackground by mutableStateOf(tooltipBackground)
        internal set
    var tooltipContent by mutableStateOf(tooltipContent)
        internal set
    var isLight by mutableStateOf(isLight)
        internal set

    fun copy(): YugiohColors = YugiohColors(
        androidNavigationBar = androidNavigationBar,
        baseHeaderIcon = baseHeaderIcon,
        baseMainContent = baseMainContent,
        baseSecondaryContent = baseSecondaryContent,
        dialogBackground = dialogBackground,
        dialogText = dialogText,
        dialogTitle = dialogTitle,
        illustrationOnlySalmon = illustrationOnlySalmon,
        illustrationOnlyVeryLightPink = illustrationOnlyVeryLightPink,
        inverseBackground = inverseBackground,
        inverseHeaderIcon = inverseHeaderIcon,
        inverseMainContent = inverseMainContent,
        inverseSecondaryContent = inverseSecondaryContent,
        loadingOverlay = loadingOverlay,
        mainProgressIndicator = mainProgressIndicator,
        modalBackground = modalBackground,
        modalHeaderIcon = modalHeaderIcon,
        modalMainContent = modalMainContent,
        modalSurface = modalSurface,
        outlineButtonBorder = outlineButtonBorder,
        settingsItemText = settingsItemText,
        tooltipBackground = tooltipBackground,
        tooltipContent = tooltipContent,
        isLight = isLight,
    )
}

fun YugiohColors.update(other: YugiohColors) {
    androidNavigationBar = other.androidNavigationBar
    baseHeaderIcon = other.baseHeaderIcon
    baseMainContent = other.baseMainContent
    baseSecondaryContent = other.baseSecondaryContent
    dialogBackground = other.dialogBackground
    dialogText = other.dialogText
    dialogTitle = other.dialogTitle
    illustrationOnlySalmon = other.illustrationOnlySalmon
    illustrationOnlyVeryLightPink = other.illustrationOnlyVeryLightPink
    inverseBackground = other.inverseBackground
    inverseHeaderIcon = other.inverseHeaderIcon
    inverseMainContent = other.inverseMainContent
    inverseSecondaryContent = other.inverseSecondaryContent
    loadingOverlay = other.loadingOverlay
    mainProgressIndicator = other.mainProgressIndicator
    modalBackground = other.modalBackground
    modalHeaderIcon = other.modalHeaderIcon
    modalMainContent = other.modalMainContent
    modalSurface = other.modalSurface
    outlineButtonBorder = other.outlineButtonBorder
    settingsItemText = other.settingsItemText
    tooltipBackground = other.tooltipBackground
    tooltipContent = other.tooltipContent
    isLight = other.isLight
}
