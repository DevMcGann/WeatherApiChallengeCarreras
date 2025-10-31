package com.gsoft.weatherchallenge.di

import com.gsoft.weatherchallenge.data.remote.WeatherApi
import com.gsoft.weatherchallenge.data.repository.WeatherRepositoryImpl
import com.gsoft.weatherchallenge.domain.repository.WeatherRepository
import org.koin.dsl.module

val dataModule = module {
    single { WeatherApi(get()) }
    single<WeatherRepository> { WeatherRepositoryImpl(get(), get()) }
}
