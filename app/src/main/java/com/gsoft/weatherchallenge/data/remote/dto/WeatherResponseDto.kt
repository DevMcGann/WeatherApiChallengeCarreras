package com.gsoft.weatherchallenge.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WeatherResponseDto(
    val coord: CoordDto? = null,
    val weather: List<WeatherConditionDto>? = null,
    val base: String? = null,
    val main: MainDto? = null,
    val visibility: Int? = null,
    val wind: WindDto? = null,
    val clouds: CloudsDto? = null,
    val dt: Long? = null,
    val sys: SysDto? = null,
    val timezone: Int? = null,
    val id: Long? = null,
    val name: String = "",
    val cod: Int? = null,
    val rain: RainDto? = null,
)

@Serializable
data class CoordDto(
    val lon: Double? = null,
    val lat: Double? = null
)

@Serializable
data class RainDto(
    @SerialName("1h") val oneHour: Double? = null
)

@Serializable
data class WeatherConditionDto(
    val id: Int? = null,
    val main: String? = null,
    val description: String? = null,
    val icon: String? = null
)

@Serializable
data class MainDto(
    val temp: Double? = null,
    val feels_like: Double? = null,
    val temp_min: Double? = null,
    val temp_max: Double? = null,
    val pressure: Int? = null,
    val humidity: Int? = null,
    val sea_level: Int? = null,
    val grnd_level: Int? = null
)

@Serializable
data class WindDto(
    val speed: Double? = null,
    val deg: Int? = null,
    val gust: Double? = null
)

@Serializable
data class CloudsDto(
    val all: Int? = null
)

@Serializable
data class SysDto(
    val country: String? = null,
    val sunrise: Long? = null,
    val sunset: Long? = null
)
