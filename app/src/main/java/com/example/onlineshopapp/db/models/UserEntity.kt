package com.example.onlineshopapp.db.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class UserEntity (
    @PrimaryKey(autoGenerate = true) var id: Int = 0,
    var username: String?,
    var firstname: String?,
    var lastname: String?,
    var address: String?,
    var phone: String?,
    var postalCode: String?,
    var customerId: Long,
    var userId: Long,
    var token: String?
)