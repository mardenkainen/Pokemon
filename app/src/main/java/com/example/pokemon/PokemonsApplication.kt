package com.example.pokemon

import android.app.Application
import android.content.Intent
import androidx.core.content.edit
import com.example.pokemon.presentation.LoadingService
import dagger.hilt.android.HiltAndroidApp

const val MAIN_CHANNEL_ID = "main_channel_id"
const val SECOND_CHANNEL_ID = "channel_id"
const val MAIN_CHANNEL = "main_channel"
const val SECOND_CHANNEL = "second_channel"

@HiltAndroidApp
class PokemonsApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        val prefs = getSharedPreferences("com.example.pokemon", MODE_PRIVATE)
        if (prefs?.getBoolean("first_run", true) ?: false) {
            val intent =
                Intent(this, LoadingService::class.java)
            startService(intent)
            prefs.edit(commit = true) { putBoolean("first_run", false) }
        }
    }
}