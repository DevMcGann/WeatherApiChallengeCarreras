package com.gsoft.weatherchallenge.domain.model

data class Weather(
    val city: String,
    val country: String?,
    val temp: Double,
    val feelsLike: Double,
    val tempMin: Double?,
    val tempMax: Double?,
    val pressure: Int?,
    val humidity: Int?,
    val windSpeed: Double?,
    val windDeg: Int?,
    val description: String,
    val iconCode: String,
    val dt: Long,
    val timezone: Int?,
    val sunrise: Long?,
    val sunset: Long?,
    val rain1h: Double?,
    val clouds: Int?,
    val windGust: Double?

) {
    val iconUrl2x: String get() = "https://openweathermap.org/img/wn/${iconCode}@2x.png"
    val iconUrl4x: String get() = "https://openweathermap.org/img/wn/${iconCode}@4x.png"
}
