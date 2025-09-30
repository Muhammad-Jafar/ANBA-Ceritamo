package id.arizona.ceritamo.features.home

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.paging.AsyncPagingDataDiffer
import androidx.paging.PagingData
import id.arizona.ceritamo.data.remote.repositories.HomeRepo
import id.arizona.ceritamo.models.responses.Story
import id.arizona.ceritamo.util.Dummy
import id.arizona.ceritamo.util.NoopListCallback
import id.arizona.ceritamo.util.StoryDiffCallback
import io.mockk.MockKAnnotations
import io.mockk.every
import io.mockk.impl.annotations.RelaxedMockK
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertNotNull
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test

/**
 * Created by: Muhammad Jafar
 * At: 05.09.25
 * Reach me: 131.powerfull@gmail.com
 */

class HomeViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    @RelaxedMockK
    private lateinit var homeRepo: HomeRepo

    private suspend fun collectPagingData(
        scope: TestScope,
        pagingData: PagingData<Story>
    ): List<Story> {
        val differ = AsyncPagingDataDiffer(
            diffCallback = StoryDiffCallback,
            updateCallback = NoopListCallback(),
            workerDispatcher = testDispatcher
        )

        differ.submitData(pagingData)
        scope.advanceUntilIdle()
        return differ.snapshot().items
    }

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        MockKAnnotations.init(this)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `get all story when success return not null data`() =
        runTest {
            val stories = Dummy.story()
            val pagingData = PagingData.from(stories)

            every {
                homeRepo.getAllStory()
            } returns flowOf(pagingData)

            val resultFlow = HomeViewModel(homeRepo).getAllStory.first()
            val result = collectPagingData(this, resultFlow)

            assertNotNull(result)
            assertEquals(stories.size, result.size)
            assertEquals(stories.first(), result[0])
        }

    @Test
    fun `get all story when success return empty data`() =
        runTest {
            val emptyStories = listOf<Story>()
            val pagingData = PagingData.from(emptyStories)

            every {
                homeRepo.getAllStory()
            } returns flowOf(pagingData)

            val resultFlow = HomeViewModel(homeRepo).getAllStory.first()
            val result = collectPagingData(this, resultFlow)

            assertTrue(result.isEmpty())
            assertEquals(0, result.size)
        }

}
