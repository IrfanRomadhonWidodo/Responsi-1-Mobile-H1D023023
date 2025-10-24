//ApiService.kt
package com.unsoed.responsi1mobileh1d023023.network

import com.unsoed.responsi1mobileh1d023023.model.TeamResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("v4/teams/{id}")
    fun getTeamDetails(@Path("id") teamId: Int): Call<TeamResponse>
}