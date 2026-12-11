package com.example.atlantik_mobile.modele

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// Correspond aux colonnes de la table "reservation" (renvoyées en majuscules par l'API)
@Serializable
data class Reservation(
    @SerialName("NORESERVATION") val noReservation: Int = 0,
    @SerialName("NOTRAVERSEE") val noTraversee: Int = 0,
    @SerialName("NOCLIENT") val noClient: Int = 0,
    @SerialName("DATEHEURE") val dateHeure: String = "",
    @SerialName("MONTANTTOTAL") val montantTotal: Double = 0.0,
    @SerialName("PAYE") val paye: Int = 0, // 1 = payée, 0 = non payée
    @SerialName("MODEREGLEMENT") val modeReglement: String? = null
)
