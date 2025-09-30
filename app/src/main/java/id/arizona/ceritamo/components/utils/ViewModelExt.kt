package id.arizona.ceritamo.components.utils

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

/**
 * Created by: Muhammad Jafar
 * At: 29.08.25
 * Reach me: 131.powerfull@gmail.com
 */

context(model: ViewModel)
fun <T> Flow<T>.mapWithStateInWhileSubscribed(initialValue: T): StateFlow<T> =
    this.map { it }
        .stateIn(
            scope = model.viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = initialValue
        )
