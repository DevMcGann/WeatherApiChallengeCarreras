package com.gsoft.weatherchallenge.core.location

import android.annotation.SuppressLint
import android.content.Context
import android.location.Criteria
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import com.gsoft.weatherchallenge.domain.location.DeviceLocation
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withTimeout
import kotlin.coroutines.resume


interface LocationProvider {
    fun isLocationEnabled(): Boolean
    suspend fun getOneShotLocation(timeoutMs: Long = 10_000L): DeviceLocation?
}

class AndroidLocationProvider(
    private val context: Context,
    private val locationManager: LocationManager
) : LocationProvider {

    override fun isLocationEnabled(): Boolean {
        return if (Build.VERSION.SDK_INT >= 28) {
            locationManager.isLocationEnabled
        } else {
            try {
                Settings.Secure.getInt(
                    context.contentResolver,
                    Settings.Secure.LOCATION_MODE
                ) != Settings.Secure.LOCATION_MODE_OFF
            } catch (_: Exception) {
                false
            }
        }
    }

    @SuppressLint("MissingPermission")
    override suspend fun getOneShotLocation(timeoutMs: Long): DeviceLocation? {
        bestLastKnown()?.let { return it }
        return try {
            withTimeout(timeoutMs) { firstLocationUpdate() }
        } catch (_: TimeoutCancellationException) {
            null
        }
    }

    @SuppressLint("MissingPermission")
    private fun bestLastKnown(): DeviceLocation? {
        val providers = locationManager.getProviders(true).orEmpty()
        var best: Location? = null
        for (p in providers) {
            val loc = locationManager.getLastKnownLocation(p) ?: continue
            if (best == null) {
                best = loc
            } else {
                val newer = loc.time > best.time
                val moreAccurate = loc.accuracy < best.accuracy
                if (moreAccurate || newer) best = loc
            }
        }
        return best?.let { DeviceLocation(it.latitude, it.longitude) }
    }

    @SuppressLint("MissingPermission")
    private suspend fun firstLocationUpdate(): DeviceLocation =
        suspendCancellableCoroutine { cont ->
            val criteria = Criteria().apply {
                accuracy = Criteria.ACCURACY_COARSE
                isSpeedRequired = false
                isAltitudeRequired = false
                isBearingRequired = false
                powerRequirement = Criteria.POWER_LOW
            }
            val provider = locationManager.getBestProvider(criteria, true)
                ?: LocationManager.NETWORK_PROVIDER

            val listener = object : LocationListener {
                override fun onLocationChanged(location: Location) {
                    if (cont.isActive) {
                        cont.resume(DeviceLocation(location.latitude, location.longitude))
                    }
                }
                @Deprecated("Deprecated in Java")
                override fun onStatusChanged(provider: String?, status: Int, extras: Bundle?) {}
                override fun onProviderEnabled(provider: String) {}
                override fun onProviderDisabled(provider: String) {}
            }

            locationManager.requestLocationUpdates(provider, 0L, 0f, listener)

            cont.invokeOnCancellation {
                runCatching { locationManager.removeUpdates(listener) }
            }
        }
}