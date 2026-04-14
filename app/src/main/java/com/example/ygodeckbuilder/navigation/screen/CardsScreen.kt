package com.example.ygodeckbuilder.navigation.screen

import androidx.navigation.NamedNavArgument
import androidx.navigation.NavType
import androidx.navigation.navArgument

sealed class CardsScreen(
    override val route: String,
) : Destination {

    data object CardCollection: CardsScreen(route = "cards")

    data class CardPrices(
        val cardId: Long,
    ) : CardsScreen(
        route = buildDynamicRoute(
            routeUniquePrefix = ROUTE_PREFIX,
            pathArguments = listOf(cardId.toString()),
        )
    ) {
        companion object {
            private const val ROUTE_PREFIX = "card_prices"

            const val CARD_ID_ARG = "card_id"

            val arguments: List<NamedNavArgument>
                get() = listOf(
                    navArgument(CARD_ID_ARG) { type = NavType.StringType }
                )

            private val DECK_PREVIEW_ROUTE = buildBaseRoute(
                routeUniquePrefix = ROUTE_PREFIX,
                pathArguments = arguments,
            )

            val route = DECK_PREVIEW_ROUTE
        }
    }

    data object PhotoPicker: CardsScreen(route = "photo_picker")

    data object SearchCard: CardsScreen(route = "search_card")
}
