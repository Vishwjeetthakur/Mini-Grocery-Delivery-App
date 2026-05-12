package com.vishwajeet.minigrocerydeliveryapp.data.local

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.vishwajeet.minigrocerydeliveryapp.data.model.Product

@Dao
interface CartDao {

    @Query("SELECT * FROM cart_item")
    fun getAllCartItems(): LiveData<List<Product>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(item : Product)


    @Query("UPDATE cart_item SET quantity = :newQuantity WHERE id = :productId")
    suspend fun updateQuantity(productId: Int, newQuantity: Int)

   @Delete
    suspend fun deleteProduct(item : Product)

    @Query("DELETE FROM cart_item")
    suspend fun clearCart()


}