package com.gsoft.weatherchallenge.presentation.weather.composables.appbar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.gsoft.weatherchallenge.R

@Composable
fun NavDots(){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 120.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Icon(
            painter = painterResource(R.drawable.near_me),
            contentDescription = "Usar mi ubicación",
            modifier = Modifier.size(16.dp),
            tint = MaterialTheme.colorScheme.onPrimary
        )

        Icon(
            painter = painterResource(R.drawable.fiber_manual_record),
            contentDescription = "Usar mi ubicación",
            modifier = Modifier.size(16.dp),
            tint = MaterialTheme.colorScheme.onPrimary
        )

        Icon(
            painter = painterResource(R.drawable.fiber_manual_record),
            contentDescription = "Usar mi ubicación",
            modifier = Modifier.size(16.dp),
            tint = MaterialTheme.colorScheme.onPrimary
        )
    }
}