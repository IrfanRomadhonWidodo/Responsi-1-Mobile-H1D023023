//TeamSquadViewModel.kt
package com.unsoed.responsi1mobileh1d023023.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.unsoed.responsi1mobileh1d023023.model.Player
import com.unsoed.responsi1mobileh1d023023.network.ApiService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class TeamSquadViewModel : ViewModel() {
    private val _players = MutableLiveData<List<Player>?>()  // Ubah menjadi nullable
    val players: LiveData<List<Player>?> = _players      // Ubah menjadi nullable

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage

    fun loadSquadData(apiService: ApiService, teamId: Int) {
        _isLoading.value = true
        Log.d("TeamSquadViewModel", "Loading squad data for team ID: $teamId")

        apiService.getTeamDetails(teamId).enqueue(object : Callback<com.unsoed.responsi1mobileh1d023023.model.TeamResponse> {
            override fun onResponse(
                call: Call<com.unsoed.responsi1mobileh1d023023.model.TeamResponse>,
                response: Response<com.unsoed.responsi1mobileh1d023023.model.TeamResponse>
            ) {
                _isLoading.value = false
                Log.d("TeamSquadViewModel", "Response code: ${response.code()}")

                if (response.isSuccessful) {
                    val teamResponse = response.body()
                    Log.d("TeamSquadViewModel", "Response body: $teamResponse")

                    if (teamResponse?.squad != null) {
                        _players.value = teamResponse.squad  // Sekarang aman karena nullable
                    } else {
                        Log.e("TeamSquadViewModel", "Squad data is null")
                        _players.value = null
                        _errorMessage.value = "Squad data not found"
                    }
                } else {
                    Log.e("TeamSquadViewModel", "Error response: ${response.errorBody()?.string()}")
                    _errorMessage.value = "Error: ${response.code()}"
                }
            }

            override fun onFailure(call: Call<com.unsoed.responsi1mobileh1d023023.model.TeamResponse>, t: Throwable) {
                _isLoading.value = false
                Log.e("TeamSquadViewModel", "Failure: ${t.message}", t)
                _errorMessage.value = "Failure: ${t.message}"
            }
        })
    }
}