//Player.kt
package com.unsoed.responsi1mobileh1d023023.model

import com.google.gson.annotations.SerializedName

data class Player(
    @SerializedName("id")
    val id: Int? = null,

    @SerializedName("name")
    val name: String? = null,

    @SerializedName("position")
    val position: String? = null,

    @SerializedName("dateOfBirth")
    val dateOfBirth: String? = null,

    @SerializedName("nationality")
    val nationality: String? = null,

    @SerializedName("countryOfBirth")
    val countryOfBirth: String? = null
)