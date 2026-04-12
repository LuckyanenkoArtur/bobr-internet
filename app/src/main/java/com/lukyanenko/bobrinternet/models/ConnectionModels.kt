package com.lukyanenko.bobrinternet.models

data class ConnectionPlan(
    val id: Int,
    val name: String,
    val speed: String,
    val price: String
)

data class Connection(
    val id: Int,
    val plan: ConnectionPlan,
    val userName: String,
    val address: String
)
