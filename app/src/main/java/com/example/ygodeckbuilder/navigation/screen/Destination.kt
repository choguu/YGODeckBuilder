package com.example.ygodeckbuilder.navigation.screen

import androidx.navigation.NamedNavArgument

sealed interface Destination {
    val route: String
}

fun buildBaseRoute(
    routeUniquePrefix: String,
    pathArguments: List<NamedNavArgument>,
): String {
    return buildDynamicRoute(
        routeUniquePrefix = routeUniquePrefix,
        pathArguments = pathArguments.map { "{${it.name}}" },
    )
}

fun buildDynamicRoute(
    routeUniquePrefix: String,
    pathArguments: List<String>,
): String {
    return buildString {
        append(routeUniquePrefix)
        pathArguments.forEach { pathArgument ->
            append("/$pathArgument")
        }
    }
}
