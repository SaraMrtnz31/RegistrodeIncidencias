
package com.example.registrodeincidencias.data

import kotlinx.coroutines.flow.Flow

class IncidenciaRepository(
    private val incidenciaDao: IncidenciaDao
) {
    suspend fun insertar(incidencia: Incidencia) {
        incidenciaDao.insertar(incidencia)
    }

    fun listar(): Flow<List<Incidencia>> {
        return incidenciaDao.listar()
    }
}
