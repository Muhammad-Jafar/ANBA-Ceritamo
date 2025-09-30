package id.arizona.ceritamo.features.home.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import id.arizona.ceritamo.R
import id.arizona.ceritamo.components.units.MediumRounded
import id.arizona.ceritamo.components.utils.getTimeUploaded
import id.arizona.ceritamo.components.widgets.CCardWrapper
import id.arizona.ceritamo.components.widgets.ExpandedText
import id.arizona.ceritamo.components.widgets.ShimmerImage
import id.arizona.ceritamo.components.widgets.bounceClick
import id.arizona.ceritamo.models.responses.Story
import kotlin.random.Random

/**
 * Created by: Muhammad Jafar
 * At: 30.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun ItemLoading() {
    val height = Random.nextInt(300, 700).dp

    ShimmerImage(
        modifier = Modifier
            .fillMaxWidth()
            .height(height),
    )

}

@Composable
fun ItemFilled(
    story: Story,
    gotoDetail: (String) -> Unit,
) {
    val context = LocalContext.current
    val createdAt = "${stringResource(R.string.uploaded_on)} ${context.getTimeUploaded(story.createdAt)}"

    CCardWrapper(
        shape = MediumRounded
    ) {
        AsyncImage(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .background(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = MediumRounded
                )
                .bounceClick { gotoDetail(story.id) },
            model = ImageRequest
                .Builder(context)
                .data(story.photoUrl)
                .crossfade(true)
                .build(),
            contentScale = ContentScale.Crop,
            contentDescription = null
        )

        ExpandedText(
            startText = story.name,
            leftText = createdAt,
        )
    }
}

@Composable
fun ItemError() {
    Text(
        text = stringResource(R.string.home_screen_net_error),
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurface,
    )
}

@Composable
fun ItemEmpty() {
    Text(
        text = stringResource(R.string.home_screen_net_empty),
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurface,
    )
}
