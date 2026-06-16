package com.example.api.repository

import com.example.api.entity.MusicEntity
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface MusicRepository : JpaRepository<MusicEntity, Long> {
    fun findByYoutubeVideoId(youtubeVideoId: String): MusicEntity?
    fun findByFileKey(fileKey: String): MusicEntity?
    fun findByStatus(status: String, pageable: Pageable): Page<MusicEntity>
    fun findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCase(
        title: String,
        artist: String,
        pageable: Pageable
    ): Page<MusicEntity>
}
