package com.example.pokemon.domain

import com.example.pokemon.domain.models.LoadingProgress

sealed class ApiResponse<out T> {
    data class Loading(
        val loadingProgress: LoadingProgress
    ): ApiResponse<Nothing>()

    data class Success<out T>(
        val data: T
    ): ApiResponse<T>()

    data class Failure(
        val errorMessage: String,
        val code: Int,
    ): ApiResponse<Nothing>()

    inline fun <R> map(crossinline transform: (value: T) -> R): ApiResponse<R> {
        return when(this) {
            is Failure -> Failure(errorMessage,code)
            is Loading -> Loading(loadingProgress)
            is Success<T> -> Success(transform(this.data))
        }
    }
}