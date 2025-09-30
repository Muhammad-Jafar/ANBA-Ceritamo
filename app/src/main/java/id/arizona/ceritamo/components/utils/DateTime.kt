package id.arizona.ceritamo.components.utils

import android.content.Context
import id.arizona.ceritamo.R
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

/**
 * Created by: Muhammad Jafar
 * At: 30.08.25
 * Reach me: 131.powerfull@gmail.com
 */

fun getCurrentDate() = Date()

fun parseUTCDate(timestamp: String): Date =
    try {
        val formatter = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
        formatter.timeZone = TimeZone.getTimeZone("UTC")
        formatter.parse(timestamp) as Date
    } catch (_: ParseException) {
        getCurrentDate()
    }

fun Context.getTimeUploaded(timestamp: String): String {
    val currentTime = getCurrentDate()
    val uploadTime = parseUTCDate(timestamp)
    val diff: Long = currentTime.time - uploadTime.time
    val seconds = diff / 1000
    val minutes = seconds / 60
    val hours = minutes / 60
    val days = hours / 24

    val label = when (minutes.toInt()) {
        0 -> "$seconds ${this.getString(R.string.second_ago)}"
        in 1..59 -> "$minutes ${this.getString(R.string.minutes_ago)}"
        in 60..1440 -> "$hours ${this.getString(R.string.hours_ago)}"
        else -> "$days ${this.getString(R.string.days_ago)}"
    }
    return label
}
