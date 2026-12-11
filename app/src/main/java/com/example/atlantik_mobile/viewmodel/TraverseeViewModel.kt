package com.example.atlantik_mobile.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.atlantik_mobile.modele.Traversee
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

class TraverseeViewModel : ViewModel() {

    // client HTTP initialisé lors de sa première utilisation (lazy : évite blocage au lancement App)
    private val httpClient by lazy {
        HttpClient(CIO) { // création client Ktor Coroutine-based I/O
            install(ContentNegotiation) { // plugin pour gérer la sérialisation
                json(Json { // Active le module de sérialisation JSON pour Ktor
                    ignoreUnknownKeys = true // Ignore les champs inattendus reçus de l'API
                    isLenient = true // … pour tolérer un JSON légèrement mal formé
                })
            }
        }
    }

    private val _traversees = MutableStateFlow<List<Traversee>>(emptyList())
    // flux mutable encapsulant une liste de produits, initialement vide,
    // modifiable à l'intérieur du ViewModel (private)
    val traversees: StateFlow<List<Traversee>> = _traversees.asStateFlow()
    // Expose une version en lecture seule du flux de produits (_produit) (State pas MutableState !)
// pour que la Vue puisse l'observer sans pouvoir le modifier
    private val _isLoading = MutableStateFlow(true)
    // un flux mutable privé : état de chargement (vrai par défaut au démarrage)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    // Expose une version en lecture seule de l'état de chargement (State pas MutableState !)
    // pour que la Vue sache s'il faut afficher un indicateur de progression (Spinner)

    init { // Bloc exécuté à la création du ViewModel (cf. Kotlin, constructeurs)
        chargerTraversees()
    }

    fun chargerTraversees() { // nota bene : fonction public (accessible depuis la vue)
        viewModelScope.launch {

            // Lance une coroutine liée au cycle de vie du ViewModel

            // (annulée automatiquement s'il est détruit)
            _isLoading.value = true // chargement en cours = vrai
            try {
                // Appel HTTP GET vers API et convertit JSON reçu en liste d'objets Produit
                val resultat: List<Traversee> = httpClient.get("http://10.0.2.2:8080/traversees").body()

                _traversees.value = resultat // MAJ liste des produits -> notifiera la Vue ! ! !
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false  // Désactive l'indicateur de chargement dans tous les cas
            }
        }
    }
    // Méthode appelée par le système pour nettoyer les ressources du client réseau quand le ViewModel est détruit
    override fun onCleared() { // appelée par le système avant que le ViewModel ne soit détruit
        super.onCleared() // Appel méthode de la classe parente pour respecter le cycle de vie Android
        httpClient.close()  // Ferme le client HTTP pour éviter les fuites de ressources
    }

    // 1. Un état privé et un StateFlow public pour un seul produit (nullable au départ si le chargement est en cours)
    private val _traverseeDetail = MutableStateFlow<Traversee?>(null)
    val traverseeDetail: StateFlow<Traversee?> = _traverseeDetail.asStateFlow()

    // 2. Un état de chargement spécifique pour l'écran de détail (optionnel mais propre)
    private val _isLoadingDetail = MutableStateFlow(true)
    val isLoadingDetail: StateFlow<Boolean> = _isLoadingDetail.asStateFlow()

    // 3. La fonction pour charger un produit par son ID
    fun chargerTraverseeDetail(id: String) {
        viewModelScope.launch {
            _isLoadingDetail.value = true
            try {
                // Appel API vers http://10.0.2.2:8080/traversees/{id}
                val resultat: Traversee = httpClient.get("http://10.0.2.2:8080/traversees/$id").body()
                _traverseeDetail.value = resultat
            } catch (e: Exception) {
                e.printStackTrace()
                _traverseeDetail.value = null // En cas d'erreur, pas de produit
            } finally {
                _isLoadingDetail.value = false
            }
        }
    }


}
