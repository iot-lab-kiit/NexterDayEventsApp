package `in`.iotkiit.nexterdayevents.data.repo

import androidx.paging.PagingSource
import androidx.paging.PagingState
import `in`.iotkiit.nexterdayevents.data.model.Event
import retrofit2.HttpException
import java.io.IOException
import java.net.UnknownHostException
import javax.inject.Inject

class FavoriteEventsPagingSource @Inject constructor(
    private val repository: EventsRepo,
    private val authRepo: AuthRepo
) : PagingSource<Int, Event>() {

    override fun getRefreshKey(state: PagingState<Int, Event>): Int? = state.anchorPosition

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Event> {
        val currentPage = params.key ?: 1

        return try {
            val response = repository.getAllFavoriteEvents(
                page = currentPage,
                field = "createdAt",
                direction = "desc",
                accessToken = authRepo.getIdToken()
            )

            val data = response.data?.data ?: throw IOException("No data available from server") // Extracting items from the response
            val nextKey = if (data.isEmpty()) null else currentPage + 1
            val prevKey = if (currentPage == 1) null else currentPage - 1

            LoadResult.Page(
                data = data,
                prevKey = prevKey,
                nextKey = nextKey
            )
        } catch (e: IOException) {
            LoadResult.Error(UnknownHostException("No internet connection or network error"))
        } catch (e: HttpException) {
            LoadResult.Error(e)
        } catch (e: Exception) {
            // Catch any other unexpected errors
            LoadResult.Error(e)
        }
    }
}
