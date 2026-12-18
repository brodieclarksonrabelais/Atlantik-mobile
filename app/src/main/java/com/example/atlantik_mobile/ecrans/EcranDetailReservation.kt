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
import com.example.atlantik_mobile.viewmodel.ReservationViewModel

@Composable
fun EcranDetailReservation(
    reservationId: String, // Récupéré de la navigation pour identifier la réservation
    viewModel: ReservationViewModel,
    retourListe: () -> Unit
) {
    // Charge la réservati  on dès que l'écran apparaît (ou si l'id change)
    LaunchedEffect(reservationId) {
        viewModel.chargerReservationDetail(reservationId)
    }

    val reservation by viewModel.reservationDetail.collectAsState()
    val isLoading by viewModel.isLoadingDetail.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Détail de la réservation", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        // Copie locale : permet le smart cast sans utiliser !!
        val r = reservation
        when {
            isLoading -> CircularProgressIndicator()
            r != null -> {
                Text(text = "Réservation n°${r.noReservation}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Traversée n°${r.noTraversee}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Client n°${r.noClient}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Date de réservation : ${r.dateReservation}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Montant total : ${"%.2f".format(r.montantTotal)} €", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Payée : ${if (r.paye == 1) "Oui" else "Non"}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Mode de règlement : ${r.modeReglement ?: "Non renseigné"}", style = MaterialTheme.typography.bodyLarge)
            }
            else -> Text(text = "Aucune réservation trouvée ou erreur de chargement.")
        }

        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = retourListe) {
            Text(text = "Retour à la liste")
        }
    }
}
