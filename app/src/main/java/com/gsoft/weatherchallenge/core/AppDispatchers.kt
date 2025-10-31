package com.gsoft.weatherchallenge.core

interface AppDispatchers {
    val io: kotlin.coroutines.CoroutineContext
    val main: kotlin.coroutines.CoroutineContext
    val default: kotlin.coroutines.CoroutineContext
}

class AppDispatchersImpl : AppDispatchers {
    override val io = kotlinx.coroutines.Dispatchers.IO
    override val main = kotlinx.coroutines.Dispatchers.Main
    override val default = kotlinx.coroutines.Dispatchers.Default
}


