package com.example.ygodeckbuilder.ui.duel.settings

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.ui.cards.components.CARD_ASPECT_RATIO
import com.example.ygodeckbuilder.ui.duel.DuelAssistantTheme
import com.example.ygodeckbuilder.ui.duel.assistant.components.EdgyText
import com.example.ygodeckbuilder.ui.extensions.noRippleClickable
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray425
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray450
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray550
import com.example.ygodeckbuilder.ui.theme.typography.MatrixBook

@Composable
fun DuelSettingsScreen(viewModel: DuelSettingsViewModel) {
    val viewState = viewModel.vmState

    DuelSettingsContent(
        startingLifePoints = viewState.startingLifePoints,
        duelAssistantTheme = viewState.duelAssistantTheme,
        onLifePointsOptionClicked = viewModel::onLifePointsOptionClicked,
        onThemeOptionClicked = viewModel::onThemeOptionClicked,
        onStartDuelClicked = viewModel::onStartDuelClicked,
    )

    BackHandler {
        viewModel.onBackButtonClicked()
    }
}

@Composable
private fun DuelSettingsContent(
    startingLifePoints: StartingLifePoints,
    duelAssistantTheme: DuelAssistantTheme,
    onLifePointsOptionClicked: (StartingLifePoints) -> Unit,
    onThemeOptionClicked: (DuelAssistantTheme) -> Unit,
    onStartDuelClicked: () -> Unit,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            50.dp,
            alignment = Alignment.CenterVertically
        ),
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Button(
            onClick = onStartDuelClicked,
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors().copy(containerColor = NeutralsGray450),
            modifier = Modifier
                .width(200.dp)
                .height(100.dp),
        ) {
            Text(
                text = stringResource(R.string.duel_settings_start_duel_cta),
                color = Color.White,
                fontFamily = MatrixBook,
                fontWeight = FontWeight.Bold,
                fontSize = 38.sp,
                textAlign = TextAlign.Center,
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = stringResource(R.string.duel_settings_starting_points_label),
                fontFamily = MatrixBook,
                fontSize = 32.sp,
                textAlign = TextAlign.Center,
            )

            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                StartingLifePoints.entries.forEach { points ->
                    Box(
                        modifier = Modifier
                            .clickable(onClick = { onLifePointsOptionClicked(points) })
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (points == startingLifePoints) NeutralsGray425 else NeutralsGray550)
                            .padding(22.dp)
                    ) {
                        EdgyText(
                            text = "${points.amount}",
                            color = Color.White,
                            strokeWidth = 6f,
                            fontSize = 38.sp,
                            modifier = Modifier
                                .align(Alignment.Center)
                                .alpha(if (points == startingLifePoints) 1f else 0.6f),
                        )
                    }
                }
            }
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = stringResource(R.string.duel_settings_theme_label),
                fontFamily = MatrixBook,
                fontSize = 32.sp,
                textAlign = TextAlign.Center,
            )

            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                DuelAssistantTheme.entries.forEach { theme ->
                    Image(
                        painter = painterResource(id = theme.fullCardRes),
                        contentDescription = null,
                        modifier = Modifier
                            .width((CARD_ASPECT_RATIO * 160).dp)
                            .height(160.dp)
                            .clip(
                                RoundedCornerShape(12.dp)
                            )
                            .background(if (theme == duelAssistantTheme) NeutralsGray425 else NeutralsGray550)
                            .padding(10.dp)
                            .clip(
                                RoundedCornerShape(12.dp)
                            )
                            .clickable(onClick = { onThemeOptionClicked(theme) })
                            .alpha(if (theme == duelAssistantTheme) 1f else 0.6f)
                    )
                }
            }
        }
    }
}
