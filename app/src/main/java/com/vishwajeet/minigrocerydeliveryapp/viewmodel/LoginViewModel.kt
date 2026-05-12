package com.vishwajeet.minigrocerydeliveryapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class LoginViewModel : ViewModel() {

    private val _loginState = MutableLiveData<Int>(0)
    val loginState: LiveData<Int> = _loginState

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage


    private val _navigateToHome = MutableLiveData<Boolean>()
    val navigateToHome: LiveData<Boolean> = _navigateToHome

    fun validateMobile(mobile: String) {
        if(mobile.length == 10){
            _loginState.value = 1
        }
        else{
            _errorMessage.value="Enter a valid mobile number"
        }
    }

    fun verifyOtp(otp: String) {
        if(otp == "1234"){
            _loginState.value = 2
            _navigateToHome.value = true
        }
        else{
            _errorMessage.value="Enter a valid otp"
        }
    }

}