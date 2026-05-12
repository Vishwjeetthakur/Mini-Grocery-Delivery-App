package com.vishwajeet.minigrocerydeliveryapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_item")
data class Product(
    @PrimaryKey
    val id : Int ,
    val name : String,
    val price : Double,
    val image : Int,
    val category: String,
    val quantity : Int = 1
)