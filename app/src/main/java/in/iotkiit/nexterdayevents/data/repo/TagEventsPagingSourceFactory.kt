package `in`.iotkiit.nexterdayevents.data.repo

import androidx.paging.PagingSource
import `in`.iotkiit.nexterdayevents.data.model.Event
import javax.inject.Inject

/**
 * Factory class that creates TagEventsPagingSource instances with specific tags
 */
class TagEventsPagingSourceFactory @Inject constructor(
    private val repository: EventsRepo,
    private val authRepo: AuthRepo
) {
    fun create(tag: String): TagEventsPagingSource {
        return TagEventsPagingSource(repository, authRepo, tag)
    }
}