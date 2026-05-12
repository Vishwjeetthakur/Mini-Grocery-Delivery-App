package com.vishwajeet.minigrocerydeliveryapp.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.vishwajeet.minigrocerydeliveryapp.R
import com.vishwajeet.minigrocerydeliveryapp.databinding.ActivityOrderSuccessBinding

class OrderSuccessActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOrderSuccessBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderSuccessBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupOrderDetails()
        setUpClickListeners()
    }


    private fun setupOrderDetails(){

        val paymentMethod = intent.getStringExtra("paymentMethod") ?: "Cash On Delivery"
        val address = intent.getStringExtra("address")

        val randomOrderId = (10000..99999).random()

        binding.tvOrderId.text = "Order ID : #$randomOrderId"

        binding.tvPaymentMethod.text = "Payment : $paymentMethod"

        binding.tvDeliveryTime.text = "Estimated Delivery Time : 30 mins"
        binding.tvDeliveyAddress.text = "Delivery Address : $address"

    }

    private fun setUpClickListeners() {

        binding.btnContinueShopping.setOnClickListener {

            val intent = Intent(this, HomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }

    }
}