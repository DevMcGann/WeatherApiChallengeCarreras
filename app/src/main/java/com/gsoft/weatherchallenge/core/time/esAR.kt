package com.gsoft.weatherchallenge.core.time
import android.os.Build
import androidx.annotation.RequiresApi
import java.time.*
import java.time.format.DateTimeFormatter
import java.util.Locale

private val esAR = Locale("es", "AR")
@RequiresApi(Build.VERSION_CODES.O)
private val formatter = DateTimeFormatter.ofPattern("d 'de' MMMM | HH:mm", esAR)

@RequiresApi(Build.VERSION_CODES.O)
fun formatDateTime(epochSeconds: Long, tzOffsetSeconds: Int): String {
    val instant = Instant.ofEpochSecond(epochSeconds)
    val zone = ZoneOffset.ofTotalSeconds(tzOffsetSeconds)
    return formatter.format(ZonedDateTime.ofInstant(instant, zone))
}