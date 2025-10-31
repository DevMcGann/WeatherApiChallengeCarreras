package com.gsoft.weatherchallenge.di

import android.content.Context
import android.location.LocationManager
import com.gsoft.weatherchallenge.core.location.AndroidLocationProvider
import com.gsoft.weatherchallenge.core.location.LocationProvider
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val locationModule = module {
    single<LocationManager> {
        androidContext().getSystemService(Context.LOCATION_SERVICE) as LocationManager
    }
    single<LocationProvider> {
        AndroidLocationProvider(androidContext(), get())
    }
}
