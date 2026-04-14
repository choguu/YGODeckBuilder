package com.example.ygodeckbuilder.ui.decks.addcards

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.ygodeckbuilder.cardinfo.api.usecases.GetAndCacheAllExistingCardsUseCase
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.cardinfo.usecases.FilterCardsUseCase
import com.example.ygodeckbuilder.cardinfo.usecases.GetUserCardsDataFlowUseCase
import com.example.ygodeckbuilder.cardinfo.usecases.SortCardsUseCase
import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import com.example.ygodeckbuilder.deckinfo.entities.DeckType
import com.example.ygodeckbuilder.deckinfo.entities.allCards
import com.example.ygodeckbuilder.deckinfo.entities.toDeckCards
import com.example.ygodeckbuilder.deckinfo.usecases.AddCardsToDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.AddCardsToSideDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.GetAllUserDecksUseCase
import com.example.ygodeckbuilder.helpers.minusOnce
import com.example.ygodeckbuilder.navigation.NavigationManager
import com.example.ygodeckbuilder.navigation.screen.DecksScreen
import com.example.ygodeckbuilder.ui.YugiohViewModel
import com.example.ygodeckbuilder.ui.cards.cardcollection.CardFilters
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

sealed class AddCardsState {

    data object Loading : AddCardsState()

    data class Ready(
        val activeFilters: CardFilters,
        val cardStates: List<CardState>,
        val allCardStates: List<CardState>,
        val displayedCount: Int,
        val deck: DeckData,
        val deckType: DeckType,
        val selectedCard: CardData?,
        val maxCards: Int,
    ) : AddCardsState() {

        fun selectedCardCount() = cardStates.sumOf { it.selectedCount }
    }

}

data class CardState(
    val card: CardData,
    val selectedCount: Int,
    val maxCount: Int,
    val isVisible: Boolean,
)

fun AddCardsState.asReadyState() = this as? AddCardsState.Ready

sealed class AddCardsAction

