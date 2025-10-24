//MainActivity.kt
package com.unsoed.responsi1mobileh1d023023

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.unsoed.responsi1mobileh1d023023.databinding.ActivityMainBinding

// Pastikan View Binding diaktifkan di build.gradle
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initLayout()
        initListener()
    }

    private fun initLayout() {
        // Mengatur Menu 1: Club History
        binding.menuClubHistory.let {
            it.imgIcon.setImageResource(R.drawable.ic_ball) // Ganti dengan ikon bola yang sesuai
            it.tvLayout.text = "Club History" // Ganti dengan String resource yang sesuai
        }

        // Mengatur Menu 2: Head Coach
        binding.menuHeadCoach.let {
            it.imgIcon.setImageResource(R.drawable.ic_coach) // Ganti dengan ikon coach yang sesuai
            it.tvLayout.text = "Head Coach"
        }

        // Mengatur Menu 3: Team Squad
        binding.menuTeamSquad.let {
            it.imgIcon.setImageResource(R.drawable.ic_squad) // Ganti dengan ikon squad yang sesuai
            it.tvLayout.text = "Team Squad"
        }
    }

    private fun initListener() {
        // Listener untuk Club History
        binding.menuClubHistory.root.setOnClickListener {
            Toast.makeText(this, "Open Club History", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, ClubHistoryActivity::class.java)
            startActivity(intent)
        }

        // Listener untuk Head Coach
        binding.menuHeadCoach.root.setOnClickListener {
            Toast.makeText(this, "Open Head Coach", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, HeadCoachActivity::class.java)
            startActivity(intent)
        }

        // Listener untuk Team Squad
        binding.menuTeamSquad.root.setOnClickListener {
            Toast.makeText(this, "Open Team Squad", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, TeamSquadActivity::class.java)
            startActivity(intent)
        }
    }
}