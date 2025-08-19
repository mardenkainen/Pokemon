package com.example.pokemon.presentation

import android.Manifest
import android.app.Service
import android.content.Intent
import android.content.pm.PackageManager
import android.os.IBinder
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.pokemon.R
import com.example.pokemon.di.MainNotificationCompatBuilder
import com.example.pokemon.di.SecondNotificationCompatBuilder
import com.example.pokemon.domain.ApiResponse
import com.example.pokemon.domain.models.LoadingProgress
import com.example.pokemon.domain.repositories.PokemonsLoader
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class LoadingService : Service() {
    @Inject
    lateinit var loader: PokemonsLoader

    @Inject
    lateinit var notificationManager: NotificationManagerCompat

    @MainNotificationCompatBuilder
    @Inject
    lateinit var notificationBuilder: NotificationCompat.Builder

    @SecondNotificationCompatBuilder
    @Inject
    lateinit var notificationBuilder2: NotificationCompat.Builder
    private val scope = CoroutineScope(Dispatchers.IO)
    override fun onBind(p0: Intent?): IBinder? {
        return null
    }

    override fun onCreate() {
        super.onCreate()
        load()
    }

    override fun onStartCommand(
        intent: Intent?,
        flags: Int,
        startId: Int
    ): Int {
        return START_STICKY
    }

    fun load() {
        scope.launch {
            loader.loadPokemonsData().collect {
                when (it) {
                    is ApiResponse.Failure -> {
                        showFailed()
                        stopSelf()
                    }

                    is ApiResponse.Loading -> {
                        updateNotification(it.loadingProgress)
                    }

                    is ApiResponse.Success<Int> -> {
                        stopSelf()
                    }
                }
            }
        }
    }

    fun updateNotification(loadingProgress: LoadingProgress) {
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            if (loadingProgress.progress != loadingProgress.max) {
                showProgress(loadingProgress)
            } else {
                showCompleted()
            }

        }
    }

    fun showFailed() {
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            notificationManager.notify(
                3,
                notificationBuilder
                    .setSmallIcon(R.drawable.ic_failed)
                    .setContentTitle(getString(R.string.failed))
                    .setContentText("")
                    .setContentIntent(null)
                    .clearActions()
                    .setProgress(0, 0, false).build()
            )
        }
    }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun showCompleted() {
        notificationManager.notify(
            3,
            notificationBuilder
                .setContentTitle(getString(R.string.completed))
                .setContentText("")
                .setContentIntent(null)
                .clearActions()
                .setProgress(0, 0, false).build()
        )
    }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun showProgress(loadingProgress: LoadingProgress) {
        notificationManager.notify(
            3,
            notificationBuilder2
                .setContentTitle(getString(R.string.loading))
                .setSubText("${loadingProgress.progress}/${loadingProgress.max}")
                .setProgress(loadingProgress.max, loadingProgress.progress, false).build()
        )
    }
}