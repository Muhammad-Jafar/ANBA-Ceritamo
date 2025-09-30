package id.arizona.ceritamo.data.remote.repositories

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import id.arizona.ceritamo.BuildConfig.CLIENT_API
import id.arizona.ceritamo.components.utils.Method.GET
import id.arizona.ceritamo.components.utils.getResult
import id.arizona.ceritamo.components.utils.getResultWithFile
import id.arizona.ceritamo.data.local.db.CeritamoDb
import id.arizona.ceritamo.data.remote.ApiClient
import id.arizona.ceritamo.data.remote.RemoteMediator
import id.arizona.ceritamo.models.contracts.HomeRepository
import id.arizona.ceritamo.models.requests.GetAllStoryRequest
import id.arizona.ceritamo.models.requests.GetStoryByIdRequest
import id.arizona.ceritamo.models.requests.PostStoryRequest
import id.arizona.ceritamo.models.responses.GetAllStoryResponse
import id.arizona.ceritamo.models.responses.GetStoryByIdResponse
import id.arizona.ceritamo.models.responses.PostStoryResponse
import id.arizona.ceritamo.models.responses.Story
import io.ktor.client.request.forms.formData
import io.ktor.http.Headers
import io.ktor.http.HttpHeaders
import io.ktor.http.appendPathSegments
import java.io.File
import kotlinx.coroutines.flow.Flow

/**
 * Created by: Muhammad Jafar
 * At: 30.08.25
 * Reach me: 131.powerfull@gmail.com
 */

class HomeRepo(
    private val client: ApiClient,
    private val db: CeritamoDb,
) : HomeRepository {

    fun getAllStory(): Flow<PagingData<Story>> =
        Pager(
            config = PagingConfig(pageSize = 10),
            remoteMediator = RemoteMediator(
                db = db,
                client = client,
            ),
            pagingSourceFactory = { db.StoryDao().getAllStory() }
        ).flow

    override suspend fun getStories(): Result<List<Story>> =
        client.build
            .getResult<GetAllStoryResponse>(
                method = GET,
                url = "$CLIENT_API/stories"
            ) {
                val parameter = GetAllStoryRequest()

                url {
                    with(parameters) {
                        append("location", parameter.location)
                        append("size", parameter.size)
                        append("page", parameter.page)
                    }
                }
            }.mapCatching { response ->
                when (response.error) {
                    true -> throw Exception(response.message)
                    else -> response.listStory
                }
            }

    override suspend fun getStoryById(request: GetStoryByIdRequest): Result<Story> =
        client.build
            .getResult<GetStoryByIdResponse>(
                method = GET,
                url = "$CLIENT_API/stories"
            ) {
                url { appendPathSegments(request.id) }
            }.mapCatching { response ->
                when (response.error) {
                    true -> throw Exception(response.message)
                    else -> response.story
                }
            }

    override suspend fun postStory(request: PostStoryRequest, image: File): Result<String> =
        client.build
            .getResultWithFile<PostStoryResponse>(
                url = "$CLIENT_API/stories",
                formData = formData {
                    append("description", request.description)
                    append("lat", request.lat.toString())
                    append("lon", request.lon.toString())
                    append("photo", image.readBytes(), Headers.build {
                        append(HttpHeaders.ContentType, "image/png")
                        append(HttpHeaders.ContentDisposition, "filename=\"${image.name}.png\"")
                    })
                }
            ).mapCatching { response ->
                when (response.error) {
                    true -> throw Exception(response.message)
                    else -> response.message
                }
            }

}
