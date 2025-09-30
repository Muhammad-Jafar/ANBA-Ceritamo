package id.arizona.ceritamo.data.local

import android.content.Context
import id.arizona.ceritamo.components.utils.getString
import id.arizona.ceritamo.data.local.preference.dataStore
import id.arizona.ceritamo.models.session.User
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.runBlocking

/**
 * Created by: Muhammad Jafar
 * At: 29.08.25
 * Reach me: 131.powerfull@gmail.com
 */

class SessionManager(
    private val context: Context
) {
    fun getToken() =
        runBlocking {
            context.dataStore.data
                .getString { it.token }
        }

    fun getSession() =
        flow {
            val session = context.dataStore.data
            val name = session.getString { it.name }
            val userId = session.getString { it.userId }
            val email = session.getString { it.email }
            val user = User(
                name = name,
                userId = userId,
                email = email
            )
            emit(user)
        }

    suspend fun store(user: User) {
        context.dataStore.updateData { session ->
            session.copy(
                name = user.name,
                userId = user.userId,
                token = user.token,
                email = user.email,
                theme = "auto",
                lang = "ind"
            )
        }
    }

    suspend fun delete() {
        context.dataStore.updateData { session ->
            session.copy(
                name = "",
                userId = "",
                email = "",
                token = ""
            )
        }
    }

    fun isTokenExist() =
        runBlocking {
            val token = context.dataStore.data
                .getString { it.token }

           !token.isBlank()
        }
}
