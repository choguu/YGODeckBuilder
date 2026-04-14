package com.example.ygodeckbuilder.ui.components

import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.navigation.screen.CardsScreen
import com.example.ygodeckbuilder.navigation.screen.DecksScreen
import com.example.ygodeckbuilder.navigation.screen.Destination
import com.example.ygodeckbuilder.navigation.screen.DuelScreen
import com.example.ygodeckbuilder.navigation.screen.MatchesScreen
import com.example.ygodeckbuilder.ui.theme.YugiohTheme
import com.example.ygodeckbuilder.ui.theme.colors.OverlaysWhiteOp30
import com.example.ygodeckbuilder.ui.theme.colors.OverlaysWhiteOp70

@Composable
fun BottomNavigationBar(
    navController: NavHostController,
    currentDestination: String?,
    bottomNavDestinations: List<Destination>,
) {
    BottomNavigation(
        backgroundColor = Color.Transparent,
        modifier = Modifier
            .navigationBarsPadding()
            .padding(top = 10.dp)
            .drawBehind {
                val strokeWidth = 2.dp.toPx()
                val y = strokeWidth / 2 - 28f
                drawLine(
                    color = OverlaysWhiteOp30,
                    start = Offset(0f, y),
                    end = Offset(size.width, y),
                    strokeWidth = strokeWidth
                )
            },
    ) {
        bottomNavDestinations.forEach { destination ->
            val selected = currentDestination == destination.route
            val color = if (selected) Color.White else OverlaysWhiteOp70
            BottomNavigationItem(
                icon = {
                    destination.getBottomNavBarIconResource(selected = selected)?.let { iconRes ->
                        Icon(
                            painterResource(id = iconRes),
                            contentDescription = null,
                            tint = color,
                            modifier = Modifier
                                .size(40.dp)
                                .padding(bottom = 10.dp),
                        )
                    }
                },
                label = {
                    destination.getBottomNavBarLabel()?.let { labelRes ->
                        Text(
                            text = stringResource(id = labelRes).uppercase(),
                            color = color,
                            style = YugiohTheme.typography.sb16,
                            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
                        )
                    }
                },
                selected = selected,
                onClick = {
                    if (!selected) {
                        navController.navigate(destination.route) {
                            launchSingleTop = true
                            restoreState = true
                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                        }
                    }
                }
            )
        }
    }
}

fun Destination.getBottomNavBarIconResource(selected: Boolean) = when (this) {
    CardsScreen.CardCollection -> R.drawable.ic_cards
    DecksScreen.DecksCollection -> R.drawable.ic_deck
    MatchesScreen.MatchHistory -> R.drawable.ic_matches
    DuelScreen.DuelSettings -> R.drawable.ic_duel

    else -> null
}

fun Destination.getBottomNavBarLabel() = when (this) {
    CardsScreen.CardCollection -> R.string.cards_label
    DecksScreen.DecksCollection -> R.string.decks_label
    MatchesScreen.MatchHistory -> R.string.matches_label
    DuelScreen.DuelSettings -> R.string.duel_label

    else -> null
}
