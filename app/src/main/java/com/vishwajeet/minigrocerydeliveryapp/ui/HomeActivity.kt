package com.vishwajeet.minigrocerydeliveryapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.vishwajeet.minigrocerydeliveryapp.R
import com.vishwajeet.minigrocerydeliveryapp.adapter.CategoryAdapter
import com.vishwajeet.minigrocerydeliveryapp.adapter.ProductAdapter
import com.vishwajeet.minigrocerydeliveryapp.data.model.Product
import com.vishwajeet.minigrocerydeliveryapp.databinding.ActivityHomeBinding
import com.vishwajeet.minigrocerydeliveryapp.viewmodel.CartViewModel
import com.vishwajeet.minigrocerydeliveryapp.viewmodel.HomeViewModel

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private val viewModel: HomeViewModel by viewModels()
    private val cartViewModel : CartViewModel by viewModels()
    private lateinit var productAdapter: ProductAdapter
    private var productList = listOf<Product>()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerViews()
        observeViewModel()
        setUpSearch()

    }

    private fun setupRecyclerViews() {

        productAdapter = ProductAdapter(emptyList()){
            product -> addProductToCart(product)
        }

        binding.rvCategories.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        binding.rvProducts.layoutManager = GridLayoutManager(this, 2)
        binding.rvProducts.adapter = productAdapter
    }

    private fun observeViewModel() {
        viewModel.category.observe(this) {
            binding.rvCategories.adapter = CategoryAdapter(it) { category ->

                viewModel.applyFilter(category = category.name)

            }
        }

        viewModel.filteredProducts.observe(this) {list->
           productAdapter.updateList(list)
        }
    }

    private fun setUpSearch() {
        binding.searchView.setOnQueryTextListener(
            object : SearchView.OnQueryTextListener {
                override fun onQueryTextSubmit(query: String?): Boolean {
                    return false
                }

                override fun onQueryTextChange(newText: String?): Boolean {

                    viewModel.applyFilter(query = newText.orEmpty())

                    return true
                }


            }
        )
    }

    private fun addProductToCart(product: Product) {
        cartViewModel.addToCart(product)
        startActivity(
            Intent(this, CartActivrtity::class.java)
        )
    }


}


