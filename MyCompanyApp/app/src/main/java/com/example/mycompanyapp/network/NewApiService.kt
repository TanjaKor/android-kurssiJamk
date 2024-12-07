package com.example.mycompanyapp.network

import com.example.mycompanyapp.model.NewsResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface NewsApiService {
    @GET("posts")
    suspend fun getNews(): NewsResponse
}

object NewsApi {
    private const val BASE_URL = "https://dummyjson.com/"
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val retrofitService : NewsApiService by lazy {
        retrofit.create(NewsApiService::class.java)
    }
}