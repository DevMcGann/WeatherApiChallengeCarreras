package com.gsoft.weatherchallenge.presentation.weather

import app.cash.turbine.test
import com.gsoft.weatherchallenge.core.location.LocationProvider
import com.gsoft.weatherchallenge.domain.location.DeviceLocation
import com.gsoft.weatherchallenge.domain.model.Weather
import com.gsoft.weatherchallenge.domain.repository.WeatherError
import com.gsoft.weatherchallenge.domain.repository.WeatherResult
import com.gsoft.weatherchallenge.domain.usecase.GetCurrentWeatherUseCase
import com.gsoft.weatherchallenge.testing.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class WeatherViewModelTest {

    @get:Rule
    val mainRule = MainDispatcherRule()

    private fun fakeWeather() = Weather(
        city = "Buur Gaabo", country = "SO",
        temp = 298.85, feelsLike = 299.67,
        tempMin = null, tempMax = null, pressure = 1012, humidity = 84,
        windSpeed = 3.51, windDeg = 134, description = "scattered clouds", iconCode = "03n",
        dt = 1761673798, timezone = 10800, sunrise = 1761619955, sunset = 1761663660,
        rain1h = 0.0, clouds = 82, windGust = 7.5
    )

    @Test
    fun `load by coords - success`() = runTest {
        val useCase = mockk<GetCurrentWeatherUseCase>()
        val location = mockk<LocationProvider>()
        coEvery { useCase(any(), any()) } returns WeatherResult.Success(fakeWeather())

        val vm = WeatherViewModel(useCase, location)

        vm.uiState.test {
            vm.load(-0.85, 41.72)

            // 1) Estado inicial (loading = false)
            awaitItem()
            // 2) Loading
            val loading = awaitItem()
            assertTrue(loading.loading)
            // 3) Success
            val success = awaitItem()
            assertEquals("Buur Gaabo", success.data?.city)
            assertTrue(success.error == null)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `load by coords - network error`() = runTest {
        val useCase = mockk<GetCurrentWeatherUseCase>()
        val location = mockk<LocationProvider>()
        coEvery { useCase(any(), any()) } returns WeatherResult.Failure(WeatherError.Network)

        val vm = WeatherViewModel(useCase, location)

        vm.uiState.test {
            vm.load(-0.85, 41.72)

            awaitItem() // inicial
            awaitItem() // loading
            val error = awaitItem()
            assertTrue(error.error is WeatherError.Network)

            cancelAndIgnoreRemainingEvents()
        }
    }



    @Test
    fun `loadFromDeviceLocation - success`() = runTest {
        val useCase = mockk<GetCurrentWeatherUseCase>()
        val location = mockk<LocationProvider>()

        every { location.isLocationEnabled() } returns true
        coEvery { location.getOneShotLocation(any()) } returns DeviceLocation(-0.85, 41.72)
        coEvery { useCase(-0.85, 41.72) } returns WeatherResult.Success(fakeWeather())

        val vm = WeatherViewModel(useCase, location)

        vm.uiState.test {
            vm.loadFromDeviceLocation()

            awaitItem() // inicial
            awaitItem() // loading
            val success = awaitItem()
            assertEquals("Buur Gaabo", success.data?.city)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `loadFromDeviceLocation - location disabled emits error`() = runTest {
        val useCase = mockk<GetCurrentWeatherUseCase>()
        val location = mockk<LocationProvider>()
        every { location.isLocationEnabled() } returns false

        val vm = WeatherViewModel(useCase, location)

        vm.uiState.test {
            vm.loadFromDeviceLocation()

            awaitItem() // inicial
            awaitItem() // loading
            val error = awaitItem()
            assertTrue(error.error is WeatherError.LocationDisabled)

            cancelAndIgnoreRemainingEvents()
        }
    }

}
