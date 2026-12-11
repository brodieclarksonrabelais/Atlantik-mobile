package com.example.atlantik_mobile.ecrans

import androidx.compose.foundation.layout.Box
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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
fun EcranTraversees(
    viewModel: TraverseeViewModel,
    surClicTraversee: (Traversee) -> Unit,
    retourAccueil: () -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.chargerTraversees() // chargerProduits() -> public
    }

    val traversees by viewModel.traversees.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()


    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = retourAccueil) {
            Text(text = "Retour à l'accueil")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Liste des produits (API REST)", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))

        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(traversees) { traversee ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        onClick = { surClicTraversee(traversee) }
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = "Traversee n°${traversee.noTraversee} | Dates : ${traversee.dateheureDepart} - ${traversee.dateheureArrive}")
                        }
                    }
                }
            }
        }
    }
}