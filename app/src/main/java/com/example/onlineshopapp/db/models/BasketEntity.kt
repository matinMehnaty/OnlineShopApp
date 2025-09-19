package com.example.onlineshopapp.db.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.onlineshopapp.models.products.ProductCategory
import com.example.onlineshopapp.models.products.ProductColor
import com.example.onlineshopapp.models.products.ProductSize

@Entity
data class BasketEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    var productId: Long,
    var quantity: Int,
    var colorId: Long,
    var sizeId: Long,
    var title: String?,
    var image: String,
    var price: Long?,
    var colorHex: String,
    var size: String
)