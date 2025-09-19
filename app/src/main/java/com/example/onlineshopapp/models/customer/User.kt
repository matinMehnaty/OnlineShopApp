package com.example.onlineshopapp.models.customer

data class User(
    val id: Long?,
    val username: String,
    val password: String,
    val customer: Customer
)
