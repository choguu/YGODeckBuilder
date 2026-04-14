package com.example.ygodeckbuilder.cardinfo.usecases.internal

import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardAttribute
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardFrameType
import com.example.ygodeckbuilder.cardinfo.entities.enums.MonsterCardRace
import com.example.ygodeckbuilder.cardinfo.entities.enums.SpellCardRace
import com.example.ygodeckbuilder.cardinfo.entities.enums.TrapCardRace
import com.example.ygodeckbuilder.cardinfo.usecases.SortCardsUseCase
import com.example.ygodeckbuilder.deckinfo.entities.DeckCard
import com.example.ygodeckbuilder.ui.cards.cardcollection.SortCriterion
import javax.inject.Inject

class SortCardsUseCaseImpl @Inject constructor() : SortCardsUseCase {

    private val frameOrder: Map<CardFrameType, Int> = listOf(
        CardFrameType.NORMAL,
        CardFrameType.EFFECT,
        CardFrameType.RITUAL,
        CardFrameType.FUSION,
        CardFrameType.SYNCHRO,
        CardFrameType.XYZ,
        CardFrameType.LINK,
        CardFrameType.NORMAL_PENDULUM,
        CardFrameType.EFFECT_PENDULUM,
        CardFrameType.RITUAL_PENDULUM,
        CardFrameType.FUSION_PENDULUM,
        CardFrameType.SYNCHRO_PENDULUM,
        CardFrameType.XYZ_PENDULUM,
        CardFrameType.SPELL,
        CardFrameType.TRAP,
        CardFrameType.TOKEN,
        CardFrameType.SKILL
    ).withIndex().associate { it.value to it.index }

    private val attributeOrder: Map<CardAttribute, Int> = listOf(
        CardAttribute.DARK,
        CardAttribute.EARTH,
        CardAttribute.FIRE,
        CardAttribute.LIGHT,
        CardAttribute.WATER,
        CardAttribute.WIND,
        CardAttribute.DIVINE
    ).withIndex().associate { it.value to it.index }

    private val monsterRaceOrder: Map<MonsterCardRace, Int> = listOf(
        MonsterCardRace.AQUA, MonsterCardRace.BEAST, MonsterCardRace.BEAST_WARRIOR, MonsterCardRace.CREATOR_GOD,
        MonsterCardRace.CYBERSE, MonsterCardRace.DINOSAUR, MonsterCardRace.DIVINE_BEAST, MonsterCardRace.DRAGON,
        MonsterCardRace.FAIRY, MonsterCardRace.FIEND, MonsterCardRace.FISH, MonsterCardRace.INSECT,
        MonsterCardRace.MACHINE, MonsterCardRace.PLANT, MonsterCardRace.PSYCHIC, MonsterCardRace.PYRO,
        MonsterCardRace.REPTILE, MonsterCardRace.ROCK, MonsterCardRace.SEA_SERPENT, MonsterCardRace.SPELLCASTER,
        MonsterCardRace.THUNDER, MonsterCardRace.WARRIOR, MonsterCardRace.WINGED_BEAST, MonsterCardRace.WYRM,
        MonsterCardRace.ZOMBIE
    ).withIndex().associate { it.value to it.index }

    private val spellRaceOrder: Map<SpellCardRace, Int> = listOf(
        SpellCardRace.NORMAL, SpellCardRace.FIELD, SpellCardRace.EQUIP,
        SpellCardRace.CONTINUOUS, SpellCardRace.QUICK_PLAY, SpellCardRace.RITUAL
    ).withIndex().associate { it.value to it.index }

    private val trapRaceOrder: Map<TrapCardRace, Int> = listOf(
        TrapCardRace.NORMAL, TrapCardRace.CONTINUOUS, TrapCardRace.COUNTER
    ).withIndex().associate { it.value to it.index }

    private fun raceRank(card: CardData): Int {
        val huge = Int.MAX_VALUE / 4
        val race = card.race ?: return huge
        return when (card.frameType) {
            CardFrameType.SPELL -> (race as? SpellCardRace)?.let { spellRaceOrder[it] } ?: huge
            CardFrameType.TRAP  -> (race as? TrapCardRace)?.let { trapRaceOrder[it] } ?: huge
            else                -> (race as? MonsterCardRace)?.let { monsterRaceOrder[it] } ?: huge
        }
    }

    private fun attributeRankOrNull(card: CardData): Int? =
        card.attribute?.let { attributeOrder[it] }

    private fun frameRankOrNull(card: CardData): Int? =
        card.frameType?.let { frameOrder[it] }

