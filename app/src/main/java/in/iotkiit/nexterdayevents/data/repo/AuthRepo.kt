package `in`.iotkiit.nexterdayevents.data.repo

import `in`.iotkiit.nexterdayevents.data.model.CustomResponse
import `in`.iotkiit.nexterdayevents.data.remote.AuthApi
import `in`.iotkiit.nexterdayevents.state.UiState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class AuthRepo @Inject constructor(
    private val authApi: AuthApi
) {

    suspend fun verifyToken(
        accessToken: String
    ): Flow<UiState<CustomResponse<Unit>>> {
        return flow {
            try {
                emit(UiState.Loading)

                val response = authApi.verifyToken(accessToken)

                if (response.success) {
                    emit(UiState.Success(response))
                } else {
                    emit(UiState.Failed(response.message ?: "KIIT Email Not Found!"))
                }
            } catch (e: Exception) {
                emit(UiState.Failed(e.message ?: "An unexpected error occurred"))
            }
        }
    }
}
