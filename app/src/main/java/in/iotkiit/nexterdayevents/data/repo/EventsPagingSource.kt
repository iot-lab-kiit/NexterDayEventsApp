package `in`.iotkiit.nexterdayevents.data.repo

import androidx.paging.PagingSource
import androidx.paging.PagingState
import `in`.iotkiit.nexterdayevents.data.model.Event
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class EventsPagingSource @Inject constructor(
    private val repository: EventsRepo,
    private val authRepo: AuthRepo
) : PagingSource<Int, Event>() {

    override fun getRefreshKey(state: PagingState<Int, Event>): Int? = state.anchorPosition?.let { anchorPosition ->
        state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
            ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Event> {
        val page = params.key ?: 1
        return try {
            val response = repository.fetchAllEvents(
                page,
                "createdAt",
                "desc",
                authRepo.getIdToken()
            )
            val data = response?.data?.data ?: emptyList() // Extracting items from the response
            val nextKey = if (data.isEmpty()) null else page + 1
            val prevKey = if (page == 1) null else page - 1

            LoadResult.Page(
                data = data,
                prevKey = prevKey,
                nextKey = nextKey
            )
        } catch (e: IOException) {
            LoadResult.Error(e)
        } catch (e: HttpException) {
            LoadResult.Error(e)
        }
    }
}
