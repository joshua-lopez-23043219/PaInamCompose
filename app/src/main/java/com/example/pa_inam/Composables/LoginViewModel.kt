package com.example.pa_inam.Composables
import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pa_inam.network.AuthApi
import com.example.pa_inam.network.LoginRequest
import com.example.pa_inam.network.TokenManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class LoginState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val success: Boolean = false
)

class LoginViewModel(
    private val appContext: Context,
    private val api: AuthApi = AuthApi.create()
) : ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    val state: StateFlow<LoginState> = _state

    fun login(
        username: String,
        password: String,
        remember: Boolean,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)

            try {
                val response = api.login(LoginRequest(username, password))

                if (response.isSuccessful) {
                    val body = response.body()
                    val accessToken = body?.access

                    if (!accessToken.isNullOrBlank()) {
                        // 👉 guardar token
                     //   TokenManager.saveToken(appContext, accessToken)

                        _state.value = _state.value.copy(
                            isLoading = false,
                            success = true
                        )
                        onSuccess()
                    } else {
                        _state.value = _state.value.copy(
                            isLoading = false,
                            error = "El servidor no devolvió token"
                        )
                    }
                } else {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = "Error ${response.code()}: ${response.message()}"
                    )
                }

            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = "Error de red: ${e.message}"
                )
            }
        }
    }

    fun clearError() {
        _state.value = _state.value.copy(error = null)
    }
}