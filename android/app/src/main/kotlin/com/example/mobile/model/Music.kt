package com.example.mobile.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import java.io.Serializable

@Entity(tableName = "music")
data class Music(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val artist: String,
    val duration: Long = 0L, // em milissegundos
    val filePath: String,
    val thumbnailUrl: String = "",
    val youtubeVideoId: String = "",
    val dateAdded: Long = System.currentTimeMillis(),
    val isFavorite: Boolean = false
) : Serializable
