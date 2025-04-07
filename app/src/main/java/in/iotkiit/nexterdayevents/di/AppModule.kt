package `in`.iotkiit.nexterdayevents.di

import com.google.firebase.auth.FirebaseAuth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import `in`.iotkiit.nexterdayevents.BuildConfig
import `in`.iotkiit.nexterdayevents.data.remote.TeamApi
import `in`.iotkiit.nexterdayevents.data.remote.AuthApi
import `in`.iotkiit.nexterdayevents.data.remote.EventApi
import `in`.iotkiit.nexterdayevents.data.remote.ParticipantApi
import `in`.iotkiit.nexterdayevents.data.repo.AuthRepo
import `in`.iotkiit.nexterdayevents.data.repo.EventsRepo
import `in`.iotkiit.nexterdayevents.data.repo.ParticipantRepo
import `in`.iotkiit.nexterdayevents.data.repo.TagEventsPagingSourceFactory
import `in`.iotkiit.nexterdayevents.data.repo.TeamRepo
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Singleton
    @Provides
    fun provideOkHttpClient(): OkHttpClient {

        // Logging Interceptor
        val httpLoggingInterceptor = HttpLoggingInterceptor()
            .apply {
                level = HttpLoggingInterceptor.Level.BODY
            }

        // HTTP Client with bearer token
        return OkHttpClient
            .Builder()
            .addInterceptor(httpLoggingInterceptor)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(
        okHttpClient: OkHttpClient
    ): Retrofit =
        Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()


    @Provides
    @Singleton
    fun provideAuthApi(retrofit: Retrofit): AuthApi {
        return retrofit.create(AuthApi::class.java)
    }

    @Provides
    @Singleton
    fun provideEventsApi(retrofit: Retrofit): EventApi {
        return retrofit.create(EventApi::class.java)
    }

    @Singleton
    @Provides
    fun provideTagEventsPagingSourceFactory(
        repository: EventsRepo,
        authRepo: AuthRepo
    ): TagEventsPagingSourceFactory {
        return TagEventsPagingSourceFactory(repository, authRepo)
    }

    @Provides
    @Singleton
    fun provideParticipantApi(retrofit: Retrofit): ParticipantApi {
        return retrofit.create(ParticipantApi::class.java)
    }

    @Singleton
    @Provides
    fun provideEventsAndTeamRepository(eventApi: EventApi,teamApi: TeamApi) = EventsRepo(eventApi,teamApi)

    @Singleton
    @Provides
    fun provideParticipantRepository(api: ParticipantApi) = ParticipantRepo(api)

    @Provides
    fun providesFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    @Provides
    @Singleton
    fun provideTeamApi(retrofit: Retrofit): TeamApi {
        return retrofit.create(TeamApi::class.java)
    }

    @Singleton
    @Provides
    fun provideTeamRepo(api: TeamApi) = TeamRepo(api)

}