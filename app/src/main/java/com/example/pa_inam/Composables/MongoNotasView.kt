package com.example.pa_inam.Composables

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.example.pa_inam.network.NoteReportDto
import com.example.pa_inam.network.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class NotasReportState(
    val notas: List<NoteReportDto> = emptyList(),
    val searchText: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)

class NotasReportViewModel : ViewModel() {

    private val _state = MutableStateFlow(NotasReportState())
    val state: StateFlow<NotasReportState> = _state

    init { cargarNotas() }

    fun onSearchTextChange(text: String) {
        _state.value = _state.value.copy(searchText = text)
    }

    fun cargarNotas() {
        viewModelScope.launch {
            try {
                _state.value = _state.value.copy(isLoading = true, error = null)
                val data = RetrofitInstance.apiReportes.getNotas()
                _state.value = _state.value.copy(notas = data, isLoading = false)
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = "Error al cargar notas: ${e.message}"
                )
            }
        }
    }

    fun buscarPorCodigoMatricula() {
        val codigo = _state.value.searchText.trim()
        if (codigo.isEmpty()) return

        viewModelScope.launch {
            try {
                _state.value = _state.value.copy(isLoading = true, error = null)
                val data = RetrofitInstance.apiReportes.getNotasByRegistrationCode(codigo)
                _state.value = _state.value.copy(notas = data, isLoading = false)
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = "No se encontraron notas para esa matrícula o hubo un error"
                )
            }
        }
    }
}