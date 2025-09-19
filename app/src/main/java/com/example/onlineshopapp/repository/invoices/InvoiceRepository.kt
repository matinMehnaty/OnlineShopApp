package com.example.onlineshopapp.repository.invoices

import com.example.onlineshopapp.api.invoices.InvoiceApi
import com.example.onlineshopapp.models.ServiceResponse
import com.example.onlineshopapp.models.invoices.Invoice
import com.example.onlineshopapp.repository.base.baseRepository
import dagger.hilt.android.scopes.ActivityScoped
import javax.inject.Inject

@ActivityScoped
class InvoiceRepository @Inject constructor(private val api: InvoiceApi) : baseRepository() {

    suspend fun getInvoiceById(id: Long, token: String): ServiceResponse<Invoice> {

        return try {
            api.getInvoiceById(
                id,
                prepareToken(token)
            )//prepareToken give from baseRepository for check token that have "bearer"
        } catch (e: Exception) {
            ServiceResponse(status = "EXCEPTION", message = e.message)
        }
    }

    suspend fun getInvoiceByUserId(
        userId: Long,
        pageSize: Int,
        pageIndex: Int,
        token: String
    ): ServiceResponse<Invoice> {
        return try {
            api.getInvoiceByUserId(userId, pageSize, pageIndex, prepareToken(token))
        } catch (e: Exception) {
            ServiceResponse(status = "EXCEPTION", message = e.message)
        }
    }

    suspend fun addInvoice(
        invoice: Invoice,
        token: String
    ): ServiceResponse<Invoice> {
        return try {
            api.addInvoice(invoice, prepareToken(token))
        } catch (e: Exception) {
            ServiceResponse(status = "EXCEPTION", message = e.message)
        }
    }


}