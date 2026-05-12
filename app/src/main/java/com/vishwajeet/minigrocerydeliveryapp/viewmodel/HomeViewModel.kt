package com.vishwajeet.minigrocerydeliveryapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.vishwajeet.minigrocerydeliveryapp.R
import com.vishwajeet.minigrocerydeliveryapp.data.model.Category
import com.vishwajeet.minigrocerydeliveryapp.data.model.Product

class HomeViewModel : ViewModel() {

    private var allProductList = listOf<Product>()
    private val _filteredProducts = MutableLiveData<List<Product>>()
    val filteredProducts: LiveData<List<Product>> = _filteredProducts

    private val _category = MutableLiveData<List<Category>>()
    val category: LiveData<List<Category>> = _category

    private var currentQuery = ""
    var selectedCategory = "All"


    init {
        loadCategory()
        loadProducts()
    }

    private fun loadCategory() {
        _category.value = listOf(
            Category(0,"All"),
            Category(1, "Fruits"),
            Category(2, "Vegetables"),
            Category(3, "Dairy"),
            Category(4, "Bakery"),
            Category(5, "Beverages")
        )
    }

    private fun loadProducts() {
        allProductList = listOf(
            Product(1, "Apple", 80.0, R.drawable.apple, "Fruits"),
            Product(2, "Mango Juice", 20.0, R.drawable.mangojuice, "Beverages"),
            Product(3, "Potato", 30.0, R.drawable.potato, "Vegetables"),
            Product(4, "Banana", 40.0, R.drawable.banana, "Fruits"),
            Product(5, "Cauliflower ", 25.0, R.drawable.cauliflowe, "Vegetables"),
            Product(6, "Orange Juice", 20.0, R.drawable.organgejuice, "Beverages"),

            Product(7, "Cake", 100.0, R.drawable.cake, "Bakery"),


            Product(8, "Bread", 10.0, R.drawable.bread, "Bakery"),
            Product(9, "Milk", 10.0, R.drawable.milk, "Dairy"),
            Product(10, "Dahi", 30.0, R.drawable.daho, "Dairy"),



            )
        _filteredProducts.value = allProductList
    }


    fun applyFilter(query: String = currentQuery,category: String = selectedCategory) {
        currentQuery = query
        selectedCategory = category

        val filtered = allProductList.filter {product ->
            val matchesCategory = if(selectedCategory == "All") true else product.category == selectedCategory
            val matchesSearch =  product.name.contains(currentQuery, ignoreCase = true)
            matchesCategory && matchesSearch
        }

        _filteredProducts.value = filtered

    }

}