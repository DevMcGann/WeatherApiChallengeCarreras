package com.gsoft.weatherchallenge.di

import android.location.LocationManager
import com.gsoft.weatherchallenge.core.AppDispatchers
import com.gsoft.weatherchallenge.core.AppDispatchersImpl
import com.gsoft.weatherchallenge.core.location.AndroidLocationProvider
import com.gsoft.weatherchallenge.core.location.LocationProvider
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val coreModule = module {
    single<AppDispatchers> { AppDispatchersImpl() }
    single { androidContext().getSystemService(LocationManager::class.java) }
    single<LocationProvider> { AndroidLocationProvider(androidContext(), get()) }
}
