package `in`.iotkiit.nexterdayevents.data.repo

import androidx.paging.PagingSource
import androidx.paging.PagingState
import `in`.iotkiit.nexterdayevents.data.model.Event
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class FavoriteEventsPagingSource @Inject constructor(
    private val repository: EventsRepo,
    private val authRepo: AuthRepo
) : PagingSource<Int, Event>() {

    override fun getRefreshKey(state: PagingState<Int, Event>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.let { page ->
                page.prevKey?.plus(1) ?: page.nextKey?.minus(1)
            }
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Event> {
        val currentPage = params.key ?: 1

        return try {
            val response = repository.getAllFavoriteEvents(
                page = currentPage,
                field = "createdAt",
                direction = "desc",
                accessToken = authRepo.getIdToken()
            )

            val data = response.data?.data ?: emptyList()
            val nextKey = if (data.isEmpty()) null else currentPage + 1
            val prevKey = if (currentPage == 1) null else currentPage - 1

            LoadResult.Page(
                data = data,
                prevKey = prevKey,
                nextKey = nextKey
            )
        } catch (exception: IOException) {
            LoadResult.Error(exception)
        } catch (exception: HttpException) {
            LoadResult.Error(exception)
        } catch (exception: Exception) {
            LoadResult.Error(exception)
        }
    }
}
