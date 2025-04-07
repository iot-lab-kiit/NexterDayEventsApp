package `in`.iotkiit.nexterdayevents.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import `in`.iotkiit.nexterdayevents.data.repo.AuthRepo
import `in`.iotkiit.nexterdayevents.data.repo.EventsRepo
import `in`.iotkiit.nexterdayevents.data.repo.TagEventsPagingSource
import `in`.iotkiit.nexterdayevents.data.repo.TagEventsPagingSourceFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object TagEventsModule {

    @Singleton
    @Provides
    fun provideTagEventsPagingSourceFactory(
        repository: EventsRepo,
        authRepo: AuthRepo
    ): TagEventsPagingSourceFactory {
        return TagEventsPagingSourceFactory(repository, authRepo)
    }
}