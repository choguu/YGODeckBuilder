package com.example.ygodeckbuilder.ui.duel.assistant

import androidx.lifecycle.viewModelScope
import com.example.ygodeckbuilder.navigation.NavigationManager
import com.example.ygodeckbuilder.repository.DuelSettingsRepository
import com.example.ygodeckbuilder.ui.YugiohViewModel
import com.example.ygodeckbuilder.ui.duel.DuelAssistantTheme
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DuelAssistantState(
    val theme: DuelAssistantTheme,
    val p1Points: Float,
    val p2Points: Float,
    val pointChangeStatus: PointChangeStatus?,
    val customAmountUIVisible: Boolean,
    val coinTossAnimationVisible: Boolean,
    val diceRollAnimationVisible: Boolean,
    val gameOverDialogVisible: Boolean,
)

sealed class DuelAssistantAction

data class PointChangeStatus(
    val player: Player,
    val operation: Operation,
    val tally: Int,
)

enum class Operation(val coefficient: Int) {
    PLUS(1),
    MINUS(-1);
}

enum class Amount(val value: Int) {
    FIFTY(50),
    ONE_HUNDRED(100),
    TWO_HUNDRED(200),
    FIVE_HUNDRED(500),
    ONE_THOUSAND(1000),
    TWO_THOUSAND(2000);
}

enum class Player {
    PLAYER1,
    PLAYER2;
}


@HiltViewModel
class DuelAssistantViewModel @Inject constructor(
    private val duelSettingsRepository: DuelSettingsRepository,
    private val navigationManager: NavigationManager,
) : YugiohViewModel<DuelAssistantState, DuelAssistantAction>(
    initialState = DuelAssistantState(
        theme = DuelAssistantTheme.SLIFER,
        p1Points = 0f,
        p2Points = 0f,
        pointChangeStatus = null,
        customAmountUIVisible = false,
        coinTossAnimationVisible = false,
        diceRollAnimationVisible = false,
        gameOverDialogVisible = false,
    )
) {
    override fun onInitialState() {
        viewModelScope.launch {
            combine(
                duelSettingsRepository.getStartingPointsFlow(),
                duelSettingsRepository.getDuelAssistantThemeFlow()
            ) { points, theme -> points to theme }.collectLatest { (points, theme) ->
                vmState = vmState.copy(
                    p1Points = points.amount.toFloat(),
                    p2Points = points.amount.toFloat(),
                    theme = theme,
                )
            }
        }
    }

    fun onCoinTossClicked() {
        vmState = vmState.copy(coinTossAnimationVisible = true)
    }

    fun onDiceRollClicked() {
        vmState = vmState.copy(diceRollAnimationVisible = true)
    }

    fun onGameOverClicked() {
        vmState = vmState.copy(gameOverDialogVisible = true)
    }

    fun onPointChangeOperationClicked(player: Player, operation: Operation) {
        vmState = vmState.copy(
            pointChangeStatus = if (player != vmState.pointChangeStatus?.player) {
                PointChangeStatus(
                    player = player,
                    operation = operation,
                    tally = 0,
                )
            } else null
        )
    }

    fun onCustomAmountClicked() = vmState.pointChangeStatus?.let { pointChangeStatus ->
        vmState = vmState.copy(
            customAmountUIVisible = true,
            pointChangeStatus = pointChangeStatus.copy(tally = 0)
        )
    }

    fun onCustomAmountUIDigitClicked(digit: Int) {
        vmState.pointChangeStatus?.let { pointChangeStatus ->
            vmState = vmState.copy(
                pointChangeStatus = pointChangeStatus.copy(
                    tally = (pointChangeStatus.tally * 10 + digit).coerceIn(-99999, 99999)
                )
            )
        }
    }

    fun onCustomAmountUIBackspaceClicked() = vmState.pointChangeStatus?.let { pointChangeStatus ->
        vmState = vmState.copy(
            pointChangeStatus =
                if (pointChangeStatus.tally == 0) null
                else pointChangeStatus.copy(
                    tally = (pointChangeStatus.tally / 10).coerceIn(-99999, 99999)
                ),
            customAmountUIVisible = pointChangeStatus.tally != 0,
        )
    }

    fun onPointChangeAmountClicked(amount: Amount) {
        vmState.pointChangeStatus?.let { pointChangeStatus ->
            vmState = vmState.copy(
                pointChangeStatus = pointChangeStatus.copy(
                    tally = (pointChangeStatus.tally + amount.value).coerceIn(-99999, 99999)
                )
            )
        }
    }

    fun onPointChangeConfirmed() = viewModelScope.launch {
        vmState.pointChangeStatus?.let { pointChangeStatus ->
            val pointChange = pointChangeStatus.tally * pointChangeStatus.operation.coefficient

            vmState = vmState.copy(pointChangeStatus = null)

            delay(100)

            vmState = when (pointChangeStatus.player) {
                Player.PLAYER1 -> {
                    vmState.copy(
                        p1Points = (vmState.p1Points + pointChange).coerceIn(-99999f, 99999f)
                    )
                }

                Player.PLAYER2 -> {
                    vmState.copy(
                        p2Points = (vmState.p2Points + pointChange).coerceIn(-99999f, 99999f)
                    )
                }
            }
        }
    }

    fun onPointChangeDismissed() {
        vmState = vmState.copy(pointChangeStatus = null)
    }

    fun onDoublePointsClicked(player: Player) {
        vmState = when (player) {
            Player.PLAYER1 -> {
                vmState.copy(p1Points = (vmState.p1Points * 2).coerceIn(-99999f, 99999f))
            }

            Player.PLAYER2 -> {
                vmState.copy(p2Points = (vmState.p2Points * 2).coerceIn(-99999f, 99999f))
            }
        }
    }

    fun onHalvePointsClicked(player: Player) {
        vmState = when (player) {
            Player.PLAYER1 -> {
                vmState.copy(p1Points = (vmState.p1Points / 2).coerceIn(-99999f, 99999f))
            }

            Player.PLAYER2 -> {
                vmState.copy(p2Points = (vmState.p2Points / 2).coerceIn(-99999f, 99999f))
            }
        }
    }

    fun onBackButtonClicked() {
        vmState = when {
            vmState.coinTossAnimationVisible ->
                vmState.copy(coinTossAnimationVisible = false)

            vmState.diceRollAnimationVisible ->
                vmState.copy(diceRollAnimationVisible = false)

            vmState.gameOverDialogVisible ->
                vmState.copy(gameOverDialogVisible = false)

            else -> vmState.copy(gameOverDialogVisible = true)
        }
    }

    fun navigateBack() = viewModelScope.launch {
        navigationManager.navigateBack()
    }
}