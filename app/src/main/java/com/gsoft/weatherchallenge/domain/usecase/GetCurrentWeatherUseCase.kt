package com.gsoft.weatherchallenge.domain.usecase

import com.gsoft.weatherchallenge.domain.model.Weather
import com.gsoft.weatherchallenge.domain.repository.WeatherRepository
import com.gsoft.weatherchallenge.domain.repository.WeatherResult

class GetCurrentWeatherUseCase(
    private val repository: WeatherRepository
) {
    suspend operator fun invoke(lat: Double, lon: Double): WeatherResult<Weather> =
        repository.getCurrentWeather(lat, lon)
}
