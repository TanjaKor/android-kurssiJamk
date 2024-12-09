package com.example.mycompanyapp.network

import com.example.mycompanyapp.model.NewsData
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface NewsApiService {
    @GET("news")
    suspend fun getNews(): List<NewsData>
}

object NewsApi {
    private const val BASE_URL = " https://student.labranet.jamk.fi/~AB3775/"
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val retrofitService : NewsApiService by lazy {
        retrofit.create(NewsApiService::class.java)
    }
}