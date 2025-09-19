package com.example.onlineshopapp.api.customer

import com.example.onlineshopapp.models.ServiceResponse
import com.example.onlineshopapp.models.customer.User
import com.example.onlineshopapp.models.customer.UserVM
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.PUT

interface UserApi {

    @GET("/api/user")
    suspend fun getUser(@Header("Authorization") token: String): ServiceResponse<User>

    @PUT("/api/user/changePassword")
    suspend fun changePassword(
        @Header("Authorization") token: String,
        @Body data: UserVM
    ): ServiceResponse<User>

    @PUT("/api/user/update")
    suspend fun update(
        @Header("Authorization") token: String,
        @Body data: UserVM
    ): ServiceResponse<User>

    @POST("/api/user/login") // authentication
    suspend fun login(@Body data: UserVM): ServiceResponse<UserVM>

    @POST("/api/user/register")
    suspend fun register(@Body data: UserVM): ServiceResponse<User>
}