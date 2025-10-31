package com.gsoft.weatherchallenge.domain.repository

import com.gsoft.weatherchallenge.domain.model.Weather

interface WeatherRepository {
    suspend fun getCurrentWeather(lat: Double, lon: Double): WeatherResult<Weather>
}
