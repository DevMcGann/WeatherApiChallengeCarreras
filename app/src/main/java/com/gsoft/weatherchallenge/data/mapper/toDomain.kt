package com.gsoft.weatherchallenge.data.remote.mapper

import com.gsoft.weatherchallenge.data.remote.dto.WeatherResponseDto
import com.gsoft.weatherchallenge.domain.model.Weather

fun WeatherResponseDto.toDomain(): Weather {
    val w = weather?.firstOrNull()
    return Weather(
        city = name,
        country = sys?.country ?: "",
        temp = main?.temp ?: 0.0,
        feelsLike = main?.feels_like ?: main?.temp ?: 0.0,
        tempMin = main?.temp_min,
        tempMax = main?.temp_max,
        pressure = main?.pressure ?: 0,
        humidity = main?.humidity ?: 0,
        windSpeed = wind?.speed ?: 0.0,
        windDeg = wind?.deg ?: 0,
        description = w?.description ?: w?.main ?: "",
        iconCode = w?.icon ?: "",
        dt = dt ?: 0L,
        timezone = timezone ?: 0,
        sunrise = sys?.sunrise ?: 0L,
        sunset = sys?.sunset ?: 0L,
        rain1h = rain?.oneHour,
        clouds = clouds?.all,
        windGust = wind?.gust
    )
}
