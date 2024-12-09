package com.example.mycompanyapp.network

import com.example.mycompanyapp.model.Employee
import com.example.mycompanyapp.model.NewsResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET


interface EmployeesApiService {
    @GET("employees")
    suspend fun getEmployees(): List<Employee>
}

object EmployeesApi {
    private const val BASE_URL = "https://student.labranet.jamk.fi/~AB3775/"
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val retrofitService : EmployeesApiService by lazy {
        retrofit.create(EmployeesApiService::class.java)
    }
}