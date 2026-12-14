package sg.edu.nus.iss.androidwalkthrough20261214.data.network

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import sg.edu.nus.iss.androidwalkthrough20261214.data.model.User
import sg.edu.nus.iss.androidwalkthrough20261214.data.model.UserRequest

interface UserApiService {

    @GET("api/users")
    suspend fun getUsers(): List<User>

    @GET("api/users/{id}")
    suspend fun getUser(@Path("id") id: Long) : User

    @POST("api/users")
    suspend fun createUser(@Body request: UserRequest) : User

    @PUT("api/users/{id}")
    suspend fun updateUser(@Path("id") id: Long, @Body request: UserRequest) :User

}