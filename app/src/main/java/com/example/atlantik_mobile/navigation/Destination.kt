package com.example.atlantik_mobile.navigation

// Le paramètre "route", String, représente l'URL/chemin de l'écran à atteindre
sealed class Destination(val route: String) {
    // Sous-classes-object déclarés dans le 'bloc' ({}) de Destination
    // => Pas d’autres objets (ou classes) de type Destination possible
    object Accueil : Destination("accueil") // route
    object Liste : Destination("liste")
    // route dynamique : attend un paramètre ({reference})
    object Detail : Destination("detail/{reference}") {
        // creerRoute: Fonction utilitaire propre à cette destination.
        // => permet de fabriquer proprement l'URL finale en remplaçant
        // "{reference}" par la vraie valeur (ex: "detail/P04").
        fun creerRoute(reference: Int) = "detail/$reference"
    }
    object Ajout : Destination("ajout")
    object Login : Destination("login")
}