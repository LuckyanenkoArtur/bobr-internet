package com.lukyanenko.bobrinternet

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.lukyanenko.bobrinternet.ui.components.ColorButton

@Composable
fun SettingsScreen(viewModel: MainViewModel) {

    var showDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text("Settings", style = MaterialTheme.typography.titleLarge)

        // --- Background Color ---
        Text("Background Color")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ColorButton(Color.White) { viewModel.backgroundColor.value = Color.White }
            ColorButton(Color.LightGray) { viewModel.backgroundColor.value = Color.LightGray }
            ColorButton(Color(0xFFADD8E6)) { viewModel.backgroundColor.value = Color(0xFFADD8E6) }
        }

        // --- Text Color ---
        Text("Text Color")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ColorButton(Color.Black) { viewModel.textColor.value = Color.Black }
            ColorButton(Color.DarkGray) { viewModel.textColor.value = Color.DarkGray }
            ColorButton(Color.Blue) { viewModel.textColor.value = Color.Blue }
        }

        // --- Total Connections ---
        Text("Total connections: ${viewModel.connections.size}")

        // --- Clear Data ---
        Button(
            onClick = { showDialog = true },
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.error
            )
        ) {
            Text("Delete All Data")
        }

        // --- App Info ---
        Spacer(modifier = Modifier.height(16.dp))

        Text("Demo ISP Application")
        Text("Version: Beta")

        // --- Confirmation Dialog ---
        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text("Delete All Data") },
                text = { Text("Are you sure you want to delete all connections?") },
                confirmButton = {
                    TextButton(
                        onClick = {
                            viewModel.clearAllConnections()
                            showDialog = false
                        }
                    ) {
                        Text("Delete")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = { showDialog = false }
                    ) {
                        Text("Cancel")
                    }
                }
            )
        }
    }
}