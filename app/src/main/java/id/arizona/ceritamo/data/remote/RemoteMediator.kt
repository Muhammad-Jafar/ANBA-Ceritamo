package id.arizona.ceritamo.data.remote

import android.util.Log
import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.LoadType.APPEND
import androidx.paging.LoadType.PREPEND
import androidx.paging.LoadType.REFRESH
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import androidx.room.withTransaction
import id.arizona.ceritamo.BuildConfig.CLIENT_API
import id.arizona.ceritamo.components.utils.Method.GET
import id.arizona.ceritamo.components.utils.getResult
import id.arizona.ceritamo.data.local.db.CeritamoDb
import id.arizona.ceritamo.models.responses.GetAllStoryResponse
import id.arizona.ceritamo.models.responses.Story
import id.arizona.ceritamo.models.responses.StoryRemoteKeys

/**
 * Created by: Muhammad Jafar
 * At: 01.09.25
 * Reach me: 131.powerfull@gmail.com
 */

@OptIn(ExperimentalPagingApi::class)
class RemoteMediator(
    private val db: CeritamoDb,
    private val client: ApiClient
) : RemoteMediator<Int, Story>() {

    private val storyDao = db.StoryDao()
    private val storyRemoteKeysDao = db.StoryRemoteKeysDao()

    override suspend fun initialize(): InitializeAction {
        return InitializeAction.LAUNCH_INITIAL_REFRESH
    }

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, Story>
    ): MediatorResult {
        val currentPage = when (loadType) {
            REFRESH -> {
                val remoteKeys = getRemoteKeyClosestToCurrentPosition(state)
                remoteKeys?.nextKey?.minus(1) ?: 1
            }

            PREPEND -> {
                val remoteKeys = getRemoteKeyForFirstItem(state)
                val prevKeys = remoteKeys?.prevKey
                    ?: return MediatorResult.Success(endOfPaginationReached = true)

                prevKeys
            }

            APPEND -> {
                val remoteKeys = getRemoteKeyForLastItem(state)
                val nextKey = remoteKeys?.nextKey
                    ?: return MediatorResult.Success(endOfPaginationReached = remoteKeys != null)

                nextKey
            }
        }

        try {
            val response = getListStory(page = currentPage)
            val endOfPaginationReached = response.isEmpty()
            val prevKey = if (currentPage == 1) null else currentPage - 1
            val nextKey = if (endOfPaginationReached) null else currentPage + 1

            db.withTransaction {
                if (loadType == REFRESH) {
                    storyRemoteKeysDao.deleteRemoteKeys()
                    storyDao.deleteAll()
                }

                val keys = response.map {
                    StoryRemoteKeys(
                        id = it.id,
                        prevKey = prevKey,
                        nextKey = nextKey
                    )
                }

                storyRemoteKeysDao.insertAll(keys)
                storyDao.insertStory(response)
            }

            return MediatorResult.Success(endOfPaginationReached = endOfPaginationReached)
        } catch (e: Exception) {
            return MediatorResult.Error(e)
        }
    }

    private suspend fun getListStory(page: Int): List<Story> {
        var responseList = listOf<Story>()

        client.build
            .getResult<GetAllStoryResponse>(
                method = GET,
                url = "$CLIENT_API/stories"
            ) {
                url {
                    with(parameters) {
                        /*append("location", "1")*/
                        append("page", page.toString())
                        append("size", "10")
                    }
                }
            }.mapCatching { response ->
                when (response.error) {
                    true -> throw Exception(response.message)
                    else -> response.listStory
                }
            }.onSuccess { response ->
                responseList = response
            }.onFailure { error ->
                Log.e("REMOTE MEDIATOR", "onFailure: get stories: ${error.message}")
            }

        return responseList
    }

    private suspend fun getRemoteKeyClosestToCurrentPosition(
        state: PagingState<Int, Story>
    ): StoryRemoteKeys? {
        return state.anchorPosition?.let { position ->
            state.closestItemToPosition(position)
                ?.id
                ?.let { id ->
                    storyRemoteKeysDao.getRemoteKeysId(id = id)
                }
        }
    }

    private suspend fun getRemoteKeyForLastItem(
        state: PagingState<Int, Story>
    ): StoryRemoteKeys? {
        return state.pages.lastOrNull { it.data.isNotEmpty() }
            ?.data
            ?.lastOrNull()
            ?.let { data ->
                storyRemoteKeysDao.getRemoteKeysId(data.id)
            }
    }

    private suspend fun getRemoteKeyForFirstItem(
        state: PagingState<Int, Story>
    ): StoryRemoteKeys? {
        return state.pages.firstOrNull { it.data.isNotEmpty() }
            ?.data
            ?.firstOrNull()
            ?.let { data ->
                storyRemoteKeysDao.getRemoteKeysId(data.id)
            }
    }
}
