package com.example.mobile.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobile.model.Music
import com.example.mobile.repository.MusicRepository
import com.example.mobile.service.ApiClient
import com.example.mobile.service.DownloadRequest
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class MusicViewModel(
    private val musicRepository: MusicRepository,
    private val context: Context
) : ViewModel() {
    
    private val backendApi = ApiClient.getBackendApi(context)
    
    val allMusic: StateFlow<List<Music>> = musicRepository.getAllMusic()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    
    val favoriteMusic: StateFlow<List<Music>> = musicRepository.getFavoriteMusic()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    
    val musicCount: StateFlow<Int> = musicRepository.getMusicCount()
        .stateIn(viewModelScope, SharingStarted.Lazily, 0)
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()
    
    val searchResults: StateFlow<List<Music>> = _searchQuery
        .debounce(300)
        .distinctUntilChanged()
        .flatMapLatest { query ->
            if (query.isEmpty()) {
                musicRepository.getAllMusic()
            } else {
                musicRepository.searchMusic(query)
            }
        }
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    
    private val _downloadProgress = MutableStateFlow<Map<String, Int>>(emptyMap())
    val downloadProgress: StateFlow<Map<String, Int>> = _downloadProgress.asStateFlow()
    
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }
    
    fun downloadMusicFromYoutube(
        title: String,
        artist: String,
        youtubeVideoId: String,
        duration: Long,
        thumbnailUrl: String? = null
    ) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                
                val request = DownloadRequest(
                    title = title,
                    artist = artist,
                    duration = duration,
                    youtubeVideoId = youtubeVideoId,
                    thumbnailUrl = thumbnailUrl
                )
                
                val response = backendApi.downloadMusicFromYoutube(request)
                
                if (response.status == "success" && response.data != null) {
                    // Salvar no banco local
                    musicRepository.insertMusic(response.data!!)
                    _downloadProgress.value = _downloadProgress.value.toMutableMap().apply {
                        remove(title)
                    }
                } else {
                    _error.value = response.message ?: "Erro ao baixar música"
                }
            } catch (e: Exception) {
                _error.value = "Erro na conexão: ${e.message}"
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun deleteMusic(music: Music) {
        viewModelScope.launch {
            try {
                backendApi.deleteMusic(music.id)
                musicRepository.deleteMusic(music)
            } catch (e: Exception) {
                _error.value = "Erro ao deletar: ${e.message}"
            }
        }
    }
    
    fun toggleFavorite(musicId: Long, isFavorite: Boolean) {
        viewModelScope.launch {
            musicRepository.toggleFavorite(musicId, isFavorite)
        }
    }
    
    fun syncWithBackend() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = backendApi.getAllMusics()
                if (response.status == "success" && response.data != null) {
                    response.data!!.forEach { music ->
                        musicRepository.insertMusic(music)
                    }
                }
            } catch (e: Exception) {
                _error.value = "Erro ao sincronizar: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun clearError() {
        _error.value = null
    }
}

