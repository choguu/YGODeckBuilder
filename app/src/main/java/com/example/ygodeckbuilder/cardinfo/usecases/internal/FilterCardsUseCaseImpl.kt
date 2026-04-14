package com.example.ygodeckbuilder.cardinfo.usecases.internal

import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.cardinfo.entities.enums.MonsterCardRace
import com.example.ygodeckbuilder.cardinfo.entities.enums.SpellCardRace
import com.example.ygodeckbuilder.cardinfo.entities.enums.TrapCardRace
import com.example.ygodeckbuilder.cardinfo.usecases.FilterCardsUseCase
import com.example.ygodeckbuilder.ui.cards.cardcollection.CardFilters
import javax.inject.Inject

class FilterCardsUseCaseImpl @Inject constructor() : FilterCardsUseCase {

    override fun invoke(cards: List<CardData>, filters: CardFilters): List<CardData> {
        val frameActive = filters.frames.isNotEmpty()
        val attrActive = filters.attributes.isNotEmpty()
        val raceActive = filters.monsterRaces.isNotEmpty() ||
                filters.spellRaces.isNotEmpty() ||
                filters.trapRaces.isNotEmpty()
        val nameActive = filters.nameQuery.isNotBlank()

        val q = filters.nameQuery.trim()

        return cards.asSequence()
            .filter { c ->
                if (!nameActive) true else c.name.containsQuery(q)
            }
            .filter { c ->
                if (!frameActive) true else c.frameType.matchesAny(filters.frames)
            }
            .filter { c ->
                if (!attrActive) true else c.attribute.matchesAny(filters.attributes)
            }
            .filter { c ->
                if (!raceActive) return@filter true
                val r = c.race ?: return@filter false
                when (r) {
                    is MonsterCardRace -> r in filters.monsterRaces
                    is SpellCardRace   -> r in filters.spellRaces
                    is TrapCardRace    -> r in filters.trapRaces
                }
            }
            .filter { c -> c.attackPoints.within(filters.attackRange) }
            .filter { c -> c.defensePoints.within(filters.defenseRange) }
            .filter { c -> c.starLevel.within(filters.starLevelRange) }
            .filter { c -> c.linkLevel.within(filters.linkLevelRange) }
            .filter { c -> c.scale.within(filters.scaleRange) }
            .toList()
    }

    private fun <T> T?.matchesAny(selected: Set<T>): Boolean =
        if (selected.isEmpty()) true else this != null && this in selected

    private fun Int?.within(range: IntRange?): Boolean =
        when (range) {
            null -> true
            else -> this != null && this in range
        }

    private fun String?.containsQuery(query: String): Boolean =
        this?.contains(query, ignoreCase = true) == true
}
