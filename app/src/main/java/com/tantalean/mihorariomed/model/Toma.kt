package com.tantalean.mihorariomed.model

data class Toma(
    val id: Int? = null,
    val nombre: String = "",
    val dosis: String = "",
    val hora: String = "",
    val frecuencia: String = "",
    val notas: String = "",
    val activo: Boolean = true
)
