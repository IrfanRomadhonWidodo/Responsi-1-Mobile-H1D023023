//HeadCoachViewModel.kt
package com.unsoed.responsi1mobileh1d023023.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.unsoed.responsi1mobileh1d023023.model.Coach
import com.unsoed.responsi1mobileh1d023023.network.ApiService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class HeadCoachViewModel : ViewModel() {
    private val _coach = MutableLiveData<Coach?>()  // Ubah menjadi nullable
    val coach: LiveData<Coach?> = _coach         // Ubah menjadi nullable

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage

    fun loadCoachData(apiService: ApiService, teamId: Int) {
        _isLoading.value = true
        Log.d("HeadCoachViewModel", "Loading coach data for team ID: $teamId")

        apiService.getTeamDetails(teamId).enqueue(object : Callback<com.unsoed.responsi1mobileh1d023023.model.TeamResponse> {
            override fun onResponse(
                call: Call<com.unsoed.responsi1mobileh1d023023.model.TeamResponse>,
                response: Response<com.unsoed.responsi1mobileh1d023023.model.TeamResponse>
            ) {
                _isLoading.value = false
                Log.d("HeadCoachViewModel", "Response code: ${response.code()}")

                if (response.isSuccessful) {
                    val teamResponse = response.body()
                    Log.d("HeadCoachViewModel", "Response body: $teamResponse")

                    if (teamResponse?.coach != null) {
                        _coach.value = teamResponse.coach  // Sekarang aman karena nullable
                    } else {
                        Log.e("HeadCoachViewModel", "Coach data is null")
                        _errorMessage.value = "Coach data not found"
                    }
                } else {
                    Log.e("HeadCoachViewModel", "Error response: ${response.errorBody()?.string()}")
                    _errorMessage.value = "Error: ${response.code()}"
                }
            }

            override fun onFailure(call: Call<com.unsoed.responsi1mobileh1d023023.model.TeamResponse>, t: Throwable) {
                _isLoading.value = false
                Log.e("HeadCoachViewModel", "Failure: ${t.message}", t)
                _errorMessage.value = "Failure: ${t.message}"
            }
        })
    }
}