package com.example.data.local

import kotlinx.coroutines.flow.Flow

class CustomDevotionalRepository(private val dao: DevotionalDao) {
    val allCustomDevotionals: Flow<List<CustomDevotionalEntity>> = dao.getAllCustomDevotionals()
    val allJapaProgress: Flow<List<JapaProgressEntity>> = dao.getAllJapaProgress()

    suspend fun saveCustomDevotional(entity: CustomDevotionalEntity): Long {
        return dao.insertCustomDevotional(entity)
    }

    suspend fun deleteCustomDevotional(id: Long) {
        dao.deleteCustomDevotionalById(id)
    }

    suspend fun incrementJapa(mantraKey: String, currentCount: Int, currentMalas: Int) {
        val nextCount = currentCount + 1
        val completedMala = nextCount >= 108
        dao.upsertJapaProgress(
            JapaProgressEntity(
                mantraKey = mantraKey,
                count = if (completedMala) 0 else nextCount,
                totalMalas = if (completedMala) currentMalas + 1 else currentMalas,
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun resetJapa(mantraKey: String) {
        dao.upsertJapaProgress(
            JapaProgressEntity(
                mantraKey = mantraKey,
                count = 0,
                totalMalas = 0,
                updatedAt = System.currentTimeMillis()
            )
        )
    }
}
