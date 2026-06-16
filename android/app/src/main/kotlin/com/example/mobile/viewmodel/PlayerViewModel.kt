package com.example.mobile.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobile.model.Music
import com.example.mobile.service.AudioPlayerService
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class PlayerViewModel(
    private val audioPlayerService: AudioPlayerService
) : ViewModel() {
    
    private val _currentMusic = MutableStateFlow<Music?>(null)
    val currentMusic: StateFlow<Music?> = _currentMusic.asStateFlow()
    
    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()
    
    private val _currentPosition = MutableStateFlow(0L)
    val currentPosition: StateFlow<Long> = _currentPosition.asStateFlow()
    
    private val _duration = MutableStateFlow(0L)
    val duration: StateFlow<Long> = _duration.asStateFlow()
    
    private val _playlist = MutableStateFlow<List<Music>>(emptyList())
    val playlist: StateFlow<List<Music>> = _playlist.asStateFlow()
    
    private val _volume = MutableStateFlow(1f)
    val volume: StateFlow<Float> = _volume.asStateFlow()
    
    fun setPlaylist(playlist: List<Music>) {
        _playlist.value = playlist
        audioPlayerService.setQueue(playlist)
        _currentMusic.value = audioPlayerService.getCurrentMusic()
        _duration.value = audioPlayerService.getDuration()
    }
    
    fun play() {
        audioPlayerService.play()
        _isPlaying.value = true
    }
    
    fun pause() {
        audioPlayerService.pause()
        _isPlaying.value = false
    }
    
    fun playNext() {
        audioPlayerService.playNext()
        _currentMusic.value = audioPlayerService.getCurrentMusic()
        _duration.value = audioPlayerService.getDuration()
        _isPlaying.value = true
    }
    
    fun playPrevious() {
        audioPlayerService.playPrevious()
        _currentMusic.value = audioPlayerService.getCurrentMusic()
        _duration.value = audioPlayerService.getDuration()
        _isPlaying.value = true
    }
    
    fun seekTo(position: Long) {
        audioPlayerService.seekTo(position)
        _currentPosition.value = position
    }
    
    fun setVolume(volume: Float) {
        audioPlayerService.setVolume(volume)
        _volume.value = volume
    }
    
    fun updateCurrentPosition() {
        _currentPosition.value = audioPlayerService.getCurrentPosition()
    }
    
    override fun onCleared() {
        super.onCleared()
        audioPlayerService.release()
    }
}
