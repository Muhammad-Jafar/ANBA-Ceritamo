package id.arizona.ceritamo.features.home

import android.content.Context
import android.net.Uri
import androidx.compose.ui.text.input.TextFieldValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.Priority
import com.google.android.gms.maps.model.LatLng
import id.arizona.ceritamo.components.utils.uriToFile
import id.arizona.ceritamo.data.remote.repositories.HomeRepo
import id.arizona.ceritamo.models.requests.GetStoryByIdRequest
import id.arizona.ceritamo.models.requests.PostStoryRequest
import id.arizona.ceritamo.models.responses.Story
import id.arizona.ceritamo.models.uistate.UiState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import org.orbitmvi.orbit.Container
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.container

/**
 * Created by: Muhammad Jafar
 * At: 30.08.25
 * Reach me: 131.powerfull@gmail.com
 */

class HomeViewModel(
    private val repo: HomeRepo
) : ViewModel(),
    ContainerHost<HomeScreenState, HomeScreenSideEffect> {
    override val container: Container<HomeScreenState, HomeScreenSideEffect> =
        viewModelScope.container(HomeScreenState())

    private val _storyById = MutableStateFlow<UiState<Story>>(UiState.Loading)
    val storyById = _storyById

    val getAllStory = repo.getAllStory()

    fun getStoryById(
        request: GetStoryByIdRequest
    ) = intent {
        repo.getStoryById(request)
            .onSuccess { story ->
                _storyById.value = UiState.Success(story)
            }
            .onFailure { exception ->
                _storyById.value = UiState.Error(exception.message ?: "Uknown error type")
            }
    }

    fun postStory(
        gotoHome: () -> Unit,
    ) = intent {
        reduce { state.copy(isLoading = true) }
        val request = PostStoryRequest(
            description = state.description.text,
            lat = state.myLocation?.latitude ?: 0.0,
            lon = state.myLocation?.longitude ?: 0.0,
        )

        repo.postStory(request, state.imageFile!!)
            .onSuccess { message ->
                showMessage("success: $message")
                gotoHome { gotoHome() }

            }.onFailure { error ->
                showMessage("failure: ${error.message ?: "Check your connection"}")
            }
    }

    fun getImageUri(
        context: Context,
        uri: Uri?
    ) = intent {
        if (uri != null) {
            val file = context.uriToFile(uri)
            reduce {
                state.copy(
                    imageUri = uri,
                    imageFile = file,
                    isPostStoryDialog = false
                )
            }
        }

        reduce {
            state.copy(
                imageUri = null,
                imageFile = null,
                isPostStoryDialog = false
            )
        }
    }

    fun getMyLocation(
        fusedLocation: FusedLocationProviderClient
    ) = intent {
        try {
            val location =
                fusedLocation.lastLocation
                    .await()
                    ?: fusedLocation.getCurrentLocation(
                        Priority.PRIORITY_HIGH_ACCURACY,
                        com.google.android.gms.tasks.CancellationTokenSource().token
                    ).await()

            when (location) {
                null -> showMessage("Location not available. Check your GPS or internet connection")
                else -> {
                    val latLng = LatLng(location.latitude, location.longitude)
                    reduce { state.copy(myLocation = latLng) }
                }
            }

        } catch (exception: SecurityException) {
            reduce { state.copy(isUserLocationChecked = false) }
            showMessage(exception.message ?: "Uknown security exception occur")
        } catch (exception: Exception) {
            reduce { state.copy(isUserLocationChecked = false) }
            showMessage(exception.message ?: "Uknown exception occur")
        }
    }

    fun setLocation() =
        intent {
            reduce {
                state.copy(isUserLocationChecked = !state.isUserLocationChecked)
            }
        }

    fun showBottomsheet() =
        intent {
            reduce {
                state.copy(isPostStoryDialog = !state.isPostStoryDialog)
            }
        }

    fun showSnackbar() =
        intent {
            reduce {
                state.copy(
                    snackbar = !state.snackbar,
                    message = ""
                )
            }
        }

    private fun showMessage(
        message: String
    ) = intent {
        reduce {
            state.copy(
                isLoading = false,
                snackbar = true,
                message = message
            )
        }
        delay(5_000L)
        reduce {
            state.copy(
                snackbar = false,
                message = ""
            )
        }
    }

    fun setDescription(
        desc: TextFieldValue
    ) = intent {
        reduce { state.copy(description = desc) }
    }

    private fun gotoHome(
        goto: () -> Unit
    ) = intent {
            reduce {
                state.copy(
                    description = TextFieldValue(text = ""),
                    imageUri = null,
                    imageFile = null,
                    isUserLocationChecked = false,
                )
            }
            withContext(Dispatchers.Main) {
                delay(3_000L)
                goto()
            }
        }

}
