package id.arizona.ceritamo.models.contracts

import id.arizona.ceritamo.models.session.User
import kotlinx.coroutines.flow.Flow

/**
 * Created by: Muhammad Jafar
 * At: 09.09.25
 * Reach me: 131.powerfull@gmail.com
 */

interface ProfileRepository {
    fun getSession(): Flow<User>
    suspend fun logout()
}
