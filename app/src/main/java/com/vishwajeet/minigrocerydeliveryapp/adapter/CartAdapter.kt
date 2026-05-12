package com.vishwajeet.minigrocerydeliveryapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.vishwajeet.minigrocerydeliveryapp.data.model.Product
import com.vishwajeet.minigrocerydeliveryapp.databinding.ItemCartBinding

class CartAdapter(
    private var cartList: List<Product>,
    private val onIncrease: (Product) -> Unit,
    private val onDecrease: (Product) -> Unit,
    private val onDelete: (Product) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>()
{
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CartViewHolder {
       val binding = ItemCartBinding.inflate(
           LayoutInflater.from(parent.context), parent, false
       )

        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: CartViewHolder,
        position: Int
    ) {
       holder.bind(product = cartList[position])
    }

    override fun getItemCount(): Int {
        return cartList.size
    }

    inner class CartViewHolder(
        private val binding: ItemCartBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(product: Product) {

            binding.imgProduct.setImageResource(product.image)
            binding.tvName.text = product.name
            binding.tvPrice.text = "${product.price}"
            binding.tvQuantity.text = product.quantity.toString()
            binding.btnPlus.setOnClickListener {
                onIncrease(product)
            }
            binding.btnMinus.setOnClickListener {
                onDecrease(product)
            }
            binding.btnDelete.setOnClickListener {
                onDelete(product)
            }
        }
        }

    fun updateList(newList : List<Product>){
        cartList = newList
        notifyDataSetChanged()
    }

    }
