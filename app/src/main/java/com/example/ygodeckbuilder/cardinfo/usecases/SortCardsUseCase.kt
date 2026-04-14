package com.example.ygodeckbuilder.cardinfo.usecases

import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.deckinfo.entities.DeckCard
import com.example.ygodeckbuilder.ui.cards.cardcollection.SortCriterion

interface SortCardsUseCase {

    operator fun invoke(cards: List<CardData>): List<CardData>

    operator fun invoke(
        cards: List<CardData>,
        criteria: Set<SortCriterion>,
        ascending: Boolean
    ): List<CardData>

    operator fun invoke(deckCards: List<DeckCard>, dummyFlag: Boolean): List<DeckCard>

    operator fun invoke(
        deckCards: List<DeckCard>,
        criteria: Set<SortCriterion>,
        ascending: Boolean = true,
        recommendedFirst: Boolean = false,
    ): List<DeckCard>
}
