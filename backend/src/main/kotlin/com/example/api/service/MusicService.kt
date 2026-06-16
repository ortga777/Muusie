package com.example.api.service

import com.example.api.entity.MusicEntity
import com.example.api.model.CreateMusicDTO
import com.example.api.model.MusicDTO
import com.example.api.repository.MusicRepository
import lombok.extern.slf4j.Slf4j
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime
import java.util.*
import kotlin.NoSuchElementException

@Service
@Transactional
@Slf4j
class MusicService(
    private val musicRepository: MusicRepository,
    private val youtubeDownloadService: YoutubeDownloadService
) {
    
    fun getAllMusics(pageable: Pageable): Page<MusicDTO> {
        return musicRepository.findAll(pageable).map { it.toDTO() }
    }
    
    fun searchMusics(query: String, pageable: Pageable): Page<MusicDTO> {
        return musicRepository.findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCase(
            query, query, pageable
        ).map { it.toDTO() }
    }
    
    fun getMusicById(id: Long): MusicDTO {
        val music = musicRepository.findById(id)
            .orElseThrow { NoSuchElementException("Música não encontrada com ID: $id") }
        return music.toDTO()
    }
    
    fun downloadMusicFromYoutube(youtubeVideoId: String, createDTO: CreateMusicDTO): MusicDTO {
        // Verificar se já existe
        val existing = musicRepository.findByYoutubeVideoId(youtubeVideoId)
        if (existing != null) {
            return existing.toDTO()
        }
        
        // Fazer download
        val downloadResult = youtubeDownloadService.downloadAudio(youtubeVideoId)
        
        // Salvar no banco
        val music = MusicEntity(
            title = createDTO.title,
            artist = createDTO.artist,
            duration = createDTO.duration,
            youtubeVideoId = youtubeVideoId,
            thumbnailUrl = createDTO.thumbnailUrl,
            filePath = downloadResult.filePath,
            fileKey = UUID.randomUUID().toString(),
            fileSize = downloadResult.fileSize,
            status = "DOWNLOADED",
            createdAt = LocalDateTime.now(),
            updatedAt = LocalDateTime.now()
        )
        
        val saved = musicRepository.save(music)
        return saved.toDTO()
    }
    
    fun deleteMusic(id: Long) {
        val music = musicRepository.findById(id)
            .orElseThrow { NoSuchElementException("Música não encontrada com ID: $id") }
        
        // Deletar arquivo
        youtubeDownloadService.deleteFile(music.filePath)
        
        // Deletar registro
        musicRepository.delete(music)
    }
    
    fun getDownloadedMusicsByStatus(status: String, pageable: Pageable): Page<MusicDTO> {
        return musicRepository.findByStatus(status, pageable).map { it.toDTO() }
    }
    
    private fun MusicEntity.toDTO() = MusicDTO(
        id = this.id!!,
        title = this.title,
        artist = this.artist,
        duration = this.duration,
        fileKey = this.fileKey,
        thumbnailUrl = this.thumbnailUrl,
        youtubeVideoId = this.youtubeVideoId,
        fileSize = this.fileSize,
        status = this.status,
        createdAt = this.createdAt,
        updatedAt = this.updatedAt
    )
}
