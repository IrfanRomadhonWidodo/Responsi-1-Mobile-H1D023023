package com.unsoed.responsi1mobileh1d023023.adapter

import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.unsoed.responsi1mobileh1d023023.R
import com.unsoed.responsi1mobileh1d023023.model.Player
import com.unsoed.responsi1mobileh1d023023.TeamSquadActivity

class PlayerAdapter(private val context: Context, players: List<Player>) :
    RecyclerView.Adapter<PlayerAdapter.PlayerViewHolder>() {

    private var playersList: List<Player> = players.toList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlayerViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_player, parent, false)
        return PlayerViewHolder(view)
    }

    override fun onBindViewHolder(holder: PlayerViewHolder, position: Int) {
        holder.bind(playersList[position])
    }

    override fun getItemCount(): Int = playersList.size

    // Method to update the players list
    fun updatePlayers(newPlayers: List<Player>) {
        playersList = newPlayers
        notifyDataSetChanged()
    }

    inner class PlayerViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        private val cardView: CardView = itemView.findViewById(R.id.cardView)
        private val tvName: TextView = itemView.findViewById(R.id.tv_name)
        private val tvCountry: TextView = itemView.findViewById(R.id.tv_country)

        fun bind(player: Player) {
            tvName.text = player.name ?: "Unknown"
            tvCountry.text = player.nationality ?: player.countryOfBirth ?: "Unknown"

            // Set background color based on position
            val colorHex = when (player.position?.lowercase()?.trim()) {
                // Goalkeeper
                "goalkeeper" -> "#FFEB3B"  // Yellow

                // Defence
                "defender", "centre-back", "center-back", "left-back", "right-back", "full-back", "wing-back" -> "#2196F3"  // Blue

                // Midfield
                "midfielder", "central-midfield", "defensive-midfield", "attacking-midfield",
                "left-midfield", "right-midfield", "midfield" -> "#4CAF50"  // Green

                // Forward
                "forward", "centre-forward", "left-winger", "right-winger", "second-striker",
                "attacker", "striker" -> "#F44336"  // Red

                // Default jika tidak ada yang cocok, masukkan ke Midfield
                else -> "#4CAF50"  // Green (Midfield sebagai default)
            }
            cardView.setCardBackgroundColor(Color.parseColor(colorHex))

            // Set click listener
            itemView.setOnClickListener {
                // Show player detail dialog/fragment
                showPlayerDetail(player)
            }
        }

        private fun showPlayerDetail(player: Player) {
            // This will be implemented in the Activity
            if (context is TeamSquadActivity) {
                context.showPlayerDetail(player)
            }
        }
    }
}