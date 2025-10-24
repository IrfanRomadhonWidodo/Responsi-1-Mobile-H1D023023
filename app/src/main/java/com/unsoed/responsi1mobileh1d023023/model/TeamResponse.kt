//TeamResponse.kt
package com.unsoed.responsi1mobileh1d023023.model

import com.google.gson.annotations.SerializedName

data class TeamResponse(
    @SerializedName("coach")
    val coach: Coach? = null,

    @SerializedName("squad")
    val squad: List<Player>? = null
)