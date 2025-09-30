package id.arizona.ceritamo.features.home.addstory

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import coil3.request.placeholder
import com.google.android.gms.location.LocationServices
import id.arizona.ceritamo.R
import id.arizona.ceritamo.components.icons.CIcons
import id.arizona.ceritamo.components.units.AdaptiveMediumViewSize
import id.arizona.ceritamo.components.units.AdaptiveSmallViewSize
import id.arizona.ceritamo.components.units.LSpace
import id.arizona.ceritamo.components.units.LSpacer
import id.arizona.ceritamo.components.units.LargeRounded
import id.arizona.ceritamo.components.units.SSpacer
import id.arizona.ceritamo.components.units.XLSpacer
import id.arizona.ceritamo.components.utils.parseAddressLocation
import id.arizona.ceritamo.components.widgets.CCardWrapper
import id.arizona.ceritamo.components.widgets.CLoadingButton
import id.arizona.ceritamo.components.widgets.CScaffoldScreen
import id.arizona.ceritamo.components.widgets.CSnackbar
import id.arizona.ceritamo.components.widgets.CTextField
import id.arizona.ceritamo.components.widgets.bounceClick
import id.arizona.ceritamo.components.widgets.rememberGpsEnable
import id.arizona.ceritamo.components.widgets.rememberMediaLauncher
import id.arizona.ceritamo.components.widgets.vibrate
import id.arizona.ceritamo.features.home.HomeScreenState
import id.arizona.ceritamo.features.home.HomeViewModel
import org.koin.compose.viewmodel.koinViewModel

/**
 * Created by: Muhammad Jafar
 * At: 31.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun AddStoryScreen(
    modifier: Modifier = Modifier,
    goback: () -> Unit = {},
    gotoHome: () -> Unit = {},
) {
    val viewModel = koinViewModel<HomeViewModel>()
    val state by viewModel.container.stateFlow.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val mediaLauncher =
        rememberMediaLauncher(context) { uri ->
            viewModel.getImageUri(context, uri)
        }
    val fusedLocation =
        remember {
            LocationServices.getFusedLocationProviderClient(context)
        }
    val enableGps =
        rememberGpsEnable {
            with(viewModel) {
                setLocation()
                getMyLocation(fusedLocation)
            }
        }

    CScaffoldScreen(
        modifier = Modifier.then(modifier),
        isNeedKeyboard = true,
        goback = goback,
        action = { gotoHome() }
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(
                modifier = Modifier.weight(.9F),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Top,
            ) {
                CCardWrapper(
                    modifier = Modifier
                        .testTag("toChooseImagePicker")
                        .height(AdaptiveMediumViewSize + AdaptiveSmallViewSize)
                        .bounceClick { viewModel.showBottomsheet() }
                ) {
                    Column(
                        modifier = Modifier.fillMaxHeight(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                    ) {
                        if (state.imageUri != null) {
                            AsyncImage(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("postImageView")
                                    .height(AdaptiveMediumViewSize + AdaptiveSmallViewSize)
                                    .clip(LargeRounded),
                                model = ImageRequest
                                    .Builder(context)
                                    .data(state.imageUri)
                                    .placeholder(R.drawable.image)
                                    .crossfade(true)
                                    .build(),
                                contentScale = ContentScale.FillWidth,
                                contentDescription = null
                            )
                        } else {
                            ImageUploadedViewstub()
                        }
                    }
                }

                XLSpacer()
                AddDescription(
                    description = state.description,
                    onDescription = { viewModel.setDescription(it) }
                )
                AddLocation(
                    state = state,
                    onChecked = { enableGps() }
                )
            }

            CLoadingButton(
                modifier = Modifier.testTag("postButton"),
                title = R.string.add_story_screen_send_button,
                animateLoading = state.isLoading,
                isEnable = state.description.text.isNotBlank()
                        && state.imageFile?.exists() == true,
                onClick = { viewModel.postStory(gotoHome) }
            )
            LSpacer()
        }

        ImagePickDialog(
            isPopup = state.isPostStoryDialog,
            onDismiss = { viewModel.showBottomsheet() },
            onCameraIntent = { mediaLauncher.launchCamera() },
            onGalleryIntent = { mediaLauncher.launchGallery() },
            onStorageIntent = { mediaLauncher.launchInternalStorage() }
        )
    }

    CSnackbar(
        isShow = state.snackbar,
        message = state.message,
        onDismiss = { viewModel.showSnackbar() }
    )
    context.vibrate(state.snackbar)

    BackHandler { goback() }
}

@Composable
private fun AddDescription(
    description: TextFieldValue,
    onDescription: (TextFieldValue) -> Unit
) {
    Text(
        modifier = Modifier.fillMaxWidth(),
        text = stringResource(R.string.add_story_screen_text_desc),
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.onSurface,
        fontWeight = FontWeight.Medium,
        textAlign = TextAlign.Start
    )
    SSpacer()
    CTextField(
        value = description,
        testTag = "descriptionTextField",
        placeholder = R.string.add_story_screen_textfield_desc,
        onValueChange = { onDescription(it) },
        maxLines = 4
    )

}

@Composable
private fun AddLocation(
    state: HomeScreenState,
    onChecked: (Boolean) -> Unit,
) {
    val context = LocalContext.current
    val myLocation = state.myLocation

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = LSpace),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.add_story_screen_text_location),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Start
        )

        Switch(
            checked = state.isUserLocationChecked,
            onCheckedChange = { onChecked(it) },
            thumbContent = {
                if (state.isUserLocationChecked) {
                    Icon(
                        imageVector = Icons.Filled.Check,
                        contentDescription = null,
                        modifier = Modifier.size(SwitchDefaults.IconSize),
                    )
                }
            }
        )
    }

    AnimatedVisibility(
        visible = state.isUserLocationChecked,
    ) {
        when {
            state.isUserLocationChecked -> {
                when (myLocation) {
                    null -> Text(
                        modifier = Modifier.fillMaxWidth(),
                        text = "Getting address..",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Medium,
                        textAlign = TextAlign.Start,
                        maxLines = 1,
                    )

                    else -> {
                        val address =
                            context.parseAddressLocation(myLocation.latitude, myLocation.longitude)

                        Text(
                            text = address,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Medium,
                            maxLines = 3,
                        )
                    }
                }
            }

            else -> {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = "Location not available..",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Start,
                    maxLines = 1,
                )
            }

        }
    }
}

@Composable
private fun ImageUploadedViewstub() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Image(
            modifier = Modifier
                .fillMaxWidth()
                .height(AdaptiveSmallViewSize)
                .clip(LargeRounded),
            painter = painterResource(CIcons.addPhoto),
            alpha = .4F,
            contentDescription = null,
        )
        Text(
            text = stringResource(R.string.add_story_screen_text_upload_image),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = FontWeight.SemiBold
        )
    }

}
