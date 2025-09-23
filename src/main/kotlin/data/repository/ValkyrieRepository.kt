package com.training.data.repository

import com.training.data.model.request.CreateValkyrieRequest
import com.training.data.model.response.data.BattleSuit
import com.training.data.model.response.data.BattleSuitType
import com.training.data.model.response.data.Valkyrie

class ValkyrieRepository {
    private val valkyries = mutableListOf(
        Valkyrie(
            id = 1,
            name = "Raiden Mei",
            bio = "Former 3rd Herrscher, now fights for humanity",
            description = "Raiden Mei was the 3rd Herrscher of Thunder...",
            image = "https://example.com/mei.jpg",
            region = "Nagazora City",
            battlesuit = listOf(
                BattleSuit("Lightning Empress", BattleSuitType.PSY),
                BattleSuit("Crimson Impulse", BattleSuitType.BIO),
                BattleSuit("Shadow Dash", BattleSuitType.MECH),
                BattleSuit("Herrscher of Thunder", BattleSuitType.PSY)
            )
        ),
        Valkyrie(
            id = 2,
            name = "Seele Vollerei",
            bio = "Quantum warrior with dual personality",
            description = "Seele possesses unique quantum abilities...",
            image = "https://example.com/seele.jpg",
            region = "Orphanage",
            battlesuit = listOf(
                BattleSuit("Swallowtail Phantasm", BattleSuitType.QUA),
                BattleSuit("Stygian Nymph", BattleSuitType.QUA)
            )
        ),
        Valkyrie(
            id = 3,
            name = "Durandal",
            bio = "Strongest S-rank Valkyrie of Schicksal",
            description = "Bianca Ataegina, known as Durandal...",
            image = "https://example.com/durandal.jpg",
            region = "Europe",
            battlesuit = listOf(
                BattleSuit("Bright Knight: Excelsis", BattleSuitType.MECH),
                BattleSuit("Dea Anchora", BattleSuitType.IMG),
                BattleSuit("Palatinus Equinox", BattleSuitType.IMG)
            )
        )
    )

    private var nextId = 4

    fun getAllValkyries(): List<Valkyrie> = valkyries.toList()

    fun getValkyrieById(id: Int): Valkyrie? = valkyries.find { it.id == id }

    fun createValkyrie(
        request: CreateValkyrieRequest
    ): Valkyrie {
        val newValkyrie = Valkyrie(
            id = nextId++,
            name = request.name,
            bio = request.bio,
            description = request.description,
            image = request.image,
            region = request.region,
            battlesuit = request.battlesuit
        )
        valkyries.add(newValkyrie)
        return newValkyrie
    }

    fun updateValkyrie(id: Int, updatedValkyrie: Valkyrie): Valkyrie? {
        val index = valkyries.indexOfFirst { it.id == id }
        if (index == -1) return null

        val valkyrie = updatedValkyrie.copy(id = id)
        valkyries[index] = valkyrie
        return valkyrie
    }

    fun deleteValkyrie(id: Int): Boolean {
        return valkyries.removeIf { it.id == id }
    }

    // Extra: Search by name
    fun searchValkyriesByName(query: String): List<Valkyrie> {
        return valkyries.filter { it.name.contains(query, ignoreCase = true) }
    }

    // Extra: Filter by region
    fun getValkyriesByRegion(region: String): List<Valkyrie> {
        return valkyries.filter { it.region.equals(region, ignoreCase = true) }
    }
}