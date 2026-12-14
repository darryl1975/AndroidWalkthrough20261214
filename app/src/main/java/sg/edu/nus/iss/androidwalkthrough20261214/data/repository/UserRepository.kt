package sg.edu.nus.iss.androidwalkthrough20261214.data.repository

import sg.edu.nus.iss.androidwalkthrough20261214.data.model.User
import sg.edu.nus.iss.androidwalkthrough20261214.data.model.UserRequest
import sg.edu.nus.iss.androidwalkthrough20261214.data.network.RetrofitClient
import sg.edu.nus.iss.androidwalkthrough20261214.data.network.apiCall
import sg.edu.nus.iss.androidwalkthrough20261214.data.network.UserApiService
import retrofit2.HttpException

class UserRepository(
    private val api: UserApiService = RetrofitClient.userApi
) {

    suspend fun getUsers(): Result<List<User>> = apiCall { api.getUsers() }

    suspend fun createUser(request: UserRequest): Result<User> = apiCall { api.createUser(request) }

    suspend fun updateUser(id: Long, request: UserRequest): Result<User> =
        apiCall { api.updateUser(id, request) }

}
