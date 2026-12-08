package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "custom_devotionals")
data class CustomDevotionalEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val deityId: String,
    val customDeityName: String,
    val devotionalType: String, // CHALISA, AARTI, MANTRA
    val titleEn: String,
    val titleHi: String,
    val versesHi: String, // newline-separated verses
    val versesEn: String, // newline-separated verses
    val benefitsEn: String,
    val benefitsHi: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "japa_progress")
data class JapaProgressEntity(
    @PrimaryKey val mantraKey: String,
    val count: Int = 0,
    val totalMalas: Int = 0,
    val updatedAt: Long = System.currentTimeMillis()
)
