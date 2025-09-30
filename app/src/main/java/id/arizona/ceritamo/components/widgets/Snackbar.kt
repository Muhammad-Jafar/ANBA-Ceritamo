package id.arizona.ceritamo.components.widgets

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Density
import id.arizona.ceritamo.components.icons.CIcons
import id.arizona.ceritamo.components.units.LSpace
import id.arizona.ceritamo.components.units.MediumRounded

/**
 * Created by: Muhammad Jafar
 * At: 29.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun CSnackbar(
    isShow: Boolean,
    message: String,
    onDismiss: () -> Unit = {}
) {
    AnimatedVisibility(
        visible = isShow,
        enter = slideInVertically(initialOffsetY = { -40 })
                + fadeIn(initialAlpha = .3F),
        exit = slideOutVertically()
                + fadeOut()
    ) {
        Snackbar(
            modifier = Modifier
                .statusBarsPadding()
                .padding(LSpace),
            containerColor = MaterialTheme.colorScheme.surfaceContainer,
            contentColor = MaterialTheme.colorScheme.onSurface,
            shape = MediumRounded,
        ) {
            CompositionLocalProvider(
                LocalDensity provides Density(
                    density = LocalDensity.current.density,
                    fontScale = LocalDensity.current.fontScale.coerceIn(1F, 1.25F),
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = LSpace),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        modifier = Modifier.weight(1F),
                        text = message,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    IconButton(
                        onClick = { onDismiss() }
                    ) {
                        Icon(
                            painter = painterResource(CIcons.close),
                            contentDescription = null
                        )
                    }
                }
            }
        }
    }
}
