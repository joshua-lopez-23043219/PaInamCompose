package com.example.pa_inam.Composables

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pa_inam.network.TeacherDto
import com.example.pa_inam.network.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class MaestrosReportState(
    val maestros: List<TeacherDto> = emptyList(),
    val searchText: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)

class MaestrosReportViewModel : ViewModel() {

    private val _state = MutableStateFlow(MaestrosReportState())
    val state: StateFlow<MaestrosReportState> = _state

    init { cargarMaestros() }

    fun onSearchTextChange(text: String) {
        _state.value = _state.value.copy(searchText = text)
    }

    fun cargarMaestros() {
        viewModelScope.launch {
            try {
                _state.value = _state.value.copy(isLoading = true, error = null)
                val data = RetrofitInstance.apiReportes.getMaestros()
                _state.value = _state.value.copy(maestros = data, isLoading = false)
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = "Error al cargar maestros: ${e.message}"
                )
            }
        }
    }

    fun buscarPorCodigo() {
        val codigo = _state.value.searchText.trim()
        if (codigo.isEmpty()) return

        viewModelScope.launch {
            try {
                _state.value = _state.value.copy(isLoading = true, error = null)
                val maestro = RetrofitInstance.apiReportes.getMaestroByCode(codigo)
                _state.value = _state.value.copy(maestros = listOf(maestro), isLoading = false)
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = "No se encontró el maestro o hubo un error"
                )
            }
        }
    }
}