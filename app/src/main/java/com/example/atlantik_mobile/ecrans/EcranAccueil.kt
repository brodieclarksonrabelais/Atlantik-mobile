package com.example.atlantik_mobile.ecrans

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun EcranAccueil(versListe: () -> Unit, versAjout: () -> Unit, surDeconnexion: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Bienvenue sur Atlantik", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(24.dp))
        OutlinedButton(
            onClick = surDeconnexion,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error)
        ) {
            Text(text = "Se déconnecter")
        }
        Button(onClick = versListe, modifier = Modifier.fillMaxWidth()) {
            Text(text = "Voir la liste des réservations")
        }
        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = versAjout, modifier = Modifier.fillMaxWidth()) {
            Text(text = "Réserver une traversée")
        }
    }
}