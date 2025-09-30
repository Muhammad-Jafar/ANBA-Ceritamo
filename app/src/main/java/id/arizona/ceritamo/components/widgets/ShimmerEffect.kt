package id.arizona.ceritamo.components.widgets

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import id.arizona.ceritamo.components.units.MediumRounded

/**
 * Created by: Muhammad Jafar
 * At: 30.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun ShimmerImage(
    modifier: Modifier = Modifier,
    baseColor: Color = Color.LightGray,
    minAlpha: Float = .2F,
    maxAlpha: Float = .6F,
    durationMillis: Int = 1_200,
    contentScale: ContentScale = ContentScale.Crop
) {
    val infiniteTransition = rememberInfiniteTransition(label = "shimmer")

    val alpha by infiniteTransition.animateFloat(
        initialValue = minAlpha,
        targetValue = maxAlpha,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alphaAnim"
    )

    Image(
        modifier = modifier
            .clip(MediumRounded),
        painter = ColorPainter(color = baseColor.copy(alpha = alpha)),
        contentDescription = null,
        contentScale = contentScale
    )
}
