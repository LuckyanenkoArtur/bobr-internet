package com.lukyanenko.bobrinternet

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.lukyanenko.bobrinternet.models.Connection

@Composable
fun ConnectionsScreen(viewModel: MainViewModel) {

    var selectedConnection by remember { mutableStateOf<Connection?>(null) }

    Box(modifier = Modifier.fillMaxSize()) {

        if (viewModel.connections.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No connections yet")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(viewModel.connections) { connection ->
                    ConnectionCard(
                        connection = connection,
                        onDeleteClick = {
                            selectedConnection = connection
                        }
                    )
                }
            }
        }

        // Confirmation Dialog
        if (selectedConnection != null) {
            AlertDialog(
                onDismissRequest = { selectedConnection = null },
                title = { Text("Delete Connection") },
                text = { Text("Are you sure you want to remove this connection?") },
                confirmButton = {
                    TextButton(
                        onClick = {
                            viewModel.removeConnection(selectedConnection!!)
                            selectedConnection = null
                        }
                    ) {
                        Text("Delete")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = { selectedConnection = null }
                    ) {
                        Text("Cancel")
                    }
                }
            )
        }
    }
}