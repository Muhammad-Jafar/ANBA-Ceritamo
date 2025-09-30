package id.arizona.ceritamo.features.home.dashboard.mapsview

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MapStyleOptions
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import id.arizona.ceritamo.R
import id.arizona.ceritamo.components.icons.CIcons
import id.arizona.ceritamo.components.units.AdaptiveMediumViewSize
import id.arizona.ceritamo.components.units.LSpace
import id.arizona.ceritamo.components.units.MapsButtonSize
import id.arizona.ceritamo.components.units.MediumRounded
import id.arizona.ceritamo.components.units.SSpace
import id.arizona.ceritamo.components.units.SSpacer
import id.arizona.ceritamo.components.units.XlSpace
import id.arizona.ceritamo.components.utils.parseAddressLocation
import id.arizona.ceritamo.components.widgets.bounceClick
import id.arizona.ceritamo.components.widgets.rememberGpsEnable
import id.arizona.ceritamo.features.home.HomeScreenState
import id.arizona.ceritamo.features.home.HomeViewModel
import id.arizona.ceritamo.features.home.dashboard.ItemError
import id.arizona.ceritamo.models.responses.Story
import org.koin.compose.viewmodel.koinViewModel

/**
 * Created by: Muhammad Jafar
 * At: 02.09.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun MapsLayoutFilled(
    state: HomeScreenState,
    viewModel: HomeViewModel = koinViewModel(),
    stories: List<Story>,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val positionState =
        rememberCameraPositionState {
            position = CameraPosition.fromLatLngZoom(state.defaultLocation, 4.2F)
        }
    val mapsProperties = MapProperties(
        mapStyleOptions = MapStyleOptions.loadRawResourceStyle(context, R.raw.map_style),
        maxZoomPreference = 12F,
        minZoomPreference = 2F
    )
    val uiSettings = MapUiSettings()

    Box(
        modifier = modifier
    ) {
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = positionState,
            properties = mapsProperties,
            uiSettings = uiSettings
        ) {
            stories.forEach { item ->
                Marker(
                    state = MarkerState(
                        position = LatLng(item.lat!!, item.lon!!)
                    ),
                    title = item.name,
                    snippet = item.description
                )
            }
        }
        MapsBottomsheet(
            modifier = Modifier.align(Alignment.BottomCenter),
            state = state,
            viewModel = viewModel,
        )
    }

}

@Composable
private fun MapsBottomsheet(
    modifier: Modifier = Modifier,
    state: HomeScreenState,
    viewModel: HomeViewModel = koinViewModel(),
) {
    val context = LocalContext.current
    val myLocation = state.myLocation
    val fusedLocation =
        remember {
            LocationServices.getFusedLocationProviderClient(context)
        }
    val enableGps =
        rememberGpsEnable { viewModel.getMyLocation(fusedLocation) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(AdaptiveMediumViewSize)
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(
                    topStart = XlSpace,
                    topEnd = XlSpace
                )
            )
            .padding(LSpace)
            .then(modifier),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        SSpacer()
        when (myLocation) {
            null -> Text(
                modifier = Modifier.weight(1F),
                text = "My location: not availabe",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            else -> {
                val myLocation =
                    context.parseAddressLocation(myLocation.latitude, myLocation.longitude)
                Text(
                    modifier = Modifier.weight(1F),
                    text = "My location: $myLocation",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        Icon(
            modifier = Modifier
                .size(MapsButtonSize)
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = MediumRounded
                )
                .bounceClick { enableGps() }
                .padding(SSpace),
            painter = painterResource(CIcons.myLocation),
            tint = MaterialTheme.colorScheme.outline,
            contentDescription = null
        )
    }
}

@Composable
fun MapsLayoutError() {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        ItemError()
    }
}

@Composable
fun MapsLayoutLoading() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}
