
package com.example.registrodeincidencias.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.registrodeincidencias.data.Incidencia
import com.example.registrodeincidencias.data.IncidenciaRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class IncidenciaViewModel(
    private val repository: IncidenciaRepository
) : ViewModel() {

    var titulo by mutableStateOf("")
        private set

    var prioridad by mutableStateOf("Media")
        private set

    val incidencias = repository.listar().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun actualizarTitulo(valor: String) {
        titulo = valor
    }

    fun seleccionarPrioridad(valor: String) {
        prioridad = valor
    }

    fun guardarIncidencia(
        titulo: String,
        descripcion: String,
        prioridad: String,
        alGuardar: () -> Unit
    ) {
        viewModelScope.launch {
            repository.insertar(
                Incidencia(
                    titulo = titulo,
                    descripcion = descripcion,
                    prioridad = prioridad
                )
            )
            alGuardar()
        }
    }
}
