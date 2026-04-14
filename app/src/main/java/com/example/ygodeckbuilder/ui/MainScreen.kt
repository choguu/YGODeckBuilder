package com.example.ygodeckbuilder.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.navigation.AppNavigation
import com.example.ygodeckbuilder.navigation.NavigationManager
import com.example.ygodeckbuilder.navigation.screen.CardsScreen
import com.example.ygodeckbuilder.navigation.screen.DecksScreen
import com.example.ygodeckbuilder.navigation.screen.DuelScreen
import com.example.ygodeckbuilder.navigation.screen.MatchesScreen
import com.example.ygodeckbuilder.ui.components.BottomNavigationBar
import com.example.ygodeckbuilder.ui.extensions.noRippleClickable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    viewModel: MainScreenViewModel,
    navigationManager: NavigationManager,
    navController: NavHostController = rememberNavController()
) {
    val currentDestination = navController.currentBackStackEntryAsState().value?.destination?.route

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            AnimatedVisibility(
                visible = currentDestination in bottomNavDestinations.map { it.route },
                enter = expandVertically(),
                exit = shrinkVertically(),
            ) {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(Color.Black),
                    title = {
                        Image(
                            painter = painterResource(id = R.drawable.yu_gi_oh_logo_2001),
                            contentDescription = null,
                            modifier = Modifier
                                .height(90.dp)
                                .padding(8.dp),
                        )
                    },
                    actions = {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_settings),
                            contentDescription = null,
                            modifier = Modifier
                                .padding(8.dp)
                                .noRippleClickable(onClick = viewModel::onSettingsIconClicked),
                        )
                    }
                )
            }
        },
        bottomBar = {
            AnimatedVisibility(
                visible = currentDestination in bottomNavDestinations.map { it.route },
                enter = expandVertically(),
                exit = shrinkVertically(),
            ) {
                BottomNavigationBar(
                    navController = navController,
                    currentDestination = currentDestination,
                    bottomNavDestinations = bottomNavDestinations
                )
            }
        },
    ) { innerPadding ->
        AppNavigation(
            navigationManager = navigationManager,
            navController = navController,
            innerPadding = innerPadding,
            modifier = Modifier.fillMaxSize(),
        )
    }
}

val bottomNavDestinations = listOf(
    CardsScreen.CardCollection,
    DecksScreen.DecksCollection,
    MatchesScreen.MatchHistory,
    DuelScreen.DuelSettings,
)