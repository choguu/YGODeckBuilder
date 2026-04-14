package com.example.ygodeckbuilder.ui.cards.searchcard

import com.example.ygodeckbuilder.cardinfo.entities.CardData
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CardSearchFlow @Inject constructor() {
    private val _selectedCard = MutableSharedFlow<CardData>(extraBufferCapacity = 1)
    val selectedCard = _selectedCard.asSharedFlow()

    suspend fun emit(card: CardData) = _selectedCard.emit(card)
}
