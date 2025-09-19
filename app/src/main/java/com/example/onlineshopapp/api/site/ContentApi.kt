package com.example.onlineshopapp.api.site

import com.example.onlineshopapp.models.ServiceResponse
import com.example.onlineshopapp.models.site.Content
import retrofit2.http.GET
import retrofit2.http.Path

interface ContentApi {

    @GET("/api/content")
    suspend fun getContents(): ServiceResponse<Content>

    @GET("/api/content/{title}")//we put id with @Path in url get
    suspend fun getContentTitle(@Path("title") title: String): ServiceResponse<Content>
}