package id.arizona.ceritamo.components.widgets

import androidx.compose.animation.core.tween
import androidx.compose.animation.slideIn
import androidx.compose.animation.slideOut
import androidx.compose.ui.unit.IntOffset

/**
 * Created by: Muhammad Jafar
 * At: 28.08.25
 * Reach me: 131.powerfull@gmail.com
 */

val slideInHorizontalAnim =
    slideIn(
        animationSpec =
            tween(
                durationMillis = 500,
                delayMillis = 90
            ),
        initialOffset = { fullSize ->
            IntOffset(
                x = fullSize.width,
                y = 0
            )
        }
    )
val slideOutHorizontalAnim =
    slideOut(
        animationSpec =
            tween(
                durationMillis = 500,
                delayMillis = 90
            ),
        targetOffset = { fullSize ->
            IntOffset(
                x = -fullSize.width,
                y = 0
            )
        }
    )
val popEnterHorizontalAnim =
    slideIn(
        animationSpec =
            tween(
                durationMillis = 500,
                delayMillis = 90
            ),
        initialOffset = { fullSize ->
            IntOffset(
                x = -fullSize.width,
                y = 0
            )
        }
    )
val popExitHorizontalAnim =
    slideOut(
        animationSpec =
            tween(
                durationMillis = 500,
                delayMillis = 90
            ),
        targetOffset = { fullSize ->
            IntOffset(
                x = fullSize.width,
                y = 0
            )
        }
    )
