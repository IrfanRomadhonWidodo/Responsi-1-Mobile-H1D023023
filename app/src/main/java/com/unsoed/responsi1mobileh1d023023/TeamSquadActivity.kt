package com.unsoed.responsi1mobileh1d023023

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.unsoed.responsi1mobileh1d023023.adapter.PlayerAdapter
import com.unsoed.responsi1mobileh1d023023.databinding.ActivityTeamSquadBinding
import com.unsoed.responsi1mobileh1d023023.model.Player
import com.unsoed.responsi1mobileh1d023023.network.RetrofitClient
import com.unsoed.responsi1mobileh1d023023.viewmodel.TeamSquadViewModel

class TeamSquadActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTeamSquadBinding
    private val viewModel: TeamSquadViewModel by viewModels()
    private lateinit var playerAdapter: PlayerAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityTeamSquadBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        initObservers()
        initListener()

        // Load squad data
        loadSquadData()
    }

    private fun loadSquadData() {
        // Langsung panggil API tanpa pengecekan koneksi
        viewModel.loadSquadData(RetrofitClient.instance, SEVILLA_TEAM_ID)
    }

    private fun setupRecyclerView() {
        playerAdapter = PlayerAdapter(this, emptyList())
        binding.rvPlayers.apply {
            layoutManager = LinearLayoutManager(this@TeamSquadActivity)
            adapter = playerAdapter
        }
    }

    private fun initObservers() {
        viewModel.players.observe(this) { players ->
            if (players != null) {
                // Update existing adapter instead of creating a new one
                playerAdapter.updatePlayers(players)

                // Show RecyclerView
                binding.rvPlayers.visibility = View.VISIBLE
                binding.tvErrorMessage.visibility = View.GONE
            } else {
                // Handle null players
                binding.rvPlayers.visibility = View.GONE
                binding.tvErrorMessage.visibility = View.VISIBLE
                binding.tvErrorMessage.text = "No players data available"
            }
        }

        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        viewModel.errorMessage.observe(this) { errorMessage ->
            if (errorMessage != null) {
                binding.tvErrorMessage.text = errorMessage
                binding.tvErrorMessage.visibility = View.VISIBLE
                binding.rvPlayers.visibility = View.GONE
            }
        }
    }

    private fun initListener() {
        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    fun showPlayerDetail(player: Player) {
        val bottomSheetDialog = BottomSheetDialog(this)
        val view = LayoutInflater.from(this).inflate(R.layout.fragment_player_detail, null)

        // Set player data
        view.findViewById<TextView>(R.id.tv_player_name).text = player.name ?: "Unknown"
        view.findViewById<TextView>(R.id.tv_birth_date).text = player.dateOfBirth ?: "Unknown"
        view.findViewById<TextView>(R.id.tv_country).text = player.nationality ?: player.countryOfBirth ?: "Unknown"
        view.findViewById<TextView>(R.id.tv_position).text = player.position ?: "Unknown"

        bottomSheetDialog.setContentView(view)
        bottomSheetDialog.show()
    }

    companion object {
        // ID for Sevilla FC from football-data.org API
        private const val SEVILLA_TEAM_ID = 559
    }
}