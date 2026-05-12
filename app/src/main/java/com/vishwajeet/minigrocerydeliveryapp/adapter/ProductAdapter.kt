package com.vishwajeet.minigrocerydeliveryapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.vishwajeet.minigrocerydeliveryapp.data.model.Product
import com.vishwajeet.minigrocerydeliveryapp.databinding.ItemProductBinding

class ProductAdapter(
    private var productList: List<Product>,
    private val onItemClicked: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductAdapter.ProductViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ProductAdapter.ProductViewHolder,
        position: Int
    ) {

        holder.bind(productList[position])
    }

    override fun getItemCount(): Int {
        return productList.size
    }

    fun updateList(newList : List<Product>){
        productList = newList
        notifyDataSetChanged()
    }


    inner class ProductViewHolder(
        private val binding: ItemProductBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(product: Product) {
            binding.imgProduct.setImageResource(product.image)

            binding.tvName.text = product.name
            binding.tvPrice.text = "${product.price}"

            binding.btnAddToCart.setOnClickListener {

           onItemClicked(product)


            }
        }

    }

}