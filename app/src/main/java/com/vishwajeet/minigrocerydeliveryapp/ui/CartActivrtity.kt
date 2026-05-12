package com.vishwajeet.minigrocerydeliveryapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.vishwajeet.minigrocerydeliveryapp.R
import com.vishwajeet.minigrocerydeliveryapp.adapter.CartAdapter
import com.vishwajeet.minigrocerydeliveryapp.data.model.Product
import com.vishwajeet.minigrocerydeliveryapp.databinding.ActivityCartActivrtityBinding
import com.vishwajeet.minigrocerydeliveryapp.viewmodel.CartViewModel

class CartActivrtity : AppCompatActivity() {

    private lateinit var binding: ActivityCartActivrtityBinding
    private val viewModel : CartViewModel by viewModels()
    private lateinit var cartAdapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartActivrtityBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerViews()
        observeViewModel()
        setupClickListeners()
    }

   private fun  setupRecyclerViews(){
       cartAdapter = CartAdapter(emptyList(),
           onIncrease = {product ->
               increaseQuantity(product)
           },
           onDecrease = {product ->
             decreaseQuantity(product)
           },
           onDelete = {product ->
               viewModel.deleteProduct(product)
           }
       )
       binding.rvCart.layoutManager =
           LinearLayoutManager(this)
       binding.rvCart.adapter = cartAdapter

   }

   private fun observeViewModel(){
       viewModel.cartItems.observe(this){
           cartAdapter.updateList(it)
       }
       viewModel.totalAmount.observe(this){

           binding.tvTotalAmount.text =
               "₹ ${String.format("%.2f", it)}"
       }
   }

    private fun increaseQuantity(product: Product){
        viewModel.updateQuantity(product.id, product.quantity + 1)
    }

    private fun decreaseQuantity(product: Product){
        if (product.quantity>1){
            viewModel.updateQuantity(product.id, product.quantity - 1)
        }else{
            viewModel.deleteProduct(product)
        }
    }

    private fun setupClickListeners() {

        binding.btnCheckout.setOnClickListener {

            if (cartAdapter.itemCount == 0) {

                Toast.makeText(
                    this,
                    "Cart is empty",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val intent =
                    Intent(this, CheckoutActivity::class.java)

                startActivity(intent)
            }
        }
    }

}