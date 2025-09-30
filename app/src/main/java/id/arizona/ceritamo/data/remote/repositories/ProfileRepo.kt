package id.arizona.ceritamo.data.remote.repositories

import id.arizona.ceritamo.data.remote.ApiClient
import id.arizona.ceritamo.data.local.SessionManager
import id.arizona.ceritamo.models.contracts.ProfileRepository
import id.arizona.ceritamo.models.session.User
import kotlinx.coroutines.flow.Flow

/**
 * Created by: Muhammad Jafar
 * At: 09.09.25
 * Reach me: 131.powerfull@gmail.com
 */

class ProfileRepo(
    private val session: SessionManager,
    private val client: ApiClient
) : ProfileRepository {
    override fun getSession(): Flow<User> =
        session.getSession()

    override suspend fun logout() {
        session.delete()
        client.invalidateToken()
    }
}
