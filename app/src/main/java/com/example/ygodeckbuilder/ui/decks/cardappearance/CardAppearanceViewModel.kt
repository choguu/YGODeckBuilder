package com.example.ygodeckbuilder.ui.decks.cardappearance

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.cardinfo.usecases.GetCardDataUseCase
import com.example.ygodeckbuilder.deckinfo.entities.DeckBasicData
import com.example.ygodeckbuilder.deckinfo.usecases.GetAllUserDecksBasicDataFlowUseCase
import com.example.ygodeckbuilder.navigation.NavigationManager
import com.example.ygodeckbuilder.navigation.screen.DecksScreen
import com.example.ygodeckbuilder.ui.YugiohViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CardAppearanceState(
    val isLoading: Boolean,
    val cardData: CardData?,
    val isOpponentTabSelected: Boolean,
    val userDeckCountPairs: List<Pair<DeckBasicData, Int>>,
    val opponentDeckCountPairs: List<Pair<DeckBasicData, Int>>,
)

sealed class CardAppearanceAction

@HiltViewModel
class CardAppearanceViewModel @Inject constructor(
    private val getAllUserDecksBasicDataFlowUseCase: GetAllUserDecksBasicDataFlowUseCase,
    private val getCardDataUseCase: GetCardDataUseCase,
    private val navigationManager: NavigationManager,
    private val savedStateHandle: SavedStateHandle,
) : YugiohViewModel<CardAppearanceState, CardAppearanceAction>(
    initialState = CardAppearanceState(
        isLoading = true,
        cardData = null,
        isOpponentTabSelected = false,
        userDeckCountPairs = emptyList(),
        opponentDeckCountPairs = emptyList(),
    )
) {
    override fun onInitialState() {
        viewModelScope.launch {
            val cardId =
                savedStateHandle.get<String>(DecksScreen.CardAppearance.CARD_ID_ARG)?.toLongOrNull()

            cardId?.let {
                getCardDataUseCase(cardId = it)?.let { cardData ->
                    getAllUserDecksBasicDataFlowUseCase().distinctUntilChanged()
                        .collectLatest { userDecks ->
                            val (userCountPairs, opponentCountPairs) = userDecks.map { deck ->
                                val count = deck.allCardIds.count { id -> id == cardId }
                                Pair(first = deck, second = count)
                            }.filter { (_, count) ->
                                count > 0
                            }.partition { (deck, _) ->
                                !deck.isOpponentDeck
                            }

                            vmState = vmState.copy(
                                isLoading = false,
                                cardData = cardData,
                                userDeckCountPairs = userCountPairs,
                                opponentDeckCountPairs = opponentCountPairs,
                            )
                        }
                }
            } ?: navigationManager.navigateBack()
        }
    }

    fun onYourDecksTabClicked() {
        vmState = vmState.copy(isOpponentTabSelected = false)
    }

    fun onOpponentDecksTabClicked() {
        vmState = vmState.copy(isOpponentTabSelected = true)
    }

    fun onDeckClicked(deckId: Long) = viewModelScope.launch {
        navigationManager.navigateTo(
            destination = DecksScreen.DeckPreview(
                deckId = deckId,
            )
        )
    }

    fun onBackClicked() = viewModelScope.launch {
        navigationManager.navigateBack()
    }
}