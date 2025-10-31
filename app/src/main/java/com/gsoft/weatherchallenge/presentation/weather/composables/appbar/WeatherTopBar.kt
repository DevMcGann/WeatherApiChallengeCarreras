package com.gsoft.weatherchallenge.presentation.weather.composables.appbar

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.gsoft.weatherchallenge.ui.theme.AppBlue

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun WeatherTopBar(
    locationLabel: String,
    modifier: Modifier = Modifier,
    onSettingsClick: () -> Unit = {},
    onCurrentLocationClick: () -> Unit = {},
    onSearchClick: () -> Unit = {},
    onShareClick: () -> Unit = {},
) {
    Column(
        modifier = Modifier.padding(top = 45.dp)
    ) {
        NavDots()
        Row(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            IconButton(
                onClick = onSettingsClick,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Outlined.Settings,
                    contentDescription = "Configuración",
                    tint = MaterialTheme.colorScheme.onPrimary
                )
            }

            Spacer(Modifier.width(8.dp))

            LocationSearchPill(
                label = locationLabel,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                onCurrentLocationClick = onCurrentLocationClick,
                onSearchClick = onSearchClick
            )

            Spacer(Modifier.width(8.dp))

            IconButton(
                onClick = onShareClick,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Outlined.Share,
                    contentDescription = "Compartir",
                    tint = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
    }
}



@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true)
@Composable
fun previewAppbar(){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = AppBlue),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        WeatherTopBar(
            locationLabel = "Buenos Aires",
            onSettingsClick = {},
            onCurrentLocationClick = {},
            onSearchClick = {},
            onShareClick = {}
        )
    }

}