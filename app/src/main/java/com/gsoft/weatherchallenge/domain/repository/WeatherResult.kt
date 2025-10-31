package com.gsoft.weatherchallenge.domain.repository


sealed class WeatherResult<out T> {
    data class Success<T>(val data: T) : WeatherResult<T>()
    data class Failure(val error: WeatherError) : WeatherResult<Nothing>()
}

sealed class WeatherError {
    data object Network : WeatherError()
    data class Http(val code: Int, val message: String? = null) : WeatherError()
    data object IncompleteData : WeatherError()
    data class Serialization(val cause: Throwable) : WeatherError()
    data class Unknown(val cause: Throwable) : WeatherError()
    data object PermissionDenied : WeatherError()
    data object LocationDisabled : WeatherError()
    data object None: WeatherError()
}
