package com.example.api.model

import java.time.LocalDateTime

data class PlaylistDTO(
    val id: Long,
    val name: String,
    val description: String? = null,
    val musicCount: Int = 0,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)

data class CreatePlaylistDTO(
    val name: String,
    val description: String? = null
)

data class PlaylistDetailDTO(
    val id: Long,
    val name: String,
    val description: String? = null,
    val musics: List<MusicDTO> = emptyList(),
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)
