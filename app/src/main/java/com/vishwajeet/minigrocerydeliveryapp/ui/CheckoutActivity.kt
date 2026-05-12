package com.vishwajeet.minigrocerydeliveryapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.vishwajeet.minigrocerydeliveryapp.R
import com.vishwajeet.minigrocerydeliveryapp.databinding.ActivityCheckoutBinding
import com.vishwajeet.minigrocerydeliveryapp.viewmodel.CartViewModel
import com.vishwajeet.minigrocerydeliveryapp.viewmodel.CheckoutViewModel

class CheckoutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCheckoutBinding
    private val viewModel: CheckoutViewModel by viewModels()
    private val cartViewModel: CartViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCheckoutBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        observeViewModel()
        setUpClickListeners()
    }


    private fun observeViewModel() {

        cartViewModel.totalAmount.observe(this) { total ->
            binding.tvTotal.text = "Items Total: ₹$total"

            val deliveryCharge = 40
            binding.tvDelivery.text = "Delivery Fee: ₹$deliveryCharge"

            viewModel.calculateTotalPrice(total.toInt(), deliveryCharge)
        }

        viewModel.totalPrice.observe(this)
        {
            binding.tvGrandTotal.text = "Grand Total: ₹$it"
        }
    }


    private fun setUpClickListeners() {

        binding.btnPlaceOrder.setOnClickListener {

            val adress = binding.etAddress.text.toString().trim()

            when {

                adress.isEmpty() -> {
                    binding.etAddress.error = "Enter delivery address"
                }

                !binding.rbCod.isChecked && !binding.rdOnline.isChecked -> {

                    Toast.makeText(this, "Select payment method", Toast.LENGTH_SHORT).show()

                }

                else -> {
                    val paymentMethod = when {
                        binding.rbCod.isChecked -> "Cash on Delivery"
                        binding.rdOnline.isChecked -> "Online Payment"
                        else -> ""
                    }
                    Toast.makeText(this, "Order Placed Successfully", Toast.LENGTH_SHORT).show()

                    cartViewModel.clearCart()

                    navigateToSuccessScreen(paymentMethod,adress)
                }

            }

        }
    }

    private fun navigateToSuccessScreen(payment: String, adress: String){

        val intent = Intent(this, OrderSuccessActivity::class.java)
        intent.putExtra("paymentMethod", payment)
        intent.putExtra("address", adress)
        startActivity(intent)
        finish()

    }

}