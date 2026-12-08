package com.example.data.content

import com.example.data.model.Deity
import com.example.data.model.DeityCategory

object DeityCatalog {
    val majorDeities: List<Deity> =
        MajorDeitiesPart1.all + MajorDeitiesPart2.all + MajorDeitiesPart3.all

    val regionalDeities: List<Deity> = RegionalDeitiesData.all

    val allDeities: List<Deity> = majorDeities + regionalDeities

    fun findById(id: String): Deity? = allDeities.find { it.id == id }

    fun byCategory(category: DeityCategory): List<Deity> =
        allDeities.filter { it.category == category }
}
