package com.gsoft.weatherchallenge.data.validator

import com.gsoft.weatherchallenge.data.remote.dto.WeatherResponseDto

object WeatherDtoValidator {
    fun isComplete(dto: WeatherResponseDto): Boolean {
        val hasWeather = !dto.weather.isNullOrEmpty()
        val hasTemp = dto.main?.temp != null
        val hasCity = dto.name.isNotBlank()
        return hasWeather && hasTemp && hasCity
    }
}
