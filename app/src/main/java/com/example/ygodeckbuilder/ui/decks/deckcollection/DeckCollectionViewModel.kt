package com.example.ygodeckbuilder.ui.decks.deckcollection

import androidx.lifecycle.viewModelScope
import com.example.ygodeckbuilder.deckinfo.entities.DeckBasicData
import com.example.ygodeckbuilder.deckinfo.usecases.CreateUserDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.DeleteUserDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.GetAllUserDecksBasicDataFlowUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.ImportDeckUseCase
import com.example.ygodeckbuilder.navigation.NavigationManager
import com.example.ygodeckbuilder.navigation.screen.DecksScreen
import com.example.ygodeckbuilder.navigation.screen.SettingsScreen
import com.example.ygodeckbuilder.ui.YugiohViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DeckCollectionState(
    val isLoading: Boolean,
    val isOpponentTabSelected: Boolean,
    val userDecks: List<DeckBasicData>,
    val opponentDecks: List<DeckBasicData>,
    val isCreateDeckDialogVisible: Boolean,
    val isImportDeckDialogVisible: Boolean,
    val isDeleteDeckDialogVisible: Boolean,
    val isImportErrorDialogVisible: Boolean,
    val deleteDeckId: Long?,
) {
    val decks: List<DeckBasicData>
        get() = if (isOpponentTabSelected) opponentDecks else userDecks
}

sealed class DeckCollectionAction

@HiltViewModel
class DeckCollectionViewModel @Inject constructor(
    private val deleteUserDeckUseCase: DeleteUserDeckUseCase,
    private val getAllUserDecksBasicDataFlowUseCase: GetAllUserDecksBasicDataFlowUseCase,
    private val createUserDeckUseCase: CreateUserDeckUseCase,
    private val importDeckUseCase: ImportDeckUseCase,
    private val navigationManager: NavigationManager,
) : YugiohViewModel<DeckCollectionState, DeckCollectionAction>(
    initialState = DeckCollectionState(
        isLoading = true,
        isOpponentTabSelected = false,
        userDecks = emptyList(),
        opponentDecks = emptyList(),
        isCreateDeckDialogVisible = false,
        isImportDeckDialogVisible = false,
        isDeleteDeckDialogVisible = false,
        isImportErrorDialogVisible = false,
        deleteDeckId = null,
    )
) {


    override fun onInitialState() {
        viewModelScope.launch {
            observeUserDecks()
        }
    }

    private suspend fun observeUserDecks() {
        getAllUserDecksBasicDataFlowUseCase().distinctUntilChanged().collectLatest { decks ->
            val (userDecks, opponentDecks) = decks.partition { !it.isOpponentDeck }

            vmState = vmState.copy(
                isLoading = false,
                userDecks = userDecks,
                opponentDecks = opponentDecks,
            )
        }
    }

    fun onImportErrorDialogDismissed() {
        vmState = vmState.copy(isImportErrorDialogVisible = false)
    }

    fun onImportDeckClicked() {
        vmState = vmState.copy(isImportDeckDialogVisible = true)
    }

    fun onCreateDeckClicked() {
        vmState = vmState.copy(isCreateDeckDialogVisible = true)
    }

    fun onYourDecksTabClicked() {
        vmState = vmState.copy(isOpponentTabSelected = false)
    }

    fun onOpponentDecksTabClicked() {
        vmState = vmState.copy(isOpponentTabSelected = true)
    }

    fun onCreateDeckDialogDismissed() {
        vmState = vmState.copy(
            isCreateDeckDialogVisible = false,
            isImportDeckDialogVisible = false,
        )
    }


    fun onDeleteDeckClicked(deckId: Long) {
        vmState = vmState.copy(
            isDeleteDeckDialogVisible = true,
            deleteDeckId = deckId,
        )
    }

    fun onDeleteDeckDialogConfirmed() = vmState.deleteDeckId?.let {
        deleteDeck(deckId = it)
        onDeleteDeckDialogDismissed()
    }

    fun onDeleteDeckDialogDismissed() {
        vmState = vmState.copy(
            isDeleteDeckDialogVisible = false,
            deleteDeckId = null,
        )
    }

    fun onCreateDeckDialogConfirmed(deckName: String, deckCode: String?) {
        viewModelScope.launch {
            val isOpponentDeck = vmState.isOpponentTabSelected

            val deckData =
                if (deckCode == null) createUserDeckUseCase(deckName, isOpponentDeck)
                else importDeckUseCase(deckName, deckCode, isOpponentDeck)

            deckData?.let {
                navigationManager.navigateTo(
                    destination = DecksScreen.DeckPreview(
                        deckId = it.id,
                    )
                )
            }

            vmState = vmState.copy(
                isCreateDeckDialogVisible = false,
                isImportDeckDialogVisible = false,
                isImportErrorDialogVisible = deckData == null,
            )
        }
    }

    fun onDeckBannerClicked(deckId: Long) {
        viewModelScope.launch {
            navigationManager.navigateTo(
                destination = DecksScreen.DeckPreview(
                    deckId = deckId,
                )
            )
            vmState = vmState.copy(isCreateDeckDialogVisible = false)
        }
    }

    private fun deleteDeck(deckId: Long) {
        viewModelScope.launch {
            deleteUserDeckUseCase(deckId = deckId)
        }
    }

    fun onBackClicked() {
        when {
            vmState.isCreateDeckDialogVisible ||
                    vmState.isImportDeckDialogVisible -> onCreateDeckDialogDismissed()

            else -> {
                viewModelScope.launch {
                    navigationManager.navigateBack()
                }
            }
        }
    }
}

