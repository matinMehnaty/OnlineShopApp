package com.example.onlineshopapp.models.invoices

import com.example.onlineshopapp.db.models.BasketEntity
import com.example.onlineshopapp.models.products.Product

data class InvoiceItem(
    val id: Long? = null,
    var quantity: Int?,
    var unitPrice: Long? = 0,
    val product: Product?
) {
    companion object{
        fun convertFromBasket(basketEntity: BasketEntity): InvoiceItem {
            return InvoiceItem(
                product = Product(id = basketEntity.productId),
                quantity = basketEntity.quantity
            )
        }
    }
}
