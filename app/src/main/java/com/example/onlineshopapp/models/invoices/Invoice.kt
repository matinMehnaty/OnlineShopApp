package com.example.onlineshopapp.models.invoices

import com.example.onlineshopapp.models.customer.User

data class Invoice(
    val id: Long?,
    val addDate: String?,
    var status: String?,
    var paymentDate: String?,
    var items: List<InvoiceItem>?,
    var transactions: List<Transaction>,
    var user: User
)
