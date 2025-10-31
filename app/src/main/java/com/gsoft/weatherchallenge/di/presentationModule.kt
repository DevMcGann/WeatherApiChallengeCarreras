package com.gsoft.weatherchallenge.di

import com.gsoft.weatherchallenge.presentation.weather.WeatherViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val presentationModule = module {
    viewModel { WeatherViewModel(get(), get()) }
}

