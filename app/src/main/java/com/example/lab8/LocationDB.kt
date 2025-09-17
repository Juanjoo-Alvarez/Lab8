package com.example.lab8

object LocationDb {

    private val locations: List<Location> = listOf(
        Location(1, "Earth (C-137)", "Planet", "Dimension C-137"),
        Location(2, "Abadango", "Cluster", "unknown"),
        Location(3, "Citadel of Ricks", "Space station", "unknown"),
        Location(4, "Worldender's lair", "Planet", "unknown"),
        Location(5, "Anatomy Park", "Microverse", "Inside Ruben"),
        Location(6, "Purge Planet", "Planet", "Replacement Dimension"),
        Location(7, "Interdimensional Cable", "TV", "unknown")
    )

    fun getAllLocations(): List<Location> {
        return locations
    }

    fun getLocationById(id: Int): Location? {
        return locations.find { it.id == id }
    }
}
