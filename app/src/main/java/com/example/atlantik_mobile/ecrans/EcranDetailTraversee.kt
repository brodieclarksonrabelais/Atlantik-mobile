package com.example.atlantik_mobile.ecrans

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.atlantik_mobile.modele.Traversee
import com.example.atlantik_mobile.viewmodel.TraverseeViewModel

@Composable
fun EcranDetailTraversee(
    traverseeId: String, // Récupéré de la navigation pour identifier le produit
    viewModel: TraverseeViewModel, // Le ViewModel pour effectuer l'appel API
    retourListe: () -> Unit
) {
    // Déclenche le chargement unique du produit par son ID dès que l'écran apparaît
    LaunchedEffect(traverseeId) {
        viewModel.chargerTraverseeDetail(traverseeId)
    }

    // Observe les états du ViewModel
    val traversee by viewModel.traverseeDetail.collectAsState()

    // by et collectAsState -> retour d’un Produit?
    val isLoading by viewModel.isLoadingDetail.collectAsState()
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Détail de la traversee", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        when {
            isLoading -> {
                // Indicateur de chargement (Spinner)
                CircularProgressIndicator()
            }
            traversee != null -> {
                Text(text = "Traversée n°${traversee!!.noTraversee}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Bateau n°${traversee!!.noBateau}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Liaison n°${traversee!!.noLiaison}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Date de départ : ${traversee!!.dateheureDepart}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Date d'arrivé : ${traversee!!.dateheureArrive }", style = MaterialTheme.typography.bodyLarge)
            }
            else -> {
                Text(text = "Aucun produit trouvé ou erreur de chargement.")
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = retourListe) {
            Text(text = "Retour à la liste")
        }
    }
}
