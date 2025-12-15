package com.example.rickandmortyapi.data.remote.model

import com.example.rickandmortyapi.data.model.Episode
import com.example.rickandmortyapi.data.model.Location
import com.example.rickandmortyapi.data.repository.RickAndMortyDataSource
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.shareIn
import javax.inject.Inject
import com.example.rickandmortyapi.data.model.Character

class RickAndMortyRemoteDataSource @Inject constructor(
    private val api: RickAndMortyApi,
    private val scope: CoroutineScope
): RickAndMortyDataSource {
    //override suspend fun addAllChar(characterList: List<Character>) {
     //   TODO("Not yet implemented")
    //}

    override fun observeChar(): Flow<Result<List<Character>>> {
        return flow {
            emit(Result.success(listOf<Character>()))
            val result = readAllChar()
            emit(result)
        }.shareIn(
            scope = scope,
            started = SharingStarted.WhileSubscribed(5_000L),
            replay = 1
        )
    }

    override fun observeLoc(): Flow<Result<List<Location>>> {
        return flow {
            emit(Result.success(listOf<Location>()))
            val result = readAllLoc()
            emit(result)
        }.shareIn(
            scope = scope,
            started = SharingStarted.WhileSubscribed(5_000L),
            replay = 1
        )
    }

    override fun observeEpi(): Flow<Result<List<Episode>>> {
        return flow {
            emit(Result.success(listOf<Episode>()))
            val result = readAllEpi()
            emit(result)
        }.shareIn(
            scope = scope,
            started = SharingStarted.WhileSubscribed(5_000L),
            replay = 1
        )
    }


//    override fun observe(): Flow<Result<List<Pokemon>>> {
//        return flow {
//            emit(Result.success(listOf<Pokemon>()))
//            val finalList = mutableListOf<Pokemon>()
//            val limit = 20
//            val offset = 20
//            var thereAreMoreResults = false
//            do {
//                try {
//                    val response = api.readAll(limit, offset)
//                    if (response.isSuccessful) {
//                        val body =
//                    }
//                }
//                catch ()
//            } while (!thereAreMoreResults)
//        }
//    }

    override suspend fun readAllChar(): Result<List<Character>> {
        try {
        val response = api.readAllChar()
        val finalList = mutableListOf<Character>()
        return if (response.isSuccessful) {
            val body = response.body()!!
            for (result in body.results) {
                val remoteEpisode = readOneCharacter(result.id).getOrNull()
                remoteEpisode?.let { finalList.add(it) }
            }
            Result.success(finalList)
        }
        else {
            val status = response.code() //tipo de error
            Result.failure(RuntimeException())
        }
    }
        catch (ex: Exception) {
            return Result.failure(ex)
        }
    }

    override suspend fun readAllLoc(): Result<List<Location>> {
        try {
            val response = api.readAllLoc()
            val finalList = mutableListOf<Location>()
            return if (response.isSuccessful) {
                val body = response.body()!!
                for (result in body.results) {
                    val remoteEpisode = readOneLocation(result.id).getOrNull()
                    remoteEpisode?.let { finalList.add(it) }
                }
                Result.success(finalList)
            }
            else {
                val status = response.code() //tipo de error
                Result.failure(RuntimeException())
            }
        }
        catch (ex: Exception) {
            return Result.failure(ex)
        }
    }

    override suspend fun readAllEpi(): Result<List<Episode>> {
        try {
            val response = api.readAllLoc()
            val finalList = mutableListOf<Episode>()
            return if (response.isSuccessful) {
                val body = response.body()!!
                for (result in body.results) {
                    val remoteEpisode = readOneEpisode(result.id).getOrNull()
                    remoteEpisode?.let {
                        finalList.add(it)
                    }
                }
                Result.success(finalList)
            }
            else {
                val status = response.code() //tipo de error
                Result.failure(RuntimeException())
            }
        }
        catch (ex: Exception) {
            return Result.failure(ex)
        }
    }

    override suspend fun readOneCharacter(id: Long): Result<Character> {
        val response = api.readOneChar(id)
        return if (response.isSuccessful) {
            val character = response.body()!!.toExternal()
            Result.success(character)
        }
        else {
            Result.failure(RuntimeException())
        }
    }

    override suspend fun readOneLocation(id: Long): Result<Location> {
        val response = api.readOneLoc(id)
        return if (response.isSuccessful) {
            val location = response.body()!!.toExternal()
            Result.success(location)
        }
        else {
            Result.failure(RuntimeException())
        }
    }

    override suspend fun readOneEpisode(id: Long): Result<Episode> {
        TODO("Not yet implemented")
    }

    //override suspend fun delete(pokemon: Pokemon):Result<Int> {
    //    TODO("Not yet implemented")
    //}

    //override suspend fun update(pokemon: Pokemon):Result<Int> {
    //    TODO("Not yet implemented")
    //}

    //override suspend fun isError() {
    //    TODO("Not yet implemented")
    //}
}

//Por qué existe esto?
//Porque la API tiene un JSON así:
//sprites.other.official-artwork.front_default
//pero tú quieres un modelo simple:
//sprite = "...",
//artwork = "..."
//Esto limpia los datos y los adapta a tu app.

//solo para apis complejas que tienen muchos subapartados
fun CharacterRemote.toExternal(): Character {
    return Character(
        id = this.id,
        name = this.name,
        origin = this.origin.name,
        image = this.image
    )
}

fun LocationRemote.toExternal(): Location {
    return Location(
        id = this.id,
        name = this.name,
        type = this.type,
        dimension = this.dimension
    )
}

fun EpisodeRemote.toExternal(): Episode {
    return Episode(
        id = this.id,
        name = this.name,
        air_date = this.air_date,
        episode = this.episode
    )
}