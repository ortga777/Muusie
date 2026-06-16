package com.example.mobile.service

import android.content.Context
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import com.example.mobile.model.Music

class AudioPlayerService(context: Context) {
    
    private val exoPlayer: ExoPlayer = ExoPlayer.Builder(context).build()
    
    private var currentPlaylist = mutableListOf<Music>()
    private var currentIndex = 0
    
    fun addToQueue(music: Music) {
        currentPlaylist.add(music)
        updatePlayer()
    }
    
    fun setQueue(playlist: List<Music>) {
        currentPlaylist = playlist.toMutableList()
        currentIndex = 0
        updatePlayer()
    }
    
    fun play() {
        exoPlayer.play()
    }
    
    fun pause() {
        exoPlayer.pause()
    }
    
    fun stop() {
        exoPlayer.stop()
    }
    
    fun playNext() {
        if (currentIndex < currentPlaylist.size - 1) {
            currentIndex++
            updatePlayer()
            play()
        }
    }
    
    fun playPrevious() {
        if (currentIndex > 0) {
            currentIndex--
            updatePlayer()
            play()
        }
    }
    
    fun seekTo(position: Long) {
        exoPlayer.seekTo(position)
    }
    
    fun setVolume(volume: Float) {
        exoPlayer.volume = volume.coerceIn(0f, 1f)
    }
    
    fun getCurrentPosition(): Long = exoPlayer.currentPosition
    
    fun getDuration(): Long = exoPlayer.duration
    
    fun isPlaying(): Boolean = exoPlayer.isPlaying
    
    fun getCurrentMusic(): Music? = if (currentIndex < currentPlaylist.size) {
        currentPlaylist[currentIndex]
    } else null
    
    fun getPlaylist(): List<Music> = currentPlaylist
    
    private fun updatePlayer() {
        if (currentPlaylist.isNotEmpty() && currentIndex < currentPlaylist.size) {
            val music = currentPlaylist[currentIndex]
            val mediaItem = MediaItem.Builder()
                .setUri(music.filePath)
                .setMediaMetadata(
                    androidx.media3.common.MediaMetadata.Builder()
                        .setTitle(music.title)
                        .setArtist(music.artist)
                        .build()
                )
                .build()
            exoPlayer.setMediaItem(mediaItem)
            exoPlayer.prepare()
        }
    }
    
    fun release() {
        exoPlayer.release()
    }
}
