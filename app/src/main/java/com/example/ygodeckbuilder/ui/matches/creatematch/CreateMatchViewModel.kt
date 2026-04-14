package com.example.ygodeckbuilder.ui.matches.creatematch

import androidx.lifecycle.viewModelScope
import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import com.example.ygodeckbuilder.deckinfo.usecases.GetAllUserDecksUseCase
import com.example.ygodeckbuilder.matchinfo.entities.MatchData
import com.example.ygodeckbuilder.matchinfo.usecases.CreateMatchUseCase
import com.example.ygodeckbuilder.navigation.NavigationManager
import com.example.ygodeckbuilder.ui.YugiohViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.util.Date
import javax.inject.Inject

data class CreateMatchState(
    val isLoading: Boolean,
    val decks: List<DeckData>,
    val userDeck: DeckData?,
    val opponentDeck: DeckData?,
    val userScore: Int,
    val opponentScore: Int,
)

sealed class CreateMatchAction

@HiltViewModel
class CreateMatchViewModel @Inject constructor(
    private val getAllUserDecksUseCase: GetAllUserDecksUseCase,
    private val createMatchUseCase: CreateMatchUseCase,
    private val navigationManager: NavigationManager,
) : YugiohViewModel<CreateMatchState, CreateMatchAction>(
    initialState = CreateMatchState(
        isLoading = true,
        decks = emptyList(),
        userDeck = null,
        opponentDeck = null,
        userScore = 0,
        opponentScore = 0,
    )
) {
    override fun onInitialState() {
        viewModelScope.launch {
            vmState = vmState.copy(
                isLoading = false,
                decks = getAllUserDecksUseCase(),
            )
        }
    }

    fun onUserDeckSelected(deckData: DeckData) {
        vmState = vmState.copy(userDeck = deckData)
    }

    fun onOpponentDeckSelected(deckData: DeckData) {
        vmState = vmState.copy(opponentDeck = deckData)
    }

    fun onUserScoreChanged(score: Int) {
        vmState = vmState.copy(userScore = score)
    }

    fun onOpponentScoreChanged(score: Int) {
        vmState = vmState.copy(opponentScore = score)
    }

    fun onCreateMatchClicked() = viewModelScope.launch {
        createMatchUseCase(
            MatchData(
                userDeck = vmState.userDeck,
                opponentDeck = vmState.opponentDeck,
                userScore = vmState.userScore,
                opponentScore = vmState.opponentScore,
                date = Date(),
                comment = "",
            )
        )
        navigationManager.navigateBack()
    }

    fun onBackButtonClicked() {
        viewModelScope.launch {
            navigationManager.navigateBack()
        }
    }
}
