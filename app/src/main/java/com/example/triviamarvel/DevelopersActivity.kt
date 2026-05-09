package com.example.triviamarvel

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class DevelopersActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_developers)

        findViewById<Button>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }
}