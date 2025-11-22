package com.example.pa_inam.Composables


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pa_inam.network.RegistrationReportDto
import com.example.pa_inam.network.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class MatriculasReportState(
    val matriculas: List<RegistrationReportDto> = emptyList(),
    val searchText: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)

class MatriculasReportViewModel : ViewModel() {

    private val _state = MutableStateFlow(MatriculasReportState())
    val state: StateFlow<MatriculasReportState> = _state

    init { cargarMatriculas() }

    fun onSearchTextChange(text: String) {
        _state.value = _state.value.copy(searchText = text)
    }

    fun cargarMatriculas() {
        viewModelScope.launch {
            try {
                _state.value = _state.value.copy(isLoading = true, error = null)
                val data = RetrofitInstance.apiReportes.getMatriculas()
                _state.value = _state.value.copy(matriculas = data, isLoading = false)
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = "Error al cargar matrículas: ${e.message}"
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
                val matricula = RetrofitInstance.apiReportes.getMatriculaByCode(codigo)
                _state.value = _state.value.copy(
                    matriculas = listOf(matricula),
                    isLoading = false
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = "No se encontró la matrícula o hubo un error"
                )
            }
        }
    }
}