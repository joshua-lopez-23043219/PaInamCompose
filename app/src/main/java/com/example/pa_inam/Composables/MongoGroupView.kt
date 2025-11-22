package com.example.pa_inam.Composables

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pa_inam.network.RetrofitInstance
import com.example.pa_inam.network.GroupDto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.pa_inam.network.ReportesApi


data class GruposReportState(
    val grupos: List<GroupDto> = emptyList(),
    val searchText: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)

class GruposReportViewModel(
    private val api: ReportesApi        // <<--- inyectamos la API
) : ViewModel() {

    private val _state = MutableStateFlow(GruposReportState())
    val state: StateFlow<GruposReportState> = _state

    init {
        // al entrar a la pantalla, cargar listado
        cargarGrupos()
    }

    fun onSearchTextChange(text: String) {
        _state.value = _state.value.copy(searchText = text)
    }

    fun cargarGrupos() {
        viewModelScope.launch {
            try {
                _state.value = _state.value.copy(isLoading = true, error = null)

                val response = api.getGrupos()      // <--- aquí usamos api

                _state.value = _state.value.copy(
                    grupos = response,
                    isLoading = false
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = "Error al cargar grupos: ${e.message}"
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

                val grupo = api.getGrupoByCode(codigo)   // <--- aquí también

                _state.value = _state.value.copy(
                    grupos = listOf(grupo),
                    isLoading = false
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = "No se encontró el grupo o hubo un error"
                )
            }
        }
    }
}
