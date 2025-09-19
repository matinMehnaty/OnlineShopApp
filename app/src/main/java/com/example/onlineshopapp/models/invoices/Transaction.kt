package com.example.onlineshopapp.models.invoices

data class Transaction(
    var id: Long?,
    var transId: String?,
    var code: Int?,
    var refId: String?,
    var orderId: String?,
    var cardHOlder: String?,
    var customerPhone: String?,
    var shaparakRefId: String?,
    var custom: String?,
    var refundRequest: String?,
    var amount: Int?
)
