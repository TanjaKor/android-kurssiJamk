package com.example.mycompanyapp.network

import com.example.mycompanyapp.model.NewsData
import com.example.mycompanyapp.model.Office
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface OfficesApiService {
    @GET("locations")
    suspend fun getOffices(): List<Office>
}

object OfficesApi {
    private const val BASE_URL = " https://student.labranet.jamk.fi/~AB3775/"
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val retrofitService : OfficesApiService by lazy {
        retrofit.create(OfficesApiService::class.java)
    }
}