package com.tantalean.mihorariomed.network

import com.tantalean.mihorariomed.model.Toma
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface TomaApiService {

    @GET("tomas")
    suspend fun getTomas(): List<Toma>

    @POST("tomas")
    suspend fun createToma(@Body toma: Toma): Toma

    @PUT("tomas/{id}")
    suspend fun updateToma(@Path("id") id: Int, @Body toma: Toma): Toma

    @DELETE("tomas/{id}")
    suspend fun deleteToma(@Path("id") id: Int)
}
