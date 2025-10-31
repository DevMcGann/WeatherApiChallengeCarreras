package com.gsoft.weatherchallenge.presentation.weather.composables.indicators

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun WeatherIndicatorsSection(
    pressure: Int,   // hPa
    clouds: Int,     // 0..100 %
    humidity: Int,   // 0..100 %
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IndicatorItem(
            label = "Presión",
            valueText = pressure.toString(),
            unitText = "hPa",
            percent = ((pressure - 950) / 100f).coerceIn(0f, 1f), // escala aprox 950–1050
            color = Color(0xFFFFC107)
        )
        IndicatorItem(
            label = "Nubes",
            valueText = "$clouds",
            unitText = "%",
            percent = (clouds / 100f).coerceIn(0f, 1f),
            color = Color(0xFFE53935)
        )
        IndicatorItem(
            label = "Humedad",
            valueText = "$humidity",
            unitText = "%",
            percent = (humidity / 100f).coerceIn(0f, 1f),
            color = Color(0xFF03A9F4)
        )
    }
}

@Composable
private fun IndicatorItem(
    label: String,
    valueText: String,
    unitText: String,
    percent: Float,
    color: Color
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        CircularIndicator(
            percent = percent,
            color = color,
            valueText = valueText,
            unitText = unitText,
            modifier = Modifier.size(64.dp)
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge.copy(
                color = MaterialTheme.colorScheme.onPrimary,
                fontWeight = FontWeight.Bold
            ),
            fontSize = 14.sp
        )
    }
}

/** Dibuja el arco y centra el número + unidad dentro del círculo */
@Composable
private fun CircularIndicator(
    percent: Float,
    color: Color,
    valueText: String,
    unitText: String,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokeWidth = 10f
            val arcSize = Size(size.width, size.height)

            // fondo
            drawArc(
                color = Color.White.copy(alpha = 0.2f),
                startAngle = 135f,
                sweepAngle = 270f,
                useCenter = false,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
                size = arcSize,
                topLeft = Offset(0f, 0f)
            )
            // progreso
            drawArc(
                color = color,
                startAngle = 135f,
                sweepAngle = 270f * percent,
                useCenter = false,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
                size = arcSize,
                topLeft = Offset(0f, 0f)
            )
        }

        // número centrado
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = valueText,
                color = MaterialTheme.colorScheme.onPrimary,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                lineHeight = 18.sp
            )
            Text(
                text = unitText,
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f),
                fontSize = 10.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewIndicators() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF1472DB))
            .padding(16.dp)
    ) {
        WeatherIndicatorsSection(
            pressure = 1018,
            clouds = 82,
            humidity = 34
        )
    }
}
