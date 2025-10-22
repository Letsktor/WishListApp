package com.github.letsktor.wishlistapp

import android.app.Application
import com.github.letsktor.wishlistapp.Data.Graph

class WishListApp: Application() {
    override fun onCreate() {
        super.onCreate()
        Graph.provide(this)
    }
}