package com.example.ygodeckbuilder.ui.duel.assistant.playerviews

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.ygodeckbuilder.ui.duel.assistant.Amount
import com.example.ygodeckbuilder.ui.duel.DuelAssistantTheme
import com.example.ygodeckbuilder.ui.duel.assistant.Operation
import com.example.ygodeckbuilder.ui.duel.assistant.Player
import com.example.ygodeckbuilder.ui.duel.assistant.PointChangeStatus

@Composable
internal fun PlayerView(
    theme: DuelAssistantTheme,
    player: Player,
    playerPoints: Float,
    pointChangeStatus: PointChangeStatus?,
    customAmountUIVisible: Boolean,
    onCustomAmountUIDigitClicked: (Int) -> Unit,
    onCustomAmountUIBackspaceClicked: () -> Unit,
    onCustomAmountClicked: () -> Unit,
    onPointChangeDismissed: () -> Unit,
    onPointChangeConfirmed: () -> Unit,
    onDoublePointsClicked: () -> Unit,
    onHalvePointsClicked: () -> Unit,
    onPointAmountButtonClicked: (Amount) -> Unit,
    onPointChangeOperationClicked: (Player, Operation) -> Unit,
    modifier: Modifier = Modifier,
) {

    when {
        pointChangeStatus == null ->
            PointStatusView(
                theme = theme,
                points = playerPoints,
                onDoublePointsClicked = onDoublePointsClicked,
                onHalvePointsClicked = onHalvePointsClicked,
                onPointChangeOperationClicked = { op -> onPointChangeOperationClicked(player, op) },
                modifier = modifier,
            )

        customAmountUIVisible -> CustomAmountView(
            theme = theme,
            tally = pointChangeStatus.tally,
            onCustomAmountUIDigitClicked = onCustomAmountUIDigitClicked,
            onCustomAmountUIBackspaceClicked = onCustomAmountUIBackspaceClicked,
            onPointChangeConfirmed = onPointChangeConfirmed,
            modifier = modifier,
        )

        else -> PointChangeView(
            theme = theme,
            tally = pointChangeStatus.tally,
            operation = pointChangeStatus.operation,
            onPointAmountButtonClicked = onPointAmountButtonClicked,
            onCustomAmountClicked = onCustomAmountClicked,
            onPointChangeDismissed = onPointChangeDismissed,
            onPointChangeConfirmed = onPointChangeConfirmed,
            modifier = modifier,
        )
    }
}
