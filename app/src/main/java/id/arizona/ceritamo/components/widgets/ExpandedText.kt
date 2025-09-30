package id.arizona.ceritamo.components.widgets

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import id.arizona.ceritamo.components.units.LSpace
import id.arizona.ceritamo.components.units.SSpace

/**
 * Created by: Muhammad Jafar
 * At: 31.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun ExpandedText(
    startText: String,
    leftText: String,
) {
    var isExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { isExpanded = !isExpanded }
            .wrapContentHeight()
            .padding(LSpace),
        verticalArrangement = Arrangement.spacedBy(LSpace)
    ) {
        Text(
            modifier = Modifier.padding(vertical = SSpace),
            text = startText,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.SemiBold
        )

        AnimatedVisibility(isExpanded) {
            Text(
                text = leftText,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }

}
