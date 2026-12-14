package sg.edu.nus.iss.androidwalkthrough20261214.data.network

import retrofit2.http.GET
import sg.edu.nus.iss.androidwalkthrough20261214.data.model.User

interface UserApiService {

    @GET("api/users")
    suspend fun getUsers(): List<User>


}