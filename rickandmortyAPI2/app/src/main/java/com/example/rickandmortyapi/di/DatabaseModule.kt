package com.example.rickandmortyapi.di

import android.content.Context
import androidx.room.Room
import com.example.rickandmortyapi.data.local.CharacterDao
import com.example.rickandmortyapi.data.local.CharacterDatabase
import com.example.rickandmortyapi.data.model.Character
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext applicationContext: Context
    ): CharacterDatabase {
        val database = Room.databaseBuilder(
            context = applicationContext,
            klass = CharacterDatabase::class.java,
            name = "character-db"
        ).build()
        return database;
    }

    @Provides
    fun provideCharacterDao(
        database: CharacterDatabase
    ): CharacterDao {
        return database.getCharacterDao()
    }
}