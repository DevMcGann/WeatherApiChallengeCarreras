package com.gsoft.weatherchallenge

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.gsoft.weatherchallenge.presentation.weather.WeatherScreen
import com.gsoft.weatherchallenge.ui.theme.WeatherTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WeatherTheme(dynamicColor = false) {
                WeatherScreen()
            }
        }
    }
}

