package com.example.ygodeckbuilder.ui.cards.searchcard

import androidx.lifecycle.viewModelScope
import com.example.ygodeckbuilder.cardinfo.api.usecases.GetAndCacheAllExistingCardsUseCase
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.cardinfo.usecases.FilterCardsUseCase
import com.example.ygodeckbuilder.cardinfo.usecases.SortCardsUseCase
import com.example.ygodeckbuilder.navigation.NavigationManager
import com.example.ygodeckbuilder.ui.YugiohViewModel
import com.example.ygodeckbuilder.ui.cards.cardcollection.CardFilters
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

data class SearchCardState(
    val isLoading: Boolean = true,
    val activeFilters: CardFilters = CardFilters(),
    val cardStates: List<CardData> = emptyList(),
    val allCards: List<CardData> = emptyList(),
    val displayedCount: Int = 50,
    val selectedCard: CardData? = null,
)

sealed class SearchCardAction

@HiltViewModel
class SearchCardViewModel @Inject constructor(
    private val getAndCacheAllExistingCardsUseCase: GetAndCacheAllExistingCardsUseCase,
    private val cardSearchFlow: CardSearchFlow,
    private val filterCardsUseCase: FilterCardsUseCase,
    private val sortCardsUseCase: SortCardsUseCase,
    private val navigationManager: NavigationManager,
) : YugiohViewModel<SearchCardState, SearchCardAction>(
    initialState = SearchCardState()
) {
    override fun onInitialState() {
        viewModelScope.launch {
            val allCards = getAndCacheAllExistingCardsUseCase()
            val sorted = sortCardsUseCase(allCards)

            vmState = vmState.copy(
                isLoading = false,
                allCards = sorted,
                cardStates = sorted.take(50),
                displayedCount = 50,
            )
        }
    }

    fun onLoadMore() {
        val newCount = (vmState.displayedCount + 50)
            .coerceAtMost(vmState.allCards.size)

        vmState = vmState.copy(
            cardStates = vmState.allCards.take(newCount),
            displayedCount = newCount,
        )
    }

    private var searchJob: Job? = null

    fun onSearchQueryChanged(newQuery: String) {
        vmState = vmState.copy(
            activeFilters = vmState.activeFilters.copy(nameQuery = newQuery),
        )
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(300)
            applyActiveCardFilters()
        }
    }

    fun onApplyFilterClicked(newFilters: CardFilters) {
        vmState = vmState.copy(
            activeFilters = newFilters.copy(nameQuery = vmState.activeFilters.nameQuery),
        )
        applyActiveCardFilters()
    }

    private fun applyActiveCardFilters() {
        val snapshot = vmState

        viewModelScope.launch(Dispatchers.Default) {
            val filtered = filterCardsUseCase(
                snapshot.allCards,
                snapshot.activeFilters,
            )

            withContext(Dispatchers.Main) {
                vmState = vmState.copy(
                    cardStates = filtered.take(50),
                    displayedCount = 50,
                )
            }
        }
    }

    fun onCardClicked(card: CardData) = viewModelScope.launch {
        cardSearchFlow.emit(card)
        navigationManager.navigateBack()
    }

    fun onCardInfoClicked(cardId: Long) {
        val card = vmState.allCards.find { it.id == cardId }
        vmState = vmState.copy(selectedCard = card)
    }

    fun onSelectedCardDismissed() {
        vmState = vmState.copy(selectedCard = null)
    }

    fun onBackClicked() = viewModelScope.launch {
        navigationManager.navigateBack()
    }
}