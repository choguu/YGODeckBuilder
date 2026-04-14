package com.example.ygodeckbuilder.ui.cards.extensions

import androidx.compose.ui.graphics.Color
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardFrameType

fun CardFrameType.toCardTextColor() = when (this) {
    CardFrameType.SPELL,
    CardFrameType.TRAP,
    CardFrameType.XYZ,
    CardFrameType.XYZ_PENDULUM,
    CardFrameType.LINK,
    CardFrameType.SKILL -> Color.White
    
    CardFrameType.NORMAL,
    CardFrameType.EFFECT,
    CardFrameType.RITUAL,
    CardFrameType.FUSION,
    CardFrameType.SYNCHRO,
    CardFrameType.NORMAL_PENDULUM,
    CardFrameType.EFFECT_PENDULUM,
    CardFrameType.RITUAL_PENDULUM,
    CardFrameType.FUSION_PENDULUM,
    CardFrameType.SYNCHRO_PENDULUM,
    CardFrameType.TOKEN -> Color.Black
}

fun CardFrameType.toInverseCardTextColor() = when (this) {
    CardFrameType.SPELL,
    CardFrameType.TRAP,
    CardFrameType.XYZ,
    CardFrameType.XYZ_PENDULUM,
    CardFrameType.LINK,
    CardFrameType.SKILL -> Color.Black

    CardFrameType.NORMAL,
    CardFrameType.EFFECT,
    CardFrameType.RITUAL,
    CardFrameType.FUSION,
    CardFrameType.SYNCHRO,
    CardFrameType.NORMAL_PENDULUM,
    CardFrameType.EFFECT_PENDULUM,
    CardFrameType.RITUAL_PENDULUM,
    CardFrameType.FUSION_PENDULUM,
    CardFrameType.SYNCHRO_PENDULUM,
    CardFrameType.TOKEN -> Color.White
}