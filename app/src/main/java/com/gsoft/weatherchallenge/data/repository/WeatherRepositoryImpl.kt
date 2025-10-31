package com.gsoft.weatherchallenge.data.repository

import com.gsoft.weatherchallenge.core.AppDispatchers
import com.gsoft.weatherchallenge.data.remote.WeatherApi
import com.gsoft.weatherchallenge.data.remote.dto.WeatherResponseDto
import com.gsoft.weatherchallenge.data.remote.mapper.toDomain
import com.gsoft.weatherchallenge.data.validator.WeatherDtoValidator
import com.gsoft.weatherchallenge.domain.model.Weather
import com.gsoft.weatherchallenge.domain.repository.WeatherError
import com.gsoft.weatherchallenge.domain.repository.WeatherRepository
import com.gsoft.weatherchallenge.domain.repository.WeatherResult
import io.ktor.client.call.body
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.withContext
import kotlinx.serialization.SerializationException
import java.io.IOException
import java.net.UnknownHostException
import io.ktor.serialization.JsonConvertException



class WeatherRepositoryImpl(
    private val api: WeatherApi,
    private val dispatchers: AppDispatchers
) : WeatherRepository {

    override suspend fun getCurrentWeather(lat: Double, lon: Double): WeatherResult<Weather> =
        withContext(dispatchers.io) {
            try {
                val resp = api.getCurrentWeatherRaw(lat, lon)
                val code = resp.status.value

                if (code in 200..299) {
                    val dto: WeatherResponseDto = resp.body()
                    if (!WeatherDtoValidator.isComplete(dto)) {
                        return@withContext WeatherResult.Failure(WeatherError.IncompleteData)
                    }
                    return@withContext WeatherResult.Success(dto.toDomain())
                } else {
                    val raw = runCatching { resp.bodyAsText() }.getOrNull()
                    return@withContext WeatherResult.Failure(
                        WeatherError.Http(code, raw ?: "HTTP $code")
                    )
                }
            } catch (e: JsonConvertException) {
                WeatherResult.Failure(WeatherError.Serialization(e))
            } catch (e: SerializationException) {
                WeatherResult.Failure(WeatherError.Serialization(e))
            } catch (e: UnknownHostException) {
                WeatherResult.Failure(WeatherError.Network)
            } catch (e: IOException) {
                WeatherResult.Failure(WeatherError.Network)
            } catch (t: Throwable) {
                WeatherResult.Failure(WeatherError.Unknown(t))
            }
        }
}
