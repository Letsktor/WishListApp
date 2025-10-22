package com.github.letsktor.wishlistapp.Data

import kotlinx.coroutines.flow.Flow

class WishRepository(private val wishDAO: WishDAO) {
    suspend  fun addAWish(wish: Wish){
        wishDAO.addAWish(wish)
    }
    fun getWises(): Flow<List<Wish>> = wishDAO.getAllWishes()
    fun getAWishById(id:Long): Flow<Wish> {
        return wishDAO.getAWishById(id)
    }
    suspend fun updateAWish(wish: Wish){
        wishDAO.updateAWish(wish)
    }
    suspend fun deleteAWish(wish: Wish){
        wishDAO.deleteAWish(wish)
    }

}