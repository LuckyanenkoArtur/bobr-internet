package com.lukyanenko.bobrinternet
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

import androidx.navigation.compose.rememberNavController

@Composable
fun MainScreen() {

    val navController = rememberNavController()
    val viewModel: MainViewModel = viewModel()

    Scaffold(
        containerColor = viewModel.backgroundColor.value,
        contentColor = viewModel.textColor.value,

        topBar = {
            Logo(
                text = "Bobr Internet",
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
            )
        },

        bottomBar = {
            BottomAppBar {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    IconButton(onClick = {
                        navController.navigate(Screens.ConnectionsScreen.route) {
                            launchSingleTop = true
                        }
                    }) {
                        Icon(Icons.Default.Share, contentDescription = "Connections")
                    }

                    IconButton(onClick = {
                        navController.navigate(Screens.AddConnectionScreen.route) {
                            launchSingleTop = true
                        }
                    }) {
                        Icon(Icons.Default.Add, contentDescription = "Home")
                    }

                    IconButton(onClick = {
                        navController.navigate(Screens.SettingsScreen.route) {
                            launchSingleTop = true
                        }
                    }) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
                    }
                }
            }
        }

    ) { padding ->

        Navigation(
            navController = navController,
            padding = padding,
            viewModel = viewModel
        )
    }
}


@Composable
fun Logo(
    text: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .background(Color(0xFFADD8E6)) // light blue
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            imageVector = Icons.Default.Build, // "internet" icon
            contentDescription = "Internet",
            modifier = Modifier.size(20.dp)
        )

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}