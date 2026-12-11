package com.example.atlantik_mobile.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.atlantik_mobile.modele.Reservation
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

class ReservationViewModel : ViewModel() {

    private val urlApi = "http://10.0.2.2:8080/reservations"

    // client HTTP initialisé lors de sa première utilisation (lazy : évite blocage au lancement App)
    private val httpClient by lazy {
        HttpClient(CIO) {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true   // Ignore les champs inattendus reçus de l'API
                    isLenient = true           // Tolère les nombres envoyés entre guillemets par PHP
                    coerceInputValues = true   // Un null reçu sur un champ non nullable prend la valeur par défaut
                })
            }
        }
    }

    // ----- Liste des réservations -----
    private val _reservations = MutableStateFlow<List<Reservation>>(emptyList())
    val reservations: StateFlow<List<Reservation>> = _reservations.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        chargerReservations()
    }

    fun chargerReservations() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val resultat: List<Reservation> = httpClient.get(urlApi).body()
                _reservations.value = resultat
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    // ----- Détail d'une réservation -----
    private val _reservationDetail = MutableStateFlow<Reservation?>(null)
    val reservationDetail: StateFlow<Reservation?> = _reservationDetail.asStateFlow()

    private val _isLoadingDetail = MutableStateFlow(true)
    val isLoadingDetail: StateFlow<Boolean> = _isLoadingDetail.asStateFlow()

    fun chargerReservationDetail(id: String) {
        viewModelScope.launch {
            _isLoadingDetail.value = true
            _reservationDetail.value = null // évite d'afficher la réservation précédente
            try {
                val resultat: Reservation = httpClient.get("$urlApi/$id").body()
                _reservationDetail.value = resultat
            } catch (e: Exception) {
                e.printStackTrace()
                _reservationDetail.value = null
            } finally {
                _isLoadingDetail.value = false
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        httpClient.close()
    }
}
