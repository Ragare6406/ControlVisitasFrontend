package pmdm.proyecto.controlvisitas.cliente.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import pmdm.proyecto.controlvisitas.cliente.data.network.PingClient
import javax.inject.Inject


@HiltViewModel
class AppViewModel @Inject constructor(
    private val pingClient: PingClient
) : ViewModel() {

    var isLoading by mutableStateOf(true)
        private set

    var lastErrorMessage by mutableStateOf<String?>(null)
        private set

    init {
        comprobarConexion()
    }

    private fun comprobarConexion() {
        viewModelScope.launch {
            try {
                // Intento real
                val respuesta = pingClient.ping()
                if (respuesta.isSuccessful) {
                    isLoading = false
                } else {
                    // Opcional: reintentos o fallback
                    lastErrorMessage = "Code: ${respuesta.code()}"
                    isLoading = false
                }
            } catch (e: Exception) {
                // Manejo de excepción (timeout, sin red, etc.)
                lastErrorMessage = e.message
                isLoading = false
            }
        }
    }

    fun retry() {
        isLoading = true
        comprobarConexion()
    }
}