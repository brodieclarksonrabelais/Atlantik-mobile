package com.example.atlantik_mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.atlantik_mobile.ecrans.*
import com.example.atlantik_mobile.modele.Traversee
import com.example.atlantik_mobile.navigation.Destination

class MainActivity : ComponentActivity() { // Début bloc de la classe MainActivity
    override fun onCreate(savedInstanceState: Bundle?) { // Début bloc de la méthode onCreate
        super.onCreate(savedInstanceState)

        val listeTraversees = listOf(
            Traversee(1,2,3,"10/12/26-17h10", "11/12/26-13h20",0),
            Traversee(2,1,1,"9/12/26-17h10", "10/12/26-13h20",0)
        )

        setContent { // Début bloc de l'interface graphique (Compose)
            MaterialTheme { // Début bloc du thème général de l'application
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) { // Début bloc du conteneur principal (Surface)


                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = Destination.Accueil.route
                    ) { // Début bloc de configuration du graphe de navigation (routes)

                        composable(Destination.Accueil.route) { // Début bloc route : Écran d'accueil
                            EcranAccueil(
                                versListe = { navController.navigate(Destination.Liste.route) },
                                versAjout = { navController.navigate(Destination.Ajout.route) }
                            )
                        } // Fin bloc route : Écran d'accueil

                        composable(Destination.Liste.route) { // Début bloc route : Écran de la liste
                            EcranTraversees (
                                traversees = listeTraversees,
                                surClicTraversee = { traversee ->
                                    navController.navigate(Destination.Detail.creerRoute(traversee.reference))
                                },
                                retourAccueil = { navController.popBackStack() } // dépilement
                            )
                        } // Fin bloc route : Écran de la liste

                        composable(Destination.Detail.route) {// Début bloc route : Écran de détail

                                backStackEntry ->
                            val reference = backStackEntry.arguments?.getString("reference")
                            val produitTrouve = listeTraversees.find { it.reference == reference }

//                            EcranDetailProduit(
//                                produit = produitTrouve,
//                                retourListe = { navController.popBackStack() } // dépilement
//                            )
                        } // Fin bloc route : Écran de détail

//                        composable(Destination.Ajout.route) { // Début bloc route : Écran d'ajout
//                            EcranAjoutProduit(
//                                retourAccueil = { navController.popBackStack() } // dépilement
//                            )
//                        } // Fin bloc route : Écran d'ajout

                    } // Fin bloc du NavHost
                } // Fin bloc de la Surface
            } // Fin bloc du MaterialTheme
        } // Fin bloc setContent
    } // Fin bloc onCreate
} // Fin bloc MainActivity
