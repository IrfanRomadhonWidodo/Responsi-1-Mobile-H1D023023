//SquadResponse.kt
package com.unsoed.responsi1mobileh1d023023.model

import com.google.gson.annotations.SerializedName

data class SquadResponse(
    @SerializedName("squad")
    val squad: List<Player>? = null
)