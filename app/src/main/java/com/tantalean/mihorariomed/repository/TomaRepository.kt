package com.tantalean.mihorariomed.repository

import com.tantalean.mihorariomed.model.Toma
import com.tantalean.mihorariomed.network.RetrofitClient

class TomaRepository {

    private val api = RetrofitClient.apiService

    suspend fun getTomas(): List<Toma> = api.getTomas()

    suspend fun createToma(toma: Toma): Toma = api.createToma(toma)

    suspend fun updateToma(id: Int, toma: Toma): Toma = api.updateToma(id, toma)

    suspend fun deleteToma(id: Int) = api.deleteToma(id)
}
