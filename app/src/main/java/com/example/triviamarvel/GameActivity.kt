package com.example.triviamarvel

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class GameActivity : AppCompatActivity() {

    private var currentIndex = 0
    private var score = 0
    private lateinit var playerName: String

    private val questions = listOf(
        Question("¿En qué año fue lanzada la primera película del MCU (Iron Man)?",
            listOf("2006", "2008", "2010", "2012"), 1),
        Question("¿Cuál es el nombre real de Iron Man?",
            listOf("Bruce Banner", "Steve Rogers", "Tony Stark", "Peter Parker"), 2),
        Question("¿Qué piedra del infinito controla el tiempo?",
            listOf("La del Poder", "La del Alma", "La del Tiempo", "La de la Realidad"), 2),
        Question("¿En qué película Thor pierde su martillo Mjolnir por primera vez?",
            listOf("Thor: Ragnarok", "Los Vengadores", "Thor", "Thor: El Mundo Oscuro"), 2),
        Question("¿Quién dice la frase 'I am Groot'?",
            listOf("Rocket", "Groot", "Drax", "Gamora"), 1),
        Question("¿Cuál es el nombre del país ficticio donde vive Black Panther?",
            listOf("Sokovia", "Wakanda", "Kamar-Taj", "Asgard"), 1),
        Question("¿Qué personaje usa el guantelete para revertir el chasquido de Thanos en Endgame?",
            listOf("Iron Man", "Thor", "Hulk", "Capitán América"), 2),
        Question("¿Cómo se llama el mejor amigo de Steve Rogers desde la infancia?",
            listOf("Sam Wilson", "Bucky Barnes", "Clint Barton", "Nick Fury"), 1),
        Question("¿En qué ciudad vive el Doctor Strange?",
            listOf("Nueva York", "Los Ángeles", "Chicago", "Boston"), 0),
        Question("¿Quién le regala a Spider-Man las gafas E.D.I.T.H.?",
            listOf("Nick Fury", "Pepper Potts", "Tony Stark", "Happy Hogan"), 2),
        Question("¿Cuántas piedras del infinito existen en total?",
            listOf("4", "5", "6", "7"), 2),
        Question("¿Qué Vengador es también conocido como 'El Soldado del Invierno'?",
            listOf("Hawkeye", "War Machine", "Bucky Barnes", "Sam Wilson"), 2),
        Question("¿En qué película aparece por primera vez la Capitana Marvel en el MCU?",
            listOf("Avengers: Infinity War", "Captain Marvel", "Avengers: Endgame", "Thor: Ragnarok"), 1),
        Question("¿Cómo se llama la IA que Tony Stark usa antes de crear a FRIDAY?",
            listOf("JARVIS", "KAREN", "EDITH", "HOMER"), 0),
        Question("¿Qué piedra del infinito estaba en el cetro de Loki en Los Vengadores?",
            listOf("La del Alma", "La del Tiempo", "La de la Mente", "La del Espacio"), 2)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)

        playerName = intent.getStringExtra("PLAYER_NAME") ?: "Jugador"

        val buttons = listOf(
            findViewById<Button>(R.id.btnOption0),
            findViewById<Button>(R.id.btnOption1),
            findViewById<Button>(R.id.btnOption2),
            findViewById<Button>(R.id.btnOption3)
        )

        showQuestion(buttons)

        buttons.forEachIndexed { index, button ->
            button.setOnClickListener {
                checkAnswer(index, buttons)
            }
        }
    }

    private fun showQuestion(buttons: List<Button>) {
        val q = questions[currentIndex]
        findViewById<TextView>(R.id.tvProgress).text =
            "Pregunta ${currentIndex + 1} / ${questions.size}"
        findViewById<TextView>(R.id.tvScore).text = "Puntaje: $score"
        findViewById<TextView>(R.id.tvQuestion).text = q.text
        buttons.forEachIndexed { i, btn ->
            btn.text = q.options[i]
            btn.backgroundTintList = ContextCompat.getColorStateList(this, R.color.option_default)
            btn.isEnabled = true
        }
    }

    private fun checkAnswer(selected: Int, buttons: List<Button>) {
        val correct = questions[currentIndex].correctIndex

        // Deshabilitar botones para evitar doble toque
        buttons.forEach { it.isEnabled = false }

        // Colorear respuesta correcta e incorrecta
        buttons[correct].backgroundTintList =
            ContextCompat.getColorStateList(this, R.color.correct_green)
        if (selected != correct) {
            buttons[selected].backgroundTintList =
                ContextCompat.getColorStateList(this, R.color.wrong_red)
        } else {
            score++
        }

        // Esperar 1 segundo y pasar a la siguiente
        Handler(Looper.getMainLooper()).postDelayed({
            currentIndex++
            if (currentIndex < questions.size) {
                showQuestion(buttons)
            } else {
                finishGame()
            }
        }, 1000)
    }

    private fun finishGame() {
        ScoreManager.saveScore(this, PlayerScore(playerName, score))
        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtra("PLAYER_NAME", playerName)
        intent.putExtra("SCORE", score)
        intent.putExtra("TOTAL", questions.size)
        startActivity(intent)
        finish()
    }
}