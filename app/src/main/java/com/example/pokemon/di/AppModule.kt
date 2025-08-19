package com.example.pokemon.di

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationCompat.VISIBILITY_PRIVATE
import androidx.core.app.NotificationManagerCompat
import androidx.room.Room
import com.example.pokemon.MAIN_CHANNEL
import com.example.pokemon.MAIN_CHANNEL_ID
import com.example.pokemon.R
import com.example.pokemon.SECOND_CHANNEL
import com.example.pokemon.SECOND_CHANNEL_ID
import com.example.pokemon.data.local.PokemonRepositoryImpl
import com.example.pokemon.data.local.dao.PokemonsDao
import com.example.pokemon.data.local.database.PokemonDatabase
import com.example.pokemon.data.network.PokemonApi
import com.example.pokemon.data.network.RemotePokemonsLoader
import com.example.pokemon.domain.repositories.PokemonsLoader
import com.example.pokemon.domain.repositories.PokemonsRepository
import com.example.pokemon.domain.use_cases.GetPokemonUseCase
import com.example.pokemon.domain.use_cases.GetPokemonsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Qualifier
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Singleton
    @Provides
    fun provideNotificationManager(
        @ApplicationContext context: Context
    ): NotificationManagerCompat {
        val notificationManager = NotificationManagerCompat.from(context)
        val channel = NotificationChannel(
            MAIN_CHANNEL_ID,
            MAIN_CHANNEL,
            NotificationManager.IMPORTANCE_DEFAULT
        )
        val channel2 = NotificationChannel(
            SECOND_CHANNEL_ID,
            SECOND_CHANNEL,
            NotificationManager.IMPORTANCE_LOW
        )
        notificationManager.createNotificationChannel(channel)
        notificationManager.createNotificationChannel(channel2)
        return notificationManager
    }

    @Singleton
    @Provides
    @MainNotificationCompatBuilder
    fun provideNotificationBuilder(
        @ApplicationContext context: Context
    ): NotificationCompat.Builder {
        return NotificationCompat.Builder(context, MAIN_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_pokeball)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setVisibility(VISIBILITY_PRIVATE)
    }

    @Singleton
    @Provides
    @SecondNotificationCompatBuilder
    fun provideSecondNotificationBuilder(
        @ApplicationContext context: Context
    ): NotificationCompat.Builder {
        return NotificationCompat.Builder(context, SECOND_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_load)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setOngoing(true)
    }

    @Provides
    @Singleton
    fun providePokemonLoader(pokemonsDao: PokemonsDao, api: PokemonApi): PokemonsLoader {
        return RemotePokemonsLoader(
            pokemonApi = api,
            dao = pokemonsDao
        )
    }

    @Provides
    @Singleton
    fun providePokemonDatabase(@ApplicationContext context: Context): PokemonDatabase {
        return Room.databaseBuilder(
            context = context,
            PokemonDatabase::class.java,
            "pokemon.db"
        ).build()
    }

    @Singleton
    @Provides
    fun providePokemonsDao(pokemonDatabase: PokemonDatabase): PokemonsDao =
        pokemonDatabase.pokemonDao

    @Singleton
    @Provides
    fun providePokemonsRepository(pokemonsDao: PokemonsDao): PokemonsRepository {
        return PokemonRepositoryImpl(
            pokemonsDao = pokemonsDao
        )
    }

    @Singleton
    @Provides
    fun provideGetPokemonsUseCase(pokemonsRepository: PokemonsRepository): GetPokemonsUseCase {
        return GetPokemonsUseCase(
            pokemonsRepository = pokemonsRepository
        )
    }

    @Singleton
    @Provides
    fun provideGetPokemonUseCase(pokemonsRepository: PokemonsRepository): GetPokemonUseCase {
        return GetPokemonUseCase(
            pokemonsRepository = pokemonsRepository
        )
    }

    @Provides
    @Singleton
    fun providePokemonsApi(): PokemonApi {
        return Retrofit.Builder()
            .baseUrl("https://pokeapi.co/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PokemonApi::class.java)
    }

    @Singleton
    @Provides
    fun provideRemotePokemonsLoader(
        pokemonApi: PokemonApi,
        dao: PokemonsDao
    ): RemotePokemonsLoader {
        return RemotePokemonsLoader(pokemonApi = pokemonApi, dao = dao)
    }
}

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class MainNotificationCompatBuilder

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class SecondNotificationCompatBuilder