package id.arizona.ceritamo.features.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import id.arizona.ceritamo.components.icons.CIcons
import id.arizona.ceritamo.components.units.AdaptiveSmallViewSize
import id.arizona.ceritamo.components.units.FullyRounded
import id.arizona.ceritamo.components.units.LSpace
import id.arizona.ceritamo.components.units.LargeRounded
import id.arizona.ceritamo.models.session.User

/**
 * Created by: Muhammad Jafar
 * At: 31.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun ProfileHeader(
    user: User
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(LargeRounded)
            .padding(LSpace),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(LSpace)
    ) {
        Image(
            modifier = Modifier
                .size(AdaptiveSmallViewSize)
                .background(
                    color = MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = .8F),
                    shape = FullyRounded
                )
                .clip(FullyRounded),
            painter = painterResource(CIcons.profile),
            contentDescription = null,
        )
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = user.name.ifBlank { "Anonim" },
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                text = user.email.ifBlank { "No email provided" },
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
