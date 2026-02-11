package com.tantalean.mihorariomed.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tantalean.mihorariomed.model.Toma
import com.tantalean.mihorariomed.repository.TomaRepository
import com.tantalean.mihorariomed.state.TomaUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TomaViewModel : ViewModel() {

    private val repository = TomaRepository()

    private val _uiState = MutableStateFlow(TomaUiState())
    val uiState: StateFlow<TomaUiState> = _uiState.asStateFlow()

    init {
        loadTomas()
    }

    fun loadTomas() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            try {
                val tomas = repository.getTomas()
                _uiState.value = _uiState.value.copy(tomas = tomas, isLoading = false)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Error al cargar las tomas: ${e.localizedMessage ?: "Sin conexión"}"
                )
            }
        }
    }

    fun createToma(toma: Toma) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true, errorMessage = null, operationSuccess = false
            )
            try {
                repository.createToma(toma)
                _uiState.value = _uiState.value.copy(isLoading = false, operationSuccess = true)
                loadTomas()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Error al guardar: ${e.localizedMessage ?: "Sin conexión"}"
                )
            }
        }
    }

    fun updateToma(id: Int, toma: Toma) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true, errorMessage = null, operationSuccess = false
            )
            try {
                repository.updateToma(id, toma)
                _uiState.value = _uiState.value.copy(isLoading = false, operationSuccess = true)
                loadTomas()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Error al actualizar: ${e.localizedMessage ?: "Sin conexión"}"
                )
            }
        }
    }

    fun deleteToma(id: Int) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            try {
                repository.deleteToma(id)
                loadTomas()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Error al eliminar: ${e.localizedMessage ?: "Sin conexión"}"
                )
            }
        }
    }

    fun selectToma(toma: Toma) {
        _uiState.value = _uiState.value.copy(selectedToma = toma)
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }

    fun clearOperationSuccess() {
        _uiState.value = _uiState.value.copy(operationSuccess = false)
    }
}
