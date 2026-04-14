package com.example.ygodeckbuilder.ui.duel.assistant

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.ui.duel.DuelAssistantTheme
import com.example.ygodeckbuilder.ui.duel.assistant.animations.CoinTossAnimation
import com.example.ygodeckbuilder.ui.duel.assistant.animations.DiceRoller
import com.example.ygodeckbuilder.ui.duel.assistant.components.DuelAssistantIconButton
import com.example.ygodeckbuilder.ui.duel.assistant.components.GameOverDialog
import com.example.ygodeckbuilder.ui.duel.assistant.playerviews.PlayerView
import com.example.ygodeckbuilder.ui.theme.colors.OverlaysBlackOp20
import com.example.ygodeckbuilder.ui.theme.colors.OverlaysBlackOp40
import com.example.ygodeckbuilder.ui.theme.colors.OverlaysWhiteOp20

@Composable
fun DuelAssistantScreen(viewModel: DuelAssistantViewModel) {
    val view = LocalView.current

    DisposableEffect(Unit) {
        view.keepScreenOn = true
        onDispose {
            view.keepScreenOn = false
        }
    }

    val viewState = viewModel.vmState

    DuelAssistantContent(
        theme = viewState.theme,
        p1Points = viewState.p1Points,
        p2Points = viewState.p2Points,
        pointChangeStatus = viewState.pointChangeStatus,
        customAmountUIVisible = viewState.customAmountUIVisible,
        onCustomAmountUIDigitClicked = viewModel::onCustomAmountUIDigitClicked,
        onCustomAmountUIBackspaceClicked = viewModel::onCustomAmountUIBackspaceClicked,
        onCoinTossClicked = viewModel::onCoinTossClicked,
        onGameOverClicked = viewModel::onGameOverClicked,
        onDiceRollClicked = viewModel::onDiceRollClicked,
        onDoublePointsClicked = viewModel::onDoublePointsClicked,
        onHalvePointsClicked = viewModel::onHalvePointsClicked,
        onPointChangeOperationClicked = viewModel::onPointChangeOperationClicked,
        onCustomAmountClicked = viewModel::onCustomAmountClicked,
        onPointChangeDismissed = viewModel::onPointChangeDismissed,
        onPointChangeConfirmed = viewModel::onPointChangeConfirmed,
        onPointAmountButtonClicked = viewModel::onPointChangeAmountClicked,
    )

    when {
        viewState.diceRollAnimationVisible ->
            DiceRollOverlay(
                theme = viewState.theme,
                onClickOutside = viewModel::onBackButtonClicked,
            )

        viewState.coinTossAnimationVisible ->
            CoinTossOverlay(
                theme = viewState.theme,
                onClickOutside = viewModel::onBackButtonClicked,
            )

        viewState.gameOverDialogVisible ->
            GameOverOverlay(
                theme = viewState.theme,
                onClickOutside = viewModel::onBackButtonClicked,
                onDialogDismissed = viewModel::onBackButtonClicked,
                onDialogConfirmed = viewModel::navigateBack,
            )
    }

    BackHandler {
        viewModel.onBackButtonClicked()
    }
}

@Composable
private fun DuelAssistantContent(
    theme: DuelAssistantTheme,
    p1Points: Float,
    p2Points: Float,
    pointChangeStatus: PointChangeStatus?,
    customAmountUIVisible: Boolean,
    onCustomAmountUIDigitClicked: (Int) -> Unit,
    onCustomAmountUIBackspaceClicked: () -> Unit,
    onCoinTossClicked: () -> Unit,
    onGameOverClicked: () -> Unit,
    onDiceRollClicked: () -> Unit,
    onDoublePointsClicked: (Player) -> Unit,
    onHalvePointsClicked: (Player) -> Unit,
    onCustomAmountClicked: () -> Unit,
    onPointChangeDismissed: () -> Unit,
    onPointChangeConfirmed: () -> Unit,
    onPointAmountButtonClicked: (Amount) -> Unit,
    onPointChangeOperationClicked: (Player, Operation) -> Unit,
    modifier: Modifier = Modifier,
) {
    DuelAssitantBackground(theme = theme)

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        PlayerView(
            theme = theme,
            player = Player.PLAYER1,
            playerPoints = p1Points,
            pointChangeStatus =
                if (pointChangeStatus?.player == Player.PLAYER1) pointChangeStatus else null,
            customAmountUIVisible = customAmountUIVisible,
            onCustomAmountUIDigitClicked = onCustomAmountUIDigitClicked,
            onCustomAmountUIBackspaceClicked = onCustomAmountUIBackspaceClicked,
            onCustomAmountClicked = onCustomAmountClicked,
            onPointChangeDismissed = onPointChangeDismissed,
            onPointChangeConfirmed = onPointChangeConfirmed,
            onDoublePointsClicked = { onDoublePointsClicked(Player.PLAYER1) },
            onHalvePointsClicked = { onHalvePointsClicked(Player.PLAYER1) },
            onPointAmountButtonClicked = onPointAmountButtonClicked,
            onPointChangeOperationClicked = onPointChangeOperationClicked,
            modifier = Modifier
                .rotate(180f)
                .weight(1f),
        )

        SharedButtons(
            theme = theme,
            onCoinTossClicked = onCoinTossClicked,
            onGameOverClicked = onGameOverClicked,
            onDiceRollClicked = onDiceRollClicked,
        )

        PlayerView(
            theme = theme,
            player = Player.PLAYER2,
            playerPoints = p2Points,
            pointChangeStatus =
                if (pointChangeStatus?.player == Player.PLAYER2) pointChangeStatus else null,
            customAmountUIVisible = customAmountUIVisible,
            onCustomAmountUIDigitClicked = onCustomAmountUIDigitClicked,
            onCustomAmountUIBackspaceClicked = onCustomAmountUIBackspaceClicked,
            onCustomAmountClicked = onCustomAmountClicked,
            onPointChangeDismissed = onPointChangeDismissed,
            onPointChangeConfirmed = onPointChangeConfirmed,
            onDoublePointsClicked = { onDoublePointsClicked(Player.PLAYER2) },
            onHalvePointsClicked = { onHalvePointsClicked(Player.PLAYER2) },
            onPointAmountButtonClicked = onPointAmountButtonClicked,
            onPointChangeOperationClicked = onPointChangeOperationClicked,
            modifier = Modifier.weight(1f),
        )
    }
}

