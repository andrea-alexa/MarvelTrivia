package com.example.triviamarvel

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object ScoreManager {

    private const val PREFS_NAME = "trivia_scores"
    private const val KEY_SCORES = "scores"

    fun saveScore(context: Context, player: PlayerScore) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val list = getTopScores(context).toMutableList()
        list.add(player)
        list.sortByDescending { it.score }
        val top5 = list.take(5)
        prefs.edit().putString(KEY_SCORES, Gson().toJson(top5)).apply()
    }

    fun getTopScores(context: Context): List<PlayerScore> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_SCORES, "[]") ?: "[]"
        val type = object : TypeToken<List<PlayerScore>>() {}.type
        return Gson().fromJson(json, type) ?: emptyList()
    }
}