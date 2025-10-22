package com.github.letsktor.wishlistapp.Data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wish-table")
data class Wish(
    @PrimaryKey(autoGenerate = true)
    val id: Long=0L,
    @ColumnInfo(name = "wish-title")
    val title: String="",
    @ColumnInfo(name = "wish-desc")
    val description:String=""
)

object DummyWish{
    val wishList =listOf(
        Wish(title = "Almafa", description = "I love apples"),
        Wish(title = "iPad2025", description = "I would like to try it out"),
        Wish(title = "Joker", description = "HIHIIHJIHHH"),
        Wish(title = "Lemon", description = "I like lemons")
    )
}