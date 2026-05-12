package com.vishwajeet.minigrocerydeliveryapp.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.vishwajeet.minigrocerydeliveryapp.data.local.AppDatabase
import com.vishwajeet.minigrocerydeliveryapp.data.model.Product
import com.vishwajeet.minigrocerydeliveryapp.data.repository.CartRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class CartViewModel(application: Application) : AndroidViewModel(application) {


    private val cartRepository: CartRepository
   val cartItems : LiveData<List<Product>>

   private val _totalAmount = MutableLiveData<Double>()
    val totalAmount : LiveData<Double> = _totalAmount


    init {
        val cartDao = AppDatabase.getDatabase(application).cartDao()
        cartRepository = CartRepository(cartDao)
        cartItems = cartRepository.allCartItems
        cartItems.observeForever { items ->
            calculateTotalAmount(items)
        }
    }



    fun addToCart(item : Product){
        viewModelScope.launch (Dispatchers.IO){
            cartRepository.insertOrUpdate(item)
        }

    }

    fun deleteProduct(item : Product){
        viewModelScope.launch (Dispatchers.IO){
            cartRepository.deleteProduct(item)
        }
    }

    fun updateQuantity(productId: Int, newQuantity: Int){
        viewModelScope.launch (Dispatchers.IO){
            cartRepository.updateQuantity(productId, newQuantity)
        }
    }

    fun clearCart(){
        viewModelScope.launch (Dispatchers.IO){
            cartRepository.clearCart()
        }

    }

    private fun calculateTotalAmount(
        items: List<Product>
    ) {
        val totalAmount = items.sumOf { it.price * it.quantity }

        _totalAmount.postValue(totalAmount)
        Log.d("CartViewModel", "Total Amount: $totalAmount")
    }



}