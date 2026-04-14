package com.example.ygodeckbuilder.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.ygodeckbuilder.navigation.screen.CardsScreen
import com.example.ygodeckbuilder.navigation.screen.DecksScreen
import com.example.ygodeckbuilder.navigation.screen.DuelScreen
import com.example.ygodeckbuilder.navigation.screen.MatchesScreen
import com.example.ygodeckbuilder.navigation.screen.SettingsScreen
import com.example.ygodeckbuilder.ui.cards.cardcollection.CardCollectionScreen
import com.example.ygodeckbuilder.ui.cards.cardprices.CardPricesScreen
import com.example.ygodeckbuilder.ui.cards.photopicker.PhotoPickerScreen
import com.example.ygodeckbuilder.ui.cards.searchcard.SearchCardScreen
import com.example.ygodeckbuilder.ui.decks.addcards.AddCardsScreen
import com.example.ygodeckbuilder.ui.decks.deckcollection.DeckCollectionScreen
import com.example.ygodeckbuilder.ui.components.DeckPreviewScreen
import com.example.ygodeckbuilder.ui.decks.cardappearance.CardAppearanceScreen
import com.example.ygodeckbuilder.ui.duel.assistant.DuelAssistantScreen
import com.example.ygodeckbuilder.ui.duel.settings.DuelSettingsScreen
import com.example.ygodeckbuilder.ui.matches.creatematch.CreateMatchScreen
import com.example.ygodeckbuilder.ui.matches.matchhistory.MatchHistoryScreen
import com.example.ygodeckbuilder.ui.settings.appsettings.AppSettingsScreen
import com.example.ygodeckbuilder.ui.yugiohViewModel

@Composable
fun AppNavigation(
    navController: NavHostController,
    navigationManager: NavigationManager,
    innerPadding: PaddingValues,
    modifier: Modifier,
) {
    NavigationObserver(navController = navController, navigationManager = navigationManager)

    NavHost(
        navController = navController,
        startDestination = CardsScreen.CardCollection.route,
        modifier = modifier.padding(innerPadding)
    ) {
        composable(
            route = DecksScreen.DecksCollection.route,
        ) {
            DeckCollectionScreen(viewModel = yugiohViewModel())
        }

        composable(
            route = DecksScreen.DeckPreview.route,
            arguments = DecksScreen.DeckPreview.arguments,
        ) {
            DeckPreviewScreen(viewModel = yugiohViewModel())
        }

        composable(
            route = DecksScreen.AddCards.route,
            arguments = DecksScreen.AddCards.arguments,
        ) {
            AddCardsScreen(viewModel = yugiohViewModel())
        }

        composable(
            route = DecksScreen.CardAppearance.route,
            arguments = DecksScreen.CardAppearance.arguments,
        ) {
            CardAppearanceScreen(viewModel = yugiohViewModel())
        }

        composable(
            route = CardsScreen.CardCollection.route,
        ) {
            CardCollectionScreen(viewModel = yugiohViewModel())
        }

        composable(
            route = CardsScreen.CardPrices.route,
            arguments = CardsScreen.CardPrices.arguments,
        ) {
            CardPricesScreen(viewModel = yugiohViewModel())
        }

        composable(
            route = CardsScreen.PhotoPicker.route,
        ) {
            PhotoPickerScreen(viewModel = yugiohViewModel())
        }

        composable(
            route = CardsScreen.SearchCard.route,
        ) {
            SearchCardScreen(viewModel = yugiohViewModel())
        }

        composable(
            route = DuelScreen.DuelSettings.route,
        ) {
            DuelSettingsScreen(viewModel = yugiohViewModel())
        }

        composable(
            route = DuelScreen.DuelAssistant.route,
        ) {
            DuelAssistantScreen(viewModel = yugiohViewModel())
        }

        composable(
            route = SettingsScreen.AppSettings.route,
        ) {
            AppSettingsScreen(viewModel = yugiohViewModel())
        }

        composable(
            route = MatchesScreen.MatchHistory.route,
        ) {
            MatchHistoryScreen(viewModel = yugiohViewModel())
        }

        composable(
            route = MatchesScreen.CreateMatch.route,
        ) {
            CreateMatchScreen(viewModel = yugiohViewModel())
        }
    }
}
