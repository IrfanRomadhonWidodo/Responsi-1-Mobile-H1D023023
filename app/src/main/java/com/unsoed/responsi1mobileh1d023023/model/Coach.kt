//Coach.kt
package com.unsoed.responsi1mobileh1d023023.model

import com.google.gson.annotations.SerializedName

data class Coach(
    @SerializedName("id")
    val id: Int? = null,

    @SerializedName("name")
    val name: String? = null,

    @SerializedName("firstName")
    val firstName: String? = null,

    @SerializedName("lastName")
    val lastName: String? = null,

    @SerializedName("dateOfBirth")
    val dateOfBirth: String? = null,

    @SerializedName("nationality")
    val nationality: String? = null,

    @SerializedName("contract")
    val contract: Contract? = null
)

data class Contract(
    @SerializedName("start")
    val start: String? = null,

    @SerializedName("until")
    val until: String? = null
)