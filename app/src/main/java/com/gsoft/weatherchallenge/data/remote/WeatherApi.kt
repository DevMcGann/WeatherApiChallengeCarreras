package com.gsoft.weatherchallenge.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.url
import io.ktor.client.statement.HttpResponse

class WeatherApi(private val client: HttpClient) {
    suspend fun getCurrentWeatherRaw(lat: Double, lon: Double): HttpResponse =
        client.get {
            url("weather")
            parameter("lat", lat)
            parameter("lon", lon)
        }
}
