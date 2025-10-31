package com.gsoft.weatherchallenge.presentation.weather

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.gsoft.weatherchallenge.R
import com.gsoft.weatherchallenge.domain.model.Weather
import com.gsoft.weatherchallenge.domain.repository.WeatherError
import com.gsoft.weatherchallenge.presentation.weather.composables.appbar.WeatherTopBar
import com.gsoft.weatherchallenge.presentation.weather.composables.indicators.WeatherIndicatorsSection
import com.gsoft.weatherchallenge.presentation.weather.composables.mainInfoSection.WeatherSummarySection
import com.gsoft.weatherchallenge.presentation.weather.composables.sun.SunTimesSection
import com.gsoft.weatherchallenge.presentation.weather.composables.wind.WindSection
import com.gsoft.weatherchallenge.ui.theme.AppBlue
import org.koin.androidx.compose.koinViewModel

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun WeatherScreen(
    viewModel: WeatherViewModel = koinViewModel(),
) {
    val ui = viewModel.uiState.collectAsState()
    val ctx = LocalContext.current

    // Launcher para pedir permisos
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { grants ->
        val fine = grants[Manifest.permission.ACCESS_FINE_LOCATION] == true
        val coarse = grants[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        if (fine || coarse) {
            viewModel.loadFromDeviceLocation(
                onLocationDisabled = {
                    ctx.startActivity(Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS))
                }
            )
        } else {
            viewModel.onPermissionDenied()
        }
    }


    fun requestLocationOrLoad() {
        val fineGranted = ContextCompat.checkSelfPermission(
            ctx, Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        val coarseGranted = ContextCompat.checkSelfPermission(
            ctx, Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (fineGranted || coarseGranted) {
            viewModel.loadFromDeviceLocation(
                onLocationDisabled = {
                    ctx.startActivity(Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS))
                }
            )
        } else {
            permissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }


    LaunchedEffect(Unit) { requestLocationOrLoad() }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBlue)
    ) {
        Scaffold(
            containerColor = androidx.compose.ui.graphics.Color.Transparent,
            topBar = {
                WeatherTopBar(
                    locationLabel = ui.value.data?.city ?: stringResource(R.string.mi_location),
                    onSettingsClick = { /* no requerido */ },
                    onCurrentLocationClick = { /* no requerido */ },
                    onSearchClick = { /* no requerido */ },
                    onShareClick = { /* no requerido  */ }
                )
            }
        ) { padding ->
            MainContent(ui.value, padding)
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MainContent(
    state: WeatherViewModel.WeatherUiState,
    padding: PaddingValues
) {
    Column(
        modifier = Modifier
            .padding(padding)
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        when {
            state.loading -> Text(stringResource(R.string.loading), color = MaterialTheme.colorScheme.onPrimary)

            state.data != null -> {
                WeatherSummarySection(
                    weather = state.data,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp, start = 16.dp, end = 16.dp)
                )

                WeatherIndicatorsSection(
                    pressure = state.data?.pressure ?: 0,
                    clouds   = state.data?.clouds   ?: 0,
                    humidity = state.data?.humidity ?: 0,
                    modifier = Modifier.padding(top = 16.dp, bottom = 24.dp)
                )

                WindSection(
                    windSpeedMs = state.data.windSpeed,
                    windGustMs  = state.data.windGust,
                    modifier = Modifier
                        .padding(horizontal = 16.dp),
                    windDirectionDeg = state.data.windDeg?.toFloat()
                )

                SunTimesSection(
                    sunriseEpochSec = state.data.sunrise,
                    sunsetEpochSec  = state.data.sunset,
                    tzOffsetSeconds = state.data.timezone,
                    modifier = Modifier.padding(horizontal = 16.dp)
                        .padding(top = 24.dp)
                )


            }

            else -> {
                val msg = when (val e = state.error) {
                    is WeatherError.Network -> stringResource(R.string.network_error)
                    is WeatherError.Http -> stringResource(R.string.error_http, e.code)
                    is WeatherError.Serialization -> stringResource(R.string.data_error)
                    is WeatherError.Unknown -> stringResource(R.string.unknown_error)
                    WeatherError.IncompleteData -> stringResource(R.string.incomplete_data_error)
                    WeatherError.LocationDisabled -> stringResource(R.string.location_not_active_error)
                    WeatherError.PermissionDenied -> stringResource(R.string.location_permissions_denied_error)
                    WeatherError.None -> null
                }

                msg?.let { Text(it, color = MaterialTheme.colorScheme.onPrimary) }


            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true)
@Composable
fun previewContent() {

    val fake = Weather(
        city = "Malasaña, Madrid",
        country = "ES",
        temp = 20.0,
        feelsLike = 19.0,
        tempMin = 18.0,
        tempMax = 22.0,
        pressure = 1018,
        humidity = 34,
        windSpeed = 6.2,
        windDeg = 260,
        description = "Parcialmente nublado",
        iconCode = "03d",
        dt = 1714139760,
        timezone = 7200,
        sunrise = 1714100460,
        sunset = 1714150800,
        rain1h = 0.0,
        clouds = 82,
        windGust = 7.5
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBlue)
    ) {
        MainContent(
            state = WeatherViewModel.WeatherUiState(
                loading = false,
                data = fake,
                error = WeatherError.None
            ),
            padding = PaddingValues()
        )
    }
}
