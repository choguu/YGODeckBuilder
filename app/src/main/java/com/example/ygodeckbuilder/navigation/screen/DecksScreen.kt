package com.example.ygodeckbuilder.navigation.screen

import androidx.navigation.NamedNavArgument
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.ygodeckbuilder.deckinfo.entities.DeckType

sealed class DecksScreen(
    override val route: String,
) : Destination {

    data object DecksCollection: DecksScreen("decks_collection")

    data class AddCards(
        val deckId: Long,
        val deckType: DeckType,
        val maxCards: Int,
    ) : DecksScreen(
        route = buildDynamicRoute(
            routeUniquePrefix = ROUTE_PREFIX,
            pathArguments = listOf(deckId.toString(), deckType.name, maxCards.toString()),
        )
    ) {
        companion object {
            private const val ROUTE_PREFIX = "add_cards"

            const val DECK_ID_ARG = "deck_id"
            const val DECK_TYPE_ARG = "deck_type"
            const val MAX_CARDS_ARG = "max_cards"

            val arguments: List<NamedNavArgument>
                get() = listOf(
                    navArgument(DECK_ID_ARG) { type = NavType.StringType },
                    navArgument(DECK_TYPE_ARG) { type = NavType.StringType },
                    navArgument(MAX_CARDS_ARG) { type = NavType.StringType }
                )

            private val ADD_CARDS_ROUTE = buildBaseRoute(
                routeUniquePrefix = ROUTE_PREFIX,
                pathArguments = arguments,
            )

            val route = ADD_CARDS_ROUTE
        }
    }

    data class DeckPreview(
        val deckId: Long,
    ) : DecksScreen(
        route = buildDynamicRoute(
            routeUniquePrefix = ROUTE_PREFIX,
            pathArguments = listOf(deckId.toString()),
        )
    ) {
        companion object {
            private const val ROUTE_PREFIX = "deck_preview"

            const val DECK_ID_ARG = "deck_id"

            val arguments: List<NamedNavArgument>
                get() = listOf(
                    navArgument(DECK_ID_ARG) { type = NavType.StringType }
                )

            private val DECK_PREVIEW_ROUTE = buildBaseRoute(
                routeUniquePrefix = ROUTE_PREFIX,
                pathArguments = arguments,
            )

            val route = DECK_PREVIEW_ROUTE
        }
    }

    data class CardAppearance(
        val cardId: Long,
    ) : DecksScreen(
        route = buildDynamicRoute(
            routeUniquePrefix = ROUTE_PREFIX,
            pathArguments = listOf(cardId.toString()),
        )
    ) {
        companion object {
            private const val ROUTE_PREFIX = "card_appearance"

            const val CARD_ID_ARG = "card_id"

            val arguments: List<NamedNavArgument>
                get() = listOf(
                    navArgument(CARD_ID_ARG) { type = NavType.StringType }
                )

            private val CARD_APPEARANCE_ROUTE = buildBaseRoute(
                routeUniquePrefix = ROUTE_PREFIX,
                pathArguments = arguments,
            )

            val route = CARD_APPEARANCE_ROUTE
        }
    }
}
