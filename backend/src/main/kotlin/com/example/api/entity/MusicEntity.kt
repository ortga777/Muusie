package com.example.api.entity

import jakarta.persistence.*
import lombok.AllArgsConstructor
import lombok.Data
import lombok.NoArgsConstructor
import java.time.LocalDateTime

@Entity
@Table(name = "musics")
@Data
@NoArgsConstructor
@AllArgsConstructor
class MusicEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    
    @Column(nullable = false)
    val title: String = "",
    
    @Column(nullable = false)
    val artist: String = "",
    
    @Column(nullable = false)
    val duration: Long = 0L,
    
    @Column(nullable = false, unique = true)
    val fileKey: String = "",
    
    @Column(columnDefinition = "TEXT")
    val thumbnailUrl: String? = null,
    
    @Column(unique = true)
    val youtubeVideoId: String? = null,
    
    @Column(nullable = false)
    val filePath: String = "",
    
    @Column(nullable = false)
    val fileSize: Long = 0L,
    
    @Column(nullable = false)
    val status: String = "DOWNLOADED", // DOWNLOADING, DOWNLOADED, FAILED
    
    @Column(nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),
    
    @Column(nullable = false)
    val updatedAt: LocalDateTime = LocalDateTime.now(),
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    val user: UserEntity? = null
)
