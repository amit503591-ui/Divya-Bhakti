package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DevotionalDao {
    @Query("SELECT * FROM custom_devotionals ORDER BY createdAt DESC")
    fun getAllCustomDevotionals(): Flow<List<CustomDevotionalEntity>>

    @Query("SELECT * FROM custom_devotionals WHERE deityId = :deityId ORDER BY createdAt DESC")
    fun getCustomDevotionalsForDeity(deityId: String): Flow<List<CustomDevotionalEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCustomDevotional(entity: CustomDevotionalEntity): Long

    @Query("DELETE FROM custom_devotionals WHERE id = :id")
    suspend fun deleteCustomDevotionalById(id: Long)

    @Query("SELECT * FROM japa_progress")
    fun getAllJapaProgress(): Flow<List<JapaProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertJapaProgress(progress: JapaProgressEntity)
}
