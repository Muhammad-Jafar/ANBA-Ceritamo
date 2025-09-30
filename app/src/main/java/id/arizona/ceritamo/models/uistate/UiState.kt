package id.arizona.ceritamo.models.uistate

import id.arizona.ceritamo.models.responses.Story

/**
 * Created by: Muhammad Jafar
 * At: 29.08.25
 * Reach me: 131.powerfull@gmail.com
 */

sealed class UiState<out T> {
    data object Loading : UiState<Nothing>()
    data class Error(val error: String) : UiState<Nothing>()
    data class Success<out T>(val data: T) : UiState<T>()
}

typealias DetailUiState = UiState<Story>
