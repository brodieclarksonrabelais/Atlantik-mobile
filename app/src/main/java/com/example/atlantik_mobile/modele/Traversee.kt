package com.example.atlantik_mobile.modele

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Traversee(
    @SerialName("NOTRAVERSEE") val noTraversee: Int = 0,
    @SerialName("NOLIAISON") val noLiaison: Int = 0,
    @SerialName("NOBATEAU") val noBateau: Int = 0,
    @SerialName("DATEHEUREDEPART") val dateheureDepart: String = "",
    @SerialName("DATEHEUREARRIVEE") val dateheureArrive: String = "",
    @SerialName("CLOTUREEMBARQUEMENT") val clotureEmbarquement: Int? = null
)