package com.gsoft.weatherchallenge.presentation.weather.composables.appbar

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.gsoft.weatherchallenge.core.time.formatDateTime

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DateTimeLabel(
    dtEpochSeconds: Long,
    tzOffsetSeconds: Int,
    modifier: Modifier = Modifier
) {
    val text = remember(dtEpochSeconds, tzOffsetSeconds) {
        formatDateTime(dtEpochSeconds, tzOffsetSeconds)
    }
    Row (
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 120.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.Center
    ){
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f),
            modifier = modifier
        )
    }
}