package com.example.ygodeckbuilder.ui.cards.extensions

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.SolidColor
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardFrameType
import com.example.ygodeckbuilder.ui.theme.colors.EffectMonster
import com.example.ygodeckbuilder.ui.theme.colors.FusionMonster
import com.example.ygodeckbuilder.ui.theme.colors.GradientEffectPendulum
import com.example.ygodeckbuilder.ui.theme.colors.GradientFusionPendulum
import com.example.ygodeckbuilder.ui.theme.colors.GradientNormalPendulum
import com.example.ygodeckbuilder.ui.theme.colors.GradientRitualPendulum
import com.example.ygodeckbuilder.ui.theme.colors.GradientSynchroPendulum
import com.example.ygodeckbuilder.ui.theme.colors.GradientXyzPendulum
import com.example.ygodeckbuilder.ui.theme.colors.LinkMonster
import com.example.ygodeckbuilder.ui.theme.colors.NormalMonster
import com.example.ygodeckbuilder.ui.theme.colors.RitualMonster
import com.example.ygodeckbuilder.ui.theme.colors.Skill
import com.example.ygodeckbuilder.ui.theme.colors.Spell
import com.example.ygodeckbuilder.ui.theme.colors.SynchroMonster
import com.example.ygodeckbuilder.ui.theme.colors.Token
import com.example.ygodeckbuilder.ui.theme.colors.Trap
import com.example.ygodeckbuilder.ui.theme.colors.XyzMonster

fun CardFrameType.toCardFrameDrawableRes() = when(this) {
    CardFrameType.NORMAL -> R.drawable.normal_monster_card_blank
    CardFrameType.EFFECT -> R.drawable.effect_monster_card_blank
    CardFrameType.RITUAL -> R.drawable.ritual_monster_card_blank
    CardFrameType.FUSION -> R.drawable.fusion_card_blank
    CardFrameType.SYNCHRO -> R.drawable.synchro_card_blank
    CardFrameType.XYZ -> R.drawable.xyz_card_blank
    CardFrameType.LINK -> R.drawable.link_monster_card_blank
    CardFrameType.NORMAL_PENDULUM -> R.drawable.normal_pendulum_card_blank
    CardFrameType.EFFECT_PENDULUM -> R.drawable.effect_pendulum_monster_card_blank
    CardFrameType.RITUAL_PENDULUM -> R.drawable.ritual_monster_card_blank // TODO(DOGU) update
    CardFrameType.FUSION_PENDULUM -> R.drawable.fusion_pendulum_card_blank
    CardFrameType.SYNCHRO_PENDULUM -> R.drawable.synchro_pendulum_card_blank
    CardFrameType.XYZ_PENDULUM -> R.drawable.xyz_pendulum_card_blank
    CardFrameType.SPELL -> R.drawable.spell_card_blank
    CardFrameType.TRAP -> R.drawable.trap_card_blank
    CardFrameType.TOKEN -> R.drawable.token_card_blank
    CardFrameType.SKILL -> R.drawable.skill_card_back
}

fun CardFrameType.toAnimeCardFrameDrawableRes() = when(this) {
    CardFrameType.NORMAL -> R.drawable.normal_monster_anime_card_frame
    CardFrameType.EFFECT -> R.drawable.effect_monster_anime_card_frame
    CardFrameType.RITUAL -> R.drawable.ritual_monster_anime_card_frame
    CardFrameType.FUSION -> R.drawable.fusion_monster_anime_card_frame
    CardFrameType.SYNCHRO -> R.drawable.synchro_monster_anime_card_frame
    CardFrameType.XYZ -> R.drawable.xyz_monster_anime_card_frame
    CardFrameType.NORMAL_PENDULUM -> R.drawable.normal_pendulum_anime_card_frame
    CardFrameType.EFFECT_PENDULUM -> R.drawable.effect_pendulum_anime_card_frame
    CardFrameType.RITUAL_PENDULUM -> R.drawable.ritual_pendulum_anime_card_frame
    CardFrameType.FUSION_PENDULUM -> R.drawable.fusion_pendulum_card_blank
    CardFrameType.SYNCHRO_PENDULUM -> R.drawable.synchro_pendulum_anime_card_frame
    CardFrameType.XYZ_PENDULUM -> R.drawable.xyz_pendulum_anime_card_frame
    CardFrameType.LINK -> R.drawable.link_pendulum_anime_card_frame
    CardFrameType.SPELL -> R.drawable.spell_card_anime_card_frame
    CardFrameType.TRAP -> R.drawable.trap_card_anime_card_frame
    CardFrameType.SKILL,
    CardFrameType.TOKEN -> R.drawable.token_anime_card_frame
}

fun CardFrameType.toBrush(): Brush = when (this) {
    CardFrameType.NORMAL -> SolidColor(NormalMonster)
    CardFrameType.EFFECT -> SolidColor(EffectMonster)
    CardFrameType.RITUAL -> SolidColor(RitualMonster)
    CardFrameType.FUSION -> SolidColor(FusionMonster)
    CardFrameType.SYNCHRO -> SolidColor(SynchroMonster)
    CardFrameType.XYZ -> SolidColor(XyzMonster)
    CardFrameType.LINK -> SolidColor(LinkMonster)

    CardFrameType.NORMAL_PENDULUM -> Brush.linearGradient(GradientNormalPendulum)
    CardFrameType.EFFECT_PENDULUM -> Brush.linearGradient(GradientEffectPendulum)
    CardFrameType.RITUAL_PENDULUM -> Brush.linearGradient(GradientRitualPendulum)
    CardFrameType.FUSION_PENDULUM -> Brush.linearGradient(GradientFusionPendulum)
    CardFrameType.SYNCHRO_PENDULUM -> Brush.linearGradient(GradientSynchroPendulum)
    CardFrameType.XYZ_PENDULUM -> Brush.linearGradient(GradientXyzPendulum)

    CardFrameType.SPELL -> SolidColor(Spell)
    CardFrameType.TRAP -> SolidColor(Trap)
    CardFrameType.TOKEN -> SolidColor(Token)
    CardFrameType.SKILL -> SolidColor(Skill)
}
