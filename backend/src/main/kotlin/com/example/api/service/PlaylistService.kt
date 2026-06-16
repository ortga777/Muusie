package com.example.api.service

import com.example.api.entity.PlaylistEntity
import com.example.api.model.CreatePlaylistDTO
import com.example.api.model.PlaylistDTO
import com.example.api.model.PlaylistDetailDTO
import com.example.api.model.MusicDTO
import com.example.api.repository.PlaylistRepository
import com.example.api.repository.MusicRepository
import lombok.extern.slf4j.Slf4j
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime
import kotlin.NoSuchElementException

@Service
@Transactional
@Slf4j
class PlaylistService(
    private val playlistRepository: PlaylistRepository,
    private val musicRepository: MusicRepository
) {
    
    fun getAllPlaylists(): List<PlaylistDTO> {
        return playlistRepository.findAll().map { it.toDTO() }
    }
    
    fun getPlaylistById(id: Long): PlaylistDetailDTO {
        val playlist = playlistRepository.findById(id)
            .orElseThrow { NoSuchElementException("Playlist não encontrada com ID: $id") }
        return playlist.toDetailDTO()
    }
    
    fun createPlaylist(createDTO: CreatePlaylistDTO): PlaylistDTO {
        val playlist = PlaylistEntity(
            name = createDTO.name,
            description = createDTO.description,
            createdAt = LocalDateTime.now(),
            updatedAt = LocalDateTime.now()
        )
        val saved = playlistRepository.save(playlist)
        return saved.toDTO()
    }
    
    fun updatePlaylist(id: Long, createDTO: CreatePlaylistDTO): PlaylistDTO {
        val playlist = playlistRepository.findById(id)
            .orElseThrow { NoSuchElementException("Playlist não encontrada com ID: $id") }
        
        playlist.name = createDTO.name
        playlist.description = createDTO.description
        playlist.updatedAt = LocalDateTime.now()
        
        val updated = playlistRepository.save(playlist)
        return updated.toDTO()
    }
    
    fun deletePlaylist(id: Long) {
        val playlist = playlistRepository.findById(id)
            .orElseThrow { NoSuchElementException("Playlist não encontrada com ID: $id") }
        playlistRepository.delete(playlist)
    }
    
    fun addMusicToPlaylist(playlistId: Long, musicId: Long): PlaylistDetailDTO {
        val playlist = playlistRepository.findById(playlistId)
            .orElseThrow { NoSuchElementException("Playlist não encontrada") }
        val music = musicRepository.findById(musicId)
            .orElseThrow { NoSuchElementException("Música não encontrada") }
        
        if (!playlist.musics.any { it.id == musicId }) {
            playlist.musics.add(music)
            playlist.updatedAt = LocalDateTime.now()
            playlistRepository.save(playlist)
        }
        
        return playlist.toDetailDTO()
    }
    
    fun removeMusicFromPlaylist(playlistId: Long, musicId: Long): PlaylistDetailDTO {
        val playlist = playlistRepository.findById(playlistId)
            .orElseThrow { NoSuchElementException("Playlist não encontrada") }
        
        playlist.musics.removeIf { it.id == musicId }
        playlist.updatedAt = LocalDateTime.now()
        playlistRepository.save(playlist)
        
        return playlist.toDetailDTO()
    }
    
    private fun PlaylistEntity.toDTO() = PlaylistDTO(
        id = this.id!!,
        name = this.name,
        description = this.description,
        musicCount = this.musics.size,
        createdAt = this.createdAt,
        updatedAt = this.updatedAt
    )
    
    private fun PlaylistEntity.toDetailDTO() = PlaylistDetailDTO(
        id = this.id!!,
        name = this.name,
        description = this.description,
        musics = this.musics.map { music ->
            MusicDTO(
                id = music.id!!,
                title = music.title,
                artist = music.artist,
                duration = music.duration,
                fileKey = music.fileKey,
                thumbnailUrl = music.thumbnailUrl,
                youtubeVideoId = music.youtubeVideoId,
                fileSize = music.fileSize,
                status = music.status,
                createdAt = music.createdAt,
                updatedAt = music.updatedAt
            )
        },
        createdAt = this.createdAt,
        updatedAt = this.updatedAt
    )
}
