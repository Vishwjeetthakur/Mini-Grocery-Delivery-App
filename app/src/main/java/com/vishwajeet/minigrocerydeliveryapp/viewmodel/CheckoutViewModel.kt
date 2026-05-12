package com.vishwajeet.minigrocerydeliveryapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CheckoutViewModel : ViewModel() {

    private val  _totalPrice = MutableLiveData<Int>()
    val totalPrice : LiveData<Int> = _totalPrice

    fun calculateTotalPrice(price : Int , deleviryCharge : Int){
        _totalPrice.value = price + deleviryCharge

    }

}