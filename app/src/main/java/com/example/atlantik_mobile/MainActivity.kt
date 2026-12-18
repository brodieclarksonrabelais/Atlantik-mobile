package com.example.atlantik_mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.atlantik_mobile.ecrans.*
import com.example.atlantik_mobile.navigation.Destination
import com.example.atlantik_mobile.viewmodel.AuthViewModel
import com.example.atlantik_mobile.viewmodel.ReservationViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val reservationViewModel: ReservationViewModel = viewModel()
                    val authViewModel: AuthViewModel = viewModel()

                    NavHost(
                        navController = navController,
                        startDestination = if (authViewModel.estConnecte) Destination.Accueil.route else Destination.Login.route
                    ) {

                        // Écran d'accueil
                        composable(Destination.Accueil.route) {
                            EcranAccueil(
                                versListe = { navController.navigate(Destination.Liste.route) },
                                versAjout = { navController.navigate(Destination.Ajout.route) },
                                surDeconnexion = {
                                    authViewModel.deconnecter() // Remet `estConnecte` à false
                                    navController.navigate(Destination.Login.route) { // retour login

                                        // Supprime l'historique NAVIGATION pour empêcher
                                        // de revenir en arrière avec le bouton physique du téléphone
                                        popUpTo(Destination.Accueil.route) { inclusive = true }
                                    }
                                }
                            )
                        }

                        // Écran de la liste des réservations
                        composable(Destination.Liste.route) {
                            EcranReservations(
                                viewModel = reservationViewModel,
                                surClicReservation = { reservation ->
                                    navController.navigate(Destination.Detail.creerRoute(reservation.noReservation))
                                },
                                retourAccueil = { navController.popBackStack() }
                            )
                        }

                        // Écran de détail d'une réservation
                        composable(Destination.Detail.route) { backStackEntry ->
                            val reference = backStackEntry.arguments?.getString("reference") ?: ""
                            EcranDetailReservation(
                                reservationId = reference,
                                viewModel = reservationViewModel,
                                retourListe = { navController.popBackStack() }
                            )
                        }
                        composable(Destination.Login.route) {
                            EcranLogin(
                                messageErreur = authViewModel.messageErreur,
                                onValider = { identifiant, motDePasse ->
                                    authViewModel.authentifier(identifiant, motDePasse)

                                    // Si la connexion réussit, on navigue vers l'accueil et
                                    // on nettoie l'historique du login
                                    if (authViewModel.estConnecte) {
                                        navController.navigate(Destination.Accueil.route) {
                                            popUpTo(Destination.Login.route) { inclusive = true }

                                        }
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}