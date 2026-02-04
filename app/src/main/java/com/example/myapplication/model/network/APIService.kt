package com.example.myapplication.model.network

import com.example.myapplication.model.data.Jokes
import retrofit2.http.GET
import retrofit2.http.Query

interface APIService {
    @GET("jokes/categories")
    suspend fun getCategories() : List<String>

    @GET("jokes/random")
    suspend fun getRandomJokes(
        @Query("categories") category : String
    ) : Jokes
}