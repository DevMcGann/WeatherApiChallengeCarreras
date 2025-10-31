package com.gsoft.weatherchallenge.domain.usecase

import com.gsoft.weatherchallenge.domain.model.Weather
import com.gsoft.weatherchallenge.domain.repository.WeatherError
import com.gsoft.weatherchallenge.domain.repository.WeatherRepository
import com.gsoft.weatherchallenge.domain.repository.WeatherResult
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GetCurrentWeatherUseCaseTest {

    private fun fakeWeather() = Weather(
        city = "Buur Gaabo", country = "SO",
        temp = 298.85, feelsLike = 299.67,
        tempMin = null, tempMax = null, pressure = 1012, humidity = 84,
        windSpeed = 3.51, windDeg = 134, description = "scattered clouds", iconCode = "03n",
        dt = 1761673798, timezone = 10800, sunrise = 1761619955, sunset = 1761663660,
        rain1h = 0.0, clouds = 82, windGust = 7.5
    )

    @Test
    fun `returns success when repository succeeds`() = runTest {
        val repo = mockk<WeatherRepository>()
        val useCase = GetCurrentWeatherUseCase(repo)

        coEvery { repo.getCurrentWeather(any(), any()) } returns WeatherResult.Success(fakeWeather())

        val result = useCase(-0.85, 41.72)

        assertTrue(result is WeatherResult.Success)
        assertEquals("Buur Gaabo", (result as WeatherResult.Success).data.city)
        coVerify(exactly = 1) { repo.getCurrentWeather(-0.85, 41.72) }
    }

    @Test
    fun `returns failure when repository fails`() = runTest {
        val repo = mockk<WeatherRepository>()
        val useCase = GetCurrentWeatherUseCase(repo)

        coEvery { repo.getCurrentWeather(any(), any()) } returns WeatherResult.Failure(WeatherError.Network)

        val result = useCase(-0.85, 41.72)

        assertTrue(result is WeatherResult.Failure)
        assertTrue((result as WeatherResult.Failure).error is WeatherError.Network)
        coVerify(exactly = 1) { repo.getCurrentWeather(-0.85, 41.72) }
    }
}
