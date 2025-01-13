package `in`.iotkiit.nexterdayevents.data.repo

import android.R.attr.direction
import android.graphics.pdf.LoadParams
import androidx.paging.PagingSource
import androidx.paging.PagingState
import `in`.iotkiit.nexterdayevents.data.model.Event
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class EventsPagingSource @Inject constructor(
    private val repository: EventsRepo
) : PagingSource<Int, Event>() {

    override fun getRefreshKey(state: PagingState<Int, Event>): Int? = state.anchorPosition?.let { anchorPosition ->
        state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
            ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Event> {
        val page = params.key ?: 1
        return try {
            val response = repository.fetchAllEvents(page, "createdAt", "desc", "Bearer eyJhbGciOiJSUzI1NiIsImtpZCI6IjQwZDg4ZGQ1NWQxYjAwZDg0ZWU4MWQwYjk2M2RlNGNkOGM0ZmFjM2UiLCJ0eXAiOiJKV1QifQ.eyJuYW1lIjoiQVJFRUIgSU1BTSIsInBpY3R1cmUiOiJodHRwczovL2xoMy5nb29nbGV1c2VyY29udGVudC5jb20vYS9BQ2c4b2NLZlQwTTh4WHQ5dUlhUmkwUjJpZWdfUXBkQmFjamRMUDRlSFdaRHl3YXBTQzgyTlE9czk2LWMiLCJpc3MiOiJodHRwczovL3NlY3VyZXRva2VuLmdvb2dsZS5jb20vbmV4dGVyZGF5ZXZlbnRzLTJkOTllIiwiYXVkIjoibmV4dGVyZGF5ZXZlbnRzLTJkOTllIiwiYXV0aF90aW1lIjoxNzM2Nzc3MDMxLCJ1c2VyX2lkIjoiUjlkM1NNQThNNWFCdEdlT3hpZjhFVDd5TFlDMiIsInN1YiI6IlI5ZDNTTUE4TTVhQnRHZU94aWY4RVQ3eUxZQzIiLCJpYXQiOjE3MzY3NzcwMzIsImV4cCI6MTczNjc4MDYzMiwiZW1haWwiOiIyMzA1MTQxMkBraWl0LmFjLmluIiwiZW1haWxfdmVyaWZpZWQiOnRydWUsImZpcmViYXNlIjp7ImlkZW50aXRpZXMiOnsiZ29vZ2xlLmNvbSI6WyIxMDcyOTAxMTgxODg3MDQwNTQwMzIiXSwiZW1haWwiOlsiMjMwNTE0MTJAa2lpdC5hYy5pbiJdfSwic2lnbl9pbl9wcm92aWRlciI6Imdvb2dsZS5jb20ifX0.LepMaLnXwfItqUnngAVqokj9WeisuSzlvPc7u1oK92CJ952YZmCf0SL4mIdLeKwmXRSDRcc_jVh8uUoaqEgEOxBTLiEV_ppgNZ0FCNqt1NN11krXfohnzH-nen-vn1hFnybcXwOFIviUvI_WpCXmEHndSwvbAiOKHx5rvewe5Mv0f2tw-hu4HJmbtM40qiipE2H2akKZ0yp3reI-9d8oeIdvGZ4LWWRnXszApbNjzXlvKdJ0b5QveyP5Jei7QI-MVDWzCte4W71EzcL_Ft4fBHk2iYzrOuzzrEOTlYFpmWClzMSldCHuFOE-Qz4s8cppt9h0WXyZNRY1azlGSmpRAg")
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
