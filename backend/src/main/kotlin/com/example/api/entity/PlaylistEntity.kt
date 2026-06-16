package com.example.api.entity

import jakarta.persistence.*
import lombok.AllArgsConstructor
import lombok.Data
import lombok.NoArgsConstructor
import java.time.LocalDateTime

@Entity
@Table(name = "playlists")
@Data
@NoArgsConstructor
@AllArgsConstructor
class PlaylistEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    
    @Column(nullable = false)
    val name: String = "",
    
    @Column(columnDefinition = "TEXT")
    val description: String? = null,
    
    @Column(nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),
    
    @Column(nullable = false)
    val updatedAt: LocalDateTime = LocalDateTime.now(),
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    val user: UserEntity? = null,
    
    @ManyToMany
    @JoinTable(
        name = "playlist_musics",
        joinColumns = [JoinColumn(name = "playlist_id")],
        inverseJoinColumns = [JoinColumn(name = "music_id")]
    )
    val musics: MutableList<MusicEntity> = mutableListOf()
)
