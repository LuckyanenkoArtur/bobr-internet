package com.lukyanenko.bobrinternet

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.lukyanenko.bobrinternet.models.Connection

@Composable
fun ConnectionCard(
    connection: Connection,
    onDeleteClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {

            Text("Plan: ${connection.plan.name}", style = MaterialTheme.typography.titleMedium)
            Text("Speed: ${connection.plan.speed}")
            Text("User: ${connection.userName}")
            Text("Address: ${connection.address}")

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onDeleteClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                )
            ) {
                Text("Remove")
            }
        }
    }
}