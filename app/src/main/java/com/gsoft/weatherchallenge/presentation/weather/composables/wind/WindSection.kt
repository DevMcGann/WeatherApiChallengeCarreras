package com.gsoft.weatherchallenge.presentation.weather.composables.wind

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.gsoft.weatherchallenge.R
import com.gsoft.weatherchallenge.ui.theme.AppBlue

@Composable
fun WindSection(
    windSpeedMs: Double?,
    windGustMs: Double?,
    windDirectionDeg: Float?,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onPrimary),
        colors = CardDefaults.cardColors(
            containerColor = AppBlue
        ),
        modifier = modifier.fillMaxWidth()
    ) {
        // Header
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.wind),
                contentDescription = stringResource(R.string.wind_title),
                tint = MaterialTheme.colorScheme.onPrimary
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.wind_title),
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onPrimary
            )
        }

        Divider(color = MaterialTheme.colorScheme.onPrimary)

        // Métricas + Brújula
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                WindMetric(
                    bigValue = kmhText(windSpeedMs),
                    label = stringResource(R.string.wind)
                )
                Divider(color = MaterialTheme.colorScheme.onPrimary)
                WindMetric(
                    bigValue = kmhText(windGustMs),
                    label = stringResource(R.string.wind_streak)
                )
            }
            Spacer(Modifier.width(12.dp))
            WindCompass(
                directionDeg = windDirectionDeg,
                modifier = Modifier.size(120.dp),
                diameter = 120.dp,
                showLabels = true
            )
        }
    }
}

@Composable
private fun WindMetric(
    bigValue: String,
    label: String,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = bigValue,
                style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onPrimary
            )
            Text(
                text = "km/h  $label",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
        Spacer(Modifier.width(24.dp))
    }
}

private fun kmhText(ms: Double?): String {
    if (ms == null) return "—"
    val kmh = ms * 3.6
    return kmh.toInt().toString()
}



@Preview(
    name = "WindSection • Light",
    showBackground = true,
    backgroundColor = 0xFF1472DB
)
@Composable
private fun WindSectionPreviewLight() {
    Surface(color = MaterialTheme.colorScheme.background) {
        Column(Modifier.padding(16.dp)) {
            WindSection(
                windSpeedMs = 5.8,
                windGustMs = 12.3,
                windDirectionDeg = 120f
            )
        }
    }
}


