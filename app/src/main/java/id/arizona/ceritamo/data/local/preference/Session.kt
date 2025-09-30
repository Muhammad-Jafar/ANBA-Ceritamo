package id.arizona.ceritamo.data.local.preference

import android.content.Context
import androidx.datastore.core.CorruptionException
import androidx.datastore.core.Serializer
import androidx.datastore.dataStore
import id.arizona.ceritamo.models.session.User
import java.io.InputStream
import java.io.OutputStream
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json

/**
 * Created by: Muhammad Jafar
 * At: 28.08.25
 * Reach me: 131.powerfull@gmail.com
 */

object SessionSerializer : Serializer<User> {
    override val defaultValue = User()

    override suspend fun readFrom(input: InputStream): User {
        try {
            return Json.decodeFromString(
                deserializer = User.serializer(),
                string = input.readBytes().decodeToString()
            )
        } catch (cause: SerializationException) {
            throw CorruptionException("Unable to read user", cause)
        }
    }

    override suspend fun writeTo(t: User, output: OutputStream) {
        withContext(Dispatchers.IO) {
            output.write(
                Json.encodeToString(
                    serializer = User.serializer(),
                    value = t
                ).encodeToByteArray()
            )
        }
    }

}

val Context.dataStore by dataStore("session.json", SessionSerializer)
