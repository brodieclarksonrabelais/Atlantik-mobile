package com.example.atlantik_mobile.ecrans

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.atlantik_mobile.modele.Traversee

@Composable
fun EcranTraversees(
    traversees: List<Traversee>,
    surClicTraversee: (Traversee) -> Unit,
    retourAccueil: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = retourAccueil) {
            Text(text = "Retour à l'accueil")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Liste des produits", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(traversees) { traversee ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    onClick = { surClicTraversee(traversee) }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        //Text(text = traversee.libelle, style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "Traversee n°${traversee.noTraversee} € | Dates : ${traversee.dateheureDepart} - ${traversee.dateheureArrive}")
                    }
                }
            }
        }
    }
}