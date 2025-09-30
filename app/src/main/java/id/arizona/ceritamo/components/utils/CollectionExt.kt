package id.arizona.ceritamo.components.utils

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

/**
 * Created by: Muhammad Jafar
 * At: 29.08.25
 * Reach me: 131.powerfull@gmail.com
 */

suspend fun <T> Flow<T>.getString(selector: (T) -> String): String =
    this.map { selector(it) }
        .first()
