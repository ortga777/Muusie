package com.example.mobile.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "playlist")
data class Playlist(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val description: String = "",
    val dateCreated: Long = System.currentTimeMillis(),
    val lastModified: Long = System.currentTimeMillis()
) : Serializable

@Entity(tableName = "playlist_music", primaryKeys = ["playlistId", "musicId"])
data class PlaylistMusic(
    val playlistId: Long,
    val musicId: Long,
    val position: Int = 0
)

data class PlaylistWithMusic(
    val playlist: Playlist,
    val musicList: List<Music> = emptyList()
)
