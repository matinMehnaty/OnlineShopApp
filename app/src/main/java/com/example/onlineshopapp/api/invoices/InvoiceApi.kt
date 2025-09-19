package com.example.onlineshopapp.api.invoices

import com.example.onlineshopapp.models.ServiceResponse
import com.example.onlineshopapp.models.invoices.Invoice
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface InvoiceApi {

    @POST("/api/invoice")
    suspend fun addInvoice(
        @Body data: Invoice,//give request body with @Body
        @Header("Authorization") token: String//some request need authorization so have to give token that when log in server respond to us
    ): ServiceResponse<Invoice>

    @GET("/api/invoice/{id}")
    suspend fun getInvoiceById(
        @Path("id") id: Long,
        @Header("Authorization") token: String
    ): ServiceResponse<Invoice>

    @GET("/api/invoice/user/{userId}")
    suspend fun getInvoiceByUserId(
        @Path("userId") id: Long,
        @Query("pageSize") pageSize: Int,//give requestParam with Query
        @Query("pageIndex") pageIndex: Int,
        @Header("Authorization") token: String
    ): ServiceResponse<Invoice>
}