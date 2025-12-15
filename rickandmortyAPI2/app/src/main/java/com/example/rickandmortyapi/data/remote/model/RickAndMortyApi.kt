package com.example.rickandmortyapi.data.remote.model

import retrofit2.http.Query
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.Response

interface RickAndMortyApi {
    @GET("/api/character")
    suspend fun readAllChar(
        @Query("limit")limit: Int = 20,
        @Query("offset")offset: Int = 0
    ): Response<CharacterListRemote>

    @GET("/api/character/{id}")
    suspend fun readOneChar(@Path("id") id: Long): Response<CharacterRemote>

    @GET("/api/location")
    suspend fun readAllLoc(
        @Query("limit")limit: Int = 20,
        @Query("offset")offset: Int = 0
    ): Response<LocationListRemote>

    @GET("/api/character/{id}")
    suspend fun readOneLoc(@Path("id") id: Long): Response<LocationRemote>

    @GET("/api/episode")
    suspend fun readAllEpi(
        @Query("limit")limit: Int = 20,
        @Query("offset")offset: Int = 0
    ): Response<EpisodeListRemote>

    @GET("/api/character/{id}")
    suspend fun readOneEpi(@Path("id") id: Long): Response<EpisodeRemote>
}