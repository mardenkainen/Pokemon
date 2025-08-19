package com.example.pokemon

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

const val MAIN_CHANNEL_ID = "main_channel_id"
const val SECOND_CHANNEL_ID = "channel_id"
const val MAIN_CHANNEL = "main_channel"
const val SECOND_CHANNEL = "second_channel"

@HiltAndroidApp
class PokemonsApplication : Application()