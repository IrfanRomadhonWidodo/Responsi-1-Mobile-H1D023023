//HeadCoachActivity.kt
package com.unsoed.responsi1mobileh1d023023

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.unsoed.responsi1mobileh1d023023.databinding.ActivityHeadCoachBinding
import com.unsoed.responsi1mobileh1d023023.network.RetrofitClient
import com.unsoed.responsi1mobileh1d023023.viewmodel.HeadCoachViewModel

class HeadCoachActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHeadCoachBinding
    private val viewModel: HeadCoachViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityHeadCoachBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initObservers()
        initListener()

        // Load coach data dengan ID tim yang benar
        viewModel.loadCoachData(RetrofitClient.instance, SEVILLA_TEAM_ID)
    }

    private fun initObservers() {
        viewModel.coach.observe(this) { coach ->
            Log.d("HeadCoachActivity", "Coach data received: $coach")

            // Update UI with coach data
            binding.tvCoachName.text = coach?.name ?: "Unknown"
            binding.tvDob.text = coach?.dateOfBirth ?: "Unknown"
            binding.tvNationality.text = coach?.nationality ?: "Unknown"

            // Format contract dates
            val contractStart = coach?.contract?.start ?: "Unknown"
            val contractUntil = coach?.contract?.until ?: "Unknown"
            binding.tvContract.text = "$contractStart - $contractUntil"

            // Show coach card
            binding.cardCoach.visibility = View.VISIBLE
            binding.tvErrorMessage.visibility = View.GONE
        }

        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        viewModel.errorMessage.observe(this) { errorMessage ->
            if (errorMessage != null) {
                Log.e("HeadCoachActivity", "Error: $errorMessage")
                binding.tvErrorMessage.text = errorMessage
                binding.tvErrorMessage.visibility = View.VISIBLE
                binding.cardCoach.visibility = View.GONE
            }
        }
    }

    private fun initListener() {
        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    companion object {
        // ID for Sevilla FC from football-data.org API
        private const val SEVILLA_TEAM_ID = 559  // Perbaiki ID tim menjadi 559
    }
}