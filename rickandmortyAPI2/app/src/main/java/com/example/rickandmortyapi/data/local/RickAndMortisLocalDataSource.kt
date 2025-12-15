package com.example.rickandmortyapi.data.local

import com.example.rickandmortyapi.data.model.Episode
import com.example.rickandmortyapi.data.model.Location
import com.example.rickandmortyapi.data.repository.RickAndMortyDataSource
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.withContext
import javax.inject.Inject

class RickAndMortisLocalDataSource @Inject constructor(
private val scope: CoroutineScope,
private val characterDao: CharacterDao
): RickAndMortyDataSource {


    override suspend fun readOneCharacter(id: Long): Result<com.example.rickandmortyapi.data.model.Character> {
        TODO("Not yet implemented")
    }

    override suspend fun readOneLocation(id: Long): Result<Location> {
        TODO("Not yet implemented")
    }

    override suspend fun readOneEpisode(id: Long): Result<Episode> {
        TODO("Not yet implemented")
    }

    override suspend fun readAllChar(): Result<List<com.example.rickandmortyapi.data.model.Character>> {
        TODO("Not yet implemented")
    }

    override suspend fun readAllLoc(): Result<List<Location>> {
        TODO("Not yet implemented")
    }

    override suspend fun readAllEpi(): Result<List<Episode>> {
        TODO("Not yet implemented")
    }

    override fun observeChar(): Flow<Result<List<com.example.rickandmortyapi.data.model.Character>>> {
        TODO("Not yet implemented")
    }

    override fun observeLoc(): Flow<Result<List<Location>>> {
        TODO("Not yet implemented")
    }

    override fun observeEpi(): Flow<Result<List<Episode>>> {
        TODO("Not yet implemented")
    }
}
