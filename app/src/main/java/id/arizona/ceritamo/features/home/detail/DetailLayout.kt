package id.arizona.ceritamo.features.home.detail

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import id.arizona.ceritamo.R
import id.arizona.ceritamo.components.units.AdaptiveMediumViewSize
import id.arizona.ceritamo.components.units.ButtonDefaultSize
import id.arizona.ceritamo.components.units.LSpace
import id.arizona.ceritamo.components.units.MSpacer
import id.arizona.ceritamo.components.units.OnboardingSize
import id.arizona.ceritamo.components.units.SSpace
import id.arizona.ceritamo.components.utils.getTimeUploaded
import id.arizona.ceritamo.components.utils.parseAddressLocation
import id.arizona.ceritamo.components.widgets.ShimmerImage
import id.arizona.ceritamo.models.responses.Story

/**
 * Created by: Muhammad Jafar
 * At: 30.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun DetailLayoutLoading() {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        ShimmerImage(
            modifier = Modifier
                .fillMaxWidth()
                .height(OnboardingSize + OnboardingSize)
        )

        Column(
            modifier = Modifier
                .padding(LSpace),
            verticalArrangement = Arrangement.spacedBy(LSpace),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ShimmerImage(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(ButtonDefaultSize)
            )

            ShimmerImage(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(AdaptiveMediumViewSize)
            )
        }
    }

}

@Composable
fun DetailLayoutFilled(
    story: Story,
    goback: () -> Unit,
) {
    val context = LocalContext.current
    val haveLocation = story.lon != null && story.lat != null

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Box {
            AsyncImage(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(OnboardingSize + OnboardingSize),
                model = ImageRequest
                    .Builder(context)
                    .data(story.photoUrl)
                    .crossfade(true)
                    .build(),
                contentScale = ContentScale.Crop,
                contentDescription = null
            )
            DetailHeader(goback = goback)
        }

        Column(
            modifier = Modifier
                .padding(LSpace)
                .align(Alignment.Start),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = SSpace),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    modifier = Modifier.weight(1F),
                    text = story.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = context.getTimeUploaded(story.createdAt),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            AnimatedVisibility(
                visible = haveLocation
            ) {
                if (haveLocation) {
                    val address =
                        context.parseAddressLocation(story.lat, story.lon)

                    Text(
                        text = address,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            MSpacer()
            Text(
                text = story.description,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }

    }
}

@Composable
fun DetailLayoutError() {
    Text(
        text = stringResource(R.string.home_screen_net_error),
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurface,
    )
}
