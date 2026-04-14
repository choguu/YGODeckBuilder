package com.example.ygodeckbuilder.ui.cards.extensions

import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardAttribute

fun CardAttribute.toIconRes() = when (this) {
    CardAttribute.DARK -> R.drawable.attribute_dark
    CardAttribute.EARTH -> R.drawable.attribute_earth
    CardAttribute.FIRE -> R.drawable.attribute_fire
    CardAttribute.LIGHT -> R.drawable.attribute_light
    CardAttribute.WATER -> R.drawable.attribute_water
    CardAttribute.WIND -> R.drawable.attribute_wind
    CardAttribute.DIVINE -> R.drawable.attribute_divine
}