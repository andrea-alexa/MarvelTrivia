package com.example.triviamarvel

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ScoreAdapter(private val scores: List<PlayerScore>) :
    RecyclerView.Adapter<ScoreAdapter.ScoreViewHolder>() {

    class ScoreViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvRank: TextView = view.findViewById(R.id.tvRank)
        val tvName: TextView = view.findViewById(R.id.tvPlayerName)
        val tvScore: TextView = view.findViewById(R.id.tvPlayerScore)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ScoreViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_score, parent, false)
        return ScoreViewHolder(view)
    }

    override fun onBindViewHolder(holder: ScoreViewHolder, position: Int) {
        val medals = listOf("🥇", "🥈", "🥉", "4°", "5°")
        val player = scores[position]
        holder.tvRank.text = medals[position]
        holder.tvName.text = player.name
        holder.tvScore.text = "${player.score} pts"
    }

    override fun getItemCount() = scores.size
}