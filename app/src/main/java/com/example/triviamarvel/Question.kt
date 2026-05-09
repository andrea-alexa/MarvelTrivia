package com.example.triviamarvel

data class Question(
    val text: String,
    val options: List<String>,
    val correctIndex: Int
)