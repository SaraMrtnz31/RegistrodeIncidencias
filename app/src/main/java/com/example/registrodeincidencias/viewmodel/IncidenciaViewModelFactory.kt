
package com.example.registrodeincidencias.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.registrodeincidencias.data.AppDatabase
import com.example.registrodeincidencias.data.IncidenciaRepository

class IncidenciaViewModelFactory(
    private val context: Context
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(IncidenciaViewModel::class.java)) {
            val dao = AppDatabase
                .getDatabase(context)
                .incidenciaDao()

            val repository = IncidenciaRepository(dao)

            @Suppress("UNCHECKED_CAST")
            return IncidenciaViewModel(repository) as T
        }

        throw IllegalArgumentException("ViewModel desconocido")
    }
}
