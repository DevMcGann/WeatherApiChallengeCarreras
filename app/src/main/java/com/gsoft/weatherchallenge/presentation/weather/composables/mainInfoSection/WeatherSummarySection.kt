// presentation/weather/composables/summary/WeatherSummarySection.kt
package com.gsoft.weatherchallenge.presentation.weather.composables.mainInfoSection

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.gsoft.weatherchallenge.R
import com.gsoft.weatherchallenge.domain.model.Weather
import com.gsoft.weatherchallenge.presentation.weather.composables.appbar.DateTimeLabel
import com.gsoft.weatherchallenge.ui.theme.AppBlue
import com.gsoft.weatherchallenge.ui.theme.WeatherTheme

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun WeatherSummarySection(
    weather: Weather,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        DateTimeLabel(
            dtEpochSeconds = weather.dt,
            tzOffsetSeconds = weather.timezone ?: 0
        )

        Spacer(Modifier.height(8.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Columna izquierda: viento / precipitación
            LeftInfoColumn(
                windKmh = weather.windSpeed?.let { it * 3.6 } ?: 0.0,
                rainMm = weather.humidity ?: 0,
                modifier = Modifier.weight(1f)
            )

            // Centro: icono + temperatura + sensación + descripción
            CenterNowBlock(
                temp = weather.temp ?: 0.0,
                feels = weather.feelsLike,
                description = weather.description,
                iconCode = weather.iconCode,
                modifier = Modifier.weight(2f)
            )

            // Derecha: max / min
            RightMinMaxColumn(
                tMax = weather.tempMax,
                tMin = weather.tempMin,
                modifier = Modifier.weight(1f)
            )
        }
        ExtraInfo(
            feels = weather.feelsLike,
            description = weather.description
        )
    }
}

@Composable
fun ExtraInfo(feels: Double, description: String) {
    // Sensación
    Text(
        text = "Sensación de ${feels.toInt()}°",
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.onPrimary,
        textAlign = TextAlign.Center,
    )

    // Descripción
    Text(
        text = description.replaceFirstChar { c -> c.uppercase() },
        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.onPrimary
    )
}

@Composable
private fun LeftInfoColumn(
    windKmh: Double,
    rainMm: Int,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(R.drawable.west),
                contentDescription = "Viento",
                tint = MaterialTheme.colorScheme.onPrimary
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = "${windKmh.toInt()} km/h",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(R.drawable.rain),
                contentDescription = "Lluvia",
                tint = MaterialTheme.colorScheme.onPrimary
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = "${formatMm(rainMm)}mm",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
private fun CenterNowBlock(
    temp: Double,
    feels: Double?,
    description: String?,
    iconCode: String?,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // Icono de que viene de la API
            GlideImage(
                model = iconUrl(iconCode),
                contentDescription = "Condición actual",
                modifier = Modifier.size(48.dp)
            )

            Text(
                text = "${temp.toInt()}°",
                style = MaterialTheme.typography.displayLarge.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}

@Composable
private fun RightMinMaxColumn(
    tMax: Double?,
    tMin: Double?,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.End
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(R.drawable.maxtemp),
                contentDescription = "Máxima",
                tint = MaterialTheme.colorScheme.onPrimary
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = fmtTemp(tMax),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(R.drawable.mintemp),
                contentDescription = "Mínima",
                tint = MaterialTheme.colorScheme.onPrimary
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = fmtTemp(tMin),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}

private fun iconUrl(code: String?): String =
    if (code.isNullOrBlank()) "" else "https://openweathermap.org/img/wn/${code}@2x.png"

private fun fmtTemp(v: Double?): String = if (v == null) "—°" else "${v.toInt()}°"
private fun formatMm(v: Number?): String {
    val d = v?.toDouble() ?: 0.0
    return java.lang.String.format(java.util.Locale.US, "%.1f", d)
}






@RequiresApi(Build.VERSION_CODES.O)
@Preview(
    showBackground = true
)
@Composable
fun Preview_WeatherSummarySection() {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(AppBlue)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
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
            WeatherSummarySection(weather = fake)
        }

}