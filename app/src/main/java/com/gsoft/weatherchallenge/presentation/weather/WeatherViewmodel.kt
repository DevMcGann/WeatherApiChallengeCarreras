package com.gsoft.weatherchallenge.presentation.weather

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gsoft.weatherchallenge.core.location.LocationProvider
import com.gsoft.weatherchallenge.domain.model.Weather
import com.gsoft.weatherchallenge.domain.repository.WeatherError
import com.gsoft.weatherchallenge.domain.repository.WeatherResult
import com.gsoft.weatherchallenge.domain.usecase.GetCurrentWeatherUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WeatherViewModel(
    private val getCurrentWeather: GetCurrentWeatherUseCase,
    private val locationProvider: LocationProvider
) : ViewModel() {

    data class WeatherUiState(
        val loading: Boolean = false,
        val data: Weather? = null,
        val error: WeatherError = WeatherError.None
    )

    private val _ui = MutableStateFlow(WeatherUiState())
    val uiState: StateFlow<WeatherUiState> = _ui

    fun load(lat: Double, lon: Double) {
        _ui.value = WeatherUiState(loading = true)
        viewModelScope.launch {
            when (val res = getCurrentWeather(lat, lon)) {
                is WeatherResult.Success -> {
                    _ui.value = WeatherUiState(loading = false, data = res.data, error = WeatherError.None)
                }
                is WeatherResult.Failure -> {
                    _ui.value = WeatherUiState(loading = false, data = null, error = res.error)
                }
            }
        }
    }


    fun loadFromDeviceLocation(onLocationDisabled: (() -> Unit)? = null) {
        _ui.value = WeatherUiState(loading = true)
        viewModelScope.launch {
            try {
                if (!locationProvider.isLocationEnabled()) {
                    onLocationDisabled?.invoke()
                    _ui.value = WeatherUiState(
                        loading = false,
                        data = null,
                        error = WeatherError.LocationDisabled
                    )
                    return@launch
                }

                val loc = locationProvider.getOneShotLocation()
                if (loc == null) {
                    _ui.value = WeatherUiState(
                        loading = false,
                        data = null,
                        error = WeatherError.Unknown(IllegalStateException("No se pudo obtener la ubicación"))
                    )
                    return@launch
                }

                when (val res = getCurrentWeather(loc.lat, loc.lon)) {
                    is WeatherResult.Success -> {
                        _ui.value = WeatherUiState(loading = false, data = res.data, error = WeatherError.None)
                    }
                    is WeatherResult.Failure -> {
                        _ui.value = WeatherUiState(loading = false, data = null, error = res.error)
                    }
                }
            } catch (t: Throwable) {
                _ui.value = WeatherUiState(loading = false, data = null, error = WeatherError.Unknown(t))
            }
        }
    }

    fun onPermissionDenied() {
        _ui.value = WeatherUiState(
            loading = false,
            data = null,
            error = WeatherError.PermissionDenied
        )
    }
}
