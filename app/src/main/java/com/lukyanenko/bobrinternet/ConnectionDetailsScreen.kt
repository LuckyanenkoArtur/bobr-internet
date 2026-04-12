package com.lukyanenko.bobrinternet

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.lukyanenko.bobrinternet.models.Connection
import com.lukyanenko.bobrinternet.models.ConnectionPlan

@Composable
fun ConnectionDetailsScreen(
    navController: NavController,
    viewModel: MainViewModel,
    plan: ConnectionPlan
) {
    var name by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text("Plan: ${plan.name} (${plan.speed})")

        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Your Name") }
        )

        TextField(
            value = address,
            onValueChange = { address = it },
            label = { Text("Address") }
        )

        Button(
            onClick = {
                val connection = Connection(
                    id = viewModel.connections.size + 1,
                    plan = plan,
                    userName = name,
                    address = address
                )

                viewModel.addConnection(connection)

                navController.navigate(Screens.ConnectionsScreen.route) {
                    popUpTo(Screens.ConnectionsScreen.route) { inclusive = true }
                }
            }
        ) {
            Text("Confirm Connection")
        }
    }
}