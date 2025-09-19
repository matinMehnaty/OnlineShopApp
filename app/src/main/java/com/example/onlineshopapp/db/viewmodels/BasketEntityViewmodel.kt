package com.example.onlineshopapp.db.viewmodels

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import com.example.onlineshopapp.db.models.BasketEntity
import com.example.onlineshopapp.db.repository.BasketEntityRepository

class BasketEntityViewmodel(application: Application) : AndroidViewModel(application) {

    private var repository = BasketEntityRepository(application)
    var dataList = mutableStateOf<List<BasketEntity>>(listOf())

    suspend fun insert(basket: BasketEntity) {
        repository.insert(basket)
    }

    suspend fun update(basket: BasketEntity) {
        if (basket.id <= 0) return
        repository.update(basket)
    }

    suspend fun delete(basket: BasketEntity) {
        if (basket.id <= 0) return
        repository.delete(basket)
    }

    suspend fun deleteAll() {
        repository.deleteAll()
    }

    //check if the product exist before we increase quantity value
    suspend fun addToBasket(basket: BasketEntity) {
        if (dataList.value.any { x -> x.productId == basket.productId && x.colorId == basket.colorId && x.sizeId == basket.sizeId }) {
            val oldBasket =
                dataList.value.first { x -> x.productId == basket.productId && x.colorId == basket.colorId && x.sizeId == basket.sizeId }
            oldBasket.quantity++
            update(oldBasket)
        } else {
            insert(basket)
        }
    }

    suspend fun getAllBasketList(): List<BasketEntity> {
        return repository.getAllBasketList()
    }

    fun getAllBasketLive(): LiveData<List<BasketEntity>> {
        return repository.getAllBasketLive()
    }

    suspend fun incrementQuantity(basket: BasketEntity) {
        if (basket.id <= 0) return
        repository.incrementQuantity(basket)
    }

    suspend fun decrementQuantity(basket: BasketEntity) {
        if (basket.id <= 0) return
        repository.decrementQuantity(basket)
    }
}