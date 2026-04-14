package com.example.ygodeckbuilder.ui.cards.extensions

import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardRace
import com.example.ygodeckbuilder.cardinfo.entities.enums.MonsterCardRace
import com.example.ygodeckbuilder.cardinfo.entities.enums.SpellCardRace
import com.example.ygodeckbuilder.cardinfo.entities.enums.TrapCardRace


fun CardRace.toCardFrameDrawableRes() = when(this) {
    SpellCardRace.FIELD -> R.drawable.field_spell_card
    SpellCardRace.EQUIP -> R.drawable.equip_spell_card
    SpellCardRace.CONTINUOUS -> R.drawable.continuous_spell_card
    SpellCardRace.QUICK_PLAY -> R.drawable.quick_play_spell_card
    SpellCardRace.RITUAL -> R.drawable.ritual_spell_card
    TrapCardRace.CONTINUOUS -> R.drawable.continouous_trap_card
    TrapCardRace.COUNTER -> R.drawable.counter_trap_card
    
    is MonsterCardRace,
    SpellCardRace.NORMAL,
    TrapCardRace.NORMAL -> null
}