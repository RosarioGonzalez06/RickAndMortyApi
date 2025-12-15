package com.example.rickandmortyapi.data.repository

import com.example.rickandmortyapi.data.model.Character
import com.example.rickandmortyapi.data.model.Episode
import com.example.rickandmortyapi.data.model.Location
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.example.rickandmortyapi.di.LocalDataSource
import com.example.rickandmortyapi.di.RemoteDataSource

class RickAndMortyRepositoryImpl @Inject constructor(
    @RemoteDataSource private val remoteDataSource: RickAndMortyDataSource,
    @LocalDataSource private val localDataSource: RickAndMortyDataSource,
    private val scope: CoroutineScope
): RickAndMortyRepository {
    override suspend fun readOneCharacter(id: Long): Result<Character> {
        return remoteDataSource.readOneCharacter(id)
    }
    override suspend fun readAllChar(): Result<List<Character>> {
        return remoteDataSource.readAllChar()
    }

    override suspend fun readOneLocation(id: Long): Result<Location> {
        return remoteDataSource.readOneLocation(id)
    }
    override suspend fun readAllLoc(): Result<List<Location>> {
        return remoteDataSource.readAllLoc()
    }

    override suspend fun readOneEpisode(id: Long): Result<Episode> {
        return remoteDataSource.readOneEpisode(id)
    }
    override suspend fun readAllEpi(): Result<List<Episode>> {
        return remoteDataSource.readAllEpi()
    }
    //override suspend fun delete(pokemon: Pokemon):Result<Int> {
    //    return localDataSource.delete(pokemon)
    //}
    //override suspend fun update(pokemon: Pokemon):Result<Int> {
    //    return localDataSource.update(pokemon)
    //}
    //override suspend fun addAll(pokemonList: List<Pokemon>) {
    //    localDataSource.addAll(pokemonList)
    //}

    override fun observeChar(): Flow<Result<List<Character>>> {
        scope.launch {
            refreshChar()
        }
        return localDataSource.observeChar()
    }

    override fun observeLoc(): Flow<Result<List<Location>>> {
        scope.launch {
            refreshLoc()
        }
        return localDataSource.observeLoc()
    }

    override fun observeEpi(): Flow<Result<List<Episode>>> {
        scope.launch {
            refreshEpi()
        }
        return localDataSource.observeEpi()
    }

    private suspend fun refreshChar() {
        val resultRemoteCharacter = remoteDataSource.readAllChar()
        if (resultRemoteCharacter.isSuccess) {
            localDataSource.addAllCharacter(resultRemoteCharacter.getOrNull()!!)
        }
//        else {
//            localDataSource.isError()
//        }
    }

    private suspend fun refreshLoc() {
        val resultRemoteLocation = remoteDataSource.readAllLoc()
        if (resultRemoteLocation.isSuccess) {
            localDataSource.addAllLoc(resultRemoteLocation.getOrNull()!!)
        }
//        else {
//            localDataSource.isError()
//        }
    }

    private suspend fun refreshEpi() {
        val resultRemoteEpisode = remoteDataSource.readAllEpi()
        if (resultRemoteEpisode.isSuccess) {
            localDataSource.addAllEpi(resultRemoteEpisode.getOrNull()!!)
        }
//        else {
//            localDataSource.isError()
//        }
    }
}