    private val DEFAULT_ORDER: List<SortCriterion> = listOf(
        SortCriterion.TYPE,
        SortCriterion.STAR_LEVEL,
        SortCriterion.ATTACK,
        SortCriterion.DEFENSE,
        SortCriterion.ATTRIBUTE,
        SortCriterion.NAME
    )

    override fun invoke(cards: List<CardData>): List<CardData> {
        return invoke(cards, criteria = DEFAULT_ORDER.toSet(), ascending = true)
    }

    override fun invoke(
        cards: List<CardData>,
        criteria: Set<SortCriterion>,
        ascending: Boolean,
    ): List<CardData> {
        val comp = buildCardComparator(criteria, ascending)
        return cards.sortedWith(comp)
    }

    override fun invoke(deckCards: List<DeckCard>, dummyFlag: Boolean): List<DeckCard> {
        return invoke(deckCards, criteria = DEFAULT_ORDER.toSet(), ascending = true)
    }

    override fun invoke(
        deckCards: List<DeckCard>,
        criteria: Set<SortCriterion>,
        ascending: Boolean,
        recommendedFirst: Boolean,
    ): List<DeckCard> {
        var comp: Comparator<DeckCard> =
            if (recommendedFirst) compareByDescending { it.isRecommended }
            else Comparator { _, _ -> 0 }

        val cardComp = buildCardComparator(criteria, ascending)
        comp = comp.thenComparator( { a, b -> cardComp.compare(a.cardData, b.cardData) })

        comp = comp
            .thenBy { raceRank(it.cardData) }
            .thenBy { it.cardData.name.lowercase() }
            .thenBy { it.cardData.id }

        return deckCards.sortedWith(comp)
    }

    private fun buildCardComparator(
        criteria: Set<SortCriterion>,
        ascending: Boolean,
    ): Comparator<CardData> {
        val orderedCriteria: List<SortCriterion> =
            DEFAULT_ORDER.filter { it in criteria } +
                    listOf(SortCriterion.LINK_LEVEL, SortCriterion.SCALE)
                        .filter { it in criteria && it !in DEFAULT_ORDER }

        var comp: Comparator<CardData>? = null
        fun add(c: Comparator<CardData>) { comp = comp?.then(c) ?: c }

        fun comparePresenceThen(aHas: Boolean, bHas: Boolean): Int {
            if (aHas != bHas) return if (aHas) -1 else 1 // present first
            return 0
        }
        fun cmpIntNullable(a: Int?, b: Int?, asc: Boolean): Int {
            val pres = comparePresenceThen(a != null, b != null)
            if (pres != 0) return pres
            if (a == null) return 0
            return if (asc) a.compareTo(b!!) else b!!.compareTo(a)
        }
        fun cmpStr(s1: String, s2: String, asc: Boolean): Int =
            if (asc) s1.compareTo(s2) else s2.compareTo(s1)

        orderedCriteria.forEach { crit ->
            when (crit) {
                SortCriterion.TYPE -> add(Comparator { a, b ->
                    val ra = frameRankOrNull(a)
                    val rb = frameRankOrNull(b)
                    val pres = comparePresenceThen(ra != null, rb != null)
                    if (pres != 0) pres else cmpIntNullable(ra, rb, asc = ascending)
                })
                SortCriterion.STAR_LEVEL -> add(Comparator { a, b ->
                    cmpIntNullable(a.starLevel, b.starLevel, asc = ascending)
                })
                SortCriterion.ATTACK -> add(Comparator { a, b ->
                    cmpIntNullable(a.attackPoints, b.attackPoints, asc = ascending)
                })
                SortCriterion.DEFENSE -> add(Comparator { a, b ->
                    cmpIntNullable(a.defensePoints, b.defensePoints, asc = ascending)
                })
                SortCriterion.LINK_LEVEL -> add(Comparator { a, b ->
                    cmpIntNullable(a.linkLevel, b.linkLevel, asc = ascending)
                })
                SortCriterion.SCALE -> add(Comparator { a, b ->
                    cmpIntNullable(a.scale, b.scale, asc = ascending)
                })
                SortCriterion.ATTRIBUTE -> add(Comparator { a, b ->
                    val ra = attributeRankOrNull(a)
                    val rb = attributeRankOrNull(b)
                    val pres = comparePresenceThen(ra != null, rb != null)
                    if (pres != 0) pres else cmpIntNullable(ra, rb, asc = true)
                })
                SortCriterion.NAME -> add(Comparator { a, b ->
                    cmpStr(a.name.lowercase(), b.name.lowercase(), asc = ascending)
                })
            }
        }

        add(compareBy { raceRank(it) })
        add(compareBy { it.name.lowercase() })
        add(compareBy { it.id })

        return comp!!
    }
}
