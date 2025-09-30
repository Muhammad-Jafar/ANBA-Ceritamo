package id.arizona.ceritamo.models.contracts

import id.arizona.ceritamo.models.requests.GetStoryByIdRequest
import id.arizona.ceritamo.models.requests.PostStoryRequest
import id.arizona.ceritamo.models.responses.Story
import java.io.File

/**
 * Created by: Muhammad Jafar
 * At: 30.08.25
 * Reach me: 131.powerfull@gmail.com
 */

interface HomeRepository {
    suspend fun getStories(): Result<List<Story>>
    suspend fun getStoryById(request: GetStoryByIdRequest): Result<Story>
    suspend fun postStory(request: PostStoryRequest, image: File): Result<String>
}
