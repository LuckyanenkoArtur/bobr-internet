package com.lukyanenko.bobrinternet

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun Navigation(navController: NavHostController, padding: PaddingValues) {
    NavHost(
        navController = navController,
        startDestination = Screens.ConnectionsScreen.route,
        modifier = Modifier.padding(padding)
    ) {

        composable(route = Screens.ConnectionsScreen.route) {
            ConnectionsScreen()
        }

        composable(route = Screens.AddConnectionScreen.route) {
            AddConnectionScreenScreen()
        }

        composable(route = Screens.SettingsScreen.route) {
            SettingsScreen()
        }
    }
}