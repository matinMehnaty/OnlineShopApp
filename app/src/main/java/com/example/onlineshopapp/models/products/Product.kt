package com.example.onlineshopapp.models.products

data class Product(
    var id: Long? = null,
    var addDate: String? = "",
    var title: String? = "",
    var image: String? = "",
    var visitCount: Int? = 0,
    var description: String? = "",
    var price: Long? = null,
    var category: ProductCategory? = null,
    var colors: List<ProductColor>? = null,
    var sizes: List<ProductSize>? = null
)
