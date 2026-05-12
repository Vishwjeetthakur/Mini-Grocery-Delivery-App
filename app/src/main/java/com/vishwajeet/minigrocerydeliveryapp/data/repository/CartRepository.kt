package com.vishwajeet.minigrocerydeliveryapp.data.repository

import androidx.lifecycle.LiveData
import com.vishwajeet.minigrocerydeliveryapp.data.local.CartDao
import com.vishwajeet.minigrocerydeliveryapp.data.model.Product

class CartRepository(private val cartDao: CartDao)  {

    val allCartItems : LiveData<List<Product>> = cartDao.getAllCartItems()


    suspend fun insertOrUpdate(item : Product){
        cartDao.insertOrUpdate(item)
    }

    suspend fun updateQuantity(productId: Int, newQuantity: Int){
        cartDao.updateQuantity(productId, newQuantity)
    }

    suspend fun deleteProduct(item : Product){
        cartDao.deleteProduct(item)
    }

    suspend fun clearCart(){
        cartDao.clearCart()
    }
}

