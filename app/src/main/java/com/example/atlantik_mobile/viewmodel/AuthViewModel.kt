package com.example.atlantik_mobile.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.atlantik_mobile.modele.LoginRequest
import com.example.atlantik_mobile.modele.LoginResponse
import com.example.atlantik_mobile.modele.Client
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

class AuthViewModel : ViewModel() {

    // Client HTTP initialisé en lazy, idem ProduitViewModel
    private val httpClient by lazy {
        HttpClient(CIO) {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                })
            }
        }
    }

    var estConnecte by mutableStateOf(false) // estConnecte Boolean ! (retour via delegate !)
        private set
    var messageErreur by mutableStateOf<String?>(null) // messageErreur : String? (idem)
        private set
    var clientConnecte by mutableStateOf<Client?>(null) // …
        private set


    fun authentifier(identifiantSaisi: String, mdpSaisi: String) {
        viewModelScope.launch {
            try {
                val response: LoginResponse = httpClient.post("http://10.0.2.2:8080/login") {
                    contentType(ContentType.Application.Json)
                    setBody(LoginRequest(identifiantSaisi, mdpSaisi))
                }.body()

                if (response.success) {
                    estConnecte = true
                    clientConnecte = response.client
                    messageErreur = null
                } else {
                    estConnecte = false
                    messageErreur = response.message
                }
            } catch (e: Exception) {
                estConnecte = false
                messageErreur = "Erreur de connexion au serveur"
            }
        }
    }

    fun deconnecter() {
        estConnecte = false
        clientConnecte = null
    }
}
