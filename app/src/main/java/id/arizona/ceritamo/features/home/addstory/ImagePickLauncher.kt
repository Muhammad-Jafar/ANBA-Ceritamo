package id.arizona.ceritamo.features.home.addstory

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.arizona.ceritamo.R
import id.arizona.ceritamo.components.icons.CIcons
import id.arizona.ceritamo.components.units.LSpacer
import id.arizona.ceritamo.components.units.MIconSize
import id.arizona.ceritamo.components.units.SSpacer
import id.arizona.ceritamo.components.widgets.CBaseBottomSheetDialog

/**
 * Created by: Muhammad Jafar
 * At: 31.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun ImagePickDialog(
    isPopup: Boolean,
    onDismiss: () -> Unit = {},
    onCameraIntent: () -> Unit = {},
    onGalleryIntent: () -> Unit = {},
    onStorageIntent: () -> Unit = {}
) {
    val bottomsheetState = rememberModalBottomSheetState()

    if (isPopup) {
        CBaseBottomSheetDialog(
            bottomSheetState = bottomsheetState,
            onDissmiss = onDismiss
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
            ) {
                IntentPickItem(
                    label = R.string.add_story_screen_text_camera,
                    desc = R.string.add_story_screen_text_camera_desc,
                    icon = CIcons.camera,
                    isLine = true,
                    onSelected = { onCameraIntent() }
                )
                IntentPickItem(
                    label = R.string.add_story_screen_text_gallery,
                    desc = R.string.add_story_screen_text_gallery_desc,
                    icon = CIcons.gallery,
                    isLine = true,
                    onSelected = { onGalleryIntent() }
                )
                IntentPickItem(
                    label = R.string.add_story_screen_text_storage,
                    desc = R.string.add_story_screen_text_storage_desc,
                    icon = CIcons.file,
                    onSelected = { onStorageIntent() }
                )
                LSpacer()
            }
        }
    }

}

@Composable
private fun IntentPickItem(
    modifier: Modifier = Modifier,
    @StringRes label: Int,
    @StringRes desc: Int,
    @DrawableRes icon: Int,
    isLine: Boolean = false,
    onSelected: () -> Unit = {},
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                onClick = { onSelected() }
            )
            .then(modifier),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        LSpacer()
        Icon(
            modifier = Modifier.size(MIconSize),
            painter = painterResource(id = icon),
            contentDescription = null
        )
        LSpacer()
        Column {
            SSpacer()
            Text(
                text = stringResource(id = label),
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
            )
            SSpacer()
            Text(
                text = stringResource(id = desc),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
            )
            SSpacer()
            if (isLine) {
                HorizontalDivider(
                    modifier = Modifier.fillMaxWidth(),
                    thickness = 2.dp,
                    color = MaterialTheme.colorScheme.surfaceVariant
                )
            }
        }
        LSpacer()
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewIntentPickItem() =
    IntentPickItem(
        label = R.string.add_story_screen_text_camera,
        desc = R.string.add_story_screen_text_desc,
        icon = CIcons.camera,
        isLine = true
    )
