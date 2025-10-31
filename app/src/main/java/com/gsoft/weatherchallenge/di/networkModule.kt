package com.gsoft.weatherchallenge.di

import com.gsoft.weatherchallenge.BuildConfig
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.URLProtocol
import io.ktor.http.encodedPath
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import org.koin.dsl.module
import java.util.concurrent.TimeUnit

val networkModule = module {

    single {
        OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(20, TimeUnit.SECONDS)
            .writeTimeout(20, TimeUnit.SECONDS)
            .build()
    }

    single {
        HttpClient(OkHttp) {
            engine { config { preconfigured = get<OkHttpClient>() } }

            defaultRequest {
                url {
                    protocol = URLProtocol.HTTPS
                    host = "api.openweathermap.org"
                    encodedPath = "/data/2.5/"
                    parameters.append("appid", BuildConfig.OWM_API_KEY)
                    parameters.append("lang", BuildConfig.OWM_DEFAULT_LANG)
                    parameters.append("units", BuildConfig.OWM_DEFAULT_UNITS)
                }
            }

            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                        isLenient = true
                        explicitNulls = false
                    }
                )
            }
            install(Logging) {
                level = LogLevel.INFO
            }
        }
    }
}
