package com.vishwajeet.minigrocerydeliveryapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.vishwajeet.minigrocerydeliveryapp.data.model.Category
import com.vishwajeet.minigrocerydeliveryapp.databinding.ItemCategoryBinding

class CategoryAdapter(
    private val categoryList: List<Category>,
    private val onCategoryClick: (Category) -> Unit

) : RecyclerView.Adapter<CategoryAdapter.ProductViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductViewHolder {

        val binding = ItemCategoryBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )

        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ProductViewHolder,
        position: Int
    ) {
        holder.bind(categoryList[position])

    }

    override fun getItemCount(): Int {

        return categoryList.size
    }

    inner class ProductViewHolder(
        private val binding: ItemCategoryBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(category: Category) {
            binding.tvCategory.text = category.name
            binding.root.setOnClickListener {
                onCategoryClick(category)
            }

            }
        }



}