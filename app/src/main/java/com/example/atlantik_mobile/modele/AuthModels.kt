package com.example.atlantik_mobile.modele

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(
    val identifiant: String,
    val motdepasse: String
)

@Serializable
data class LoginResponse(
    val success: Boolean,
    val message: String,
    val client: Client
)