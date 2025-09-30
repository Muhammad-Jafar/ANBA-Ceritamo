package id.arizona.ceritamo.features.home.detail

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import id.arizona.ceritamo.R
import id.arizona.ceritamo.components.icons.CIcons
import id.arizona.ceritamo.components.units.LSpace
import id.arizona.ceritamo.components.units.SSpace
import id.arizona.ceritamo.components.widgets.CIconButton

/**
 * Created by: Muhammad Jafar
 * At: 30.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun DetailHeader(
    goback: () -> Unit,
) {
    Box(
        modifier = Modifier
            .statusBarsPadding()
            .fillMaxWidth()
            .padding(horizontal = LSpace, vertical = SSpace),
        contentAlignment = Alignment.Center,
    ) {
        CIconButton(
            modifier = Modifier.align(Alignment.CenterStart),
            icon = CIcons.arrowBack,
            onClick = { goback() }
        )
        Text(
            text = stringResource(R.string.detail_story_screen_title),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
    }

}
