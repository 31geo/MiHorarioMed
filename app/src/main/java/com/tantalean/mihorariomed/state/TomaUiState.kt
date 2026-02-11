package com.tantalean.mihorariomed.state

import com.tantalean.mihorariomed.model.Toma

data class TomaUiState(
    val tomas: List<Toma> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val selectedToma: Toma? = null,
    val operationSuccess: Boolean = false
)
