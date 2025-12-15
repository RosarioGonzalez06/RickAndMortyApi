package com.example.rickandmortyapi.data.remote.model

data class CharacterListRemote(
    val results: List<CharacterRemote>
)

data class CharacterRemote(
    val id: Long,
    val name: String,
    val origin: CharacterOrigin,
    val image: String,
)

data class CharacterOrigin(
    val name: String
)

data class LocationListRemote(
    val results: List<LocationRemote>
)

data class LocationRemote(
    val id: Long,
    val name: String,
    val type: String,
    val dimension: String,
)

data class EpisodeListRemote(
    val results: List<EpisodeRemote>
)

data class EpisodeRemote(
    val id: Long,
    val name: String,
    val air_date: String,
    val episode: String,
)
