package com.example.ygodeckbuilder.cardinfo.usecases

import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.ui.cards.cardcollection.CardFilters

interface FilterCardsUseCase {

    operator fun invoke(cards: List<CardData>, filters: CardFilters): List<CardData>
}
