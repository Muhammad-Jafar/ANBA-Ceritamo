package id.arizona.ceritamo.features.home.dashboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import id.arizona.ceritamo.components.icons.CIcons
import id.arizona.ceritamo.components.units.LSpace
import id.arizona.ceritamo.components.units.MIconSize
import id.arizona.ceritamo.components.units.SSpace
import id.arizona.ceritamo.components.widgets.CIconButton
import id.arizona.ceritamo.R
import id.arizona.ceritamo.components.units.SSpacer

/**
 * Created by: Muhammad Jafar
 * At: 29.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun HomeHeader(
    modifier: Modifier = Modifier,
    gotoProfile: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = LSpace, vertical = SSpace)
            .then(modifier),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Image(
                modifier = Modifier.size(MIconSize),
                painter = painterResource(CIcons.appIcon),
                contentDescription = null
            )
            SSpacer()
            Text(
                text = stringResource(id = R.string.app_name),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Bold
            )
        }
        CIconButton(
            modifier = Modifier
                .testTag("profileButton"),
            icon = CIcons.setting,
            onClick = { gotoProfile() },
        )
    }
    HorizontalDivider(
        thickness = 2.dp,
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
    )
}
