package id.arizona.ceritamo.features.home

import android.net.Uri
import androidx.compose.ui.text.input.TextFieldValue
import com.google.android.gms.maps.model.LatLng
import java.io.File

/**
 * Created by: Muhammad Jafar
 * At: 30.08.25
 * Reach me: 131.powerfull@gmail.com
 */

data class HomeScreenState(
    val isRefreshing: Boolean = false,
    val isLoading: Boolean = false,
    val snackbar: Boolean = false,
    val isError: Boolean = false,
    val defaultLocation: LatLng = LatLng(-0.789275, 113.921327),
    val myLocation: LatLng? = null,
    val isUserLocationChecked: Boolean = false,
    val message: String = "",
    val imageUri: Uri? = null,
    val imageFile: File? = null,
    val description: TextFieldValue = TextFieldValue(),
    val isPostStoryDialog: Boolean = false,
)

sealed class HomeScreenSideEffect
