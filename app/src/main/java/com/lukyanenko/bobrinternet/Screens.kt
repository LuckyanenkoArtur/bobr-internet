package com.lukyanenko.bobrinternet

sealed class Screens (val route: String) {
    object ConnectionsScreen: Screens(route = "connections_screen")
    object AddConnectionScreen: Screens(route = "add_connection_screen")
    object SettingsScreen: Screens(route = "settings_screen")
}