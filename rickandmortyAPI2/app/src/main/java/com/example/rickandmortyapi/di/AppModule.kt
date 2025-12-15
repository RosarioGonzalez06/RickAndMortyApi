package com.example.rickandmortyapi.di

import com.example.rickandmortyapi.data.local.RickAndMortisLocalDataSource
import com.example.rickandmortyapi.data.remote.model.RickAndMortyRemoteDataSource
import com.example.rickandmortyapi.data.repository.RickAndMortyDataSource
import com.example.rickandmortyapi.data.repository.RickAndMortyRepository
import com.example.rickandmortyapi.data.repository.RickAndMortyRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Qualifier
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {
    @Singleton
    @Binds
    @RemoteDataSource
    abstract fun bindsRemoteRickAndMortyRemoteDataSource(ds: RickAndMortyRemoteDataSource): RickAndMortyDataSource

    @Singleton
    @Binds
    @LocalDataSource
    abstract fun bindsLocalRickAndMortyRemoteDataSource(ds: RickAndMortisLocalDataSource): RickAndMortyDataSource

    @Binds
    @Singleton
    abstract fun bindRickAndMortyRepository(repository: RickAndMortyRepositoryImpl): RickAndMortyRepository
    //abstract fun bindPokemonRepository(repository: PokemonFakeRemoteRepository): PokemonRepository
    //abstract fun bindPokemonRepository(repository: PokemonInMemoryRepository): PokemonRepository
}

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class LocalDataSource

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class RemoteDataSource