package com.gsoft.weatherchallenge

import android.app.Application
import com.gsoft.weatherchallenge.di.coreModule
import com.gsoft.weatherchallenge.di.dataModule
import com.gsoft.weatherchallenge.di.domainModule
import com.gsoft.weatherchallenge.di.locationModule
import com.gsoft.weatherchallenge.di.networkModule
import com.gsoft.weatherchallenge.di.presentationModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class WeatherApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@WeatherApp)
            modules(

                networkModule,
                coreModule,
                dataModule,
                domainModule,
                presentationModule,
                locationModule
            )
        }
    }
}
