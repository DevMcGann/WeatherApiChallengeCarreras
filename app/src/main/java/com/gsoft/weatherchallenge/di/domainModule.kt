package com.gsoft.weatherchallenge.di

import com.gsoft.weatherchallenge.domain.usecase.GetCurrentWeatherUseCase
import org.koin.dsl.module

val domainModule = module {
    factory { GetCurrentWeatherUseCase(get()) }
}
