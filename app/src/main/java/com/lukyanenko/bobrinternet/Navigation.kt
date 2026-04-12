package com.lukyanenko.bobrinternet

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun Navigation(navController: NavHostController, padding: PaddingValues, viewModel: MainViewModel) {
    NavHost(
        navController = navController,
        startDestination = Screens.ConnectionsScreen.route,
        modifier = Modifier.padding(padding)
    ) {

        composable(route = Screens.ConnectionsScreen.route) {
            ConnectionsScreen(viewModel)
        }

        composable(route = Screens.AddConnectionScreen.route) {
            AddConnectionScreenScreen(navController, viewModel)
        }

        composable(
            route = "connection_details/{planId}"
        ) { backStackEntry ->

            val planId = backStackEntry.arguments?.getString("planId")?.toIntOrNull()
            val plan = viewModel.getPlanById(planId ?: -1)

            if (plan != null) {
                ConnectionDetailsScreen(
                    navController = navController,
                    viewModel = viewModel,
                    plan = plan
                )
            }
        }

        composable(route = Screens.SettingsScreen.route) {
            SettingsScreen(viewModel)
        }
    }
}