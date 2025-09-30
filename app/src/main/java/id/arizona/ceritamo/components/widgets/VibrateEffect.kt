package id.arizona.ceritamo.components.widgets

import android.content.Context
import android.content.Context.VIBRATOR_MANAGER_SERVICE
import android.content.Context.VIBRATOR_SERVICE
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager

/**
 * Created by: Muhammad Jafar
 * At: 01.09.25
 * Reach me: 131.powerfull@gmail.com
 */

fun Context.vibrate(
    isVibrate: Boolean = false
) {
    when {
        // API 31+ (Android 12): use VibratorManager
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val vibratorManager =
                getSystemService(VIBRATOR_MANAGER_SERVICE) as VibratorManager

            if (isVibrate) {
                vibratorManager.defaultVibrator
                    .vibrate(VibrationEffect.createOneShot(300L, VibrationEffect.DEFAULT_AMPLITUDE))
            }
        }
        // API 29–30 (Android 10–11): use predefined effect
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q -> {
            @Suppress("DEPRECATION")
            val vibrator = getSystemService(VIBRATOR_SERVICE) as Vibrator

            if (isVibrate) {
                vibrator.vibrate(
                    VibrationEffect.createPredefined(VibrationEffect.EFFECT_TICK)
                )
            }
        }
        // API 26–28 (Android 8–9): cuma bisa oneShot
        else -> {
            @Suppress("DEPRECATION")
            val vibrator = getSystemService(VIBRATOR_SERVICE) as Vibrator

            if (isVibrate) {
                vibrator.vibrate(
                    VibrationEffect.createOneShot(
                        300L,
                        VibrationEffect.DEFAULT_AMPLITUDE
                    )
                )
            }
        }
    }

}
