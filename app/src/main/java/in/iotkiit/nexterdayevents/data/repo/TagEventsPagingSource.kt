package `in`.iotkiit.nexterdayevents.data.repo

import androidx.paging.PagingSource
import androidx.paging.PagingState
import `in`.iotkiit.nexterdayevents.data.model.Event
import retrofit2.HttpException
import java.io.IOException
import java.net.UnknownHostException
import javax.inject.Inject

class TagEventsPagingSource @Inject constructor(
    private val repository: EventsRepo,
    private val authRepo: AuthRepo,
    private val tag: String
) : PagingSource<Int, Event>() {

    override fun getRefreshKey(state: PagingState<Int, Event>): Int? = state.anchorPosition

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Event> {
        val page = params.key ?: 1
        return try {
            val response = repository.getTagEvents(
                page = page,
                field = "from",
                direction = "asc",
                tag = tag,
                accessToken = authRepo.getIdToken()
            )
            val data = response?.data?.data ?: throw IOException("No data available from server")
            val nextKey = if (data.isEmpty()) null else page + 1
            val prevKey = if (page == 1) null else page - 1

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
            LoadResult.Error(e)
        }
    }
}
