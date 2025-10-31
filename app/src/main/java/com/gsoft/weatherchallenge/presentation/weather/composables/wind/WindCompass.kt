@file:Suppress("MagicNumber")

package com.gsoft.weatherchallenge.presentation.weather.composables.wind

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.*

@Composable
fun WindCompass(
    directionDeg: Float?,
    modifier: Modifier = Modifier,
    diameter: Dp = 120.dp,
    showLabels: Boolean = true
) {
    val animDeg by animateFloatAsState(
        targetValue = (directionDeg ?: 0f).normalize0_360(),
        label = "wind-bearing"
    )

    val bg = MaterialTheme.colorScheme.primary.copy(alpha = 0.10f)
    val fg = MaterialTheme.colorScheme.onPrimary
    val stroke = fg.copy(alpha = 0.35f)
    val accent = fg

    Box(
        modifier = modifier.size(diameter),
        contentAlignment = Alignment.Center
    ) {
        Canvas(Modifier.fillMaxSize()) {
            // OJO: este 'size' es el del DrawScope (px)
            val radius = size.minDimension / 2f
            val rOuter = radius * 0.95f
            val rTicksMajor = rOuter * 0.92f
            val rTicksMinor = rOuter * 0.96f
            val rInner = rOuter * 0.78f
            val center = Offset(size.width / 2f, size.height / 2f)

            // Anillo exterior
            drawCircle(color = bg, radius = rOuter, center = center)
            drawCircle(color = stroke, radius = rOuter, style = Stroke(width = 2f), center = center)

            // Ticks cada 10° (mayor cada 30°)
            for (deg in 0 until 360 step 10) {
                val rad = deg.toRadians()
                val isMajor = deg % 30 == 0
                val rStart = if (isMajor) rTicksMajor else rTicksMinor
                val rEnd = rOuter
                val p1 = polar(center, rStart, rad)
                val p2 = polar(center, rEnd, rad)
                drawLine(
                    color = stroke,
                    start = p1, end = p2,
                    strokeWidth = if (isMajor) 3f else 1.5f,
                    cap = StrokeCap.Round
                )
            }

            // Aguja
            directionDeg?.let {
                val theta = animDeg.toRadians()
                val tip = polar(center, rInner, theta)
                drawLine(color = accent, start = center, end = tip, strokeWidth = 6f, cap = StrokeCap.Round)

                val headSize = rInner * 0.08f
                val left = polar(tip, headSize, theta + (PI / 2).toFloat())
                val right = polar(tip, headSize, theta - (PI / 2).toFloat())
                val head = Path().apply {
                    moveTo(tip.x, tip.y); lineTo(left.x, left.y); lineTo(right.x, right.y); close()
                }
                drawPath(head, color = accent)
            }

            // Círculo interior
            drawCircle(color = stroke, radius = rInner, style = Stroke(width = 2f), center = center)
        }

        if (showLabels) {
            CardinalLabels(color = MaterialTheme.colorScheme.onPrimary, padding = 8.dp)
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            val valueText = directionDeg?.normalize0_360()?.roundToInt()?.let { "$it°" } ?: "—"
            Text(valueText, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onPrimary)
            Text(directionDeg?.let { bearingToCardinal(it).lowercase() } ?: "—",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onPrimary)
        }
    }
}


@Composable
private fun CardinalLabels(color: Color, padding: Dp) {
    Box(Modifier.fillMaxSize()) {
        Text("N", color = color, style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.align(Alignment.TopCenter).padding(top = padding))
        Text("S", color = color, style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = padding))
        Text("W", color = color, style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.align(Alignment.CenterStart).padding(start = padding))
        Text("E", color = color, style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.align(Alignment.CenterEnd).padding(end = padding))
    }
}

private fun Float.normalize0_360(): Float { var v = this % 360f; if (v < 0f) v += 360f; return v }
private fun Int.toRadians(): Float = (this * PI / 180f).toFloat()
private fun Float.toRadians(): Float = (this * PI / 180f).toFloat()
private fun polar(c: Offset, r: Float, t: Float) = Offset(c.x + r * sin(t), c.y - r * cos(t))
private fun bearingToCardinal(deg: Float): String {
    val dirs = arrayOf("N","NNE","NE","ENE","E","ESE","SE","SSE","S","SSW","SW","WSW","W","WNW","NW","NNW")
    val idx = ((deg.normalize0_360() / 22.5f).roundToInt()) % 16
    return dirs[idx]
}

