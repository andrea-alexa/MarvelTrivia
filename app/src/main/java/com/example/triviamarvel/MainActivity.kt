package com.example.triviamarvel

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editName = findViewById<EditText>(R.id.editPlayerName)
        val btnStart = findViewById<Button>(R.id.btnStart)
        val btnDev = findViewById<Button>(R.id.btnDevelopers)

        btnStart.setOnClickListener {
            val name = editName.text.toString().trim()
            if (name.isEmpty()) {
                editName.error = "Ingresa tu nombre primero"
                return@setOnClickListener
            }
            val intent = Intent(this, GameActivity::class.java)
            intent.putExtra("PLAYER_NAME", name)
            startActivity(intent)
        }

        btnDev.setOnClickListener {
            startActivity(Intent(this, DevelopersActivity::class.java))
        }
    }
}