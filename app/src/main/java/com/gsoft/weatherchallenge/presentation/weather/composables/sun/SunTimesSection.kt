// presentation/weather/composables/sun/SunTimesSection.kt
package com.gsoft.weatherchallenge.presentation.weather.composables.sun

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.gsoft.weatherchallenge.R
import com.gsoft.weatherchallenge.ui.theme.AppBlue
import java.time.Instant
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun SunTimesSection(
    sunriseEpochSec: Long?,
    sunsetEpochSec: Long?,
    tzOffsetSeconds: Int?,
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
        // Título
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.sunrise),
                contentDescription = stringResource(R.string.sunset),
                tint = MaterialTheme.colorScheme.onPrimary
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.sunset_title),
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onPrimary
            )
        }

        Divider(color = MaterialTheme.colorScheme.onPrimary)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Izquierda: Anochece
            SunItem(
                icon = R.drawable.amanecer,
                label = stringResource(R.string.sunset),
                time = formatHm(sunsetEpochSec, tzOffsetSeconds),
                modifier = Modifier.weight(1f)
            )

            Spacer(Modifier.width(16.dp))

            // Derecha: Amanece
            SunItem(
                icon = R.drawable.sundown,
                label =  stringResource(R.string.sunrise),
                time = formatHm(sunriseEpochSec, tzOffsetSeconds),
                modifier = Modifier.weight(1f),
                alignEnd = true
            )
        }
    }
}

@Composable
private fun SunItem(
    icon: Int,
    label: String,
    time: String,
    modifier: Modifier = Modifier,
    alignEnd: Boolean = false
) {
    Column(
        modifier = modifier,
        horizontalAlignment = if (alignEnd) Alignment.End else Alignment.Start
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(icon),
                contentDescription = label,
                tint = MaterialTheme.colorScheme.onPrimary
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
        Spacer(Modifier.height(6.dp))
        Text(
            text = time,
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onPrimary
        )
    }
}

@RequiresApi(Build.VERSION_CODES.O)
private fun formatHm(epochSeconds: Long?, tzOffsetSeconds: Int?): String {
    if (epochSeconds == null) return "—:—"
    val offset = ZoneOffset.ofTotalSeconds(tzOffsetSeconds ?: 0)
    val instant = Instant.ofEpochSecond(epochSeconds)
    val formatter = DateTimeFormatter.ofPattern("HH:mm")
    return formatter.format(instant.atOffset(offset))
}
