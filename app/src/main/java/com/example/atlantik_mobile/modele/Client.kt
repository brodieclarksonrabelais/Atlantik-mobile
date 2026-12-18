package com.example.atlantik_mobile.modele

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Client(
    @SerialName("NOCLIENT") val noClient: Int,
    @SerialName("NOM") val nom: String,
    @SerialName("PRENOM") val prenom: String,
    @SerialName("ADRESSE") val adresse: String,
    @SerialName("CODEPOSTAL") val codePostal: String,
    @SerialName("VILLE") val ville: String,
    @SerialName("TELEPHONEFIXE") val telephoneFixe: String? = null,
    @SerialName("TELEPHONEMOBILE") val telephoneMobile: String? = null,
    @SerialName("MEL") val mel: String,
    //@SerialName("MOTDEPASSE") val motDePasse: String
    ) {
}