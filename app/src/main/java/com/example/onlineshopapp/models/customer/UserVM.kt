package com.example.onlineshopapp.models.customer

import com.example.onlineshopapp.db.models.UserEntity

data class UserVM(
    var id: Long? = null,
    var username: String?,
    var oldPassword: String? = null,
    var password: String? = null,
    var repeatPassword: String? = null,
    var firstname: String? = "",
    var lastname: String? = "",
    var address: String? = "",
    var phone: String? = "",
    var postalCode: String? = "",
    var customerId: Long? = null,
    var token: String? = null
) {
    fun convertToEntity(): UserEntity {
        return UserEntity(
            userId = id!!,
            address = address,
            customerId = customerId!!,
            firstname = firstname,
            lastname = lastname,
            phone = phone,
            postalCode = postalCode,
            token = token,
            username = username
        )
    }
}
