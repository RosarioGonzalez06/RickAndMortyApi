package com.example.rickandmortyapi.data.repository

import com.example.rickandmortyapi.data.model.Character
import com.example.rickandmortyapi.data.model.Episode
import com.example.rickandmortyapi.data.model.Location
import kotlinx.coroutines.flow.Flow

interface RickAndMortyRepository {
    suspend fun readOneCharacter(id:Long): Result<Character>
    suspend fun readOneLocation(id:Long): Result<Location>
    suspend fun readOneEpisode(id:Long): Result<Episode>
    suspend fun readAllChar(): Result<List<Character>>
    suspend fun readAllLoc(): Result<List<Location>>
    suspend fun readAllEpi(): Result<List<Episode>>

    fun observeChar(): Flow<Result<List<Character>>>
    fun observeLoc(): Flow<Result<List<Location>>>
    fun observeEpi(): Flow<Result<List<Episode>>>
    //suspend fun delete(pokemon: Pokemon): Result<Int>
    //suspend fun update(pokemon: Pokemon): Result<Int>
    //suspend fun addAll(pokemonList: List<Pokemon>)
}