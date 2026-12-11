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

                    NavHost(
                        navController = navController,
                        startDestination = Destination.Accueil.route
                    ) {
                        // Écran d'accueil
                        composable(Destination.Accueil.route) {
                            EcranAccueil(
                                versListe = { navController.navigate(Destination.Liste.route) },
                                versAjout = { navController.navigate(Destination.Ajout.route) }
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

                        // Écran d'ajout (à réactiver quand EcranAjoutReservation existera)
                        // composable(Destination.Ajout.route) {
                        //     EcranAjoutReservation(
                        //         retourAccueil = { navController.popBackStack() }
                        //     )
                        // }
                    }
                }
            }
        }
    }
}