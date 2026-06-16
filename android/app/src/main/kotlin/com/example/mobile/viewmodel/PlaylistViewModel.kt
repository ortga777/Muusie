package com.example.mobile.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobile.model.Playlist
import com.example.mobile.repository.PlaylistRepository
import com.example.mobile.service.ApiClient
import com.example.mobile.service.CreatePlaylistRequest
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class PlaylistViewModel(
    private val playlistRepository: PlaylistRepository,
    private val context: Context
) : ViewModel() {
    
    private val backendApi = ApiClient.getBackendApi(context)
    
    val allPlaylists: StateFlow<List<Playlist>> = playlistRepository.getAllPlaylists()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    fun createPlaylist(name: String, description: String = "") {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val request = CreatePlaylistRequest(name, description)
                val response = backendApi.createPlaylist(request)
                
                if (response.status == "success" && response.data != null) {
                    playlistRepository.insertPlaylist(response.data!!)
                } else {
                    _error.value = response.message ?: "Erro ao criar playlist"
                }
            } catch (e: Exception) {
                _error.value = "Erro: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun deletePlaylist(playlist: Playlist) {
        viewModelScope.launch {
            try {
                backendApi.deletePlaylist(playlist.id)
                playlistRepository.deletePlaylist(playlist)
            } catch (e: Exception) {
                _error.value = "Erro ao deletar: ${e.message}"
            }
        }
    }
    
    fun addMusicToPlaylist(playlistId: Long, musicId: Long) {
        viewModelScope.launch {
            try {
                backendApi.addMusicToPlaylist(playlistId, musicId)
                playlistRepository.addMusicToPlaylist(playlistId, musicId)
            } catch (e: Exception) {
                _error.value = "Erro ao adicionar música: ${e.message}"
            }
        }
    }
    
    fun removeMusicFromPlaylist(playlistId: Long, musicId: Long) {
        viewModelScope.launch {
            try {
                backendApi.removeMusicFromPlaylist(playlistId, musicId)
                playlistRepository.removeMusicFromPlaylist(playlistId, musicId)
            } catch (e: Exception) {
                _error.value = "Erro ao remover música: ${e.message}"
            }
        }
    }
    
    fun updatePlaylist(playlist: Playlist) {
        viewModelScope.launch {
            try {
                val request = CreatePlaylistRequest(playlist.name, playlist.description)
                backendApi.updatePlaylist(playlist.id, request)
                playlistRepository.updatePlaylist(playlist)
            } catch (e: Exception) {
                _error.value = "Erro ao atualizar: ${e.message}"
            }
        }
    }
    
    fun clearError() {
        _error.value = null
    }
}

