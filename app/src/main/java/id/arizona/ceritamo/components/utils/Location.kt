package id.arizona.ceritamo.components.utils

import android.content.Context
import android.location.Geocoder

/**
 * Created by: Muhammad Jafar
 * At: 04.09.25
 * Reach me: 131.powerfull@gmail.com
 */

@Suppress("DEPRECATION")
fun Context.parseAddressLocation(
    lat: Double,
    lon: Double
): String =
    when {
        lat in -90.0..90.0 && lon in -180.0..180.0 -> {
            val geocoder = Geocoder(this)
            val geoLocation = geocoder.getFromLocation(lat, lon, 1)

            if (geoLocation?.isNotEmpty() ?: false) {
                val location = geoLocation[0]
                val fullAddress = location?.getAddressLine(0)
                StringBuilder("").append(fullAddress).toString()
            } else "📌 Location Unknown"
        }

        else -> "📌 Location Unknown"
    }
