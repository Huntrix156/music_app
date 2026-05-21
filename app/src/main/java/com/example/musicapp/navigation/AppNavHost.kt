package com.example.musicapp.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.musicapp.data.viewmodel.AccessibilityViewModel
import com.example.musicapp.ui.theme.Screens.Accessibilitycomponents.Accessibility.AccessibilitySettingsScreen
import com.example.musicapp.ui.theme.Screens.Home.screen.HomeScreen
import com.example.musicapp.ui.theme.Screens.Home.screen.LibraryScreen


@Composable
fun AppNavHost(
    navController: NavHostController  = rememberNavController(),
    startDestination: String = ROUTE_HOME_SCREEN
){
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {

        composable(ROUTE_LIBRARY){ LibraryScreen(navController) }


    composable(ROUTE_HOME_SCREEN){ HomeScreen(navController) }

    composable(ROUTE_ACCESSIBILITY) {
        val accessibilityViewModel: AccessibilityViewModel = viewModel()

        AccessibilitySettingsScreen(
            viewModel= accessibilityViewModel,
        ) }
}


}