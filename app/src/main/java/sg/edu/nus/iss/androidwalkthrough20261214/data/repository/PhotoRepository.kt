package sg.edu.nus.iss.androidwalkthrough20261214.data.repository

import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import sg.edu.nus.iss.androidwalkthrough20261214.BuildConfig
import sg.edu.nus.iss.androidwalkthrough20261214.data.model.Photo
import sg.edu.nus.iss.androidwalkthrough20261214.data.network.PhotoApiService
import sg.edu.nus.iss.androidwalkthrough20261214.data.network.RetrofitClient
import sg.edu.nus.iss.androidwalkthrough20261214.data.network.apiCall


class PhotoRepository(
    private val api: PhotoApiService = RetrofitClient.photoApi
) {

    suspend fun getPhotos(userId: Long): Result<List<Photo>> = apiCall { api.getPhotos(userId) }

    suspend fun uploadPhoto(
        userId: Long,
        fileName: String,
        contentType: String?,
        bytes: ByteArray
    ): Result<List<Photo>> = apiCall {
        val body = bytes.toRequestBody(contentType?.toMediaTypeOrNull())
        api.uploadPhotos(userId, listOf(MultipartBody.Part.createFormData("files", fileName, body)))
    }

    companion object {
        /** Absolute URL for an image, given the relative [Photo.url] returned by the API. */
        fun imageUrl(photo: Photo): String = BuildConfig.BASE_URL.trimEnd('/') + photo.url
    }
}