@HiltViewModel
class AddCardsViewModel @Inject constructor(
    private val addCardsToDeckUseCase: AddCardsToDeckUseCase,
    private val addCardsToSideDeckUseCase: AddCardsToSideDeckUseCase,
    private val getUserCardsDataFlowUseCase: GetUserCardsDataFlowUseCase,
    private val getAndCacheAllExistingCardsUseCase: GetAndCacheAllExistingCardsUseCase,
    private val getAllUserDecksUseCase: GetAllUserDecksUseCase,
    private val filterCardsUseCase: FilterCardsUseCase,
    private val sortCardsUseCase: SortCardsUseCase,
    private val navigationManager: NavigationManager,
    private val savedStateHandle: SavedStateHandle,
) : YugiohViewModel<AddCardsState, AddCardsAction>(
    initialState = AddCardsState.Loading
) {
    override fun onInitialState() {
        viewModelScope.launch {
            val deckId =
                savedStateHandle.get<String>(DecksScreen.AddCards.DECK_ID_ARG)?.toLongOrNull()
            val deckType = DeckType.entries.find {
                it.name == savedStateHandle.get<String>(DecksScreen.AddCards.DECK_TYPE_ARG)
            }
            val maxCards =
                savedStateHandle.get<String>(DecksScreen.AddCards.MAX_CARDS_ARG)?.toIntOrNull()

            val deckData = getAllUserDecksUseCase().find { it.id == deckId }

            deckData?.let {
                if (it.isOpponentDeck) {
                    observeAllCardData(deckData, deckType, maxCards)
                } else {
                    observeUserCardsData(deckData, deckType, maxCards)
                }
            } ?: navigateBack()
        }
    }

    private suspend fun observeAllCardData(
        deckData: DeckData,
        deckType: DeckType?,
        maxCards: Int?,
    ) {
        getAndCacheAllExistingCardsUseCase().let { allCards ->
            val filteredCards = if (deckType == DeckType.SIDE) {
                allCards
            } else {
                allCards.filter { it.frameType?.deckType == deckType }
            }

            val deckCardCounts = deckData.allCards()
                .groupingBy { it.cardData.id }
                .eachCount()

            val sortedCards = sortCardsUseCase(filteredCards)
            val cards = sortedCards.map { card ->
                val usedCount = deckCardCounts[card.id] ?: 0
                CardState(card, 0, 3 - usedCount, true)
            }

            vmState = AddCardsState.Ready(
                activeFilters = CardFilters(),
                deck = deckData,
                cardStates = cards.take(50),
                allCardStates = cards,
                displayedCount = 50,
                deckType = deckType ?: DeckType.SIDE,
                selectedCard = null,
                maxCards = maxCards ?: 15
            )
        }
    }

    private suspend fun observeUserCardsData(
        deckData: DeckData,
        deckType: DeckType?,
        maxCards: Int?,
    ) {
        getUserCardsDataFlowUseCase().collect { userCards ->
            val filteredUserCards = if (deckType == DeckType.SIDE) {
                userCards.toDeckCards(areRecommended = false)
            } else {
                userCards.filter { it.frameType?.deckType == deckType }
                    .toDeckCards(areRecommended = false)
            }

            val availableCards = filteredUserCards.minusOnce(deckData.allCards())

            val sorted = sortCardsUseCase(availableCards, false)
            val cards = sorted
                .groupingBy { it }
                .eachCount()
                .map { (card, count) ->
                    CardState(card.cardData, 0, count, true)
                }

            vmState = vmState.copy(cardStates = cards)

            vmState = AddCardsState.Ready(
                activeFilters = CardFilters(),
                deck = deckData,
                cardStates = cards,
                allCardStates = cards,
                displayedCount = 50,
                deckType = deckType ?: DeckType.SIDE,
                selectedCard = null,
                maxCards = maxCards ?: 15
            )
        }
    }

    fun onLoadMore() {
        val readyState = vmState.asReadyState() ?: return
        val newCount = (readyState.displayedCount + 50)
            .coerceAtMost(readyState.allCardStates.size)

        vmState = vmState.copy(
            cardStates = readyState.allCardStates.take(newCount),
            displayedCount = newCount,
        )
    }

    private var searchJob: Job? = null

    fun onSearchQueryChanged(newQuery: String) {
        vmState.asReadyState()?.let { readyState ->
            vmState = vmState.copy(
                activeFilters = readyState.activeFilters.copy(nameQuery = newQuery),
            )
        }
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(300)
            applyActiveCardFilters()
        }
    }

    private fun applyActiveCardFilters() {
        val readyState = vmState.asReadyState() ?: return

        viewModelScope.launch(Dispatchers.Default) {
            val visibleCards = filterCardsUseCase(
                readyState.allCardStates.map { it.card },
                readyState.activeFilters,
            ).toHashSet()

            val filtered = readyState.allCardStates
                .filter { visibleCards.contains(it.card) }

            withContext(Dispatchers.Main) {
                vmState = vmState.copy(
                    cardStates = filtered.take(50),
                    displayedCount = 50,
                )
            }
        }
    }

    fun onAddCardClicked(cardId: Long) = vmState.asReadyState()?.let { readyState ->
        if (readyState.selectedCardCount() >= readyState.maxCards) return@let

        val idx = readyState.cardStates.indexOfFirst { it.card.id == cardId }
        if (idx == -1) return@let

        val cs = readyState.cardStates[idx]
        if (cs.selectedCount >= cs.maxCount) return@let

        val updatedList = readyState.cardStates.toMutableList().apply {
            this[idx] = cs.copy(selectedCount = (cs.selectedCount + 1).coerceAtMost(cs.maxCount))
        }

        vmState = vmState.copy(cardStates = updatedList)
    }

    fun onRemoveCardClicked(cardId: Long) = vmState.asReadyState()?.let { readyState ->
        val idx = readyState.cardStates.indexOfFirst { it.card.id == cardId }
        if (idx == -1) return@let

        val cs = readyState.cardStates[idx]
        if (cs.selectedCount <= 0) return@let

        val updatedList = readyState.cardStates.toMutableList().apply {
            this[idx] = cs.copy(selectedCount = (cs.selectedCount - 1).coerceAtMost(0))
        }

        vmState = vmState.copy(cardStates = updatedList)
    }

    fun onCardInfoClicked(cardId: Long) = vmState.asReadyState()?.let { readyState ->
        val selectedCard = readyState.cardStates.find {
            it.card.id == cardId
        }?.card

        vmState = vmState.copy(
            selectedCard = selectedCard
        )
    }

    fun onSelectedCardDismissed() {
        vmState = vmState.copy(
            selectedCard = null
        )
    }

    fun onBackClicked() {
        navigateBack()
    }

    fun onConfirmClicked() = vmState.asReadyState()?.let { readyState ->
        if (readyState.selectedCardCount() <= 0) return@let

        val newCards = readyState.cardStates.flatMap { cardState ->
            List(cardState.selectedCount) { cardState.card }
        }

        viewModelScope.launch {
            when (readyState.deckType) {
                DeckType.MAIN,
                DeckType.EXTRA -> {
                    addCardsToDeckUseCase(
                        deck = readyState.deck,
                        cards = newCards,
                    )
                }

                DeckType.SIDE ->
                    addCardsToSideDeckUseCase(
                        deck = readyState.deck,
                        cards = newCards,
                    )
            }

            navigateBack()
        }
    }

    private fun navigateBack() {
        viewModelScope.launch {
            navigationManager.navigateBack()
        }
    }
}

private fun AddCardsState.copy(
    activeFilters: CardFilters? = this.asReadyState()?.activeFilters,
    cardStates: List<CardState>? = this.asReadyState()?.cardStates,
    allCardStates: List<CardState>? = this.asReadyState()?.allCardStates,
    displayedCount: Int? = this.asReadyState()?.displayedCount,
    deck: DeckData? = this.asReadyState()?.deck,
    deckType: DeckType? = this.asReadyState()?.deckType,
    selectedCard: CardData? = this.asReadyState()?.selectedCard,
    maxCards: Int? = this.asReadyState()?.maxCards,
): AddCardsState = when (this) {
    AddCardsState.Loading -> AddCardsState.Loading
    is AddCardsState.Ready -> AddCardsState.Ready(
        activeFilters = activeFilters ?: this.activeFilters,
        cardStates = cardStates ?: this.cardStates,
        allCardStates = allCardStates ?: this.allCardStates,
        displayedCount = displayedCount ?: this.displayedCount,
        deck = deck ?: this.deck,
        deckType = deckType ?: this.deckType,
        selectedCard = selectedCard,
        maxCards = maxCards ?: this.maxCards,
    )
}
