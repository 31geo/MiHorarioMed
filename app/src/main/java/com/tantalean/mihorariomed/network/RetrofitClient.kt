package com.tantalean.mihorariomed.network

import com.google.gson.GsonBuilder
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    // API desplegada en Render
    private const val BASE_URL = "https://pedido-api-a5p1.onrender.com/"

    private val gson = GsonBuilder()
        .serializeNulls().create()

    val apiService: TomaApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
            .create(TomaApiService::class.java)
    }
}
