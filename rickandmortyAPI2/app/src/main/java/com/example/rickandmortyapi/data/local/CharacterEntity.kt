package com.example.rickandmortyapi.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.rickandmortyapi.data.model.Character

@Entity("character")
data class CharacterEntity(
    @PrimaryKey
    val id: Long,
    val name: String,
    val origin: String?,
    val image: String?,
)

fun Character.toEntity(): CharacterEntity {
    return CharacterEntity(
        id = this.id,
        name = this.name,
        origin = this.origin,
        image = this.image
    )
}

fun List<Character>.toEntity():List<CharacterEntity> = this.map(Character::toEntity)

fun CharacterEntity.toModel(): Character {
    return Character(
        id = this.id,
        name = this.name,
        origin = this.origin ?: "",
        image = this.image ?: ""
    )
}

fun List<CharacterEntity>.toModel(): List<Character> {
    return this.map(CharacterEntity::toModel)
}