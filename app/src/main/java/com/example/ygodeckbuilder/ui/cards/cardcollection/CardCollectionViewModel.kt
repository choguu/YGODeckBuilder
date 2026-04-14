package com.example.ygodeckbuilder.ui.cards.cardcollection

import androidx.lifecycle.viewModelScope
import com.example.ygodeckbuilder.cardinfo.api.usecases.GetAndCacheAllExistingCardsUseCase
import com.example.ygodeckbuilder.cardinfo.usecases.GetUserCardsDataFlowUseCase
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.cardinfo.usecases.DeleteUserCardUseCase
import com.example.ygodeckbuilder.cardinfo.usecases.FilterCardsUseCase
import com.example.ygodeckbuilder.cardinfo.usecases.GetUserCardsDataUseCase
import com.example.ygodeckbuilder.cardinfo.usecases.SortCardsUseCase
import com.example.ygodeckbuilder.navigation.NavigationManager
import com.example.ygodeckbuilder.navigation.screen.CardsScreen
import com.example.ygodeckbuilder.navigation.screen.DecksScreen
import com.example.ygodeckbuilder.ui.YugiohViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CardCollectionState(
    val isLoading: Boolean,
    val cards: List<CardData>,
    val cardsToDisplay: List<CardData>,
    val selectedCard: CardData?,
    val removeCardDialogVisible: Boolean,
)

sealed class CardCollectionAction

@HiltViewModel
class CardCollectionViewModel @Inject constructor(
    private val getAndCacheAllExistingCardsUseCase: GetAndCacheAllExistingCardsUseCase,
    private val deleteUserCardUseCase: DeleteUserCardUseCase,
    private val filterCardsUseCase: FilterCardsUseCase,
    private val getUserCardsDataUseCase: GetUserCardsDataUseCase,
    private val getUserCardsDataFlowUseCase: GetUserCardsDataFlowUseCase,
    private val sortCardsUseCase: SortCardsUseCase,
    private val navigationManager: NavigationManager,
) : YugiohViewModel<CardCollectionState, CardCollectionAction>(
    initialState = CardCollectionState(
        isLoading = true,
        cards = emptyList(),
        cardsToDisplay = emptyList(),
        selectedCard = null,
        removeCardDialogVisible = false,
    )
) {

    override fun onInitialState() {
        viewModelScope.launch {
            getAndCacheAllExistingCardsUseCase()

            observeUserCardsData()
        }
    }

    private suspend fun observeUserCardsData() {
        getUserCardsDataUseCase().let {
            vmState = vmState.copy(
                isLoading = false,
                cards = it.reversed(),
                cardsToDisplay = it.reversed(),
            )
        }
        getUserCardsDataFlowUseCase().distinctUntilChanged().collectLatest {
            vmState = vmState.copy(
                isLoading = false,
                cards = it.reversed(),
                cardsToDisplay = it.reversed(),
            )
        }
    }

    fun onSmallCardClicked(cardId: Long) {
        val newCard = vmState.cards.find {
            it.id == cardId
        }

        vmState = vmState.copy(
            selectedCard = newCard
        )
    }

    fun onSelectedCardDismissed() {
        vmState = vmState.copy(selectedCard = null)
    }

    fun onApplySortClicked(criteria: Set<SortCriterion>, ascending: Boolean) {
        vmState = vmState.copy(
            cards = sortCardsUseCase(
                cards = vmState.cards,
                criteria = criteria,
                ascending = ascending,
            ),
            cardsToDisplay = sortCardsUseCase(
                cards = vmState.cardsToDisplay,
                criteria = criteria,
                ascending = ascending,
            ),
        )
    }

    fun onApplyFilterClicked(filters: CardFilters) {
        val filteredCards = filterCardsUseCase(
            cards = vmState.cards,
            filters = filters,
        )

        vmState = vmState.copy(
            cardsToDisplay = filteredCards,
        )
    }

    fun onAddCardClicked() {
        viewModelScope.launch {
            navigationManager.navigateTo(
                destination = CardsScreen.PhotoPicker
            )
        }
    }

    fun onDeleteCardClicked() {
        vmState = vmState.copy(
            removeCardDialogVisible = true,
        )
    }

    fun onDeleteCardDialogConfirmed() {
        deleteCard()
        onDialogDismissed()
    }

    fun onDialogDismissed() {
        vmState = vmState.copy(
            removeCardDialogVisible = false,
        )
    }

    private fun deleteCard() {
        viewModelScope.launch {
            vmState.selectedCard?.let {
                deleteUserCardUseCase(it.id)
            }
            vmState = vmState.copy(
                selectedCard = null,
            )
        }
    }

    fun onCheckCardPricesClicked(cardId: Long) {
        viewModelScope.launch {
            navigationManager.navigateTo(
                destination = CardsScreen.CardPrices(
                    cardId = cardId,
                )
            )
        }
    }

    fun onShowCardAppearancesClicked(cardId: Long) {
        viewModelScope.launch {
            navigationManager.navigateTo(
                destination = DecksScreen.CardAppearance(
                    cardId = cardId
                )
            )
        }
    }

    fun onBackClicked() {
        when {
            vmState.selectedCard != null -> onSelectedCardDismissed()

            else -> {
                viewModelScope.launch {
                    navigationManager.navigateBack()
                }
            }
        }
    }
}
