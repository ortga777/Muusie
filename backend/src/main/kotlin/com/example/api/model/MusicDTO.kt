package com.example.api.model

import java.time.LocalDateTime

data class MusicDTO(
    val id: Long,
    val title: String,
    val artist: String,
    val duration: Long,
    val fileKey: String,
    val thumbnailUrl: String? = null,
    val youtubeVideoId: String? = null,
    val fileSize: Long,
    val status: String,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)

data class CreateMusicDTO(
    val title: String,
    val artist: String,
    val duration: Long,
    val youtubeVideoId: String,
    val thumbnailUrl: String? = null
)

data class UpdateMusicDTO(
    val title: String? = null,
    val artist: String? = null,
    val duration: Long? = null
)

data class DownloadProgressDTO(
    val musicId: Long,
    val progress: Int, // 0-100
    val status: String, // DOWNLOADING, COMPLETED, FAILED
    val message: String? = null
)
