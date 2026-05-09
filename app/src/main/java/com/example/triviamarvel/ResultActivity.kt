package com.example.triviamarvel

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val name = intent.getStringExtra("PLAYER_NAME") ?: "Jugador"
        val score = intent.getIntExtra("SCORE", 0)
        val total = intent.getIntExtra("TOTAL", 15)

        findViewById<TextView>(R.id.tvFinalScore).text =
            "$name obtuviste $score de $total respuestas correctas"

        val topScores = ScoreManager.getTopScores(this)
        val rv = findViewById<RecyclerView>(R.id.rvScores)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = ScoreAdapter(topScores)

        findViewById<Button>(R.id.btnPlayAgain).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }
    }
}