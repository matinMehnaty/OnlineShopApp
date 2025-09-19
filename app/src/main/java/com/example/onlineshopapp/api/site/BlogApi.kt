package com.example.onlineshopapp.api.site

import com.example.onlineshopapp.models.ServiceResponse
import com.example.onlineshopapp.models.site.Blog
import retrofit2.http.GET
import retrofit2.http.Path

interface BlogApi {

    @GET("/api/blog")
    suspend fun getBlogs(): ServiceResponse<Blog>

    @GET("/api/blog/{id}")//we put id with @Path in url get
    suspend fun getBlogById(@Path("id") id: Long): ServiceResponse<Blog>
}