package com.gsoft.weatherchallenge.core.coroutines

import com.gsoft.weatherchallenge.core.AppDispatchers
import kotlinx.coroutines.test.StandardTestDispatcher

class TestDispatchers : AppDispatchers {
    private val test = StandardTestDispatcher()
    override val io = test
    override val main = test
    override val default = test
}
