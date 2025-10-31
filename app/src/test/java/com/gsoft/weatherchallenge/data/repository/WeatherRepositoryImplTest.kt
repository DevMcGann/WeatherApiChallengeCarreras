package com.gsoft.weatherchallenge.data.repository

import com.gsoft.weatherchallenge.core.coroutines.TestDispatchers
import com.gsoft.weatherchallenge.data.remote.WeatherApi
import com.gsoft.weatherchallenge.domain.repository.WeatherError
import com.gsoft.weatherchallenge.domain.repository.WeatherResult
import com.gsoft.weatherchallenge.testing.MainDispatcherRule
import com.gsoft.weatherchallenge.testing.WeatherFixtures
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.MockRequestHandleScope
import io.ktor.client.engine.mock.respond
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.HttpRequestData
import io.ktor.client.request.HttpResponseData
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import java.net.UnknownHostException

class WeatherRepositoryImplTest {

    @get:Rule
    val mainRule = MainDispatcherRule()

    private fun clientWith(
        handler: suspend MockRequestHandleScope.(HttpRequestData) -> HttpResponseData
    ): HttpClient = HttpClient(MockEngine) {
        engine {
            addHandler { request -> handler(request) } // 👈 handler con receiver = this (scope)
        }
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true; isLenient = true; explicitNulls = false })
        }
    }

    @Test
    fun `Success - valid JSON mapea a domain`() = runTest {
        val client = clientWith {
            respond(
                content = WeatherFixtures.validJson,
                status = HttpStatusCode.OK,
                headers = headersOf("Content-Type", ContentType.Application.Json.toString())
            )
        }
        val api = WeatherApi(client)
        val repo = WeatherRepositoryImpl(api, TestDispatchers())

        val res = repo.getCurrentWeather(-0.85, 41.72)
        assertTrue(res is WeatherResult.Success)
        val data = (res as WeatherResult.Success).data
        assertEquals("Buur Gaabo", data.city)
        assertEquals("scattered clouds", data.description)
        assertEquals("03n", data.iconCode)
    }

    @Test
    fun `Failure - incomplete data`() = runTest {
        val client = clientWith {
            respond(
                content = WeatherFixtures.incompleteJson,
                status = HttpStatusCode.OK,
                headers = headersOf("Content-Type", ContentType.Application.Json.toString())
            )
        }
        val api = WeatherApi(client)
        val repo = WeatherRepositoryImpl(api, TestDispatchers())

        val res = repo.getCurrentWeather(-0.85, 41.72)
        assertTrue(res is WeatherResult.Failure)
        val err = (res as WeatherResult.Failure).error
        assertTrue(err is WeatherError.IncompleteData)
    }

    @Test
    fun `Failure - http 500`() = runTest {
        val client = clientWith {
            respond(
                content = """{"message": "server error"}""",
                status = HttpStatusCode.InternalServerError,
                headers = headersOf("Content-Type", ContentType.Application.Json.toString())
            )
        }
        val api = WeatherApi(client)
        val repo = WeatherRepositoryImpl(api, TestDispatchers())

        val res = repo.getCurrentWeather(-0.85, 41.72)
        assertTrue(res is WeatherResult.Failure)
        val err = (res as WeatherResult.Failure).error
        assertTrue(err is WeatherError.Http)
        assertEquals(500, (err as WeatherError.Http).code)
    }

    @Test
    fun `Failure - network UnknownHost`() = runTest {
        val engine = MockEngine { throw UnknownHostException("no internet") }
        val client = HttpClient(engine) {
            install(ContentNegotiation) { json(Json { ignoreUnknownKeys = true }) }
        }
        val api = WeatherApi(client)
        val repo = WeatherRepositoryImpl(api, TestDispatchers())

        val res = repo.getCurrentWeather(-0.85, 41.72)
        assertTrue(res is WeatherResult.Failure)
        assertTrue((res as WeatherResult.Failure).error is WeatherError.Network)
    }

    @Test
    fun `Failure - serialization malformed json`() = runTest {
        val client = clientWith {
            respond(
                content = WeatherFixtures.malformedJson,
                status = HttpStatusCode.OK,
                headers = headersOf("Content-Type", ContentType.Application.Json.toString())
            )
        }
        val api = WeatherApi(client)
        val repo = WeatherRepositoryImpl(api, TestDispatchers())

        val res = repo.getCurrentWeather(-0.85, 41.72)
        assertTrue(res is WeatherResult.Failure)
        assertTrue((res as WeatherResult.Failure).error is WeatherError.Serialization)
    }
}
