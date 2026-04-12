package com.lukyanenko.bobrinternet

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ConnectionsScreen(viewModel: MainViewModel) {

    if (viewModel.connections.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("No connections yet")
        }
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            viewModel.connections.forEach { connection ->
                Column {
                    Text("Plan: ${connection.plan.name}")
                    Text("User: ${connection.userName}")
                    Text("Address: ${connection.address}")
                }
            }
        }
    }
}