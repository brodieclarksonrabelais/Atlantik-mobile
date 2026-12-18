package com.example.atlantik_mobile.modele

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Reservation(
    @SerialName("noreservation") val noReservation: Int = 0,
    @SerialName("datereservation") val dateReservation: String? = null,
    @SerialName("montanttotal") val montantTotal: Double = 0.0,
    @SerialName("paye") val paye: Int = 0,
    @SerialName("notraversee") val noTraversee: Int = 0,
    @SerialName("modereglement") val modeReglement: String? = null,
    @SerialName("noclient") val noClient: Int = 0,
    @SerialName("dateheuredepart") val dateHeureDepart: String? = null,
    @SerialName("portDepart") val portDepart: String? = null,
    @SerialName("portArrivee") val portArrivee: String? = null
)