@Composable
private fun DuelAssitantBackground(
    theme: DuelAssistantTheme,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1e1e1e))
    )
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxSize()
        ) {
            Image(
                painter = painterResource(id = theme.backgroundRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .alpha(0.4f),
            )
            Image(
                painter = painterResource(id = theme.artworkRes),
                contentDescription = null,
                modifier = Modifier
                    .rotate(180f)
                    .alpha(0.6f)
                    .align(Alignment.Center)
                    .size(320.dp)
            )
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxSize()
        ) {
            Image(
                painter = painterResource(id = theme.backgroundRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .alpha(0.4f),
            )
            Image(
                painter = painterResource(id = theme.artworkRes),
                contentDescription = null,
                modifier = Modifier
                    .alpha(0.6f)
                    .align(Alignment.Center)
                    .size(320.dp)
            )
        }

    }

    Box(
        Modifier
            .fillMaxSize()
            .background(OverlaysWhiteOp20)
    )
}

@Composable
private fun SharedButtons(
    theme: DuelAssistantTheme,
    onCoinTossClicked: () -> Unit,
    onGameOverClicked: () -> Unit,
    onDiceRollClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(
            space = 38.dp,
            alignment = Alignment.CenterHorizontally
        ),
        modifier = modifier
            .fillMaxWidth()
            .background(OverlaysBlackOp20)
    ) {
        DuelAssistantIconButton(
            theme = theme,
            iconRes = R.drawable.coin_toss,
            iconSize = 35.dp,
            iconTint = Color.Black,
            backgroundWidth = 85.dp,
            backgroundHeight = 60.dp,
            onClick = onCoinTossClicked,
        )
        DuelAssistantIconButton(
            theme = theme,
            iconRes = R.drawable.ic_gg_flag,
            iconSize = 40.dp,
            iconTint = Color.Black,
            backgroundWidth = 85.dp,
            backgroundHeight = 60.dp,
            onClick = onGameOverClicked,
        )
        DuelAssistantIconButton(
            theme = theme,
            iconRes = R.drawable.dice_roll,
            iconSize = 40.dp,
            iconTint = Color.Black,
            backgroundWidth = 85.dp,
            backgroundHeight = 60.dp,
            onClick = onDiceRollClicked,
        )
    }
}

@Composable
private fun DiceRollOverlay(
    theme: DuelAssistantTheme,
    onClickOutside: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(OverlaysBlackOp40)
            .clickable(onClick = onClickOutside)
    ) {
        DiceRoller(
            theme = theme,
            modifier = Modifier
                .align(Alignment.Center)
                .size(300.dp)
                .padding(20.dp),
        )
    }
}

@Composable
private fun CoinTossOverlay(
    theme: DuelAssistantTheme,
    onClickOutside: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(OverlaysBlackOp40)
            .clickable(onClick = onClickOutside)
    ) {
        CoinTossAnimation(
            theme = theme,
            size = 250.dp,
            modifier = Modifier.align(Alignment.Center),
        )
    }
}

@Composable
private fun GameOverOverlay(
    theme: DuelAssistantTheme,
    onClickOutside: () -> Unit,
    onDialogDismissed: () -> Unit,
    onDialogConfirmed: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(OverlaysBlackOp40)
            .clickable(onClick = onClickOutside)
    ) {
        GameOverDialog(
            theme = theme,
            onDialogDismissed = onDialogDismissed,
            onDialogConfirmed = onDialogConfirmed,
            modifier = Modifier
                .height(200.dp)
                .width(300.dp)
                .align(Alignment.Center)
        )
    }
}


@Preview
@Composable
private fun DuelAssistantContentPreview() {
    DuelAssistantContent(
        theme = DuelAssistantTheme.SLIFER,
        p1Points = 8000f,
        p2Points = 8000f,
        pointChangeStatus = null, //PointChangeStatus(Player.PLAYER2, Operation.MINUS, 0),
        customAmountUIVisible = true,
        onCustomAmountUIDigitClicked = {},
        onCustomAmountUIBackspaceClicked = {},
        onCoinTossClicked = {},
        onGameOverClicked = {},
        onDiceRollClicked = {},
        onDoublePointsClicked = {},
        onHalvePointsClicked = {},
        onCustomAmountClicked = {},
        onPointChangeDismissed = {},
        onPointChangeConfirmed = {},
        onPointAmountButtonClicked = {},
        onPointChangeOperationClicked = { _, _ -> },
    )
}
