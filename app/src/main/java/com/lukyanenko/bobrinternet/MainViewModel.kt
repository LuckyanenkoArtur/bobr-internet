package com.lukyanenko.bobrinternet

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.lukyanenko.bobrinternet.models.Connection
import com.lukyanenko.bobrinternet.models.ConnectionPlan

import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color

class MainViewModel : ViewModel() {

    val plans = listOf(
        ConnectionPlan(1, "Basic", "100 Mbps", "10€"),
        ConnectionPlan(2, "Pro", "500 Mbps", "25€"),
        ConnectionPlan(3, "Ultra", "1 Gbps", "50€")
    )

    val connections = mutableStateListOf<Connection>()

    // Theme settings
    var backgroundColor = mutableStateOf(Color.White)
    var textColor = mutableStateOf(Color.Black)

    fun addConnection(connection: Connection) {
        connections.add(connection)
    }

    fun removeConnection(connection: Connection) {
        connections.remove(connection)
    }

    fun clearAllConnections() {
        connections.clear()
    }

    fun getPlanById(id: Int): ConnectionPlan? {
        return plans.find { it.id == id }
    }
}