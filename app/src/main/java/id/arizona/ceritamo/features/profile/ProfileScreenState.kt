package id.arizona.ceritamo.features.profile

/**
 * Created by: Muhammad Jafar
 * At: 31.08.25
 * Reach me: 131.powerfull@gmail.com
 */

data class ProfileScreenState(
    val username: String = "",
    val email: String = "",
    val theme: String = "",
    val language: String = "",
    val logout: Boolean = false
)

sealed class ProfileScreenSideEffect
