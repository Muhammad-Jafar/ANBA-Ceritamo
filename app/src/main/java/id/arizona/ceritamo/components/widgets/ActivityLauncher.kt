package id.arizona.ceritamo.components.widgets

import android.Manifest.permission.ACCESS_COARSE_LOCATION
import android.Manifest.permission.ACCESS_FINE_LOCATION
import android.Manifest.permission.CAMERA
import android.Manifest.permission.READ_EXTERNAL_STORAGE
import android.Manifest.permission.READ_MEDIA_IMAGES
import android.app.Activity
import android.app.Activity.RESULT_OK
import android.content.Context
import android.content.IntentSender
import android.net.Uri
import android.os.Build.VERSION
import android.os.Build.VERSION_CODES
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts.GetContent
import androidx.activity.result.contract.ActivityResultContracts.PickVisualMedia
import androidx.activity.result.contract.ActivityResultContracts.PickVisualMedia.ImageOnly
import androidx.activity.result.contract.ActivityResultContracts.RequestMultiplePermissions
import androidx.activity.result.contract.ActivityResultContracts.RequestPermission
import androidx.activity.result.contract.ActivityResultContracts.StartIntentSenderForResult
import androidx.activity.result.contract.ActivityResultContracts.TakePicturePreview
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.google.android.gms.common.api.ResolvableApiException
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.LocationSettingsRequest
import com.google.android.gms.location.Priority
import id.arizona.ceritamo.components.utils.bitmapToFile
import id.arizona.ceritamo.components.utils.fileToUri

/**
 * Created by: Muhammad Jafar
 * At: 31.08.25
 * Reach me: 131.powerfull@gmail.com
 */

interface MediaLauncher {
    fun launchCamera()
    fun launchGallery()
    fun launchInternalStorage()
}

@Composable
fun rememberMediaLauncher(
    context: Context,
    onImagePicked: (Uri?) -> Unit
): MediaLauncher {
    val cameraIntent =
        rememberCameraIntent(context) { onImagePicked(it) }
    val galleryIntent =
        rememberGalleryIntent { onImagePicked(it) }
    val storageIntent =
        rememberStorageIntent { onImagePicked(it) }
    val cameraLauncher =
        rememberPermissionRequest(
            permission = CAMERA
        ) {
            cameraIntent.launch(null)
        }
    val storageLauncher =
        rememberPermissionRequest(
            permission = when {
                VERSION.SDK_INT >= VERSION_CODES.TIRAMISU -> READ_MEDIA_IMAGES
                else -> READ_EXTERNAL_STORAGE
            }
        ) {
            storageIntent.launch("image/*")
        }

    return object : MediaLauncher {
        override fun launchCamera() = cameraLauncher()

        override fun launchGallery() = galleryIntent.launch(PickVisualMediaRequest(ImageOnly))

        /*when {
            VERSION.SDK_INT >= VERSION_CODES.R ->
                galleryIntent.launch(PickVisualMediaRequest(ImageOnly))

            else -> storageLauncher()
        }*/

        override fun launchInternalStorage() = storageLauncher()
    }

}

@Composable
fun rememberCameraIntent(
    context: Context,
    onCameraPicked: (Uri?) -> Unit,
) = rememberLauncherForActivityResult(
    contract = TakePicturePreview()
) { bitmap ->
    bitmap?.let {
        with(context) {
            val file = bitmapToFile(it)
            onCameraPicked(fileToUri(file))
        }
    }

}

@Composable
fun rememberStorageIntent(
    onStoragePicked: (Uri?) -> Unit
) = rememberLauncherForActivityResult(
    contract = GetContent()
) { uri: Uri? ->
    onStoragePicked(uri)
}

@Composable
fun rememberGalleryIntent(
    onGalleryPicked: (Uri?) -> Unit
) = rememberLauncherForActivityResult(
    contract = PickVisualMedia()
) { uri: Uri? ->
    onGalleryPicked(uri)
}

@Composable
fun rememberPermissionRequest(
    permission: String? = null,
    permissions: Array<String> = arrayOf(),
    onGranted: () -> Unit,
): () -> Unit {
    val context = LocalContext.current
    val singleLauncher =
        rememberLauncherForActivityResult(
            contract = RequestPermission()
        ) { granted ->
            if (granted) {
                onGranted()
            } else {
                Toast.makeText(
                    context,
                    "Permission need for use this feature",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    val multipleLauncher =
        rememberLauncherForActivityResult(
            contract = RequestMultiplePermissions()
        ) { result ->
            val granted = result.values.all { it }

            if (granted) {
                onGranted()
            } else {
                Toast.makeText(
                    context,
                    "Izin diperlukan untuk menggunakan fitur ini",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

    return {
        when (permission) {
            null -> multipleLauncher.launch(permissions)
            else -> singleLauncher.launch(permission)
        }
    }

}

@Composable
fun rememberGpsEnable(
    onGpsStatusChanged: (Boolean) -> Unit
): () -> Unit {
    val context = LocalContext.current
    val activity = context as Activity

    val settingsClient =
        remember {
            LocationServices.getSettingsClient(activity)
        }
    val locationRequest =
        remember {
            LocationRequest.Builder(
                Priority.PRIORITY_HIGH_ACCURACY,
                1000L
            ).build()
        }
    val locationSettingsRequest =
        remember {
            LocationSettingsRequest.Builder()
                .addLocationRequest(locationRequest)
                .setAlwaysShow(true)
                .build()
        }

    val launcher =
        rememberLauncherForActivityResult(
            contract = StartIntentSenderForResult()
        ) { result ->
            when (result.resultCode) {
                RESULT_OK -> onGpsStatusChanged(true)
                else -> onGpsStatusChanged(false)
            }
        }

    val remembePermissionLauncher =
        rememberPermissionRequest(
            permissions =
                arrayOf(
                    ACCESS_FINE_LOCATION,
                    ACCESS_COARSE_LOCATION
                ),
        ) {
            settingsClient.checkLocationSettings(locationSettingsRequest)
                .addOnSuccessListener {
                    onGpsStatusChanged(true)
                }
                .addOnFailureListener { exception ->
                    when (exception) {
                        is ResolvableApiException ->
                            try {
                                val intentSenderRequest = IntentSenderRequest
                                    .Builder(exception.resolution)
                                    .build()

                                launcher.launch(intentSenderRequest)
                            } catch (_: IntentSender.SendIntentException) {
                                onGpsStatusChanged(false)
                            }

                        else -> onGpsStatusChanged(false)
                    }
                }
        }

    return { remembePermissionLauncher() }
}
