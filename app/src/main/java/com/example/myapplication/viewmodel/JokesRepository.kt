package com.example.myapplication.viewmodel

import com.example.myapplication.model.network.RetrofitInstance

class JokesRepository {

    suspend fun getCategories() = RetrofitInstance.api.getCategories()

    suspend fun getCategoryJoke(category: String) = RetrofitInstance.api.getRandomJokes(category)
}